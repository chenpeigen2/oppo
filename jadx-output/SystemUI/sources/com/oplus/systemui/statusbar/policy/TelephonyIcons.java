package com.oplus.systemui.statusbar.policy;

import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class TelephonyIcons {
    public static final int[][] DATA_TYPE = {new int[]{R.drawable.stat_signal_connected_lte_big, R.drawable.stat_signal_connected_soft_lte_big}, new int[]{R.drawable.stat_signal_connected_lte_plus_big, R.drawable.stat_signal_connected_soft_lte_big}, new int[]{R.drawable.stat_signal_connected_g_lte_big, R.drawable.stat_signal_connected_soft_g_lte_big}, new int[]{R.drawable.stat_signal_connected_2g_lte_big, R.drawable.stat_signal_connected_soft_2g_lte_big}, new int[]{R.drawable.stat_signal_connected_e_lte_big, R.drawable.stat_signal_connected_soft_e_lte_big}, new int[]{R.drawable.stat_signal_connected_h_lte_big, R.drawable.stat_signal_connected_soft_h_lte_big}, new int[]{R.drawable.stat_signal_connected_h_p_lte_big, R.drawable.stat_signal_connected_soft_h_p_lte_big}, new int[]{R.drawable.stat_signal_connected_3g_lte_big, R.drawable.stat_signal_connected_soft_3g_lte_big}, new int[]{R.drawable.stat_signal_connected_4g_lte_big, R.drawable.stat_signal_connected_soft_4g_lte_big}, new int[]{R.drawable.stat_signal_connected_4gp_lte_big, R.drawable.stat_signal_connected_soft_4gp_lte_big}, new int[]{R.drawable.stat_signal_connected_4_5g_lte_big, R.drawable.stat_signal_connected_soft_4g_lte_big}, new int[]{R.drawable.stat_signal_connected_4_5g_plus, R.drawable.stat_signal_connected_soft_4g_lte_big}, new int[]{R.drawable.stat_signal_connected_5g, R.drawable.stat_signal_connected_soft_5g}, new int[]{R.drawable.stat_signal_connected_5g, R.drawable.stat_signal_connected_soft_5g}, new int[]{R.drawable.stat_signal_connected_5g, R.drawable.stat_signal_connected_soft_5g}, new int[]{R.drawable.stat_signal_connected_5g, R.drawable.stat_signal_connected_soft_5g}, new int[]{R.drawable.stat_signal_connected_5g, R.drawable.stat_signal_connected_soft_5g}, new int[]{R.drawable.stat_sys_data_fully_connected_5g_uwb_global, R.drawable.stat_signal_connected_soft_5g}, new int[]{R.drawable.ic_vowifi, R.drawable.ic_vowifi}, new int[]{R.drawable.ic_vowifi_calling, R.drawable.ic_vowifi_calling}};
    public static final SignalIcon$MobileIconGroup E;
    public static final SignalIcon$MobileIconGroup FIVE_DOT_FIVE_G;
    public static final SignalIcon$MobileIconGroup FIVE_G;
    public static final SignalIcon$MobileIconGroup FIVE_G_A;
    public static final SignalIcon$MobileIconGroup FIVE_G_BASIC;
    public static final SignalIcon$MobileIconGroup FIVE_G_E;
    public static final SignalIcon$MobileIconGroup FIVE_G_PLUS;
    public static final SignalIcon$MobileIconGroup FIVE_G_PLUS_PLUS;
    public static final SignalIcon$MobileIconGroup FIVE_G_SA;
    public static final SignalIcon$MobileIconGroup FIVE_G_UC;
    public static final SignalIcon$MobileIconGroup FIVE_G_UWB;
    public static final SignalIcon$MobileIconGroup FOUR_DOT_FIVE_G;
    public static final SignalIcon$MobileIconGroup FOUR_DOT_FIVE_G_PLUS;
    public static final SignalIcon$MobileIconGroup FOUR_G;
    public static final SignalIcon$MobileIconGroup FOUR_G_PLUS;
    public static final SignalIcon$MobileIconGroup G;
    public static final SignalIcon$MobileIconGroup H;
    public static final SignalIcon$MobileIconGroup H_PLUS;
    public static final SignalIcon$MobileIconGroup LTE;
    public static final SignalIcon$MobileIconGroup LTE_CA_5G_E;
    public static final SignalIcon$MobileIconGroup LTE_PLUS;
    public static final SignalIcon$MobileIconGroup NR_5G;
    public static final SignalIcon$MobileIconGroup NR_5G_PLUS;
    public static final SignalIcon$MobileIconGroup ONE_X;
    public static final SignalIcon$MobileIconGroup THREE_G;
    public static final SignalIcon$MobileIconGroup THREE_G_PLUS;
    public static final SignalIcon$MobileIconGroup TIGO_5G_CONNECTED;
    public static final SignalIcon$MobileIconGroup TIGO_5G_NOT_RESTRICTED;
    public static final SignalIcon$MobileIconGroup TWO_G;
    public static final SignalIcon$MobileIconGroup UNKNOWN;

    static {
        new SignalIcon$MobileIconGroup("CARRIER_NETWORK_CHANGE", R.string.carrier_network_change_mode, 0);
        THREE_G = new SignalIcon$MobileIconGroup("3G", R.string.data_connection_3g, R.drawable.stat_signal_connected_3g_lte_big);
        THREE_G_PLUS = new SignalIcon$MobileIconGroup("3G+", R.string.data_connection_3g, R.drawable.stat_signal_connected_3gp_lte_big);
        new SignalIcon$MobileIconGroup("WFC", 0, 0);
        UNKNOWN = new SignalIcon$MobileIconGroup("Unknown", 0, 0);
        E = new SignalIcon$MobileIconGroup("E", R.string.data_connection_edge, R.drawable.stat_signal_connected_e_lte_big);
        ONE_X = new SignalIcon$MobileIconGroup("1X", R.string.data_connection_cdma, R.drawable.stat_signal_connected_g_lte_big);
        G = new SignalIcon$MobileIconGroup("G", R.string.data_connection_gprs, R.drawable.stat_signal_connected_g_lte_big);
        TWO_G = new SignalIcon$MobileIconGroup("2G", R.string.data_connection_gprs, R.drawable.stat_signal_connected_2g_lte_big);
        H = new SignalIcon$MobileIconGroup("H", R.string.data_connection_3_5g, R.drawable.stat_signal_connected_h_lte_big);
        H_PLUS = new SignalIcon$MobileIconGroup("H+", R.string.data_connection_3_5g_plus, R.drawable.stat_signal_connected_h_p_lte_big);
        FOUR_G = new SignalIcon$MobileIconGroup("4G", R.string.data_connection_4g, R.drawable.stat_signal_connected_4g_lte_big);
        FOUR_G_PLUS = new SignalIcon$MobileIconGroup("4G+", R.string.data_connection_4g_plus, R.drawable.stat_signal_connected_4gp_lte_big);
        FOUR_DOT_FIVE_G = new SignalIcon$MobileIconGroup("4.5G", R.string.quick_settings_data_connection_4_5G, R.drawable.stat_signal_connected_4_5g_lte_big);
        FOUR_DOT_FIVE_G_PLUS = new SignalIcon$MobileIconGroup("4.5G+", R.string.quick_settings_data_connection_4_5G_plus, R.drawable.stat_signal_connected_4_5g_plus);
        LTE = new SignalIcon$MobileIconGroup("LTE", R.string.data_connection_lte, R.drawable.stat_signal_connected_lte_big);
        LTE_PLUS = new SignalIcon$MobileIconGroup("LTE+", R.string.data_connection_lte_plus, R.drawable.stat_signal_connected_lte_plus_big);
        LTE_CA_5G_E = new SignalIcon$MobileIconGroup("5Ge", R.string.data_connection_5ge_html, R.drawable.stat_signal_connected_5g);
        NR_5G = new SignalIcon$MobileIconGroup("5G", R.string.data_connection_5g, R.drawable.stat_signal_connected_5g);
        NR_5G_PLUS = new SignalIcon$MobileIconGroup("5G_PLUS", R.string.data_connection_5g, R.drawable.stat_signal_connected_5g);
        FIVE_G_UC = new SignalIcon$MobileIconGroup("5GUC", R.string.data_connection_5g_uc, R.drawable.stat_sys_data_fully_connected_5g_uc);
        FIVE_G_PLUS = new SignalIcon$MobileIconGroup("5G+", R.string.data_connection_5g_plus, R.drawable.stat_sys_data_fully_connected_5g_plus);
        FIVE_G_PLUS_PLUS = new SignalIcon$MobileIconGroup("5G++", R.string.data_connection_5g_plus_plus, R.drawable.stat_sys_data_fully_connected_5g_plus_plus);
        FIVE_G_E = new SignalIcon$MobileIconGroup("5GE", R.string.data_connection_5g_e, R.drawable.stat_sys_data_fully_connected_5g_e);
        FIVE_G_A = new SignalIcon$MobileIconGroup("5GA", R.string.data_connection_5g_a, R.drawable.stat_sys_data_fully_connected_5g_a);
        FIVE_DOT_FIVE_G = new SignalIcon$MobileIconGroup("5.5G", R.string.data_connection_5_dot_5g, R.drawable.stat_sys_data_fully_connected_5_dot_5g);
        TIGO_5G_CONNECTED = new SignalIcon$MobileIconGroup("TIGO_5G_CONNECTED", R.string.data_connection_5g, R.drawable.stat_cust_tigo_5g_connect_legacy);
        TIGO_5G_NOT_RESTRICTED = new SignalIcon$MobileIconGroup("TIGO_5G_NOT_RESTRICTED", R.string.data_connection_5g, R.drawable.stat_cust_tigo_5g_full_legacy);
        new SignalIcon$MobileIconGroup("DataDisabled", R.string.cell_data_off_content_description, 0);
        new SignalIcon$MobileIconGroup("NotDefaultData", R.string.not_default_data_content_description, 0);
        FIVE_G = new SignalIcon$MobileIconGroup("5G", R.string.data_connection_5g, R.drawable.stat_signal_connected_5g);
        FIVE_G_BASIC = new SignalIcon$MobileIconGroup("5GBasic", R.string.data_connection_5g_basic, R.drawable.stat_signal_connected_5g);
        FIVE_G_UWB = new SignalIcon$MobileIconGroup("5GUWB", R.string.data_connection_5g_uwb, R.drawable.stat_sys_data_fully_connected_5g_uwb_global);
        FIVE_G_SA = new SignalIcon$MobileIconGroup("5GSA", R.string.data_connection_5g_sa, R.drawable.stat_signal_connected_5g);
        new SignalIcon$MobileIconGroup("VoWIFI", 0, R.drawable.ic_vowifi);
        new SignalIcon$MobileIconGroup("VoWIFICall", 0, R.drawable.ic_vowifi_calling);
    }
}
