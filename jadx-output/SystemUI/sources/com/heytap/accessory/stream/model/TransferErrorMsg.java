package com.heytap.accessory.stream.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TransferErrorMsg {
    public long a;
    public int b;
    public int c;

    public long getConnectionId() {
        return this.a;
    }

    public int getErrorCode() {
        return this.c;
    }

    public int getTransactionId() {
        return this.b;
    }
}
