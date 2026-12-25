package com.oplus.epona;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public enum ResponseCode {
    SUCCESS(1),
    FAILED(-1),
    /* JADX INFO: Fake field, exist only in values array */
    PERMISSION_DENY(-2);

    private int code;

    ResponseCode(int i) {
        this.code = i;
    }

    public int getCode() {
        return this.code;
    }
}
