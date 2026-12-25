package com.android.systemui.qs.tiles.dialog;

import com.android.wifitrackerlib.WifiEntry;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetDetailsContentManager$internetDetailsCallback$1$onAccessPointsChanged$1 implements Runnable {
    public /* synthetic */ WifiEntry $connectedEntry;
    public /* synthetic */ boolean $ifHasMoreWifiEntries;
    public /* synthetic */ boolean $shouldUpdateCarrierNetwork;
    public /* synthetic */ List $wifiEntries;
    public /* synthetic */ InternetDetailsContentManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.setConnectedWifiEntry$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(this.$connectedEntry);
        InternetDetailsContentManager internetDetailsContentManager = this.this$0;
        List list = this.$wifiEntries;
        internetDetailsContentManager.setWifiEntriesCount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(list != null ? list.size() : 0);
        this.this$0.setHasMoreWifiEntries$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(this.$ifHasMoreWifiEntries);
        this.this$0.updateContent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(this.$shouldUpdateCarrierNetwork);
        InternetAdapter adapter$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = this.this$0.getAdapter$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        List list2 = this.$wifiEntries;
        int wifiEntriesCount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = this.this$0.getWifiEntriesCount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        adapter$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.mWifiEntries = list2;
        int i = adapter$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.mMaxEntriesCount;
        if (wifiEntriesCount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core >= i) {
            wifiEntriesCount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = i;
        }
        adapter$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.mWifiEntriesCount = wifiEntriesCount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core;
        this.this$0.getAdapter$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().notifyDataSetChanged();
    }
}
