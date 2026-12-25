package com.android.systemui.statusbar.phone;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.ScrimAlpha;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ScrimController$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrimController f$0;

    public /* synthetic */ ScrimController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ScrimController scrimController = this.f$0;
        switch (i) {
            case 0:
                ScrimAlpha scrimAlpha = (ScrimAlpha) obj;
                if (!scrimController.mExt.consumeScrimAlphaOverride(scrimAlpha)) {
                    float frontAlpha = scrimAlpha.getFrontAlpha();
                    scrimController.mInFrontAlpha = frontAlpha;
                    scrimController.mScrimInFront.setViewAlpha(frontAlpha);
                    float notificationsAlpha = scrimAlpha.getNotificationsAlpha();
                    scrimController.mNotificationsAlpha = notificationsAlpha;
                    scrimController.mNotificationsScrim.setViewAlpha(notificationsAlpha);
                    float behindAlpha = scrimAlpha.getBehindAlpha();
                    scrimController.mBehindAlpha = behindAlpha;
                    scrimController.mScrimBehind.setViewAlpha(behindAlpha);
                    break;
                }
                break;
            case 1:
                ScrimController.m6778$r8$lambda$R_DzCudPbbEZHgWW3h5Gnh6rgA(scrimController, ((Boolean) obj).booleanValue());
                break;
            case 2:
                TransitionStep transitionStep = (TransitionStep) obj;
                boolean z = ScrimController.DEBUG;
                float behindAlpha2 = ScrimState.KEYGUARD.getBehindAlpha();
                float value = transitionStep.getValue();
                if (transitionStep.getTo() == KeyguardState.LOCKSCREEN) {
                    scrimController.mBehindAlpha = behindAlpha2 * value;
                } else if (transitionStep.getTo() == KeyguardState.GLANCEABLE_HUB) {
                    scrimController.mBehindAlpha = (1.0f - value) * behindAlpha2;
                }
                scrimController.mScrimBehind.setViewAlpha(scrimController.mBehindAlpha);
                break;
            case 3:
                boolean z2 = ScrimController.DEBUG;
                TransitionState transitionState = ((TransitionStep) obj).getTransitionState();
                if (transitionState == TransitionState.FINISHED || transitionState == TransitionState.CANCELED) {
                    scrimController.dispatchScrimsVisible();
                    scrimController.dispatchBackScrimState(scrimController.mScrimBehind.getViewAlpha());
                    break;
                }
                break;
            case 4:
                boolean z3 = ScrimController.DEBUG;
                float behindAlpha3 = ((ScrimAlpha) obj).getBehindAlpha();
                scrimController.mBehindAlpha = behindAlpha3;
                scrimController.mScrimBehind.setViewAlpha(behindAlpha3);
                break;
            default:
                boolean z4 = ScrimController.DEBUG;
                scrimController.getClass();
                TransitionState transitionState2 = ((TransitionStep) obj).getTransitionState();
                scrimController.mIsBouncerToGoneTransitionRunning = transitionState2 == TransitionState.RUNNING;
                if (transitionState2 == TransitionState.STARTED) {
                    scrimController.setExpansionAffectsAlpha(false);
                    scrimController.internalTransitionTo(null, ScrimState.UNLOCKED);
                }
                if (transitionState2 == TransitionState.FINISHED || transitionState2 == TransitionState.CANCELED) {
                    scrimController.setExpansionAffectsAlpha(true);
                    if (((KeyguardStateControllerImpl) scrimController.mKeyguardStateController).mKeyguardFadingAway) {
                        scrimController.mStatusBarKeyguardViewManager.onKeyguardFadedAway();
                    }
                    scrimController.dispatchScrimsVisible();
                    scrimController.dispatchBackScrimState(scrimController.mScrimBehind.getViewAlpha());
                    break;
                }
                break;
        }
    }
}
