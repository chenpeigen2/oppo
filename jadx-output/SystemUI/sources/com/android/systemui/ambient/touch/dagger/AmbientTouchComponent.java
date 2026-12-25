package com.android.systemui.ambient.touch.dagger;

import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.ambient.touch.TouchMonitor;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AmbientTouchComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AmbientTouchComponent create(LifecycleOwner lifecycleOwner, Set<TouchHandler> set, String str, int i);
    }

    TouchMonitor getTouchMonitor();
}
