package com.oplus.systemui.statusbar.notification.helper;

import com.oplus.systemui.notification.aon.AonAuthManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PrivacyHelperImpl$monitorCallback$1$onSystemReady$3 implements AonAuthManager.IAonAuthStateListener {
    public /* synthetic */ PrivacyHelperImpl this$0;

    @Override // com.oplus.systemui.notification.aon.AonAuthManager.IAonAuthStateListener
    public final void onAuthStateChange(Boolean bool) {
        this.this$0.notifyAppEncryptListener();
    }
}
