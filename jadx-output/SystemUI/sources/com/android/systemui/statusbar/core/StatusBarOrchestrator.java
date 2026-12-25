package com.android.systemui.statusbar.core;

import android.content.res.Resources;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.Dumpable;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.plugins.PluginDependencyProvider;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.shade.ShadeSurface;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shared.statusbar.phone.BarTransitions;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.core.StatusBarOrchestrator;
import com.android.systemui.statusbar.data.model.StatusBarMode;
import com.android.systemui.statusbar.data.repository.HomeStatusBarComponentsRepository;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.domain.interactor.StatusBarIconRefreshInteractor;
import com.android.systemui.statusbar.domain.interactor.StatusBarIconRefreshInteractorImpl;
import com.android.systemui.statusbar.phone.AutoHideController;
import com.android.systemui.statusbar.phone.AutoHideControllerImpl;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.PhoneStatusBarTransitions;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewController;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewEx;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.data.repository.StatusBarWindowStatePerDisplayRepository;
import com.android.wm.shell.bubbles.Bubbles;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Optional;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatusBarOrchestrator implements Dumpable {
    private final AutoHideController autoHideController;
    private final Flow autoHideUpdate;
    private final Flow barModeAppearance;
    private final Flow barModeUpdate;
    private final Flow barTransitionsAndDeviceAsleep;
    private final Optional<Bubbles> bubblesOptional;
    private final Flow controllerAndBouncerShowing;
    private final CoroutineScope coroutineScope;
    private final DemoModeController demoModeController;
    public final int displayId;
    private final DumpManager dumpManager;
    private final String dumpableName;
    private final HomeStatusBarComponentsRepository homeStatusBarComponentsRepository;
    private final CoroutineContext mainContext;
    private final Lazy notificationShadeWindowViewControllerLazy;
    private final MutableStateFlow phoneStatusBarTransitions;
    private final MutableStateFlow phoneStatusBarViewController;
    private final PluginDependencyProvider pluginDependencyProvider;
    private final NotificationRemoteInputManager remoteInputManager;
    private final ShadeInteractor shadeInteractor;
    private final ShadeSurface shadeSurface;
    private final Flow shouldAnimateNextBarModeChange;
    private Job startJob;
    private final StatusBarIconRefreshInteractor statusBarIconRefreshInteractor;
    private final StatusBarInitializer statusBarInitializer;
    private final StatusBarModePerDisplayRepository statusBarModeRepository;
    private final Flow statusBarVisible;
    private final StatusBarWindowController statusBarWindowController;
    private final StatusBarWindowStatePerDisplayRepository statusBarWindowStateRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BarModeAppearance {
        public final boolean animate;
        private final PhoneStatusBarTransitions barTransitions;
        public final boolean isTransientShown;
        private final StatusBarMode statusBarMode;

        public BarModeAppearance(boolean z, PhoneStatusBarTransitions phoneStatusBarTransitions, StatusBarMode statusBarMode, boolean z2) {
            this.animate = z;
            this.barTransitions = phoneStatusBarTransitions;
            this.statusBarMode = statusBarMode;
            this.isTransientShown = z2;
        }

        public final PhoneStatusBarTransitions component2() {
            return this.barTransitions;
        }

        public final StatusBarMode component3() {
            return this.statusBarMode;
        }

        public final BarModeAppearance copy(boolean z, PhoneStatusBarTransitions phoneStatusBarTransitions, StatusBarMode statusBarMode, boolean z2) {
            return new BarModeAppearance(z, phoneStatusBarTransitions, statusBarMode, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BarModeAppearance)) {
                return false;
            }
            BarModeAppearance barModeAppearance = (BarModeAppearance) obj;
            return this.animate == barModeAppearance.animate && Intrinsics.areEqual(this.barTransitions, barModeAppearance.barTransitions) && this.statusBarMode == barModeAppearance.statusBarMode && this.isTransientShown == barModeAppearance.isTransientShown;
        }

        public final boolean getAnimate() {
            return this.animate;
        }

        public final PhoneStatusBarTransitions getBarTransitions() {
            return this.barTransitions;
        }

        public final StatusBarMode getStatusBarMode() {
            return this.statusBarMode;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isTransientShown) + ((this.statusBarMode.hashCode() + ((this.barTransitions.hashCode() + (Boolean.hashCode(this.animate) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "BarModeAppearance(animate=" + this.animate + ", barTransitions=" + this.barTransitions + ", statusBarMode=" + this.statusBarMode + ", isTransientShown=" + this.isTransientShown + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        StatusBarOrchestrator create(int i, CoroutineScope coroutineScope, StatusBarWindowStatePerDisplayRepository statusBarWindowStatePerDisplayRepository, StatusBarModePerDisplayRepository statusBarModePerDisplayRepository, StatusBarInitializer statusBarInitializer, StatusBarWindowController statusBarWindowController, StatusBarIconRefreshInteractor statusBarIconRefreshInteractor, AutoHideController autoHideController);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.core.StatusBarOrchestrator$start$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.core.StatusBarOrchestrator$start$1$1, reason: invalid class name and collision with other inner class name */
        final class C04501 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusBarOrchestrator this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.core.StatusBarOrchestrator$start$1$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes.dex */
            public final class C04511 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ StatusBarOrchestrator this$0;

                public /* synthetic */ C04511(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            Pair pair = (Pair) obj;
                            PhoneStatusBarViewController phoneStatusBarViewController = (PhoneStatusBarViewController) pair.component1();
                            boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                            this.this$0.getClass();
                            phoneStatusBarViewController.setImportantForAccessibility(zBooleanValue ? 4 : 0);
                            break;
                        case 1:
                            StatusBarOrchestrator.access$updateBubblesVisibility(this.this$0, ((Boolean) obj).booleanValue());
                            break;
                        case 2:
                            BarModeAppearance barModeAppearance = (BarModeAppearance) obj;
                            StatusBarOrchestrator.access$updateBarMode(this.this$0, barModeAppearance.getAnimate(), barModeAppearance.getBarTransitions(), barModeAppearance.getStatusBarMode());
                            break;
                        default:
                            ((AutoHideControllerImpl) this.this$0.autoHideController).touchAutoHide();
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04501(StatusBarOrchestrator statusBarOrchestrator, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusBarOrchestrator;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04501(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04501) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.this$0.controllerAndBouncerShowing;
                    StatusBarOrchestrator statusBarOrchestrator = this.this$0;
                    C04511 c04511 = new C04511(0);
                    c04511.this$0 = statusBarOrchestrator;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c04511, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.core.StatusBarOrchestrator$start$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusBarOrchestrator this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.core.StatusBarOrchestrator$start$1$2$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes.dex */
            public final class C04521 implements FlowCollector {
                public static final C04521 INSTANCE = new C04521();

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Pair pair = (Pair) obj;
                    PhoneStatusBarTransitions phoneStatusBarTransitions = (PhoneStatusBarTransitions) pair.component1();
                    if (((Boolean) pair.component2()).booleanValue()) {
                        BarTransitions.BarBackgroundDrawable barBackgroundDrawable = phoneStatusBarTransitions.mBarBackground;
                        if (barBackgroundDrawable.mAnimating) {
                            barBackgroundDrawable.mAnimating = false;
                            barBackgroundDrawable.invalidateSelf();
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(StatusBarOrchestrator statusBarOrchestrator, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusBarOrchestrator;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.this$0.barTransitionsAndDeviceAsleep;
                    this.label = 1;
                    if (flow.collect(C04521.INSTANCE, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.core.StatusBarOrchestrator$start$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusBarOrchestrator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(StatusBarOrchestrator statusBarOrchestrator, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusBarOrchestrator;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.this$0.statusBarVisible;
                    StatusBarOrchestrator statusBarOrchestrator = this.this$0;
                    C04501.C04511 c04511 = new C04501.C04511(i2);
                    c04511.this$0 = statusBarOrchestrator;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c04511, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.core.StatusBarOrchestrator$start$1$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusBarOrchestrator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(StatusBarOrchestrator statusBarOrchestrator, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusBarOrchestrator;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.this$0.barModeUpdate;
                    StatusBarOrchestrator statusBarOrchestrator = this.this$0;
                    C04501.C04511 c04511 = new C04501.C04511(2);
                    c04511.this$0 = statusBarOrchestrator;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c04511, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.core.StatusBarOrchestrator$start$1$5, reason: invalid class name */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusBarOrchestrator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(StatusBarOrchestrator statusBarOrchestrator, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusBarOrchestrator;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.this$0.autoHideUpdate;
                    StatusBarOrchestrator statusBarOrchestrator = this.this$0;
                    C04501.C04511 c04511 = new C04501.C04511(3);
                    c04511.this$0 = statusBarOrchestrator;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c04511, this) == coroutine_suspended) {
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

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = StatusBarOrchestrator.this.new AnonymousClass1(continuation);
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
            StatusBarOrchestrator.this.dumpManager.registerCriticalDumpable(StatusBarOrchestrator.this.dumpableName, StatusBarOrchestrator.this);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04501(StatusBarOrchestrator.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(StatusBarOrchestrator.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(StatusBarOrchestrator.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(StatusBarOrchestrator.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(StatusBarOrchestrator.this, null), 7);
            return Unit.INSTANCE;
        }
    }

    public StatusBarOrchestrator(int i, CoroutineScope coroutineScope, StatusBarWindowStatePerDisplayRepository statusBarWindowStatePerDisplayRepository, StatusBarModePerDisplayRepository statusBarModePerDisplayRepository, StatusBarInitializer statusBarInitializer, StatusBarWindowController statusBarWindowController, StatusBarIconRefreshInteractor statusBarIconRefreshInteractor, CoroutineContext coroutineContext, AutoHideController autoHideController, DemoModeController demoModeController, PluginDependencyProvider pluginDependencyProvider, NotificationRemoteInputManager notificationRemoteInputManager, Lazy lazy, ShadeSurface shadeSurface, Optional<Bubbles> optional, DumpManager dumpManager, PowerInteractor powerInteractor, PrimaryBouncerInteractor primaryBouncerInteractor, HomeStatusBarComponentsRepository homeStatusBarComponentsRepository, ShadeInteractor shadeInteractor) {
        this.displayId = i;
        this.coroutineScope = coroutineScope;
        this.statusBarWindowStateRepository = statusBarWindowStatePerDisplayRepository;
        this.statusBarModeRepository = statusBarModePerDisplayRepository;
        this.statusBarInitializer = statusBarInitializer;
        this.statusBarWindowController = statusBarWindowController;
        this.statusBarIconRefreshInteractor = statusBarIconRefreshInteractor;
        this.mainContext = coroutineContext;
        this.autoHideController = autoHideController;
        this.demoModeController = demoModeController;
        this.pluginDependencyProvider = pluginDependencyProvider;
        this.remoteInputManager = notificationRemoteInputManager;
        this.notificationShadeWindowViewControllerLazy = lazy;
        this.shadeSurface = shadeSurface;
        this.bubblesOptional = optional;
        this.dumpManager = dumpManager;
        this.homeStatusBarComponentsRepository = homeStatusBarComponentsRepository;
        this.shadeInteractor = shadeInteractor;
        this.dumpableName = i != 0 ? ListPopupWindow$$ExternalSyntheticOutline0.m(i, "StatusBarOrchestrator") : "StatusBarOrchestrator";
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.phoneStatusBarViewController = MutableStateFlow;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.phoneStatusBarTransitions = MutableStateFlow2;
        Flow flowCombine = FlowKt.combine(statusBarModePerDisplayRepository.isTransientShown(), powerInteractor.isAwake(), statusBarWindowStatePerDisplayRepository.getWindowState(), shadeInteractor.isAnyExpanded(), new StatusBarOrchestrator$shouldAnimateNextBarModeChange$1(5, null));
        this.shouldAnimateNextBarModeChange = flowCombine;
        this.controllerAndBouncerShowing = FlowKt.combine(FlowKt.filterNotNull(MutableStateFlow), primaryBouncerInteractor.isShowing(), StatusBarOrchestrator$controllerAndBouncerShowing$3.INSTANCE);
        this.barTransitionsAndDeviceAsleep = FlowKt.combine(FlowKt.filterNotNull(MutableStateFlow2), powerInteractor.isAsleep(), StatusBarOrchestrator$barTransitionsAndDeviceAsleep$3.INSTANCE);
        this.statusBarVisible = FlowKt.combine(statusBarModePerDisplayRepository.getStatusBarMode(), statusBarWindowStatePerDisplayRepository.getWindowState(), new StatusBarOrchestrator$statusBarVisible$1(3, null));
        Flow flowCombine2 = FlowKt.combine(flowCombine, FlowKt.filterNotNull(MutableStateFlow2), statusBarModePerDisplayRepository.getStatusBarMode(), statusBarModePerDisplayRepository.isTransientShown(), StatusBarOrchestrator$barModeAppearance$3.INSTANCE);
        this.barModeAppearance = flowCombine2;
        final int i2 = 0;
        this.barModeUpdate = FlowKt.distinctUntilChangedBy(flowCombine2, new Function1() { // from class: com.android.systemui.statusbar.core.StatusBarOrchestrator$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                StatusBarOrchestrator.BarModeAppearance barModeAppearance = (StatusBarOrchestrator.BarModeAppearance) obj;
                switch (i2) {
                    case 0:
                        return new Pair(barModeAppearance.getBarTransitions(), barModeAppearance.getStatusBarMode());
                    default:
                        return new Triple(barModeAppearance.getBarTransitions(), barModeAppearance.getStatusBarMode(), Boolean.valueOf(barModeAppearance.isTransientShown));
                }
            }
        });
        final int i3 = 1;
        this.autoHideUpdate = FlowKt.distinctUntilChangedBy(flowCombine2, new Function1() { // from class: com.android.systemui.statusbar.core.StatusBarOrchestrator$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                StatusBarOrchestrator.BarModeAppearance barModeAppearance = (StatusBarOrchestrator.BarModeAppearance) obj;
                switch (i3) {
                    case 0:
                        return new Pair(barModeAppearance.getBarTransitions(), barModeAppearance.getStatusBarMode());
                    default:
                        return new Triple(barModeAppearance.getBarTransitions(), barModeAppearance.getStatusBarMode(), Boolean.valueOf(barModeAppearance.isTransientShown));
                }
            }
        });
    }

    public static final void access$updateBarMode(StatusBarOrchestrator statusBarOrchestrator, boolean z, PhoneStatusBarTransitions phoneStatusBarTransitions, StatusBarMode statusBarMode) {
        int i;
        if (statusBarOrchestrator.demoModeController.isInDemoMode) {
            return;
        }
        switch (statusBarMode.ordinal()) {
            case 0:
                i = 1;
                break;
            case 1:
                i = 3;
                break;
            case 2:
                i = 6;
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 7;
                break;
            case 5:
                i = 0;
                break;
            case 6:
                i = 8;
                break;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
        }
        phoneStatusBarTransitions.transitionTo(i, z);
    }

    public static final void access$updateBubblesVisibility(StatusBarOrchestrator statusBarOrchestrator, boolean z) {
        if (statusBarOrchestrator.displayId != 0) {
            return;
        }
        Optional<Bubbles> optional = statusBarOrchestrator.bubblesOptional;
        StatusBarOrchestrator$updateBubblesVisibility$1 statusBarOrchestrator$updateBubblesVisibility$1 = new StatusBarOrchestrator$updateBubblesVisibility$1();
        statusBarOrchestrator$updateBubblesVisibility$1.$statusBarVisible = z;
        VarHandle.storeStoreFence();
        optional.ifPresent(statusBarOrchestrator$updateBubblesVisibility$1);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        PhoneStatusBarViewEx phoneStatusBarViewEx;
        printWriter.println(this.statusBarWindowStateRepository.getWindowState().getValue());
        CentralSurfaces.dumpBarTransitions(printWriter, "PhoneStatusBarTransitions", (BarTransitions) this.phoneStatusBarTransitions.getValue());
        HomeStatusBarComponent homeStatusBarComponent = (HomeStatusBarComponent) ((Map) this.homeStatusBarComponentsRepository.getComponentsByDisplayId().getValue()).get(Integer.valueOf(this.displayId));
        if (homeStatusBarComponent == null || (phoneStatusBarViewEx = homeStatusBarComponent.getPhoneStatusBarViewEx()) == null) {
            return;
        }
        phoneStatusBarViewEx.dump(printWriter, strArr);
    }

    public final void start() throws Resources.NotFoundException {
        this.startJob = CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, this.mainContext, null, new AnonymousClass1(null), 5);
        StatusBarInitializer statusBarInitializer = this.statusBarInitializer;
        StatusBarOrchestrator$setUpAutoHide$1 statusBarOrchestrator$setUpAutoHide$1 = new StatusBarOrchestrator$setUpAutoHide$1();
        statusBarOrchestrator$setUpAutoHide$1.this$0 = this;
        VarHandle.storeStoreFence();
        statusBarInitializer.setStatusBarViewUpdatedListener(statusBarOrchestrator$setUpAutoHide$1);
        ((StatusBarWindowControllerImpl) this.statusBarWindowController).attach$1();
        this.pluginDependencyProvider.allowPluginDependency(DarkIconDispatcher.class);
        this.pluginDependencyProvider.allowPluginDependency(StatusBarStateController.class);
        AutoHideController autoHideController = this.autoHideController;
        StatusBarOrchestrator$setUpAutoHide$1 statusBarOrchestrator$setUpAutoHide$12 = new StatusBarOrchestrator$setUpAutoHide$1();
        statusBarOrchestrator$setUpAutoHide$12.this$0 = this;
        VarHandle.storeStoreFence();
        autoHideController.setStatusBar(statusBarOrchestrator$setUpAutoHide$12);
        ((StatusBarIconRefreshInteractorImpl) this.statusBarIconRefreshInteractor).start();
    }

    public final void stop() {
        this.dumpManager.unregisterDumpable(this.dumpableName);
        ((StatusBarIconRefreshInteractorImpl) this.statusBarIconRefreshInteractor).stop();
        Job job = this.startJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.startJob = null;
    }
}
