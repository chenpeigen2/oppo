package com.android.systemui.statusbar.connectivity;

import com.android.settingslib.AccessibilityContentDescriptions;
import com.android.settingslib.SignalIcon$IconGroup;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class WifiIcons {
    public static final int QS_WIFI_DISCONNECTED;
    public static final SignalIcon$IconGroup UNMERGED_WIFI;
    public static final int[] WIFI_FULL_ICONS;
    public static final int[] WIFI_NO_INTERNET_ICONS;

    static {
        int[] iconsBasedOnFlag = getIconsBasedOnFlag();
        WIFI_FULL_ICONS = iconsBasedOnFlag;
        int i = iconsBasedOnFlag[0];
        int[] errorIconsBasedOnFlag = getErrorIconsBasedOnFlag();
        WIFI_NO_INTERNET_ICONS = errorIconsBasedOnFlag;
        int[][] iArr = {errorIconsBasedOnFlag, iconsBasedOnFlag};
        QS_WIFI_DISCONNECTED = R.drawable.ic_qs_wifi_disconnected;
        int noNetworkBasedOnFlag = getNoNetworkBasedOnFlag();
        int length = iArr[0].length;
        UNMERGED_WIFI = new SignalIcon$IconGroup("Wi-Fi Icons", iArr, iArr, AccessibilityContentDescriptions.WIFI_CONNECTION_STRENGTH, noNetworkBasedOnFlag, android.R.drawable.list_section_header_holo_light, noNetworkBasedOnFlag, android.R.drawable.list_section_header_holo_light, R.string.accessibility_no_wifi);
    }

    private static int[] getErrorIconsBasedOnFlag() {
        return new int[]{R.drawable.ic_wifi_0_error, R.drawable.ic_wifi_1_error, R.drawable.ic_wifi_2_error, R.drawable.ic_wifi_2_error, R.drawable.ic_wifi_3_error};
    }

    private static int[] getIconsBasedOnFlag() {
        return new int[]{R.drawable.ic_wifi_0, R.drawable.ic_wifi_1, R.drawable.ic_wifi_2, R.drawable.ic_wifi_2, R.drawable.ic_wifi_3};
    }

    private static int getNoNetworkBasedOnFlag() {
        return R.drawable.ic_wifi_0;
    }
}
