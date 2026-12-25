package com.oplus.systemui.subdisplay.security;

import android.util.Log;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubKeyboardTipController$mSubKeyguardStateCallback$1 extends SubKeyguardStateCallback {
    public /* synthetic */ SubKeyboardTipController this$0;

    @Override // com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback
    public final void onLockIconStateChanged(int i) {
        SubKeyboardTipController subKeyboardTipController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("onLockIconStateChanged mLockIconState:", subKeyboardTipController.mLockIconState, i, "  state:", "SubKeyboardTipController-->"));
        }
        if (i == 5) {
            subKeyboardTipController.notifyTipsUpdateCallbacks(i);
        } else {
            boolean zIsNoFaceDetected = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isNoFaceDetected();
            if ((i == 17 && zIsNoFaceDetected) || subKeyboardTipController.getMUpdateMonitor().isOplusFaceLockedOutPermanent() || i == 10) {
                subKeyboardTipController.notifyTipsUpdateCallbacks(i);
            }
        }
        subKeyboardTipController.mLockIconState = i;
    }
}
