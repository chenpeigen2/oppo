package com.oplus.systemui.plugins.qs.util;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ViewLifecycleOwner implements LifecycleOwner {
    private final LifecycleRegistry registry;
    private final View view;
    private final ViewTreeObserver.OnWindowFocusChangeListener windowFocusListener;
    private final ViewTreeObserver.OnWindowVisibilityChangeListener windowVisibleListener;

    public ViewLifecycleOwner(View view) {
        this.view = view;
        ViewLifecycleOwner$windowVisibleListener$1 viewLifecycleOwner$windowVisibleListener$1 = new ViewLifecycleOwner$windowVisibleListener$1();
        viewLifecycleOwner$windowVisibleListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.windowVisibleListener = viewLifecycleOwner$windowVisibleListener$1;
        ViewLifecycleOwner$windowFocusListener$1 viewLifecycleOwner$windowFocusListener$1 = new ViewLifecycleOwner$windowFocusListener$1();
        viewLifecycleOwner$windowFocusListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.windowFocusListener = viewLifecycleOwner$windowFocusListener$1;
        this.registry = new LifecycleRegistry(this);
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.registry;
    }

    public final void onCreate() {
        this.registry.setCurrentState(Lifecycle.State.CREATED);
        this.view.getViewTreeObserver().addOnWindowFocusChangeListener(this.windowFocusListener);
        updateState$4$1();
    }

    public final void onDestroy() {
        this.view.getViewTreeObserver().removeOnWindowFocusChangeListener(this.windowFocusListener);
        this.registry.setCurrentState(Lifecycle.State.DESTROYED);
    }

    public final void updateState$4$1() {
        this.registry.setCurrentState(this.view.getWindowVisibility() != 0 ? Lifecycle.State.CREATED : !this.view.hasWindowFocus() ? Lifecycle.State.STARTED : Lifecycle.State.RESUMED);
    }
}
