package com.oplus.systemui.navigationbar.gesture;

import android.content.Context;
import android.view.IRotationWatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class RotationWatcher {
    public RotationWatcher(Context context) {
        new IRotationWatcher.Stub() { // from class: com.oplus.systemui.navigationbar.gesture.RotationWatcher.1
            public void onRotationChanged(int i) {
                RotationWatcher.this.onRotationChanged();
            }
        };
    }

    public abstract void onRotationChanged();
}
