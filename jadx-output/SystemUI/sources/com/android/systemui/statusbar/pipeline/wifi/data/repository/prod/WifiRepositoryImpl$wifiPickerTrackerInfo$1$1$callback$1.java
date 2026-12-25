package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.WifiRepositoryImpl;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import com.android.wifitrackerlib.MergedCarrierEntry;
import com.android.wifitrackerlib.WifiEntry;
import com.android.wifitrackerlib.WifiPickerTracker;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WifiRepositoryImpl$wifiPickerTrackerInfo$1$1$callback$1 implements WifiPickerTracker.WifiPickerTrackerCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ WifiRepositoryImpl this$0;

    public static void send$default(WifiRepositoryImpl$wifiPickerTrackerInfo$1$1$callback$1 wifiRepositoryImpl$wifiPickerTrackerInfo$1$1$callback$1, int i, boolean z, WifiNetworkModel wifiNetworkModel, List list, int i2) {
        WifiRepositoryImpl wifiRepositoryImpl = wifiRepositoryImpl$wifiPickerTrackerInfo$1$1$callback$1.this$0;
        if ((i2 & 1) != 0) {
            i = wifiRepositoryImpl.getCurrent().getState();
        }
        if ((i2 & 2) != 0) {
            z = wifiRepositoryImpl.getCurrent().isDefault;
        }
        if ((i2 & 4) != 0) {
            wifiNetworkModel = wifiRepositoryImpl.getCurrent().getPrimaryNetwork();
        }
        if ((i2 & 8) != 0) {
            list = wifiRepositoryImpl.getCurrent().getSecondaryNetworks();
        }
        WifiRepositoryImpl.WifiPickerTrackerInfo wifiPickerTrackerInfo = new WifiRepositoryImpl.WifiPickerTrackerInfo(i, z, wifiNetworkModel, list);
        wifiRepositoryImpl.setCurrent(wifiPickerTrackerInfo);
        wifiRepositoryImpl$wifiPickerTrackerInfo$1$1$callback$1.$$this$callbackFlow.mo11133trySendJP2dKIU(wifiPickerTrackerInfo);
    }

    @Override // com.android.wifitrackerlib.WifiPickerTracker.WifiPickerTrackerCallback
    public final void onWifiEntriesChanged() {
        List<WifiEntry> listEmptyList;
        WifiNetworkModel wifi_network_default;
        WifiRepositoryImpl wifiRepositoryImpl = this.this$0;
        WifiPickerTracker wifiPickerTracker = wifiRepositoryImpl.wifiPickerTracker;
        WifiEntry connectedWifiEntry = null;
        MergedCarrierEntry mergedCarrierEntry = wifiPickerTracker != null ? wifiPickerTracker.getMergedCarrierEntry() : null;
        if (mergedCarrierEntry != null && mergedCarrierEntry.isDefaultNetwork()) {
            connectedWifiEntry = mergedCarrierEntry;
        } else if (wifiPickerTracker != null) {
            connectedWifiEntry = wifiPickerTracker.getConnectedWifiEntry();
        }
        WifiRepositoryImpl.access$logOnWifiEntriesChanged(wifiRepositoryImpl, connectedWifiEntry);
        WifiPickerTracker wifiPickerTracker2 = wifiRepositoryImpl.wifiPickerTracker;
        if (wifiPickerTracker2 == null || (listEmptyList = wifiPickerTracker2.getActiveWifiEntries()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEmptyList) {
            WifiEntry wifiEntry = (WifiEntry) obj;
            if (!Intrinsics.areEqual(wifiEntry, connectedWifiEntry) && !wifiEntry.isPrimaryNetwork()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            WifiEntry wifiEntry2 = (WifiEntry) obj2;
            wifiEntry2.getClass();
            arrayList2.add(wifiRepositoryImpl.toWifiNetworkModel(wifiEntry2));
        }
        if (connectedWifiEntry == null || (wifi_network_default = wifiRepositoryImpl.toPrimaryWifiNetworkModel(connectedWifiEntry)) == null) {
            wifi_network_default = WifiRepositoryImpl.Companion.getWIFI_NETWORK_DEFAULT();
        }
        send$default(this, 0, connectedWifiEntry != null ? connectedWifiEntry.isDefaultNetwork() : false, wifi_network_default, arrayList2, 1);
    }

    @Override // com.android.wifitrackerlib.WifiPickerTracker.WifiPickerTrackerCallback
    public final void onWifiStateChanged() {
        WifiRepositoryImpl wifiRepositoryImpl = this.this$0;
        WifiPickerTracker wifiPickerTracker = wifiRepositoryImpl.wifiPickerTracker;
        Integer numValueOf = wifiPickerTracker != null ? Integer.valueOf(wifiPickerTracker.getWifiState()) : null;
        WifiRepositoryImpl.access$logOnWifiStateChanged(wifiRepositoryImpl, numValueOf);
        send$default(this, numValueOf != null ? numValueOf.intValue() : 1, false, null, null, 14);
    }
}
