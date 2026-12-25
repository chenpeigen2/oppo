package com.oplus.systemui.media.model;

import android.os.Handler;
import android.os.Message;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaEventObserverImpl$handler$1 implements Handler.Callback {
    public /* synthetic */ MediaEventObserverImpl this$0;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return this.this$0.dealHandlerMsg(message);
    }
}
