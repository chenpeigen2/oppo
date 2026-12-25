package com.android.systemui.animation;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationAdapter;
import android.view.RemoteAnimationTarget;
import android.view.RemoteAnimationTargetAddon;
import android.view.RemoteAnimationTargetExtImpl;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.window.IRemoteTransition;
import android.window.IRemoteTransitionAddon;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransition;
import android.window.RemoteTransitionStub;
import android.window.TransitionFilter;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerTransaction;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.app.animation.Interpolators;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.util.NotificationJankUtils;
import com.android.wm.shell.shared.IShellTransitions;
import com.android.wm.shell.shared.ShellTransitions;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.android.wm.shell.shared.compat.AnimatedSurfaceUtils;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActivityTransitionAnimator {
    public static final Companion Companion = new Companion();
    public static final boolean DEBUG_TRANSITION_ANIMATION;
    private static final TransitionAnimator.Timings DIALOG_TIMINGS;
    private static final TransitionAnimator.Interpolators INTERPOLATORS;
    private static final PathInterpolator NAV_FADE_OUT_INTERPOLATOR;
    public static final TransitionAnimator.Timings TIMINGS;
    public static final TransitionAnimator.Timings TIMINGS_SEEDLING;
    public static final TransitionAnimator.Timings TIMINGS_SEEDLING_CARD;
    private Callback callback;
    private final TransitionAnimator dialogToAppAnimator;
    public final boolean disableWmTimeout;
    private final ActivityTransitionAnimator$lifecycleListener$1 lifecycleListener;
    private final LinkedHashSet<Listener> listeners;
    private final ReentrantLock listenersLock;
    private final HashMap<TransitionCookie, Pair<RemoteTransition, RemoteTransition>> longLivedTransitions;
    private final Executor mainExecutor;
    private volatile OplusActivityTransitionAnimatorEx oplusActivityTransitionAnimatorEx;
    private volatile WeakReference<Runner> pendingTimeoutRunner;
    private final TransitionAnimator seedlingAnimator;
    private final TransitionAnimator seedlingCardAnimator;
    public final boolean skipReparentTransaction;
    private final TransitionAnimator transitionAnimator;
    private final TransitionRegister transitionRegister;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public static final TransitionAnimator access$defaultDialogToAppAnimator(Companion companion, Executor executor) {
            companion.getClass();
            return new TransitionAnimator(executor, companion.getDIALOG_TIMINGS(), companion.getINTERPOLATORS(), null, null, null, 56);
        }

        public static final TransitionAnimator access$defaultTransitionAnimator(Companion companion, Executor executor) {
            companion.getClass();
            TransitionAnimator.Timings timings = ActivityTransitionAnimator.TIMINGS;
            TransitionAnimator.Interpolators interpolators = companion.getINTERPOLATORS();
            TransitionAnimator.Companion companion2 = TransitionAnimator.Companion;
            return new TransitionAnimator(executor, timings, interpolators, companion2.getSPRING_TIMINGS(), companion2.getSPRING_INTERPOLATORS(), null, 32);
        }

        public final TransitionAnimator.Timings getDIALOG_TIMINGS() {
            return ActivityTransitionAnimator.DIALOG_TIMINGS;
        }

        public final TransitionAnimator.Interpolators getINTERPOLATORS() {
            return ActivityTransitionAnimator.INTERPOLATORS;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract class ControllerFactory {
        private final ComponentName component;
        private final TransitionCookie cookie;
        private final Integer launchCujType;
        private final Integer returnCujType;

        public ControllerFactory(TransitionCookie transitionCookie, ComponentName componentName, Integer num, Integer num2) {
            this.cookie = transitionCookie;
            this.component = componentName;
            this.launchCujType = num;
            this.returnCujType = num2;
        }

        public abstract Object createController(boolean z, Continuation continuation);

        public final ComponentName getComponent() {
            return this.component;
        }

        public final TransitionCookie getCookie() {
            return this.cookie;
        }

        public final Integer getLaunchCujType() {
            return this.launchCujType;
        }

        public final Integer getReturnCujType() {
            return this.returnCujType;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    final class DelegatingAnimationCompletionListener implements Listener {
        public boolean cancelled;
        private final Listener delegate;
        private final Function0 onAnimationComplete;

        public DelegatingAnimationCompletionListener(Listener listener, Function0 function0) {
            this.delegate = listener;
            this.onAnimationComplete = function0;
        }

        public final boolean getCancelled() {
            return this.cancelled;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
        public final void onTransitionAnimationCancelled() {
            this.cancelled = true;
            Listener listener = this.delegate;
            if (listener != null) {
                listener.onTransitionAnimationCancelled();
            }
            this.onAnimationComplete.invoke();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
        public void onTransitionAnimationEnd(SurfaceControl.Transaction transaction) {
            Listener listener = this.delegate;
            if (listener != null) {
                listener.onTransitionAnimationEnd(transaction);
            }
            if (this.cancelled) {
                return;
            }
            this.onAnimationComplete.invoke();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
        public final void onTransitionAnimationProgress(float f) {
            Listener listener = this.delegate;
            if (listener != null) {
                listener.onTransitionAnimationProgress(f);
            }
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
        public final void onTransitionAnimationStart() {
            Listener listener = this.delegate;
            if (listener != null) {
                listener.onTransitionAnimationStart();
            }
        }

        public final void setCancelled(boolean z) {
            this.cancelled = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    final class LegacyOriginTransition implements IRemoteTransitionAddon {
        private final RemoteTransitionStub delegate;
        private final Runner runner;

        public LegacyOriginTransition(Runner runner) {
            this.runner = runner;
            this.delegate = RemoteAnimationRunnerCompat.wrap(runner);
        }

        public IBinder asBinder() {
            return this.delegate.asBinder();
        }

        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            this.delegate.mergeAnimation(iBinder, transitionInfo, transaction, iBinder2, iRemoteTransitionFinishedCallback);
        }

        public void onTransitionConsumed(IBinder iBinder, boolean z) {
            this.delegate.onTransitionConsumed(iBinder, z);
        }

        public void startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            this.delegate.startAnimation(iBinder, transitionInfo, transaction, iRemoteTransitionFinishedCallback);
        }

        public void takeOverAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, final IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback, WindowAnimationState[] windowAnimationStateArr) {
            char c;
            if (transitionInfo == null || transaction == null) {
                Log.e("ActivityTransitionAnimator", "Skipping the animation takeover because the required data is missing: info=" + transitionInfo + ", transaction=" + transaction);
                return;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            final ArrayMap arrayMap = new ArrayMap();
            TransitionUtil.LeafTaskFilter leafTaskFilter = new TransitionUtil.LeafTaskFilter(transitionInfo);
            int size = transitionInfo.getChanges().size();
            char c2 = 2;
            int size2 = transitionInfo.getChanges().size() * 2;
            int size3 = transitionInfo.getChanges().size();
            int i = 0;
            while (i < size3) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                if (change == null || change.getTaskInfo() == null) {
                    c = c2;
                } else {
                    ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                    if (TransitionUtil.isWallpaper(change)) {
                        transaction.setAlpha(TransitionUtil.newTarget(change, size - i, transitionInfo, transaction, arrayMap).leash, 1.0f);
                        c = c2;
                    } else if (leafTaskFilter.test(change)) {
                        int i2 = size - i;
                        RemoteAnimationTarget remoteAnimationTargetNewTarget = TransitionUtil.newTarget(change, i2, transitionInfo, transaction, arrayMap);
                        arrayList.add(remoteAnimationTargetNewTarget);
                        arrayList2.add(windowAnimationStateArr[i]);
                        transaction.setAlpha(remoteAnimationTargetNewTarget.leash, 1.0f);
                        if (TransitionUtil.isClosingType(change.getMode())) {
                            if (taskInfo != null) {
                                int i3 = taskInfo.topActivityType;
                                c = 2;
                                if (i3 == 2) {
                                }
                            } else {
                                c = 2;
                            }
                            transaction.setLayer(remoteAnimationTargetNewTarget.leash, size2 - i);
                        } else {
                            c = 2;
                        }
                        if (TransitionUtil.isOpeningType(change.getMode())) {
                            transaction.setLayer(remoteAnimationTargetNewTarget.leash, i2);
                        }
                    } else {
                        c = c2;
                        if (TransitionInfo.isIndependent(change, transitionInfo)) {
                            if (TransitionUtil.isClosingType(change.getMode())) {
                                transaction.setLayer(change.getLeash(), size2 - i);
                            } else if (TransitionUtil.isOpeningType(change.getMode())) {
                                transaction.setLayer(change.getLeash(), size - i);
                            }
                        } else if (TransitionUtil.isDividerBar(change)) {
                            arrayList.add(TransitionUtil.newTarget(change, size - i, transitionInfo, transaction, arrayMap));
                            arrayList2.add(windowAnimationStateArr[i]);
                        }
                    }
                }
                i++;
                c2 = c;
            }
            this.runner.takeOverAnimation((RemoteAnimationTarget[]) arrayList.toArray(new RemoteAnimationTarget[0]), (WindowAnimationState[]) arrayList2.toArray(new WindowAnimationState[0]), transaction, new IRemoteAnimationFinishedCallback.Stub() { // from class: com.android.systemui.animation.ActivityTransitionAnimator$LegacyOriginTransition$takeOverAnimation$wrappedCallback$1
                public void onAnimationFinished() {
                    arrayMap.clear();
                    SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
                    IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback2 = iRemoteTransitionFinishedCallback;
                    if (iRemoteTransitionFinishedCallback2 != null) {
                        iRemoteTransitionFinishedCallback2.onTransitionFinished((WindowContainerTransaction) null, transaction2);
                    }
                    transaction2.close();
                }
            });
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface LegacyPendingIntentStarter {
        int startPendingIntent(RemoteAnimationAdapter remoteAnimationAdapter);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Listener {
        void onTransitionAnimationCancelled();

        default void onTransitionAnimationEnd(SurfaceControl.Transaction transaction) {
        }

        void onTransitionAnimationProgress(float f);

        void onTransitionAnimationStart();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface PendingIntentStarter {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class TransitionCookie extends Binder {
        private final String cookie;

        public TransitionCookie(String str) {
            this.cookie = str;
        }

        private final String component1() {
            return this.cookie;
        }

        public static /* synthetic */ TransitionCookie copy$default(TransitionCookie transitionCookie, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = transitionCookie.cookie;
            }
            return transitionCookie.copy(str);
        }

        public final TransitionCookie copy(String str) {
            return new TransitionCookie(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TransitionCookie) && Intrinsics.areEqual(this.cookie, ((TransitionCookie) obj).cookie);
        }

        public int hashCode() {
            return this.cookie.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("TransitionCookie(cookie=", this.cookie, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class TransitionRegister {
        public static final Companion Companion = new Companion();
        private final IShellTransitions iShellTransitions;
        private final ShellTransitions shellTransitions;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final TransitionRegister fromIShellTransitions(IShellTransitions iShellTransitions) {
                return new TransitionRegister(null, iShellTransitions, 1);
            }

            public final TransitionRegister fromShellTransitions(ShellTransitions shellTransitions) {
                return new TransitionRegister(shellTransitions, null, 2);
            }
        }

        public TransitionRegister(ShellTransitions shellTransitions, IShellTransitions iShellTransitions, int i) {
            shellTransitions = (i & 1) != 0 ? null : shellTransitions;
            iShellTransitions = (i & 2) != 0 ? null : iShellTransitions;
            this.shellTransitions = shellTransitions;
            this.iShellTransitions = iShellTransitions;
        }

        public final void register$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(RemoteTransition remoteTransition, boolean z) {
            ShellTransitions shellTransitions = this.shellTransitions;
            if (shellTransitions != null) {
                shellTransitions.registerRemote(remoteTransition);
            }
            IShellTransitions iShellTransitions = this.iShellTransitions;
            if (iShellTransitions != null) {
                iShellTransitions.registerRemote(remoteTransition);
            }
            if (z) {
                ShellTransitions shellTransitions2 = this.shellTransitions;
                if (shellTransitions2 != null) {
                    shellTransitions2.registerRemoteForTakeover(remoteTransition);
                }
                IShellTransitions iShellTransitions2 = this.iShellTransitions;
                if (iShellTransitions2 != null) {
                    iShellTransitions2.registerRemoteForTakeover(remoteTransition);
                }
            }
        }

        public final void unregister$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(RemoteTransition remoteTransition) {
            ShellTransitions shellTransitions = this.shellTransitions;
            if (shellTransitions != null) {
                shellTransitions.unregisterRemote(remoteTransition);
            }
            IShellTransitions iShellTransitions = this.iShellTransitions;
            if (iShellTransitions != null) {
                iShellTransitions.unregisterRemote(remoteTransition);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.ActivityTransitionAnimator$callOnIntentStartedOnMainThread$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Runner $runner;
        public /* synthetic */ Controller $this_callOnIntentStartedOnMainThread;
        public /* synthetic */ boolean $willAnimate;
        public /* synthetic */ ActivityTransitionAnimator this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ActivityTransitionAnimator activityTransitionAnimator = this.this$0;
            Controller controller = this.$this_callOnIntentStartedOnMainThread;
            boolean z = this.$willAnimate;
            Runner runner = this.$runner;
            Companion companion = ActivityTransitionAnimator.Companion;
            activityTransitionAnimator.callOnIntentStartedOnMainThread(controller, z, runner);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.ActivityTransitionAnimator$createLongLivedRunner$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C11911 extends SuspendLambda implements Function1 {
        final /* synthetic */ ControllerFactory $controllerFactory;
        final /* synthetic */ boolean $forLaunch;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11911(ControllerFactory controllerFactory, boolean z, Continuation continuation) {
            super(1, continuation);
            this.$controllerFactory = controllerFactory;
            this.$forLaunch = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C11911(this.$controllerFactory, this.$forLaunch, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C11911) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ControllerFactory controllerFactory = this.$controllerFactory;
            boolean z = this.$forLaunch;
            this.label = 1;
            Object objCreateController = controllerFactory.createController(z, this);
            return objCreateController == coroutine_suspended ? coroutine_suspended : objCreateController;
        }
    }

    static {
        TransitionAnimator.Timings timings = new TransitionAnimator.Timings(500L, 0L, 150L, 150L, 183L);
        TIMINGS = timings;
        DIALOG_TIMINGS = timings.copy(500L, 0L, 200L, 200L, 183L);
        INTERPOLATORS = new TransitionAnimator.Interpolators(Interpolators.EMPHASIZED, Interpolators.EMPHASIZED_COMPLEMENT, Interpolators.LINEAR_OUT_SLOW_IN, new PathInterpolator(0.0f, 0.0f, 0.6f, 1.0f));
        TIMINGS_SEEDLING = new TransitionAnimator.Timings(480L, 0L, 0L, 0L, 0L);
        TIMINGS_SEEDLING_CARD = new TransitionAnimator.Timings(380L, 0L, 150L, 200L, 180L);
        DEBUG_TRANSITION_ANIMATION = Build.IS_DEBUGGABLE;
        timings.getTotalDuration();
        NAV_FADE_OUT_INTERPOLATOR = new PathInterpolator(0.2f, 0.0f, 1.0f, 1.0f);
    }

    @VisibleForTesting
    public ActivityTransitionAnimator(Executor executor, TransitionRegister transitionRegister, TransitionAnimator transitionAnimator, TransitionAnimator transitionAnimator2, boolean z, TransitionAnimator transitionAnimator3, TransitionAnimator transitionAnimator4, boolean z2) {
        this.mainExecutor = executor;
        this.transitionRegister = transitionRegister;
        this.transitionAnimator = transitionAnimator;
        this.dialogToAppAnimator = transitionAnimator2;
        this.disableWmTimeout = z;
        this.seedlingAnimator = transitionAnimator3;
        this.seedlingCardAnimator = transitionAnimator4;
        this.skipReparentTransaction = z2;
        if (this.oplusActivityTransitionAnimatorEx == null) {
            this.oplusActivityTransitionAnimatorEx = new OplusActivityTransitionAnimatorExImpl();
            OplusActivityTransitionAnimatorEx oplusActivityTransitionAnimatorEx = this.oplusActivityTransitionAnimatorEx;
            oplusActivityTransitionAnimatorEx.getClass();
            ((OplusActivityTransitionAnimatorExImpl) oplusActivityTransitionAnimatorEx).setBase(this);
        }
        this.oplusActivityTransitionAnimatorEx = this.oplusActivityTransitionAnimatorEx;
        this.listeners = new LinkedHashSet<>();
        this.listenersLock = new ReentrantLock();
        ActivityTransitionAnimator$lifecycleListener$1 activityTransitionAnimator$lifecycleListener$1 = new ActivityTransitionAnimator$lifecycleListener$1();
        activityTransitionAnimator$lifecycleListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.lifecycleListener = activityTransitionAnimator$lifecycleListener$1;
        this.longLivedTransitions = new HashMap<>();
    }

    public static final void access$clearPendingTimeoutRunner(ActivityTransitionAnimator activityTransitionAnimator, Runner runner) {
        WeakReference<Runner> weakReference = activityTransitionAnimator.pendingTimeoutRunner;
        if ((weakReference != null ? weakReference.get() : null) == runner) {
            activityTransitionAnimator.pendingTimeoutRunner = null;
        }
    }

    public static final void access$registerPendingTimeoutRunner(ActivityTransitionAnimator activityTransitionAnimator, Runner runner) {
        activityTransitionAnimator.getClass();
        activityTransitionAnimator.pendingTimeoutRunner = new WeakReference<>(runner);
    }

    public static /* synthetic */ void startIntentWithAnimation$default(ActivityTransitionAnimator activityTransitionAnimator, Controller controller, CoroutineScope coroutineScope, boolean z, boolean z2, boolean z3, Function1 function1, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        activityTransitionAnimator.startIntentWithAnimation(controller, coroutineScope, z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3, false, function1);
    }

    public static /* synthetic */ void startPendingIntentWithAnimation$default(ActivityTransitionAnimator activityTransitionAnimator, Controller controller, CoroutineScope coroutineScope, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        activityTransitionAnimator.startPendingIntentWithAnimation(controller, coroutineScope, z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3, false, null);
    }

    public final void addListener(Listener listener) {
        ReentrantLock reentrantLock = this.listenersLock;
        reentrantLock.lock();
        try {
            this.listeners.add(listener);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void callOnIntentStartedOnMainThread(Controller controller, boolean z, Runner runner) {
        LegacyAnimationDelegate delegate;
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            Executor executor = this.mainExecutor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$this_callOnIntentStartedOnMainThread = controller;
            anonymousClass1.$willAnimate = z;
            anonymousClass1.$runner = runner;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass1);
            return;
        }
        if (DEBUG_TRANSITION_ANIMATION) {
            Log.d("ActivityTransitionAnimator", "Calling controller.onIntentStarted(willAnimate=" + z + ") [controller=" + controller + "]");
        }
        boolean z2 = false;
        if (runner != null && (delegate = runner.getDelegate()) != null && delegate.isAnimationCancelled()) {
            z2 = true;
        }
        controller.onIntentStarted((!z2) & z);
    }

    public final void cancelPendingTimeoutsForTakeover(String str) {
        WeakReference<Runner> weakReference = this.pendingTimeoutRunner;
        Runner runner = weakReference != null ? weakReference.get() : null;
        this.pendingTimeoutRunner = null;
        if (runner == null) {
            return;
        }
        ActivityTransitionAnimator$Runner$dispose$1 activityTransitionAnimator$Runner$dispose$1 = new ActivityTransitionAnimator$Runner$dispose$1(1);
        activityTransitionAnimator$Runner$dispose$1.this$0 = runner;
        VarHandle.storeStoreFence();
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            activityTransitionAnimator$Runner$dispose$1.run();
        } else {
            this.mainExecutor.execute(activityTransitionAnimator$Runner$dispose$1);
        }
    }

    @Deprecated
    @VisibleForTesting
    public final Runner createEphemeralRunner(Controller controller, boolean z) {
        TransitionAnimator transitionAnimator;
        TransitionAnimator transitionAnimator2;
        TransitionAnimator transitionAnimator3;
        TransitionAnimator.Timings customTimings = controller.getCustomTimings();
        TransitionAnimator.Interpolators customInterpolators = controller.getCustomInterpolators();
        if (customInterpolators == null) {
            customInterpolators = INTERPOLATORS;
        }
        TransitionAnimator.Interpolators interpolators = customInterpolators;
        if (!controller.isDialogLaunch()) {
            if (customTimings != null) {
                transitionAnimator2 = new TransitionAnimator(this.mainExecutor, customTimings, interpolators, null, null, null, 56);
            } else {
                if (controller.getCustomSpringTimings() != null) {
                    transitionAnimator3 = new TransitionAnimator(this.mainExecutor, TIMINGS, interpolators, controller.getCustomSpringTimings(), interpolators, null, 32);
                    Callback callback = this.callback;
                    callback.getClass();
                    return new Runner(this, controller, callback, transitionAnimator3, this.lifecycleListener);
                }
                if (controller.isSeedlingAnimator()) {
                    transitionAnimator = this.seedlingAnimator;
                } else if (controller.isSeedlingCardAnimator()) {
                    transitionAnimator = this.seedlingCardAnimator;
                } else if (Intrinsics.areEqual(controller.isFlingToZoomAnimator(), Boolean.TRUE)) {
                    OplusActivityTransitionAnimatorEx oplusActivityTransitionAnimatorEx = this.oplusActivityTransitionAnimatorEx;
                    Executor executor = this.mainExecutor;
                    OplusActivityTransitionAnimatorExImpl oplusActivityTransitionAnimatorExImpl = (OplusActivityTransitionAnimatorExImpl) oplusActivityTransitionAnimatorEx;
                    TransitionAnimator.Timings timingsToZoom = oplusActivityTransitionAnimatorExImpl.getTimingsToZoom();
                    TransitionAnimator.Interpolators couiInterpolators = controller.getCouiInterpolators();
                    if (couiInterpolators == null) {
                        couiInterpolators = INTERPOLATORS;
                    }
                    transitionAnimator2 = new TransitionAnimator(executor, timingsToZoom, couiInterpolators, null, null, oplusActivityTransitionAnimatorExImpl.getTimingsZoom(), 24);
                } else {
                    transitionAnimator = this.transitionAnimator;
                }
            }
            transitionAnimator3 = transitionAnimator2;
            Callback callback2 = this.callback;
            callback2.getClass();
            return new Runner(this, controller, callback2, transitionAnimator3, this.lifecycleListener);
        }
        transitionAnimator = this.dialogToAppAnimator;
        transitionAnimator3 = transitionAnimator;
        Callback callback22 = this.callback;
        callback22.getClass();
        return new Runner(this, controller, callback22, transitionAnimator3, this.lifecycleListener);
    }

    @VisibleForTesting
    public final Runner createLongLivedRunner(ControllerFactory controllerFactory, CoroutineScope coroutineScope, boolean z) {
        Callback callback = this.callback;
        callback.getClass();
        return new Runner(this, coroutineScope, callback, this.transitionAnimator, this.lifecycleListener, new C11911(controllerFactory, z, null));
    }

    public final IRemoteTransition createOriginTransition(Controller controller, CoroutineScope coroutineScope, boolean z, boolean z2, RemoteTransitionHelper remoteTransitionHelper) {
        Companion.getClass();
        throw new IllegalStateException("Attempted to use the new APIs, but the animationLibraryShellMigration flag is disabled");
    }

    public final Callback getCallback() {
        return this.callback;
    }

    public final void registerLongLivedTransitions(TransitionCookie transitionCookie, ControllerFactory controllerFactory, CoroutineScope coroutineScope) {
        if (!Intrinsics.areEqual(transitionCookie, controllerFactory.getCookie())) {
            JobSupport$$ExternalSyntheticBUOutline0.m("Cookie (", transitionCookie, ") does not match the factory's cookie (", controllerFactory.getCookie());
            return;
        }
        if (controllerFactory.getComponent() == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("A component must be defined in order to use long-lived animations");
            return;
        }
        unregister(transitionCookie);
        this.longLivedTransitions.put(transitionCookie, new Pair<>(registerTransition(controllerFactory, coroutineScope, true, true, false, transitionCookie + "_launchTransition", null), registerTransition(controllerFactory, coroutineScope, true, false, false, transitionCookie + "_returnTransition", null)));
    }

    public final RemoteTransition registerTransition(ControllerFactory controllerFactory, CoroutineScope coroutineScope, boolean z, boolean z2, boolean z3, String str, ActivityTransitionAnimator$$ExternalSyntheticLambda1 activityTransitionAnimator$$ExternalSyntheticLambda1) {
        TransitionCookie cookie = controllerFactory.getCookie();
        ComponentName component = controllerFactory.getComponent();
        int[] iArr = {1, 3};
        int[] iArr2 = {2, 4};
        TransitionFilter transitionFilter = new TransitionFilter();
        if (!z) {
            if (!z2) {
                iArr = iArr2;
            }
            transitionFilter.mTypeSet = iArr;
            TransitionFilter.Requirement requirement = new TransitionFilter.Requirement();
            requirement.mLaunchCookie = cookie;
            requirement.mModes = iArr;
            transitionFilter.mRequirements = new TransitionFilter.Requirement[]{requirement};
        } else if (z2) {
            TransitionFilter.Requirement requirement2 = new TransitionFilter.Requirement();
            requirement2.mActivityType = 1;
            requirement2.mLaunchCookie = cookie;
            requirement2.mModes = iArr;
            requirement2.mTopActivity = component;
            transitionFilter.mRequirements = new TransitionFilter.Requirement[]{requirement2};
        } else {
            TransitionFilter.Requirement requirement3 = new TransitionFilter.Requirement();
            requirement3.mActivityType = 1;
            requirement3.mModes = iArr2;
            requirement3.mTopActivity = component;
            TransitionFilter.Requirement requirement4 = new TransitionFilter.Requirement();
            requirement4.mActivityType = 2;
            requirement4.mModes = iArr;
            transitionFilter.mRequirements = new TransitionFilter.Requirement[]{requirement3, requirement4};
        }
        ActivityTransitionAnimator$registerTransition$remoteTransition$1 activityTransitionAnimator$registerTransition$remoteTransition$1 = new ActivityTransitionAnimator$registerTransition$remoteTransition$1(controllerFactory, z2, null);
        DefaultTransitionHelper defaultTransitionHelper = new DefaultTransitionHelper();
        TransitionAnimator transitionAnimator = z3 ? this.dialogToAppAnimator : this.transitionAnimator;
        Callback callback = this.callback;
        if (callback == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("ActivityTransitionAnimator.callback must be set before using this animator");
            return null;
        }
        RemoteTransition filter = new RemoteTransition(new OriginTransition(activityTransitionAnimator$registerTransition$remoteTransition$1, coroutineScope, callback, transitionAnimator, this.lifecycleListener, activityTransitionAnimator$$ExternalSyntheticLambda1, defaultTransitionHelper, this.mainExecutor, z, this.disableWmTimeout, this.skipReparentTransaction), str).setFilter(transitionFilter);
        this.transitionRegister.register$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(filter, z);
        return filter;
    }

    public final void removeListener(Listener listener) {
        ReentrantLock reentrantLock = this.listenersLock;
        reentrantLock.lock();
        try {
            this.listeners.remove(listener);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void setCallback(Callback callback) {
        this.callback = callback;
    }

    /* JADX WARN: Type inference failed for: r8v6, types: [T, com.android.systemui.animation.ActivityTransitionAnimator$Runner$startAnimation$1] */
    @Deprecated
    public final void startIntentWithAnimation(final Controller controller, boolean z, String str, boolean z2, boolean z3, Function1 function1) {
        RemoteAnimationAdapter remoteAnimationAdapter;
        if (controller != null && !controller.isValid()) {
            Log.i("ActivityTransitionAnimator", "do not start intent by inValid Controller");
            return;
        }
        Callback callback = this.callback;
        if (callback == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("ActivityTransitionAnimator.callback must be set before using this animator");
            return;
        }
        boolean z4 = callback.isOnKeyguard() && !z2;
        if (function1 == null) {
            Path$$ExternalSyntheticBUOutline0.m("Either intentStarter or intentStarterLegacy must be defined");
            return;
        }
        if (controller == null || !z) {
            Log.i("ActivityTransitionAnimator", "Starting intent with no animation");
            function1.invoke(null);
            if (controller != null) {
                callOnIntentStartedOnMainThread(controller, false, null);
            }
            if (z4) {
                callback.hideKeyguardWithAnimation((IRemoteAnimationRunner) null);
                return;
            }
            return;
        }
        Runner runnerCreateEphemeralRunner = createEphemeralRunner(controller, false);
        LegacyAnimationDelegate delegate = runnerCreateEphemeralRunner.getDelegate();
        if (delegate != null) {
            delegate.setNotificationClickFlag(z3);
        }
        if (z4) {
            remoteAnimationAdapter = null;
        } else {
            TransitionAnimator.Timings timings = TIMINGS;
            remoteAnimationAdapter = new RemoteAnimationAdapter(runnerCreateEphemeralRunner, timings.getTotalDuration(), timings.getTotalDuration() - 150);
        }
        if (str != null && remoteAnimationAdapter != null) {
            try {
                ActivityTaskManager.getService().registerRemoteAnimationForNextActivityStart(str, remoteAnimationAdapter, (IBinder) null);
            } catch (RemoteException e) {
                Log.w("ActivityTransitionAnimator", "Unable to register the remote animation", e);
            }
        }
        int i = 2;
        if (remoteAnimationAdapter != null && controller.getTransitionCookie() != null) {
            TransitionRegister transitionRegister = this.transitionRegister;
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Runner runnerCreateEphemeralRunner2 = createEphemeralRunner(new DelegateTransitionAnimatorController(controller) { // from class: com.android.systemui.animation.ActivityTransitionAnimator$registerEphemeralReturnAnimation$returnRunner$1
                @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.TransitionAnimator.Controller
                public final boolean isLaunching() {
                    return false;
                }

                @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
                public final void onDispose() {
                    super.onDispose();
                    Runnable runnable = (Runnable) ref$ObjectRef.element;
                    if (runnable != null) {
                        runnable.run();
                    }
                }

                @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
                public final void onTransitionAnimationCancelled(Boolean bool) {
                    super.onTransitionAnimationCancelled(bool);
                    onDispose();
                }

                @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.TransitionAnimator.Controller
                public final void onTransitionAnimationEnd(boolean z5) {
                    super.onTransitionAnimationEnd(z5);
                    onDispose();
                }
            }, false);
            TransitionFilter transitionFilter = new TransitionFilter();
            transitionFilter.mTypeSet = new int[]{2, 4};
            TransitionFilter.Requirement requirement = new TransitionFilter.Requirement();
            requirement.mLaunchCookie = controller.getTransitionCookie();
            requirement.mModes = new int[]{2, 4};
            transitionFilter.mRequirements = new TransitionFilter.Requirement[]{requirement};
            RemoteTransition filter = new RemoteTransition(RemoteAnimationRunnerCompat.wrap(runnerCreateEphemeralRunner2), controller.getTransitionCookie() + "_returnTransition").setFilter(transitionFilter);
            if (transitionRegister != null) {
                transitionRegister.register$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(filter, false);
            }
            ?? activityTransitionAnimator$Runner$startAnimation$1 = new ActivityTransitionAnimator$Runner$startAnimation$1(i);
            activityTransitionAnimator$Runner$startAnimation$1.$performAnimation = transitionRegister;
            activityTransitionAnimator$Runner$startAnimation$1.$delegate = filter;
            VarHandle.storeStoreFence();
            ref$ObjectRef.element = activityTransitionAnimator$Runner$startAnimation$1;
        }
        int iIntValue = ((Number) function1.invoke(remoteAnimationAdapter)).intValue();
        boolean z5 = iIntValue == 2 || iIntValue == 0 || (iIntValue == 3 && z4);
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("launchResult=", iIntValue, " willAnimate=", " hideKeyguardWithAnimation=", z5);
        sbM.append(z4);
        Log.i("ActivityTransitionAnimator", sbM.toString());
        callOnIntentStartedOnMainThread(controller, z5, runnerCreateEphemeralRunner);
        if (!z5) {
            NotificationJankUtils.latencyClickSceneJudgeEnd(controller.getTransitionContainer().getContext());
            runnerCreateEphemeralRunner.dispose();
            return;
        }
        ((OplusActivityTransitionAnimatorExImpl) this.oplusActivityTransitionAnimatorEx).onAnimationStartForZoomWithOutWindowReadyRunner(controller.getTransitionContainer().getContext(), runnerCreateEphemeralRunner.getDelegate(), controller);
        runnerCreateEphemeralRunner.postTimeouts();
        if (z4) {
            callback.hideKeyguardWithAnimation((IRemoteAnimationRunner) runnerCreateEphemeralRunner);
        }
    }

    public final void startPendingIntentWithAnimation(Controller controller, boolean z, String str, boolean z2, boolean z3, LegacyPendingIntentStarter legacyPendingIntentStarter) {
        ActivityTransitionAnimator$$ExternalSyntheticLambda0 activityTransitionAnimator$$ExternalSyntheticLambda0 = new ActivityTransitionAnimator$$ExternalSyntheticLambda0();
        activityTransitionAnimator$$ExternalSyntheticLambda0.f$0 = legacyPendingIntentStarter;
        VarHandle.storeStoreFence();
        startIntentWithAnimation(controller, z, str, z2, z3, activityTransitionAnimator$$ExternalSyntheticLambda0);
    }

    public final void unregister(TransitionCookie transitionCookie) {
        Pair<RemoteTransition, RemoteTransition> pair = this.longLivedTransitions.get(transitionCookie);
        if (pair == null) {
            return;
        }
        this.transitionRegister.unregister$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(pair.getFirst());
        this.transitionRegister.unregister$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(pair.getSecond());
        this.longLivedTransitions.remove(transitionCookie);
    }

    public final void unregisterLongLivedTransitions(TransitionCookie transitionCookie) {
        unregister(transitionCookie);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Callback {
        int getBackgroundColor(TaskInfo taskInfo);

        default void hideKeyguardWithAnimation(IRemoteTransition iRemoteTransition) {
            throw new UnsupportedOperationException();
        }

        boolean isOnKeyguard();

        boolean isTransitionInterrupt();

        @Deprecated
        default void hideKeyguardWithAnimation(IRemoteAnimationRunner iRemoteAnimationRunner) {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Controller extends TransitionAnimator.Controller {
        public static final Companion Companion = Companion.$$INSTANCE;

        static Controller fromView(View view, Integer num, TransitionCookie transitionCookie, ComponentName componentName, Integer num2, boolean z) {
            return Companion.fromView(view, num, transitionCookie, componentName, num2, z);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        /* synthetic */ TransitionAnimator.State createAnimatorState();

        default boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
            return false;
        }

        default void forceSetShadeSurfaceAlpha(float f) {
        }

        default ComponentName getComponent() {
            return null;
        }

        default TransitionAnimator.Interpolators getCouiInterpolators() {
            return null;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        /* bridge */ /* synthetic */ default float[] getCouiSpringConfig() {
            return super.getCouiSpringConfig();
        }

        default TransitionAnimator.Interpolators getCustomInterpolators() {
            return null;
        }

        default TransitionAnimator.SpringParams getCustomSpringParams() {
            return null;
        }

        default TransitionAnimator.SpringTimings getCustomSpringTimings() {
            return null;
        }

        default TransitionAnimator.Timings getCustomTimings() {
            return null;
        }

        default boolean getForceDrawHole() {
            return false;
        }

        default boolean getForceUseWindowCorner() {
            return false;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        /* bridge */ /* synthetic */ default boolean getManagesLaunchWindowLayerLocally() {
            return super.getManagesLaunchWindowLayerLocally();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        /* bridge */ /* synthetic */ default View getOpeningWindowSyncView() {
            return super.getOpeningWindowSyncView();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        /* bridge */ /* synthetic */ default SurfaceControl getShadeSurfaceControl() {
            return super.getShadeSurfaceControl();
        }

        default boolean getSkipAppWindowFadeIn() {
            return false;
        }

        default PointF getStartVelocity() {
            return null;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        /* synthetic */ ViewGroup getTransitionContainer();

        default TransitionCookie getTransitionCookie() {
            return null;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        /* bridge */ /* synthetic */ default WindowAnimationState getWindowAnimatorState() {
            return super.getWindowAnimatorState();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        /* bridge */ /* synthetic */ default boolean getWindowFadeInAfterDrawable() {
            return super.getWindowFadeInAfterDrawable();
        }

        default Bundle getZoomBundle() {
            return null;
        }

        default boolean isBelowAnimatingWindow() {
            return false;
        }

        default boolean isCanceledReplaceByEnded() {
            return false;
        }

        default boolean isDelayFinishCallbackCall() {
            return false;
        }

        default boolean isDialogLaunch() {
            return false;
        }

        default Boolean isFlingToZoomAnimator() {
            return Boolean.FALSE;
        }

        default boolean isNotificationAnimator() {
            return false;
        }

        default boolean isSeedlingAnimator() {
            return false;
        }

        default boolean isSeedlingCardAnimator() {
            return false;
        }

        default boolean isValid() {
            return true;
        }

        default SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
            return null;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        /* bridge */ /* synthetic */ default boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
            return super.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
        }

        default void onDispose() {
        }

        default void onIntentStarted(boolean z) {
        }

        default void onTransitionAnimationCancelled(Boolean bool) {
        }

        default void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        /* bridge */ /* synthetic */ default void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
            super.onTransitionAnimationProgress(state, f, f2);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        /* bridge */ /* synthetic */ default void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
            super.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
        }

        default void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
        }

        default void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
        }

        default void onTransitionAnimationTakeover() {
            onTransitionAnimationCancelled(null);
        }

        default void setFlingToZoomAnimator(Boolean bool) {
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        /* synthetic */ void setTransitionContainer(ViewGroup viewGroup);

        static Controller fromView(View view, Integer num) {
            return Companion.fromView(view, num);
        }

        static Controller fromView(View view, Integer num, TransitionCookie transitionCookie) {
            return Companion.fromView(view, num, transitionCookie);
        }

        static Controller fromView(View view, Integer num, TransitionCookie transitionCookie, ComponentName componentName) {
            return Companion.fromView(view, num, transitionCookie, componentName);
        }

        static Controller fromView(View view, Integer num, TransitionCookie transitionCookie, ComponentName componentName, Integer num2) {
            return Companion.fromView(view, num, transitionCookie, componentName, num2);
        }

        static Controller fromView(View view) {
            return Companion.fromView(view);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes3.dex */
        public final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();

            public static /* synthetic */ Controller fromView$default(Companion companion, View view, Integer num, TransitionCookie transitionCookie, ComponentName componentName, Integer num2, int i) {
                if ((i & 2) != 0) {
                    num = null;
                }
                if ((i & 4) != 0) {
                    transitionCookie = null;
                }
                if ((i & 8) != 0) {
                    componentName = null;
                }
                if ((i & 16) != 0) {
                    num2 = null;
                }
                return companion.fromView(view, num, transitionCookie, componentName, num2, true);
            }

            public final Controller fromView(View view, Integer num, TransitionCookie transitionCookie, ComponentName componentName, Integer num2, boolean z) {
                if (!(view instanceof LaunchableView)) {
                    Log.d("ActivityTransitionAnimator", "fromView: Skipping animation as view " + view + " is not a LaunchableView");
                    return null;
                }
                if (view.getParent() instanceof ViewGroup) {
                    return new GhostedViewTransitionAnimatorController(view, num, transitionCookie, componentName, num2, z, (InteractionJankMonitor) null, (Float) null, false, (Float) null, 1984);
                }
                Log.e("ActivityTransitionAnimator", "Skipping animation as view " + view + " is not attached to a ViewGroup", new Exception());
                return null;
            }

            public final Controller fromView(View view, Integer num) {
                return fromView$default(this, view, num, null, null, null, 60);
            }

            public final Controller fromView(View view, Integer num, TransitionCookie transitionCookie) {
                return fromView$default(this, view, num, transitionCookie, null, null, 56);
            }

            public final Controller fromView(View view, Integer num, TransitionCookie transitionCookie, ComponentName componentName) {
                return fromView$default(this, view, num, transitionCookie, componentName, null, 48);
            }

            public final Controller fromView(View view, Integer num, TransitionCookie transitionCookie, ComponentName componentName, Integer num2) {
                return fromView$default(this, view, num, transitionCookie, componentName, num2, 32);
            }

            public final Controller fromView(View view) {
                return fromView$default(this, view, null, null, null, null, 62);
            }
        }
    }

    public final void startPendingIntentWithAnimation(Controller controller, CoroutineScope coroutineScope, PendingIntentStarter pendingIntentStarter) {
        startPendingIntentWithAnimation$default(this, controller, coroutineScope, false, false, false, 60);
    }

    public final void startPendingIntentWithAnimation(Controller controller, CoroutineScope coroutineScope, boolean z, PendingIntentStarter pendingIntentStarter) {
        startPendingIntentWithAnimation$default(this, controller, coroutineScope, z, false, false, 56);
    }

    public final void startPendingIntentWithAnimation(Controller controller, CoroutineScope coroutineScope, boolean z, boolean z2, PendingIntentStarter pendingIntentStarter) {
        startPendingIntentWithAnimation$default(this, controller, coroutineScope, z, z2, false, 48);
    }

    public final void startPendingIntentWithAnimation(Controller controller, CoroutineScope coroutineScope, boolean z, boolean z2, boolean z3, PendingIntentStarter pendingIntentStarter) {
        startPendingIntentWithAnimation$default(this, controller, coroutineScope, z, z2, z3, 32);
    }

    public final void startPendingIntentWithAnimation(Controller controller, boolean z, LegacyPendingIntentStarter legacyPendingIntentStarter) {
        startPendingIntentWithAnimation$default(this, controller, z, (String) null, false, legacyPendingIntentStarter, 28);
    }

    public final void startPendingIntentWithAnimation(Controller controller, boolean z, String str, LegacyPendingIntentStarter legacyPendingIntentStarter) {
        startPendingIntentWithAnimation$default(this, controller, z, str, false, legacyPendingIntentStarter, 24);
    }

    public final void startPendingIntentWithAnimation(Controller controller, boolean z, String str, boolean z2, LegacyPendingIntentStarter legacyPendingIntentStarter) {
        startPendingIntentWithAnimation$default(this, controller, z, str, z2, legacyPendingIntentStarter, 16);
    }

    public final void startPendingIntentWithAnimation(Controller controller, CoroutineScope coroutineScope, boolean z, boolean z2, boolean z3, boolean z4, PendingIntentStarter pendingIntentStarter) {
        Companion.getClass();
        throw new IllegalStateException("Attempted to use the new APIs, but the animationLibraryShellMigration flag is disabled");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes3.dex */
    public final class Runner extends IRemoteAnimationRunner.Stub {
        private final Callback callback;
        private Controller controller;
        private final Function1 controllerFactory;
        private LegacyAnimationDelegate delegate;
        private final Listener listener;
        private final CoroutineScope scope;
        private final TransitionAnimator transitionAnimator;

        private Runner(Controller controller, Function1 function1, CoroutineScope coroutineScope, Callback callback, TransitionAnimator transitionAnimator, Listener listener) {
            this.controller = controller;
            this.controllerFactory = function1;
            this.scope = coroutineScope;
            this.callback = callback;
            this.transitionAnimator = transitionAnimator;
            this.listener = listener;
            this.delegate = null;
            if (controller != null) {
                createDelegate(controller);
            }
        }

        private final void createDelegate(Controller controller) {
            ViewGroup transitionContainer = controller.getTransitionContainer();
            if (transitionContainer == null || transitionContainer.getContext() == null) {
                Log.w("ActivityTransitionAnimator", "Skipping animation: transitionContainer is null or detached");
                return;
            }
            Executor executor = ActivityTransitionAnimator.this.mainExecutor;
            Callback callback = this.callback;
            DelegatingAnimationCompletionListener delegatingAnimationCompletionListener = new DelegatingAnimationCompletionListener(this.listener, new ActivityTransitionAnimator$Runner$createDelegate$1(0, this, Runner.class, "dispose", "dispose()V", 0));
            TransitionAnimator transitionAnimator = this.transitionAnimator;
            ActivityTransitionAnimator activityTransitionAnimator = ActivityTransitionAnimator.this;
            this.delegate = new LegacyAnimationDelegate(executor, controller, callback, delegatingAnimationCompletionListener, transitionAnimator, activityTransitionAnimator.disableWmTimeout, activityTransitionAnimator.skipReparentTransaction, activityTransitionAnimator.oplusActivityTransitionAnimatorEx);
        }

        @VisibleForTesting
        public static /* synthetic */ void getDelegate$annotations() {
        }

        private final void initAndRun(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback, Function1 function1) {
            Controller controller = this.controller;
            Function1 function12 = this.controllerFactory;
            if (controller != null) {
                maybeSetUp(controller);
                if (startAnimation(function1) || iRemoteAnimationFinishedCallback == null) {
                    return;
                }
                iRemoteAnimationFinishedCallback.onAnimationFinished();
                return;
            }
            if (function12 == null) {
                if (iRemoteAnimationFinishedCallback != null) {
                    iRemoteAnimationFinishedCallback.onAnimationFinished();
                }
            } else {
                CoroutineScope coroutineScope = this.scope;
                if (coroutineScope != null) {
                    BuildersKt.launch$default(coroutineScope, null, null, new ActivityTransitionAnimator$Runner$initAndRun$1(iRemoteAnimationFinishedCallback, this, function12, function1, null), 3);
                }
            }
        }

        private final void maybeSetUp(Controller controller) {
            if (this.delegate != null) {
                return;
            }
            createDelegate(controller);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onAnimationStart$lambda$1(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback, int i, ActivityTransitionAnimator activityTransitionAnimator, Runner runner, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, LegacyAnimationDelegate legacyAnimationDelegate) {
            Log.i("ActivityTransitionAnimator", "onAnimationStart begin finishedCallback=" + iRemoteAnimationFinishedCallback + " transit=" + i);
            ActivityTransitionAnimator.access$clearPendingTimeoutRunner(activityTransitionAnimator, runner);
            legacyAnimationDelegate.onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object setUp(kotlin.jvm.functions.Function1 r5, kotlin.coroutines.Continuation r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.android.systemui.animation.ActivityTransitionAnimator$Runner$setUp$1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.animation.ActivityTransitionAnimator$Runner$setUp$1 r0 = (com.android.systemui.animation.ActivityTransitionAnimator$Runner$setUp$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.animation.ActivityTransitionAnimator$Runner$setUp$1 r0 = new com.android.systemui.animation.ActivityTransitionAnimator$Runner$setUp$1
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L34
                if (r2 != r3) goto L2d
                java.lang.Object r5 = r0.L$0
                kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                kotlin.ResultKt.throwOnFailure(r6)
                goto L46
            L2d:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                r4 = 0
                return r4
            L34:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$0 = r6
                r0.label = r3
                java.lang.Object r6 = r5.invoke(r0)
                if (r6 != r1) goto L46
                return r1
            L46:
                com.android.systemui.animation.ActivityTransitionAnimator$Controller r6 = (com.android.systemui.animation.ActivityTransitionAnimator.Controller) r6
                r4.createDelegate(r6)
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.ActivityTransitionAnimator.Runner.setUp(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean startAnimation(Function1 function1) {
            LegacyAnimationDelegate legacyAnimationDelegate = this.delegate;
            int i = 0;
            if (legacyAnimationDelegate == null) {
                Log.i("ActivityTransitionAnimator", "startAnimation called after completion");
                return false;
            }
            Executor executor = ActivityTransitionAnimator.this.mainExecutor;
            ActivityTransitionAnimator$Runner$startAnimation$1 activityTransitionAnimator$Runner$startAnimation$1 = new ActivityTransitionAnimator$Runner$startAnimation$1(i);
            activityTransitionAnimator$Runner$startAnimation$1.$performAnimation = function1;
            activityTransitionAnimator$Runner$startAnimation$1.$delegate = legacyAnimationDelegate;
            VarHandle.storeStoreFence();
            executor.execute(activityTransitionAnimator$Runner$startAnimation$1);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit takeOverAnimation$lambda$2(RemoteAnimationTarget[] remoteAnimationTargetArr, WindowAnimationState[] windowAnimationStateArr, SurfaceControl.Transaction transaction, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback, LegacyAnimationDelegate legacyAnimationDelegate) {
            legacyAnimationDelegate.takeOverAnimation$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(remoteAnimationTargetArr, windowAnimationStateArr, transaction, iRemoteAnimationFinishedCallback);
            return Unit.INSTANCE;
        }

        public final void cancelTimeoutsForTakeover() {
            ActivityTransitionAnimator.access$clearPendingTimeoutRunner(ActivityTransitionAnimator.this, this);
            LegacyAnimationDelegate legacyAnimationDelegate = this.delegate;
            if (legacyAnimationDelegate != null) {
                legacyAnimationDelegate.cancelTimeoutsForTakeover();
            }
        }

        public final void dispose() {
            ActivityTransitionAnimator.access$clearPendingTimeoutRunner(ActivityTransitionAnimator.this, this);
            Executor executor = ActivityTransitionAnimator.this.mainExecutor;
            ActivityTransitionAnimator$Runner$dispose$1 activityTransitionAnimator$Runner$dispose$1 = new ActivityTransitionAnimator$Runner$dispose$1(0);
            activityTransitionAnimator$Runner$dispose$1.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(activityTransitionAnimator$Runner$dispose$1);
        }

        public final LegacyAnimationDelegate getDelegate() {
            return this.delegate;
        }

        public void onAnimationCancelled() {
            LegacyAnimationDelegate legacyAnimationDelegate = this.delegate;
            if (legacyAnimationDelegate == null) {
                Log.wtf("ActivityTransitionAnimator", "onAnimationCancelled called after completion");
                return;
            }
            Executor executor = ActivityTransitionAnimator.this.mainExecutor;
            ActivityTransitionAnimator$Runner$onAnimationCancelled$1 activityTransitionAnimator$Runner$onAnimationCancelled$1 = new ActivityTransitionAnimator$Runner$onAnimationCancelled$1(0);
            activityTransitionAnimator$Runner$onAnimationCancelled$1.$delegate = legacyAnimationDelegate;
            VarHandle.storeStoreFence();
            executor.execute(activityTransitionAnimator$Runner$onAnimationCancelled$1);
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            ActivityTransitionAnimator activityTransitionAnimator = ActivityTransitionAnimator.this;
            ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda0 activityTransitionAnimator$Runner$$ExternalSyntheticLambda0 = new ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda0();
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda0.f$0 = iRemoteAnimationFinishedCallback;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda0.f$1 = i;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda0.f$2 = activityTransitionAnimator;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda0.f$3 = this;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda0.f$4 = remoteAnimationTargetArr;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda0.f$5 = remoteAnimationTargetArr2;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda0.f$6 = remoteAnimationTargetArr3;
            VarHandle.storeStoreFence();
            initAndRun(iRemoteAnimationFinishedCallback, activityTransitionAnimator$Runner$$ExternalSyntheticLambda0);
        }

        @VisibleForTesting
        public final void postTimeouts() {
            Controller controller = this.controller;
            if (controller != null) {
                maybeSetUp(controller);
            }
            LegacyAnimationDelegate legacyAnimationDelegate = this.delegate;
            if (legacyAnimationDelegate != null) {
                legacyAnimationDelegate.postTimeouts$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib();
            }
            ActivityTransitionAnimator.access$registerPendingTimeoutRunner(ActivityTransitionAnimator.this, this);
        }

        public final void setDelegate(LegacyAnimationDelegate legacyAnimationDelegate) {
            this.delegate = legacyAnimationDelegate;
        }

        @VisibleForTesting
        public final void takeOverAnimation(RemoteAnimationTarget[] remoteAnimationTargetArr, WindowAnimationState[] windowAnimationStateArr, SurfaceControl.Transaction transaction, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda1 activityTransitionAnimator$Runner$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda1(0);
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$0 = remoteAnimationTargetArr;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$1 = windowAnimationStateArr;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$2 = transaction;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$3 = iRemoteAnimationFinishedCallback;
            VarHandle.storeStoreFence();
            initAndRun(iRemoteAnimationFinishedCallback, activityTransitionAnimator$Runner$$ExternalSyntheticLambda1);
        }

        public /* synthetic */ Runner(ActivityTransitionAnimator activityTransitionAnimator, Controller controller, Function1 function1, CoroutineScope coroutineScope, Callback callback, TransitionAnimator transitionAnimator, Listener listener, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(controller, function1, (i & 4) != 0 ? null : coroutineScope, callback, transitionAnimator, listener);
        }

        public /* synthetic */ Runner(ActivityTransitionAnimator activityTransitionAnimator, Controller controller, Callback callback, TransitionAnimator transitionAnimator, Listener listener, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(activityTransitionAnimator, controller, callback, transitionAnimator, (i & 8) != 0 ? null : listener);
        }

        public Runner(ActivityTransitionAnimator activityTransitionAnimator, Controller controller, Callback callback, TransitionAnimator transitionAnimator, Listener listener) {
            this(activityTransitionAnimator, controller, null, null, callback, transitionAnimator, listener, 4, null);
        }

        public /* synthetic */ Runner(ActivityTransitionAnimator activityTransitionAnimator, CoroutineScope coroutineScope, Callback callback, TransitionAnimator transitionAnimator, Listener listener, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(activityTransitionAnimator, coroutineScope, callback, transitionAnimator, (i & 8) != 0 ? null : listener, function1);
        }

        public Runner(ActivityTransitionAnimator activityTransitionAnimator, CoroutineScope coroutineScope, Callback callback, TransitionAnimator transitionAnimator, Listener listener, Function1 function1) {
            this((Controller) null, function1, coroutineScope, callback, transitionAnimator, listener);
        }
    }

    public final void startPendingIntentWithAnimation(Controller controller, LegacyPendingIntentStarter legacyPendingIntentStarter) {
        startPendingIntentWithAnimation$default(this, controller, false, (String) null, false, legacyPendingIntentStarter, 30);
    }

    public static /* synthetic */ void startIntentWithAnimation$default(ActivityTransitionAnimator activityTransitionAnimator, Controller controller, boolean z, String str, boolean z2, Function1 function1, int i) {
        if ((i & 2) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            z2 = false;
        }
        activityTransitionAnimator.startIntentWithAnimation(controller, z3, str2, z2, false, function1);
    }

    public static /* synthetic */ void startPendingIntentWithAnimation$default(ActivityTransitionAnimator activityTransitionAnimator, Controller controller, boolean z, String str, boolean z2, LegacyPendingIntentStarter legacyPendingIntentStarter, int i) {
        if ((i & 2) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            z2 = false;
        }
        activityTransitionAnimator.startPendingIntentWithAnimation(controller, z3, str2, z2, false, legacyPendingIntentStarter);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class TransitionAnimationDelegate {
        private final Controller controller;
        private final AnimationDelegateInternal impl;
        private final Executor mainExecutor;

        public /* synthetic */ TransitionAnimationDelegate(Executor executor, Controller controller, Callback callback, Listener listener, TransitionAnimator transitionAnimator, boolean z, int i) {
            this(executor, controller, callback, (i & 8) != 0 ? null : listener, (i & 16) != 0 ? Companion.access$defaultTransitionAnimator(ActivityTransitionAnimator.Companion, executor) : transitionAnimator, (i & 32) != 0 ? false : z, false);
        }

        public final void onAnimationCancelled() {
            this.impl.onAnimationCancelled();
        }

        public final void onAnimationStart(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, Function1 function1) {
            AnimationDelegateInternal animationDelegateInternal = this.impl;
            ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0 activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0 = new ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0(1);
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0.f$0 = this;
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0.f$1 = transitionInfo;
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0.f$2 = transaction;
            VarHandle.storeStoreFence();
            AnimationDelegateInternal.onAnimationStart$default(animationDelegateInternal, activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0, transaction, function1, false, 8);
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x00fc  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.android.wm.shell.shared.compat.AnimatedSurface resolveAnimatedSurface(android.window.TransitionInfo r19, android.window.WindowAnimationState[] r20, android.view.SurfaceControl.Transaction r21) {
            /*
                Method dump skipped, instructions count: 346
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.ActivityTransitionAnimator.TransitionAnimationDelegate.resolveAnimatedSurface(android.window.TransitionInfo, android.window.WindowAnimationState[], android.view.SurfaceControl$Transaction):com.android.wm.shell.shared.compat.AnimatedSurface");
        }

        public final void takeOverAnimation(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, Function1 function1, WindowAnimationState[] windowAnimationStateArr) {
            AnimationDelegateInternal animationDelegateInternal = this.impl;
            ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1 activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1(2);
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$0 = this;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$2 = transitionInfo;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$1 = windowAnimationStateArr;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$3 = transaction;
            VarHandle.storeStoreFence();
            animationDelegateInternal.takeOverAnimation(activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1, transaction, function1);
        }

        public TransitionAnimationDelegate(Executor executor, Controller controller, Callback callback, Listener listener) {
            this(executor, controller, callback, listener, (TransitionAnimator) null, false, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public TransitionAnimationDelegate(Executor executor, Controller controller, Callback callback, Listener listener, TransitionAnimator transitionAnimator) {
            this(executor, controller, callback, listener, transitionAnimator, false, 96);
        }

        public TransitionAnimationDelegate(Executor executor, Controller controller, Callback callback, Listener listener, TransitionAnimator transitionAnimator, boolean z) {
            this(executor, controller, callback, listener, transitionAnimator, z, 64);
        }

        public TransitionAnimationDelegate(Executor executor, Controller controller, Callback callback, Listener listener, TransitionAnimator transitionAnimator, boolean z, boolean z2) {
            this.mainExecutor = executor;
            this.controller = controller;
            this.impl = new AnimationDelegateInternal(executor, controller, callback, listener, transitionAnimator, z, z2, 128);
        }

        public TransitionAnimationDelegate(Executor executor, Controller controller, Callback callback) {
            this(executor, controller, callback, (Listener) null, (TransitionAnimator) null, false, 120);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class LegacyAnimationDelegate implements RemoteAnimationDelegate {
        private final Controller controller;
        private final AnimationDelegateInternal impl;
        private final Executor mainExecutor;
        private final OplusActivityTransitionAnimatorEx oplusActivityTransitionAnimatorEx;

        public /* synthetic */ LegacyAnimationDelegate(Executor executor, Controller controller, Callback callback, Listener listener, TransitionAnimator transitionAnimator, boolean z, boolean z2, int i) {
            this(executor, controller, callback, (i & 8) != 0 ? null : listener, (i & 16) != 0 ? Companion.access$defaultTransitionAnimator(ActivityTransitionAnimator.Companion, executor) : transitionAnimator, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2, (OplusActivityTransitionAnimatorEx) null);
        }

        public final void cancelTimeoutsForTakeover() {
            this.impl.cancelTimeoutsForTakeover();
        }

        public final boolean getNotificationClickFlag() {
            return this.impl.getNotificationClickFlag();
        }

        public final boolean isAnimationCancelled() {
            return this.impl.isAnimationCancelled();
        }

        public final void onAnimationCancelled() {
            this.impl.onAnimationCancelled();
        }

        @Override // com.android.systemui.animation.RemoteAnimationDelegate
        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback, boolean z) {
            AnimationDelegateInternal animationDelegateInternal = this.impl;
            ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2 activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2 = new ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2(0);
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2.f$0 = this;
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2.f$1 = remoteAnimationTargetArr;
            VarHandle.storeStoreFence();
            ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1 activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1(1);
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1.f$0 = iRemoteAnimationFinishedCallback;
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1.f$1 = this;
            VarHandle.storeStoreFence();
            AnimationDelegateInternal.onAnimationStart$default(animationDelegateInternal, activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2, null, activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1, z, 2);
        }

        public final void onAnimationStartForZoomWithOutWindowReadyDelegate$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib() {
            this.impl.onAnimationStartForZoomWithOutWindowReadyDelegate();
        }

        public final void postTimeouts$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib() {
            this.impl.postTimeouts();
        }

        public final AnimatedSurface resolveAnimatedSurface(RemoteAnimationTarget[] remoteAnimationTargetArr, WindowAnimationState[] windowAnimationStateArr) {
            RemoteAnimationTargetExtImpl ext;
            OplusActivityTransitionAnimatorEx oplusActivityTransitionAnimatorEx;
            WindowAnimationState windowAnimationState;
            ActivityManager.RunningTaskInfo runningTaskInfo;
            ArrayList arrayList;
            if (remoteAnimationTargetArr != null) {
                boolean z = !this.controller.isLaunching();
                if (windowAnimationStateArr == null || windowAnimationStateArr.length != remoteAnimationTargetArr.length) {
                    windowAnimationStateArr = null;
                }
                RemoteAnimationTarget remoteAnimationTarget = null;
                WindowAnimationState windowAnimationState2 = null;
                for (IndexedValue indexedValue : ArraysKt___ArraysKt.withIndex(remoteAnimationTargetArr)) {
                    int i = indexedValue.index;
                    RemoteAnimationTarget remoteAnimationTarget2 = (RemoteAnimationTarget) indexedValue.value;
                    int i2 = remoteAnimationTarget2.mode;
                    if (i2 == z || (i2 == 2 && this.controller.isQsLaunchingAnimator())) {
                        ActivityManager.RunningTaskInfo runningTaskInfo2 = remoteAnimationTarget2.taskInfo;
                        if (runningTaskInfo2 != null && ((runningTaskInfo2.getWindowingMode() == 100 && !Intrinsics.areEqual(this.controller.isFlingToZoomAnimator(), Boolean.TRUE)) || remoteAnimationTarget2.taskInfo.getWindowingMode() == 2)) {
                            Log.d("ActivityTransitionAnimator", "ZoomWindow and pip window need not remote animation");
                        } else if (remoteAnimationTarget2.taskInfo != null && FlexibleWindowManager.getInstance().getFlexibleWindowState(remoteAnimationTarget2.taskInfo) == 1 && this.controller.isQsLaunchingAnimator()) {
                            Log.d("ActivityTransitionAnimator", "WINDOW_FREEFORM window need not remote animation in QsLaunchingAnimator");
                        } else {
                            if (this.controller.getTransitionCookie() != null && ((runningTaskInfo = remoteAnimationTarget2.taskInfo) == null || (arrayList = runningTaskInfo.launchCookies) == null || !arrayList.contains(this.controller.getTransitionCookie()))) {
                                if (this.controller.getComponent() != null) {
                                    ActivityManager.RunningTaskInfo runningTaskInfo3 = remoteAnimationTarget2.taskInfo;
                                    if (!Intrinsics.areEqual(runningTaskInfo3 != null ? runningTaskInfo3.topActivity : null, this.controller.getComponent())) {
                                    }
                                }
                            }
                            if (remoteAnimationTarget == null || (!remoteAnimationTarget2.hasAnimatingParent && remoteAnimationTarget.hasAnimatingParent)) {
                                if (windowAnimationStateArr != null) {
                                    windowAnimationState = windowAnimationStateArr[i];
                                    windowAnimationState2 = windowAnimationState;
                                    remoteAnimationTarget = remoteAnimationTarget2;
                                }
                                windowAnimationState2 = null;
                                remoteAnimationTarget = remoteAnimationTarget2;
                            } else {
                                Log.i("ActivityTransitionAnimator", "controller.isSpruceOpenAnimator " + this.controller.isSpruceOpenAnimator());
                                if (!this.controller.isSpruceOpenAnimator() || !remoteAnimationTarget.isTranslucent || remoteAnimationTarget2.isTranslucent || remoteAnimationTarget2.hasAnimatingParent) {
                                    OplusActivityTransitionAnimatorEx oplusActivityTransitionAnimatorEx2 = this.oplusActivityTransitionAnimatorEx;
                                    if (oplusActivityTransitionAnimatorEx2 != null) {
                                        if (((OplusActivityTransitionAnimatorExImpl) oplusActivityTransitionAnimatorEx2).isDesiredRemoteAnimationTarget(this.controller, remoteAnimationTarget)) {
                                        }
                                    }
                                    if (!remoteAnimationTarget2.hasAnimatingParent) {
                                        Rect rect = remoteAnimationTarget2.screenSpaceBounds;
                                        Rect rect2 = remoteAnimationTarget.screenSpaceBounds;
                                        if (rect.height() * rect.width() > rect2.height() * rect2.width()) {
                                            if (windowAnimationStateArr != null) {
                                                windowAnimationState = windowAnimationStateArr[i];
                                                windowAnimationState2 = windowAnimationState;
                                            }
                                            windowAnimationState2 = null;
                                        }
                                    }
                                } else {
                                    ExifInterface$$ExternalSyntheticOutline1.m("Prefer opaque spruce target over translucent one, from taskId=", remoteAnimationTarget.taskId, remoteAnimationTarget2.taskId, " to taskId=", "ActivityTransitionAnimator");
                                    if (windowAnimationStateArr != null) {
                                        windowAnimationState = windowAnimationStateArr[i];
                                        windowAnimationState2 = windowAnimationState;
                                    }
                                    windowAnimationState2 = null;
                                }
                                remoteAnimationTarget = remoteAnimationTarget2;
                            }
                        }
                    }
                }
                if (remoteAnimationTarget != null && (ext = RemoteAnimationTargetAddon.INSTANCE.getExt(remoteAnimationTarget)) != null && (oplusActivityTransitionAnimatorEx = this.oplusActivityTransitionAnimatorEx) != null) {
                    ((OplusActivityTransitionAnimatorExImpl) oplusActivityTransitionAnimatorEx).setOriginSurfaceControlRef(new WeakReference<>(ext.getTaskLeash()));
                }
                if (remoteAnimationTarget != null) {
                    return AnimatedSurfaceUtils.from(remoteAnimationTarget, windowAnimationState2);
                }
            }
            return null;
        }

        public final void setNotificationClickFlag(boolean z) {
            this.impl.setNotificationClickFlag(z);
        }

        public final void takeOverAnimation$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(RemoteAnimationTarget[] remoteAnimationTargetArr, WindowAnimationState[] windowAnimationStateArr, SurfaceControl.Transaction transaction, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            AnimationDelegateInternal animationDelegateInternal = this.impl;
            int i = 0;
            ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0 activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0 = new ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0(i);
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0.f$0 = this;
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0.f$1 = remoteAnimationTargetArr;
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0.f$2 = windowAnimationStateArr;
            VarHandle.storeStoreFence();
            ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1 activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1(i);
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1.f$0 = iRemoteAnimationFinishedCallback;
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1.f$1 = this;
            VarHandle.storeStoreFence();
            animationDelegateInternal.takeOverAnimation(activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0, transaction, activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1);
        }

        public LegacyAnimationDelegate(Executor executor, Controller controller, Callback callback, Listener listener) {
            this(executor, controller, callback, listener, (TransitionAnimator) null, false, false, 240);
        }

        public LegacyAnimationDelegate(Executor executor, Controller controller, Callback callback, Listener listener, TransitionAnimator transitionAnimator) {
            this(executor, controller, callback, listener, transitionAnimator, false, false, 224);
        }

        public LegacyAnimationDelegate(Executor executor, Controller controller, Callback callback, Listener listener, TransitionAnimator transitionAnimator, boolean z) {
            this(executor, controller, callback, listener, transitionAnimator, z, false, 192);
        }

        public LegacyAnimationDelegate(Executor executor, Controller controller, Callback callback, Listener listener, TransitionAnimator transitionAnimator, boolean z, boolean z2) {
            this(executor, controller, callback, listener, transitionAnimator, z, z2, 128);
        }

        public LegacyAnimationDelegate(Executor executor, Controller controller, Callback callback, Listener listener, TransitionAnimator transitionAnimator, boolean z, boolean z2, OplusActivityTransitionAnimatorEx oplusActivityTransitionAnimatorEx) {
            this.mainExecutor = executor;
            this.controller = controller;
            this.oplusActivityTransitionAnimatorEx = oplusActivityTransitionAnimatorEx;
            this.impl = new AnimationDelegateInternal(executor, controller, callback, listener, transitionAnimator, z, z2, oplusActivityTransitionAnimatorEx);
        }

        public LegacyAnimationDelegate(Executor executor, Controller controller, Callback callback) {
            this(executor, controller, callback, (Listener) null, (TransitionAnimator) null, false, false, 248);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes6.dex */
    public final class OriginTransition extends RemoteTransitionStub {
        private final Callback callback;
        private boolean cancelled;
        private final Function0 cleanUp;
        private Function1 createController;
        private TransitionAnimationDelegate delegate;
        private final boolean disableWmTimeout;
        private final boolean isLongLived;
        private final Listener listener;
        private final Executor mainExecutor;
        private Runnable onLongTimeout;
        private Runnable onTimeout;
        private final CoroutineScope scope;
        private final boolean skipReparentTransaction;
        private boolean timedOut;
        private final Handler timeoutHandler;
        private final TransitionAnimator transitionAnimator;
        private final RemoteTransitionHelper transitionHelper;

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
            	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
            	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
            	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
            */
        public /* synthetic */ OriginTransition(kotlin.jvm.functions.Function1 r15, kotlinx.coroutines.CoroutineScope r16, com.android.systemui.animation.ActivityTransitionAnimator.Callback r17, com.android.systemui.animation.TransitionAnimator r18, com.android.systemui.animation.ActivityTransitionAnimator.Listener r19, kotlin.jvm.functions.Function0 r20, com.android.systemui.animation.RemoteTransitionHelper r21, java.util.concurrent.Executor r22, boolean r23, boolean r24, boolean r25, int r26, kotlin.jvm.internal.DefaultConstructorMarker r27) {
            /*
                r14 = this;
                r0 = r26
                r1 = r0 & 32
                if (r1 == 0) goto L9
                r1 = 0
                r8 = r1
                goto Lb
            L9:
                r8 = r20
            Lb:
                r1 = r0 & 256(0x100, float:3.59E-43)
                r2 = 0
                if (r1 == 0) goto L12
                r11 = r2
                goto L14
            L12:
                r11 = r23
            L14:
                r1 = r0 & 512(0x200, float:7.17E-43)
                if (r1 == 0) goto L1a
                r12 = r2
                goto L1c
            L1a:
                r12 = r24
            L1c:
                r0 = r0 & 1024(0x400, float:1.435E-42)
                if (r0 == 0) goto L30
                r13 = r2
                r3 = r15
                r4 = r16
                r5 = r17
                r6 = r18
                r7 = r19
                r9 = r21
                r10 = r22
                r2 = r14
                goto L40
            L30:
                r13 = r25
                r2 = r14
                r3 = r15
                r4 = r16
                r5 = r17
                r6 = r18
                r7 = r19
                r9 = r21
                r10 = r22
            L40:
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.ActivityTransitionAnimator.OriginTransition.<init>(kotlin.jvm.functions.Function1, kotlinx.coroutines.CoroutineScope, com.android.systemui.animation.ActivityTransitionAnimator$Callback, com.android.systemui.animation.TransitionAnimator, com.android.systemui.animation.ActivityTransitionAnimator$Listener, kotlin.jvm.functions.Function0, com.android.systemui.animation.RemoteTransitionHelper, java.util.concurrent.Executor, boolean, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        private final void cleanUpAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            if ((iBinder == null || !this.transitionHelper.cleanUpAnimation(iBinder, transaction)) && !this.cancelled && iRemoteTransitionFinishedCallback != null) {
                DefaultTransitionHelper.Companion.invoke(iRemoteTransitionFinishedCallback, transitionInfo, transaction);
            }
            dispose();
        }

        @VisibleForTesting
        public static /* synthetic */ void getCreateController$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onAnimationTimedOut() {
            if (this.cancelled) {
                return;
            }
            Log.w("ActivityTransitionAnimator", "Remote animation timed out");
            this.timedOut = true;
            if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
                Log.d("ActivityTransitionAnimator", "Calling controller.onTransitionAnimationCancelled() [animation timed out]");
            }
            BuildersKt.launch$default(this.scope, null, null, new ActivityTransitionAnimator$OriginTransition$onAnimationTimedOut$1(this, null), 3);
            Listener listener = this.listener;
            if (listener != null) {
                listener.onTransitionAnimationCancelled();
            }
        }

        private final boolean performAnimation(TransitionAnimationDelegate transitionAnimationDelegate, Function1 function1) {
            if (transitionAnimationDelegate == null) {
                Log.i("ActivityTransitionAnimator", "performAnimation called after completion");
                return false;
            }
            Executor executor = this.mainExecutor;
            ActivityTransitionAnimator$Runner$startAnimation$1 activityTransitionAnimator$Runner$startAnimation$1 = new ActivityTransitionAnimator$Runner$startAnimation$1(1);
            activityTransitionAnimator$Runner$startAnimation$1.$performAnimation = function1;
            activityTransitionAnimator$Runner$startAnimation$1.$delegate = transitionAnimationDelegate;
            VarHandle.storeStoreFence();
            executor.execute(activityTransitionAnimator$Runner$startAnimation$1);
            return true;
        }

        private final void removeTimeouts() {
            Handler handler = this.timeoutHandler;
            if (handler != null) {
                handler.removeCallbacks(this.onTimeout);
                handler.removeCallbacks(this.onLongTimeout);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit startAnimation$lambda$2(OriginTransition originTransition, IBinder iBinder, TransitionInfo transitionInfo, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            originTransition.cleanUpAnimation(iBinder, transitionInfo, null, iRemoteTransitionFinishedCallback);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean startAnimation$lambda$5(OriginTransition originTransition, IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            originTransition.transitionHelper.setUpAnimation(iBinder, transitionInfo, transaction, iRemoteTransitionFinishedCallback);
            TransitionAnimationDelegate transitionAnimationDelegate = originTransition.delegate;
            ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4 activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4 = new ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4();
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4.f$0 = transitionInfo;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4.f$1 = transaction;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4.f$2 = originTransition;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4.f$3 = iBinder;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4.f$4 = iRemoteTransitionFinishedCallback;
            VarHandle.storeStoreFence();
            return originTransition.performAnimation(transitionAnimationDelegate, activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit startAnimation$lambda$5$lambda$4(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, OriginTransition originTransition, IBinder iBinder, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback, TransitionAnimationDelegate transitionAnimationDelegate) {
            ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda1 activityTransitionAnimator$Runner$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda1(1);
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$0 = originTransition;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$1 = iBinder;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$2 = transitionInfo;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$3 = iRemoteTransitionFinishedCallback;
            VarHandle.storeStoreFence();
            transitionAnimationDelegate.onAnimationStart(transitionInfo, transaction, activityTransitionAnimator$Runner$$ExternalSyntheticLambda1);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit startAnimation$lambda$5$lambda$4$lambda$3(OriginTransition originTransition, IBinder iBinder, TransitionInfo transitionInfo, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback, SurfaceControl.Transaction transaction) {
            originTransition.cleanUpAnimation(iBinder, transitionInfo, transaction, iRemoteTransitionFinishedCallback);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit takeOverAnimation$lambda$6(OriginTransition originTransition, IBinder iBinder, TransitionInfo transitionInfo, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            originTransition.cleanUpAnimation(iBinder, transitionInfo, null, iRemoteTransitionFinishedCallback);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean takeOverAnimation$lambda$9(OriginTransition originTransition, IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback, WindowAnimationState[] windowAnimationStateArr) {
            originTransition.transitionHelper.setUpAnimation(iBinder, transitionInfo, transaction, iRemoteTransitionFinishedCallback);
            TransitionAnimationDelegate transitionAnimationDelegate = originTransition.delegate;
            ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0 activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0 = new ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0();
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$0 = transitionInfo;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$1 = transaction;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$2 = windowAnimationStateArr;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$3 = originTransition;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$4 = iBinder;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$5 = iRemoteTransitionFinishedCallback;
            VarHandle.storeStoreFence();
            return originTransition.performAnimation(transitionAnimationDelegate, activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit takeOverAnimation$lambda$9$lambda$8(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, WindowAnimationState[] windowAnimationStateArr, OriginTransition originTransition, IBinder iBinder, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback, TransitionAnimationDelegate transitionAnimationDelegate) {
            ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda1 activityTransitionAnimator$Runner$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda1(2);
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$0 = originTransition;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$1 = iBinder;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$2 = transitionInfo;
            activityTransitionAnimator$Runner$$ExternalSyntheticLambda1.f$3 = iRemoteTransitionFinishedCallback;
            VarHandle.storeStoreFence();
            transitionAnimationDelegate.takeOverAnimation(transitionInfo, transaction, activityTransitionAnimator$Runner$$ExternalSyntheticLambda1, windowAnimationStateArr);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit takeOverAnimation$lambda$9$lambda$8$lambda$7(OriginTransition originTransition, IBinder iBinder, TransitionInfo transitionInfo, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback, SurfaceControl.Transaction transaction) {
            originTransition.cleanUpAnimation(iBinder, transitionInfo, transaction, iRemoteTransitionFinishedCallback);
            return Unit.INSTANCE;
        }

        public final void dispose() {
            Executor executor = this.mainExecutor;
            ActivityTransitionAnimator$OriginTransition$dispose$1 activityTransitionAnimator$OriginTransition$dispose$1 = new ActivityTransitionAnimator$OriginTransition$dispose$1(0);
            activityTransitionAnimator$OriginTransition$dispose$1.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(activityTransitionAnimator$OriginTransition$dispose$1);
        }

        public final Function1 getCreateController() {
            return this.createController;
        }

        public final void initAndRun(Function0 function0, Function0 function02) {
            removeTimeouts();
            BuildersKt.launch$default(this.scope, null, null, new ActivityTransitionAnimator$OriginTransition$initAndRun$1(function0, this, function02, null), 3);
        }

        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            removeTimeouts();
            if (this.transitionHelper.mergeAnimation(transitionInfo, transaction, iBinder2)) {
                Executor executor = this.mainExecutor;
                ActivityTransitionAnimator$OriginTransition$dispose$1 activityTransitionAnimator$OriginTransition$dispose$1 = new ActivityTransitionAnimator$OriginTransition$dispose$1(1);
                activityTransitionAnimator$OriginTransition$dispose$1.this$0 = this;
                VarHandle.storeStoreFence();
                executor.execute(activityTransitionAnimator$OriginTransition$dispose$1);
            }
        }

        public void onTransitionConsumed(IBinder iBinder, boolean z) {
            removeTimeouts();
            if (iBinder != null) {
                this.transitionHelper.onTransitionConsumed(iBinder);
            }
            BuildersKt.launch$default(this.scope, null, null, new ActivityTransitionAnimator$OriginTransition$onTransitionConsumed$2(this, null), 3);
        }

        public final void postTimeouts() {
            Handler handler;
            if (this.cancelled || (handler = this.timeoutHandler) == null) {
                return;
            }
            handler.postDelayed(this.onTimeout, 1000L);
            handler.postDelayed(this.onLongTimeout, 5000L);
        }

        public final void setCreateController(Function1 function1) {
            this.createController = function1;
        }

        public void startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            if (iBinder == null || transitionInfo == null || transaction == null) {
                Log.e("ActivityTransitionAnimator", "Skipping the animation because the required data is missing: token=" + iBinder + ", info=" + transitionInfo + ", startTransaction=" + transaction);
                cleanUpAnimation(iBinder, transitionInfo, transaction, iRemoteTransitionFinishedCallback);
                return;
            }
            ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1 activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1(0);
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$0 = this;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$1 = iBinder;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$2 = transitionInfo;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$3 = iRemoteTransitionFinishedCallback;
            VarHandle.storeStoreFence();
            ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda2 activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda2 = new ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda2();
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda2.f$0 = this;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda2.f$1 = iBinder;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda2.f$2 = transitionInfo;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda2.f$3 = transaction;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda2.f$4 = iRemoteTransitionFinishedCallback;
            VarHandle.storeStoreFence();
            initAndRun(activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1, activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda2);
        }

        public void takeOverAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback, WindowAnimationState[] windowAnimationStateArr) {
            if (iBinder == null || transitionInfo == null || transaction == null) {
                Log.e("ActivityTransitionAnimator", "Skipping the animation takeover because the required data is missing: token=" + iBinder + ", info=" + transitionInfo + ", startTransaction=" + transaction);
                cleanUpAnimation(iBinder, transitionInfo, transaction, iRemoteTransitionFinishedCallback);
                return;
            }
            ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1 activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1(1);
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$0 = this;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$1 = iBinder;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$2 = transitionInfo;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1.f$3 = iRemoteTransitionFinishedCallback;
            VarHandle.storeStoreFence();
            ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda6 activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda6 = new ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda6();
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda6.f$0 = this;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda6.f$1 = iBinder;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda6.f$2 = transitionInfo;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda6.f$3 = transaction;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda6.f$4 = iRemoteTransitionFinishedCallback;
            activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda6.f$5 = windowAnimationStateArr;
            VarHandle.storeStoreFence();
            initAndRun(activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1, activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda6);
        }

        public OriginTransition(Function1 function1, CoroutineScope coroutineScope, Callback callback, TransitionAnimator transitionAnimator, Listener listener, Function0 function0, RemoteTransitionHelper remoteTransitionHelper, Executor executor, boolean z, boolean z2, boolean z3) {
            this.scope = coroutineScope;
            this.callback = callback;
            this.transitionAnimator = transitionAnimator;
            this.listener = listener;
            this.cleanUp = function0;
            this.transitionHelper = remoteTransitionHelper;
            this.mainExecutor = executor;
            this.isLongLived = z;
            this.disableWmTimeout = z2;
            this.skipReparentTransaction = z3;
            this.timeoutHandler = z2 ? null : new Handler(Looper.getMainLooper());
            this.createController = function1;
            ActivityTransitionAnimator$OriginTransition$dispose$1 activityTransitionAnimator$OriginTransition$dispose$1 = new ActivityTransitionAnimator$OriginTransition$dispose$1(2);
            activityTransitionAnimator$OriginTransition$dispose$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.onTimeout = activityTransitionAnimator$OriginTransition$dispose$1;
            this.onLongTimeout = ActivityTransitionAnimator$OriginTransition$onLongTimeout$1.INSTANCE;
        }
    }

    public ActivityTransitionAnimator(Executor executor, IShellTransitions iShellTransitions, TransitionAnimator transitionAnimator) {
        this(executor, iShellTransitions, transitionAnimator, (TransitionAnimator) null, 24);
    }

    public ActivityTransitionAnimator(Executor executor, IShellTransitions iShellTransitions, TransitionAnimator transitionAnimator, TransitionAnimator transitionAnimator2) {
        this(executor, iShellTransitions, transitionAnimator, transitionAnimator2, 16);
    }

    public ActivityTransitionAnimator(Executor executor, ShellTransitions shellTransitions) {
        this(executor, shellTransitions, (TransitionAnimator) null, (TransitionAnimator) null, 28);
    }

    public ActivityTransitionAnimator(Executor executor, ShellTransitions shellTransitions, TransitionAnimator transitionAnimator) {
        this(executor, shellTransitions, transitionAnimator, (TransitionAnimator) null, 24);
    }

    public ActivityTransitionAnimator(Executor executor, ShellTransitions shellTransitions, TransitionAnimator transitionAnimator, TransitionAnimator transitionAnimator2) {
        this(executor, shellTransitions, transitionAnimator, transitionAnimator2, 16);
    }

    public ActivityTransitionAnimator(Executor executor, IShellTransitions iShellTransitions) {
        this(executor, iShellTransitions, (TransitionAnimator) null, (TransitionAnimator) null, 28);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ActivityTransitionAnimator(Executor executor, TransitionRegister transitionRegister, TransitionAnimator transitionAnimator, TransitionAnimator transitionAnimator2, boolean z) {
        TransitionAnimator.Timings timings = TIMINGS_SEEDLING;
        TransitionAnimator.Interpolators interpolators = INTERPOLATORS;
        this(executor, transitionRegister, transitionAnimator, transitionAnimator2, z, new TransitionAnimator(executor, timings, interpolators, null, null, null, 56), new TransitionAnimator(executor, TIMINGS_SEEDLING_CARD, interpolators, null, null, null, 56), false);
    }

    public /* synthetic */ ActivityTransitionAnimator(Executor executor, ShellTransitions shellTransitions, TransitionAnimator transitionAnimator, TransitionAnimator transitionAnimator2, int i) {
        this(executor, shellTransitions, (i & 4) != 0 ? Companion.access$defaultTransitionAnimator(Companion, executor) : transitionAnimator, (i & 8) != 0 ? Companion.access$defaultDialogToAppAnimator(Companion, executor) : transitionAnimator2, false);
    }

    public ActivityTransitionAnimator(Executor executor, ShellTransitions shellTransitions, TransitionAnimator transitionAnimator, TransitionAnimator transitionAnimator2, boolean z) {
        this(executor, TransitionRegister.Companion.fromShellTransitions(shellTransitions), transitionAnimator, transitionAnimator2, z);
    }

    public /* synthetic */ ActivityTransitionAnimator(Executor executor, IShellTransitions iShellTransitions, TransitionAnimator transitionAnimator, TransitionAnimator transitionAnimator2, int i) {
        this(executor, iShellTransitions, (i & 4) != 0 ? Companion.access$defaultTransitionAnimator(Companion, executor) : transitionAnimator, (i & 8) != 0 ? Companion.access$defaultDialogToAppAnimator(Companion, executor) : transitionAnimator2, false);
    }

    public ActivityTransitionAnimator(Executor executor, IShellTransitions iShellTransitions, TransitionAnimator transitionAnimator, TransitionAnimator transitionAnimator2, boolean z) {
        this(executor, TransitionRegister.Companion.fromIShellTransitions(iShellTransitions), transitionAnimator, transitionAnimator2, z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationDelegateInternal {
        private final OplusActivityTransitionAnimatorEx activityTransitionAnimatorEx;
        private TransitionAnimator.Animation animation;
        private final AtomicBoolean animationCancelled;
        private final Callback callback;
        public boolean cancelled;
        public final Context context;
        private final Controller controller;
        private final Matrix invertMatrix;
        public boolean isApplyedZoomWindow;
        private final Listener listener;
        private volatile Function1 mICallback;
        private volatile AnimatedSurface mWindow;
        private final Executor mainExecutor;
        private final Matrix matrix;
        public boolean notificationClickFlag;
        private Runnable onLongTimeout;
        private Runnable onTimeout;
        public final int ori;
        public boolean reparent;
        public final boolean skipReparentTransaction;
        public boolean timedOut;
        private final Handler timeoutHandler;
        private final SyncRtSurfaceTransactionApplier transactionApplier;
        private final View transactionApplierView;
        private final TransitionAnimator transitionAnimator;
        private final ViewGroup transitionContainer;
        private Rect windowCrop;
        private RectF windowCropF;

        public AnimationDelegateInternal(Executor executor, Controller controller, Callback callback, Listener listener, TransitionAnimator transitionAnimator, boolean z, boolean z2, OplusActivityTransitionAnimatorEx oplusActivityTransitionAnimatorEx) {
            Context applicationContext;
            Resources resources;
            Configuration configuration;
            this.mainExecutor = executor;
            this.controller = controller;
            this.callback = callback;
            this.listener = listener;
            this.transitionAnimator = transitionAnimator;
            this.skipReparentTransaction = z2;
            this.activityTransitionAnimatorEx = oplusActivityTransitionAnimatorEx;
            ViewGroup transitionContainer = controller.getTransitionContainer();
            this.transitionContainer = transitionContainer;
            Context context = transitionContainer.getContext();
            this.context = context;
            View openingWindowSyncView = controller.getOpeningWindowSyncView();
            openingWindowSyncView = openingWindowSyncView == null ? controller.getTransitionContainer() : openingWindowSyncView;
            this.transactionApplierView = openingWindowSyncView;
            this.transactionApplier = new SyncRtSurfaceTransactionApplier(openingWindowSyncView);
            this.timeoutHandler = !z ? new Handler(Looper.getMainLooper()) : null;
            this.matrix = new Matrix();
            this.invertMatrix = new Matrix();
            this.windowCrop = new Rect();
            this.windowCropF = new RectF();
            int i = 1;
            this.ori = (context == null || (applicationContext = context.getApplicationContext()) == null || (resources = applicationContext.getResources()) == null || (configuration = resources.getConfiguration()) == null) ? 1 : configuration.orientation;
            this.animationCancelled = new AtomicBoolean(false);
            ActivityTransitionAnimator$Runner$onAnimationCancelled$1 activityTransitionAnimator$Runner$onAnimationCancelled$1 = new ActivityTransitionAnimator$Runner$onAnimationCancelled$1(i);
            activityTransitionAnimator$Runner$onAnimationCancelled$1.$delegate = this;
            VarHandle.storeStoreFence();
            this.onTimeout = activityTransitionAnimator$Runner$onAnimationCancelled$1;
            this.onLongTimeout = ActivityTransitionAnimator$AnimationDelegateInternal$onLongTimeout$1.INSTANCE;
        }

        public static final void access$onAnimationTimedOut(AnimationDelegateInternal animationDelegateInternal) {
            if (animationDelegateInternal.cancelled) {
                return;
            }
            Log.w("ActivityTransitionAnimator", "Remote animation timed out");
            animationDelegateInternal.animationCancelled.set(true);
            animationDelegateInternal.timedOut = true;
            if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
                Log.d("ActivityTransitionAnimator", "Calling controller.onTransitionAnimationCancelled() [animation timed out] controller=" + animationDelegateInternal.controller + ", listener=" + animationDelegateInternal.listener);
            }
            Controller controller = animationDelegateInternal.controller;
            Controller.Companion companion = Controller.Companion;
            controller.onTransitionAnimationCancelled(null);
            Listener listener = animationDelegateInternal.listener;
            if (listener != null) {
                listener.onTransitionAnimationCancelled();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:107:0x02c1  */
        /* JADX WARN: Removed duplicated region for block: B:109:0x02c7  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void applyStateToWindow$default(com.android.systemui.animation.ActivityTransitionAnimator.AnimationDelegateInternal r12, com.android.wm.shell.shared.compat.AnimatedSurface r13, com.android.systemui.animation.TransitionAnimator.State r14, float r15, boolean r16, android.view.SurfaceControl.Transaction r17, int r18) {
            /*
                Method dump skipped, instructions count: 728
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.ActivityTransitionAnimator.AnimationDelegateInternal.applyStateToWindow$default(com.android.systemui.animation.ActivityTransitionAnimator$AnimationDelegateInternal, com.android.wm.shell.shared.compat.AnimatedSurface, com.android.systemui.animation.TransitionAnimator$State, float, boolean, android.view.SurfaceControl$Transaction, int):void");
        }

        public static /* synthetic */ void onAnimationStart$default(AnimationDelegateInternal animationDelegateInternal, Function0 function0, SurfaceControl.Transaction transaction, Function1 function1, boolean z, int i) {
            if ((i & 2) != 0) {
                transaction = null;
            }
            if ((i & 8) != 0) {
                z = false;
            }
            animationDelegateInternal.onAnimationStart(function0, transaction, function1, z);
        }

        public final void cancelTimeoutsForTakeover() {
            removeTimeouts();
            if (this.cancelled || this.timedOut) {
                return;
            }
            if (this.animation != null) {
                Log.i("ActivityTransitionAnimator", "cancelTimeoutsForTakeover: animation already started, skip soft cleanup");
                return;
            }
            this.cancelled = true;
            this.animationCancelled.set(true);
            Log.i("ActivityTransitionAnimator", "cancelTimeoutsForTakeover for controller=" + this.controller);
            this.controller.onTransitionAnimationTakeover();
        }

        public final boolean getNotificationClickFlag() {
            return this.notificationClickFlag;
        }

        public final boolean getReparent() {
            return this.reparent;
        }

        public final float getWindowRadius(boolean z) {
            if (this.controller.getZoomBundle() != null) {
                return r0.getInt("androidx.activity.LaunchCornerRadius", 0);
            }
            if (z) {
                return ScreenDecorationsUtils.getWindowCornerRadius(this.context);
            }
            return 0.0f;
        }

        public final boolean isAnimationCancelled() {
            return this.animationCancelled.get();
        }

        public final void onAnimationCancelled() {
            if (this.controller.isCanceledReplaceByEnded()) {
                Log.i("ActivityTransitionAnimator", "Remote animation was ended");
                TransitionAnimator.Animation animation = this.animation;
                if (animation != null) {
                    animation.end();
                    return;
                }
                return;
            }
            removeTimeouts();
            if (this.timedOut) {
                return;
            }
            Log.i("ActivityTransitionAnimator", "Remote animation was cancelled");
            this.cancelled = true;
            this.animationCancelled.set(true);
            TransitionAnimator.Animation animation2 = this.animation;
            if (animation2 != null) {
                animation2.cancel();
            }
            if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
                Log.d("ActivityTransitionAnimator", "Calling controller.onTransitionAnimationCancelled() [remote animation cancelled]");
            }
            this.controller.onTransitionAnimationCancelled(null);
            Listener listener = this.listener;
            if (listener != null) {
                listener.onTransitionAnimationCancelled();
            }
        }

        public final void onAnimationStart(Function0 function0, SurfaceControl.Transaction transaction, Function1 function1, boolean z) {
            this.mICallback = function1;
            AnimatedSurface upAnimation = setUpAnimation(function0, transaction, function1, z);
            if (upAnimation == null) {
                return;
            }
            WindowAnimationState windowAnimatorState = this.controller.getWindowAnimatorState();
            Controller controller = this.controller;
            if (windowAnimatorState != null) {
                startAnimation(upAnimation, (controller.isLaunching() || upAnimation.startState == null || transaction == null) ? false : true, transaction, function1);
                return;
            }
            if (controller.isLaunching() && this.controller.getCustomSpringParams() == null) {
                z = false;
            }
            startAnimation(upAnimation, z, transaction, function1);
        }

        public final void onAnimationStartForZoomWithOutWindowReadyDelegate() {
            OplusActivityTransitionAnimatorEx oplusActivityTransitionAnimatorEx = this.activityTransitionAnimatorEx;
            if (oplusActivityTransitionAnimatorEx != null) {
                ((OplusActivityTransitionAnimatorExImpl) oplusActivityTransitionAnimatorEx).onAnimationStartForZoomWithOutWindowReadyDelegate(this.controller, this.cancelled, this);
            }
        }

        public final void postTimeouts() {
            Handler handler = this.timeoutHandler;
            if (handler != null) {
                handler.postDelayed(this.onTimeout, 1000L);
                this.timeoutHandler.postDelayed(this.onLongTimeout, 5000L);
            }
        }

        public final void removeTimeouts() {
            Handler handler = this.timeoutHandler;
            if (handler != null) {
                handler.removeCallbacks(this.onTimeout);
                this.timeoutHandler.removeCallbacks(this.onLongTimeout);
            }
        }

        public final void setNotificationClickFlag(boolean z) {
            this.notificationClickFlag = z;
        }

        public final void setReparent(boolean z) {
            this.reparent = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00b8  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x00fb  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.android.wm.shell.shared.compat.AnimatedSurface setUpAnimation(kotlin.jvm.functions.Function0 r10, android.view.SurfaceControl.Transaction r11, kotlin.jvm.functions.Function1 r12, boolean r13) {
            /*
                Method dump skipped, instructions count: 310
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.ActivityTransitionAnimator.AnimationDelegateInternal.setUpAnimation(kotlin.jvm.functions.Function0, android.view.SurfaceControl$Transaction, kotlin.jvm.functions.Function1, boolean):com.android.wm.shell.shared.compat.AnimatedSurface");
        }

        public final void startAnimation(AnimatedSurface animatedSurface, boolean z, SurfaceControl.Transaction transaction, Function1 function1) {
            TransitionAnimator.State stateCreateAnimatorState;
            int backgroundColor;
            int iValueOf;
            Integer num;
            Log.d("ActivityTransitionAnimator", "Remote animation started");
            RectF rectF = animatedSurface.endState.bounds;
            boolean zIsLaunching = this.controller.isLaunching();
            Controller controller = this.controller;
            int i = 1;
            int i2 = 0;
            if (zIsLaunching) {
                WindowAnimationState windowAnimatorState = controller.getWindowAnimatorState();
                if (windowAnimatorState == null || (stateCreateAnimatorState = TransitionAnimator.Companion.toTransitionState$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(windowAnimatorState)) == null) {
                    TransitionAnimator.State state = new TransitionAnimator.State(MathKt.roundToInt(rectF.top), MathKt.roundToInt(rectF.bottom), MathKt.roundToInt(rectF.left), MathKt.roundToInt(rectF.right), 0.0f, 0.0f, 0.0f, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
                    float windowRadius = getWindowRadius(this.controller.isQsLaunchingAnimator() || this.transitionAnimator.isExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(this.controller.getTransitionContainer(), state));
                    state.setTopCornerRadius(windowRadius);
                    state.setBottomCornerRadius(windowRadius);
                    stateCreateAnimatorState = state;
                }
            } else {
                stateCreateAnimatorState = controller.createAnimatorState();
            }
            PointF pointF = null;
            if (Intrinsics.areEqual(this.controller.isFlingToZoomAnimator(), Boolean.TRUE)) {
                num = null;
            } else {
                if (this.controller.isOplusKgdAnimator() && animatedSurface.isTranslucent) {
                    iValueOf = 0;
                } else {
                    if (animatedSurface.isTranslucent) {
                        backgroundColor = 0;
                    } else {
                        ActivityManager.RunningTaskInfo runningTaskInfo = animatedSurface.taskInfo;
                        backgroundColor = runningTaskInfo != null ? this.callback.getBackgroundColor(runningTaskInfo) : animatedSurface.backgroundColor;
                    }
                    iValueOf = Integer.valueOf(backgroundColor);
                }
                num = iValueOf;
            }
            boolean zIsExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib = this.transitionAnimator.isExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib(this.controller.getTransitionContainer(), stateCreateAnimatorState);
            this.controller.onTransitionAnimationEndStateCustom(stateCreateAnimatorState);
            WindowAnimationState windowAnimatorState2 = animatedSurface.startState;
            if (windowAnimatorState2 == null) {
                windowAnimatorState2 = this.controller.getWindowAnimatorState();
            }
            Controller controller2 = this.controller;
            ActivityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1 activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1 = new ActivityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1();
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$delegate = controller2;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$windowState = windowAnimatorState2;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$windowBounds = rectF;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.this$0 = this;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$isExpandingFullyAbove = zIsExpandingFullyAbove$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$window = animatedSurface;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$startTransaction = transaction;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$onAnimationFinished = function1;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$useSpring = z;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$endState = stateCreateAnimatorState;
            activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$$delegate_0 = controller2;
            VarHandle.storeStoreFence();
            if ((windowAnimatorState2 != null ? windowAnimatorState2.velocityPxPerMs : null) != null) {
                PointF pointF2 = windowAnimatorState2.velocityPxPerMs;
                pointF = new PointF(pointF2.x * 1000.0f, pointF2.y * 1000.0f);
            } else if (activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.getStartVelocity() != null) {
                pointF = activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.getStartVelocity();
            } else if (z) {
                pointF = new PointF(0.0f, 0.0f);
            }
            PointF pointF3 = pointF;
            ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2 activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2 = new ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2(i);
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2.f$0 = this;
            activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2.f$1 = activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1;
            VarHandle.storeStoreFence();
            TransitionAnimator.SpringParams customSpringParams = activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.getCustomSpringParams();
            TransitionAnimator.SpringParams springParams = customSpringParams == null ? new TransitionAnimator.SpringParams(340.0f, 1.1f, 340.0f, 0.9f, 340.0f, 1.0f) : customSpringParams;
            TransitionAnimator transitionAnimator = this.transitionAnimator;
            boolean z2 = activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.getForceDrawHole() || !(controller2.isSeedlingAnimator() || controller2.isBelowAnimatingWindow());
            long j = windowAnimatorState2 != null ? windowAnimatorState2.timestamp : -1L;
            ActivityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1 activityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1(i2);
            activityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1.f$0 = stateCreateAnimatorState;
            VarHandle.storeStoreFence();
            this.animation = transitionAnimator.startAnimation(activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1, activityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1, num, (256 & 8) != 0 ? new TransitionAnimator$$ExternalSyntheticLambda5(2) : activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2, (256 & 16) != 0 ? false : z2, pointF3, (256 & 64) != 0 ? -1L : j, springParams, (256 & 256) == 0);
        }

        public final void takeOverAnimation(Function0 function0, SurfaceControl.Transaction transaction, Function1 function1) {
            boolean z = false;
            AnimatedSurface upAnimation = setUpAnimation(function0, transaction, function1, false);
            if (upAnimation == null) {
                return;
            }
            if (!this.controller.isLaunching() && upAnimation.startState != null && transaction != null) {
                z = true;
            }
            startAnimation(upAnimation, z, transaction, function1);
        }

        public AnimationDelegateInternal(Executor executor, Controller controller, Callback callback, Listener listener) {
            this(executor, controller, callback, listener, (TransitionAnimator) null, false, false, 240);
        }

        public AnimationDelegateInternal(Executor executor, Controller controller, Callback callback, Listener listener, TransitionAnimator transitionAnimator) {
            this(executor, controller, callback, listener, transitionAnimator, false, false, 224);
        }

        public AnimationDelegateInternal(Executor executor, Controller controller, Callback callback, Listener listener, TransitionAnimator transitionAnimator, boolean z) {
            this(executor, controller, callback, listener, transitionAnimator, z, false, 192);
        }

        public AnimationDelegateInternal(Executor executor, Controller controller, Callback callback, Listener listener, TransitionAnimator transitionAnimator, boolean z, boolean z2) {
            this(executor, controller, callback, listener, transitionAnimator, z, z2, 128);
        }

        public AnimationDelegateInternal(Executor executor, Controller controller, Callback callback) {
            this(executor, controller, callback, (Listener) null, (TransitionAnimator) null, false, false, 248);
        }

        public /* synthetic */ AnimationDelegateInternal(Executor executor, Controller controller, Callback callback, Listener listener, TransitionAnimator transitionAnimator, boolean z, boolean z2, int i) {
            this(executor, controller, callback, (i & 8) != 0 ? null : listener, (i & 16) != 0 ? Companion.access$defaultTransitionAnimator(ActivityTransitionAnimator.Companion, executor) : transitionAnimator, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2, (OplusActivityTransitionAnimatorEx) null);
        }
    }

    @Deprecated
    @VisibleForTesting
    public final Runner createEphemeralRunner(Controller controller) {
        return createEphemeralRunner(controller, false);
    }

    public final void startIntentWithAnimation(Controller controller, CoroutineScope coroutineScope, Function1 function1) {
        startIntentWithAnimation$default(this, controller, coroutineScope, false, false, false, function1, 60);
    }

    public final void startIntentWithAnimation(Controller controller, CoroutineScope coroutineScope, boolean z, Function1 function1) {
        startIntentWithAnimation$default(this, controller, coroutineScope, z, false, false, function1, 56);
    }

    public final void startIntentWithAnimation(Controller controller, CoroutineScope coroutineScope, boolean z, boolean z2, Function1 function1) {
        startIntentWithAnimation$default(this, controller, coroutineScope, z, z2, false, function1, 48);
    }

    public final void startIntentWithAnimation(Controller controller, CoroutineScope coroutineScope, boolean z, boolean z2, boolean z3, Function1 function1) {
        startIntentWithAnimation$default(this, controller, coroutineScope, z, z2, z3, function1, 32);
    }

    @Deprecated
    public final void startIntentWithAnimation(Controller controller, boolean z, String str, Function1 function1) {
        startIntentWithAnimation$default(this, controller, z, str, false, function1, 24);
    }

    @Deprecated
    public final void startIntentWithAnimation(Controller controller, boolean z, String str, boolean z2, Function1 function1) {
        startIntentWithAnimation$default(this, controller, z, str, z2, function1, 16);
    }

    @Deprecated
    public final void startIntentWithAnimation(Controller controller, boolean z, Function1 function1) {
        startIntentWithAnimation$default(this, controller, z, null, false, function1, 28);
    }

    public final void startIntentWithAnimation(Controller controller, CoroutineScope coroutineScope, boolean z, boolean z2, boolean z3, boolean z4, Function1 function1) {
        Companion.getClass();
        throw new IllegalStateException("Attempted to use the new APIs, but the animationLibraryShellMigration flag is disabled");
    }

    @Deprecated
    public final void startIntentWithAnimation(Controller controller, Function1 function1) {
        startIntentWithAnimation$default(this, controller, false, null, false, function1, 30);
    }
}
