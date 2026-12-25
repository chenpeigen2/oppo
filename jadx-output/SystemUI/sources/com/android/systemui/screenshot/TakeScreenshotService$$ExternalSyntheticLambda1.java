package com.android.systemui.screenshot;

import android.net.Uri;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TakeScreenshotService$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ Messenger f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) throws RemoteException {
        Messenger messenger = this.f$0;
        Uri uri = (Uri) obj;
        int i = TakeScreenshotService.$r8$clinit;
        try {
            messenger.send(Message.obtain(null, 1, uri));
        } catch (RemoteException e) {
            Log.d("Screenshot", "ignored remote exception", e);
        }
    }
}
