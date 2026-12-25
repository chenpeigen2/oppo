package com.android.systemui.settings;

import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.DisplayTrackerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DisplayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1 implements Runnable {
    public /* synthetic */ int $displayId$inlined;
    public /* synthetic */ DisplayTrackerImpl.DisplayTrackerDataItem $it;
    public final /* synthetic */ int $r8$classId;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DisplayTracker.Callback callback = this.$it.getCallback().get();
                if (callback != null) {
                    callback.onDisplayAdded(this.$displayId$inlined);
                    break;
                }
                break;
            case 1:
                DisplayTracker.Callback callback2 = this.$it.getCallback().get();
                if (callback2 != null) {
                    callback2.onDisplayChanged(this.$displayId$inlined);
                    break;
                }
                break;
            default:
                DisplayTracker.Callback callback3 = this.$it.getCallback().get();
                if (callback3 != null) {
                    callback3.onDisplayRemoved(this.$displayId$inlined);
                    break;
                }
                break;
        }
    }
}
