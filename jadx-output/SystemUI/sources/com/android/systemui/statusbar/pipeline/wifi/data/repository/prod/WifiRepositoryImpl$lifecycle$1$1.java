package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.android.wifitrackerlib.WifiPickerTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WifiRepositoryImpl$lifecycle$1$1 implements Runnable {
    public /* synthetic */ Object $it;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ WifiRepositoryImpl$lifecycle$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((LifecycleRegistry) this.$it).setCurrentState(Lifecycle.State.STARTED);
                break;
            default:
                WifiPickerTracker wifiPickerTracker = (WifiPickerTracker) this.$it;
                if (wifiPickerTracker != null) {
                    wifiPickerTracker.close();
                    break;
                }
                break;
        }
    }
}
