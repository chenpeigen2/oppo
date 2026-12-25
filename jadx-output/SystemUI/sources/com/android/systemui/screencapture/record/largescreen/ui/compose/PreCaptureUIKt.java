package com.android.systemui.screencapture.record.largescreen.ui.compose;

import android.content.res.Resources;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.android.systemui.R;
import com.android.systemui.screencapture.common.ui.compose.LoadIconKt;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PreCaptureUIKt {
    public static final long scaleTransformOrigin = TransformOriginKt.TransformOrigin(0.5f, 0.0f);

    public static final void PreCaptureUI(PreCaptureViewModel preCaptureViewModel, Composer composer, int i) {
        int i2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1433659116);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(preCaptureViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1433659116, i2, -1, "com.android.systemui.screencapture.record.largescreen.ui.compose.PreCaptureUI (PreCaptureUI.kt:86)");
            }
            Resources resources = (Resources) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalResources());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new MutableTransitionState(Boolean.FALSE);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableTransitionState mutableTransitionState = (MutableTransitionState) objRememberedValue;
            Unit unit = Unit.INSTANCE;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(mutableTransitionState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new PreCaptureUIKt$PreCaptureUI$1$1(mutableTransitionState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue2, composerStartRestartGroup, 6);
            Object targetState = mutableTransitionState.getTargetState();
            Boolean boolValueOf = Boolean.valueOf(mutableTransitionState.isIdle());
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(mutableTransitionState) | composerStartRestartGroup.changedInstance(preCaptureViewModel);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new PreCaptureUIKt$PreCaptureUI$2$1(mutableTransitionState, preCaptureViewModel, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            EffectsKt.LaunchedEffect(targetState, boolValueOf, (Function2) objRememberedValue3, composerStartRestartGroup, 0);
            long j = scaleTransformOrigin;
            EnterTransition enterTransitionPlus = EnterExitTransitionKt.m54scaleInL8ZKhE$default(null, 0.0f, j, 3).plus(EnterExitTransitionKt.slideInVertically$default(null, 3));
            ExitTransition exitTransitionPlus = EnterExitTransitionKt.m56scaleOutL8ZKhE$default(null, 0.0f, j, 3).plus(EnterExitTransitionKt.slideOutVertically$default(null, 3));
            Modifier.Companion companion2 = Modifier.Companion;
            Modifier modifierZIndex = ZIndexModifierKt.zIndex(companion2, 1.0f);
            PreCaptureUIKt$$ExternalSyntheticLambda0 preCaptureUIKt$$ExternalSyntheticLambda0 = new PreCaptureUIKt$$ExternalSyntheticLambda0();
            preCaptureUIKt$$ExternalSyntheticLambda0.f$0 = preCaptureViewModel;
            preCaptureUIKt$$ExternalSyntheticLambda0.f$1 = mutableTransitionState;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(mutableTransitionState, modifierZIndex, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(1280534508, true, preCaptureUIKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 200112, 16);
            int iOrdinal = preCaptureViewModel.getCaptureType().ordinal();
            if (iOrdinal == 0) {
                i3 = R.drawable.ic_screen_capture_camera;
            } else {
                if (iOrdinal != 1) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                i3 = R.drawable.ic_screenrecord;
            }
            State stateLoadIcon = LoadIconKt.loadIcon(preCaptureViewModel, i3, null, composerStartRestartGroup, (i2 & 14) | 384);
            EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
            ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 3);
            Modifier modifierZIndex2 = ZIndexModifierKt.zIndex(companion2, 0.0f);
            PreCaptureUIKt$$ExternalSyntheticLambda1 preCaptureUIKt$$ExternalSyntheticLambda1 = new PreCaptureUIKt$$ExternalSyntheticLambda1();
            preCaptureUIKt$$ExternalSyntheticLambda1.f$0 = preCaptureViewModel;
            preCaptureUIKt$$ExternalSyntheticLambda1.f$1 = resources;
            preCaptureUIKt$$ExternalSyntheticLambda1.f$2 = stateLoadIcon;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(mutableTransitionState, modifierZIndex2, enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(215076323, true, preCaptureUIKt$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, 200112, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PreCaptureUIKt$$ExternalSyntheticLambda2 preCaptureUIKt$$ExternalSyntheticLambda2 = new PreCaptureUIKt$$ExternalSyntheticLambda2();
            preCaptureUIKt$$ExternalSyntheticLambda2.f$0 = preCaptureViewModel;
            preCaptureUIKt$$ExternalSyntheticLambda2.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(preCaptureUIKt$$ExternalSyntheticLambda2);
        }
    }
}
