package com.android.systemui.statusbar.connectivity;

import android.content.Intent;
import com.android.wifitrackerlib.MergedCarrierEntry;
import com.android.wifitrackerlib.WifiEntry;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AccessPointController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface AccessPointCallback {
        void onAccessPointsChanged(List<WifiEntry> list);

        void onSettingsActivityTriggered(Intent intent);

        void onWifiScan(boolean z);
    }

    void addAccessPointCallback(AccessPointCallback accessPointCallback);

    boolean connect(WifiEntry wifiEntry);

    int getIcon(WifiEntry wifiEntry);

    MergedCarrierEntry getMergedCarrierEntry();

    void removeAccessPointCallback(AccessPointCallback accessPointCallback);
}
