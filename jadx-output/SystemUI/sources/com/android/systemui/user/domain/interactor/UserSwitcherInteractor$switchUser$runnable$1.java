package com.android.systemui.user.domain.interactor;

import android.os.RemoteException;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserSwitcherInteractor$switchUser$runnable$1 implements Runnable {
    public /* synthetic */ int $userId;
    public /* synthetic */ UserSwitcherInteractor this$0;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.this$0.activityManager.switchUser(this.$userId);
        } catch (RemoteException e) {
            Log.e("UserSwitcherInteractor", "Couldn't switch user.", e);
        }
    }
}
