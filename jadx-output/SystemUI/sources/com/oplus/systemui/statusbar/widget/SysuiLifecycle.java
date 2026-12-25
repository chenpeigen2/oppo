package com.oplus.systemui.statusbar.widget;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SysuiLifecycle {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewLifecycle implements LifecycleOwner, View.OnAttachStateChangeListener {
        public LifecycleRegistry mLifecycle;

        @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
        public Lifecycle getLifecycle() {
            return this.mLifecycle;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.mLifecycle.markState(Lifecycle.State.RESUMED);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            this.mLifecycle.markState(Lifecycle.State.DESTROYED);
        }
    }

    public static ViewLifecycle viewAttachLifecycle(View view) {
        ViewLifecycle viewLifecycle = new ViewLifecycle();
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(viewLifecycle);
        viewLifecycle.mLifecycle = lifecycleRegistry;
        view.addOnAttachStateChangeListener(viewLifecycle);
        if (!view.isAttachedToWindow()) {
            VarHandle.storeStoreFence();
            return viewLifecycle;
        }
        lifecycleRegistry.markState(Lifecycle.State.RESUMED);
        VarHandle.storeStoreFence();
        return viewLifecycle;
    }
}
