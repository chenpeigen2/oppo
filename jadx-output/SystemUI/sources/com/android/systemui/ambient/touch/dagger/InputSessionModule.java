package com.android.systemui.ambient.touch.dagger;

import android.view.GestureDetector;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.shared.system.InputMonitorCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface InputSessionModule {
    static GestureDetector providesGestureDetector(GestureDetector.OnGestureListener onGestureListener) {
        return new GestureDetector(onGestureListener);
    }

    static InputMonitorCompat providesInputMonitorCompat(String str, DisplayTracker displayTracker) {
        return new InputMonitorCompat(str, displayTracker.getDefaultDisplayId());
    }
}
