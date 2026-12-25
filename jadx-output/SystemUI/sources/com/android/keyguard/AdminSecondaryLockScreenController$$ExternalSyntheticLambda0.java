package com.android.keyguard;

import android.os.IBinder;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AdminSecondaryLockScreenController$$ExternalSyntheticLambda0 implements IBinder.DeathRecipient {
    public /* synthetic */ AdminSecondaryLockScreenController f$0;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.f$0.hide();
        Log.d("AdminSecondaryLockScreenController", "KeyguardClient service died");
    }
}
