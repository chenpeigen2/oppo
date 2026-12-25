package com.android.systemui.ambient.touch.dagger;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class AmbientTouchModule_ProvidesLifecycleFactory implements Factory {
    public static Lifecycle providesLifecycle(LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycleProvidesLifecycle = AmbientTouchModule.providesLifecycle(lifecycleOwner);
        lifecycleProvidesLifecycle.getClass();
        return lifecycleProvidesLifecycle;
    }
}
