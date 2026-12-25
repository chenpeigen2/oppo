package androidx.compose.ui.input.key;

import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import com.android.wm.shell.bubbles.animation.ExpandedAnimationController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.onehanded.OneHandedConstant;
import com.oplus.zoom.common.zoomparameter.SmallScreenZoomParameter;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Key {
    public long keyCode;
    public static final Companion Companion = new Companion();
    public static final long Unknown = Key_androidKt.Key(0);
    public static final long SoftLeft = Key_androidKt.Key(1);
    public static final long SoftRight = Key_androidKt.Key(2);
    public static final long Home = Key_androidKt.Key(3);
    public static final long SystemHome = Key_androidKt.Key(3);
    public static final long Back = Key_androidKt.Key(4);
    public static final long Help = Key_androidKt.Key(259);
    public static final long NavigatePrevious = Key_androidKt.Key(260);
    public static final long NavigateNext = Key_androidKt.Key(261);
    public static final long NavigateIn = Key_androidKt.Key(262);
    public static final long NavigateOut = Key_androidKt.Key(263);
    public static final long SystemNavigationUp = Key_androidKt.Key(280);
    public static final long SystemNavigationDown = Key_androidKt.Key(281);
    public static final long SystemNavigationLeft = Key_androidKt.Key(282);
    public static final long SystemNavigationRight = Key_androidKt.Key(283);
    public static final long Call = Key_androidKt.Key(5);
    public static final long EndCall = Key_androidKt.Key(6);
    public static final long DirectionUp = Key_androidKt.Key(19);
    public static final long DirectionDown = Key_androidKt.Key(20);
    public static final long DirectionLeft = Key_androidKt.Key(21);
    public static final long DirectionRight = Key_androidKt.Key(22);
    public static final long DirectionCenter = Key_androidKt.Key(23);
    public static final long DirectionUpLeft = Key_androidKt.Key(268);
    public static final long DirectionDownLeft = Key_androidKt.Key(269);
    public static final long DirectionUpRight = Key_androidKt.Key(270);
    public static final long DirectionDownRight = Key_androidKt.Key(271);
    public static final long VolumeUp = Key_androidKt.Key(24);
    public static final long VolumeDown = Key_androidKt.Key(25);
    public static final long Power = Key_androidKt.Key(26);
    public static final long Camera = Key_androidKt.Key(27);
    public static final long Clear = Key_androidKt.Key(28);
    public static final long Zero = Key_androidKt.Key(7);
    public static final long One = Key_androidKt.Key(8);
    public static final long Two = Key_androidKt.Key(9);
    public static final long Three = Key_androidKt.Key(10);
    public static final long Four = Key_androidKt.Key(11);
    public static final long Five = Key_androidKt.Key(12);
    public static final long Six = Key_androidKt.Key(13);
    public static final long Seven = Key_androidKt.Key(14);
    public static final long Eight = Key_androidKt.Key(15);
    public static final long Nine = Key_androidKt.Key(16);
    public static final long Plus = Key_androidKt.Key(81);
    public static final long Minus = Key_androidKt.Key(69);
    public static final long Multiply = Key_androidKt.Key(17);
    public static final long Equals = Key_androidKt.Key(70);
    public static final long Pound = Key_androidKt.Key(18);
    public static final long A = Key_androidKt.Key(29);
    public static final long B = Key_androidKt.Key(30);
    public static final long C = Key_androidKt.Key(31);
    public static final long D = Key_androidKt.Key(32);
    public static final long E = Key_androidKt.Key(33);
    public static final long F = Key_androidKt.Key(34);
    public static final long G = Key_androidKt.Key(35);
    public static final long H = Key_androidKt.Key(36);
    public static final long I = Key_androidKt.Key(37);
    public static final long J = Key_androidKt.Key(38);
    public static final long K = Key_androidKt.Key(39);
    public static final long L = Key_androidKt.Key(40);
    public static final long M = Key_androidKt.Key(41);
    public static final long N = Key_androidKt.Key(42);
    public static final long O = Key_androidKt.Key(43);
    public static final long P = Key_androidKt.Key(44);
    public static final long Q = Key_androidKt.Key(45);
    public static final long R = Key_androidKt.Key(46);
    public static final long S = Key_androidKt.Key(47);
    public static final long T = Key_androidKt.Key(48);
    public static final long U = Key_androidKt.Key(49);
    public static final long V = Key_androidKt.Key(50);
    public static final long W = Key_androidKt.Key(51);
    public static final long X = Key_androidKt.Key(52);
    public static final long Y = Key_androidKt.Key(53);
    public static final long Z = Key_androidKt.Key(54);
    public static final long Comma = Key_androidKt.Key(55);
    public static final long Period = Key_androidKt.Key(56);
    public static final long AltLeft = Key_androidKt.Key(57);
    public static final long AltRight = Key_androidKt.Key(58);
    public static final long ShiftLeft = Key_androidKt.Key(59);
    public static final long ShiftRight = Key_androidKt.Key(60);
    public static final long Tab = Key_androidKt.Key(61);
    public static final long Spacebar = Key_androidKt.Key(62);
    public static final long Symbol = Key_androidKt.Key(63);
    public static final long Browser = Key_androidKt.Key(64);
    public static final long Envelope = Key_androidKt.Key(65);
    public static final long Enter = Key_androidKt.Key(66);
    public static final long Backspace = Key_androidKt.Key(67);
    public static final long Delete = Key_androidKt.Key(AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
    public static final long Escape = Key_androidKt.Key(AFConstants.ACTION_DEVICE_ERROR);
    public static final long CtrlLeft = Key_androidKt.Key(AFConstants.ACTION_DEVICE_CONNECTION_FAILED);
    public static final long CtrlRight = Key_androidKt.Key(AFConstants.ACTION_DEVICE_ATTACHED);
    public static final long CapsLock = Key_androidKt.Key(AFConstants.ACTION_DEVICE_DETACHED);
    public static final long ScrollLock = Key_androidKt.Key(116);
    public static final long MetaLeft = Key_androidKt.Key(117);
    public static final long MetaRight = Key_androidKt.Key(118);
    public static final long Function = Key_androidKt.Key(AFConstants.ACTION_DEVICE_ACCEPTED);
    public static final long PrintScreen = Key_androidKt.Key(120);
    public static final long Break = Key_androidKt.Key(AFConstants.ACTION_DEVICE_RECONNECT);
    public static final long MoveHome = Key_androidKt.Key(AFConstants.ACTION_DEVICE_INTERNAL_CONNECT);
    public static final long MoveEnd = Key_androidKt.Key(AFConstants.ACTION_DEVICE_HANDLE_RECONNECT_INTENT);
    public static final long Insert = Key_androidKt.Key(124);
    public static final long Cut = Key_androidKt.Key(277);
    public static final long Copy = Key_androidKt.Key(278);
    public static final long Paste = Key_androidKt.Key(279);
    public static final long Grave = Key_androidKt.Key(68);
    public static final long LeftBracket = Key_androidKt.Key(71);
    public static final long RightBracket = Key_androidKt.Key(72);
    public static final long Slash = Key_androidKt.Key(76);
    public static final long Backslash = Key_androidKt.Key(73);
    public static final long Semicolon = Key_androidKt.Key(74);
    public static final long Apostrophe = Key_androidKt.Key(75);
    public static final long At = Key_androidKt.Key(77);
    public static final long Number = Key_androidKt.Key(78);
    public static final long HeadsetHook = Key_androidKt.Key(79);
    public static final long Focus = Key_androidKt.Key(80);
    public static final long Menu = Key_androidKt.Key(82);
    public static final long Notification = Key_androidKt.Key(83);
    public static final long Search = Key_androidKt.Key(84);
    public static final long PageUp = Key_androidKt.Key(92);
    public static final long PageDown = Key_androidKt.Key(93);
    public static final long PictureSymbols = Key_androidKt.Key(94);
    public static final long SwitchCharset = Key_androidKt.Key(95);
    public static final long ButtonA = Key_androidKt.Key(96);
    public static final long ButtonB = Key_androidKt.Key(97);
    public static final long ButtonC = Key_androidKt.Key(98);
    public static final long ButtonX = Key_androidKt.Key(99);
    public static final long ButtonY = Key_androidKt.Key(100);
    public static final long ButtonZ = Key_androidKt.Key(101);
    public static final long ButtonL1 = Key_androidKt.Key(102);
    public static final long ButtonR1 = Key_androidKt.Key(103);
    public static final long ButtonL2 = Key_androidKt.Key(104);
    public static final long ButtonR2 = Key_androidKt.Key(105);
    public static final long ButtonThumbLeft = Key_androidKt.Key(106);
    public static final long ButtonThumbRight = Key_androidKt.Key(107);
    public static final long ButtonStart = Key_androidKt.Key(108);
    public static final long ButtonSelect = Key_androidKt.Key(AFConstants.ACTION_DEVICE_STATE_CHANGED);
    public static final long ButtonMode = Key_androidKt.Key(OneHandedConstant.ARROW_BITMAP_WIDTH);
    public static final long Button1 = Key_androidKt.Key(188);
    public static final long Button2 = Key_androidKt.Key(189);
    public static final long Button3 = Key_androidKt.Key(190);
    public static final long Button4 = Key_androidKt.Key(191);
    public static final long Button5 = Key_androidKt.Key(192);
    public static final long Button6 = Key_androidKt.Key(193);
    public static final long Button7 = Key_androidKt.Key(194);
    public static final long Button8 = Key_androidKt.Key(195);
    public static final long Button9 = Key_androidKt.Key(196);
    public static final long Button10 = Key_androidKt.Key(197);
    public static final long Button11 = Key_androidKt.Key(198);
    public static final long Button12 = Key_androidKt.Key(199);
    public static final long Button13 = Key_androidKt.Key(200);
    public static final long Button14 = Key_androidKt.Key(201);
    public static final long Button15 = Key_androidKt.Key(202);
    public static final long Button16 = Key_androidKt.Key(HierarchySnapshot.CHANGED_USER_PROFILES);
    public static final long Forward = Key_androidKt.Key(125);
    public static final long F1 = Key_androidKt.Key(131);
    public static final long F2 = Key_androidKt.Key(132);
    public static final long F3 = Key_androidKt.Key(133);
    public static final long F4 = Key_androidKt.Key(134);
    public static final long F5 = Key_androidKt.Key(135);
    public static final long F6 = Key_androidKt.Key(136);
    public static final long F7 = Key_androidKt.Key(137);
    public static final long F8 = Key_androidKt.Key(138);
    public static final long F9 = Key_androidKt.Key(139);
    public static final long F10 = Key_androidKt.Key(ThemeUtilsKt.OPACITY_55);
    public static final long F11 = Key_androidKt.Key(141);
    public static final long F12 = Key_androidKt.Key(142);
    public static final long NumLock = Key_androidKt.Key(143);
    public static final long NumPad0 = Key_androidKt.Key(SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP);
    public static final long NumPad1 = Key_androidKt.Key(145);
    public static final long NumPad2 = Key_androidKt.Key(146);
    public static final long NumPad3 = Key_androidKt.Key(147);
    public static final long NumPad4 = Key_androidKt.Key(148);
    public static final long NumPad5 = Key_androidKt.Key(149);
    public static final long NumPad6 = Key_androidKt.Key(150);
    public static final long NumPad7 = Key_androidKt.Key(151);
    public static final long NumPad8 = Key_androidKt.Key(152);
    public static final long NumPad9 = Key_androidKt.Key(ThemeUtilsKt.OPACITY_60);
    public static final long NumPadDivide = Key_androidKt.Key(154);
    public static final long NumPadMultiply = Key_androidKt.Key(155);
    public static final long NumPadSubtract = Key_androidKt.Key(156);
    public static final long NumPadAdd = Key_androidKt.Key(157);
    public static final long NumPadDot = Key_androidKt.Key(158);
    public static final long NumPadComma = Key_androidKt.Key(159);
    public static final long NumPadEnter = Key_androidKt.Key(160);
    public static final long NumPadEquals = Key_androidKt.Key(161);
    public static final long NumPadLeftParenthesis = Key_androidKt.Key(162);
    public static final long NumPadRightParenthesis = Key_androidKt.Key(163);
    public static final long MediaPlay = Key_androidKt.Key(126);
    public static final long MediaPause = Key_androidKt.Key(127);
    public static final long MediaPlayPause = Key_androidKt.Key(85);
    public static final long MediaStop = Key_androidKt.Key(86);
    public static final long MediaRecord = Key_androidKt.Key(AFConstants.DEVICE_BOND_STATE_NONE);
    public static final long MediaNext = Key_androidKt.Key(87);
    public static final long MediaPrevious = Key_androidKt.Key(88);
    public static final long MediaRewind = Key_androidKt.Key(89);
    public static final long MediaFastForward = Key_androidKt.Key(90);
    public static final long MediaClose = Key_androidKt.Key(128);
    public static final long MediaAudioTrack = Key_androidKt.Key(222);
    public static final long MediaEject = Key_androidKt.Key(129);
    public static final long MediaTopMenu = Key_androidKt.Key(226);
    public static final long MediaSkipForward = Key_androidKt.Key(272);
    public static final long MediaSkipBackward = Key_androidKt.Key(273);
    public static final long MediaStepForward = Key_androidKt.Key(274);
    public static final long MediaStepBackward = Key_androidKt.Key(DisplayImeController.ANIMATION_DURATION_SHOW_MS);
    public static final long MicrophoneMute = Key_androidKt.Key(91);
    public static final long VolumeMute = Key_androidKt.Key(164);
    public static final long Info = Key_androidKt.Key(165);
    public static final long ChannelUp = Key_androidKt.Key(ThemeUtilsKt.OPACITY_65);
    public static final long ChannelDown = Key_androidKt.Key(167);
    public static final long ZoomIn = Key_androidKt.Key(168);
    public static final long ZoomOut = Key_androidKt.Key(169);
    public static final long Tv = Key_androidKt.Key(170);
    public static final long Window = Key_androidKt.Key(171);
    public static final long Guide = Key_androidKt.Key(172);
    public static final long Dvr = Key_androidKt.Key(173);
    public static final long Bookmark = Key_androidKt.Key(174);
    public static final long Captions = Key_androidKt.Key(ExpandedAnimationController.EXPAND_COLLAPSE_TARGET_ANIM_DURATION);
    public static final long Settings = Key_androidKt.Key(176);
    public static final long TvPower = Key_androidKt.Key(177);
    public static final long TvInput = Key_androidKt.Key(178);
    public static final long SetTopBoxPower = Key_androidKt.Key(179);
    public static final long SetTopBoxInput = Key_androidKt.Key(180);
    public static final long AvReceiverPower = Key_androidKt.Key(181);
    public static final long AvReceiverInput = Key_androidKt.Key(182);
    public static final long ProgramRed = Key_androidKt.Key(183);
    public static final long ProgramGreen = Key_androidKt.Key(184);
    public static final long ProgramYellow = Key_androidKt.Key(185);
    public static final long ProgramBlue = Key_androidKt.Key(186);
    public static final long AppSwitch = Key_androidKt.Key(187);
    public static final long LanguageSwitch = Key_androidKt.Key(204);
    public static final long MannerMode = Key_androidKt.Key(205);
    public static final long Toggle2D3D = Key_androidKt.Key(FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_BIG_LEFT);
    public static final long Contacts = Key_androidKt.Key(FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_BIG_RIGHT);
    public static final long Calendar = Key_androidKt.Key(208);
    public static final long Music = Key_androidKt.Key(209);
    public static final long Calculator = Key_androidKt.Key(FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_LINE_VERTICAL);
    public static final long ZenkakuHankaru = Key_androidKt.Key(FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_LINE_HORIZONTAL);
    public static final long Eisu = Key_androidKt.Key(212);
    public static final long Muhenkan = Key_androidKt.Key(213);
    public static final long Henkan = Key_androidKt.Key(214);
    public static final long KatakanaHiragana = Key_androidKt.Key(215);
    public static final long Yen = Key_androidKt.Key(216);
    public static final long Ro = Key_androidKt.Key(217);
    public static final long Kana = Key_androidKt.Key(218);
    public static final long Assist = Key_androidKt.Key(219);
    public static final long BrightnessDown = Key_androidKt.Key(220);
    public static final long BrightnessUp = Key_androidKt.Key(221);
    public static final long Sleep = Key_androidKt.Key(223);
    public static final long WakeUp = Key_androidKt.Key(224);
    public static final long SoftSleep = Key_androidKt.Key(276);
    public static final long Pairing = Key_androidKt.Key(225);
    public static final long LastChannel = Key_androidKt.Key(229);
    public static final long TvDataService = Key_androidKt.Key(230);
    public static final long VoiceAssist = Key_androidKt.Key(231);
    public static final long TvRadioService = Key_androidKt.Key(232);
    public static final long TvTeletext = Key_androidKt.Key(233);
    public static final long TvNumberEntry = Key_androidKt.Key(234);
    public static final long TvTerrestrialAnalog = Key_androidKt.Key(235);
    public static final long TvTerrestrialDigital = Key_androidKt.Key(236);
    public static final long TvSatellite = Key_androidKt.Key(237);
    public static final long TvSatelliteBs = Key_androidKt.Key(238);
    public static final long TvSatelliteCs = Key_androidKt.Key(239);
    public static final long TvSatelliteService = Key_androidKt.Key(240);
    public static final long TvNetwork = Key_androidKt.Key(241);
    public static final long TvAntennaCable = Key_androidKt.Key(242);
    public static final long TvInputHdmi1 = Key_androidKt.Key(243);
    public static final long TvInputHdmi2 = Key_androidKt.Key(244);
    public static final long TvInputHdmi3 = Key_androidKt.Key(245);
    public static final long TvInputHdmi4 = Key_androidKt.Key(246);
    public static final long TvInputComposite1 = Key_androidKt.Key(247);
    public static final long TvInputComposite2 = Key_androidKt.Key(248);
    public static final long TvInputComponent1 = Key_androidKt.Key(249);
    public static final long TvInputComponent2 = Key_androidKt.Key(250);
    public static final long TvInputVga1 = Key_androidKt.Key(251);
    public static final long TvAudioDescription = Key_androidKt.Key(252);
    public static final long TvAudioDescriptionMixingVolumeUp = Key_androidKt.Key(253);
    public static final long TvAudioDescriptionMixingVolumeDown = Key_androidKt.Key(254);
    public static final long TvZoomMode = Key_androidKt.Key(255);
    public static final long TvContentsMenu = Key_androidKt.Key(256);
    public static final long TvMediaContextMenu = Key_androidKt.Key(257);
    public static final long TvTimerProgramming = Key_androidKt.Key(258);
    public static final long StemPrimary = Key_androidKt.Key(264);
    public static final long Stem1 = Key_androidKt.Key(265);
    public static final long Stem2 = Key_androidKt.Key(266);
    public static final long Stem3 = Key_androidKt.Key(267);
    public static final long AllApps = Key_androidKt.Key(284);
    public static final long Refresh = Key_androidKt.Key(285);
    public static final long ThumbsUp = Key_androidKt.Key(286);
    public static final long ThumbsDown = Key_androidKt.Key(287);
    public static final long ProfileSwitch = Key_androidKt.Key(288);
    public static final long NumPadDirectionUp = Key_androidKt.Key(-1000000001);
    public static final long NumPadDirectionDown = Key_androidKt.Key(-1000000002);
    public static final long NumPadDirectionLeft = Key_androidKt.Key(-1000000003);
    public static final long NumPadDirectionRight = Key_androidKt.Key(-1000000004);
    public static final long NumPadMoveHome = Key_androidKt.Key(-1000000005);
    public static final long NumPadMoveEnd = Key_androidKt.Key(-1000000006);
    public static final long NumPadPageUp = Key_androidKt.Key(-1000000007);
    public static final long NumPadPageDown = Key_androidKt.Key(-1000000008);
    public static final long NumPadInsert = Key_androidKt.Key(-1000000009);
    public static final long NumPadDelete = Key_androidKt.Key(-1000000010);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        @Deprecated
        /* renamed from: getHome-EK5gGoQ$annotations, reason: not valid java name */
        public static /* synthetic */ void m3404getHomeEK5gGoQ$annotations() {
        }

        /* renamed from: getA-EK5gGoQ, reason: not valid java name */
        public final long m3405getAEK5gGoQ() {
            return Key.A;
        }

        /* renamed from: getAllApps-EK5gGoQ, reason: not valid java name */
        public final long m3406getAllAppsEK5gGoQ() {
            return Key.AllApps;
        }

        /* renamed from: getAltLeft-EK5gGoQ, reason: not valid java name */
        public final long m3407getAltLeftEK5gGoQ() {
            return Key.AltLeft;
        }

        /* renamed from: getAltRight-EK5gGoQ, reason: not valid java name */
        public final long m3408getAltRightEK5gGoQ() {
            return Key.AltRight;
        }

        /* renamed from: getApostrophe-EK5gGoQ, reason: not valid java name */
        public final long m3409getApostropheEK5gGoQ() {
            return Key.Apostrophe;
        }

        /* renamed from: getAppSwitch-EK5gGoQ, reason: not valid java name */
        public final long m3410getAppSwitchEK5gGoQ() {
            return Key.AppSwitch;
        }

        /* renamed from: getAssist-EK5gGoQ, reason: not valid java name */
        public final long m3411getAssistEK5gGoQ() {
            return Key.Assist;
        }

        /* renamed from: getAt-EK5gGoQ, reason: not valid java name */
        public final long m3412getAtEK5gGoQ() {
            return Key.At;
        }

        /* renamed from: getAvReceiverInput-EK5gGoQ, reason: not valid java name */
        public final long m3413getAvReceiverInputEK5gGoQ() {
            return Key.AvReceiverInput;
        }

        /* renamed from: getAvReceiverPower-EK5gGoQ, reason: not valid java name */
        public final long m3414getAvReceiverPowerEK5gGoQ() {
            return Key.AvReceiverPower;
        }

        /* renamed from: getB-EK5gGoQ, reason: not valid java name */
        public final long m3415getBEK5gGoQ() {
            return Key.B;
        }

        /* renamed from: getBack-EK5gGoQ, reason: not valid java name */
        public final long m3416getBackEK5gGoQ() {
            return Key.Back;
        }

        /* renamed from: getBackslash-EK5gGoQ, reason: not valid java name */
        public final long m3417getBackslashEK5gGoQ() {
            return Key.Backslash;
        }

        /* renamed from: getBackspace-EK5gGoQ, reason: not valid java name */
        public final long m3418getBackspaceEK5gGoQ() {
            return Key.Backspace;
        }

        /* renamed from: getBookmark-EK5gGoQ, reason: not valid java name */
        public final long m3419getBookmarkEK5gGoQ() {
            return Key.Bookmark;
        }

        /* renamed from: getBreak-EK5gGoQ, reason: not valid java name */
        public final long m3420getBreakEK5gGoQ() {
            return Key.Break;
        }

        /* renamed from: getBrightnessDown-EK5gGoQ, reason: not valid java name */
        public final long m3421getBrightnessDownEK5gGoQ() {
            return Key.BrightnessDown;
        }

        /* renamed from: getBrightnessUp-EK5gGoQ, reason: not valid java name */
        public final long m3422getBrightnessUpEK5gGoQ() {
            return Key.BrightnessUp;
        }

        /* renamed from: getBrowser-EK5gGoQ, reason: not valid java name */
        public final long m3423getBrowserEK5gGoQ() {
            return Key.Browser;
        }

        /* renamed from: getButton1-EK5gGoQ, reason: not valid java name */
        public final long m3424getButton1EK5gGoQ() {
            return Key.Button1;
        }

        /* renamed from: getButton10-EK5gGoQ, reason: not valid java name */
        public final long m3425getButton10EK5gGoQ() {
            return Key.Button10;
        }

        /* renamed from: getButton11-EK5gGoQ, reason: not valid java name */
        public final long m3426getButton11EK5gGoQ() {
            return Key.Button11;
        }

        /* renamed from: getButton12-EK5gGoQ, reason: not valid java name */
        public final long m3427getButton12EK5gGoQ() {
            return Key.Button12;
        }

        /* renamed from: getButton13-EK5gGoQ, reason: not valid java name */
        public final long m3428getButton13EK5gGoQ() {
            return Key.Button13;
        }

        /* renamed from: getButton14-EK5gGoQ, reason: not valid java name */
        public final long m3429getButton14EK5gGoQ() {
            return Key.Button14;
        }

        /* renamed from: getButton15-EK5gGoQ, reason: not valid java name */
        public final long m3430getButton15EK5gGoQ() {
            return Key.Button15;
        }

        /* renamed from: getButton16-EK5gGoQ, reason: not valid java name */
        public final long m3431getButton16EK5gGoQ() {
            return Key.Button16;
        }

        /* renamed from: getButton2-EK5gGoQ, reason: not valid java name */
        public final long m3432getButton2EK5gGoQ() {
            return Key.Button2;
        }

        /* renamed from: getButton3-EK5gGoQ, reason: not valid java name */
        public final long m3433getButton3EK5gGoQ() {
            return Key.Button3;
        }

        /* renamed from: getButton4-EK5gGoQ, reason: not valid java name */
        public final long m3434getButton4EK5gGoQ() {
            return Key.Button4;
        }

        /* renamed from: getButton5-EK5gGoQ, reason: not valid java name */
        public final long m3435getButton5EK5gGoQ() {
            return Key.Button5;
        }

        /* renamed from: getButton6-EK5gGoQ, reason: not valid java name */
        public final long m3436getButton6EK5gGoQ() {
            return Key.Button6;
        }

        /* renamed from: getButton7-EK5gGoQ, reason: not valid java name */
        public final long m3437getButton7EK5gGoQ() {
            return Key.Button7;
        }

        /* renamed from: getButton8-EK5gGoQ, reason: not valid java name */
        public final long m3438getButton8EK5gGoQ() {
            return Key.Button8;
        }

        /* renamed from: getButton9-EK5gGoQ, reason: not valid java name */
        public final long m3439getButton9EK5gGoQ() {
            return Key.Button9;
        }

        /* renamed from: getButtonA-EK5gGoQ, reason: not valid java name */
        public final long m3440getButtonAEK5gGoQ() {
            return Key.ButtonA;
        }

        /* renamed from: getButtonB-EK5gGoQ, reason: not valid java name */
        public final long m3441getButtonBEK5gGoQ() {
            return Key.ButtonB;
        }

        /* renamed from: getButtonC-EK5gGoQ, reason: not valid java name */
        public final long m3442getButtonCEK5gGoQ() {
            return Key.ButtonC;
        }

        /* renamed from: getButtonL1-EK5gGoQ, reason: not valid java name */
        public final long m3443getButtonL1EK5gGoQ() {
            return Key.ButtonL1;
        }

        /* renamed from: getButtonL2-EK5gGoQ, reason: not valid java name */
        public final long m3444getButtonL2EK5gGoQ() {
            return Key.ButtonL2;
        }

        /* renamed from: getButtonMode-EK5gGoQ, reason: not valid java name */
        public final long m3445getButtonModeEK5gGoQ() {
            return Key.ButtonMode;
        }

        /* renamed from: getButtonR1-EK5gGoQ, reason: not valid java name */
        public final long m3446getButtonR1EK5gGoQ() {
            return Key.ButtonR1;
        }

        /* renamed from: getButtonR2-EK5gGoQ, reason: not valid java name */
        public final long m3447getButtonR2EK5gGoQ() {
            return Key.ButtonR2;
        }

        /* renamed from: getButtonSelect-EK5gGoQ, reason: not valid java name */
        public final long m3448getButtonSelectEK5gGoQ() {
            return Key.ButtonSelect;
        }

        /* renamed from: getButtonStart-EK5gGoQ, reason: not valid java name */
        public final long m3449getButtonStartEK5gGoQ() {
            return Key.ButtonStart;
        }

        /* renamed from: getButtonThumbLeft-EK5gGoQ, reason: not valid java name */
        public final long m3450getButtonThumbLeftEK5gGoQ() {
            return Key.ButtonThumbLeft;
        }

        /* renamed from: getButtonThumbRight-EK5gGoQ, reason: not valid java name */
        public final long m3451getButtonThumbRightEK5gGoQ() {
            return Key.ButtonThumbRight;
        }

        /* renamed from: getButtonX-EK5gGoQ, reason: not valid java name */
        public final long m3452getButtonXEK5gGoQ() {
            return Key.ButtonX;
        }

        /* renamed from: getButtonY-EK5gGoQ, reason: not valid java name */
        public final long m3453getButtonYEK5gGoQ() {
            return Key.ButtonY;
        }

        /* renamed from: getButtonZ-EK5gGoQ, reason: not valid java name */
        public final long m3454getButtonZEK5gGoQ() {
            return Key.ButtonZ;
        }

        /* renamed from: getC-EK5gGoQ, reason: not valid java name */
        public final long m3455getCEK5gGoQ() {
            return Key.C;
        }

        /* renamed from: getCalculator-EK5gGoQ, reason: not valid java name */
        public final long m3456getCalculatorEK5gGoQ() {
            return Key.Calculator;
        }

        /* renamed from: getCalendar-EK5gGoQ, reason: not valid java name */
        public final long m3457getCalendarEK5gGoQ() {
            return Key.Calendar;
        }

        /* renamed from: getCall-EK5gGoQ, reason: not valid java name */
        public final long m3458getCallEK5gGoQ() {
            return Key.Call;
        }

        /* renamed from: getCamera-EK5gGoQ, reason: not valid java name */
        public final long m3459getCameraEK5gGoQ() {
            return Key.Camera;
        }

        /* renamed from: getCapsLock-EK5gGoQ, reason: not valid java name */
        public final long m3460getCapsLockEK5gGoQ() {
            return Key.CapsLock;
        }

        /* renamed from: getCaptions-EK5gGoQ, reason: not valid java name */
        public final long m3461getCaptionsEK5gGoQ() {
            return Key.Captions;
        }

        /* renamed from: getChannelDown-EK5gGoQ, reason: not valid java name */
        public final long m3462getChannelDownEK5gGoQ() {
            return Key.ChannelDown;
        }

        /* renamed from: getChannelUp-EK5gGoQ, reason: not valid java name */
        public final long m3463getChannelUpEK5gGoQ() {
            return Key.ChannelUp;
        }

        /* renamed from: getClear-EK5gGoQ, reason: not valid java name */
        public final long m3464getClearEK5gGoQ() {
            return Key.Clear;
        }

        /* renamed from: getComma-EK5gGoQ, reason: not valid java name */
        public final long m3465getCommaEK5gGoQ() {
            return Key.Comma;
        }

        /* renamed from: getContacts-EK5gGoQ, reason: not valid java name */
        public final long m3466getContactsEK5gGoQ() {
            return Key.Contacts;
        }

        /* renamed from: getCopy-EK5gGoQ, reason: not valid java name */
        public final long m3467getCopyEK5gGoQ() {
            return Key.Copy;
        }

        /* renamed from: getCtrlLeft-EK5gGoQ, reason: not valid java name */
        public final long m3468getCtrlLeftEK5gGoQ() {
            return Key.CtrlLeft;
        }

        /* renamed from: getCtrlRight-EK5gGoQ, reason: not valid java name */
        public final long m3469getCtrlRightEK5gGoQ() {
            return Key.CtrlRight;
        }

        /* renamed from: getCut-EK5gGoQ, reason: not valid java name */
        public final long m3470getCutEK5gGoQ() {
            return Key.Cut;
        }

        /* renamed from: getD-EK5gGoQ, reason: not valid java name */
        public final long m3471getDEK5gGoQ() {
            return Key.D;
        }

        /* renamed from: getDelete-EK5gGoQ, reason: not valid java name */
        public final long m3472getDeleteEK5gGoQ() {
            return Key.Delete;
        }

        /* renamed from: getDirectionCenter-EK5gGoQ, reason: not valid java name */
        public final long m3473getDirectionCenterEK5gGoQ() {
            return Key.DirectionCenter;
        }

        /* renamed from: getDirectionDown-EK5gGoQ, reason: not valid java name */
        public final long m3474getDirectionDownEK5gGoQ() {
            return Key.DirectionDown;
        }

        /* renamed from: getDirectionDownLeft-EK5gGoQ, reason: not valid java name */
        public final long m3475getDirectionDownLeftEK5gGoQ() {
            return Key.DirectionDownLeft;
        }

        /* renamed from: getDirectionDownRight-EK5gGoQ, reason: not valid java name */
        public final long m3476getDirectionDownRightEK5gGoQ() {
            return Key.DirectionDownRight;
        }

        /* renamed from: getDirectionLeft-EK5gGoQ, reason: not valid java name */
        public final long m3477getDirectionLeftEK5gGoQ() {
            return Key.DirectionLeft;
        }

        /* renamed from: getDirectionRight-EK5gGoQ, reason: not valid java name */
        public final long m3478getDirectionRightEK5gGoQ() {
            return Key.DirectionRight;
        }

        /* renamed from: getDirectionUp-EK5gGoQ, reason: not valid java name */
        public final long m3479getDirectionUpEK5gGoQ() {
            return Key.DirectionUp;
        }

        /* renamed from: getDirectionUpLeft-EK5gGoQ, reason: not valid java name */
        public final long m3480getDirectionUpLeftEK5gGoQ() {
            return Key.DirectionUpLeft;
        }

        /* renamed from: getDirectionUpRight-EK5gGoQ, reason: not valid java name */
        public final long m3481getDirectionUpRightEK5gGoQ() {
            return Key.DirectionUpRight;
        }

        /* renamed from: getDvr-EK5gGoQ, reason: not valid java name */
        public final long m3482getDvrEK5gGoQ() {
            return Key.Dvr;
        }

        /* renamed from: getE-EK5gGoQ, reason: not valid java name */
        public final long m3483getEEK5gGoQ() {
            return Key.E;
        }

        /* renamed from: getEight-EK5gGoQ, reason: not valid java name */
        public final long m3484getEightEK5gGoQ() {
            return Key.Eight;
        }

        /* renamed from: getEisu-EK5gGoQ, reason: not valid java name */
        public final long m3485getEisuEK5gGoQ() {
            return Key.Eisu;
        }

        /* renamed from: getEndCall-EK5gGoQ, reason: not valid java name */
        public final long m3486getEndCallEK5gGoQ() {
            return Key.EndCall;
        }

        /* renamed from: getEnter-EK5gGoQ, reason: not valid java name */
        public final long m3487getEnterEK5gGoQ() {
            return Key.Enter;
        }

        /* renamed from: getEnvelope-EK5gGoQ, reason: not valid java name */
        public final long m3488getEnvelopeEK5gGoQ() {
            return Key.Envelope;
        }

        /* renamed from: getEquals-EK5gGoQ, reason: not valid java name */
        public final long m3489getEqualsEK5gGoQ() {
            return Key.Equals;
        }

        /* renamed from: getEscape-EK5gGoQ, reason: not valid java name */
        public final long m3490getEscapeEK5gGoQ() {
            return Key.Escape;
        }

        /* renamed from: getF-EK5gGoQ, reason: not valid java name */
        public final long m3491getFEK5gGoQ() {
            return Key.F;
        }

        /* renamed from: getF1-EK5gGoQ, reason: not valid java name */
        public final long m3492getF1EK5gGoQ() {
            return Key.F1;
        }

        /* renamed from: getF10-EK5gGoQ, reason: not valid java name */
        public final long m3493getF10EK5gGoQ() {
            return Key.F10;
        }

        /* renamed from: getF11-EK5gGoQ, reason: not valid java name */
        public final long m3494getF11EK5gGoQ() {
            return Key.F11;
        }

        /* renamed from: getF12-EK5gGoQ, reason: not valid java name */
        public final long m3495getF12EK5gGoQ() {
            return Key.F12;
        }

        /* renamed from: getF2-EK5gGoQ, reason: not valid java name */
        public final long m3496getF2EK5gGoQ() {
            return Key.F2;
        }

        /* renamed from: getF3-EK5gGoQ, reason: not valid java name */
        public final long m3497getF3EK5gGoQ() {
            return Key.F3;
        }

        /* renamed from: getF4-EK5gGoQ, reason: not valid java name */
        public final long m3498getF4EK5gGoQ() {
            return Key.F4;
        }

        /* renamed from: getF5-EK5gGoQ, reason: not valid java name */
        public final long m3499getF5EK5gGoQ() {
            return Key.F5;
        }

        /* renamed from: getF6-EK5gGoQ, reason: not valid java name */
        public final long m3500getF6EK5gGoQ() {
            return Key.F6;
        }

        /* renamed from: getF7-EK5gGoQ, reason: not valid java name */
        public final long m3501getF7EK5gGoQ() {
            return Key.F7;
        }

        /* renamed from: getF8-EK5gGoQ, reason: not valid java name */
        public final long m3502getF8EK5gGoQ() {
            return Key.F8;
        }

        /* renamed from: getF9-EK5gGoQ, reason: not valid java name */
        public final long m3503getF9EK5gGoQ() {
            return Key.F9;
        }

        /* renamed from: getFive-EK5gGoQ, reason: not valid java name */
        public final long m3504getFiveEK5gGoQ() {
            return Key.Five;
        }

        /* renamed from: getFocus-EK5gGoQ, reason: not valid java name */
        public final long m3505getFocusEK5gGoQ() {
            return Key.Focus;
        }

        /* renamed from: getForward-EK5gGoQ, reason: not valid java name */
        public final long m3506getForwardEK5gGoQ() {
            return Key.Forward;
        }

        /* renamed from: getFour-EK5gGoQ, reason: not valid java name */
        public final long m3507getFourEK5gGoQ() {
            return Key.Four;
        }

        /* renamed from: getFunction-EK5gGoQ, reason: not valid java name */
        public final long m3508getFunctionEK5gGoQ() {
            return Key.Function;
        }

        /* renamed from: getG-EK5gGoQ, reason: not valid java name */
        public final long m3509getGEK5gGoQ() {
            return Key.G;
        }

        /* renamed from: getGrave-EK5gGoQ, reason: not valid java name */
        public final long m3510getGraveEK5gGoQ() {
            return Key.Grave;
        }

        /* renamed from: getGuide-EK5gGoQ, reason: not valid java name */
        public final long m3511getGuideEK5gGoQ() {
            return Key.Guide;
        }

        /* renamed from: getH-EK5gGoQ, reason: not valid java name */
        public final long m3512getHEK5gGoQ() {
            return Key.H;
        }

        /* renamed from: getHeadsetHook-EK5gGoQ, reason: not valid java name */
        public final long m3513getHeadsetHookEK5gGoQ() {
            return Key.HeadsetHook;
        }

        /* renamed from: getHelp-EK5gGoQ, reason: not valid java name */
        public final long m3514getHelpEK5gGoQ() {
            return Key.Help;
        }

        /* renamed from: getHenkan-EK5gGoQ, reason: not valid java name */
        public final long m3515getHenkanEK5gGoQ() {
            return Key.Henkan;
        }

        /* renamed from: getHome-EK5gGoQ, reason: not valid java name */
        public final long m3516getHomeEK5gGoQ() {
            return Key.Home;
        }

        /* renamed from: getI-EK5gGoQ, reason: not valid java name */
        public final long m3517getIEK5gGoQ() {
            return Key.I;
        }

        /* renamed from: getInfo-EK5gGoQ, reason: not valid java name */
        public final long m3518getInfoEK5gGoQ() {
            return Key.Info;
        }

        /* renamed from: getInsert-EK5gGoQ, reason: not valid java name */
        public final long m3519getInsertEK5gGoQ() {
            return Key.Insert;
        }

        /* renamed from: getJ-EK5gGoQ, reason: not valid java name */
        public final long m3520getJEK5gGoQ() {
            return Key.J;
        }

        /* renamed from: getK-EK5gGoQ, reason: not valid java name */
        public final long m3521getKEK5gGoQ() {
            return Key.K;
        }

        /* renamed from: getKana-EK5gGoQ, reason: not valid java name */
        public final long m3522getKanaEK5gGoQ() {
            return Key.Kana;
        }

        /* renamed from: getKatakanaHiragana-EK5gGoQ, reason: not valid java name */
        public final long m3523getKatakanaHiraganaEK5gGoQ() {
            return Key.KatakanaHiragana;
        }

        /* renamed from: getL-EK5gGoQ, reason: not valid java name */
        public final long m3524getLEK5gGoQ() {
            return Key.L;
        }

        /* renamed from: getLanguageSwitch-EK5gGoQ, reason: not valid java name */
        public final long m3525getLanguageSwitchEK5gGoQ() {
            return Key.LanguageSwitch;
        }

        /* renamed from: getLastChannel-EK5gGoQ, reason: not valid java name */
        public final long m3526getLastChannelEK5gGoQ() {
            return Key.LastChannel;
        }

        /* renamed from: getLeftBracket-EK5gGoQ, reason: not valid java name */
        public final long m3527getLeftBracketEK5gGoQ() {
            return Key.LeftBracket;
        }

        /* renamed from: getM-EK5gGoQ, reason: not valid java name */
        public final long m3528getMEK5gGoQ() {
            return Key.M;
        }

        /* renamed from: getMannerMode-EK5gGoQ, reason: not valid java name */
        public final long m3529getMannerModeEK5gGoQ() {
            return Key.MannerMode;
        }

        /* renamed from: getMediaAudioTrack-EK5gGoQ, reason: not valid java name */
        public final long m3530getMediaAudioTrackEK5gGoQ() {
            return Key.MediaAudioTrack;
        }

        /* renamed from: getMediaClose-EK5gGoQ, reason: not valid java name */
        public final long m3531getMediaCloseEK5gGoQ() {
            return Key.MediaClose;
        }

        /* renamed from: getMediaEject-EK5gGoQ, reason: not valid java name */
        public final long m3532getMediaEjectEK5gGoQ() {
            return Key.MediaEject;
        }

        /* renamed from: getMediaFastForward-EK5gGoQ, reason: not valid java name */
        public final long m3533getMediaFastForwardEK5gGoQ() {
            return Key.MediaFastForward;
        }

        /* renamed from: getMediaNext-EK5gGoQ, reason: not valid java name */
        public final long m3534getMediaNextEK5gGoQ() {
            return Key.MediaNext;
        }

        /* renamed from: getMediaPause-EK5gGoQ, reason: not valid java name */
        public final long m3535getMediaPauseEK5gGoQ() {
            return Key.MediaPause;
        }

        /* renamed from: getMediaPlay-EK5gGoQ, reason: not valid java name */
        public final long m3536getMediaPlayEK5gGoQ() {
            return Key.MediaPlay;
        }

        /* renamed from: getMediaPlayPause-EK5gGoQ, reason: not valid java name */
        public final long m3537getMediaPlayPauseEK5gGoQ() {
            return Key.MediaPlayPause;
        }

        /* renamed from: getMediaPrevious-EK5gGoQ, reason: not valid java name */
        public final long m3538getMediaPreviousEK5gGoQ() {
            return Key.MediaPrevious;
        }

        /* renamed from: getMediaRecord-EK5gGoQ, reason: not valid java name */
        public final long m3539getMediaRecordEK5gGoQ() {
            return Key.MediaRecord;
        }

        /* renamed from: getMediaRewind-EK5gGoQ, reason: not valid java name */
        public final long m3540getMediaRewindEK5gGoQ() {
            return Key.MediaRewind;
        }

        /* renamed from: getMediaSkipBackward-EK5gGoQ, reason: not valid java name */
        public final long m3541getMediaSkipBackwardEK5gGoQ() {
            return Key.MediaSkipBackward;
        }

        /* renamed from: getMediaSkipForward-EK5gGoQ, reason: not valid java name */
        public final long m3542getMediaSkipForwardEK5gGoQ() {
            return Key.MediaSkipForward;
        }

        /* renamed from: getMediaStepBackward-EK5gGoQ, reason: not valid java name */
        public final long m3543getMediaStepBackwardEK5gGoQ() {
            return Key.MediaStepBackward;
        }

        /* renamed from: getMediaStepForward-EK5gGoQ, reason: not valid java name */
        public final long m3544getMediaStepForwardEK5gGoQ() {
            return Key.MediaStepForward;
        }

        /* renamed from: getMediaStop-EK5gGoQ, reason: not valid java name */
        public final long m3545getMediaStopEK5gGoQ() {
            return Key.MediaStop;
        }

        /* renamed from: getMediaTopMenu-EK5gGoQ, reason: not valid java name */
        public final long m3546getMediaTopMenuEK5gGoQ() {
            return Key.MediaTopMenu;
        }

        /* renamed from: getMenu-EK5gGoQ, reason: not valid java name */
        public final long m3547getMenuEK5gGoQ() {
            return Key.Menu;
        }

        /* renamed from: getMetaLeft-EK5gGoQ, reason: not valid java name */
        public final long m3548getMetaLeftEK5gGoQ() {
            return Key.MetaLeft;
        }

        /* renamed from: getMetaRight-EK5gGoQ, reason: not valid java name */
        public final long m3549getMetaRightEK5gGoQ() {
            return Key.MetaRight;
        }

        /* renamed from: getMicrophoneMute-EK5gGoQ, reason: not valid java name */
        public final long m3550getMicrophoneMuteEK5gGoQ() {
            return Key.MicrophoneMute;
        }

        /* renamed from: getMinus-EK5gGoQ, reason: not valid java name */
        public final long m3551getMinusEK5gGoQ() {
            return Key.Minus;
        }

        /* renamed from: getMoveEnd-EK5gGoQ, reason: not valid java name */
        public final long m3552getMoveEndEK5gGoQ() {
            return Key.MoveEnd;
        }

        /* renamed from: getMoveHome-EK5gGoQ, reason: not valid java name */
        public final long m3553getMoveHomeEK5gGoQ() {
            return Key.MoveHome;
        }

        /* renamed from: getMuhenkan-EK5gGoQ, reason: not valid java name */
        public final long m3554getMuhenkanEK5gGoQ() {
            return Key.Muhenkan;
        }

        /* renamed from: getMultiply-EK5gGoQ, reason: not valid java name */
        public final long m3555getMultiplyEK5gGoQ() {
            return Key.Multiply;
        }

        /* renamed from: getMusic-EK5gGoQ, reason: not valid java name */
        public final long m3556getMusicEK5gGoQ() {
            return Key.Music;
        }

        /* renamed from: getN-EK5gGoQ, reason: not valid java name */
        public final long m3557getNEK5gGoQ() {
            return Key.N;
        }

        /* renamed from: getNavigateIn-EK5gGoQ, reason: not valid java name */
        public final long m3558getNavigateInEK5gGoQ() {
            return Key.NavigateIn;
        }

        /* renamed from: getNavigateNext-EK5gGoQ, reason: not valid java name */
        public final long m3559getNavigateNextEK5gGoQ() {
            return Key.NavigateNext;
        }

        /* renamed from: getNavigateOut-EK5gGoQ, reason: not valid java name */
        public final long m3560getNavigateOutEK5gGoQ() {
            return Key.NavigateOut;
        }

        /* renamed from: getNavigatePrevious-EK5gGoQ, reason: not valid java name */
        public final long m3561getNavigatePreviousEK5gGoQ() {
            return Key.NavigatePrevious;
        }

        /* renamed from: getNine-EK5gGoQ, reason: not valid java name */
        public final long m3562getNineEK5gGoQ() {
            return Key.Nine;
        }

        /* renamed from: getNotification-EK5gGoQ, reason: not valid java name */
        public final long m3563getNotificationEK5gGoQ() {
            return Key.Notification;
        }

        /* renamed from: getNumLock-EK5gGoQ, reason: not valid java name */
        public final long m3564getNumLockEK5gGoQ() {
            return Key.NumLock;
        }

        /* renamed from: getNumPad0-EK5gGoQ, reason: not valid java name */
        public final long m3565getNumPad0EK5gGoQ() {
            return Key.NumPad0;
        }

        /* renamed from: getNumPad1-EK5gGoQ, reason: not valid java name */
        public final long m3566getNumPad1EK5gGoQ() {
            return Key.NumPad1;
        }

        /* renamed from: getNumPad2-EK5gGoQ, reason: not valid java name */
        public final long m3567getNumPad2EK5gGoQ() {
            return Key.NumPad2;
        }

        /* renamed from: getNumPad3-EK5gGoQ, reason: not valid java name */
        public final long m3568getNumPad3EK5gGoQ() {
            return Key.NumPad3;
        }

        /* renamed from: getNumPad4-EK5gGoQ, reason: not valid java name */
        public final long m3569getNumPad4EK5gGoQ() {
            return Key.NumPad4;
        }

        /* renamed from: getNumPad5-EK5gGoQ, reason: not valid java name */
        public final long m3570getNumPad5EK5gGoQ() {
            return Key.NumPad5;
        }

        /* renamed from: getNumPad6-EK5gGoQ, reason: not valid java name */
        public final long m3571getNumPad6EK5gGoQ() {
            return Key.NumPad6;
        }

        /* renamed from: getNumPad7-EK5gGoQ, reason: not valid java name */
        public final long m3572getNumPad7EK5gGoQ() {
            return Key.NumPad7;
        }

        /* renamed from: getNumPad8-EK5gGoQ, reason: not valid java name */
        public final long m3573getNumPad8EK5gGoQ() {
            return Key.NumPad8;
        }

        /* renamed from: getNumPad9-EK5gGoQ, reason: not valid java name */
        public final long m3574getNumPad9EK5gGoQ() {
            return Key.NumPad9;
        }

        /* renamed from: getNumPadAdd-EK5gGoQ, reason: not valid java name */
        public final long m3575getNumPadAddEK5gGoQ() {
            return Key.NumPadAdd;
        }

        /* renamed from: getNumPadComma-EK5gGoQ, reason: not valid java name */
        public final long m3576getNumPadCommaEK5gGoQ() {
            return Key.NumPadComma;
        }

        /* renamed from: getNumPadDelete-EK5gGoQ, reason: not valid java name */
        public final long m3577getNumPadDeleteEK5gGoQ() {
            return Key.NumPadDelete;
        }

        /* renamed from: getNumPadDirectionDown-EK5gGoQ, reason: not valid java name */
        public final long m3578getNumPadDirectionDownEK5gGoQ() {
            return Key.NumPadDirectionDown;
        }

        /* renamed from: getNumPadDirectionLeft-EK5gGoQ, reason: not valid java name */
        public final long m3579getNumPadDirectionLeftEK5gGoQ() {
            return Key.NumPadDirectionLeft;
        }

        /* renamed from: getNumPadDirectionRight-EK5gGoQ, reason: not valid java name */
        public final long m3580getNumPadDirectionRightEK5gGoQ() {
            return Key.NumPadDirectionRight;
        }

        /* renamed from: getNumPadDirectionUp-EK5gGoQ, reason: not valid java name */
        public final long m3581getNumPadDirectionUpEK5gGoQ() {
            return Key.NumPadDirectionUp;
        }

        /* renamed from: getNumPadDivide-EK5gGoQ, reason: not valid java name */
        public final long m3582getNumPadDivideEK5gGoQ() {
            return Key.NumPadDivide;
        }

        /* renamed from: getNumPadDot-EK5gGoQ, reason: not valid java name */
        public final long m3583getNumPadDotEK5gGoQ() {
            return Key.NumPadDot;
        }

        /* renamed from: getNumPadEnter-EK5gGoQ, reason: not valid java name */
        public final long m3584getNumPadEnterEK5gGoQ() {
            return Key.NumPadEnter;
        }

        /* renamed from: getNumPadEquals-EK5gGoQ, reason: not valid java name */
        public final long m3585getNumPadEqualsEK5gGoQ() {
            return Key.NumPadEquals;
        }

        /* renamed from: getNumPadInsert-EK5gGoQ, reason: not valid java name */
        public final long m3586getNumPadInsertEK5gGoQ() {
            return Key.NumPadInsert;
        }

        /* renamed from: getNumPadLeftParenthesis-EK5gGoQ, reason: not valid java name */
        public final long m3587getNumPadLeftParenthesisEK5gGoQ() {
            return Key.NumPadLeftParenthesis;
        }

        /* renamed from: getNumPadMoveEnd-EK5gGoQ, reason: not valid java name */
        public final long m3588getNumPadMoveEndEK5gGoQ() {
            return Key.NumPadMoveEnd;
        }

        /* renamed from: getNumPadMoveHome-EK5gGoQ, reason: not valid java name */
        public final long m3589getNumPadMoveHomeEK5gGoQ() {
            return Key.NumPadMoveHome;
        }

        /* renamed from: getNumPadMultiply-EK5gGoQ, reason: not valid java name */
        public final long m3590getNumPadMultiplyEK5gGoQ() {
            return Key.NumPadMultiply;
        }

        /* renamed from: getNumPadPageDown-EK5gGoQ, reason: not valid java name */
        public final long m3591getNumPadPageDownEK5gGoQ() {
            return Key.NumPadPageDown;
        }

        /* renamed from: getNumPadPageUp-EK5gGoQ, reason: not valid java name */
        public final long m3592getNumPadPageUpEK5gGoQ() {
            return Key.NumPadPageUp;
        }

        /* renamed from: getNumPadRightParenthesis-EK5gGoQ, reason: not valid java name */
        public final long m3593getNumPadRightParenthesisEK5gGoQ() {
            return Key.NumPadRightParenthesis;
        }

        /* renamed from: getNumPadSubtract-EK5gGoQ, reason: not valid java name */
        public final long m3594getNumPadSubtractEK5gGoQ() {
            return Key.NumPadSubtract;
        }

        /* renamed from: getNumber-EK5gGoQ, reason: not valid java name */
        public final long m3595getNumberEK5gGoQ() {
            return Key.Number;
        }

        /* renamed from: getO-EK5gGoQ, reason: not valid java name */
        public final long m3596getOEK5gGoQ() {
            return Key.O;
        }

        /* renamed from: getOne-EK5gGoQ, reason: not valid java name */
        public final long m3597getOneEK5gGoQ() {
            return Key.One;
        }

        /* renamed from: getP-EK5gGoQ, reason: not valid java name */
        public final long m3598getPEK5gGoQ() {
            return Key.P;
        }

        /* renamed from: getPageDown-EK5gGoQ, reason: not valid java name */
        public final long m3599getPageDownEK5gGoQ() {
            return Key.PageDown;
        }

        /* renamed from: getPageUp-EK5gGoQ, reason: not valid java name */
        public final long m3600getPageUpEK5gGoQ() {
            return Key.PageUp;
        }

        /* renamed from: getPairing-EK5gGoQ, reason: not valid java name */
        public final long m3601getPairingEK5gGoQ() {
            return Key.Pairing;
        }

        /* renamed from: getPaste-EK5gGoQ, reason: not valid java name */
        public final long m3602getPasteEK5gGoQ() {
            return Key.Paste;
        }

        /* renamed from: getPeriod-EK5gGoQ, reason: not valid java name */
        public final long m3603getPeriodEK5gGoQ() {
            return Key.Period;
        }

        /* renamed from: getPictureSymbols-EK5gGoQ, reason: not valid java name */
        public final long m3604getPictureSymbolsEK5gGoQ() {
            return Key.PictureSymbols;
        }

        /* renamed from: getPlus-EK5gGoQ, reason: not valid java name */
        public final long m3605getPlusEK5gGoQ() {
            return Key.Plus;
        }

        /* renamed from: getPound-EK5gGoQ, reason: not valid java name */
        public final long m3606getPoundEK5gGoQ() {
            return Key.Pound;
        }

        /* renamed from: getPower-EK5gGoQ, reason: not valid java name */
        public final long m3607getPowerEK5gGoQ() {
            return Key.Power;
        }

        /* renamed from: getPrintScreen-EK5gGoQ, reason: not valid java name */
        public final long m3608getPrintScreenEK5gGoQ() {
            return Key.PrintScreen;
        }

        /* renamed from: getProfileSwitch-EK5gGoQ, reason: not valid java name */
        public final long m3609getProfileSwitchEK5gGoQ() {
            return Key.ProfileSwitch;
        }

        /* renamed from: getProgramBlue-EK5gGoQ, reason: not valid java name */
        public final long m3610getProgramBlueEK5gGoQ() {
            return Key.ProgramBlue;
        }

        /* renamed from: getProgramGreen-EK5gGoQ, reason: not valid java name */
        public final long m3611getProgramGreenEK5gGoQ() {
            return Key.ProgramGreen;
        }

        /* renamed from: getProgramRed-EK5gGoQ, reason: not valid java name */
        public final long m3612getProgramRedEK5gGoQ() {
            return Key.ProgramRed;
        }

        /* renamed from: getProgramYellow-EK5gGoQ, reason: not valid java name */
        public final long m3613getProgramYellowEK5gGoQ() {
            return Key.ProgramYellow;
        }

        /* renamed from: getQ-EK5gGoQ, reason: not valid java name */
        public final long m3614getQEK5gGoQ() {
            return Key.Q;
        }

        /* renamed from: getR-EK5gGoQ, reason: not valid java name */
        public final long m3615getREK5gGoQ() {
            return Key.R;
        }

        /* renamed from: getRefresh-EK5gGoQ, reason: not valid java name */
        public final long m3616getRefreshEK5gGoQ() {
            return Key.Refresh;
        }

        /* renamed from: getRightBracket-EK5gGoQ, reason: not valid java name */
        public final long m3617getRightBracketEK5gGoQ() {
            return Key.RightBracket;
        }

        /* renamed from: getRo-EK5gGoQ, reason: not valid java name */
        public final long m3618getRoEK5gGoQ() {
            return Key.Ro;
        }

        /* renamed from: getS-EK5gGoQ, reason: not valid java name */
        public final long m3619getSEK5gGoQ() {
            return Key.S;
        }

        /* renamed from: getScrollLock-EK5gGoQ, reason: not valid java name */
        public final long m3620getScrollLockEK5gGoQ() {
            return Key.ScrollLock;
        }

        /* renamed from: getSearch-EK5gGoQ, reason: not valid java name */
        public final long m3621getSearchEK5gGoQ() {
            return Key.Search;
        }

        /* renamed from: getSemicolon-EK5gGoQ, reason: not valid java name */
        public final long m3622getSemicolonEK5gGoQ() {
            return Key.Semicolon;
        }

        /* renamed from: getSetTopBoxInput-EK5gGoQ, reason: not valid java name */
        public final long m3623getSetTopBoxInputEK5gGoQ() {
            return Key.SetTopBoxInput;
        }

        /* renamed from: getSetTopBoxPower-EK5gGoQ, reason: not valid java name */
        public final long m3624getSetTopBoxPowerEK5gGoQ() {
            return Key.SetTopBoxPower;
        }

        /* renamed from: getSettings-EK5gGoQ, reason: not valid java name */
        public final long m3625getSettingsEK5gGoQ() {
            return Key.Settings;
        }

        /* renamed from: getSeven-EK5gGoQ, reason: not valid java name */
        public final long m3626getSevenEK5gGoQ() {
            return Key.Seven;
        }

        /* renamed from: getShiftLeft-EK5gGoQ, reason: not valid java name */
        public final long m3627getShiftLeftEK5gGoQ() {
            return Key.ShiftLeft;
        }

        /* renamed from: getShiftRight-EK5gGoQ, reason: not valid java name */
        public final long m3628getShiftRightEK5gGoQ() {
            return Key.ShiftRight;
        }

        /* renamed from: getSix-EK5gGoQ, reason: not valid java name */
        public final long m3629getSixEK5gGoQ() {
            return Key.Six;
        }

        /* renamed from: getSlash-EK5gGoQ, reason: not valid java name */
        public final long m3630getSlashEK5gGoQ() {
            return Key.Slash;
        }

        /* renamed from: getSleep-EK5gGoQ, reason: not valid java name */
        public final long m3631getSleepEK5gGoQ() {
            return Key.Sleep;
        }

        /* renamed from: getSoftLeft-EK5gGoQ, reason: not valid java name */
        public final long m3632getSoftLeftEK5gGoQ() {
            return Key.SoftLeft;
        }

        /* renamed from: getSoftRight-EK5gGoQ, reason: not valid java name */
        public final long m3633getSoftRightEK5gGoQ() {
            return Key.SoftRight;
        }

        /* renamed from: getSoftSleep-EK5gGoQ, reason: not valid java name */
        public final long m3634getSoftSleepEK5gGoQ() {
            return Key.SoftSleep;
        }

        /* renamed from: getSpacebar-EK5gGoQ, reason: not valid java name */
        public final long m3635getSpacebarEK5gGoQ() {
            return Key.Spacebar;
        }

        /* renamed from: getStem1-EK5gGoQ, reason: not valid java name */
        public final long m3636getStem1EK5gGoQ() {
            return Key.Stem1;
        }

        /* renamed from: getStem2-EK5gGoQ, reason: not valid java name */
        public final long m3637getStem2EK5gGoQ() {
            return Key.Stem2;
        }

        /* renamed from: getStem3-EK5gGoQ, reason: not valid java name */
        public final long m3638getStem3EK5gGoQ() {
            return Key.Stem3;
        }

        /* renamed from: getStemPrimary-EK5gGoQ, reason: not valid java name */
        public final long m3639getStemPrimaryEK5gGoQ() {
            return Key.StemPrimary;
        }

        /* renamed from: getSwitchCharset-EK5gGoQ, reason: not valid java name */
        public final long m3640getSwitchCharsetEK5gGoQ() {
            return Key.SwitchCharset;
        }

        /* renamed from: getSymbol-EK5gGoQ, reason: not valid java name */
        public final long m3641getSymbolEK5gGoQ() {
            return Key.Symbol;
        }

        /* renamed from: getSystemHome-EK5gGoQ, reason: not valid java name */
        public final long m3642getSystemHomeEK5gGoQ() {
            return Key.SystemHome;
        }

        /* renamed from: getSystemNavigationDown-EK5gGoQ, reason: not valid java name */
        public final long m3643getSystemNavigationDownEK5gGoQ() {
            return Key.SystemNavigationDown;
        }

        /* renamed from: getSystemNavigationLeft-EK5gGoQ, reason: not valid java name */
        public final long m3644getSystemNavigationLeftEK5gGoQ() {
            return Key.SystemNavigationLeft;
        }

        /* renamed from: getSystemNavigationRight-EK5gGoQ, reason: not valid java name */
        public final long m3645getSystemNavigationRightEK5gGoQ() {
            return Key.SystemNavigationRight;
        }

        /* renamed from: getSystemNavigationUp-EK5gGoQ, reason: not valid java name */
        public final long m3646getSystemNavigationUpEK5gGoQ() {
            return Key.SystemNavigationUp;
        }

        /* renamed from: getT-EK5gGoQ, reason: not valid java name */
        public final long m3647getTEK5gGoQ() {
            return Key.T;
        }

        /* renamed from: getTab-EK5gGoQ, reason: not valid java name */
        public final long m3648getTabEK5gGoQ() {
            return Key.Tab;
        }

        /* renamed from: getThree-EK5gGoQ, reason: not valid java name */
        public final long m3649getThreeEK5gGoQ() {
            return Key.Three;
        }

        /* renamed from: getThumbsDown-EK5gGoQ, reason: not valid java name */
        public final long m3650getThumbsDownEK5gGoQ() {
            return Key.ThumbsDown;
        }

        /* renamed from: getThumbsUp-EK5gGoQ, reason: not valid java name */
        public final long m3651getThumbsUpEK5gGoQ() {
            return Key.ThumbsUp;
        }

        /* renamed from: getToggle2D3D-EK5gGoQ, reason: not valid java name */
        public final long m3652getToggle2D3DEK5gGoQ() {
            return Key.Toggle2D3D;
        }

        /* renamed from: getTv-EK5gGoQ, reason: not valid java name */
        public final long m3653getTvEK5gGoQ() {
            return Key.Tv;
        }

        /* renamed from: getTvAntennaCable-EK5gGoQ, reason: not valid java name */
        public final long m3654getTvAntennaCableEK5gGoQ() {
            return Key.TvAntennaCable;
        }

        /* renamed from: getTvAudioDescription-EK5gGoQ, reason: not valid java name */
        public final long m3655getTvAudioDescriptionEK5gGoQ() {
            return Key.TvAudioDescription;
        }

        /* renamed from: getTvAudioDescriptionMixingVolumeDown-EK5gGoQ, reason: not valid java name */
        public final long m3656getTvAudioDescriptionMixingVolumeDownEK5gGoQ() {
            return Key.TvAudioDescriptionMixingVolumeDown;
        }

        /* renamed from: getTvAudioDescriptionMixingVolumeUp-EK5gGoQ, reason: not valid java name */
        public final long m3657getTvAudioDescriptionMixingVolumeUpEK5gGoQ() {
            return Key.TvAudioDescriptionMixingVolumeUp;
        }

        /* renamed from: getTvContentsMenu-EK5gGoQ, reason: not valid java name */
        public final long m3658getTvContentsMenuEK5gGoQ() {
            return Key.TvContentsMenu;
        }

        /* renamed from: getTvDataService-EK5gGoQ, reason: not valid java name */
        public final long m3659getTvDataServiceEK5gGoQ() {
            return Key.TvDataService;
        }

        /* renamed from: getTvInput-EK5gGoQ, reason: not valid java name */
        public final long m3660getTvInputEK5gGoQ() {
            return Key.TvInput;
        }

        /* renamed from: getTvInputComponent1-EK5gGoQ, reason: not valid java name */
        public final long m3661getTvInputComponent1EK5gGoQ() {
            return Key.TvInputComponent1;
        }

        /* renamed from: getTvInputComponent2-EK5gGoQ, reason: not valid java name */
        public final long m3662getTvInputComponent2EK5gGoQ() {
            return Key.TvInputComponent2;
        }

        /* renamed from: getTvInputComposite1-EK5gGoQ, reason: not valid java name */
        public final long m3663getTvInputComposite1EK5gGoQ() {
            return Key.TvInputComposite1;
        }

        /* renamed from: getTvInputComposite2-EK5gGoQ, reason: not valid java name */
        public final long m3664getTvInputComposite2EK5gGoQ() {
            return Key.TvInputComposite2;
        }

        /* renamed from: getTvInputHdmi1-EK5gGoQ, reason: not valid java name */
        public final long m3665getTvInputHdmi1EK5gGoQ() {
            return Key.TvInputHdmi1;
        }

        /* renamed from: getTvInputHdmi2-EK5gGoQ, reason: not valid java name */
        public final long m3666getTvInputHdmi2EK5gGoQ() {
            return Key.TvInputHdmi2;
        }

        /* renamed from: getTvInputHdmi3-EK5gGoQ, reason: not valid java name */
        public final long m3667getTvInputHdmi3EK5gGoQ() {
            return Key.TvInputHdmi3;
        }

        /* renamed from: getTvInputHdmi4-EK5gGoQ, reason: not valid java name */
        public final long m3668getTvInputHdmi4EK5gGoQ() {
            return Key.TvInputHdmi4;
        }

        /* renamed from: getTvInputVga1-EK5gGoQ, reason: not valid java name */
        public final long m3669getTvInputVga1EK5gGoQ() {
            return Key.TvInputVga1;
        }

        /* renamed from: getTvMediaContextMenu-EK5gGoQ, reason: not valid java name */
        public final long m3670getTvMediaContextMenuEK5gGoQ() {
            return Key.TvMediaContextMenu;
        }

        /* renamed from: getTvNetwork-EK5gGoQ, reason: not valid java name */
        public final long m3671getTvNetworkEK5gGoQ() {
            return Key.TvNetwork;
        }

        /* renamed from: getTvNumberEntry-EK5gGoQ, reason: not valid java name */
        public final long m3672getTvNumberEntryEK5gGoQ() {
            return Key.TvNumberEntry;
        }

        /* renamed from: getTvPower-EK5gGoQ, reason: not valid java name */
        public final long m3673getTvPowerEK5gGoQ() {
            return Key.TvPower;
        }

        /* renamed from: getTvRadioService-EK5gGoQ, reason: not valid java name */
        public final long m3674getTvRadioServiceEK5gGoQ() {
            return Key.TvRadioService;
        }

        /* renamed from: getTvSatellite-EK5gGoQ, reason: not valid java name */
        public final long m3675getTvSatelliteEK5gGoQ() {
            return Key.TvSatellite;
        }

        /* renamed from: getTvSatelliteBs-EK5gGoQ, reason: not valid java name */
        public final long m3676getTvSatelliteBsEK5gGoQ() {
            return Key.TvSatelliteBs;
        }

        /* renamed from: getTvSatelliteCs-EK5gGoQ, reason: not valid java name */
        public final long m3677getTvSatelliteCsEK5gGoQ() {
            return Key.TvSatelliteCs;
        }

        /* renamed from: getTvSatelliteService-EK5gGoQ, reason: not valid java name */
        public final long m3678getTvSatelliteServiceEK5gGoQ() {
            return Key.TvSatelliteService;
        }

        /* renamed from: getTvTeletext-EK5gGoQ, reason: not valid java name */
        public final long m3679getTvTeletextEK5gGoQ() {
            return Key.TvTeletext;
        }

        /* renamed from: getTvTerrestrialAnalog-EK5gGoQ, reason: not valid java name */
        public final long m3680getTvTerrestrialAnalogEK5gGoQ() {
            return Key.TvTerrestrialAnalog;
        }

        /* renamed from: getTvTerrestrialDigital-EK5gGoQ, reason: not valid java name */
        public final long m3681getTvTerrestrialDigitalEK5gGoQ() {
            return Key.TvTerrestrialDigital;
        }

        /* renamed from: getTvTimerProgramming-EK5gGoQ, reason: not valid java name */
        public final long m3682getTvTimerProgrammingEK5gGoQ() {
            return Key.TvTimerProgramming;
        }

        /* renamed from: getTvZoomMode-EK5gGoQ, reason: not valid java name */
        public final long m3683getTvZoomModeEK5gGoQ() {
            return Key.TvZoomMode;
        }

        /* renamed from: getTwo-EK5gGoQ, reason: not valid java name */
        public final long m3684getTwoEK5gGoQ() {
            return Key.Two;
        }

        /* renamed from: getU-EK5gGoQ, reason: not valid java name */
        public final long m3685getUEK5gGoQ() {
            return Key.U;
        }

        /* renamed from: getUnknown-EK5gGoQ, reason: not valid java name */
        public final long m3686getUnknownEK5gGoQ() {
            return Key.Unknown;
        }

        /* renamed from: getV-EK5gGoQ, reason: not valid java name */
        public final long m3687getVEK5gGoQ() {
            return Key.V;
        }

        /* renamed from: getVoiceAssist-EK5gGoQ, reason: not valid java name */
        public final long m3688getVoiceAssistEK5gGoQ() {
            return Key.VoiceAssist;
        }

        /* renamed from: getVolumeDown-EK5gGoQ, reason: not valid java name */
        public final long m3689getVolumeDownEK5gGoQ() {
            return Key.VolumeDown;
        }

        /* renamed from: getVolumeMute-EK5gGoQ, reason: not valid java name */
        public final long m3690getVolumeMuteEK5gGoQ() {
            return Key.VolumeMute;
        }

        /* renamed from: getVolumeUp-EK5gGoQ, reason: not valid java name */
        public final long m3691getVolumeUpEK5gGoQ() {
            return Key.VolumeUp;
        }

        /* renamed from: getW-EK5gGoQ, reason: not valid java name */
        public final long m3692getWEK5gGoQ() {
            return Key.W;
        }

        /* renamed from: getWakeUp-EK5gGoQ, reason: not valid java name */
        public final long m3693getWakeUpEK5gGoQ() {
            return Key.WakeUp;
        }

        /* renamed from: getWindow-EK5gGoQ, reason: not valid java name */
        public final long m3694getWindowEK5gGoQ() {
            return Key.Window;
        }

        /* renamed from: getX-EK5gGoQ, reason: not valid java name */
        public final long m3695getXEK5gGoQ() {
            return Key.X;
        }

        /* renamed from: getY-EK5gGoQ, reason: not valid java name */
        public final long m3696getYEK5gGoQ() {
            return Key.Y;
        }

        /* renamed from: getYen-EK5gGoQ, reason: not valid java name */
        public final long m3697getYenEK5gGoQ() {
            return Key.Yen;
        }

        /* renamed from: getZ-EK5gGoQ, reason: not valid java name */
        public final long m3698getZEK5gGoQ() {
            return Key.Z;
        }

        /* renamed from: getZenkakuHankaru-EK5gGoQ, reason: not valid java name */
        public final long m3699getZenkakuHankaruEK5gGoQ() {
            return Key.ZenkakuHankaru;
        }

        /* renamed from: getZero-EK5gGoQ, reason: not valid java name */
        public final long m3700getZeroEK5gGoQ() {
            return Key.Zero;
        }

        /* renamed from: getZoomIn-EK5gGoQ, reason: not valid java name */
        public final long m3701getZoomInEK5gGoQ() {
            return Key.ZoomIn;
        }

        /* renamed from: getZoomOut-EK5gGoQ, reason: not valid java name */
        public final long m3702getZoomOutEK5gGoQ() {
            return Key.ZoomOut;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Key m3401boximpl(long j) {
        Key key = new Key();
        key.keyCode = j;
        VarHandle.storeStoreFence();
        return key;
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3402equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3403toStringimpl(long j) {
        return MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "Key code: ");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Key) && this.keyCode == ((Key) obj).keyCode;
    }

    public final long getKeyCode() {
        return this.keyCode;
    }

    public final int hashCode() {
        return Long.hashCode(this.keyCode);
    }

    public String toString() {
        return m3403toStringimpl(this.keyCode);
    }
}
