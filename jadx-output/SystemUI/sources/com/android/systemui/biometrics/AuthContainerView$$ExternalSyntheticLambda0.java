package com.android.systemui.biometrics;

import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AuthContainerView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ AuthContainerView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int i = this.$r8$classId;
        int i2 = 4;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                AuthContainerView authContainerView = (AuthContainerView) obj;
                authContainerView.setVisibility(4);
                ((PromptSelectorInteractorImpl) ((PromptSelectorInteractor) authContainerView.mPromptSelectorInteractorProvider.get())).resetPrompt(authContainerView.getRequestId());
                authContainerView.removeWindowIfAttached();
                break;
            case 1:
                AuthContainerView authContainerView2 = (AuthContainerView) obj;
                OplusSysUiSchedMgr.getInstance().requestSysResource(OplusSysUiSchedMgr.UafSceneEvent.SYSTEMUI_SHOW_BIOMETRIC_PROMPT);
                ViewPropertyAnimator listener = authContainerView2.animate().alpha(1.0f).translationY(0.0f).setDuration(250L).setInterpolator(authContainerView2.mLinearOutSlowIn).withLayer().setListener(authContainerView2.getJankListener(authContainerView2, "show", 250L));
                AuthContainerView$$ExternalSyntheticLambda0 authContainerView$$ExternalSyntheticLambda0 = new AuthContainerView$$ExternalSyntheticLambda0(i2);
                authContainerView$$ExternalSyntheticLambda0.f$0 = authContainerView2;
                VarHandle.storeStoreFence();
                listener.withEndAction(authContainerView$$ExternalSyntheticLambda0).start();
                break;
            case 2:
                ((AuthContainerView) obj).animateAway(3, true);
                break;
            case 3:
                AuthContainerView authContainerView3 = (AuthContainerView) obj;
                authContainerView3.hideSideFpTipView();
                authContainerView3.setViewVisible(authContainerView3.mPanelView);
                break;
            case 4:
                ((AuthContainerView) obj).onDialogAnimatedIn();
                break;
            case 5:
                AuthContainerView authContainerView4 = (AuthContainerView) obj;
                OplusBiometricViewCreateFactoryEx oplusBiometricViewCreateFactoryEx = authContainerView4.mOplusBiometricViewCreateFactory;
                View view = authContainerView4.mPanelView;
                AuthContainerView$$ExternalSyntheticLambda0 authContainerView$$ExternalSyntheticLambda02 = new AuthContainerView$$ExternalSyntheticLambda0(i2);
                authContainerView$$ExternalSyntheticLambda02.f$0 = authContainerView4;
                VarHandle.storeStoreFence();
                oplusBiometricViewCreateFactoryEx.startScaleAnimate(view, 250L, authContainerView$$ExternalSyntheticLambda02, authContainerView4.mLinearOutSlowIn);
                ViewPropertyAnimator listener2 = authContainerView4.animate().alpha(1.0f).setDuration(250L).setInterpolator(authContainerView4.mLinearOutSlowIn).withLayer().setListener(authContainerView4.getJankListener(authContainerView4, "show", 250L));
                AuthContainerView$$ExternalSyntheticLambda0 authContainerView$$ExternalSyntheticLambda03 = new AuthContainerView$$ExternalSyntheticLambda0(i2);
                authContainerView$$ExternalSyntheticLambda03.f$0 = authContainerView4;
                VarHandle.storeStoreFence();
                listener2.withEndAction(authContainerView$$ExternalSyntheticLambda03).start();
                break;
            default:
                Log.e("AuthContainerView", "onUseDeviceCredential-postDelayed");
                AuthContainerView authContainerView5 = ((AuthContainerView.BiometricCallback) obj).this$0;
                authContainerView5.hideSideFpTipView();
                authContainerView5.addCredentialView();
                break;
        }
    }
}
