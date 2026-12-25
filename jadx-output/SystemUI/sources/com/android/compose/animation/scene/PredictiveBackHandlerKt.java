package com.android.compose.animation.scene;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PredictiveBackHandlerKt {
    public static final void PredictiveBackHandler(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, UserActionResult userActionResult, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1608346907);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(sceneTransitionLayoutImpl) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(userActionResult) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1608346907, i2, -1, "com.android.compose.animation.scene.PredictiveBackHandler (PredictiveBackHandler.kt:45)");
            }
            boolean z = userActionResult != null;
            boolean z2 = ((i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32) | ((i2 & 14) == 4);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new PredictiveBackHandlerKt$PredictiveBackHandler$1$1(userActionResult, sceneTransitionLayoutImpl, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            androidx.activity.compose.PredictiveBackHandlerKt.PredictiveBackHandler(z, (Function2) objRememberedValue, composerStartRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PredictiveBackHandlerKt$$ExternalSyntheticLambda0 predictiveBackHandlerKt$$ExternalSyntheticLambda0 = new PredictiveBackHandlerKt$$ExternalSyntheticLambda0();
            predictiveBackHandlerKt$$ExternalSyntheticLambda0.f$0 = sceneTransitionLayoutImpl;
            predictiveBackHandlerKt$$ExternalSyntheticLambda0.f$1 = userActionResult;
            predictiveBackHandlerKt$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(predictiveBackHandlerKt$$ExternalSyntheticLambda0);
        }
    }

    public static final Object access$animateProgress$animateOffset(MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, SwipeAnimation swipeAnimation, ContentKey contentKey, AnimationSpec animationSpec, Continuation continuation) {
        if (!Intrinsics.areEqual(mutableSceneTransitionLayoutStateImpl.getTransitionState(), swipeAnimation.getContentTransition()) || swipeAnimation.isAnimatingOffset()) {
            return Unit.INSTANCE;
        }
        if (animationSpec == null) {
            animationSpec = swipeAnimation.getContentTransition().getTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getProgressSpec();
        }
        Object objAnimateOffset$default = SwipeAnimation.animateOffset$default(swipeAnimation, 0.0f, contentKey, animationSpec, null, continuation, 8);
        return objAnimateOffset$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateOffset$default : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$startTransition(com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl r5, com.android.compose.animation.scene.SwipeAnimation r6, kotlinx.coroutines.Job r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof com.android.compose.animation.scene.PredictiveBackHandlerKt$startTransition$1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.compose.animation.scene.PredictiveBackHandlerKt$startTransition$1 r0 = (com.android.compose.animation.scene.PredictiveBackHandlerKt$startTransition$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.compose.animation.scene.PredictiveBackHandlerKt$startTransition$1 r0 = new com.android.compose.animation.scene.PredictiveBackHandlerKt$startTransition$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 != r4) goto L37
            java.lang.Object r5 = r0.L$2
            r7 = r5
            kotlinx.coroutines.Job r7 = (kotlinx.coroutines.Job) r7
            java.lang.Object r5 = r0.L$1
            com.android.compose.animation.scene.SwipeAnimation r5 = (com.android.compose.animation.scene.SwipeAnimation) r5
            java.lang.Object r5 = r0.L$0
            com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl r5 = (com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L37:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.compose.animation.scene.content.state.TransitionState$Transition r8 = r6.getContentTransition()
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r2
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r4
            java.lang.Object r5 = r5.startTransition(r8, r4, r0)
            if (r5 != r1) goto L5b
            return r1
        L5b:
            boolean r5 = r7.isActive()
            if (r5 == 0) goto L64
            r7.cancel(r3)
        L64:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.PredictiveBackHandlerKt.access$startTransition(com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl, com.android.compose.animation.scene.SwipeAnimation, kotlinx.coroutines.Job, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
