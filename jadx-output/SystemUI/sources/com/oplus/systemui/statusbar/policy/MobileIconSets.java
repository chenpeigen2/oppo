package com.oplus.systemui.statusbar.policy;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.VectorDrawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.R;
import com.heytap.accessory.constant.AFConstants;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class MobileIconSets {
    private static final String TAG = "MobileIconSets";
    public static final Companion Companion = new Companion();
    private static final int[] STACKED_SIGNAL_STRENGTH_PRIMARY = {R.drawable.stat_signal_lte_signal_stacked_primary_0, R.drawable.stat_signal_lte_signal_stacked_primary_1, R.drawable.stat_signal_lte_signal_stacked_primary_2, R.drawable.stat_signal_lte_signal_stacked_primary_3, R.drawable.stat_signal_lte_signal_stacked_primary_4};
    private static final int[] STACKED_SIGNAL_STRENGTH_SECONDARY = {R.drawable.stat_signal_lte_signal_stacked_secondary_0, R.drawable.stat_signal_lte_signal_stacked_secondary_1, R.drawable.stat_signal_lte_signal_stacked_secondary_2, R.drawable.stat_signal_lte_signal_stacked_secondary_3, R.drawable.stat_signal_lte_signal_stacked_secondary_4};
    private static final int[] STACKED_SIGNAL_STRENGTH_PRIMARY_NO_VOICE = {R.drawable.stat_signal_single_stacked_novoice_0, R.drawable.stat_signal_signal_stacked_novoice_1, R.drawable.stat_signal_signal_stacked_novoice_2, R.drawable.stat_signal_signal_stacked_novoice_3, R.drawable.stat_signal_signal_stacked_novoice_4};
    private static final int[] STACKED_SIGNAL_STRENGTH_SECONDARY_NO_VOICE = {R.drawable.stat_signal_single_stacked_novoice_secondary_0, R.drawable.stat_signal_single_stacked_novoice_secondary_1, R.drawable.stat_signal_single_stacked_novoice_secondary_2, R.drawable.stat_signal_single_stacked_novoice_secondary_3, R.drawable.stat_signal_single_stacked_novoice_secondary_4};
    private static final int[] STACKED_SIGNAL_STRENGTH_SOFT_PRIMARY = {R.drawable.stat_signal_soft_signal_stacked_primary_0, R.drawable.stat_signal_soft_signal_stacked_primary_1, R.drawable.stat_signal_soft_signal_stacked_primary_2, R.drawable.stat_signal_soft_signal_stacked_primary_3, R.drawable.stat_signal_soft_signal_stacked_primary_4};
    private static final int[] STACKED_SIGNAL_STRENGTH_SOFT_SECONDARY = {R.drawable.stat_signal_soft_signal_stacked_secondary_0, R.drawable.stat_signal_soft_signal_stacked_secondary_1, R.drawable.stat_signal_soft_signal_stacked_secondary_2, R.drawable.stat_signal_soft_signal_stacked_secondary_3, R.drawable.stat_signal_soft_signal_stacked_secondary_4};
    private static final int[] SIGNAL_STRENGTH = {R.drawable.stat_signal_signal_lte_single_0, R.drawable.stat_signal_signal_lte_single_1, R.drawable.stat_signal_signal_lte_single_2, R.drawable.stat_signal_signal_lte_single_3, R.drawable.stat_signal_signal_lte_single_4};
    private static final int[] SIGNAL_STRENGTH_NO_VOICE = {R.drawable.stat_signal_single_novoice_0, R.drawable.stat_signal_signal_novoice_1, R.drawable.stat_signal_signal_novoice_2, R.drawable.stat_signal_signal_novoice_3, R.drawable.stat_signal_signal_novoice_4};
    private static final int[] SIGNAL_STRENGTH_SOFT = {R.drawable.stat_signal_soft_signal_0, R.drawable.stat_signal_soft_signal_1, R.drawable.stat_signal_soft_signal_2, R.drawable.stat_signal_soft_signal_3, R.drawable.stat_signal_soft_signal_4};
    private static final int[] SIGNAL_STRENGTH_OS17 = {R.drawable.stat_signal_signal_lte_single_0_os17, R.drawable.stat_signal_signal_lte_single_1_os17, R.drawable.stat_signal_signal_lte_single_2_os17, R.drawable.stat_signal_signal_lte_single_3_os17, R.drawable.stat_signal_signal_lte_single_4_os17};
    private static final int[] SIGNAL_STRENGTH_SOFT_OS17 = {R.drawable.stat_signal_soft_signal_0_os17, R.drawable.stat_signal_soft_signal_1_os17, R.drawable.stat_signal_soft_signal_2_os17, R.drawable.stat_signal_soft_signal_3_os17, R.drawable.stat_signal_soft_signal_4_os17};
    private static final int[] SIGNAL_STRENGTH_NO_VOICE_OS17 = {R.drawable.stat_signal_single_novoice_0_os17, R.drawable.stat_signal_signal_novoice_1_os17, R.drawable.stat_signal_signal_novoice_2_os17, R.drawable.stat_signal_signal_novoice_3_os17, R.drawable.stat_signal_signal_novoice_4_os17};
    private static final int[] DATA_ACTIVITY_DIRECTION_OS17 = {R.drawable.stat_signal_activity_default_public_os17, R.drawable.stat_signal_activity_in_public_os17, R.drawable.stat_signal_activity_out_public_os17, R.drawable.stat_signal_activity_inout_public_os17, R.drawable.stat_signal_activity_default_public_os17};
    private static final int[] DATA_ACTIVITY_DIRECTION_SOFT_OS17 = {R.drawable.stat_signal_activity_soft_default_public_os17, R.drawable.stat_signal_activity_soft_in_public_os17, R.drawable.stat_signal_activity_soft_out_public_os17, R.drawable.stat_signal_activity_soft_inout_public_os17, R.drawable.stat_signal_activity_soft_default_public_os17};
    private static final int[] DATA_ACTIVITY_DIRECTION_SOFT = {R.drawable.stat_signal_activity_soft_default_public, R.drawable.stat_signal_activity_soft_in_public, R.drawable.stat_signal_activity_soft_out_public, R.drawable.stat_signal_activity_soft_inout_public, R.drawable.stat_signal_activity_soft_default_public};
    private static final int[] DATA_ACTIVITY_DIRECTION = {R.drawable.stat_signal_activity_default_public, R.drawable.stat_signal_activity_in_public, R.drawable.stat_signal_activity_out_public, R.drawable.stat_signal_activity_inout_public, R.drawable.stat_signal_activity_default_public};
    private static final int[] DATA_ACTIVITY_STACKED_INDICATORS = {R.drawable.stat_signal_stacked_activity_default_public, R.drawable.stat_signal_stacked_activity_in_public, R.drawable.stat_signal_stacked_activity_out_public, R.drawable.stat_signal_stacked_activity_inout_public, R.drawable.stat_signal_stacked_activity_default_public};
    private static final int[] DATA_ACTIVITY_SOFT_STACKED_INDICATORS = {R.drawable.stat_signal_soft_stacked_activity_default_public, R.drawable.stat_signal_soft_stacked_activity_in_public, R.drawable.stat_signal_soft_stacked_activity_out_public, R.drawable.stat_signal_soft_stacked_activity_inout_public, R.drawable.stat_signal_soft_stacked_activity_default_public};
    private static final int[] VOLTE_ICON = {R.drawable.stat_signal_volte, R.drawable.stat_signal_volte_sim1, R.drawable.stat_signal_volte_sim2, R.drawable.stat_signal_volte_sim_both};
    private static final int[] VOLTE_ICON_EX = {R.drawable.stat_signal_volte_exp, R.drawable.stat_signal_volte_exp_sim1, R.drawable.stat_signal_volte_exp_sim2, R.drawable.stat_signal_volte_exp_sim_both};
    private static final int[] VOWIFI_ICON = {R.drawable.stat_signal_vowifi, R.drawable.stat_signal_vowifi_sim1, R.drawable.stat_signal_vowifi_sim2, R.drawable.stat_signal_vowifi_both};
    private static final int[] VOWIFI_LETTER_ICON = {R.drawable.stat_signal_letter_vowifi, R.drawable.stat_signal_letter_vowifi_sim1, R.drawable.stat_signal_letter_vowifi_sim2, R.drawable.stat_signal_letter_vowifi_both};
    private static final int[] DATA_TYPE = {R.drawable.stat_signal_connected_g_lte_big, R.drawable.stat_signal_connected_e_lte_big, R.drawable.stat_signal_connected_2g_lte_big, R.drawable.stat_signal_connected_3g_lte_big, R.drawable.stat_signal_connected_3gp_lte_big, R.drawable.stat_signal_connected_h_lte_big, R.drawable.stat_signal_connected_h_p_lte_big, R.drawable.stat_signal_connected_4g_lte_big, R.drawable.stat_signal_connected_4gp_lte_big, R.drawable.stat_signal_connected_4_5g_lte_big, R.drawable.stat_signal_connected_lte_big, R.drawable.stat_signal_connected_lte_plus_big, R.drawable.stat_signal_connected_5g, R.drawable.stat_sys_data_fully_connected_5g_plus, R.drawable.stat_sys_data_fully_connected_5g_e, R.drawable.stat_sys_data_fully_connected_5g_a, R.drawable.stat_sys_data_fully_connected_5_dot_5g};
    private static int[][] DATA_TYPE_ICON_SIZE = {new int[]{R.drawable.stat_signal_connected_g_lte_big, 19}, new int[]{R.drawable.stat_signal_connected_e_lte_big, 19}, new int[]{R.drawable.stat_signal_connected_2g_lte_big, 21}, new int[]{R.drawable.stat_signal_connected_3g_lte_big, 21}, new int[]{R.drawable.stat_signal_connected_3gp_lte_big, 21}, new int[]{R.drawable.stat_signal_connected_h_lte_big, 19}, new int[]{R.drawable.stat_signal_connected_h_p_lte_big, 19}, new int[]{R.drawable.stat_signal_connected_4g_lte_big, 21}, new int[]{R.drawable.stat_signal_connected_4gp_lte_big, 21}, new int[]{R.drawable.stat_signal_connected_4_5g_lte_big, 21}, new int[]{R.drawable.stat_signal_connected_lte_big, 22}, new int[]{R.drawable.stat_signal_connected_lte_plus_big, 22}, new int[]{R.drawable.stat_signal_connected_5g, 21}};
    private static final int[] DATA_TYPE_SOFT = {R.drawable.stat_signal_connected_soft_g_lte_big, R.drawable.stat_signal_connected_soft_e_lte_big, R.drawable.stat_signal_connected_soft_2g_lte_big, R.drawable.stat_signal_connected_soft_3g_lte_big, R.drawable.stat_signal_connected_soft_3gp_lte_big, R.drawable.stat_signal_connected_soft_h_lte_big, R.drawable.stat_signal_connected_soft_h_p_lte_big, R.drawable.stat_signal_connected_soft_4g_lte_big, R.drawable.stat_signal_connected_soft_4gp_lte_big, R.drawable.stat_signal_connected_soft_4g_lte_big, R.drawable.stat_signal_connected_soft_lte_big, R.drawable.stat_signal_connected_soft_lte_plus_big, R.drawable.stat_signal_connected_soft_5g};
    private static final int[][] SIGNAL_OS16_TO_OS17 = {new int[]{R.drawable.stat_signal_signal_lte_single_0, R.drawable.stat_signal_signal_lte_single_0_os17}, new int[]{R.drawable.stat_signal_signal_lte_single_1, R.drawable.stat_signal_signal_lte_single_1_os17}, new int[]{R.drawable.stat_signal_signal_lte_single_2, R.drawable.stat_signal_signal_lte_single_2_os17}, new int[]{R.drawable.stat_signal_signal_lte_single_3, R.drawable.stat_signal_signal_lte_single_3_os17}, new int[]{R.drawable.stat_signal_signal_lte_single_4, R.drawable.stat_signal_signal_lte_single_4_os17}, new int[]{R.drawable.stat_signal_single_novoice_0, R.drawable.stat_signal_single_novoice_0_os17}, new int[]{R.drawable.stat_signal_signal_novoice_1, R.drawable.stat_signal_signal_novoice_1_os17}, new int[]{R.drawable.stat_signal_signal_novoice_2, R.drawable.stat_signal_signal_novoice_2_os17}, new int[]{R.drawable.stat_signal_signal_novoice_3, R.drawable.stat_signal_signal_novoice_3_os17}, new int[]{R.drawable.stat_signal_signal_novoice_4, R.drawable.stat_signal_signal_novoice_4_os17}, new int[]{R.drawable.stat_signal_soft_signal_0, R.drawable.stat_signal_soft_signal_0_os17}, new int[]{R.drawable.stat_signal_soft_signal_1, R.drawable.stat_signal_soft_signal_1_os17}, new int[]{R.drawable.stat_signal_soft_signal_2, R.drawable.stat_signal_soft_signal_2_os17}, new int[]{R.drawable.stat_signal_soft_signal_3, R.drawable.stat_signal_soft_signal_3_os17}, new int[]{R.drawable.stat_signal_soft_signal_4, R.drawable.stat_signal_soft_signal_4_os17}, new int[]{R.drawable.stat_signal_noservice_lte, R.drawable.stat_signal_noservice_lte_os17}, new int[]{R.drawable.stat_signal_soft_noservice, R.drawable.stat_signal_soft_noservice_os17}};
    private static final int[][] DATA_ACTIVITY_OS16_TO_OS17 = {new int[]{R.drawable.stat_signal_activity_default_public, R.drawable.stat_signal_activity_default_public_os17}, new int[]{R.drawable.stat_signal_activity_in_public, R.drawable.stat_signal_activity_in_public_os17}, new int[]{R.drawable.stat_signal_activity_out_public, R.drawable.stat_signal_activity_out_public_os17}, new int[]{R.drawable.stat_signal_activity_inout_public, R.drawable.stat_signal_activity_inout_public_os17}, new int[]{R.drawable.stat_signal_activity_soft_default_public, R.drawable.stat_signal_activity_soft_default_public_os17}, new int[]{R.drawable.stat_signal_activity_soft_in_public, R.drawable.stat_signal_activity_soft_in_public_os17}, new int[]{R.drawable.stat_signal_activity_soft_out_public, R.drawable.stat_signal_activity_soft_out_public_os17}, new int[]{R.drawable.stat_signal_activity_soft_inout_public, R.drawable.stat_signal_activity_soft_inout_public_os17}};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getDATA_ACTIVITY_DIRECTION_OS17$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic$annotations() {
        }

        public static /* synthetic */ void getDATA_ACTIVITY_DIRECTION_SOFT_OS17$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic$annotations() {
        }

        public static /* synthetic */ void getDATA_TYPE$annotations() {
        }

        public static /* synthetic */ void getDATA_TYPE_SOFT$annotations() {
        }

        public static /* synthetic */ void getSIGNAL_STRENGTH_NO_VOICE_OS17$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic$annotations() {
        }

        public static /* synthetic */ void getSIGNAL_STRENGTH_OS17$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic$annotations() {
        }

        public static /* synthetic */ void getSIGNAL_STRENGTH_SOFT_OS17$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic$annotations() {
        }

        public static int getVowifiIcon(int i) {
            if (i >= MobileIconSets.VOWIFI_ICON.length || i < 0) {
                return 0;
            }
            return CustomizeFeatureOption.sIsLetterVowifiIcon ? MobileIconSets.VOWIFI_LETTER_ICON[i] : MobileIconSets.VOWIFI_ICON[i];
        }

        public static boolean isThemeDrawable(int i, Context context) {
            try {
                return !(AppCompatResources.getDrawable(context, i) instanceof VectorDrawable);
            } catch (Resources.NotFoundException e) {
                LogUtil.w$default(LogUtil.TAG_STATUSBAR, MobileIconSets.TAG, "isThemeDrawable failed, resId=" + i + ", " + e, null, 8);
                return false;
            }
        }

        public final int[] getDATA_ACTIVITY_DIRECTION_OS17$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic() {
            return MobileIconSets.DATA_ACTIVITY_DIRECTION_OS17;
        }

        public final int[] getDATA_ACTIVITY_DIRECTION_SOFT() {
            return MobileIconSets.DATA_ACTIVITY_DIRECTION_SOFT;
        }

        public final int[] getDATA_ACTIVITY_DIRECTION_SOFT_OS17$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic() {
            return MobileIconSets.DATA_ACTIVITY_DIRECTION_SOFT_OS17;
        }

        public final int[] getDATA_TYPE() {
            return MobileIconSets.DATA_TYPE;
        }

        public final int[][] getDATA_TYPE_ICON_SIZE() {
            return MobileIconSets.DATA_TYPE_ICON_SIZE;
        }

        public final int[] getDATA_TYPE_SOFT() {
            return MobileIconSets.DATA_TYPE_SOFT;
        }

        public final int getNoHdIcon() {
            return R.drawable.stat_signal_cu_no_call_hd;
        }

        public final int[] getSIGNAL_STRENGTH_NO_VOICE_OS17$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic() {
            return MobileIconSets.SIGNAL_STRENGTH_NO_VOICE_OS17;
        }

        public final int[] getSIGNAL_STRENGTH_OS17$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic() {
            return MobileIconSets.SIGNAL_STRENGTH_OS17;
        }

        public final int[] getSIGNAL_STRENGTH_SOFT_OS17$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic() {
            return MobileIconSets.SIGNAL_STRENGTH_SOFT_OS17;
        }

        public final int getVolteIcon(Context context, int i) {
            if (context.getResources().getBoolean(R.bool.config_isSystemUiExpSignalUi)) {
                if (i < 0 || i >= MobileIconSets.VOLTE_ICON_EX.length) {
                    return 0;
                }
                return MobileIconSets.VOLTE_ICON_EX[i];
            }
            if (i < 0 || i >= MobileIconSets.VOLTE_ICON.length) {
                return 0;
            }
            return MobileIconSets.VOLTE_ICON[i];
        }

        public final boolean isAdaptOs16IndependentSignal(Context context) {
            Integer numValueOf = Integer.valueOf(ArraysKt___ArraysKt.first(MobileIconSets.SIGNAL_STRENGTH));
            Integer numValueOf2 = Integer.valueOf(ArraysKt___ArraysKt.first(MobileIconSets.SIGNAL_STRENGTH_SOFT));
            Integer numValueOf3 = Integer.valueOf(ArraysKt___ArraysKt.first(MobileIconSets.DATA_ACTIVITY_DIRECTION));
            Integer numValueOf4 = Integer.valueOf(ArraysKt___ArraysKt.first(getDATA_ACTIVITY_DIRECTION_SOFT()));
            int[][] iArr = TelephonyIcons.DATA_TYPE;
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{numValueOf, numValueOf2, numValueOf3, numValueOf4, Integer.valueOf(R.drawable.stat_signal_connected_5g)});
            if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
                return false;
            }
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                MobileIconSets.Companion.getClass();
                if (isThemeDrawable(iIntValue, context)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isAdaptOs17IndependentSignal(Context context) {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ArraysKt___ArraysKt.first(getSIGNAL_STRENGTH_SOFT_OS17$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic())), Integer.valueOf(ArraysKt___ArraysKt.first(getSIGNAL_STRENGTH_OS17$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic())), Integer.valueOf(ArraysKt___ArraysKt.first(getDATA_ACTIVITY_DIRECTION_OS17$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic())), Integer.valueOf(ArraysKt___ArraysKt.first(getDATA_ACTIVITY_DIRECTION_SOFT_OS17$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic()))});
            if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
                return false;
            }
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                MobileIconSets.Companion.getClass();
                if (isThemeDrawable(iIntValue, context)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isAdaptOs17StackedSignal(Context context) {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ArraysKt___ArraysKt.first(MobileIconSets.STACKED_SIGNAL_STRENGTH_PRIMARY)), Integer.valueOf(ArraysKt___ArraysKt.first(MobileIconSets.STACKED_SIGNAL_STRENGTH_SECONDARY)), Integer.valueOf(ArraysKt___ArraysKt.first(MobileIconSets.STACKED_SIGNAL_STRENGTH_SOFT_PRIMARY)), Integer.valueOf(ArraysKt___ArraysKt.first(MobileIconSets.STACKED_SIGNAL_STRENGTH_SOFT_SECONDARY)), Integer.valueOf(ArraysKt___ArraysKt.first(MobileIconSets.DATA_ACTIVITY_STACKED_INDICATORS)), Integer.valueOf(ArraysKt___ArraysKt.first(MobileIconSets.DATA_ACTIVITY_SOFT_STACKED_INDICATORS))});
            if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
                return false;
            }
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                MobileIconSets.Companion.getClass();
                if (isThemeDrawable(iIntValue, context)) {
                    return true;
                }
            }
            return false;
        }

        public final void setDATA_TYPE_ICON_SIZE(int[][] iArr) {
            MobileIconSets.DATA_TYPE_ICON_SIZE = iArr;
        }

        public final String toDisplayIconKey(int i) {
            if (i == 1) {
                return Bundler$$ExternalSyntheticOutline0.m(toIconKey(13), "_CA");
            }
            if (i == 2) {
                return Bundler$$ExternalSyntheticOutline0.m(toIconKey(13), "_CA_Plus");
            }
            if (i == 3 || i == 4) {
                return toIconKey(20);
            }
            if (i == 5) {
                return Bundler$$ExternalSyntheticOutline0.m(toIconKey(20), "_Plus");
            }
            if (i == 201) {
                return Bundler$$ExternalSyntheticOutline0.m(toIconKey(13), "_4_DOT_5G");
            }
            if (i == 202) {
                return Bundler$$ExternalSyntheticOutline0.m(toIconKey(13), "_4_DOT_5G_PLUS");
            }
            switch (i) {
                case 101:
                    return Bundler$$ExternalSyntheticOutline0.m(toIconKey(20), "_UC");
                case 102:
                    return Bundler$$ExternalSyntheticOutline0.m(toIconKey(20), "_5GUWB");
                case 103:
                    return Bundler$$ExternalSyntheticOutline0.m(toIconKey(20), "_5GPlus");
                case 104:
                    return Bundler$$ExternalSyntheticOutline0.m(toIconKey(20), "_5GE");
                case 105:
                    return Bundler$$ExternalSyntheticOutline0.m(toIconKey(20), "_5GA");
                case 106:
                    return Bundler$$ExternalSyntheticOutline0.m(toIconKey(20), "_5GPlusPlus");
                case 107:
                    return Bundler$$ExternalSyntheticOutline0.m(toIconKey(20), "_5_DOT_5G");
                case 108:
                    return Bundler$$ExternalSyntheticOutline0.m(toIconKey(20), "_TIGO_CONNECTED");
                case AFConstants.ACTION_DEVICE_STATE_CHANGED /* 109 */:
                    return Bundler$$ExternalSyntheticOutline0.m(toIconKey(20), "_TIGO_NOT_RESTRICTED");
                default:
                    return "unsupported";
            }
        }

        public final String toIconKey(int i) {
            return String.valueOf(i);
        }
    }

    public static final int[] getDATA_TYPE() {
        return Companion.getDATA_TYPE();
    }

    public static final int[] getDATA_TYPE_SOFT() {
        return Companion.getDATA_TYPE_SOFT();
    }

    public static int getStackedActivityIndicatorIcon(boolean z, boolean z2, boolean z3) {
        char c = (z && z2) ? (char) 3 : z ? (char) 1 : z2 ? (char) 2 : (char) 0;
        return z3 ? DATA_ACTIVITY_SOFT_STACKED_INDICATORS[c] : DATA_ACTIVITY_STACKED_INDICATORS[c];
    }

    public int getDataActivityDirection(boolean z, boolean z2, boolean z3) {
        char c = (z && z2) ? (char) 3 : (!z || z2) ? (z || !z2) ? (char) 0 : (char) 2 : (char) 1;
        return z3 ? DATA_ACTIVITY_DIRECTION_SOFT[c] : DATA_ACTIVITY_DIRECTION[c];
    }

    public int getDataTypeIcon(int i, boolean z) {
        if (z) {
            int[][] iArr = TelephonyIcons.DATA_TYPE;
            for (int i2 = 0; i2 < 20; i2++) {
                int[] iArr2 = TelephonyIcons.DATA_TYPE[i2];
                if (iArr2[0] == i) {
                    return iArr2[1];
                }
            }
        }
        return i;
    }

    public int getNoServiceIcon(Context context, boolean z) {
        return z ? R.drawable.stat_signal_soft_noservice : R.drawable.stat_signal_noservice_lte;
    }

    public final int getSignalLevel(int i, int[] iArr) {
        if (i < 0 || i >= iArr.length) {
            return 0;
        }
        return iArr[i];
    }

    public int getSignalStrength(int i, boolean z) {
        if (z) {
            if (i >= 0) {
                int[] iArr = SIGNAL_STRENGTH_SOFT;
                if (i < iArr.length) {
                    return iArr[i];
                }
            }
            if (!CustomizeFeatureOption.sIsSupportFiveSignalBar) {
                return 0;
            }
            int[] iArr2 = SIGNAL_STRENGTH;
            if (i >= iArr2.length) {
                return iArr2[iArr2.length - 1];
            }
            return 0;
        }
        if (i >= 0) {
            int[] iArr3 = SIGNAL_STRENGTH;
            if (i < iArr3.length) {
                return iArr3[i];
            }
        }
        if (!CustomizeFeatureOption.sIsSupportFiveSignalBar) {
            return 0;
        }
        int[] iArr4 = SIGNAL_STRENGTH;
        if (i >= iArr4.length) {
            return iArr4[iArr4.length - 1];
        }
        return 0;
    }

    public int getStackedNoServiceIcon(Context context, boolean z, boolean z2) {
        return z2 ? z ? R.drawable.stat_signal_soft_signal_stacked_primary_noservice : R.drawable.stat_signal_soft_signal_stacked_secondary_0 : z ? R.drawable.stat_signal_lte_signal_stacked_primary_noservice : R.drawable.stat_signal_lte_signal_stacked_secondary_0;
    }

    public final int getStackedSignalStrength(boolean z, boolean z2, int i, boolean z3, boolean z4, int i2) {
        int[] iArr;
        if (z3) {
            iArr = z ? STACKED_SIGNAL_STRENGTH_SOFT_PRIMARY : STACKED_SIGNAL_STRENGTH_SOFT_SECONDARY;
        } else {
            iArr = (!(!CustomizeFeatureOption.checkSlotIdValid(i2) ? false : CustomizeFeatureOption.sIsSoftBankVoiceType[i2]) || z4 || z2) ? z ? STACKED_SIGNAL_STRENGTH_PRIMARY : STACKED_SIGNAL_STRENGTH_SECONDARY : z ? STACKED_SIGNAL_STRENGTH_PRIMARY_NO_VOICE : STACKED_SIGNAL_STRENGTH_SECONDARY_NO_VOICE;
        }
        return getSignalLevel(i, iArr);
    }

    public final Map<String, SignalIcon$MobileIconGroup> mapNetworkIconSets(MobileMappings.Config config) {
        HashMap map = new HashMap();
        Companion companion = Companion;
        String iconKey = companion.toIconKey(5);
        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = TelephonyIcons.THREE_G;
        map.put(iconKey, signalIcon$MobileIconGroup);
        map.put(companion.toIconKey(6), signalIcon$MobileIconGroup);
        map.put(companion.toIconKey(12), signalIcon$MobileIconGroup);
        map.put(companion.toIconKey(14), signalIcon$MobileIconGroup);
        if (config.show4gFor3g) {
            map.put(companion.toIconKey(3), TelephonyIcons.FOUR_G);
        } else {
            map.put(companion.toIconKey(3), signalIcon$MobileIconGroup);
        }
        map.put(companion.toIconKey(17), signalIcon$MobileIconGroup);
        map.put(companion.toIconKey(20), TelephonyIcons.FIVE_G_SA);
        String iconKey2 = companion.toIconKey(2);
        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup2 = TelephonyIcons.E;
        map.put(iconKey2, signalIcon$MobileIconGroup2);
        map.put(companion.toIconKey(0), TelephonyIcons.UNKNOWN);
        map.put(companion.toIconKey(2), signalIcon$MobileIconGroup2);
        String iconKey3 = companion.toIconKey(4);
        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup3 = TelephonyIcons.TWO_G;
        map.put(iconKey3, signalIcon$MobileIconGroup3);
        map.put(companion.toIconKey(7), signalIcon$MobileIconGroup3);
        map.put(companion.toIconKey(1), signalIcon$MobileIconGroup3);
        map.put(companion.toIconKey(16), signalIcon$MobileIconGroup3);
        map.put(companion.toIconKey(11), signalIcon$MobileIconGroup3);
        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup4 = TelephonyIcons.H;
        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup5 = TelephonyIcons.H_PLUS;
        map.put(companion.toIconKey(8), signalIcon$MobileIconGroup4);
        map.put(companion.toIconKey(9), signalIcon$MobileIconGroup4);
        map.put(companion.toIconKey(10), signalIcon$MobileIconGroup4);
        map.put(companion.toIconKey(15), signalIcon$MobileIconGroup5);
        String iconKey4 = companion.toIconKey(13);
        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup6 = TelephonyIcons.FOUR_G;
        map.put(iconKey4, signalIcon$MobileIconGroup6);
        String displayIconKey = companion.toDisplayIconKey(1);
        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup7 = TelephonyIcons.FOUR_G_PLUS;
        map.put(displayIconKey, signalIcon$MobileIconGroup7);
        map.put(companion.toIconKey(19), signalIcon$MobileIconGroup7);
        map.put(companion.toIconKey(18), signalIcon$MobileIconGroup6);
        map.put(companion.toDisplayIconKey(2), TelephonyIcons.LTE_CA_5G_E);
        String displayIconKey2 = companion.toDisplayIconKey(3);
        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup8 = TelephonyIcons.NR_5G;
        map.put(displayIconKey2, signalIcon$MobileIconGroup8);
        map.put(companion.toDisplayIconKey(4), TelephonyIcons.NR_5G_PLUS);
        map.put(companion.toDisplayIconKey(5), signalIcon$MobileIconGroup8);
        map.put(companion.toDisplayIconKey(101), TelephonyIcons.FIVE_G_UC);
        map.put(companion.toDisplayIconKey(102), TelephonyIcons.FIVE_G_UWB);
        map.put(companion.toDisplayIconKey(103), TelephonyIcons.FIVE_G_PLUS);
        map.put(companion.toDisplayIconKey(104), TelephonyIcons.FIVE_G_E);
        map.put(companion.toDisplayIconKey(105), TelephonyIcons.FIVE_G_A);
        map.put(companion.toDisplayIconKey(201), TelephonyIcons.FOUR_DOT_FIVE_G);
        map.put(companion.toDisplayIconKey(202), TelephonyIcons.FOUR_DOT_FIVE_G_PLUS);
        map.put(companion.toDisplayIconKey(106), TelephonyIcons.FIVE_G_PLUS_PLUS);
        map.put(companion.toDisplayIconKey(107), TelephonyIcons.FIVE_DOT_FIVE_G);
        map.put(companion.toDisplayIconKey(108), TelephonyIcons.TIGO_5G_CONNECTED);
        map.put(companion.toDisplayIconKey(AFConstants.ACTION_DEVICE_STATE_CHANGED), TelephonyIcons.TIGO_5G_NOT_RESTRICTED);
        return map;
    }

    public int getSignalStrength(Context context, int i, boolean z, int i2, boolean z2, boolean z3) {
        if (z2) {
            return getSignalLevel(i2, SIGNAL_STRENGTH_SOFT);
        }
        if ((!CustomizeFeatureOption.checkSlotIdValid(i) ? false : CustomizeFeatureOption.sIsSoftBankVoiceType[i]) && !z3 && !z) {
            return getSignalLevel(i2, SIGNAL_STRENGTH_NO_VOICE);
        }
        return getSignalLevel(i2, SIGNAL_STRENGTH);
    }
}
