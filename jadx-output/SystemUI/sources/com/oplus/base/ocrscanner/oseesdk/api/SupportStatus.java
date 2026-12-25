package com.oplus.base.ocrscanner.oseesdk.api;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SupportStatus {
    public static final int INSTALLED_BELOW_17 = 1001;
    public static final SupportStatus INSTANCE = new SupportStatus();
    public static final int OSEE_SUPPORTED_AND_INSTALLED = 1003;
    public static final int OSEE_SUPPORTED_BUT_INCOMPLETE = 1002;
    public static final int SCAN_NOT_SUPPORTED = 1000;
    public static final int UNKNOWN = 0;

    private SupportStatus() {
    }
}
