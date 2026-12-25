package com.heytap.accessory.bean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class GeneralException extends Exception {
    private int mErrorCode;

    public GeneralException(int i, String str) {
        super(str);
        this.mErrorCode = i;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public GeneralException() {
    }

    public GeneralException(int i, String str, Throwable th) {
        super(str, th);
        this.mErrorCode = i;
    }
}
