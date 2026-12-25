package com.oplus.flashback.monitor;

import com.oplus.flashbackmsgsdk.MessageStub;
import com.oplus.flashbacksdk.IViewsSession;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MessageContainer {
    public IViewsSession session;
    public MessageStub stub;

    public IViewsSession getSession() {
        return this.session;
    }

    public MessageStub getStub() {
        return this.stub;
    }

    public void setSession(IViewsSession iViewsSession) {
        this.session = iViewsSession;
    }

    public void setStub(MessageStub messageStub) {
        this.stub = messageStub;
    }
}
