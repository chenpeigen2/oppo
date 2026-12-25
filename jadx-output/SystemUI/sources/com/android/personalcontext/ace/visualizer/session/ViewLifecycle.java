package com.android.personalcontext.ace.visualizer.session;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ViewLifecycle implements LifecycleOwner, SavedStateRegistryOwner, ViewModelStoreOwner {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "ViewLifecycle";
    private final Lifecycle lifecycle;
    private final LifecycleRegistry lifecycleRegistry;
    private final Bundle savedInstanceState;
    private final SavedStateRegistry savedStateRegistry;
    private final SavedStateRegistryController savedStateRegistryController;
    private final ViewModelStore viewModelStore;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ViewLifecycle() {
        SavedStateRegistryController savedStateRegistryControllerCreate = SavedStateRegistryController.Companion.create(this);
        this.savedStateRegistryController = savedStateRegistryControllerCreate;
        this.savedInstanceState = new Bundle();
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.lifecycleRegistry = lifecycleRegistry;
        this.lifecycle = lifecycleRegistry;
        this.viewModelStore = new ViewModelStore();
        this.savedStateRegistry = savedStateRegistryControllerCreate.getSavedStateRegistry();
    }

    public final void attachToView(View view) {
        if (this.lifecycleRegistry.getCurrentState() == Lifecycle.State.INITIALIZED) {
            this.savedStateRegistryController.performRestore(this.savedInstanceState);
        }
        this.lifecycleRegistry.setCurrentState(Lifecycle.State.STARTED);
        ViewTreeLifecycleOwner.set(view.getRootView(), this);
        ViewTreeSavedStateRegistryOwner.set(view.getRootView(), this);
        ViewTreeViewModelStoreOwner.set(view.getRootView(), this);
        this.lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
    }

    public final void destroy() {
        Lifecycle.State currentState = this.lifecycleRegistry.getCurrentState();
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        if (currentState == state) {
            Log.e(TAG, "ViewLifecycle already destroyed!");
            return;
        }
        this.lifecycleRegistry.setCurrentState(state);
        this.savedStateRegistryController.performSave(this.savedInstanceState);
        getViewModelStore().clear();
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.lifecycle;
    }

    @Override // androidx.savedstate.SavedStateRegistryOwner
    public SavedStateRegistry getSavedStateRegistry() {
        return this.savedStateRegistry;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return this.viewModelStore;
    }
}
