package com.oplus.systemui.qs.widget;

import android.os.RemoteException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusFgsManagerController$init$1$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusFgsManagerController this$0;

    public /* synthetic */ OplusFgsManagerController$init$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                try {
                    this.this$0.mActivityManager.registerForegroundServiceObserver(this.this$0);
                    return;
                } catch (RemoteException e) {
                    e.rethrowFromSystemServer().getClass();
                    return;
                }
            case 1:
                Object obj = this.this$0.mLock;
                OplusFgsManagerController oplusFgsManagerController = this.this$0;
                synchronized (obj) {
                    oplusFgsManagerController.updateAppItemsLocked();
                }
                return;
            default:
                this.this$0.mFgsListAdapter.updateItems();
                return;
        }
    }
}
