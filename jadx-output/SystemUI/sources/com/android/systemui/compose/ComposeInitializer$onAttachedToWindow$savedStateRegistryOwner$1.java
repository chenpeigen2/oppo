package com.android.systemui.compose;

import androidx.lifecycle.Lifecycle;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import com.android.systemui.lifecycle.ViewLifecycleOwner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ComposeInitializer$onAttachedToWindow$savedStateRegistryOwner$1 implements SavedStateRegistryOwner {
    public /* synthetic */ ViewLifecycleOwner $lifecycleOwner;
    public SavedStateRegistry savedStateRegistry;

    @Override // androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.$lifecycleOwner.getLifecycle();
    }

    @Override // androidx.savedstate.SavedStateRegistryOwner
    public SavedStateRegistry getSavedStateRegistry() {
        return this.savedStateRegistry;
    }
}
