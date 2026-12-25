package com.oplus.systemui.preventmode;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPreventModeExImpl$mCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ OplusPreventModeExImpl this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        OplusPreventModeExImpl oplusPreventModeExImpl = this.this$0;
        boolean mKeyguardIsShowing = oplusPreventModeExImpl.getMKeyguardIsShowing();
        boolean z = ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing;
        boolean z2 = ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mOccluded;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("onKeyguardShowingChanged; mKeyguardIsShowing: ", "; isShowing: ", ",isOccluded:", mKeyguardIsShowing, z);
        sbM.append(z2);
        KgdLogUtil.i(OplusPreventModeExImpl.TAG, sbM.toString());
        if (oplusPreventModeExImpl.getMKeyguardIsShowing() == ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing && oplusPreventModeExImpl.getMOccluded() == ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mOccluded) {
            oplusPreventModeExImpl.setMOccluded(((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mOccluded);
        } else {
            oplusPreventModeExImpl.setMOccluded(((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mOccluded);
            if (((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing) {
                KgdLogUtil.i(OplusPreventModeExImpl.TAG, "onKeyguardShow");
                if (!oplusPreventModeExImpl.getMShowPreventModeWindow()) {
                    oplusPreventModeExImpl.unregisterSensorListener();
                    oplusPreventModeExImpl.registerSensorListener();
                }
            } else {
                KgdLogUtil.i(OplusPreventModeExImpl.TAG, "onKeyguardHide");
                oplusPreventModeExImpl.hidePreventModeView(false);
                oplusPreventModeExImpl.unregisterSensorListener();
            }
        }
        oplusPreventModeExImpl.setMKeyguardIsShowing(((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing);
    }
}
