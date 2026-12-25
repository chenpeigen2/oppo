package com.android.systemui.qs.tiles.dialog;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetDetailsContentManager$initializeLifecycle$1 implements LifecycleOwner {
    public /* synthetic */ InternetDetailsContentManager this$0;

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        LifecycleRegistry lifecycleRegistry = this.this$0.lifecycleRegistry;
        if (lifecycleRegistry == null) {
            return null;
        }
        return lifecycleRegistry;
    }
}
