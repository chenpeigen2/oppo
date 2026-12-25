package com.android.compose.animation.scene.content;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import java.lang.invoke.VarHandle;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RestrictedLifecycleOwner implements LifecycleOwner {
    private final LifecycleRegistry lifecycle = new LifecycleRegistry(this);
    private Lifecycle.State maxLifecycleState;
    private final LifecycleEventObserver observer;
    private final Lifecycle parentLifecycle;

    public RestrictedLifecycleOwner(Lifecycle lifecycle, Lifecycle.State state) {
        this.parentLifecycle = lifecycle;
        this.maxLifecycleState = state;
        RestrictedLifecycleOwner$observer$1 restrictedLifecycleOwner$observer$1 = new RestrictedLifecycleOwner$observer$1();
        restrictedLifecycleOwner$observer$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.observer = restrictedLifecycleOwner$observer$1;
        updateState$1();
        lifecycle.addObserver(restrictedLifecycleOwner$observer$1);
    }

    public final void destroy() {
        this.parentLifecycle.removeObserver(this.observer);
        getLifecycle().setCurrentState(Lifecycle.State.DESTROYED);
    }

    public final Lifecycle.State getMaxLifecycleState() {
        return this.maxLifecycleState;
    }

    public final Lifecycle getParentLifecycle() {
        return this.parentLifecycle;
    }

    public final void setMaxLifecycleState(Lifecycle.State state) {
        this.maxLifecycleState = state;
        updateState$1();
    }

    public final void updateState$1() {
        getLifecycle().setCurrentState((Lifecycle.State) ComparisonsKt___ComparisonsJvmKt.minOf(this.maxLifecycleState, this.parentLifecycle.getCurrentState()));
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public LifecycleRegistry getLifecycle() {
        return this.lifecycle;
    }
}
