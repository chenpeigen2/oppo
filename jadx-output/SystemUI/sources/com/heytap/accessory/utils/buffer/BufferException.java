package com.heytap.accessory.utils.buffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class BufferException extends Exception {
    private int a;

    public BufferException(String str) {
        super(str);
        this.a = -2;
    }

    public int getErrorCode() {
        return this.a;
    }
}
