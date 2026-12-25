package com.android.keyguard;

import android.util.Log;
import com.android.keyguard.AdminSecondaryLockScreenController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AdminSecondaryLockScreenController$4$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AdminSecondaryLockScreenController.AnonymousClass4 f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        AdminSecondaryLockScreenController.AnonymousClass4 anonymousClass4 = this.f$0;
        anonymousClass4.this$0.dismiss(this.f$1);
        Log.w("AdminSecondaryLockScreenController", "Timed out waiting for secondary lockscreen content.");
    }
}
