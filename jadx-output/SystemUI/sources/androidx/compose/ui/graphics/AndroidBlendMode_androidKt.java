package androidx.compose.ui.graphics;

import android.graphics.PorterDuff;
import androidx.car.app.navigation.model.Maneuver;
import androidx.compose.ui.graphics.BlendMode;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AndroidBlendMode_androidKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[android.graphics.BlendMode.values().length];
            try {
                iArr[android.graphics.BlendMode.CLEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[android.graphics.BlendMode.SRC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[android.graphics.BlendMode.DST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[android.graphics.BlendMode.SRC_OVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[android.graphics.BlendMode.DST_OVER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[android.graphics.BlendMode.SRC_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[android.graphics.BlendMode.DST_IN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[android.graphics.BlendMode.SRC_OUT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[android.graphics.BlendMode.DST_OUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[android.graphics.BlendMode.SRC_ATOP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[android.graphics.BlendMode.DST_ATOP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[android.graphics.BlendMode.XOR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[android.graphics.BlendMode.PLUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[android.graphics.BlendMode.MODULATE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[android.graphics.BlendMode.SCREEN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[android.graphics.BlendMode.OVERLAY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[android.graphics.BlendMode.DARKEN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[android.graphics.BlendMode.LIGHTEN.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[android.graphics.BlendMode.COLOR_DODGE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[android.graphics.BlendMode.COLOR_BURN.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[android.graphics.BlendMode.HARD_LIGHT.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[android.graphics.BlendMode.SOFT_LIGHT.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[android.graphics.BlendMode.DIFFERENCE.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[android.graphics.BlendMode.EXCLUSION.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[android.graphics.BlendMode.MULTIPLY.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[android.graphics.BlendMode.HUE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[android.graphics.BlendMode.SATURATION.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[android.graphics.BlendMode.COLOR.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[android.graphics.BlendMode.LUMINOSITY.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: toAndroidBlendMode-s9anfk8, reason: not valid java name */
    public static final android.graphics.BlendMode m2883toAndroidBlendModes9anfk8(int i) {
        BlendMode.Companion companion = BlendMode.Companion;
        return i == companion.m2939getClear0nO6VwU() ? android.graphics.BlendMode.CLEAR : i == companion.m2962getSrc0nO6VwU() ? android.graphics.BlendMode.SRC : i == companion.m2945getDst0nO6VwU() ? android.graphics.BlendMode.DST : i == companion.m2966getSrcOver0nO6VwU() ? android.graphics.BlendMode.SRC_OVER : i == companion.m2949getDstOver0nO6VwU() ? android.graphics.BlendMode.DST_OVER : i == companion.m2964getSrcIn0nO6VwU() ? android.graphics.BlendMode.SRC_IN : i == companion.m2947getDstIn0nO6VwU() ? android.graphics.BlendMode.DST_IN : i == companion.m2965getSrcOut0nO6VwU() ? android.graphics.BlendMode.SRC_OUT : i == companion.m2948getDstOut0nO6VwU() ? android.graphics.BlendMode.DST_OUT : i == companion.m2963getSrcAtop0nO6VwU() ? android.graphics.BlendMode.SRC_ATOP : i == companion.m2946getDstAtop0nO6VwU() ? android.graphics.BlendMode.DST_ATOP : i == companion.m2967getXor0nO6VwU() ? android.graphics.BlendMode.XOR : i == companion.m2958getPlus0nO6VwU() ? android.graphics.BlendMode.PLUS : i == companion.m2955getModulate0nO6VwU() ? android.graphics.BlendMode.MODULATE : i == companion.m2960getScreen0nO6VwU() ? android.graphics.BlendMode.SCREEN : i == companion.m2957getOverlay0nO6VwU() ? android.graphics.BlendMode.OVERLAY : i == companion.m2943getDarken0nO6VwU() ? android.graphics.BlendMode.DARKEN : i == companion.m2953getLighten0nO6VwU() ? android.graphics.BlendMode.LIGHTEN : i == companion.m2942getColorDodge0nO6VwU() ? android.graphics.BlendMode.COLOR_DODGE : i == companion.m2941getColorBurn0nO6VwU() ? android.graphics.BlendMode.COLOR_BURN : i == companion.m2951getHardlight0nO6VwU() ? android.graphics.BlendMode.HARD_LIGHT : i == companion.m2961getSoftlight0nO6VwU() ? android.graphics.BlendMode.SOFT_LIGHT : i == companion.m2944getDifference0nO6VwU() ? android.graphics.BlendMode.DIFFERENCE : i == companion.m2950getExclusion0nO6VwU() ? android.graphics.BlendMode.EXCLUSION : i == companion.m2956getMultiply0nO6VwU() ? android.graphics.BlendMode.MULTIPLY : i == companion.m2952getHue0nO6VwU() ? android.graphics.BlendMode.HUE : i == companion.m2959getSaturation0nO6VwU() ? android.graphics.BlendMode.SATURATION : i == companion.m2940getColor0nO6VwU() ? android.graphics.BlendMode.COLOR : i == companion.m2954getLuminosity0nO6VwU() ? android.graphics.BlendMode.LUMINOSITY : android.graphics.BlendMode.SRC_OVER;
    }

    public static final int toComposeBlendMode(android.graphics.BlendMode blendMode) {
        switch (WhenMappings.$EnumSwitchMapping$0[blendMode.ordinal()]) {
            case 1:
                return BlendMode.Companion.m2939getClear0nO6VwU();
            case 2:
                return BlendMode.Companion.m2962getSrc0nO6VwU();
            case 3:
                return BlendMode.Companion.m2945getDst0nO6VwU();
            case 4:
                return BlendMode.Companion.m2966getSrcOver0nO6VwU();
            case 5:
                return BlendMode.Companion.m2949getDstOver0nO6VwU();
            case 6:
                return BlendMode.Companion.m2964getSrcIn0nO6VwU();
            case 7:
                return BlendMode.Companion.m2947getDstIn0nO6VwU();
            case 8:
                return BlendMode.Companion.m2965getSrcOut0nO6VwU();
            case 9:
                return BlendMode.Companion.m2948getDstOut0nO6VwU();
            case 10:
                return BlendMode.Companion.m2963getSrcAtop0nO6VwU();
            case 11:
                return BlendMode.Companion.m2946getDstAtop0nO6VwU();
            case 12:
                return BlendMode.Companion.m2967getXor0nO6VwU();
            case 13:
                return BlendMode.Companion.m2958getPlus0nO6VwU();
            case 14:
                return BlendMode.Companion.m2955getModulate0nO6VwU();
            case 15:
                return BlendMode.Companion.m2960getScreen0nO6VwU();
            case 16:
                return BlendMode.Companion.m2957getOverlay0nO6VwU();
            case 17:
                return BlendMode.Companion.m2943getDarken0nO6VwU();
            case 18:
                return BlendMode.Companion.m2953getLighten0nO6VwU();
            case 19:
                return BlendMode.Companion.m2942getColorDodge0nO6VwU();
            case 20:
                return BlendMode.Companion.m2941getColorBurn0nO6VwU();
            case 21:
                return BlendMode.Companion.m2951getHardlight0nO6VwU();
            case 22:
                return BlendMode.Companion.m2961getSoftlight0nO6VwU();
            case 23:
                return BlendMode.Companion.m2944getDifference0nO6VwU();
            case 24:
                return BlendMode.Companion.m2950getExclusion0nO6VwU();
            case 25:
                return BlendMode.Companion.m2956getMultiply0nO6VwU();
            case 26:
                return BlendMode.Companion.m2952getHue0nO6VwU();
            case 27:
                return BlendMode.Companion.m2959getSaturation0nO6VwU();
            case 28:
                return BlendMode.Companion.m2940getColor0nO6VwU();
            case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                return BlendMode.Companion.m2954getLuminosity0nO6VwU();
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0;
        }
    }

    /* renamed from: toPorterDuffMode-s9anfk8, reason: not valid java name */
    public static final PorterDuff.Mode m2884toPorterDuffModes9anfk8(int i) {
        BlendMode.Companion companion = BlendMode.Companion;
        return i == companion.m2939getClear0nO6VwU() ? PorterDuff.Mode.CLEAR : i == companion.m2962getSrc0nO6VwU() ? PorterDuff.Mode.SRC : i == companion.m2945getDst0nO6VwU() ? PorterDuff.Mode.DST : i == companion.m2966getSrcOver0nO6VwU() ? PorterDuff.Mode.SRC_OVER : i == companion.m2949getDstOver0nO6VwU() ? PorterDuff.Mode.DST_OVER : i == companion.m2964getSrcIn0nO6VwU() ? PorterDuff.Mode.SRC_IN : i == companion.m2947getDstIn0nO6VwU() ? PorterDuff.Mode.DST_IN : i == companion.m2965getSrcOut0nO6VwU() ? PorterDuff.Mode.SRC_OUT : i == companion.m2948getDstOut0nO6VwU() ? PorterDuff.Mode.DST_OUT : i == companion.m2963getSrcAtop0nO6VwU() ? PorterDuff.Mode.SRC_ATOP : i == companion.m2946getDstAtop0nO6VwU() ? PorterDuff.Mode.DST_ATOP : i == companion.m2967getXor0nO6VwU() ? PorterDuff.Mode.XOR : i == companion.m2958getPlus0nO6VwU() ? PorterDuff.Mode.ADD : i == companion.m2960getScreen0nO6VwU() ? PorterDuff.Mode.SCREEN : i == companion.m2957getOverlay0nO6VwU() ? PorterDuff.Mode.OVERLAY : i == companion.m2943getDarken0nO6VwU() ? PorterDuff.Mode.DARKEN : i == companion.m2953getLighten0nO6VwU() ? PorterDuff.Mode.LIGHTEN : i == companion.m2955getModulate0nO6VwU() ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }
}
