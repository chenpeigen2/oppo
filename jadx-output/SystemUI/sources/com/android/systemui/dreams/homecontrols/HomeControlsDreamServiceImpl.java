package com.android.systemui.dreams.homecontrols;

import android.app.Activity;
import android.os.PowerManager;
import android.service.dreams.DreamService;
import android.window.TaskFragmentInfo;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.systemui.dreams.DreamLogger;
import com.android.systemui.dreams.homecontrols.service.TaskFragmentComponent;
import com.android.systemui.dreams.homecontrols.shared.model.HomeControlsDataSource;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.systemui.util.wakelock.WakeLock;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HomeControlsDreamServiceImpl implements LifecycleOwner {
    public static final long ACTIVITY_RESTART_DELAY;
    public static final Companion Companion = new Companion();
    private static final String TAG = "HomeControlsDreamServiceImpl";
    public final /* synthetic */ LifecycleOwner $$delegate_0;
    private final HomeControlsDataSource dataSource;
    private final DreamLogger logger;
    private final PowerManager powerManager;
    private final DreamService service;
    private final SystemClock systemClock;
    public TaskFragmentComponent taskFragmentComponent;
    private final TaskFragmentComponent.Factory taskFragmentFactory;
    private final Lazy wakeLock$delegate;
    private final WakeLock.Builder wakeLockBuilder;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getACTIVITY_RESTART_DELAY-UwyO8pc, reason: not valid java name */
        public final long m5738getACTIVITY_RESTART_DELAYUwyO8pc() {
            return HomeControlsDreamServiceImpl.ACTIVITY_RESTART_DELAY;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        HomeControlsDreamServiceImpl create(DreamService dreamService, LifecycleOwner lifecycleOwner);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.homecontrols.HomeControlsDreamServiceImpl$endDream$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HomeControlsDreamServiceImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long jM5738getACTIVITY_RESTART_DELAYUwyO8pc = HomeControlsDreamServiceImpl.Companion.m5738getACTIVITY_RESTART_DELAYUwyO8pc();
                this.label = 1;
                if (DelayKt.m11125delayVtjQ1oo(jM5738getACTIVITY_RESTART_DELAYUwyO8pc, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            HomeControlsDreamServiceImpl homeControlsDreamServiceImpl = HomeControlsDreamServiceImpl.this;
            Companion companion = HomeControlsDreamServiceImpl.Companion;
            homeControlsDreamServiceImpl.getClass();
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homeControlsDreamServiceImpl), null, null, new HomeControlsDreamServiceImpl$launchActivity$1(homeControlsDreamServiceImpl, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.homecontrols.HomeControlsDreamServiceImpl$onAttachedToWindow$2, reason: invalid class name */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            HomeControlsDreamServiceImpl.access$onTaskFragmentInfoChanged((HomeControlsDreamServiceImpl) this.receiver, (TaskFragmentInfo) obj);
            return Unit.INSTANCE;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        ACTIVITY_RESTART_DELAY = DurationKt.toDuration(334, DurationUnit.MILLISECONDS);
    }

    public HomeControlsDreamServiceImpl(TaskFragmentComponent.Factory factory, WakeLock.Builder builder, PowerManager powerManager, SystemClock systemClock, HomeControlsDataSource homeControlsDataSource, LogBuffer logBuffer, DreamService dreamService, LifecycleOwner lifecycleOwner) {
        this.$$delegate_0 = lifecycleOwner;
        this.taskFragmentFactory = factory;
        this.wakeLockBuilder = builder;
        this.powerManager = powerManager;
        this.systemClock = systemClock;
        this.dataSource = homeControlsDataSource;
        this.service = dreamService;
        this.logger = new DreamLogger(logBuffer, TAG);
        HomeControlsDreamServiceImpl$$ExternalSyntheticLambda1 homeControlsDreamServiceImpl$$ExternalSyntheticLambda1 = new HomeControlsDreamServiceImpl$$ExternalSyntheticLambda1(1);
        homeControlsDreamServiceImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.wakeLock$delegate = LazyKt__LazyJVMKt.lazy(homeControlsDreamServiceImpl$$ExternalSyntheticLambda1);
    }

    public static final void access$onTaskFragmentInfoChanged(HomeControlsDreamServiceImpl homeControlsDreamServiceImpl, TaskFragmentInfo taskFragmentInfo) {
        homeControlsDreamServiceImpl.getClass();
        if (taskFragmentInfo.isEmpty()) {
            Logger.d$default(homeControlsDreamServiceImpl.logger, "Finishing dream due to TaskFragment being empty", null, 2, null);
            homeControlsDreamServiceImpl.endDream(true);
        }
    }

    private final WakeLock getWakeLock() {
        return (WakeLock) this.wakeLock$delegate.getValue();
    }

    public final void endDream(boolean z) {
        PowerManager powerManager = this.powerManager;
        ((SystemClockImpl) this.systemClock).getClass();
        powerManager.userActivity(android.os.SystemClock.uptimeMillis(), 0, 1);
        if (!z || !this.service.getRedirectWake()) {
            this.service.finish();
        } else {
            this.service.wakeUp();
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.$$delegate_0.getLifecycle();
    }

    public final void onAttachedToWindow() {
        Activity activity = this.service.getActivity();
        if (activity == null) {
            this.service.finish();
            return;
        }
        TaskFragmentComponent.Factory factory = this.taskFragmentFactory;
        HomeControlsDreamServiceImpl$$ExternalSyntheticLambda0 homeControlsDreamServiceImpl$$ExternalSyntheticLambda0 = new HomeControlsDreamServiceImpl$$ExternalSyntheticLambda0();
        homeControlsDreamServiceImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1, this, HomeControlsDreamServiceImpl.class, "onTaskFragmentInfoChanged", "onTaskFragmentInfoChanged(Landroid/window/TaskFragmentInfo;)V", 0);
        HomeControlsDreamServiceImpl$$ExternalSyntheticLambda1 homeControlsDreamServiceImpl$$ExternalSyntheticLambda1 = new HomeControlsDreamServiceImpl$$ExternalSyntheticLambda1(0);
        homeControlsDreamServiceImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        TaskFragmentComponent taskFragmentComponentCreate = factory.create(activity, homeControlsDreamServiceImpl$$ExternalSyntheticLambda0, anonymousClass2, homeControlsDreamServiceImpl$$ExternalSyntheticLambda1);
        taskFragmentComponentCreate.createTaskFragment();
        this.taskFragmentComponent = taskFragmentComponentCreate;
        getWakeLock().acquire(TAG);
    }

    public final void onDetachedFromWindow() {
        getWakeLock().release(TAG);
        TaskFragmentComponent taskFragmentComponent = this.taskFragmentComponent;
        if (taskFragmentComponent == null) {
            taskFragmentComponent = null;
        }
        taskFragmentComponent.destroy();
    }
}
