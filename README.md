# RTMU-SignalControllerMod_1.21.1

[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-62b47a)](https://www.minecraft.net/)
[![RTMUnofficial](https://img.shields.io/badge/RTMUnofficial-1.1.0%EF%BD%9E-ffb6ca)](https://github.com/325-Sunnygo/RealTrainModUnofficial)
[![NeoForge](https://img.shields.io/badge/NeoForge-21.1%EF%BD%9E-e07a2e)](https://neoforged.net/)
[![Fabric](https://img.shields.io/badge/Fabric-0.16.14%EF%BD%9E-c6a97a)](https://fabricmc.net/)
[![Release](https://img.shields.io/github/v/release/325-Sunnygo/RTMU-SignalControllerMod_1.21.1?label=Release&color=2ea44f)](https://github.com/325-Sunnygo/RTMU-SignalControllerMod_1.21.1/releases/latest)

## 概要 / About

閉塞信号システムを、GUIと専用アイテムで簡単に組むことができるmodです。<br>
SignalControllerModの1.21.1移植版で、RealTrainModUnofficialの追加modです。<br>
<br>
Lets you build a block signal system easily with a GUI and dedicated items.<br>
This is a port of SignalControllerMod to 1.21.1 and an add-on for RealTrainModUnofficial.<br>
<br>
このmodは Claude Code、Codex を使用して制作しています。<br>
This mod was made using Claude Code and Codex.

## 注意事項 / Notice

導入や更新の前に、**必ずワールドデータのバックアップを取ってください**。<br>
このmodの使用によって生じた損害や損失について、作者は一切責任を負いません。<br>
<br>
**Make sure to back up your world data** before installing or updating this mod.<br>
The author is not responsible for any damage or loss caused by using this mod.

## ダウンロード / Download

- [最新リリース / Latest Release](https://github.com/325-Sunnygo/RTMU-SignalControllerMod_1.21.1/releases/latest)
- [RTMU本体 / RealTrainModUnofficial](https://github.com/325-Sunnygo/RealTrainModUnofficial/releases/latest) (必須 / Required)

## 機能 / Features

### ● シグナルコントローラー

次の信号の現示に合わせて、信号機を自動で制御します。右クリックで設定画面を開きます<br>
Controls signals automatically based on the aspect of the next signal. Right-click to open the settings.

- `signalType` : 制御する信号機の種類 / Type of signal to control
- `nextSignal` : 次の閉塞信号の座標 (複数可) / Positions of the next block signals
- `displayPos` : 制御する信号機の座標 (複数可) / Positions of the signals to control
- `above` : 真上32ブロック以内の信号機を制御 / Control the signal within 32 blocks directly above
- `last` : 終端。次の信号がなくても停止現示から1段階上げる / End of line. Raises the aspect one step above stop even without a next signal
- `repeat` : 次の信号が注意・減速のとき、同じ現示を出す / Shows the same aspect when the next signal is caution or reduced speed

信号機は2灯式A・B、3灯式、4灯式A・B、5灯式A・B、6灯式に対応しています。

### ● 座標設定ツール

信号機をShift+右クリックで座標を保存し、シグナルコントローラーをShift+右クリックで登録します<br>
Shift + right-click a signal to save its position, then Shift + right-click a signal controller to register it.

`nextSignal` 用の「Next Signal」と、`displayPos` 用の「Display Pos」の2種類があります。

## 導入方法 / How to install

[RTMU本体](https://github.com/325-Sunnygo/RealTrainModUnofficial) **1.1.0以降**を導入した状態で、使うローダーに合う `.jar` を同じ `mods` フォルダに入れます。<br>
Install [RealTrainModUnofficial](https://github.com/325-Sunnygo/RealTrainModUnofficial) **1.1.0 or later** first, then put the `.jar` for your loader into the same `mods` folder.

- NeoForge : `RTMU-SignalControllerMod_1.21.1-neoforge-x.x.x.jar`
- Fabric : `RTMU-SignalControllerMod_1.21.1-fabric-x.x.x.jar` ※1

RTMU 1.0.22以前は本体に内蔵されていました。内蔵版で設置したブロックとアイテムは引き継がれるようにしてあります。<br>
It was built into RTMU up to 1.0.22. Blocks and items placed with the built-in version are meant to carry over.

※1:[Fabric API](https://modrinth.com/mod/fabric-api) も必要です。<br>
[Fabric API](https://modrinth.com/mod/fabric-api) is also required.

## 開発 / Development

[RTMU本体のリポジトリ](https://github.com/325-Sunnygo/RealTrainModUnofficial)の直下に、`signalcontroller` という名前で置いてビルドします。Java 21が必要です。<br>
Clone this repository into the [RealTrainModUnofficial repository](https://github.com/325-Sunnygo/RealTrainModUnofficial) as `signalcontroller` and build it there. Java 21 is required.

```sh
git clone https://github.com/325-Sunnygo/RealTrainModUnofficial.git
cd RealTrainModUnofficial
git clone https://github.com/325-Sunnygo/RTMU-SignalControllerMod_1.21.1.git signalcontroller
./gradlew :signalcontroller:assemble                 # NeoForge
(cd fabric && ./gradlew :signalcontroller:assemble)  # Fabric
```

## クレジット / Credits

- SignalControllerMod : [masa300](https://github.com/masa300/SignalControllerMod)
- 協力 / Cooperation : hi03, Kaiz_JP
- 1.21.1への移植 / Port to 1.21.1 : [325-Sunnygo](https://github.com/325-Sunnygo)

## License

原作のライセンスと著作者表示を引き継いでいます。<br>
This port keeps the original **GPL-3.0** license and author attribution. See [LICENSE](LICENSE) for details.
