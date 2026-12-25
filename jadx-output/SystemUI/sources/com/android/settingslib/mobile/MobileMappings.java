package com.android.settingslib.mobile;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.PersistableBundle;
import android.telephony.CarrierConfigManager;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyDisplayInfo;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.internal.resource.InternalResourceLoadImpl;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MobileMappings {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Config {
        public boolean alwaysShowCdmaRssi;
        public boolean alwaysShowDataRatIcon;
        public boolean hideLtePlus;
        public boolean hspaDataDistinguishable;
        public SignalIcon$MobileIconGroup mobileIconGroup5gPlus;
        public boolean show4gFor3g;
        public boolean show4gForLte;
        public boolean show4glteForLte;
        public boolean showAtLeast3G;

        public static Config readConfig(Context context) throws Resources.NotFoundException {
            SubscriptionInfo defaultDataSubscriptionInfo;
            Config config = new Config();
            config.showAtLeast3G = false;
            config.show4gFor3g = false;
            config.alwaysShowCdmaRssi = false;
            config.show4gForLte = false;
            config.show4glteForLte = false;
            config.hideLtePlus = false;
            config.alwaysShowDataRatIcon = false;
            config.mobileIconGroup5gPlus = TelephonyIcons.NR_5G_PLUS;
            Resources resources = context.getResources();
            config.showAtLeast3G = resources.getBoolean(R.bool.config_showMin3G);
            config.alwaysShowCdmaRssi = resources.getBoolean(InternalResourceLoadImpl.getIdentifier(context, "config_alwaysUseCdmaRssi", "bool"));
            config.hspaDataDistinguishable = resources.getBoolean(R.bool.config_hspa_data_distinguishable);
            CarrierConfigManager carrierConfigManager = (CarrierConfigManager) context.getSystemService("carrier_config");
            SubscriptionManager.from(context);
            PersistableBundle configForSubId = carrierConfigManager == null ? null : carrierConfigManager.getConfigForSubId(SubscriptionManager.getDefaultDataSubscriptionId());
            if (configForSubId != null) {
                config.alwaysShowDataRatIcon = configForSubId.getBoolean("always_show_data_rat_icon_bool");
                config.show4gForLte = configForSubId.getBoolean("show_4g_for_lte_data_icon_bool");
                config.show4glteForLte = configForSubId.getBoolean("show_4glte_for_lte_data_icon_bool");
                config.show4gFor3g = configForSubId.getBoolean("show_4g_for_3g_data_icon_bool");
                config.hideLtePlus = configForSubId.getBoolean("hide_lte_plus_data_icon_bool");
            }
            SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService(SubscriptionManager.class);
            if (subscriptionManager != null && (defaultDataSubscriptionInfo = subscriptionManager.getDefaultDataSubscriptionInfo()) != null) {
                int carrierId = defaultDataSubscriptionInfo.getCarrierId();
                try {
                    TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(R.array.config_override_carrier_5g_plus);
                    int resourceId = 0;
                    for (int i = 0; i < typedArrayObtainTypedArray.length() && resourceId == 0; i++) {
                        int resourceId2 = typedArrayObtainTypedArray.getResourceId(i, 0);
                        if (resourceId2 != 0) {
                            try {
                                TypedArray typedArrayObtainTypedArray2 = resources.obtainTypedArray(resourceId2);
                                if (typedArrayObtainTypedArray2.getInt(0, 0) == carrierId) {
                                    resourceId = typedArrayObtainTypedArray2.getResourceId(1, 0);
                                }
                                typedArrayObtainTypedArray2.recycle();
                            } catch (Resources.NotFoundException unused) {
                            }
                        }
                    }
                    typedArrayObtainTypedArray.recycle();
                    if (resourceId != 0) {
                        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = TelephonyIcons.NR_5G_PLUS;
                        config.mobileIconGroup5gPlus = new SignalIcon$MobileIconGroup(signalIcon$MobileIconGroup.name, resourceId, signalIcon$MobileIconGroup.dataType);
                    }
                } catch (Resources.NotFoundException unused2) {
                }
            }
            return config;
        }
    }

    public static String getIconKey(TelephonyDisplayInfo telephonyDisplayInfo) {
        return telephonyDisplayInfo.getOverrideNetworkType() == 0 ? Integer.toString(telephonyDisplayInfo.getNetworkType()) : toDisplayIconKey(telephonyDisplayInfo.getOverrideNetworkType());
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map mapIconSets(com.android.settingslib.mobile.MobileMappings.Config r9) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.mobile.MobileMappings.mapIconSets(com.android.settingslib.mobile.MobileMappings$Config):java.util.Map");
    }

    public static String toDisplayIconKey(int i) {
        if (i == 1) {
            return Integer.toString(13) + "_CA";
        }
        if (i == 2) {
            return Integer.toString(13) + "_CA_Plus";
        }
        if (i == 3) {
            return Integer.toString(20);
        }
        if (i != 5) {
            return "unsupported";
        }
        return Integer.toString(20) + "_Plus";
    }
}
