package com.android.systemui.statusbar.pipeline.wifi.shared.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class WifiNetworkModelKt {
    public static final String COL_HOTSPOT = "hotspot";
    public static final String COL_LEVEL = "level";
    public static final String COL_NETWORK_TYPE = "type";
    public static final String COL_NUM_LEVELS = "maxLevel";
    public static final String COL_SHOW_EXCLAMATION = "showExclamation";
    public static final String COL_SSID = "ssid";
    public static final String COL_SUB_ID = "subscriptionId";
    private static final String DO_NOT_USE_COPY_ERROR = "This should only be an issue if the caller incorrectly used `copy` to get a new instance. Please use the `of` method instead.";
    private static final String LEVEL_DEFAULT = null;
    private static final String NUM_LEVELS_DEFAULT = null;
    private static final String SUB_ID_DEFAULT = null;
    public static final String TYPE_ACTIVE = "Active";
    public static final String TYPE_CARRIER_MERGED = "CarrierMerged";
    public static final String TYPE_INACTIVE = "Inactive";
    public static final String TYPE_UNAVAILABLE = "Unavailable";

    public static final String getLEVEL_DEFAULT() {
        return LEVEL_DEFAULT;
    }

    public static final String getNUM_LEVELS_DEFAULT() {
        return NUM_LEVELS_DEFAULT;
    }

    public static final String getSUB_ID_DEFAULT() {
        return SUB_ID_DEFAULT;
    }
}
