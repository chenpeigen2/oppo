package androidx.compose.material3;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.tokens.SliderTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.LayoutModifierKt;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliderDefaults {
    public static final SliderDefaults INSTANCE = new SliderDefaults();
    public static final float TickSize;
    public static final float TrackStopIndicatorSize;
    private static final Path trackPath;

    static {
        SliderTokens sliderTokens = SliderTokens.INSTANCE;
        TrackStopIndicatorSize = sliderTokens.m2439getStopIndicatorSizeD9Ej5fM();
        TickSize = sliderTokens.m2439getStopIndicatorSizeD9Ej5fM();
        trackPath = AndroidPath_androidKt.Path();
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x045e  */
    /* renamed from: drawTrack-GVD57ws, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m1611drawTrackGVD57ws(androidx.compose.ui.graphics.drawscope.DrawScope r31, float[] r32, float r33, float r34, long r35, long r37, long r39, long r41, float r43, float r44, float r45, float r46, float r47, float r48, float r49, kotlin.jvm.functions.Function2 r50, kotlin.jvm.functions.Function3 r51, boolean r52, boolean r53, androidx.compose.foundation.gestures.Orientation r54, boolean r55) {
        /*
            Method dump skipped, instructions count: 1297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderDefaults.m1611drawTrackGVD57ws(androidx.compose.ui.graphics.drawscope.DrawScope, float[], float, float, long, long, long, long, float, float, float, float, float, float, float, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, boolean, boolean, androidx.compose.foundation.gestures.Orientation, boolean):void");
    }

    /* renamed from: drawTrackPath-zXTsYAs, reason: not valid java name */
    public static void m1612drawTrackPathzXTsYAs(DrawScope drawScope, Orientation orientation, long j, long j2, long j3, float f, float f2) {
        RoundRect roundRectM2867RoundRectZAM2FJo;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L);
        long jFloatToRawIntBits2 = (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
        if (orientation == Orientation.Vertical) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
            roundRectM2867RoundRectZAM2FJo = RoundRectKt.m2867RoundRectZAM2FJo(RectKt.m2861Recttz77jQw(j, (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits2);
        } else {
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32));
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L));
            roundRectM2867RoundRectZAM2FJo = RoundRectKt.m2867RoundRectZAM2FJo(RectKt.m2861Recttz77jQw(j, (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32)), jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits2, jFloatToRawIntBits);
        }
        Path path = trackPath;
        path.addRoundRect(roundRectM2867RoundRectZAM2FJo, Path.Direction.CounterClockwise);
        DrawScope.m3251drawPathLG529CI$default(drawScope, path, j3, null, 0, 60);
        ((AndroidPath) path).rewind();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010f  */
    /* renamed from: CenteredTrack-7LSsfP0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1613CenteredTrack7LSsfP0(androidx.compose.material3.SliderState r24, androidx.compose.ui.Modifier r25, boolean r26, androidx.compose.material3.SliderColors r27, kotlin.jvm.functions.Function2 r28, kotlin.jvm.functions.Function3 r29, float r30, float r31, float r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderDefaults.m1613CenteredTrack7LSsfP0(androidx.compose.material3.SliderState, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.SliderColors, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, float, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013a  */
    /* renamed from: Thumb-9LiSoMs, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1614Thumb9LiSoMs(androidx.compose.foundation.interaction.MutableInteractionSource r19, androidx.compose.ui.Modifier r20, androidx.compose.material3.SliderColors r21, boolean r22, long r23, androidx.compose.runtime.Composer r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderDefaults.m1614Thumb9LiSoMs(androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.Modifier, androidx.compose.material3.SliderColors, boolean, long, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012c  */
    /* renamed from: Thumb-HwbPF3A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1615ThumbHwbPF3A(androidx.compose.foundation.interaction.MutableInteractionSource r21, androidx.compose.material3.SliderState r22, androidx.compose.ui.Modifier r23, androidx.compose.material3.SliderColors r24, boolean r25, long r26, androidx.compose.runtime.Composer r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderDefaults.m1615ThumbHwbPF3A(androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.material3.SliderState, androidx.compose.ui.Modifier, androidx.compose.material3.SliderColors, boolean, long, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Track(androidx.compose.material3.SliderPositions r17, androidx.compose.ui.Modifier r18, androidx.compose.material3.SliderColors r19, boolean r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderDefaults.Track(androidx.compose.material3.SliderPositions, androidx.compose.ui.Modifier, androidx.compose.material3.SliderColors, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0113  */
    /* renamed from: Track-4EFweAY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1617Track4EFweAY(androidx.compose.material3.SliderState r21, androidx.compose.ui.Modifier r22, boolean r23, androidx.compose.material3.SliderColors r24, kotlin.jvm.functions.Function2 r25, kotlin.jvm.functions.Function3 r26, float r27, float r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderDefaults.m1617Track4EFweAY(androidx.compose.material3.SliderState, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.SliderColors, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0105  */
    /* renamed from: Track-mnvyFg4, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1619TrackmnvyFg4(androidx.compose.material3.SliderState r26, float r27, androidx.compose.ui.Modifier r28, boolean r29, androidx.compose.material3.SliderColors r30, kotlin.jvm.functions.Function2 r31, kotlin.jvm.functions.Function3 r32, float r33, float r34, androidx.compose.runtime.Composer r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderDefaults.m1619TrackmnvyFg4(androidx.compose.material3.SliderState, float, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.SliderColors, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0180  */
    /* renamed from: TrackImpl-VvwgllI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1620TrackImplVvwgllI(androidx.compose.material3.SliderState r25, float r26, androidx.compose.ui.Modifier r27, boolean r28, androidx.compose.material3.SliderColors r29, kotlin.jvm.functions.Function2 r30, kotlin.jvm.functions.Function3 r31, float r32, float r33, boolean r34, boolean r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderDefaults.m1620TrackImplVvwgllI(androidx.compose.material3.SliderState, float, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.SliderColors, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, float, float, boolean, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    /* renamed from: TrackImpl-xlyIBlM, reason: not valid java name */
    public final void m1621TrackImplxlyIBlM(RangeSliderState rangeSliderState, float f, Modifier modifier, boolean z, SliderColors sliderColors, Function2 function2, Function3 function3, float f2, float f3, Composer composer, int i) {
        int i2;
        Object obj;
        Function2 function22 = function2;
        Function3 function32 = function3;
        float f4 = f2;
        float f5 = f3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1719396904);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(rangeSliderState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(sliderColors) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function22) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function32) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(f4) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(f5) ? 67108864 : 33554432;
        }
        if (composerStartRestartGroup.shouldExecute((38347923 & i2) != 38347922, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1719396904, i2, -1, "androidx.compose.material3.SliderDefaults.TrackImpl (Slider.kt:1978)");
            }
            int i3 = i2;
            long jM1610trackColorWaAFU9c$material3 = sliderColors.m1610trackColorWaAFU9c$material3(z, false);
            long jM1610trackColorWaAFU9c$material32 = sliderColors.m1610trackColorWaAFU9c$material3(z, true);
            long jM1609tickColorWaAFU9c$material3 = sliderColors.m1609tickColorWaAFU9c$material3(z, false);
            long jM1609tickColorWaAFU9c$material32 = sliderColors.m1609tickColorWaAFU9c$material3(z, true);
            Modifier modifierM491height3ABfNKs = SizeKt.m491height3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), SliderKt.getTrackHeight());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new SliderDefaults$$ExternalSyntheticLambda14();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierLayout = LayoutModifierKt.layout(modifierM491height3ABfNKs, (Function3) objRememberedValue);
            boolean zChangedInstance = ((i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32) | composerStartRestartGroup.changedInstance(rangeSliderState) | composerStartRestartGroup.changed(jM1610trackColorWaAFU9c$material3) | composerStartRestartGroup.changed(jM1610trackColorWaAFU9c$material32) | composerStartRestartGroup.changed(jM1609tickColorWaAFU9c$material3) | composerStartRestartGroup.changed(jM1609tickColorWaAFU9c$material32) | ((i3 & 29360128) == 8388608) | ((i3 & 234881024) == 67108864) | ((i3 & 458752) == 131072) | ((i3 & 3670016) == 1048576);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                SliderDefaults$$ExternalSyntheticLambda15 sliderDefaults$$ExternalSyntheticLambda15 = new SliderDefaults$$ExternalSyntheticLambda15();
                sliderDefaults$$ExternalSyntheticLambda15.f$0 = f;
                sliderDefaults$$ExternalSyntheticLambda15.f$1 = rangeSliderState;
                sliderDefaults$$ExternalSyntheticLambda15.f$2 = jM1610trackColorWaAFU9c$material3;
                sliderDefaults$$ExternalSyntheticLambda15.f$3 = jM1610trackColorWaAFU9c$material32;
                sliderDefaults$$ExternalSyntheticLambda15.f$4 = jM1609tickColorWaAFU9c$material3;
                sliderDefaults$$ExternalSyntheticLambda15.f$5 = jM1609tickColorWaAFU9c$material32;
                f4 = f2;
                sliderDefaults$$ExternalSyntheticLambda15.f$6 = f4;
                f5 = f3;
                sliderDefaults$$ExternalSyntheticLambda15.f$7 = f5;
                function22 = function2;
                sliderDefaults$$ExternalSyntheticLambda15.f$8 = function22;
                function32 = function3;
                sliderDefaults$$ExternalSyntheticLambda15.f$9 = function32;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(sliderDefaults$$ExternalSyntheticLambda15);
                obj = sliderDefaults$$ExternalSyntheticLambda15;
            } else {
                function22 = function2;
                function32 = function3;
                f4 = f2;
                f5 = f3;
                obj = objRememberedValue2;
            }
            CanvasKt.Canvas(modifierLayout, (Function1) obj, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SliderDefaults$$ExternalSyntheticLambda16 sliderDefaults$$ExternalSyntheticLambda16 = new SliderDefaults$$ExternalSyntheticLambda16();
            sliderDefaults$$ExternalSyntheticLambda16.f$0 = this;
            sliderDefaults$$ExternalSyntheticLambda16.f$1 = rangeSliderState;
            sliderDefaults$$ExternalSyntheticLambda16.f$2 = f;
            sliderDefaults$$ExternalSyntheticLambda16.f$3 = modifier;
            sliderDefaults$$ExternalSyntheticLambda16.f$4 = z;
            sliderDefaults$$ExternalSyntheticLambda16.f$5 = sliderColors;
            sliderDefaults$$ExternalSyntheticLambda16.f$6 = function22;
            sliderDefaults$$ExternalSyntheticLambda16.f$7 = function32;
            sliderDefaults$$ExternalSyntheticLambda16.f$8 = f4;
            sliderDefaults$$ExternalSyntheticLambda16.f$9 = f5;
            sliderDefaults$$ExternalSyntheticLambda16.f$10 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(sliderDefaults$$ExternalSyntheticLambda16);
        }
    }

    public final SliderColors colors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1376295968, i, -1, "androidx.compose.material3.SliderDefaults.colors (Slider.kt:1362)");
        }
        SliderColors defaultSliderColors$material3 = getDefaultSliderColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultSliderColors$material3;
    }

    /* renamed from: colors-q0g_0yA, reason: not valid java name */
    public final SliderColors m1622colorsq0g_0yA(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, Composer composer, int i, int i2, int i3) {
        long j11;
        long j12;
        long jM3028getUnspecified0d7_KjU = (i3 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i3 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i3 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i3 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i3 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU6 = (i3 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        long jM3028getUnspecified0d7_KjU7 = (i3 & 64) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j7;
        long jM3028getUnspecified0d7_KjU8 = (i3 & 128) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j8;
        long j13 = jM3028getUnspecified0d7_KjU;
        long jM3028getUnspecified0d7_KjU9 = (i3 & 256) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j9;
        long jM3028getUnspecified0d7_KjU10 = (i3 & 512) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j10;
        if (ComposerKt.isTraceInProgress()) {
            j11 = jM3028getUnspecified0d7_KjU9;
            j12 = jM3028getUnspecified0d7_KjU2;
            ComposerKt.traceEventStart(885588574, i, i2, "androidx.compose.material3.SliderDefaults.colors (Slider.kt:1404)");
        } else {
            j11 = jM3028getUnspecified0d7_KjU9;
            j12 = jM3028getUnspecified0d7_KjU2;
        }
        SliderColors sliderColorsM1598copyK518z4 = getDefaultSliderColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1598copyK518z4(j13, j12, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, jM3028getUnspecified0d7_KjU6, jM3028getUnspecified0d7_KjU7, jM3028getUnspecified0d7_KjU8, j11, jM3028getUnspecified0d7_KjU10);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return sliderColorsM1598copyK518z4;
    }

    /* renamed from: drawStopIndicator-x3O1jOs, reason: not valid java name */
    public final void m1623drawStopIndicatorx3O1jOs(DrawScope drawScope, long j, float f, long j2) {
        DrawScope.m3245drawCircleVaOC9Bg$default(drawScope, j2, drawScope.mo239toPx0680j_4(f) / 2.0f, j, 0.0f, null, 0, 120);
    }

    public final SliderColors getDefaultSliderColors$material3(ColorScheme colorScheme) {
        SliderColors defaultSliderColorsCached$material3 = colorScheme.getDefaultSliderColorsCached$material3();
        if (defaultSliderColorsCached$material3 != null) {
            return defaultSliderColorsCached$material3;
        }
        SliderTokens sliderTokens = SliderTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, sliderTokens.getHandleColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, sliderTokens.getActiveTrackColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, sliderTokens.getInactiveTrackColor());
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, sliderTokens.getInactiveTrackColor());
        long jFromToken5 = ColorSchemeKt.fromToken(colorScheme, sliderTokens.getActiveTrackColor());
        long jFromToken6 = ColorSchemeKt.fromToken(colorScheme, sliderTokens.getDisabledHandleColor());
        long jM3037compositeOverOWjLjI = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(jFromToken6), Color.m3001getGreenimpl(jFromToken6), Color.m2999getBlueimpl(jFromToken6), sliderTokens.getDisabledHandleOpacity(), Color.m3000getColorSpaceimpl(jFromToken6)), colorScheme.m1189getSurface0d7_KjU());
        long jFromToken7 = ColorSchemeKt.fromToken(colorScheme, sliderTokens.getDisabledActiveTrackColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken7), Color.m3001getGreenimpl(jFromToken7), Color.m2999getBlueimpl(jFromToken7), sliderTokens.getDisabledActiveTrackOpacity(), Color.m3000getColorSpaceimpl(jFromToken7));
        long jFromToken8 = ColorSchemeKt.fromToken(colorScheme, sliderTokens.getDisabledInactiveTrackColor());
        long jColor2 = ColorKt.Color(Color.m3002getRedimpl(jFromToken8), Color.m3001getGreenimpl(jFromToken8), Color.m2999getBlueimpl(jFromToken8), sliderTokens.getDisabledInactiveTrackOpacity(), Color.m3000getColorSpaceimpl(jFromToken8));
        long jFromToken9 = ColorSchemeKt.fromToken(colorScheme, sliderTokens.getDisabledInactiveTrackColor());
        long jColor3 = ColorKt.Color(Color.m3002getRedimpl(jFromToken9), Color.m3001getGreenimpl(jFromToken9), Color.m2999getBlueimpl(jFromToken9), sliderTokens.getDisabledInactiveTrackOpacity(), Color.m3000getColorSpaceimpl(jFromToken9));
        long jFromToken10 = ColorSchemeKt.fromToken(colorScheme, sliderTokens.getDisabledActiveTrackColor());
        SliderColors sliderColors = new SliderColors(jFromToken, jFromToken2, jFromToken3, jFromToken4, jFromToken5, jM3037compositeOverOWjLjI, jColor, jColor2, jColor3, ColorKt.Color(Color.m3002getRedimpl(jFromToken10), Color.m3001getGreenimpl(jFromToken10), Color.m2999getBlueimpl(jFromToken10), sliderTokens.getDisabledActiveTrackOpacity(), Color.m3000getColorSpaceimpl(jFromToken10)));
        colorScheme.setDefaultSliderColorsCached$material3(sliderColors);
        return sliderColors;
    }

    /* renamed from: getTickSize-D9Ej5fM, reason: not valid java name */
    public final float m1624getTickSizeD9Ej5fM() {
        return TickSize;
    }

    /* renamed from: getTrackStopIndicatorSize-D9Ej5fM, reason: not valid java name */
    public final float m1625getTrackStopIndicatorSizeD9Ej5fM() {
        return TrackStopIndicatorSize;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0114  */
    /* renamed from: Track-4EFweAY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1616Track4EFweAY(androidx.compose.material3.RangeSliderState r23, androidx.compose.ui.Modifier r24, boolean r25, androidx.compose.material3.SliderColors r26, kotlin.jvm.functions.Function2 r27, kotlin.jvm.functions.Function3 r28, float r29, float r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderDefaults.m1616Track4EFweAY(androidx.compose.material3.RangeSliderState, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.SliderColors, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0105  */
    /* renamed from: Track-mnvyFg4, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1618TrackmnvyFg4(androidx.compose.material3.RangeSliderState r26, float r27, androidx.compose.ui.Modifier r28, boolean r29, androidx.compose.material3.SliderColors r30, kotlin.jvm.functions.Function2 r31, kotlin.jvm.functions.Function3 r32, float r33, float r34, androidx.compose.runtime.Composer r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderDefaults.m1618TrackmnvyFg4(androidx.compose.material3.RangeSliderState, float, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.SliderColors, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, float, float, androidx.compose.runtime.Composer, int, int):void");
    }
}
