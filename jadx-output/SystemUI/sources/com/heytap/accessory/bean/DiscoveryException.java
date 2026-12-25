package com.heytap.accessory.bean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DiscoveryException extends GeneralException {
    public static final int ERROR_NONE = 0;
    public static final int ERROR_PARAMETER = 3;
    public static final int ERROR_REMOTE = 1;
    public static final int ERROR_UNINITIALIZED = 2;

    private DiscoveryException(int i, String str) {
        super(i, str);
    }

    public static DiscoveryException create(int i, String str) {
        return new DiscoveryException(i, str);
    }
}
