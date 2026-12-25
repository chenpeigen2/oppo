package com.android.systemui.settings;

import android.hardware.display.DisplayManager;
import android.os.Trace;
import com.android.app.tracing.TraceUtilsKt;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayTrackerImpl$displayChangedListener$1 implements DisplayManager.DisplayListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DisplayTrackerImpl this$0;

    public /* synthetic */ DisplayTrackerImpl$displayChangedListener$1(int i) {
        this.$r8$classId = i;
    }

    private final void onDisplayAdded$com$android$systemui$settings$DisplayTrackerImpl$displayBrightnessChangedListener$1(int i) {
    }

    private final void onDisplayRemoved$com$android$systemui$settings$DisplayTrackerImpl$displayBrightnessChangedListener$1(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
        List list;
        switch (this.$r8$classId) {
            case 0:
                DisplayTrackerImpl displayTrackerImpl = this.this$0;
                String str = Trace.isTagEnabled(4096L) ? "DisplayTrackerImpl.displayChangedDisplayListener#onDisplayAdded" : null;
                boolean z = str != null;
                if (z) {
                    TraceUtilsKt.beginSlice(4096L, str);
                }
                try {
                    synchronized (displayTrackerImpl.displayCallbacks) {
                        list = CollectionsKt___CollectionsKt.toList(displayTrackerImpl.displayCallbacks);
                    }
                    DisplayTrackerImpl.access$onDisplayAdded(displayTrackerImpl, i, list);
                    if (z) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                }
            default:
                return;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        String str;
        boolean z;
        List list;
        List list2;
        switch (this.$r8$classId) {
            case 0:
                DisplayTrackerImpl displayTrackerImpl = this.this$0;
                str = Trace.isTagEnabled(4096L) ? "DisplayTrackerImpl.displayChangedDisplayListener#onDisplayChanged" : null;
                z = str != null;
                if (z) {
                    TraceUtilsKt.beginSlice(4096L, str);
                }
                try {
                    synchronized (displayTrackerImpl.displayCallbacks) {
                        list = CollectionsKt___CollectionsKt.toList(displayTrackerImpl.displayCallbacks);
                    }
                    DisplayTrackerImpl.access$onDisplayChanged(displayTrackerImpl, i, list);
                    if (z) {
                        Trace.traceEnd(4096L);
                        return;
                    }
                    return;
                } finally {
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                }
            default:
                DisplayTrackerImpl displayTrackerImpl2 = this.this$0;
                str = Trace.isTagEnabled(4096L) ? "DisplayTrackerImpl.displayBrightnessChangedDisplayListener#onDisplayChanged" : null;
                z = str != null;
                if (z) {
                    TraceUtilsKt.beginSlice(4096L, str);
                }
                try {
                    synchronized (displayTrackerImpl2.brightnessCallbacks) {
                        list2 = CollectionsKt___CollectionsKt.toList(displayTrackerImpl2.brightnessCallbacks);
                    }
                    DisplayTrackerImpl.access$onDisplayChanged(displayTrackerImpl2, i, list2);
                    if (z) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                }
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
        List list;
        switch (this.$r8$classId) {
            case 0:
                DisplayTrackerImpl displayTrackerImpl = this.this$0;
                String str = Trace.isTagEnabled(4096L) ? "DisplayTrackerImpl.displayChangedDisplayListener#onDisplayRemoved" : null;
                boolean z = str != null;
                if (z) {
                    TraceUtilsKt.beginSlice(4096L, str);
                }
                try {
                    synchronized (displayTrackerImpl.displayCallbacks) {
                        list = CollectionsKt___CollectionsKt.toList(displayTrackerImpl.displayCallbacks);
                    }
                    DisplayTrackerImpl.access$onDisplayRemoved(displayTrackerImpl, i, list);
                    if (z) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                }
            default:
                return;
        }
    }
}
