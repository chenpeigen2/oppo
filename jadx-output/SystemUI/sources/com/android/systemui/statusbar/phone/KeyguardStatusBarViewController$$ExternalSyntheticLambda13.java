package com.android.systemui.statusbar.phone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda13 implements Runnable {
    public /* synthetic */ KeyguardStatusBarViewController f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$0;
        boolean z = this.f$1;
        int i = KeyguardStatusBarViewController.$r8$clinit;
        ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).setUserSwitcherEnabled(z);
    }
}
