package com.oplus.systemui.statusbar.phone;

import android.util.Log;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StatusBarRemoteInputCallbackExImpl$keyguardStateControllerCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ StatusBarRemoteInputCallbackExImpl this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onPrimaryBouncerShowingChanged() {
        Function0 function0;
        StatusBarRemoteInputCallbackExImpl statusBarRemoteInputCallbackExImpl = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("onPrimaryBouncerShowingChanged isShowing ", " isPrimaryBouncerShowing ", "StatusBarRemoteInputCallbackExImpl-->", ((KeyguardStateControllerImpl) statusBarRemoteInputCallbackExImpl.keyguardStateController).mShowing, ((KeyguardStateControllerImpl) statusBarRemoteInputCallbackExImpl.keyguardStateController).mPrimaryBouncerShowing));
        }
        if (((KeyguardStateControllerImpl) statusBarRemoteInputCallbackExImpl.keyguardStateController).mPrimaryBouncerShowing) {
            return;
        }
        if (((KeyguardStateControllerImpl) statusBarRemoteInputCallbackExImpl.keyguardStateController).mShowing && (function0 = statusBarRemoteInputCallbackExImpl.resetRemoteInputCallback) != null) {
            function0.invoke();
        }
        statusBarRemoteInputCallbackExImpl.resetRemoteInputCallback = null;
        ((KeyguardStateControllerImpl) statusBarRemoteInputCallbackExImpl.keyguardStateController).removeCallback(this);
    }
}
