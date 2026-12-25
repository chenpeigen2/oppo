package com.oplus.systemui.statusbar.phone;

import android.content.Context;
import android.util.Log;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.phone.StatusBarRemoteInputCallbackEx;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StatusBarRemoteInputCallbackExImpl extends StatusBarRemoteInputCallbackEx {
    private static final Companion Companion = new Companion();
    private static final String TAG = "StatusBarRemoteInputCallbackExImpl";
    private final KeyguardStateController keyguardStateController;
    private final KeyguardStateController.Callback keyguardStateControllerCallback;
    private Function0 resetRemoteInputCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.StatusBarRemoteInputCallbackExImpl$showBouncer$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements ActivityStarter.OnDismissAction {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            return false;
        }
    }

    public StatusBarRemoteInputCallbackExImpl(KeyguardStateController keyguardStateController) {
        this.keyguardStateController = keyguardStateController;
        StatusBarRemoteInputCallbackExImpl$keyguardStateControllerCallback$1 statusBarRemoteInputCallbackExImpl$keyguardStateControllerCallback$1 = new StatusBarRemoteInputCallbackExImpl$keyguardStateControllerCallback$1();
        statusBarRemoteInputCallbackExImpl$keyguardStateControllerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardStateControllerCallback = statusBarRemoteInputCallbackExImpl$keyguardStateControllerCallback$1;
    }

    @Override // com.android.systemui.statusbar.phone.StatusBarRemoteInputCallbackEx
    public void showBouncer(ActivityStarter activityStarter, Context context, StatusBarKeyguardViewManager statusBarKeyguardViewManager, Function0 function0) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "StatusBarRemoteInputCallbackExImpl-->showBouncer");
        }
        this.resetRemoteInputCallback = function0;
        ((KeyguardStateControllerImpl) this.keyguardStateController).removeCallback(this.keyguardStateControllerCallback);
        ((KeyguardStateControllerImpl) this.keyguardStateController).addCallback((Object) this.keyguardStateControllerCallback);
        activityStarter.dismissKeyguardThenExecute(AnonymousClass2.INSTANCE, null, !FingerSwitchHelper.Companion.getInstance(context).isFingerprintUnlockEnable());
    }
}
