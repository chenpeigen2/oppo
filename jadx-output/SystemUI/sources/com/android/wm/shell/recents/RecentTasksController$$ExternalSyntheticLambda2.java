package com.android.wm.shell.recents;

import android.app.KeyguardManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$$ExternalSyntheticLambda2 implements KeyguardManager.KeyguardLockedStateListener {
    public /* synthetic */ RecentTasksController f$0;

    @Override // android.app.KeyguardManager.KeyguardLockedStateListener
    public final void onKeyguardLockedStateChanged(boolean z) {
        this.f$0.lambda$onInit$0(z);
    }
}
