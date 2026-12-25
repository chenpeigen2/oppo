package com.android.systemui.screenrecord.service;

import android.app.Service;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LifecycleRegistry;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ComponentService extends Service implements LifecycleOwner {
    private final Lazy lifecycleRegistry$delegate;

    public ComponentService() {
        ComponentService$$ExternalSyntheticLambda0 componentService$$ExternalSyntheticLambda0 = new ComponentService$$ExternalSyntheticLambda0();
        componentService$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.lifecycleRegistry$delegate = LazyKt__LazyJVMKt.lazy(componentService$$ExternalSyntheticLambda0);
    }

    private final LifecycleRegistry getLifecycleRegistry() {
        return (LifecycleRegistry) this.lifecycleRegistry$delegate.getValue();
    }

    public final CoroutineScope getCoroutineScope() {
        return LifecycleOwnerKt.getLifecycleScope(this);
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return getLifecycleRegistry();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @Override // android.app.Service
    public void onDestroy() {
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        super.onDestroy();
    }
}
