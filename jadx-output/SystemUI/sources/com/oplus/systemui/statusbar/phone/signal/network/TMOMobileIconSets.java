package com.oplus.systemui.statusbar.phone.signal.network;

import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.systemui.R;
import com.oplus.systemui.statusbar.policy.TelephonyIcons;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class TMOMobileIconSets extends MobileIconSetsSignalFive {
    public static final Companion Companion = new Companion();
    private static final SignalIcon$MobileIconGroup ICON_4G_H_PLUS;
    private static int[][] TMO_DATA_TYPE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SignalIcon$MobileIconGroup getICON_4G_H_PLUS() {
            return TMOMobileIconSets.ICON_4G_H_PLUS;
        }

        public final int[][] getTMO_DATA_TYPE() {
            return TMOMobileIconSets.TMO_DATA_TYPE;
        }

        public final int getTMO_ICON_2G() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_2g;
        }

        public final int getTMO_ICON_3G() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_3g;
        }

        public final int getTMO_ICON_4G() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_tmo_4g_lte;
        }

        public final int getTMO_ICON_4G_H_PLUS() {
            Companion companion = TMOMobileIconSets.Companion;
            return -1;
        }

        public final int getTMO_ICON_4G_PLUS() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_tmo_4g_plus_lte;
        }

        public final int getTMO_ICON_4_5G() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_tmo_4g_plus_lte;
        }

        public final int getTMO_ICON_5G() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_tmo_5g;
        }

        public final int getTMO_ICON_5G_BASIC() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_tmo_5g;
        }

        public final int getTMO_ICON_5G_E() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_tmo_5g;
        }

        public final int getTMO_ICON_5G_PLUS() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_tmo_5g;
        }

        public final int getTMO_ICON_5G_SA() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_tmo_5g;
        }

        public final int getTMO_ICON_5G_UC() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_5g_uc;
        }

        public final int getTMO_ICON_5G_UWB() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_tmo_5g;
        }

        public final int getTMO_ICON_E() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_e;
        }

        public final int getTMO_ICON_G() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_g;
        }

        public final int getTMO_ICON_H() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_h;
        }

        public final int getTMO_ICON_H_PLUS() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_h_plus;
        }

        public final int getTMO_ICON_LTE() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_tmo_4g_lte;
        }

        public final int getTMO_ICON_LTE_PLUS() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.stat_sys_data_fully_connected_tmo_4g_plus_lte;
        }

        public final int getTMO_ICON_VOWIFI() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.ic_vowifi;
        }

        public final int getTMO_ICON_VOWIFI_CALLING() {
            Companion companion = TMOMobileIconSets.Companion;
            return R.drawable.ic_vowifi_calling;
        }

        public final void setTMO_DATA_TYPE(int[][] iArr) {
            TMOMobileIconSets.TMO_DATA_TYPE = iArr;
        }
    }

    static {
        int[][] iArr = TelephonyIcons.DATA_TYPE;
        TMO_DATA_TYPE = new int[][]{new int[]{R.drawable.stat_signal_connected_lte_big, R.drawable.stat_sys_data_fully_connected_tmo_4g_lte}, new int[]{R.drawable.stat_signal_connected_lte_plus_big, R.drawable.stat_sys_data_fully_connected_tmo_4g_lte}, new int[]{R.drawable.stat_signal_connected_g_lte_big, R.drawable.stat_sys_data_fully_connected_g}, new int[]{R.drawable.stat_signal_connected_2g_lte_big, R.drawable.stat_sys_data_fully_connected_2g}, new int[]{R.drawable.stat_signal_connected_e_lte_big, R.drawable.stat_sys_data_fully_connected_e}, new int[]{R.drawable.stat_signal_connected_h_lte_big, R.drawable.stat_sys_data_fully_connected_h}, new int[]{R.drawable.stat_signal_connected_h_p_lte_big, R.drawable.stat_sys_data_fully_connected_h_plus}, new int[]{R.drawable.stat_signal_connected_3g_lte_big, R.drawable.stat_sys_data_fully_connected_3g}, new int[]{R.drawable.stat_signal_connected_4g_lte_big, R.drawable.stat_sys_data_fully_connected_tmo_4g_lte}, new int[]{R.drawable.stat_signal_connected_4gp_lte_big, R.drawable.stat_sys_data_fully_connected_tmo_4g_plus_lte}, new int[]{R.drawable.stat_signal_connected_4_5g_lte_big, R.drawable.stat_sys_data_fully_connected_tmo_4g_plus_lte}, new int[]{R.drawable.stat_signal_connected_5g, R.drawable.stat_sys_data_fully_connected_tmo_5g}, new int[]{R.drawable.stat_signal_connected_5g, R.drawable.stat_sys_data_fully_connected_tmo_5g}, new int[]{R.drawable.stat_signal_connected_5g, R.drawable.stat_sys_data_fully_connected_tmo_5g}, new int[]{R.drawable.stat_signal_connected_5g, R.drawable.stat_sys_data_fully_connected_tmo_5g}, new int[]{R.drawable.stat_signal_connected_5g, R.drawable.stat_sys_data_fully_connected_tmo_5g}, new int[]{R.drawable.stat_sys_data_fully_connected_5g_uwb_global, R.drawable.stat_sys_data_fully_connected_tmo_5g}, new int[]{R.drawable.stat_sys_data_fully_connected_5g_uc, R.drawable.stat_sys_data_fully_connected_5g_uc}, new int[]{R.drawable.ic_vowifi, R.drawable.ic_vowifi}, new int[]{R.drawable.ic_vowifi_calling, R.drawable.ic_vowifi_calling}, new int[]{-1, R.drawable.stat_signal_connected_4g_lte_big}};
        ICON_4G_H_PLUS = new SignalIcon$MobileIconGroup("4G", R.string.data_connection_4g, -1);
    }
}
