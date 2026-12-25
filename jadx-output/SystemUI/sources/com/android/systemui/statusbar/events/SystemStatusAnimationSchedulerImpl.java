package com.android.systemui.statusbar.events;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.privacy.PrivacyItem;
import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import com.android.systemui.statusbar.policy.ShouldShowForDisplay;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.util.Assert;
import com.android.systemui.util.time.SystemClock;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class SystemStatusAnimationSchedulerImpl implements SystemStatusAnimationScheduler {
    public static final Companion Companion = new Companion();
    private static final String PROPERTY_ENABLE_IMMERSIVE_INDICATOR = "enable_immersive_indicator";
    private final MutableStateFlow _animationState;
    private final StateFlow animationState;
    private final SystemEventChipAnimationController chipAnimationController;
    private final SystemEventCoordinator coordinator;
    private final CoroutineScope coroutineScope;
    private StatusEvent currentlyDisplayedEvent;
    private Job currentlyRunningAnimationJob;
    public final int displayId;
    private final DumpManager dumpManager;
    private final String dumpableName;
    private Job eventCancellationJob;
    public boolean hasPersistentDot;
    private final Set<SystemStatusAnimationCallback> listeners;
    private final SystemStatusAnimationSchedulerLogger logger;
    private final CoroutineContext mainCoroutineContext;
    private final Executor mainExecutor;
    private List<PrivacyItem> persistentDotFullPrivacyItemsBackup;
    private PrivacyEvent prePrivacyEvent;
    private MutableStateFlow scheduledEvent = StateFlowKt.MutableStateFlow(null);
    private final ShouldShowForDisplay shouldShowForDisplay;
    private final StatusBarWindowControllerStore statusBarWindowControllerStore;
    private final SystemClock systemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerImpl$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerImpl$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        final class C04551 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                C04551 c04551 = new C04551(3, (Continuation) obj3);
                c04551.L$0 = (SystemEventAnimationState) obj;
                c04551.L$1 = (StatusEvent) obj2;
                return c04551.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                SystemEventAnimationState systemEventAnimationState = (SystemEventAnimationState) this.L$0;
                StatusEvent statusEvent = (StatusEvent) this.L$1;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return new Pair(systemEventAnimationState, statusEvent);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerImpl$1$2, reason: invalid class name */
        /* loaded from: classes.dex */
        public final class AnonymousClass2 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ SystemStatusAnimationSchedulerImpl this$0;

            public /* synthetic */ AnonymousClass2(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        Pair pair = (Pair) obj;
                        SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl = this.this$0;
                        SystemEventAnimationState systemEventAnimationState = (SystemEventAnimationState) pair.component1();
                        StatusEvent statusEvent = (StatusEvent) pair.component2();
                        if (systemEventAnimationState == SystemEventAnimationState.AnimationQueued && statusEvent != null) {
                            SystemStatusAnimationSchedulerImpl.access$startAnimationLifecycle(systemStatusAnimationSchedulerImpl, statusEvent);
                            systemStatusAnimationSchedulerImpl.scheduledEvent.setValue(null);
                        }
                        break;
                    default:
                        SystemEventAnimationState systemEventAnimationState2 = (SystemEventAnimationState) obj;
                        SystemStatusAnimationSchedulerLogger systemStatusAnimationSchedulerLogger = this.this$0.logger;
                        if (systemStatusAnimationSchedulerLogger != null) {
                            systemStatusAnimationSchedulerLogger.logAnimationStateUpdate(systemEventAnimationState2);
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SystemStatusAnimationSchedulerImpl.this.new AnonymousClass1(continuation);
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
                Flow flowDebounce = FlowKt.debounce(FlowKt.flowCombine(SystemStatusAnimationSchedulerImpl.this._animationState, SystemStatusAnimationSchedulerImpl.this.scheduledEvent, new C04551(3, null)), 100L);
                SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl = SystemStatusAnimationSchedulerImpl.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
                anonymousClass2.this$0 = systemStatusAnimationSchedulerImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowDebounce.collect(anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerImpl$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SystemStatusAnimationSchedulerImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = SystemStatusAnimationSchedulerImpl.this._animationState;
                SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl = SystemStatusAnimationSchedulerImpl.this;
                AnonymousClass1.AnonymousClass2 anonymousClass2 = new AnonymousClass1.AnonymousClass2(i2);
                anonymousClass2.this$0 = systemStatusAnimationSchedulerImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (mutableStateFlow.collect(anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerImpl$stop$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class RunnableC16331 implements Runnable {
        public /* synthetic */ SystemStatusAnimationSchedulerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.coordinator.stopObserving();
            this.this$0.getListeners().clear();
            this.this$0.chipAnimationController.stop();
            this.this$0.dumpManager.unregisterDumpable(this.this$0.dumpableName);
        }
    }

    public SystemStatusAnimationSchedulerImpl(SystemEventCoordinator systemEventCoordinator, SystemEventChipAnimationController systemEventChipAnimationController, int i, ShouldShowForDisplay shouldShowForDisplay, StatusBarWindowControllerStore statusBarWindowControllerStore, DumpManager dumpManager, SystemClock systemClock, CoroutineScope coroutineScope, SystemStatusAnimationSchedulerLogger systemStatusAnimationSchedulerLogger, CoroutineContext coroutineContext, Executor executor) {
        this.coordinator = systemEventCoordinator;
        this.chipAnimationController = systemEventChipAnimationController;
        this.displayId = i;
        this.shouldShowForDisplay = shouldShowForDisplay;
        this.statusBarWindowControllerStore = statusBarWindowControllerStore;
        this.dumpManager = dumpManager;
        this.systemClock = systemClock;
        this.coroutineScope = coroutineScope;
        this.logger = systemStatusAnimationSchedulerLogger;
        this.mainCoroutineContext = coroutineContext;
        this.mainExecutor = executor;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(SystemEventAnimationState.Idle);
        this._animationState = MutableStateFlow;
        this.animationState = FlowKt.asStateFlow(MutableStateFlow);
        this.persistentDotFullPrivacyItemsBackup = new ArrayList();
        this.listeners = new LinkedHashSet();
        systemEventCoordinator.attachScheduler(this);
        String strM = FileProvider$$ExternalSyntheticOutline0.m("SystemStatusAnimationSchedulerImpl", i == 0 ? "" : String.valueOf(i));
        this.dumpableName = strM;
        dumpManager.registerCriticalDumpable(strM, this);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, coroutineContext, null, new AnonymousClass1(null), 5);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, coroutineContext, null, new AnonymousClass2(null), 5);
    }

    public static final void access$announceForAccessibilityIfNeeded(SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl, StatusEvent statusEvent) {
        systemStatusAnimationSchedulerImpl.getClass();
        String contentDescription = statusEvent.getContentDescription();
        if (contentDescription != null && statusEvent.getShouldAnnounceAccessibilityEvent()) {
            systemStatusAnimationSchedulerImpl.chipAnimationController.announceForAccessibility(contentDescription);
        }
    }

    public static final void access$runChipAppearAnimation(SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl) {
        StatusBarWindowController statusBarWindowController;
        systemStatusAnimationSchedulerImpl.getClass();
        Assert.isMainThread();
        if (systemStatusAnimationSchedulerImpl.hasPersistentDot && (statusBarWindowController = (StatusBarWindowController) systemStatusAnimationSchedulerImpl.statusBarWindowControllerStore.forDisplay(systemStatusAnimationSchedulerImpl.displayId)) != null) {
            ((StatusBarWindowControllerImpl) statusBarWindowController).setForceStatusBarVisible(true, "SystemStatusAnimSchedule#runChipAppearAnimation");
        }
        systemStatusAnimationSchedulerImpl._animationState.setValue(SystemEventAnimationState.AnimatingIn);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = systemStatusAnimationSchedulerImpl.listeners.iterator();
        while (it.hasNext()) {
            Animator animatorOnSystemEventAnimationBegin = ((SystemStatusAnimationCallback) it.next()).onSystemEventAnimationBegin();
            if (animatorOnSystemEventAnimationBegin != null) {
                arrayList.add(animatorOnSystemEventAnimationBegin);
            }
        }
        arrayList.add(systemStatusAnimationSchedulerImpl.chipAnimationController.onSystemEventAnimationBegin());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        if (animatorSet.getTotalDuration() > 500) {
            Path$$ExternalSyntheticBUOutline0.m$1(MultiSelectionLayout$$ExternalSyntheticOutline0.m(animatorSet.getTotalDuration(), "System animation total length exceeds budget. Expected: 500, actual: "));
            return;
        }
        SystemStatusAnimationSchedulerImpl$runChipAppearAnimation$1 systemStatusAnimationSchedulerImpl$runChipAppearAnimation$1 = new SystemStatusAnimationSchedulerImpl$runChipAppearAnimation$1(0);
        systemStatusAnimationSchedulerImpl$runChipAppearAnimation$1.this$0 = systemStatusAnimationSchedulerImpl;
        VarHandle.storeStoreFence();
        animatorSet.addListener(systemStatusAnimationSchedulerImpl$runChipAppearAnimation$1);
        animatorSet.start();
    }

    public static final void access$runChipDisappearAnimation(SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl) {
        AnimatorSet animatorSetNotifyTransitionToPersistentDot;
        systemStatusAnimationSchedulerImpl.getClass();
        Assert.isMainThread();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = systemStatusAnimationSchedulerImpl.listeners.iterator();
        while (it.hasNext()) {
            Animator animatorOnSystemEventAnimationFinish = ((SystemStatusAnimationCallback) it.next()).onSystemEventAnimationFinish(systemStatusAnimationSchedulerImpl.hasPersistentDot);
            if (animatorOnSystemEventAnimationFinish != null) {
                arrayList.add(animatorOnSystemEventAnimationFinish);
            }
        }
        arrayList.add(systemStatusAnimationSchedulerImpl.chipAnimationController.onSystemEventAnimationFinish(systemStatusAnimationSchedulerImpl.hasPersistentDot));
        if (systemStatusAnimationSchedulerImpl.hasPersistentDot && (animatorSetNotifyTransitionToPersistentDot = systemStatusAnimationSchedulerImpl.notifyTransitionToPersistentDot(systemStatusAnimationSchedulerImpl.currentlyDisplayedEvent)) != null) {
            arrayList.add(animatorSetNotifyTransitionToPersistentDot);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        systemStatusAnimationSchedulerImpl._animationState.setValue(SystemEventAnimationState.AnimatingOut);
        SystemStatusAnimationSchedulerImpl$runChipAppearAnimation$1 systemStatusAnimationSchedulerImpl$runChipAppearAnimation$1 = new SystemStatusAnimationSchedulerImpl$runChipAppearAnimation$1(1);
        systemStatusAnimationSchedulerImpl$runChipAppearAnimation$1.this$0 = systemStatusAnimationSchedulerImpl;
        VarHandle.storeStoreFence();
        animatorSet.addListener(systemStatusAnimationSchedulerImpl$runChipAppearAnimation$1);
        animatorSet.start();
        systemStatusAnimationSchedulerImpl.currentlyDisplayedEvent = null;
    }

    public static final void access$startAnimationLifecycle(SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl, StatusEvent statusEvent) {
        systemStatusAnimationSchedulerImpl.getClass();
        Assert.isMainThread();
        systemStatusAnimationSchedulerImpl.hasPersistentDot = statusEvent.getForceVisible();
        if (!statusEvent.getShowAnimation() && statusEvent.getForceVisible()) {
            systemStatusAnimationSchedulerImpl._animationState.setValue(SystemEventAnimationState.ShowingPersistentDot);
            systemStatusAnimationSchedulerImpl.notifyTransitionToPersistentDot(statusEvent);
        } else {
            systemStatusAnimationSchedulerImpl.currentlyDisplayedEvent = statusEvent;
            systemStatusAnimationSchedulerImpl.chipAnimationController.prepareChipAnimation(statusEvent.getViewCreator());
            systemStatusAnimationSchedulerImpl.currentlyRunningAnimationJob = CoroutineTracingKt.launchTraced$default(systemStatusAnimationSchedulerImpl.coroutineScope, null, systemStatusAnimationSchedulerImpl.mainCoroutineContext, null, new SystemStatusAnimationSchedulerImpl$startAnimationLifecycle$1(systemStatusAnimationSchedulerImpl, statusEvent, null), 5);
        }
    }

    public static Set privacyDisplayTypes(PrivacyEvent privacyEvent) {
        List<PrivacyItem> filteredPrivacyItemsForChip = privacyEvent.getFilteredPrivacyItemsForChip();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(filteredPrivacyItemsForChip, 10));
        Iterator<T> it = filteredPrivacyItemsForChip.iterator();
        while (it.hasNext()) {
            arrayList.add(((PrivacyItem) it.next()).getPrivacyType());
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(SystemStatusAnimationCallback systemStatusAnimationCallback) {
        Assert.isMainThread();
        if (this.listeners.isEmpty()) {
            this.coordinator.startObserving();
        }
        this.listeners.add(systemStatusAnimationCallback);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("Scheduled event: ", this.scheduledEvent.getValue(), printWriter);
        printWriter.println("Currently displayed event: " + this.currentlyDisplayedEvent);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "Has persistent privacy dot: ", this.hasPersistentDot);
        printWriter.println("Animation state: " + this._animationState.getValue());
        printWriter.println("Listeners:");
        if (this.listeners.isEmpty()) {
            printWriter.println("(none)");
            return;
        }
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            printWriter.println("  " + ((SystemStatusAnimationCallback) it.next()));
        }
    }

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationScheduler
    public StateFlow getAnimationState() {
        return this.animationState;
    }

    public final boolean getHasPersistentDot() {
        return this.hasPersistentDot;
    }

    public final Set<SystemStatusAnimationCallback> getListeners() {
        return this.listeners;
    }

    public final AnimatorSet notifyTransitionToPersistentDot(StatusEvent statusEvent) {
        List<PrivacyItem> listEmptyList = this.persistentDotFullPrivacyItemsBackup;
        if (listEmptyList.isEmpty()) {
            PrivacyEvent privacyEvent = statusEvent instanceof PrivacyEvent ? (PrivacyEvent) statusEvent : null;
            if (privacyEvent == null || (listEmptyList = privacyEvent.getPrivacyItems()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        List<PrivacyItem> list = listEmptyList;
        SystemStatusAnimationSchedulerLogger systemStatusAnimationSchedulerLogger = this.logger;
        if (systemStatusAnimationSchedulerLogger != null) {
            systemStatusAnimationSchedulerLogger.logTransitionToPersistentDotCallbackInvoked();
        }
        Set<SystemStatusAnimationCallback> set = this.listeners;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            Animator animatorOnSystemStatusAnimationTransitionToPersistentDot = ((SystemStatusAnimationCallback) it.next()).onSystemStatusAnimationTransitionToPersistentDot(statusEvent != null ? statusEvent.getContentDescription() : null, statusEvent instanceof PrivacyEvent ? list : null);
            if (animatorOnSystemStatusAnimationTransitionToPersistentDot != null) {
                arrayList.add(animatorOnSystemStatusAnimationTransitionToPersistentDot);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ea  */
    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationScheduler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onStatusEvent(com.android.systemui.statusbar.events.StatusEvent r12) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerImpl.onStatusEvent(com.android.systemui.statusbar.events.StatusEvent):void");
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(SystemStatusAnimationCallback systemStatusAnimationCallback) {
        Assert.isMainThread();
        this.listeners.remove(systemStatusAnimationCallback);
        if (this.listeners.isEmpty()) {
            this.coordinator.stopObserving();
        }
    }

    public final void removePersistentDot() {
        Assert.isMainThread();
        Object value = this._animationState.getValue();
        SystemEventAnimationState systemEventAnimationState = SystemEventAnimationState.AnimationQueued;
        MutableStateFlow mutableStateFlow = this.scheduledEvent;
        if (value == systemEventAnimationState) {
            mutableStateFlow.setValue(null);
            this._animationState.setValue(SystemEventAnimationState.Idle);
            return;
        }
        StatusEvent statusEvent = (StatusEvent) mutableStateFlow.getValue();
        if (statusEvent != null) {
            statusEvent.setForceVisible(false);
        }
        this.prePrivacyEvent = null;
        if (this.hasPersistentDot) {
            this.hasPersistentDot = false;
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, "SystemStatusAnimationSchedulerImpl", OpaqueKey$$ExternalSyntheticOutline0.m(this._animationState.getValue(), "removePersistentDot animationState: "), null, 8);
            Assert.isMainThread();
            SystemStatusAnimationSchedulerLogger systemStatusAnimationSchedulerLogger = this.logger;
            if (systemStatusAnimationSchedulerLogger != null) {
                systemStatusAnimationSchedulerLogger.logHidePersistentDotCallbackInvoked();
            }
            Set<SystemStatusAnimationCallback> set = this.listeners;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                Animator animatorOnHidePersistentDot = ((SystemStatusAnimationCallback) it.next()).onHidePersistentDot();
                if (animatorOnHidePersistentDot != null) {
                    arrayList.add(animatorOnHidePersistentDot);
                }
            }
            if (!arrayList.isEmpty()) {
                new AnimatorSet().playTogether(arrayList);
            }
            this.persistentDotFullPrivacyItemsBackup.clear();
            if (this._animationState.getValue() != SystemEventAnimationState.ShowingPersistentDot) {
                if (this._animationState.getValue() == SystemEventAnimationState.AnimationQueued && (this.scheduledEvent.getValue() instanceof PrivacyEvent)) {
                    this.scheduledEvent.setValue(null);
                    this._animationState.setValue(SystemEventAnimationState.Idle);
                    return;
                }
                return;
            }
            Object value2 = this.scheduledEvent.getValue();
            MutableStateFlow mutableStateFlow2 = this._animationState;
            if (value2 != null) {
                mutableStateFlow2.setValue(SystemEventAnimationState.AnimationQueued);
            } else {
                mutableStateFlow2.setValue(SystemEventAnimationState.Idle);
            }
        }
    }

    public final void setHasPersistentDot(boolean z) {
        this.hasPersistentDot = z;
    }

    @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.LifecycleListener
    public final void stop() {
        Executor executor = this.mainExecutor;
        RunnableC16331 runnableC16331 = new RunnableC16331();
        runnableC16331.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(runnableC16331);
    }
}
