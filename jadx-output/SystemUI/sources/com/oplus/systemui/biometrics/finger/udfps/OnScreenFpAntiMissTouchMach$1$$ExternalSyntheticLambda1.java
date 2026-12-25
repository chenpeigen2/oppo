package com.oplus.systemui.biometrics.finger.udfps;

import android.text.TextUtils;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpAntiMissTouchMach;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OnScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ OnScreenFpAntiMissTouchMach.AnonymousClass1 f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        OnScreenFpAntiMissTouchMach.AnonymousClass1 anonymousClass1 = this.f$0;
        int i = this.f$1;
        OnScreenFpAntiMissTouchMach onScreenFpAntiMissTouchMach = anonymousClass1.this$0;
        if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isImmersedState() && AodData.getInstance(onScreenFpAntiMissTouchMach.mContext).getAodType() == 2) {
            return;
        }
        boolean zShouldStartFpAuth = onScreenFpAntiMissTouchMach.shouldStartFpAuth();
        OnScreenFpControl onScreenFpControl = onScreenFpAntiMissTouchMach.mFpControl;
        if (zShouldStartFpAuth) {
            if (!onScreenFpControl.isFpIconVisible()) {
                String str = i != 0 ? i != 1 ? i != 2 ? "" : "key_fp_wake_by_amd_count" : "key_fp_wake_by_tilt_count" : "key_fp_wake_by_tap_count";
                if (!TextUtils.isEmpty(str)) {
                    OnScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda3 onScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda3 = new OnScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda3();
                    onScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda3.f$0 = anonymousClass1;
                    onScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda3.f$1 = str;
                    VarHandle.storeStoreFence();
                    AodThreadUtil.runOnWorkThread(onScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda3);
                }
            }
            onScreenFpControl.notifyStartFpAuth(true);
        }
    }
}
