package com.oplus.systemui.qs.impl;

import android.os.Handler;
import com.android.settingslib.wifi.AccessPoint;
import com.android.settingslib.wifi.WifiTracker;
import com.android.systemui.Dependency;
import com.android.systemui.qs.OplusAccessPointControllerEx;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl$$ExternalSyntheticLambda5;
import com.android.wifitrackerlib.WifiEntry;
import com.android.wifitrackerlib.WifiPickerTracker;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusAccessPointControllerExImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusAccessPointControllerExImpl f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ WifiTracker f$3;
    public /* synthetic */ OplusAccessPointControllerEx.ScanForAccessPointsCallback f$4;
    public /* synthetic */ Handler f$5;

    public /* synthetic */ OplusAccessPointControllerExImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusAccessPointControllerExImpl oplusAccessPointControllerExImpl = this.f$0;
                WifiPickerTracker wifiPickerTracker = (WifiPickerTracker) this.f$1;
                Function1 function1 = this.f$2;
                WifiTracker wifiTracker = this.f$3;
                OplusAccessPointControllerEx.ScanForAccessPointsCallback scanForAccessPointsCallback = this.f$4;
                Handler handler = this.f$5;
                if (wifiPickerTracker != null) {
                    List<WifiEntry> wifiEntries = wifiPickerTracker.getWifiEntries();
                    WifiEntry connectedWifiEntry = wifiPickerTracker.getConnectedWifiEntry();
                    if (connectedWifiEntry != null) {
                        wifiEntries.add(0, connectedWifiEntry);
                    }
                    Executor executor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.BACKGROUND_EXECUTOR);
                    OplusAccessPointControllerExImpl$$ExternalSyntheticLambda0 oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0 = new OplusAccessPointControllerExImpl$$ExternalSyntheticLambda0(1);
                    oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0.f$0 = oplusAccessPointControllerExImpl;
                    oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0.f$3 = wifiTracker;
                    oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0.f$4 = scanForAccessPointsCallback;
                    oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0.f$5 = handler;
                    oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0.f$2 = function1;
                    oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0.f$1 = wifiEntries;
                    VarHandle.storeStoreFence();
                    executor.execute(oplusAccessPointControllerExImpl$$ExternalSyntheticLambda0);
                    break;
                } else {
                    function1.invoke(Collections.EMPTY_LIST);
                    break;
                }
            default:
                OplusAccessPointControllerExImpl oplusAccessPointControllerExImpl2 = this.f$0;
                WifiTracker wifiTracker2 = this.f$3;
                OplusAccessPointControllerEx.ScanForAccessPointsCallback scanForAccessPointsCallback2 = this.f$4;
                Handler handler2 = this.f$5;
                Function1 function12 = this.f$2;
                List list = (List) this.f$1;
                List<AccessPoint> accessPoints = wifiTracker2.getAccessPoints();
                if (accessPoints != null) {
                    ((AccessPointControllerImpl$$ExternalSyntheticLambda5) scanForAccessPointsCallback2).f$0.mAPs = oplusAccessPointControllerExImpl2.filterUnsavedAPs(accessPoints);
                }
                OplusAccessPointControllerExImpl$$ExternalSyntheticLambda2 oplusAccessPointControllerExImpl$$ExternalSyntheticLambda2 = new OplusAccessPointControllerExImpl$$ExternalSyntheticLambda2();
                oplusAccessPointControllerExImpl$$ExternalSyntheticLambda2.f$0 = function12;
                oplusAccessPointControllerExImpl$$ExternalSyntheticLambda2.f$1 = list;
                VarHandle.storeStoreFence();
                handler2.post(oplusAccessPointControllerExImpl$$ExternalSyntheticLambda2);
                break;
        }
    }
}
