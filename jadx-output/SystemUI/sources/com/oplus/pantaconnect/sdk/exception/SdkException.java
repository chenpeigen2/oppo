package com.oplus.pantaconnect.sdk.exception;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SdkException extends Exception {
    private final int code;
    private final String msg;

    public SdkException(int i, String str) {
        super(str);
        this.code = i;
        this.msg = str;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }
}
