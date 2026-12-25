package com.android.systemui.qs.tiles.dialog;

import android.telephony.CarrierConfigManager;
import android.util.Log;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import com.android.systemui.util.CarrierConfigTracker;
import com.android.wifitrackerlib.MergedCarrierEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDetailsContentController$$ExternalSyntheticLambda8 implements Runnable {
    public /* synthetic */ InternetDetailsContentController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        InternetDetailsContentController internetDetailsContentController = this.f$0;
        int i = this.f$1;
        boolean z2 = this.f$2;
        CarrierConfigTracker carrierConfigTracker = internetDetailsContentController.mCarrierConfigTracker;
        synchronized (carrierConfigTracker.mCarrierProvisionsWifiMergedNetworks) {
            try {
                if (carrierConfigTracker.mCarrierProvisionsWifiMergedNetworks.indexOfKey(i) >= 0) {
                    z = carrierConfigTracker.mCarrierProvisionsWifiMergedNetworks.get(i);
                } else {
                    if (!carrierConfigTracker.mDefaultCarrierProvisionsWifiMergedNetworksLoaded) {
                        carrierConfigTracker.mDefaultCarrierProvisionsWifiMergedNetworks = CarrierConfigManager.getDefaultConfig().getBoolean("carrier_provisions_wifi_merged_networks_bool");
                        carrierConfigTracker.mDefaultCarrierProvisionsWifiMergedNetworksLoaded = true;
                    }
                    z = carrierConfigTracker.mDefaultCarrierProvisionsWifiMergedNetworks;
                }
            } finally {
            }
        }
        if (z) {
            return;
        }
        MergedCarrierEntry mergedCarrierEntry = ((AccessPointControllerImpl) internetDetailsContentController.mAccessPointController).getMergedCarrierEntry();
        if (mergedCarrierEntry != null) {
            mergedCarrierEntry.setEnabled(z2);
        } else if (InternetDetailsContentController.DEBUG) {
            Log.d("InternetDetailsContentController", "MergedCarrierEntry is null, can not set the status.");
        }
    }
}
