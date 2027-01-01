package jp.masa.signalcontrollermod.client;

import jp.masa.signalcontrollermod.network.SignalControllerPayload;
import jp.masa.signalcontrollermod.SignalType;
import jp.masa.signalcontrollermod.TileEntitySignalController;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Checkbox;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.network.PacketDistributor;

import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

/** SignalControllerMod ( : masa300, https://github.… */
public class SignalControllerScreen extends Screen {
    /** 1 行の高さ。スクロールもこの幅 (本家) */
    private static final int ROW = 25;

    private final TileEntitySignalController controller;
    private SignalType signalType;
    private boolean above;
    private boolean last;
    private boolean repeat;
    private boolean reducedSpeed;
    private final List<int[]> nextRows = new ArrayList<>();
    private final List<int[]> displayRows = new ArrayList<>();
    /** nextSignal、displayPos の順に x y z */
    private final List<EditBox> fields = new ArrayList<>();
    private Checkbox lastBox;
    private Checkbox repeatBox;
    private Checkbox reducedBox;
    /** above が入っている時だけ出る (本家)。外すことだけできる */
    private Checkbox aboveBox;
    private int currentScroll;

    public static void open(TileEntitySignalController controller) {
        net.minecraft.client.Minecraft.getInstance().setScreen(new SignalControllerScreen(controller));
    }

    public SignalControllerScreen(TileEntitySignalController controller) {
        super(Component.literal("SignalController"));
        this.controller = controller;
        this.signalType = controller.getSignalType();
        this.above = controller.isAbove();
        this.last = controller.isLast();
        this.repeat = controller.isRepeat();
        this.reducedSpeed = controller.isReducedSpeed();
        for (BlockPos p : controller.getNextSignal()) {
            this.nextRows.add(new int[]{p.getX(), p.getY(), p.getZ()});
        }
        for (BlockPos p : controller.getDisplayPos()) {
            this.displayRows.add(new int[]{p.getX(), p.getY(), p.getZ()});
        }
        // 本家は置いた時から 1 行ずつ持つ
        if (this.nextRows.isEmpty()) {
            this.nextRows.add(new int[3]);
        }
        if (this.displayRows.isEmpty()) {
            this.displayRows.add(new int[3]);
        }
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int cy = this.height / 2;
        int scroll = this.currentScroll;
        this.fields.clear();
        addRenderableWidget(Button.builder(typeLabel(), b -> {
            SignalType[] values = SignalType.values();
            this.signalType = values[(this.signalType.ordinal() + 1) % values.length];
            b.setMessage(typeLabel());
        }).bounds(cx - 40, cy - 80 + scroll, 80, 20).build());
        this.lastBox = addRenderableWidget(Checkbox.builder(Component.literal("last"), this.font)
                .pos(cx - 50, cy - 55 + scroll).selected(this.last).build());
        this.repeatBox = addRenderableWidget(Checkbox.builder(Component.literal("repeat"), this.font)
                .pos(cx + 5, cy - 55 + scroll).selected(this.repeat).build());
        this.reducedBox = addRenderableWidget(Checkbox.builder(Component.literal("Reduced Speed"), this.font)
                .pos(cx + 65, cy - 55 + scroll).selected(this.reducedSpeed).build());
        addRenderableWidget(Button.builder(Component.literal("決定"), b -> {
            this.send();
            this.onClose();
        }).bounds(cx - 110, this.height - 30, 100, 20).build());
        addRenderableWidget(Button.builder(Component.literal("キャンセル"), b -> this.onClose())
                .bounds(cx + 10, this.height - 30, 100, 20).build());
        int y = cy - 10 + scroll;
        y = this.addRows(this.nextRows, cx, y);
        y = this.addRows(this.displayRows, cx, y);
        this.aboveBox = this.above ? addRenderableWidget(Checkbox.builder(Component.literal("above"), this.font)
                .pos(cx - 120, y + 2).selected(true).build()) : null;
    }

    /** 各行に x y z と、次の行を足す「+」、その行を消す「-」(2 行以上の時) */
    private int addRows(List<int[]> rows, int cx, int y) {
        for (int i = 0; i < rows.size(); i++) {
            int index = i;
            for (int c = 0; c < 3; c++) {
                EditBox box = new EditBox(this.font, cx - 50 + c * 35, y, 30, 20, Component.empty());
                box.setMaxLength(Byte.MAX_VALUE);
                box.setValue(String.valueOf(rows.get(i)[c]));
                this.fields.add(addRenderableWidget(box));
            }
            addRenderableWidget(Button.builder(Component.literal("+"), b -> {
                this.saveValue();
                rows.add(index + 1, new int[3]);
                this.rebuildWidgets();
            }).bounds(cx + 55, y, 20, 20).build());
            if (rows.size() > 1) {
                addRenderableWidget(Button.builder(Component.literal("-"), b -> {
                    this.saveValue();
                    rows.remove(index);
                    this.rebuildWidgets();
                }).bounds(cx + 80, y, 20, 20).build());
            }
            y += ROW;
        }
        return y;
    }

    private Component typeLabel() {
        return Component.translatable("SignalControllerMod.gui.signalType." + this.signalType.toString());
    }

    /** 入力欄の中身を覚える。数でなければ 0 (本家) */
    private void saveValue() {
        this.last = this.lastBox.selected();
        this.repeat = this.repeatBox.selected();
        this.reducedSpeed = this.reducedBox.selected();
        this.above = this.aboveBox != null && this.aboveBox.selected();
        int field = 0;
        for (List<int[]> rows : List.of(this.nextRows, this.displayRows)) {
            for (int[] row : rows) {
                for (int c = 0; c < 3; c++) {
                    try {
                        row[c] = Integer.parseInt(this.fields.get(field).getValue());
                    } catch (NumberFormatException e) {
                        row[c] = 0;
                    }
                    field++;
                }
            }
        }
    }

    private void send() {
        this.saveValue();
        PacketDistributor.sendToServer(new SignalControllerPayload(
                controller.getBlockPos(), signalType.toString(), above, last, repeat, reducedSpeed,
                positions(this.nextRows), positions(this.displayRows)));
    }

    private static List<BlockPos> positions(List<int[]> rows) {
        List<BlockPos> list = new ArrayList<>();
        for (int[] row : rows) {
            list.add(new BlockPos(row[0], row[1], row[2]));
        }
        return list;
    }

    /** Enter で決定 (本家)。Esc とキャンセルは何も送らない */
    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ENTER || keyCode == GLFW.GLFW_KEY_KP_ENTER) {
            this.send();
            this.onClose();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (scrollY != 0) {
            this.currentScroll = Math.min(Math.max(this.currentScroll + (scrollY > 0 ? ROW : -ROW), -this.width), 0);
            this.saveValue();
            this.rebuildWidgets();
        }
        return true;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        int cx = this.width / 2;
        int cy = this.height / 2;
        int scroll = this.currentScroll;
        graphics.drawString(this.font, "SignalController", cx - 200, 20, 0xFFFFFF);
        graphics.drawString(this.font, "SignalType", cx - 120, cy - 75 + scroll, 0xFFFFFF);
        graphics.drawString(this.font, "Option", cx - 120, cy - 50 + scroll, 0xFFFFFF);
        graphics.drawString(this.font, "x", cx - 37, cy - 25 + scroll, 0xFFFFFF);
        graphics.drawString(this.font, "y", cx - 2, cy - 25 + scroll, 0xFFFFFF);
        graphics.drawString(this.font, "z", cx + 33, cy - 25 + scroll, 0xFFFFFF);
        int y = cy - 5 + scroll;
        for (int i = 0; i < this.nextRows.size(); i++) {
            graphics.drawString(this.font, "nextSignal" + i, cx - 120, y, 0xFFFFFF);
            y += ROW;
        }
        for (int i = 0; i < this.displayRows.size(); i++) {
            graphics.drawString(this.font, "displayPos" + i, cx - 120, y, 0xFFFFFF);
            y += ROW;
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    /** 本家 drawDefaultBackground と同じ暗い背景。 */
    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fillGradient(0, 0, this.width, this.height, 0xC0101010, 0xD0101010);
    }
}
