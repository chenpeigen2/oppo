package com.heytap.accessory.stream.model;

import android.os.Handler;
import android.os.HandlerThread;
import com.heytap.accessory.stream.StreamTransfer;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CallingAgentInfo {
    public StreamTransfer.EventListener a;
    public StreamTransfer.b b;
    public HandlerThread c;
    public Handler d;
    public ConcurrentHashMap e;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransactionDetails {
        public long mConnectionId;
        public int mTransactionId;
    }

    public StreamTransfer.EventListener getEventListener() {
        return this.a;
    }

    public Handler getHandler() {
        return this.d;
    }

    public HandlerThread getHandlerThread() {
        return this.c;
    }

    public StreamTransfer.b getLocalCallback() {
        return this.b;
    }

    public ConcurrentHashMap<Long, ConcurrentHashMap<Integer, TransactionDetails>> getTransactionsMap() {
        return this.e;
    }

    public void setEventListener(StreamTransfer.EventListener eventListener) {
        this.a = eventListener;
    }

    public void setLocalCallback(StreamTransfer.b bVar) {
        this.b = bVar;
    }
}
