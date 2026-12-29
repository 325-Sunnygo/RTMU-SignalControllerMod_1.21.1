# RTMU-SignalControllerMod_1.21.1

SignalControllerMod の 1.21.1 移植バージョン。**NeoForge / Fabric 両対応**。

このmodは Claude Code、Codex を使用して制作しています。

閉塞信号システムを GUI と専用アイテムで組むことができます。

## 導入

[RTMU 本体](https://github.com/325-Sunnygo/RealTrainModUnofficial) **1.1.0 以降**が必要です。
使っているローダーに合う `.jar` を、本体と同じ `mods` フォルダへ入れてください。

- NeoForge: `RTMU-SignalControllerMod_1.21.1-neoforge-x.x.x.jar`
- Fabric: `RTMU-SignalControllerMod_1.21.1-fabric-x.x.x.jar` ([Fabric API](https://modrinth.com/mod/fabric-api) も必要)

RTMU 1.0.22 以前は本体に内蔵されていました。1.1.0 からはこの mod が別に必要です。
内蔵版で設置したブロックとアイテムは引き継がれるようにしてあります。

## 使い方

クリエイティブタブ「SignalControllerMod」に入っています。

- **シグナルコントローラー**: 右クリックで設定画面を開きます。
  - `signalType`: 制御する信号機の種類
  - `nextSignal`: 次の閉塞信号の座標 (複数可)
  - `displayPos`: 制御する信号機の座標 (複数可)
  - `above`: 真上 (32 ブロック以内) の信号機を制御
  - `last`: 終端。次の信号がなくても停止現示から 1 段階上げる
  - `repeat`: 次の信号が注意・減速のとき、同じ現示を出す
- **座標設定ツール (Next Signal / Display Pos)**: 信号機を Shift+右クリックで座標を保存し、
  シグナルコントローラーを Shift+右クリックで登録します。

## ビルド

[RTMU 本体のリポジトリ](https://github.com/325-Sunnygo/RealTrainModUnofficial)のサブプロジェクト (`signalcontroller`) としてビルドします。

## Credits

All original design and code © the SignalControllerMod authors (**masa300**).
原作: [masa300/SignalControllerMod](https://github.com/masa300/SignalControllerMod)
(協力: hi03、Kaiz_JP)
This port preserves the original **GPL-3.0** license and author attribution.

1.21.1 への移植: 325-Sunnygo
