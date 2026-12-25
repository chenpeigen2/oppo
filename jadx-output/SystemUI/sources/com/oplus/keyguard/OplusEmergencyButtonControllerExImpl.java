package com.oplus.keyguard;

import android.content.Context;
import android.content.Intent;
import android.telecom.TelecomManager;
import android.util.Log;
import com.android.keyguard.OplusEmergencyButtonControllerEx;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.OplusKeyguardViewMediatorEx;
import com.oplus.systemui.util.OplusEmergencySosUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusEmergencyButtonControllerExImpl extends OplusEmergencyButtonControllerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusEmergencyButton";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.android.keyguard.OplusEmergencyButtonControllerEx
    public Intent createLaunchEmergencyDialerIntent(TelecomManager telecomManager, Context context) {
        return OplusEmergencySosUtils.createEmergencyDialerIntent(context, "from_key_guard");
    }

    @Override // com.android.keyguard.OplusEmergencyButtonControllerEx
    public final boolean shouldBlockLaunchEmergencyDialer() {
        OplusKeyguardDependencyEx oplusKeyguardDependencyEx = (OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class);
        OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = oplusKeyguardDependencyEx != null ? oplusKeyguardDependencyEx.getOplusKeyguardViewMediatorEx() : null;
        KeyguardViewMediator keyguardViewMediator = oplusKeyguardViewMediatorEx != null ? oplusKeyguardViewMediatorEx.getKeyguardViewMediator() : null;
        boolean z = false;
        boolean z2 = keyguardViewMediator != null && keyguardViewMediator.getHideAnimationRunState();
        boolean z3 = keyguardViewMediator != null && keyguardViewMediator.mPreHideFromPasswordVerify;
        if (z2 && z3) {
            z = true;
        }
        Log.d(TAG, "shouldBlockLaunchEmergencyDialer: hideAnimStarted=" + z2 + ",preHideFromPwVerify=" + z3);
        return z;
    }
}
