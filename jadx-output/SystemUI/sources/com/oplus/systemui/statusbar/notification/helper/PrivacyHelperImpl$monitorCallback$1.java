package com.oplus.systemui.statusbar.notification.helper;

import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionController;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
import com.oplus.systemui.notification.aon.AonAuthManager;
import com.oplus.systemui.statusbar.notification.helper.PrivacyHelperImpl.AppLockBlockNotificationObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PrivacyHelperImpl$monitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ PrivacyHelperImpl this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSystemReady() {
        PrivacyHelperImpl privacyHelperImpl = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "PrivacyHelper-->onSystemReady to register provider ");
        }
        privacyHelperImpl.new AppLockBlockNotificationObserver().registerForUserSwitch(privacyHelperImpl.context, false);
        PrivacyHelperImpl$bgHandler$1 privacyHelperImpl$bgHandler$1 = privacyHelperImpl.bgHandler;
        PrivacyHelperImpl$bgHandler$1$handleMessage$2 privacyHelperImpl$bgHandler$1$handleMessage$2 = new PrivacyHelperImpl$bgHandler$1$handleMessage$2(2);
        privacyHelperImpl$bgHandler$1$handleMessage$2.this$0 = privacyHelperImpl;
        VarHandle.storeStoreFence();
        privacyHelperImpl$bgHandler$1.postDelayed(privacyHelperImpl$bgHandler$1$handleMessage$2, 500L);
        AonAuthManager aonAuthManager = (AonAuthManager) privacyHelperImpl.aonAuthManager.get();
        PrivacyHelperImpl$monitorCallback$1$onSystemReady$3 privacyHelperImpl$monitorCallback$1$onSystemReady$3 = new PrivacyHelperImpl$monitorCallback$1$onSystemReady$3();
        privacyHelperImpl$monitorCallback$1$onSystemReady$3.this$0 = privacyHelperImpl;
        VarHandle.storeStoreFence();
        aonAuthManager.addAonAuthStateListener(privacyHelperImpl$monitorCallback$1$onSystemReady$3);
        SensitiveNotificationProtectionController sensitiveNotificationProtectionController = (SensitiveNotificationProtectionController) privacyHelperImpl.sensitiveNotificationProtectionController.get();
        PrivacyHelperImpl$bgHandler$1$handleMessage$2 privacyHelperImpl$bgHandler$1$handleMessage$22 = new PrivacyHelperImpl$bgHandler$1$handleMessage$2(3);
        privacyHelperImpl$bgHandler$1$handleMessage$22.this$0 = privacyHelperImpl;
        VarHandle.storeStoreFence();
        ((SensitiveNotificationProtectionControllerImpl) sensitiveNotificationProtectionController).registerSensitiveStateListener(privacyHelperImpl$bgHandler$1$handleMessage$22);
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new PrivacyHelperImpl$monitorCallback$1$onSystemReady$5(privacyHelperImpl, null), 3);
    }
}
