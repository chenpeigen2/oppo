package com.oplus.systemui.statusbar.phone.signal.network;

import com.android.systemui.R;
import com.oplus.systemui.statusbar.policy.MobileIconSets;
import com.oplus.systemui.statusbar.policy.TelephonyIcons;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BigTypeMobileIconSets extends MobileIconSets {
    private static int[][] BIG_FIVE_DATA_TYPE;
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int[][] getBIG_FIVE_DATA_TYPE() {
            return BigTypeMobileIconSets.BIG_FIVE_DATA_TYPE;
        }

        public final int getBIG_FIVE_ICON_2G() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_2g_lte_big;
        }

        public final int getBIG_FIVE_ICON_3G() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_3g_lte_big;
        }

        public final int getBIG_FIVE_ICON_4G() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_big_4g;
        }

        public final int getBIG_FIVE_ICON_4G_PLUS() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_big_4g_plus;
        }

        public final int getBIG_FIVE_ICON_4_5G() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_4_5g_lte_big;
        }

        public final int getBIG_FIVE_ICON_5G() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_big_5g;
        }

        public final int getBIG_FIVE_ICON_5G_BASIC() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_big_5g;
        }

        public final int getBIG_FIVE_ICON_5G_E() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_big_5g;
        }

        public final int getBIG_FIVE_ICON_5G_PLUS() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_big_5g;
        }

        public final int getBIG_FIVE_ICON_5G_SA() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_big_5g;
        }

        public final int getBIG_FIVE_ICON_5G_UWB() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_big_5g;
        }

        public final int getBIG_FIVE_ICON_E() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_e_lte_big;
        }

        public final int getBIG_FIVE_ICON_G() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_g_lte_big;
        }

        public final int getBIG_FIVE_ICON_H() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_h_lte_big;
        }

        public final int getBIG_FIVE_ICON_H_PLUS() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_h_p_lte_big;
        }

        public final int getBIG_FIVE_ICON_LTE() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_lte_big;
        }

        public final int getBIG_FIVE_ICON_LTE_PLUS() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.stat_signal_connected_lte_plus_big;
        }

        public final int getBIG_FIVE_ICON_VOWIFI() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.ic_vowifi;
        }

        public final int getBIG_FIVE_ICON_VOWIFI_CALLING() {
            Companion companion = BigTypeMobileIconSets.Companion;
            return R.drawable.ic_vowifi_calling;
        }

        public final void setBIG_FIVE_DATA_TYPE(int[][] iArr) {
            BigTypeMobileIconSets.BIG_FIVE_DATA_TYPE = iArr;
        }
    }

    static {
        int[][] iArr = TelephonyIcons.DATA_TYPE;
        BIG_FIVE_DATA_TYPE = new int[][]{new int[]{R.drawable.stat_signal_connected_lte_big, R.drawable.stat_signal_connected_lte_big}, new int[]{R.drawable.stat_signal_connected_lte_plus_big, R.drawable.stat_signal_connected_lte_big}, new int[]{R.drawable.stat_signal_connected_g_lte_big, R.drawable.stat_signal_connected_g_lte_big}, new int[]{R.drawable.stat_signal_connected_2g_lte_big, R.drawable.stat_signal_connected_2g_lte_big}, new int[]{R.drawable.stat_signal_connected_e_lte_big, R.drawable.stat_signal_connected_e_lte_big}, new int[]{R.drawable.stat_signal_connected_h_lte_big, R.drawable.stat_signal_connected_h_lte_big}, new int[]{R.drawable.stat_signal_connected_h_p_lte_big, R.drawable.stat_signal_connected_h_p_lte_big}, new int[]{R.drawable.stat_signal_connected_3g_lte_big, R.drawable.stat_signal_connected_3g_lte_big}, new int[]{R.drawable.stat_signal_connected_4g_lte_big, R.drawable.stat_signal_connected_big_4g}, new int[]{R.drawable.stat_signal_connected_4gp_lte_big, R.drawable.stat_signal_connected_big_4g_plus}, new int[]{R.drawable.stat_signal_connected_4_5g_lte_big, R.drawable.stat_signal_connected_4_5g_lte_big}, new int[]{R.drawable.stat_signal_connected_5g, R.drawable.stat_signal_connected_big_5g}, new int[]{R.drawable.stat_signal_connected_5g, R.drawable.stat_signal_connected_big_5g}, new int[]{R.drawable.stat_signal_connected_5g, R.drawable.stat_signal_connected_big_5g}, new int[]{R.drawable.stat_signal_connected_5g, R.drawable.stat_signal_connected_big_5g}, new int[]{R.drawable.stat_signal_connected_5g, R.drawable.stat_signal_connected_big_5g}, new int[]{R.drawable.stat_sys_data_fully_connected_5g_uwb_global, R.drawable.stat_signal_connected_big_5g}, new int[]{R.drawable.ic_vowifi, R.drawable.ic_vowifi}, new int[]{R.drawable.ic_vowifi_calling, R.drawable.ic_vowifi_calling}};
    }

    @Override // com.oplus.systemui.statusbar.policy.MobileIconSets
    public final int getDataTypeIcon(int i, boolean z) {
        if (z) {
            int[][] iArr = TelephonyIcons.DATA_TYPE;
            for (int i2 = 0; i2 < 20; i2++) {
                int[] iArr2 = TelephonyIcons.DATA_TYPE[i2];
                if (iArr2[0] == i) {
                    return iArr2[1];
                }
            }
        } else {
            int length = BIG_FIVE_DATA_TYPE.length;
            for (int i3 = 0; i3 < length; i3++) {
                int[] iArr3 = BIG_FIVE_DATA_TYPE[i3];
                if (iArr3[0] == i) {
                    return iArr3[1];
                }
            }
        }
        return i;
    }
}
