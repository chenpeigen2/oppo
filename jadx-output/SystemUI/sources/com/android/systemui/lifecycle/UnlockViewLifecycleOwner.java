package com.android.systemui.lifecycle;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class UnlockViewLifecycleOwner implements LifecycleOwner {
    public final boolean isInPreviewMode;
    public boolean keyguardShow;
    private final LifecycleRegistry registry;
    private final KeyguardUpdateMonitorCallback updateCallback;
    private final View view;
    private final ViewTreeObserver.OnWindowFocusChangeListener windowFocusListener;
    private final ViewTreeObserver.OnWindowVisibilityChangeListener windowVisibleListener;

    public UnlockViewLifecycleOwner(View view, boolean z) {
        this.view = view;
        this.isInPreviewMode = z;
        UnlockViewLifecycleOwner$windowVisibleListener$1 unlockViewLifecycleOwner$windowVisibleListener$1 = new UnlockViewLifecycleOwner$windowVisibleListener$1();
        unlockViewLifecycleOwner$windowVisibleListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.windowVisibleListener = unlockViewLifecycleOwner$windowVisibleListener$1;
        UnlockViewLifecycleOwner$windowFocusListener$1 unlockViewLifecycleOwner$windowFocusListener$1 = new UnlockViewLifecycleOwner$windowFocusListener$1();
        unlockViewLifecycleOwner$windowFocusListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.windowFocusListener = unlockViewLifecycleOwner$windowFocusListener$1;
        this.registry = new LifecycleRegistry(this);
        UnlockViewLifecycleOwner$updateCallback$1 unlockViewLifecycleOwner$updateCallback$1 = new UnlockViewLifecycleOwner$updateCallback$1();
        unlockViewLifecycleOwner$updateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateCallback = unlockViewLifecycleOwner$updateCallback$1;
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.registry;
    }

    public final void onCreate() {
        this.registry.setCurrentState(Lifecycle.State.CREATED);
        this.view.getViewTreeObserver().addOnWindowFocusChangeListener(this.windowFocusListener);
        ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(this.updateCallback);
        updateState$2();
    }

    public final void onDestroy() {
        this.view.getViewTreeObserver().removeOnWindowFocusChangeListener(this.windowFocusListener);
        ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).removeCallback(this.updateCallback);
        this.registry.setCurrentState(Lifecycle.State.DESTROYED);
    }

    public final void updateState$2() {
        int windowVisibility = this.view.getWindowVisibility();
        boolean z = this.keyguardShow;
        boolean zHasWindowFocus = this.view.hasWindowFocus();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("updateState: view.windowVisibility: ", windowVisibility, ", keyguardShow: ", ", isInPreviewMode: ", z);
        boolean z2 = this.isInPreviewMode;
        UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(", view.hasWindowFocus(): ", "OplusRepeatWhenAttachedUnlock", sbM, z2, zHasWindowFocus);
        this.registry.setCurrentState((this.view.getWindowVisibility() == 0 && (this.keyguardShow || z2)) ? !this.view.hasWindowFocus() ? Lifecycle.State.STARTED : Lifecycle.State.RESUMED : Lifecycle.State.CREATED);
    }
}
