package com.android.systemui.dreams.homecontrols;

import android.service.dreams.DreamService;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ServiceLifecycleDispatcher;
import com.android.systemui.dreams.homecontrols.HomeControlsDreamServiceImpl;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HomeControlsDreamService extends DreamService implements LifecycleOwner {
    private final ServiceLifecycleDispatcher dispatcher = new ServiceLifecycleDispatcher(this);
    private final HomeControlsDreamServiceImpl.Factory factory;
    private final Lazy impl$delegate;

    public HomeControlsDreamService(HomeControlsDreamServiceImpl.Factory factory) {
        this.factory = factory;
        HomeControlsDreamService$$ExternalSyntheticLambda0 homeControlsDreamService$$ExternalSyntheticLambda0 = new HomeControlsDreamService$$ExternalSyntheticLambda0();
        homeControlsDreamService$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.impl$delegate = LazyKt__LazyJVMKt.lazy(homeControlsDreamService$$ExternalSyntheticLambda0);
    }

    private final HomeControlsDreamServiceImpl getImpl() {
        return (HomeControlsDreamServiceImpl) this.impl$delegate.getValue();
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.dispatcher.getLifecycle();
    }

    @Override // android.service.dreams.DreamService, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().onAttachedToWindow();
    }

    @Override // android.service.dreams.DreamService, android.app.Service
    public final void onCreate() {
        ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.dispatcher;
        serviceLifecycleDispatcher.getClass();
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_CREATE);
        super.onCreate();
    }

    @Override // android.service.dreams.DreamService, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.dispatcher;
        serviceLifecycleDispatcher.getClass();
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_STOP);
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_DESTROY);
        super.onDetachedFromWindow();
        getImpl().onDetachedFromWindow();
    }

    @Override // android.service.dreams.DreamService
    public final void onDreamingStarted() {
        ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.dispatcher;
        serviceLifecycleDispatcher.getClass();
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_START);
        super.onDreamingStarted();
    }
}
