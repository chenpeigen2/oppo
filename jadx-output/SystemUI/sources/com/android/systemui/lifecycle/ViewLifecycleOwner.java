package com.android.systemui.lifecycle;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ViewLifecycleOwner implements LifecycleOwner {
    private ViewTreeObserver observer;

    @SuppressLint({"VisibleForTests"})
    private final LifecycleRegistry registry;
    private final View view;
    private final ViewTreeObserver.OnWindowFocusChangeListener windowFocusListener;
    private final ViewTreeObserver.OnWindowVisibilityChangeListener windowVisibleListener;

    public ViewLifecycleOwner(View view, boolean z) {
        this.view = view;
        ViewLifecycleOwner$windowVisibleListener$1 viewLifecycleOwner$windowVisibleListener$1 = new ViewLifecycleOwner$windowVisibleListener$1();
        viewLifecycleOwner$windowVisibleListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.windowVisibleListener = viewLifecycleOwner$windowVisibleListener$1;
        ViewLifecycleOwner$windowFocusListener$1 viewLifecycleOwner$windowFocusListener$1 = new ViewLifecycleOwner$windowFocusListener$1();
        viewLifecycleOwner$windowFocusListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.windowFocusListener = viewLifecycleOwner$windowFocusListener$1;
        this.registry = z ? LifecycleRegistry.Companion.createUnsafe(this) : new LifecycleRegistry(this);
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.registry;
    }

    public final void onCreate() {
        this.registry.setCurrentState(Lifecycle.State.CREATED);
        ViewTreeObserver viewTreeObserver = this.view.getViewTreeObserver();
        viewTreeObserver.addOnWindowVisibilityChangeListener(this.windowVisibleListener);
        viewTreeObserver.addOnWindowFocusChangeListener(this.windowFocusListener);
        this.observer = viewTreeObserver;
        updateState$3();
    }

    public final void onDestroy() {
        ViewTreeObserver viewTreeObserver = this.observer;
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnWindowVisibilityChangeListener(this.windowVisibleListener);
            viewTreeObserver.removeOnWindowFocusChangeListener(this.windowFocusListener);
        }
        this.observer = null;
        this.registry.setCurrentState(Lifecycle.State.DESTROYED);
    }

    public final void updateState$3() {
        this.registry.setCurrentState(this.view.getWindowVisibility() != 0 ? Lifecycle.State.CREATED : !this.view.hasWindowFocus() ? Lifecycle.State.STARTED : Lifecycle.State.RESUMED);
    }
}
