package com.android.systemui.statusbar.phone;

import com.android.keyguard.KeyguardUpdateMonitor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DozeParameters$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DozeParameters f$0;
    public /* synthetic */ KeyguardUpdateMonitor f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$1.registerCallback(this.f$0.mKeyguardVisibilityCallback);
    }
}
