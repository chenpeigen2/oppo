package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import android.graphics.Region;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SmallScreenCaptureRecordContentKt {
    public static final float toolbarHeight = Dp.m4514constructorimpl(64.0f);

    public static final void ToggleToolbarButton(boolean z, boolean z2, Function1 function1, Function3 function3, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-913196461);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 4 : 2) | (composerStartRestartGroup.changed(z2) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function1) ? 256 : 128) | 24576;
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            modifier2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-913196461, i2, -1, "com.android.systemui.screencapture.record.smallscreen.ui.compose.ToggleToolbarButton (SmallScreenCaptureRecordContent.kt:421)");
            }
            RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(12.0f));
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            FiniteAnimationSpec finiteAnimationSpecFastSpatialSpec = materialTheme.getMotionScheme(composerStartRestartGroup, 0).fastSpatialSpec();
            Alignment.Companion companion = Alignment.Companion;
            EnterTransition enterTransitionPlus = EnterExitTransitionKt.expandHorizontally$default(finiteAnimationSpecFastSpatialSpec, companion.getStart(), 12).plus(EnterExitTransitionKt.fadeIn$default(materialTheme.getMotionScheme(composerStartRestartGroup, 0).fastEffectsSpec(), 2));
            ExitTransition exitTransitionPlus = EnterExitTransitionKt.shrinkHorizontally$default(materialTheme.getMotionScheme(composerStartRestartGroup, 0).fastSpatialSpec(), companion.getStart(), 12).plus(EnterExitTransitionKt.fadeOut$default(materialTheme.getMotionScheme(composerStartRestartGroup, 0).fastEffectsSpec(), 2));
            SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda3 smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda3 = new SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda3();
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda3.f$0 = roundedCornerShapeM637RoundedCornerShape0680j_4;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda3.f$1 = modifier2;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda3.f$2 = z2;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda3.f$3 = function1;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda3.f$4 = function3;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(z, (Modifier) null, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(-1478796677, true, smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda3, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 196608, 18);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda4 smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda4 = new SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda4();
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda4.f$0 = z;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda4.f$1 = z2;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda4.f$2 = function1;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda4.f$3 = function3;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda4.f$4 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda4);
        }
    }

    public static final void ToolbarPrimaryButton(boolean z, DrawableLoaderViewModel drawableLoaderViewModel, Function0 function0, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1661280941);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 4 : 2) | (composerStartRestartGroup.changed(drawableLoaderViewModel) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function0) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1661280941, i2, -1, "com.android.systemui.screencapture.record.smallscreen.ui.compose.ToolbarPrimaryButton (SmallScreenCaptureRecordContent.kt:460)");
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda5 smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda5 = new SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda5();
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda5.f$0 = drawableLoaderViewModel;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda5.f$1 = modifier;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda5.f$2 = function0;
            VarHandle.storeStoreFence();
            AnimatedContentKt.AnimatedContent(boolValueOf, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1599243888, true, smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda5, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda2 smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda2 = new SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda2(1);
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda2.f$0 = z;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda2.f$1 = drawableLoaderViewModel;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda2.f$3 = function0;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda2.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TransientSurface(boolean r16, androidx.compose.ui.graphics.Shape r17, androidx.compose.ui.Modifier r18, kotlin.jvm.functions.Function3 r19, androidx.compose.runtime.Composer r20, int r21) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContentKt.TransientSurface(boolean, androidx.compose.ui.graphics.Shape, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    public static final Modifier fillBoundsInWindowIf(Modifier modifier, Region region, boolean z, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1798335050, i, -1, "com.android.systemui.screencapture.record.smallscreen.ui.compose.fillBoundsInWindowIf (SmallScreenCaptureRecordContent.kt:551)");
        }
        if (z) {
            Modifier.Companion companion = Modifier.Companion;
            SmallScreenCaptureRecordContentKt$fillBoundsInWindowIf$1$1 smallScreenCaptureRecordContentKt$fillBoundsInWindowIf$1$1 = new SmallScreenCaptureRecordContentKt$fillBoundsInWindowIf$1$1();
            smallScreenCaptureRecordContentKt$fillBoundsInWindowIf$1$1.$region = region;
            VarHandle.storeStoreFence();
            modifier = modifier.then(OnGloballyPositionedModifierKt.onGloballyPositioned(companion, smallScreenCaptureRecordContentKt$fillBoundsInWindowIf$1$1));
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return modifier;
    }
}
