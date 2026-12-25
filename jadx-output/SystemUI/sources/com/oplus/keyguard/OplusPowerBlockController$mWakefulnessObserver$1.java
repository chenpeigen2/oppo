package com.oplus.keyguard;

import android.util.Log;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPowerBlockController$mWakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OplusPowerBlockController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        this.this$0.screenFinishedSleep = true;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLargeScreenFolding()) {
            if (this.this$0.getScreenRealSleep()) {
                this.this$0.updatePowerBlock("onFinishedGoingToSleep");
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusPowerBlockController-->onFinishedGoingToSleep is not real sleep, do not update powerBlock");
            }
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        this.this$0.screenFinishedSleep = false;
        if (this.this$0.mFpAuthInScreenOff) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportSidefps() && ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing && !KeyguardRapidUnlockUtils.Companion.getInstance().hasResume) {
                this.this$0.resetBiometricPowerBlock("onFinishedWakingUp");
            }
        }
    }
}
