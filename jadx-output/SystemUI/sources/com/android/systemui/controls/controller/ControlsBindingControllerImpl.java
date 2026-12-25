package com.android.systemui.controls.controller;

import android.content.ComponentName;
import android.content.Context;
import android.os.IBinder;
import android.os.UserHandle;
import android.service.controls.Control;
import android.service.controls.IControlsActionCallback;
import android.service.controls.IControlsSubscriber;
import android.service.controls.IControlsSubscription;
import android.service.controls.actions.ControlAction;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.controls.controller.ControlsBindingController;
import com.android.systemui.controls.controller.ControlsBindingControllerImpl.OnActionResponseRunnable;
import com.android.systemui.controls.controller.PackageUpdateMonitor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@VisibleForTesting
/* loaded from: classes3.dex */
public class ControlsBindingControllerImpl implements ControlsBindingController {
    private static final String TAG = "ControlsBindingControllerImpl";
    private final ControlsBindingControllerImpl$actionCallbackService$1 actionCallbackService = new IControlsActionCallback.Stub() { // from class: com.android.systemui.controls.controller.ControlsBindingControllerImpl$actionCallbackService$1
        public void accept(IBinder iBinder, String str, int i) {
            ((ExecutorImpl) this.this$0.backgroundExecutor).execute(this.this$0.new OnActionResponseRunnable(iBinder, str, i));
        }
    };
    private final DelayableExecutor backgroundExecutor;
    private final Context context;
    private ControlsProviderLifecycleManager currentProvider;
    private UserHandle currentUser;
    private final Lazy lazyController;
    private LoadSubscriber loadSubscriber;
    private final PackageUpdateMonitor.Factory packageUpdateMonitorFactory;
    private StatefulControlSubscriber statefulControlSubscriber;
    public static final Companion Companion = new Companion();
    private static final ControlsBindingControllerImpl$Companion$emptyCallback$1 emptyCallback = new ControlsBindingControllerImpl$Companion$emptyCallback$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract class CallbackRunnable implements Runnable {
        private final ControlsProviderLifecycleManager provider;
        private final IBinder token;

        public CallbackRunnable(IBinder iBinder) {
            this.token = iBinder;
            this.provider = ControlsBindingControllerImpl.this.currentProvider;
        }

        public abstract void doRun();

        public final ControlsProviderLifecycleManager getProvider() {
            return this.provider;
        }

        public final IBinder getToken() {
            return this.token;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.provider;
            if (controlsProviderLifecycleManager == null) {
                Log.e(ControlsBindingControllerImpl.TAG, "No current provider set");
                return;
            }
            if (!Intrinsics.areEqual(controlsProviderLifecycleManager.getUser(), ControlsBindingControllerImpl.this.currentUser)) {
                Log.e(ControlsBindingControllerImpl.TAG, "User " + this.provider.getUser() + " is not current user");
                return;
            }
            if (Intrinsics.areEqual(this.token, this.provider.getToken())) {
                doRun();
                return;
            }
            Log.e(ControlsBindingControllerImpl.TAG, "Provider for token:" + this.token + " does not exist anymore");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    final class LoadSubscriber extends IControlsSubscriber.Stub {
        private Function0 _loadCancelInternal;
        private ControlsBindingController.LoadCallback callback;
        private final long requestLimit;
        private IControlsSubscription subscription;
        private final ArrayList<Control> loadedControls = new ArrayList<>();
        private AtomicBoolean isTerminated = new AtomicBoolean(false);

        public LoadSubscriber(ControlsBindingController.LoadCallback loadCallback, long j) {
            this.callback = loadCallback;
            this.requestLimit = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void maybeTerminateAndRun(Runnable runnable) {
            if (this.isTerminated.get()) {
                return;
            }
            this._loadCancelInternal = new ControlsBindingControllerImpl$LoadSubscriber$$ExternalSyntheticLambda1();
            this.callback = ControlsBindingControllerImpl.emptyCallback;
            ControlsProviderLifecycleManager controlsProviderLifecycleManager = ControlsBindingControllerImpl.this.currentProvider;
            if (controlsProviderLifecycleManager != null) {
                controlsProviderLifecycleManager.cancelLoadTimeout();
            }
            DelayableExecutor delayableExecutor = ControlsBindingControllerImpl.this.backgroundExecutor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
            anonymousClass1.this$0 = this;
            anonymousClass1.$componentName = runnable;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onSubscribe$lambda$0(ControlsBindingControllerImpl controlsBindingControllerImpl, LoadSubscriber loadSubscriber) {
            ControlsProviderLifecycleManager controlsProviderLifecycleManager = controlsBindingControllerImpl.currentProvider;
            if (controlsProviderLifecycleManager != null) {
                IControlsSubscription iControlsSubscription = loadSubscriber.subscription;
                if (iControlsSubscription == null) {
                    iControlsSubscription = null;
                }
                controlsProviderLifecycleManager.cancelSubscription(iControlsSubscription);
            }
            return Unit.INSTANCE;
        }

        public final ControlsBindingController.LoadCallback getCallback() {
            return this.callback;
        }

        public final ArrayList<Control> getLoadedControls() {
            return this.loadedControls;
        }

        public final long getRequestLimit() {
            return this.requestLimit;
        }

        public final Runnable loadCancel() {
            ControlsBindingControllerImpl$LoadSubscriber$loadCancel$1 controlsBindingControllerImpl$LoadSubscriber$loadCancel$1 = new ControlsBindingControllerImpl$LoadSubscriber$loadCancel$1();
            controlsBindingControllerImpl$LoadSubscriber$loadCancel$1.this$0 = this;
            VarHandle.storeStoreFence();
            return controlsBindingControllerImpl$LoadSubscriber$loadCancel$1;
        }

        public void onComplete(IBinder iBinder) {
            maybeTerminateAndRun(new OnLoadRunnable(ControlsBindingControllerImpl.this, iBinder, this.loadedControls, this.callback));
        }

        public void onError(IBinder iBinder, String str) {
            maybeTerminateAndRun(new OnLoadErrorRunnable(ControlsBindingControllerImpl.this, iBinder, str, this.callback));
        }

        public void onNext(IBinder iBinder, Control control) {
            DelayableExecutor delayableExecutor = ControlsBindingControllerImpl.this.backgroundExecutor;
            ControlsBindingControllerImpl controlsBindingControllerImpl = ControlsBindingControllerImpl.this;
            ControlsBindingControllerImpl$LoadSubscriber$onNext$1 controlsBindingControllerImpl$LoadSubscriber$onNext$1 = new ControlsBindingControllerImpl$LoadSubscriber$onNext$1();
            controlsBindingControllerImpl$LoadSubscriber$onNext$1.this$0 = this;
            controlsBindingControllerImpl$LoadSubscriber$onNext$1.$c = control;
            controlsBindingControllerImpl$LoadSubscriber$onNext$1.this$1 = controlsBindingControllerImpl;
            controlsBindingControllerImpl$LoadSubscriber$onNext$1.$token = iBinder;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(controlsBindingControllerImpl$LoadSubscriber$onNext$1);
        }

        public void onSubscribe(IBinder iBinder, IControlsSubscription iControlsSubscription) {
            this.subscription = iControlsSubscription;
            ControlsBindingControllerImpl controlsBindingControllerImpl = ControlsBindingControllerImpl.this;
            ControlsBindingControllerImpl$LoadSubscriber$$ExternalSyntheticLambda0 controlsBindingControllerImpl$LoadSubscriber$$ExternalSyntheticLambda0 = new ControlsBindingControllerImpl$LoadSubscriber$$ExternalSyntheticLambda0();
            controlsBindingControllerImpl$LoadSubscriber$$ExternalSyntheticLambda0.f$0 = controlsBindingControllerImpl;
            controlsBindingControllerImpl$LoadSubscriber$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            this._loadCancelInternal = controlsBindingControllerImpl$LoadSubscriber$$ExternalSyntheticLambda0;
            ((ExecutorImpl) controlsBindingControllerImpl.backgroundExecutor).execute(new OnSubscribeRunnable(ControlsBindingControllerImpl.this, iBinder, iControlsSubscription, this.requestLimit));
        }

        public final void setCallback(ControlsBindingController.LoadCallback loadCallback) {
            this.callback = loadCallback;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class OnActionResponseRunnable extends CallbackRunnable {
        private final String controlId;
        public final int response;

        public OnActionResponseRunnable(IBinder iBinder, String str, int i) {
            super(iBinder);
            this.controlId = str;
            this.response = i;
        }

        @Override // com.android.systemui.controls.controller.ControlsBindingControllerImpl.CallbackRunnable
        public final void doRun() {
            ControlsProviderLifecycleManager provider = getProvider();
            if (provider != null) {
                ((ControlsController) ControlsBindingControllerImpl.this.lazyController.get()).onActionResponse(provider.getComponentName(), this.controlId, this.response);
            }
        }

        public final String getControlId() {
            return this.controlId;
        }

        public final int getResponse() {
            return this.response;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class OnCancelAndLoadRunnable extends CallbackRunnable {
        private final ControlsBindingController.LoadCallback callback;
        private final List<Control> list;
        private final IControlsSubscription subscription;

        public OnCancelAndLoadRunnable(ControlsBindingControllerImpl controlsBindingControllerImpl, IBinder iBinder, List<Control> list, IControlsSubscription iControlsSubscription, ControlsBindingController.LoadCallback loadCallback) {
            super(iBinder);
            this.list = list;
            this.subscription = iControlsSubscription;
            this.callback = loadCallback;
        }

        @Override // com.android.systemui.controls.controller.ControlsBindingControllerImpl.CallbackRunnable
        public final void doRun() {
            Log.d(ControlsBindingControllerImpl.TAG, "LoadSubscription: Canceling and loading controls");
            ControlsProviderLifecycleManager provider = getProvider();
            if (provider != null) {
                provider.cancelSubscription(this.subscription);
            }
            this.callback.accept(this.list);
        }

        public final ControlsBindingController.LoadCallback getCallback() {
            return this.callback;
        }

        public final List<Control> getList() {
            return this.list;
        }

        public final IControlsSubscription getSubscription() {
            return this.subscription;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class OnLoadErrorRunnable extends CallbackRunnable {
        private final ControlsBindingController.LoadCallback callback;
        private final String error;

        public OnLoadErrorRunnable(ControlsBindingControllerImpl controlsBindingControllerImpl, IBinder iBinder, String str, ControlsBindingController.LoadCallback loadCallback) {
            super(iBinder);
            this.error = str;
            this.callback = loadCallback;
        }

        @Override // com.android.systemui.controls.controller.ControlsBindingControllerImpl.CallbackRunnable
        public final void doRun() {
            this.callback.error(this.error);
            ControlsProviderLifecycleManager provider = getProvider();
            if (provider != null) {
                Log.e(ControlsBindingControllerImpl.TAG, "onError receive from '" + provider.getComponentName() + "': " + this.error);
            }
        }

        public final ControlsBindingController.LoadCallback getCallback() {
            return this.callback;
        }

        public final String getError() {
            return this.error;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class OnLoadRunnable extends CallbackRunnable {
        private final ControlsBindingController.LoadCallback callback;
        private final List<Control> list;

        public OnLoadRunnable(ControlsBindingControllerImpl controlsBindingControllerImpl, IBinder iBinder, List<Control> list, ControlsBindingController.LoadCallback loadCallback) {
            super(iBinder);
            this.list = list;
            this.callback = loadCallback;
        }

        @Override // com.android.systemui.controls.controller.ControlsBindingControllerImpl.CallbackRunnable
        public final void doRun() {
            Log.d(ControlsBindingControllerImpl.TAG, "LoadSubscription: Complete and loading controls");
            this.callback.accept(this.list);
        }

        public final ControlsBindingController.LoadCallback getCallback() {
            return this.callback;
        }

        public final List<Control> getList() {
            return this.list;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class OnSubscribeRunnable extends CallbackRunnable {
        public final long requestLimit;
        private final IControlsSubscription subscription;

        public OnSubscribeRunnable(ControlsBindingControllerImpl controlsBindingControllerImpl, IBinder iBinder, IControlsSubscription iControlsSubscription, long j) {
            super(iBinder);
            this.subscription = iControlsSubscription;
            this.requestLimit = j;
        }

        @Override // com.android.systemui.controls.controller.ControlsBindingControllerImpl.CallbackRunnable
        public final void doRun() {
            Log.d(ControlsBindingControllerImpl.TAG, "LoadSubscription: Starting subscription");
            ControlsProviderLifecycleManager provider = getProvider();
            if (provider != null) {
                provider.startSubscription(this.subscription, this.requestLimit);
            }
        }

        public final long getRequestLimit() {
            return this.requestLimit;
        }

        public final IControlsSubscription getSubscription() {
            return this.subscription;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.controller.ControlsBindingControllerImpl$onComponentRemoved$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Object $componentName;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ControlsProviderLifecycleManager controlsProviderLifecycleManager = ((ControlsBindingControllerImpl) this.this$0).currentProvider;
                    if (controlsProviderLifecycleManager != null) {
                        ComponentName componentName = (ComponentName) this.$componentName;
                        ControlsBindingControllerImpl controlsBindingControllerImpl = (ControlsBindingControllerImpl) this.this$0;
                        if (Intrinsics.areEqual(controlsProviderLifecycleManager.getComponentName(), componentName)) {
                            controlsBindingControllerImpl.unbind();
                            break;
                        }
                    }
                    break;
                default:
                    ((LoadSubscriber) this.this$0).isTerminated.compareAndSet(false, true);
                    ((Runnable) this.$componentName).run();
                    break;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.controls.controller.ControlsBindingControllerImpl$actionCallbackService$1] */
    public ControlsBindingControllerImpl(Context context, DelayableExecutor delayableExecutor, Lazy lazy, PackageUpdateMonitor.Factory factory, UserTracker userTracker) {
        this.context = context;
        this.backgroundExecutor = delayableExecutor;
        this.lazyController = lazy;
        this.packageUpdateMonitorFactory = factory;
        this.currentUser = userTracker.getUserHandle();
    }

    @Override // com.android.systemui.controls.controller.ControlsBindingController
    public void action(ComponentName componentName, ControlInfo controlInfo, ControlAction controlAction) {
        if (this.statefulControlSubscriber == null) {
            Log.w(TAG, "No actions can occur outside of an active subscription. Ignoring.");
        } else {
            retrieveLifecycleManager(componentName).maybeBindAndSendAction(controlInfo.getControlId(), controlAction);
        }
    }

    @Override // com.android.systemui.controls.controller.ControlsBindingController
    public Runnable bindAndLoad(ComponentName componentName, ControlsBindingController.LoadCallback loadCallback) {
        LoadSubscriber loadSubscriber = this.loadSubscriber;
        if (loadSubscriber != null) {
            loadSubscriber.loadCancel();
        }
        LoadSubscriber loadSubscriber2 = new LoadSubscriber(loadCallback, 100000L);
        this.loadSubscriber = loadSubscriber2;
        retrieveLifecycleManager(componentName).maybeBindAndLoad(loadSubscriber2);
        return loadSubscriber2.loadCancel();
    }

    @Override // com.android.systemui.controls.controller.ControlsBindingController
    public void bindAndLoadSuggested(ComponentName componentName, ControlsBindingController.LoadCallback loadCallback) {
        LoadSubscriber loadSubscriber = this.loadSubscriber;
        if (loadSubscriber != null) {
            loadSubscriber.loadCancel();
        }
        LoadSubscriber loadSubscriber2 = new LoadSubscriber(loadCallback, 36L);
        this.loadSubscriber = loadSubscriber2;
        retrieveLifecycleManager(componentName).maybeBindAndLoadSuggested(loadSubscriber2);
    }

    @Override // com.android.systemui.controls.controller.ControlsBindingController
    public void bindService(ComponentName componentName) {
        ControlsProviderLifecycleManager controlsProviderLifecycleManagerRetrieveLifecycleManager = retrieveLifecycleManager(componentName);
        controlsProviderLifecycleManagerRetrieveLifecycleManager.getClass();
        controlsProviderLifecycleManagerRetrieveLifecycleManager.bindService(true, false);
    }

    @Override // com.android.systemui.controls.controller.ControlsBindingController
    public void bindServiceForPanel(ComponentName componentName) {
        retrieveLifecycleManager(componentName).bindService(true, true);
    }

    @Override // com.android.systemui.controls.controller.ControlsBindingController, com.android.systemui.util.UserAwareController
    public void changeUser(UserHandle userHandle) {
        if (Intrinsics.areEqual(userHandle, this.currentUser)) {
            return;
        }
        unbind();
        this.currentUser = userHandle;
    }

    @VisibleForTesting
    public ControlsProviderLifecycleManager createProviderManager$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(ComponentName componentName) {
        return new ControlsProviderLifecycleManager(this.context, this.backgroundExecutor, this.actionCallbackService, this.currentUser, componentName, this.packageUpdateMonitorFactory);
    }

    @Override // com.android.systemui.controls.controller.ControlsBindingController, com.android.systemui.util.UserAwareController
    public int getCurrentUserId() {
        return this.currentUser.getIdentifier();
    }

    @Override // com.android.systemui.controls.controller.ControlsBindingController
    public void onComponentRemoved(ComponentName componentName) {
        DelayableExecutor delayableExecutor = this.backgroundExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$componentName = componentName;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }

    public final ControlsProviderLifecycleManager retrieveLifecycleManager(ComponentName componentName) {
        ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.currentProvider;
        if (controlsProviderLifecycleManager != null) {
            if (!Intrinsics.areEqual(controlsProviderLifecycleManager != null ? controlsProviderLifecycleManager.getComponentName() : null, componentName)) {
                unbind();
            }
        }
        ControlsProviderLifecycleManager controlsProviderLifecycleManagerCreateProviderManager$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = this.currentProvider;
        if (controlsProviderLifecycleManagerCreateProviderManager$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core == null) {
            controlsProviderLifecycleManagerCreateProviderManager$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = createProviderManager$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(componentName);
        }
        this.currentProvider = controlsProviderLifecycleManagerCreateProviderManager$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core;
        return controlsProviderLifecycleManagerCreateProviderManager$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core;
    }

    @Override // com.android.systemui.controls.controller.ControlsBindingController
    public void subscribe(StructureInfo structureInfo) {
        unsubscribe();
        ControlsProviderLifecycleManager controlsProviderLifecycleManagerRetrieveLifecycleManager = retrieveLifecycleManager(structureInfo.getComponentName());
        StatefulControlSubscriber statefulControlSubscriber = new StatefulControlSubscriber((ControlsController) this.lazyController.get(), controlsProviderLifecycleManagerRetrieveLifecycleManager, this.backgroundExecutor, 100000L);
        this.statefulControlSubscriber = statefulControlSubscriber;
        List<ControlInfo> controls = structureInfo.getControls();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(controls, 10));
        Iterator<T> it = controls.iterator();
        while (it.hasNext()) {
            arrayList.add(((ControlInfo) it.next()).getControlId());
        }
        controlsProviderLifecycleManagerRetrieveLifecycleManager.maybeBindAndSubscribe(arrayList, statefulControlSubscriber);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("  ControlsBindingController:\n");
        sb.append("    currentUser=" + this.currentUser + OplusKeyguardSimInputViewController.LINE_BREAKS);
        sb.append("    StatefulControlSubscriber=" + this.statefulControlSubscriber);
        sb.append("    Providers=" + this.currentProvider + OplusKeyguardSimInputViewController.LINE_BREAKS);
        return sb.toString();
    }

    public final void unbind() {
        unsubscribe();
        LoadSubscriber loadSubscriber = this.loadSubscriber;
        if (loadSubscriber != null) {
            loadSubscriber.loadCancel();
        }
        this.loadSubscriber = null;
        ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.currentProvider;
        if (controlsProviderLifecycleManager != null) {
            controlsProviderLifecycleManager.unbindService();
        }
        this.currentProvider = null;
    }

    public final void unsubscribe() {
        StatefulControlSubscriber statefulControlSubscriber = this.statefulControlSubscriber;
        if (statefulControlSubscriber != null) {
            statefulControlSubscriber.cancel();
        }
        this.statefulControlSubscriber = null;
    }
}
