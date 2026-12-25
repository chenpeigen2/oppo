package com.android.systemui.recordissue;

import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TraceurConnection$sendMessage$1 implements Runnable {
    public /* synthetic */ Message $msg;
    public /* synthetic */ TraceurConnection this$0;

    @Override // java.lang.Runnable
    public final void run() throws RemoteException {
        Messenger binder = this.this$0.getBinder();
        binder.getClass();
        binder.send(this.$msg);
    }
}
