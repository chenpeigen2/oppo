package com.heytap.accessory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class Config {
    public static final int OAF_LAN_VERSION = 20403;
    public static final int SDK_LAN_VERSION = 30005;
    private static final int SDK_VERSION = 30030;
    public static final int SDK_VERSION_20201 = 20201;
    private static final String SDK_VERSION_NAME = "3.0.30";
    private static final String TAG = "Config";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Permission {
        public static final String AWAKENABLE = "com.heytap.accessory.permission.AWAKENABLE";
        public static final String DISCOVERY = "com.heytap.accessory.permission.DISCOVERY";
        public static final String MESSAGE = "com.heytap.accessory.permission.PUSH_MESSAGE";
    }

    private Config() {
    }

    public static int getSdkVersionCode() {
        return SDK_VERSION;
    }

    public static String getSdkVersionName() {
        return SDK_VERSION_NAME;
    }
}
