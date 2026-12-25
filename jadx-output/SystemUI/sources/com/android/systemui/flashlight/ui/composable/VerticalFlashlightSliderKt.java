package com.android.systemui.flashlight.ui.composable;

import androidx.compose.animation.graphics.res.AnimatedVectorPainterResources_androidKt;
import androidx.compose.animation.graphics.res.AnimatedVectorResources_androidKt;
import androidx.compose.animation.graphics.vector.AnimatedImageVector;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import com.android.systemui.R;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class VerticalFlashlightSliderKt {
    /* renamed from: AnimatedVectorFlashlightDrawable-3IgeMak, reason: not valid java name */
    public static final void m5774AnimatedVectorFlashlightDrawable3IgeMak(int i, long j, Composer composer, Modifier modifier, boolean z) {
        long j2;
        Composer composerStartRestartGroup = composer.startRestartGroup(754580721);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 4 : 2) | (composerStartRestartGroup.changed(j) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(754580721, i2, -1, "com.android.systemui.flashlight.ui.composable.AnimatedVectorFlashlightDrawable (VerticalFlashlightSlider.kt:333)");
            }
            AnimatedImageVector animatedImageVectorAnimatedVectorResource = AnimatedVectorResources_androidKt.animatedVectorResource(AnimatedImageVector.Companion, R.drawable.qs_flashlight_icon_on, composerStartRestartGroup, 6);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new VerticalFlashlightSliderKt$$ExternalSyntheticLambda12();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            j2 = j;
            IconKt.m1371Iconww6aTOc(AnimatedVectorPainterResources_androidKt.rememberAnimatedVectorPainter(animatedImageVectorAnimatedVectorResource, z, composerStartRestartGroup, (i2 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT), (String) null, SemanticsModifierKt.semantics(modifier, false, (Function1) objRememberedValue), j2, composerStartRestartGroup, 56 | ((i2 << 6) & 7168), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            j2 = j;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            VerticalFlashlightSliderKt$$ExternalSyntheticLambda13 verticalFlashlightSliderKt$$ExternalSyntheticLambda13 = new VerticalFlashlightSliderKt$$ExternalSyntheticLambda13();
            verticalFlashlightSliderKt$$ExternalSyntheticLambda13.f$0 = z;
            verticalFlashlightSliderKt$$ExternalSyntheticLambda13.f$1 = j2;
            verticalFlashlightSliderKt$$ExternalSyntheticLambda13.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(verticalFlashlightSliderKt$$ExternalSyntheticLambda13);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* renamed from: Thumb-_ngmBi8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m5775Thumb_ngmBi8(androidx.compose.foundation.interaction.MutableInteractionSource r16, androidx.compose.material3.SliderColors r17, long r18, androidx.compose.ui.Modifier r20, boolean r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.ui.composable.VerticalFlashlightSliderKt.m5775Thumb_ngmBi8(androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.material3.SliderColors, long, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TrapezoidTrack(androidx.compose.material3.SliderState r20, float r21, androidx.compose.ui.graphics.Brush r22, float r23, androidx.compose.ui.Modifier r24, androidx.compose.runtime.Composer r25, int r26) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.ui.composable.VerticalFlashlightSliderKt.TrapezoidTrack(androidx.compose.material3.SliderState, float, androidx.compose.ui.graphics.Brush, float, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void VerticalFlashlightSlider(kotlin.ranges.IntRange r27, kotlin.jvm.functions.Function1 r28, kotlin.jvm.functions.Function1 r29, boolean r30, int r31, com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel.Factory r32, androidx.compose.material3.SliderColors r33, androidx.compose.ui.Modifier r34, androidx.compose.runtime.Composer r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 851
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.ui.composable.VerticalFlashlightSliderKt.VerticalFlashlightSlider(kotlin.ranges.IntRange, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, int, com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$Factory, androidx.compose.material3.SliderColors, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }
}
