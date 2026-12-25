package com.android.systemui.keyguard;

import android.os.RemoteException;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DismissCallbackRegistry$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DismissCallbackWrapper f$0;

    public /* synthetic */ DismissCallbackRegistry$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        DismissCallbackWrapper dismissCallbackWrapper = this.f$0;
        switch (i) {
            case 0:
                try {
                    dismissCallbackWrapper.mCallback.onDismissSucceeded();
                    break;
                } catch (RemoteException e) {
                    Log.i("DismissCallbackWrapper", "Failed to call callback", e);
                    return;
                }
            default:
                try {
                    dismissCallbackWrapper.mCallback.onDismissCancelled();
                    break;
                } catch (RemoteException e2) {
                    Log.i("DismissCallbackWrapper", "Failed to call callback", e2);
                }
        }
    }
}
