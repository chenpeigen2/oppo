package com.android.systemui.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PersistableBundle;
import android.telephony.CarrierConfigManager;
import android.telephony.SubscriptionManager;
import android.util.ArraySet;
import android.util.SparseBooleanArray;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.policy.CallbackController;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class CarrierConfigTracker extends BroadcastReceiver implements CallbackController {
    public final CarrierConfigManager mCarrierConfigManager;
    public boolean mDefaultAlwaysShowPrimarySignalBarInOpportunisticNetworkConfig;
    public boolean mDefaultAlwaysShowPrimarySignalBarInOpportunisticNetworkConfigLoaded;
    public boolean mDefaultCarrierProvisionsWifiMergedNetworks;
    public boolean mDefaultCarrierProvisionsWifiMergedNetworksLoaded;
    public boolean mDefaultInflateSignalStrength;
    public boolean mDefaultInflateSignalStrengthLoaded;
    public boolean mDefaultShowOperatorNameConfig;
    public boolean mDefaultShowOperatorNameConfigLoaded;
    public final SparseBooleanArray mCallStrengthConfigs = new SparseBooleanArray();
    public final SparseBooleanArray mNoCallingConfigs = new SparseBooleanArray();
    public final SparseBooleanArray mCarrierProvisionsWifiMergedNetworks = new SparseBooleanArray();
    public final SparseBooleanArray mInflateSignalStrength = new SparseBooleanArray();
    public final SparseBooleanArray mShowOperatorNameConfigs = new SparseBooleanArray();
    public final Set mListeners = new ArraySet();
    public final Set mDataListeners = new ArraySet();

    public CarrierConfigTracker(CarrierConfigManager carrierConfigManager, BroadcastDispatcher broadcastDispatcher) {
        this.mCarrierConfigManager = carrierConfigManager;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.telephony.action.CARRIER_CONFIG_CHANGED");
        intentFilter.addAction("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED");
        broadcastDispatcher.registerReceiver(this, intentFilter);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        if (obj == null) {
            ((ArraySet) this.mListeners).add(null);
        } else {
            Status$$ExternalSyntheticBUOutline0.m();
        }
    }

    public boolean getAlwaysShowPrimarySignalBarInOpportunisticNetworkDefault() {
        if (!this.mDefaultAlwaysShowPrimarySignalBarInOpportunisticNetworkConfigLoaded) {
            this.mDefaultAlwaysShowPrimarySignalBarInOpportunisticNetworkConfig = CarrierConfigManager.getDefaultConfig().getBoolean("always_show_primary_signal_bar_in_opportunistic_network_boolean");
            this.mDefaultAlwaysShowPrimarySignalBarInOpportunisticNetworkConfigLoaded = true;
        }
        return this.mDefaultAlwaysShowPrimarySignalBarInOpportunisticNetworkConfig;
    }

    public boolean getShowOperatorNameInStatusBarConfigDefault() {
        if (!this.mDefaultShowOperatorNameConfigLoaded) {
            this.mDefaultShowOperatorNameConfig = CarrierConfigManager.getDefaultConfig().getBoolean("show_operator_name_in_statusbar_bool");
            this.mDefaultShowOperatorNameConfigLoaded = true;
        }
        return this.mDefaultShowOperatorNameConfig;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        PersistableBundle configForSubId;
        String action = intent.getAction();
        if (!"android.telephony.action.CARRIER_CONFIG_CHANGED".equals(action)) {
            if ("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED".equals(action)) {
                intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1);
                Iterator it = ((ArraySet) this.mDataListeners).iterator();
                if (it.hasNext()) {
                    throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
                }
                return;
            }
            return;
        }
        int intExtra = intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1);
        if (this.mCarrierConfigManager == null || !SubscriptionManager.isValidSubscriptionId(intExtra) || (configForSubId = this.mCarrierConfigManager.getConfigForSubId(intExtra)) == null) {
            return;
        }
        synchronized (this.mCallStrengthConfigs) {
            this.mCallStrengthConfigs.put(intExtra, configForSubId.getBoolean("display_call_strength_indicator_bool"));
        }
        synchronized (this.mNoCallingConfigs) {
            this.mNoCallingConfigs.put(intExtra, configForSubId.getBoolean("use_ip_for_calling_indicator_bool"));
        }
        synchronized (this.mCarrierProvisionsWifiMergedNetworks) {
            this.mCarrierProvisionsWifiMergedNetworks.put(intExtra, configForSubId.getBoolean("carrier_provisions_wifi_merged_networks_bool"));
        }
        synchronized (this.mInflateSignalStrength) {
            this.mInflateSignalStrength.put(intExtra, configForSubId.getBoolean("inflate_signal_strength_bool"));
        }
        synchronized (this.mShowOperatorNameConfigs) {
            this.mShowOperatorNameConfigs.put(intExtra, configForSubId.getBoolean("show_operator_name_in_statusbar_bool"));
        }
        Iterator it2 = ((ArraySet) this.mListeners).iterator();
        if (it2.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it2);
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        if (obj == null) {
            ((ArraySet) this.mListeners).remove(null);
        } else {
            Status$$ExternalSyntheticBUOutline0.m();
        }
    }
}
