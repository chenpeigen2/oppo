package com.android.systemui.dreams.homecontrols.system;

import android.content.ComponentName;
import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.systemui.controls.settings.ControlsSettingsRepository;
import com.android.systemui.dreams.DreamLogger;
import com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy;
import com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener;
import com.android.systemui.dreams.homecontrols.system.domain.interactor.HomeControlsComponentInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HomeControlsRemoteServiceBinder extends IHomeControlsRemoteProxy.Stub implements LifecycleOwner {
    public static final int $stable = 8;
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "HomeControlsRemoteServiceBinder";
    private final /* synthetic */ LifecycleOwner $$delegate_0;
    private final CoroutineContext bgContext;
    private Job collectionJob;
    private final ControlsSettingsRepository controlsSettingsRepository;
    private final HomeControlsComponentInteractor homeControlsComponentInteractor;
    private final DreamLogger logger;
    private final HomeControlsRemoteServiceBinder$callbacks$1 callbacks = new RemoteCallbackList() { // from class: com.android.systemui.dreams.homecontrols.system.HomeControlsRemoteServiceBinder$callbacks$1
        @Override // android.os.RemoteCallbackList
        public final void onCallbackDied(IInterface iInterface) {
            if (this.this$0.callbackCount.decrementAndGet() == 0) {
                Logger.d$default(this.this$0.logger, "Cancelling collection due to callback death", null, 2, null);
                Job job = this.this$0.collectionJob;
                if (job != null) {
                    Job.Key key = Job.Key;
                    job.cancel(null);
                }
                this.this$0.collectionJob = null;
            }
        }
    };
    private final AtomicInteger callbackCount = new AtomicInteger(0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        HomeControlsRemoteServiceBinder create(LifecycleOwner lifecycleOwner);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.homecontrols.system.HomeControlsRemoteServiceBinder$registerListenerForCurrentUser$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.dreams.homecontrols.system.HomeControlsRemoteServiceBinder$registerListenerForCurrentUser$1$1, reason: invalid class name and collision with other inner class name */
        final class C01881 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ HomeControlsRemoteServiceBinder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01881(HomeControlsRemoteServiceBinder homeControlsRemoteServiceBinder, Continuation continuation) {
                super(3, continuation);
                this.this$0 = homeControlsRemoteServiceBinder;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                C01881 c01881 = new C01881(this.this$0, (Continuation) obj3);
                c01881.L$0 = (ComponentName) obj;
                c01881.Z$0 = zBooleanValue;
                return c01881.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ComponentName componentName = (ComponentName) this.L$0;
                boolean z = this.Z$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                HomeControlsRemoteServiceBinder homeControlsRemoteServiceBinder = this.this$0;
                homeControlsRemoteServiceBinder.notifyAllCallbacks(homeControlsRemoteServiceBinder.callbacks, componentName, z);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = HomeControlsRemoteServiceBinder.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            FlowKt.launchIn(FlowKt.combine(HomeControlsRemoteServiceBinder.this.homeControlsComponentInteractor.getPanelComponent(), HomeControlsRemoteServiceBinder.this.controlsSettingsRepository.getAllowActionOnTrivialControlsInLockscreen(), new C01881(HomeControlsRemoteServiceBinder.this, null)), coroutineScope);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.dreams.homecontrols.system.HomeControlsRemoteServiceBinder$callbacks$1] */
    public HomeControlsRemoteServiceBinder(HomeControlsComponentInteractor homeControlsComponentInteractor, ControlsSettingsRepository controlsSettingsRepository, CoroutineContext coroutineContext, LogBuffer logBuffer, LifecycleOwner lifecycleOwner) {
        this.$$delegate_0 = lifecycleOwner;
        this.homeControlsComponentInteractor = homeControlsComponentInteractor;
        this.controlsSettingsRepository = controlsSettingsRepository;
        this.bgContext = coroutineContext;
        this.logger = new DreamLogger(logBuffer, TAG);
    }

    private final void notify(IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener, ComponentName componentName, boolean z) {
        try {
            iOnControlsSettingsChangeListener.onControlsSettingsChanged(componentName, z);
        } catch (RemoteException e) {
            Log.e(TAG, "Error notifying callback", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyAllCallbacks(RemoteCallbackList<IOnControlsSettingsChangeListener> remoteCallbackList, ComponentName componentName, boolean z) {
        int iBeginBroadcast = remoteCallbackList.beginBroadcast();
        for (int i = 0; i < iBeginBroadcast; i++) {
            try {
                notify((IOnControlsSettingsChangeListener) remoteCallbackList.getBroadcastItem(i), componentName, z);
            } finally {
                remoteCallbackList.finishBroadcast();
            }
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.$$delegate_0.getLifecycle();
    }

    public final void onDestroy() {
        Logger.d$default(this.logger, "Service destroyed", null, 2, null);
        kill();
        this.callbackCount.set(0);
        Job job = this.collectionJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.collectionJob = null;
    }

    @Override // com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy
    public void registerListenerForCurrentUser(IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener) {
        if (iOnControlsSettingsChangeListener == null) {
            return;
        }
        Logger.d$default(this.logger, "Register listener", null, 2, null);
        boolean zRegister = register(iOnControlsSettingsChangeListener);
        if (zRegister && this.callbackCount.getAndIncrement() == 0) {
            Logger.d$default(this.logger, "Starting collection", null, 2, null);
            this.collectionJob = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), this.bgContext, null, new AnonymousClass1(null), 2);
        } else if (zRegister) {
            notify(iOnControlsSettingsChangeListener, (ComponentName) this.homeControlsComponentInteractor.getPanelComponent().getValue(), ((Boolean) this.controlsSettingsRepository.getAllowActionOnTrivialControlsInLockscreen().getValue()).booleanValue());
        }
    }

    @Override // com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy
    public void unregisterListenerForCurrentUser(IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener) {
        if (iOnControlsSettingsChangeListener == null) {
            return;
        }
        Logger.d$default(this.logger, "Unregister listener", null, 2, null);
        if (unregister(iOnControlsSettingsChangeListener) && this.callbackCount.decrementAndGet() == 0) {
            Logger.d$default(this.logger, "Cancelling collection due to unregister", null, 2, null);
            Job job = this.collectionJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.collectionJob = null;
        }
    }
}
