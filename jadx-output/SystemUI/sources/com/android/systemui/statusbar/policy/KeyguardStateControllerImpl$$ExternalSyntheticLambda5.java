package com.android.systemui.statusbar.policy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyguardStateControllerImpl$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ KeyguardStateControllerImpl f$0;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardStateControllerImpl keyguardStateControllerImpl = this.f$0;
        keyguardStateControllerImpl.mKeyguardUpdateMonitor.registerCallback(keyguardStateControllerImpl.mKeyguardUpdateMonitorCallback);
    }
}
