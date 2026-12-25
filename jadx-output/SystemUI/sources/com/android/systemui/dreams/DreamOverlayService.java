package com.android.systemui.dreams;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ServiceLifecycleDispatcher;
import androidx.lifecycle.ViewModelStore;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.policy.PhoneWindow;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.ambient.touch.dagger.AmbientTouchComponent;
import com.android.systemui.ambient.touch.scrim.ScrimController;
import com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.shared.log.CommunalUiEvent;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.shared.model.CommunalTransitionKeys;
import com.android.systemui.complication.dagger.ComplicationComponent;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.dreams.complication.dagger.DreamComplicationComponent;
import com.android.systemui.dreams.dagger.DreamModule$$ExternalSyntheticLambda0;
import com.android.systemui.dreams.dagger.DreamOverlayComponent;
import com.android.systemui.dreams.domain.interactor.DreamInteractor;
import com.android.systemui.dreams.touch.DismissTouchHandler;
import com.android.systemui.dreams.ui.viewmodel.DreamOverlayContainerViewModel;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.navigationbar.gestural.domain.GestureInteractor;
import com.android.systemui.navigationbar.gestural.domain.TaskMatcher;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.touch.TouchInsetManager;
import com.android.systemui.util.Assert;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.function.Consumer;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DreamOverlayService extends android.service.dreams.DreamOverlayService implements LifecycleOwner {
    public static final boolean DEBUG = Log.isLoggable("DreamOverlayService", 3);
    public static final TaskMatcher.TopActivityType DREAM_TYPE_MATCHER;
    public final AmbientTouchComponent.Factory mAmbientTouchComponentFactory;
    public boolean mBiometricPromptShowing;
    public final DreamOverlayService$$ExternalSyntheticLambda2 mBiometricPromptShowingConsumer;
    public final ScrimController mBouncerScrimController;
    public boolean mBouncerShowing;
    public final DreamOverlayService$$ExternalSyntheticLambda2 mBouncerShowingConsumer;
    public boolean mCommunalAvailable;
    public final CommunalInteractor mCommunalInteractor;
    public final CommunalSettingsInteractor mCommunalSettingsInteractor;
    public boolean mCommunalVisible;
    public final AnonymousClass2 mCommunalVisibleConsumer;
    public final ComplicationComponent.Factory mComplicationComponentFactory;
    public final Context mContext;
    public final DreamOverlayService$$ExternalSyntheticLambda2 mCurrentOverlaysConsumer;
    public boolean mDestroyed;
    public final ServiceLifecycleDispatcher mDispatcher;
    public final DreamComplicationComponent.Factory mDreamComplicationComponentFactory;
    public final DreamInteractor mDreamInteractor;
    public final DreamOverlayCallbackController mDreamOverlayCallbackController;
    public final DreamOverlayComponent.Factory mDreamOverlayComponentFactory;
    public DreamOverlayContainerViewController mDreamOverlayContainerViewController;
    public final DreamOverlayContainerViewModel.Factory mDreamOverlayContainerViewModelFactory;
    public boolean mDreamSwitcherDialogShowing;
    public final DreamOverlayService$$ExternalSyntheticLambda2 mDreamSwitcherDialogShowingConsumer;
    public boolean mEnded;
    public final DelayableExecutor mExecutor;
    public final ArrayList mFlows;
    public final GestureInteractor mGestureInteractor;
    public final ComponentName mHomeControlPanelDreamComponent;
    public final DreamOverlayService$$ExternalSyntheticLambda2 mIsCommunalAvailableCallback;
    public final KeyguardUpdateMonitorCallback mKeyguardCallback;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final DreamOverlayLifecycleOwner mLifecycleOwner;
    public final LifecycleRegistry mLifecycleRegistry;
    public final ComponentName mLowLightDreamComponent;
    public final AnonymousClass2 mPickupConsumer;
    public final PowerInteractor mPowerInteractor;
    public final ResetHandler mResetHandler;
    public boolean mShadeExpanded;
    public boolean mStarted;
    public final DreamOverlayStateController mStateController;
    public final SystemDialogsCloser mSystemDialogsCloser;
    public final TouchInsetManager mTouchInsetManager;
    public TouchMonitor mTouchMonitor;
    public final UiEventLogger mUiEventLogger;
    public Window mWindow;
    public final WindowManager mWindowManager;
    public final String mWindowTitle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.DreamOverlayService$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ DreamOverlayService this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onShadeExpandedChanged(boolean z) {
            DreamOverlayService dreamOverlayService = this.this$0;
            DreamOverlayService$1$$ExternalSyntheticLambda0 dreamOverlayService$1$$ExternalSyntheticLambda0 = new DreamOverlayService$1$$ExternalSyntheticLambda0();
            dreamOverlayService$1$$ExternalSyntheticLambda0.f$0 = this;
            dreamOverlayService$1$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            boolean z2 = DreamOverlayService.DEBUG;
            dreamOverlayService.dreamScopedExecute("shade expanded changed", dreamOverlayService$1$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.DreamOverlayService$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements Consumer {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DreamOverlayService this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    DelayableExecutor delayableExecutor = this.this$0.mExecutor;
                    DreamOverlayService$$ExternalSyntheticLambda7 dreamOverlayService$$ExternalSyntheticLambda7 = new DreamOverlayService$$ExternalSyntheticLambda7(1);
                    dreamOverlayService$$ExternalSyntheticLambda7.f$0 = this;
                    dreamOverlayService$$ExternalSyntheticLambda7.f$1 = (Boolean) obj;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor).execute(dreamOverlayService$$ExternalSyntheticLambda7);
                    break;
                default:
                    DelayableExecutor delayableExecutor2 = this.this$0.mExecutor;
                    DreamOverlayService$3$$ExternalSyntheticLambda0 dreamOverlayService$3$$ExternalSyntheticLambda0 = new DreamOverlayService$3$$ExternalSyntheticLambda0(0);
                    dreamOverlayService$3$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor2).execute(dreamOverlayService$3$$ExternalSyntheticLambda0);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.DreamOverlayService$4, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass4 implements DismissTouchHandler.DismissCallback {
        public /* synthetic */ DreamOverlayService this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public enum DreamOverlayEvent implements UiEventLogger.UiEventEnum {
        DREAM_OVERLAY_ENTER_START(989),
        DREAM_OVERLAY_COMPLETE_START(990);

        private final int mId;

        DreamOverlayEvent(int i) {
            this.mId = i;
        }

        public int getId() {
            return this.mId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ResetHandler {
        public ArrayList mPendingCallbacks;
        public DreamOverlayStateController.Callback mStateCallback;
        public /* synthetic */ DreamOverlayService this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.dreams.DreamOverlayService$ResetHandler$1, reason: invalid class name */
        public final class AnonymousClass1 implements DreamOverlayStateController.Callback {
            public /* synthetic */ ResetHandler this$1;

            @Override // com.android.systemui.dreams.DreamOverlayStateController.Callback
            public final void onStateChanged() {
                this.this$1.process(true);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface Callback {
            void onComplete();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Info extends Record {
            public final Callback callback;
            public final String source;

            public Info(Callback callback, String str) {
                this.callback = callback;
                this.source = str;
            }

            @Override // java.lang.Record
            public final boolean equals(Object obj) {
                if (!(obj instanceof Info)) {
                    return false;
                }
                Info info = (Info) obj;
                return this.callback.equals(info.callback) && this.source.equals(info.source);
            }

            @Override // java.lang.Record
            public final int hashCode() {
                Callback callback = this.callback;
                String str = this.source;
                return str.hashCode() + (callback.hashCode() * 31);
            }

            @Override // java.lang.Record
            public final String toString() {
                Object[] objArr = {this.callback, this.source};
                String[] strArrSplit = "callback;source".length() == 0 ? new String[0] : "callback;source".split(";");
                StringBuilder sb = new StringBuilder();
                sb.append(Info.class.getSimpleName());
                sb.append("[");
                for (int i = 0; i < strArrSplit.length; i++) {
                    sb.append(strArrSplit[i]);
                    sb.append("=");
                    sb.append(objArr[i]);
                    if (i != strArrSplit.length - 1) {
                        sb.append(", ");
                    }
                }
                sb.append("]");
                return sb.toString();
            }
        }

        public final void process(boolean z) {
            Window window;
            View containerView;
            ViewGroup viewGroup;
            DreamOverlayService dreamOverlayService = this.this$0;
            while (!dreamOverlayService.mStateController.containsState(8) && !this.mPendingCallbacks.isEmpty()) {
                Info info = (Info) this.mPendingCallbacks.removeFirst();
                boolean z2 = DreamOverlayService.DEBUG;
                DreamOverlayContainerViewController dreamOverlayContainerViewController = dreamOverlayService.mDreamOverlayContainerViewController;
                if (dreamOverlayContainerViewController != null && (containerView = dreamOverlayContainerViewController.getContainerView()) != null && (viewGroup = (ViewGroup) containerView.getParent()) != null) {
                    Log.w("DreamOverlayService", "Removing dream overlay container view parent!");
                    viewGroup.removeView(containerView);
                }
                if (dreamOverlayService.mStarted && (window = dreamOverlayService.mWindow) != null) {
                    try {
                        window.clearContentView();
                        dreamOverlayService.mWindowManager.removeView(dreamOverlayService.mWindow.getDecorView());
                    } catch (IllegalArgumentException e) {
                        Log.e("DreamOverlayService", "Error removing decor view when resetting overlay", e);
                    }
                }
                dreamOverlayService.mStateController.setOverlayActive(false);
                dreamOverlayService.mStateController.setLowLightActive(false);
                dreamOverlayService.mStateController.setEntryAnimationsFinished(false);
                dreamOverlayService.mDreamOverlayCallbackController.onWakeUp();
                DreamOverlayContainerViewController dreamOverlayContainerViewController2 = dreamOverlayService.mDreamOverlayContainerViewController;
                if (dreamOverlayContainerViewController2 != null) {
                    dreamOverlayContainerViewController2.destroy();
                    dreamOverlayService.mDreamOverlayContainerViewController = null;
                }
                TouchMonitor touchMonitor = dreamOverlayService.mTouchMonitor;
                if (touchMonitor != null) {
                    touchMonitor.destroy();
                    dreamOverlayService.mTouchMonitor = null;
                }
                dreamOverlayService.mWindow = null;
                dreamOverlayService.mGestureInteractor.removeGestureBlockedMatcher(DreamOverlayService.DREAM_TYPE_MATCHER, GestureInteractor.Scope.Global);
                dreamOverlayService.mKeyguardUpdateMonitor.removeCallback(dreamOverlayService.mKeyguardCallback);
                dreamOverlayService.mStarted = false;
                info.callback.onComplete();
                if (z) {
                    Log.d("DreamOverlayService", "reset overlay (delayed) for ".concat(info.source));
                }
            }
            if (this.mPendingCallbacks.isEmpty()) {
                dreamOverlayService.mStateController.removeCallback(this.mStateCallback);
            }
        }

        public final boolean reset(Callback callback, String str) {
            if (this.mPendingCallbacks.isEmpty()) {
                this.this$0.mStateController.addCallback(this.mStateCallback);
            }
            Info info = new Info(callback, str);
            this.mPendingCallbacks.add(info);
            process(false);
            boolean zContains = this.mPendingCallbacks.contains(info);
            boolean z = !zContains;
            if (zContains) {
                Log.d("DreamOverlayService", "delayed resetting from: ".concat(str));
            }
            return z;
        }
    }

    static {
        TaskMatcher.TopActivityType topActivityType = new TaskMatcher.TopActivityType();
        VarHandle.storeStoreFence();
        DREAM_TYPE_MATCHER = topActivityType;
    }

    public DreamOverlayService(Context context, DreamOverlayLifecycleOwner dreamOverlayLifecycleOwner, DelayableExecutor delayableExecutor, WindowManager windowManager, ComplicationComponent.Factory factory, DreamComplicationComponent.Factory factory2, DreamOverlayComponent.Factory factory3, AmbientTouchComponent.Factory factory4, DreamOverlayStateController dreamOverlayStateController, KeyguardUpdateMonitor keyguardUpdateMonitor, ScrimController scrimController, CommunalInteractor communalInteractor, PromptCredentialInteractor promptCredentialInteractor, CommunalSettingsInteractor communalSettingsInteractor, SceneInteractor sceneInteractor, SystemDialogsCloser systemDialogsCloser, UiEventLogger uiEventLogger, TouchInsetManager touchInsetManager, ComponentName componentName, ComponentName componentName2, DreamOverlayCallbackController dreamOverlayCallbackController, KeyguardInteractor keyguardInteractor, GestureInteractor gestureInteractor, DreamInteractor dreamInteractor, WakeGestureMonitor wakeGestureMonitor, PowerInteractor powerInteractor, String str, DreamOverlayContainerViewModel.Factory factory5) {
        super(delayableExecutor);
        int i = 0;
        this.mStarted = false;
        this.mEnded = false;
        this.mDestroyed = false;
        this.mShadeExpanded = false;
        this.mCommunalVisible = false;
        this.mBouncerShowing = false;
        this.mBiometricPromptShowing = false;
        ArrayList arrayList = new ArrayList();
        this.mFlows = arrayList;
        this.mDispatcher = new ServiceLifecycleDispatcher(this);
        DreamOverlayService$$ExternalSyntheticLambda2 dreamOverlayService$$ExternalSyntheticLambda2 = new DreamOverlayService$$ExternalSyntheticLambda2(i);
        dreamOverlayService$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mIsCommunalAvailableCallback = dreamOverlayService$$ExternalSyntheticLambda2;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCommunalVisibleConsumer = anonymousClass2;
        int i2 = 1;
        DreamOverlayService$$ExternalSyntheticLambda2 dreamOverlayService$$ExternalSyntheticLambda22 = new DreamOverlayService$$ExternalSyntheticLambda2(i2);
        dreamOverlayService$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBouncerShowingConsumer = dreamOverlayService$$ExternalSyntheticLambda22;
        DreamOverlayService$$ExternalSyntheticLambda2 dreamOverlayService$$ExternalSyntheticLambda23 = new DreamOverlayService$$ExternalSyntheticLambda2(2);
        dreamOverlayService$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCurrentOverlaysConsumer = dreamOverlayService$$ExternalSyntheticLambda23;
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(i2);
        anonymousClass22.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPickupConsumer = anonymousClass22;
        DreamOverlayService$$ExternalSyntheticLambda2 dreamOverlayService$$ExternalSyntheticLambda24 = new DreamOverlayService$$ExternalSyntheticLambda2(3);
        dreamOverlayService$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBiometricPromptShowingConsumer = dreamOverlayService$$ExternalSyntheticLambda24;
        DreamOverlayService$$ExternalSyntheticLambda2 dreamOverlayService$$ExternalSyntheticLambda25 = new DreamOverlayService$$ExternalSyntheticLambda2(4);
        dreamOverlayService$$ExternalSyntheticLambda25.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDreamSwitcherDialogShowingConsumer = dreamOverlayService$$ExternalSyntheticLambda25;
        ResetHandler resetHandler = new ResetHandler();
        resetHandler.this$0 = this;
        resetHandler.mPendingCallbacks = new ArrayList();
        ResetHandler.AnonymousClass1 anonymousClass12 = new ResetHandler.AnonymousClass1();
        anonymousClass12.this$1 = resetHandler;
        VarHandle.storeStoreFence();
        resetHandler.mStateCallback = anonymousClass12;
        VarHandle.storeStoreFence();
        this.mResetHandler = resetHandler;
        this.mContext = context;
        this.mExecutor = delayableExecutor;
        this.mWindowManager = windowManager;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mBouncerScrimController = scrimController;
        this.mLowLightDreamComponent = componentName;
        this.mHomeControlPanelDreamComponent = componentName2;
        this.mStateController = dreamOverlayStateController;
        this.mUiEventLogger = uiEventLogger;
        this.mComplicationComponentFactory = factory;
        this.mDreamComplicationComponentFactory = factory2;
        this.mDreamOverlayCallbackController = dreamOverlayCallbackController;
        this.mWindowTitle = str;
        this.mCommunalInteractor = communalInteractor;
        this.mCommunalSettingsInteractor = communalSettingsInteractor;
        this.mSystemDialogsCloser = systemDialogsCloser;
        this.mGestureInteractor = gestureInteractor;
        this.mDreamInteractor = dreamInteractor;
        this.mDreamOverlayComponentFactory = factory3;
        this.mAmbientTouchComponentFactory = factory4;
        this.mTouchInsetManager = touchInsetManager;
        this.mLifecycleOwner = dreamOverlayLifecycleOwner;
        this.mLifecycleRegistry = dreamOverlayLifecycleOwner.getRegistry();
        this.mPowerInteractor = powerInteractor;
        this.mDreamOverlayContainerViewModelFactory = factory5;
        setLifecycleStateLocked(Lifecycle.State.CREATED);
        arrayList.add(JavaAdapterKt.collectFlow(getLifecycle(), communalInteractor.isCommunalAvailable(), dreamOverlayService$$ExternalSyntheticLambda2));
        arrayList.add(JavaAdapterKt.collectFlow(getLifecycle(), communalInteractor.isCommunalVisible(), anonymousClass2));
        arrayList.add(JavaAdapterKt.collectFlow(getLifecycle(), BooleanFlowOperators.anyOf(keyguardInteractor.primaryBouncerShowing, keyguardInteractor.getAlternateBouncerShowing()), dreamOverlayService$$ExternalSyntheticLambda22));
        arrayList.add(JavaAdapterKt.collectFlow(getLifecycle(), wakeGestureMonitor.getWakeUpDetected(), anonymousClass22));
        arrayList.add(JavaAdapterKt.collectFlow(getLifecycle(), promptCredentialInteractor.isShowing(), dreamOverlayService$$ExternalSyntheticLambda24));
    }

    private Lifecycle.State getLifecycleStateLocked() {
        return this.mLifecycleRegistry.getCurrentState();
    }

    private void setLifecycleStateLocked(Lifecycle.State state) {
        this.mLifecycleRegistry.setCurrentState(state);
    }

    public final void dreamScopedExecute(String str, Runnable runnable) {
        DelayableExecutor delayableExecutor = this.mExecutor;
        DreamOverlayService$$ExternalSyntheticLambda11 dreamOverlayService$$ExternalSyntheticLambda11 = new DreamOverlayService$$ExternalSyntheticLambda11();
        dreamOverlayService$$ExternalSyntheticLambda11.f$0 = this;
        dreamOverlayService$$ExternalSyntheticLambda11.f$1 = str;
        dreamOverlayService$$ExternalSyntheticLambda11.f$2 = runnable;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(dreamOverlayService$$ExternalSyntheticLambda11);
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.mDispatcher.getLifecycle();
    }

    public final void onComeToFront() {
        DreamOverlayContainerViewController dreamOverlayContainerViewController = this.mDreamOverlayContainerViewController;
        if (dreamOverlayContainerViewController != null && dreamOverlayContainerViewController.mAnyBouncerShowing) {
            this.mBouncerScrimController.expand(new ShadeExpansionChangeEvent(1.0f, false, true));
        }
        ((DreamModule$$ExternalSyntheticLambda0) this.mSystemDialogsCloser).f$0.closeSystemDialogs();
        this.mCommunalInteractor.changeScene(CommunalScenes.Blank, "dream come to front", null);
    }

    public final void onCreate() {
        ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.mDispatcher;
        serviceLifecycleDispatcher.getClass();
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_CREATE);
        super.onCreate();
    }

    public final void onDestroy() {
        ArrayList arrayList = this.mFlows;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Job) obj).cancel(new CancellationException());
        }
        this.mFlows.clear();
        Assert.isMainThread();
        setLifecycleStateLocked(Lifecycle.State.DESTROYED);
        this.mDestroyed = true;
        this.mResetHandler.reset(new DreamOverlayService$$ExternalSyntheticLambda0(), "destroying");
        ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.mDispatcher;
        serviceLifecycleDispatcher.getClass();
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_STOP);
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_DESTROY);
        super.onDestroy();
    }

    public final void onEndDream() {
        this.mEnded = true;
        updateLifecycleStateLocked();
        this.mResetHandler.reset(new DreamOverlayService$$ExternalSyntheticLambda0(), "ending dream");
    }

    public final void onStart(Intent intent, int i) {
        ServiceLifecycleDispatcher serviceLifecycleDispatcher = this.mDispatcher;
        serviceLifecycleDispatcher.getClass();
        serviceLifecycleDispatcher.postDispatchRunnable(Lifecycle.Event.ON_START);
        super.onStart(intent, i);
    }

    public final void onStartDream(WindowManager.LayoutParams layoutParams) {
        View containerView;
        ViewGroup viewGroup;
        if (this.mDestroyed) {
            Log.e("DreamOverlayService", "Tried to start dream in destroyed state");
            return;
        }
        ComplicationComponent complicationComponentCreate = this.mComplicationComponentFactory.create(this.mLifecycleOwner, new DreamOverlayService$$ExternalSyntheticLambda0(), new ViewModelStore(), this.mTouchInsetManager);
        DreamComplicationComponent dreamComplicationComponentCreate = this.mDreamComplicationComponentFactory.create(complicationComponentCreate.getVisibilityController(), this.mTouchInsetManager);
        DreamOverlayContainerViewModel dreamOverlayContainerViewModelCreate = this.mDreamOverlayContainerViewModelFactory.create();
        DreamOverlayComponent dreamOverlayComponentCreate = this.mDreamOverlayComponentFactory.create(this.mLifecycleOwner, complicationComponentCreate.getComplicationHostViewController(), this.mTouchInsetManager, dreamOverlayContainerViewModelCreate, dreamOverlayContainerViewModelCreate.getSwipeDelegate());
        ArrayList arrayList = new ArrayList(List.of(dreamComplicationComponentCreate.getHideComplicationTouchHandler()));
        if (!this.mCommunalSettingsInteractor.isV2FlagEnabled()) {
            arrayList.add(dreamOverlayComponentCreate.getCommunalTouchHandler());
        }
        if (isDreamInPreviewMode()) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            anonymousClass4.this$0 = this;
            VarHandle.storeStoreFence();
            arrayList.add(new DismissTouchHandler(anonymousClass4));
        }
        this.mDreamInteractor.getClass();
        AmbientTouchComponent ambientTouchComponentCreate = this.mAmbientTouchComponentFactory.create(this.mLifecycleOwner, new HashSet(arrayList), "DreamOverlayService", 0);
        setLifecycleStateLocked(Lifecycle.State.STARTED);
        this.mUiEventLogger.log(DreamOverlayEvent.DREAM_OVERLAY_ENTER_START);
        if (this.mStarted) {
            ResetHandler resetHandler = this.mResetHandler;
            DreamOverlayService$$ExternalSyntheticLambda1 dreamOverlayService$$ExternalSyntheticLambda1 = new DreamOverlayService$$ExternalSyntheticLambda1();
            dreamOverlayService$$ExternalSyntheticLambda1.f$0 = this;
            dreamOverlayService$$ExternalSyntheticLambda1.f$1 = layoutParams;
            VarHandle.storeStoreFence();
            if (!resetHandler.reset(dreamOverlayService$$ExternalSyntheticLambda1, "starting with dream already started")) {
                return;
            }
        }
        this.mDreamOverlayContainerViewController = dreamOverlayComponentCreate.getDreamOverlayContainerViewController();
        TouchMonitor touchMonitor = ambientTouchComponentCreate.getTouchMonitor();
        this.mTouchMonitor = touchMonitor;
        touchMonitor.init();
        this.mStateController.setShouldShowComplications(shouldShowComplications());
        PhoneWindow phoneWindow = new PhoneWindow(this.mContext);
        this.mWindow = phoneWindow;
        phoneWindow.setTitle(this.mWindowTitle);
        this.mWindow.setAttributes(layoutParams);
        this.mWindow.setWindowManager(null, layoutParams.token, "DreamOverlay", true);
        this.mWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.mWindow.clearFlags(Integer.MIN_VALUE);
        this.mWindow.addFlags(8);
        this.mWindow.addPrivateFlags(16);
        this.mWindow.requestFeature(1);
        this.mWindow.getDecorView().getWindowInsetsController().hide(WindowInsets.Type.systemBars());
        this.mWindow.setDecorFitsSystemWindows(false);
        if (DEBUG) {
            Log.d("DreamOverlayService", "adding overlay window to dream");
        }
        this.mDreamOverlayContainerViewController.init();
        DreamOverlayContainerViewController dreamOverlayContainerViewController = this.mDreamOverlayContainerViewController;
        if (dreamOverlayContainerViewController != null && (containerView = dreamOverlayContainerViewController.getContainerView()) != null && (viewGroup = (ViewGroup) containerView.getParent()) != null) {
            Log.w("DreamOverlayService", "Removing dream overlay container view parent!");
            viewGroup.removeView(containerView);
        }
        this.mWindow.setContentView(this.mDreamOverlayContainerViewController.getContainerView());
        try {
            this.mWindowManager.addView(this.mWindow.getDecorView(), this.mWindow.getAttributes());
            this.mStateController.setOverlayActive(true);
            ComponentName dreamComponent = getDreamComponent();
            this.mStateController.setLowLightActive(dreamComponent != null && dreamComponent.equals(this.mLowLightDreamComponent));
            this.mStateController.setHomeControlPanelActive(dreamComponent != null && dreamComponent.equals(this.mHomeControlPanelDreamComponent));
            this.mUiEventLogger.log(DreamOverlayEvent.DREAM_OVERLAY_COMPLETE_START);
            this.mDreamOverlayCallbackController.onStartDream();
            this.mStarted = true;
            this.mEnded = false;
            updateLifecycleStateLocked();
            this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardCallback);
            if (this.mStarted && !this.mCommunalSettingsInteractor.isV2FlagEnabled()) {
                redirectWake(this.mCommunalAvailable);
            }
            updateGestureBlockingLocked();
        } catch (WindowManager.BadTokenException e) {
            Log.e("DreamOverlayService", "Dream activity window invalid: " + layoutParams.packageName, e);
            this.mResetHandler.reset(new DreamOverlayService$$ExternalSyntheticLambda0(), "couldn't add window while starting");
        }
    }

    public final void onWakeRequested() {
        this.mUiEventLogger.log(CommunalUiEvent.DREAM_TO_COMMUNAL_HUB_DREAM_AWAKE_START);
        this.mCommunalInteractor.changeScene(CommunalScenes.Communal, "dream wake requested", this.mCommunalSettingsInteractor.isV2FlagEnabled() ? CommunalTransitionKeys.INSTANCE.getSimpleFade() : null);
    }

    public final void onWakeUp() {
        if (this.mDreamOverlayContainerViewController != null) {
            this.mDreamOverlayCallbackController.onWakeUp();
            DreamOverlayContainerViewController dreamOverlayContainerViewController = this.mDreamOverlayContainerViewController;
            if (dreamOverlayContainerViewController.mWakingUpFromSwipe) {
                return;
            }
            dreamOverlayContainerViewController.mDreamOverlayAnimationsController.cancelAnimations();
        }
    }

    public final void updateGestureBlockingLocked() {
        if (getLifecycleStateLocked() != Lifecycle.State.RESUMED || this.mShadeExpanded || this.mBouncerShowing || isDreamInPreviewMode() || this.mBiometricPromptShowing || this.mDreamSwitcherDialogShowing) {
            this.mGestureInteractor.removeGestureBlockedMatcher(DREAM_TYPE_MATCHER, GestureInteractor.Scope.Global);
        } else {
            this.mGestureInteractor.addGestureBlockedMatcher(DREAM_TYPE_MATCHER, GestureInteractor.Scope.Global);
        }
    }

    public final void updateLifecycleStateLocked() {
        Lifecycle.State lifecycleStateLocked = getLifecycleStateLocked();
        Lifecycle.State state = Lifecycle.State.RESUMED;
        if (lifecycleStateLocked == state || getLifecycleStateLocked() == Lifecycle.State.STARTED) {
            if (this.mShadeExpanded || this.mCommunalVisible || this.mBouncerShowing || this.mBiometricPromptShowing || this.mEnded || this.mDreamSwitcherDialogShowing) {
                state = Lifecycle.State.STARTED;
            }
            setLifecycleStateLocked(state);
        }
    }
}
