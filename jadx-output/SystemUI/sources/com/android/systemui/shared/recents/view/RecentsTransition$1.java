package com.android.systemui.shared.recents.view;

import android.os.Bundle;
import android.os.Handler;
import android.os.IRemoteCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
class RecentsTransition$1 extends IRemoteCallback.Stub {
    final /* synthetic */ Runnable val$animationStartCallback;
    final /* synthetic */ Handler val$handler;

    public RecentsTransition$1(Handler handler, Runnable runnable) {
        this.val$handler = handler;
        this.val$animationStartCallback = runnable;
    }

    public void sendResult(Bundle bundle) {
        this.val$handler.post(this.val$animationStartCallback);
    }
}
