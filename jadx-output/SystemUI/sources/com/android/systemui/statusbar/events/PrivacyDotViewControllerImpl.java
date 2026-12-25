package com.android.systemui.statusbar.events;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Trace;
import android.view.Display;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.annotations.GuardedBy;
import com.android.systemui.R;
import com.android.systemui.ScreenDecorations;
import com.android.systemui.controls.management.StructureAdapter$StructureHolder$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.privacy.PrivacyConfig;
import com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.data.repository.HomeStatusBarComponentsRepository;
import com.android.systemui.statusbar.events.PrivacyDotViewController;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewEx;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.leak.RotationUtils;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PrivacyDotViewControllerImpl implements PrivacyDotViewController {
    private static final Companion Companion = new Companion();
    private static final String PRIVACY_DOT_HIDE_ANIMATION_TRACE = "PrivacyDotView#hideAnimation";
    private static final String PRIVACY_DOT_SHOW_ANIMATION_TRACE = "PrivacyDotView#showAnimation";
    private final SystemStatusAnimationScheduler animationScheduler;
    public View bl;
    public View br;
    private Boolean cachedIsMiddleOrHighAnimLevel;
    private Runnable cancelRunnable;
    private final ConfigurationController configurationController;
    private final PrivacyDotViewControllerImpl$configurationListener$1 configurationListener;
    private final StatusBarContentInsetsProvider contentInsetsProvider;
    public final int displayId;
    private final HomeStatusBarComponentsRepository homeStatusBarComponentRepository;
    private final PrivacyDotViewControllerImpl$insetsChangedListener$1 insetsChangedListener;
    private final WakefulnessLifecycle.Observer mWakefulnessObserver;
    private final Executor mainExecutor;
    private final PowerInteractor powerInteractor;
    private final Lazy shadeDisplaysInteractor;
    private final ShadeInteractor shadeInteractor;
    private PrivacyDotViewController.ShowingListener showingListener;
    private final StatusBarStateController stateController;
    private final PrivacyDotViewControllerImpl$statusBarStateListener$1 statusBarStateListener;
    private final SystemStatusAnimationCallback systemStatusAnimationCallback;
    public View tl;
    public View tr;
    private final DelayableExecutor uiExecutor;
    private final WakefulnessLifecycle wakefulnessLifecycle;
    public boolean wakefulnessObserverAdded;
    private ViewState currentViewState = new ViewState(false, false, false, R.color.privacy_chip_background, false, false, true, true, false, null, null, null, null, false, 0, 0, 0, -1, null, null, null, 0, 0);

    @GuardedBy({"lock"})
    private ViewState nextViewState = ViewState.copy$default(getCurrentViewState(), false, false, 0, false, false, false, false, null, null, null, null, false, 0, 0, 0, null, null, null, 0, 0, 8388607);
    private final Object lock = new Object();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ AvControlsChipInteractor $avControlsChipInteractor;
        int label;
        final /* synthetic */ PrivacyDotViewControllerImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C04541 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ PrivacyDotViewControllerImpl this$0;

            public /* synthetic */ C04541(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        Object obj2 = this.this$0.lock;
                        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
                        synchronized (obj2) {
                            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, false, 0, false, false, false, zBooleanValue, null, null, null, null, false, 0, 0, 0, null, null, null, 0, 0, 8388351));
                        }
                        return Unit.INSTANCE;
                    default:
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        PrivacyDotViewControllerKt.access$dlog("needShow " + zBooleanValue2);
                        Object obj3 = this.this$0.lock;
                        PrivacyDotViewControllerImpl privacyDotViewControllerImpl2 = this.this$0;
                        synchronized (obj3) {
                            privacyDotViewControllerImpl2.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl2.nextViewState, false, false, 0, false, zBooleanValue2, false, false, null, null, null, null, false, 0, 0, 0, null, null, null, 0, 0, 8388543));
                        }
                        return Unit.INSTANCE;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AvControlsChipInteractor avControlsChipInteractor, PrivacyDotViewControllerImpl privacyDotViewControllerImpl, Continuation continuation) {
            super(2, continuation);
            this.$avControlsChipInteractor = avControlsChipInteractor;
            this.this$0 = privacyDotViewControllerImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$avControlsChipInteractor, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow stateFlowIsShowingAvChip;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AvControlsChipInteractor avControlsChipInteractor = this.$avControlsChipInteractor;
                if (avControlsChipInteractor == null || (stateFlowIsShowingAvChip = avControlsChipInteractor.isShowingAvChip()) == null) {
                    return Unit.INSTANCE;
                }
                PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
                C04541 c04541 = new C04541(0);
                c04541.this$0 = privacyDotViewControllerImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsShowingAvChip.collect(c04541, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int I$0;
        Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PrivacyDotViewControllerImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow stateFlowIsQsExpanded;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ShadeInteractor shadeInteractor = PrivacyDotViewControllerImpl.this.shadeInteractor;
                if (shadeInteractor != null && (stateFlowIsQsExpanded = shadeInteractor.isQsExpanded()) != null) {
                    PrivacyDotViewControllerImpl privacyDotViewControllerImpl = PrivacyDotViewControllerImpl.this;
                    Flow flowCombine = FlowKt.combine(stateFlowIsQsExpanded, privacyDotViewControllerImpl.shadeInteractor.isSeparateQsExpanded(), privacyDotViewControllerImpl.powerInteractor.isInteractive(), new PrivacyDotViewControllerImpl$2$1$1(4, null));
                    AnonymousClass1.C04541 c04541 = new AnonymousClass1.C04541(i2);
                    c04541.this$0 = privacyDotViewControllerImpl;
                    VarHandle.storeStoreFence();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(stateFlowIsQsExpanded);
                    this.I$0 = 0;
                    this.label = 1;
                    if (flowCombine.collect(c04541, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        PrivacyDotViewControllerImpl create(CoroutineScope coroutineScope, ConfigurationController configurationController, StatusBarContentInsetsProvider statusBarContentInsetsProvider, int i, SystemStatusAnimationScheduler systemStatusAnimationScheduler, AvControlsChipInteractor avControlsChipInteractor);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl$hideDotView$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    public final class RunnableC16291 implements Runnable {
        public /* synthetic */ View $dot;
        public /* synthetic */ PrivacyDotViewControllerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.$dot.setVisibility(4);
            PrivacyDotViewController.ShowingListener showingListener = this.this$0.getShowingListener();
            if (showingListener != null) {
                ((ScreenDecorations.AnonymousClass2) showingListener).onPrivacyDotHidden(this.$dot);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl$stop$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC16301 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ PrivacyDotViewControllerImpl this$0;

        public /* synthetic */ RunnableC16301(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    SystemStatusAnimationScheduler systemStatusAnimationScheduler = this.this$0.animationScheduler;
                    SystemStatusAnimationCallback systemStatusAnimationCallback = this.this$0.systemStatusAnimationCallback;
                    SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl = (SystemStatusAnimationSchedulerImpl) systemStatusAnimationScheduler;
                    systemStatusAnimationSchedulerImpl.getClass();
                    systemStatusAnimationSchedulerImpl.removeCallback(systemStatusAnimationCallback);
                    return;
                case 1:
                    if (this.this$0.nextViewState.getViewInitialized()) {
                        View view = this.this$0.tl;
                        if (view == null) {
                            view = null;
                        }
                        int iM = StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.ongoing_appops_dot_diameter, view);
                        Object obj = this.this$0.lock;
                        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
                        synchronized (obj) {
                            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, false, 0, false, false, false, false, null, null, null, null, false, 0, 0, 0, null, null, null, 0, iM, 4194303));
                        }
                        return;
                    }
                    return;
                case 2:
                    SystemStatusAnimationScheduler systemStatusAnimationScheduler2 = this.this$0.animationScheduler;
                    SystemStatusAnimationCallback systemStatusAnimationCallback2 = this.this$0.systemStatusAnimationCallback;
                    SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl2 = (SystemStatusAnimationSchedulerImpl) systemStatusAnimationScheduler2;
                    systemStatusAnimationSchedulerImpl2.getClass();
                    systemStatusAnimationSchedulerImpl2.addCallback(systemStatusAnimationCallback2);
                    return;
                default:
                    PrivacyDotViewControllerImpl.access$processNextViewState(this.this$0);
                    return;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl$updateCornerMarginAndPadding$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    public final class RunnableC16311 implements Runnable {
        public /* synthetic */ int $dotMargin;
        public /* synthetic */ int $paddingBottom;
        public /* synthetic */ int $paddingTop;
        public /* synthetic */ PrivacyDotViewControllerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
            int i = this.$paddingTop;
            int i2 = this.$paddingBottom;
            int i3 = this.$dotMargin;
            synchronized (privacyDotViewControllerImpl) {
                privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, false, 0, false, false, false, false, null, null, null, null, false, 0, i, i2, null, null, null, i3, 0, 6193151));
            }
        }
    }

    public PrivacyDotViewControllerImpl(Executor executor, CoroutineScope coroutineScope, StatusBarStateController statusBarStateController, ConfigurationController configurationController, StatusBarContentInsetsProvider statusBarContentInsetsProvider, PowerInteractor powerInteractor, WakefulnessLifecycle wakefulnessLifecycle, SystemStatusAnimationScheduler systemStatusAnimationScheduler, ShadeInteractor shadeInteractor, AvControlsChipInteractor avControlsChipInteractor, DelayableExecutor delayableExecutor, int i, Lazy lazy, HomeStatusBarComponentsRepository homeStatusBarComponentsRepository) {
        this.mainExecutor = executor;
        this.stateController = statusBarStateController;
        this.configurationController = configurationController;
        this.contentInsetsProvider = statusBarContentInsetsProvider;
        this.powerInteractor = powerInteractor;
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.animationScheduler = systemStatusAnimationScheduler;
        this.shadeInteractor = shadeInteractor;
        this.uiExecutor = delayableExecutor;
        this.displayId = i;
        this.shadeDisplaysInteractor = lazy;
        this.homeStatusBarComponentRepository = homeStatusBarComponentsRepository;
        PrivacyDotViewControllerImpl$mWakefulnessObserver$1 privacyDotViewControllerImpl$mWakefulnessObserver$1 = new PrivacyDotViewControllerImpl$mWakefulnessObserver$1();
        privacyDotViewControllerImpl$mWakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = privacyDotViewControllerImpl$mWakefulnessObserver$1;
        PrivacyDotViewControllerImpl$insetsChangedListener$1 privacyDotViewControllerImpl$insetsChangedListener$1 = new PrivacyDotViewControllerImpl$insetsChangedListener$1();
        privacyDotViewControllerImpl$insetsChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.insetsChangedListener = privacyDotViewControllerImpl$insetsChangedListener$1;
        PrivacyDotViewControllerImpl$configurationListener$1 privacyDotViewControllerImpl$configurationListener$1 = new PrivacyDotViewControllerImpl$configurationListener$1();
        privacyDotViewControllerImpl$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = privacyDotViewControllerImpl$configurationListener$1;
        PrivacyDotViewControllerImpl$statusBarStateListener$1 privacyDotViewControllerImpl$statusBarStateListener$1 = new PrivacyDotViewControllerImpl$statusBarStateListener$1();
        privacyDotViewControllerImpl$statusBarStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarStateListener = privacyDotViewControllerImpl$statusBarStateListener$1;
        StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = (StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider;
        statusBarContentInsetsProviderImpl.getClass();
        statusBarContentInsetsProviderImpl.addCallback((StatusBarContentInsetsChangedListener) privacyDotViewControllerImpl$insetsChangedListener$1);
        configurationController.addCallback(privacyDotViewControllerImpl$configurationListener$1);
        statusBarStateController.addCallback(privacyDotViewControllerImpl$statusBarStateListener$1);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(avControlsChipInteractor, this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(null), 7);
        PrivacyDotViewControllerImpl$systemStatusAnimationCallback$1 privacyDotViewControllerImpl$systemStatusAnimationCallback$1 = new PrivacyDotViewControllerImpl$systemStatusAnimationCallback$1();
        privacyDotViewControllerImpl$systemStatusAnimationCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.systemStatusAnimationCallback = privacyDotViewControllerImpl$systemStatusAnimationCallback$1;
    }

    public static final void access$addWakefulnessObserverIfNeeded(PrivacyDotViewControllerImpl privacyDotViewControllerImpl) {
        if (privacyDotViewControllerImpl.wakefulnessObserverAdded) {
            return;
        }
        privacyDotViewControllerImpl.wakefulnessLifecycle.addObserver(privacyDotViewControllerImpl.mWakefulnessObserver);
        privacyDotViewControllerImpl.wakefulnessObserverAdded = true;
        boolean z = privacyDotViewControllerImpl.wakefulnessLifecycle.getWakefulness() == 2;
        synchronized (privacyDotViewControllerImpl.lock) {
            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, false, 0, false, false, z, false, null, null, null, null, false, 0, 0, 0, null, null, null, 0, 0, 8388479));
        }
    }

    public static final void access$processNextViewState(PrivacyDotViewControllerImpl privacyDotViewControllerImpl) {
        ViewState viewStateCopy$default;
        View designatedCorner;
        PrivacyDotViewControllerKt.access$dlog("processNextViewState: ");
        synchronized (privacyDotViewControllerImpl.lock) {
            viewStateCopy$default = ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, false, 0, false, false, false, false, null, null, null, null, false, 0, 0, 0, null, null, null, 0, 0, 8388607);
        }
        PrivacyDotViewControllerKt.access$dlog("resolveState " + viewStateCopy$default);
        if (!viewStateCopy$default.getViewInitialized()) {
            PrivacyDotViewControllerKt.access$dlog("resolveState: view is not initialized. skipping");
            return;
        }
        if (viewStateCopy$default.equals(privacyDotViewControllerImpl.getCurrentViewState())) {
            PrivacyDotViewControllerKt.access$dlog("resolveState: skipping");
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(viewStateCopy$default.getDesignatedCorner(), privacyDotViewControllerImpl.getCurrentViewState().getDesignatedCorner());
        if (viewStateCopy$default.getRotation() != privacyDotViewControllerImpl.getCurrentViewState().getRotation() || !zAreEqual) {
            int rotation = viewStateCopy$default.getRotation();
            int paddingTop = viewStateCopy$default.getPaddingTop();
            int paddingBottom = viewStateCopy$default.getPaddingBottom();
            for (View view : privacyDotViewControllerImpl.getViews()) {
                view.setPadding(0, paddingTop, 0, paddingBottom);
                PrivacyDotCorner privacyDotCornerRotatedCorner = PrivacyDotCornerKt.rotatedCorner(privacyDotViewControllerImpl.cornerForView(view), rotation);
                ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity = privacyDotCornerRotatedCorner.getGravity();
                ((FrameLayout.LayoutParams) view.requireViewById(R.id.privacy_dot).getLayoutParams()).gravity = privacyDotCornerRotatedCorner.getInnerGravity();
            }
        }
        if (viewStateCopy$default.needsLayout(privacyDotViewControllerImpl.getCurrentViewState()) || viewStateCopy$default.shouldShowDot() != privacyDotViewControllerImpl.getCurrentViewState().shouldShowDot()) {
            privacyDotViewControllerImpl.setCornerSizes(viewStateCopy$default);
            if (viewStateCopy$default.shouldShowDot()) {
                Iterator<Object> it = privacyDotViewControllerImpl.getViews().iterator();
                while (it.hasNext()) {
                    ((View) it.next()).requestLayout();
                }
            }
        }
        if (!zAreEqual) {
            View designatedCorner2 = privacyDotViewControllerImpl.getCurrentViewState().getDesignatedCorner();
            if (designatedCorner2 != null) {
                designatedCorner2.setContentDescription(null);
            }
            View designatedCorner3 = viewStateCopy$default.getDesignatedCorner();
            if (designatedCorner3 != null) {
                designatedCorner3.setContentDescription(viewStateCopy$default.getContentDescription());
            }
            View designatedCorner4 = viewStateCopy$default.getDesignatedCorner();
            if (viewStateCopy$default.shouldShowDot()) {
                PrivacyDotViewController.ShowingListener showingListener = privacyDotViewControllerImpl.getShowingListener();
                if (showingListener != null) {
                    ((ScreenDecorations.AnonymousClass2) showingListener).onPrivacyDotShown(designatedCorner4);
                }
                if (designatedCorner4 != null) {
                    designatedCorner4.clearAnimation();
                    designatedCorner4.setVisibility(0);
                    designatedCorner4.setAlpha(0.0f);
                    designatedCorner4.animate().alpha(1.0f).setDuration(300L).start();
                }
            }
        } else if (!Intrinsics.areEqual(viewStateCopy$default.getContentDescription(), privacyDotViewControllerImpl.getCurrentViewState().getContentDescription()) && (designatedCorner = viewStateCopy$default.getDesignatedCorner()) != null) {
            designatedCorner.setContentDescription(viewStateCopy$default.getContentDescription());
        }
        privacyDotViewControllerImpl.updateDotView(viewStateCopy$default);
        privacyDotViewControllerImpl.setCurrentViewState(viewStateCopy$default);
    }

    public static final void access$removeWakefulnessObserverIfNeeded(PrivacyDotViewControllerImpl privacyDotViewControllerImpl) {
        if (privacyDotViewControllerImpl.wakefulnessObserverAdded) {
            privacyDotViewControllerImpl.wakefulnessLifecycle.removeObserver(privacyDotViewControllerImpl.mWakefulnessObserver);
            privacyDotViewControllerImpl.wakefulnessObserverAdded = false;
        }
    }

    public static final void access$setNewLayoutRects(PrivacyDotViewControllerImpl privacyDotViewControllerImpl) {
        List<Rect> layoutRects = privacyDotViewControllerImpl.getLayoutRects();
        synchronized (privacyDotViewControllerImpl.lock) {
            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, false, 0, false, false, false, false, layoutRects.get(1), layoutRects.get(2), layoutRects.get(3), layoutRects.get(0), false, 0, 0, 0, null, null, null, 0, 0, 8380927));
        }
    }

    public static final void access$updateStatusBarState(PrivacyDotViewControllerImpl privacyDotViewControllerImpl) {
        synchronized (privacyDotViewControllerImpl.lock) {
            ViewState viewState = privacyDotViewControllerImpl.nextViewState;
            boolean zBooleanValue = ((Boolean) privacyDotViewControllerImpl.shadeInteractor.isShadeAnyExpanded().getValue()).booleanValue();
            Lazy lazy = privacyDotViewControllerImpl.shadeDisplaysInteractor;
            if (lazy != null) {
                zBooleanValue = zBooleanValue && ((Number) ((ShadeDisplaysInteractor) lazy.get()).getDisplayId().getValue()).intValue() == privacyDotViewControllerImpl.displayId;
            }
            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(viewState, false, false, 0, zBooleanValue, false, false, false, null, null, null, null, false, 0, 0, 0, null, null, null, 0, 0, 8388591));
        }
    }

    private final List<Rect> getLayoutRects() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Rect[]{this.contentInsetsProvider.getStatusBarContentAreaForRotation(3), this.contentInsetsProvider.getStatusBarContentAreaForRotation(0), this.contentInsetsProvider.getStatusBarContentAreaForRotation(1), this.contentInsetsProvider.getStatusBarContentAreaForRotation(2)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCornerVisibilities(int i) {
        for (View view : getViews()) {
            view.setVisibility(i);
            if (i == 0) {
                PrivacyDotViewController.ShowingListener showingListener = getShowingListener();
                if (showingListener != null) {
                    ((ScreenDecorations.AnonymousClass2) showingListener).onPrivacyDotShown(view);
                }
            } else {
                PrivacyDotViewController.ShowingListener showingListener2 = getShowingListener();
                if (showingListener2 != null) {
                    ((ScreenDecorations.AnonymousClass2) showingListener2).onPrivacyDotHidden(view);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setNextViewState(ViewState viewState) {
        this.nextViewState = viewState;
        PrivacyDotViewControllerKt.access$dlog("scheduleUpdate: ");
        Runnable runnable = this.cancelRunnable;
        if (runnable != null) {
            runnable.run();
        }
        DelayableExecutor delayableExecutor = this.uiExecutor;
        RunnableC16301 runnableC16301 = new RunnableC16301(3);
        runnableC16301.this$0 = this;
        VarHandle.storeStoreFence();
        this.cancelRunnable = delayableExecutor.executeDelayed(runnableC16301, 100L);
    }

    public final int activeRotationForCorner(View view, boolean z) {
        View view2 = this.tr;
        if (view2 == null) {
            view2 = null;
        }
        if (Intrinsics.areEqual(view, view2)) {
            return z ? 1 : 0;
        }
        View view3 = this.tl;
        if (view3 == null) {
            view3 = null;
        }
        if (Intrinsics.areEqual(view, view3)) {
            return z ? 0 : 3;
        }
        View view4 = this.br;
        return Intrinsics.areEqual(view, view4 != null ? view4 : null) ? z ? 2 : 1 : z ? 3 : 2;
    }

    public final PrivacyDotCorner cornerForView(View view) {
        View view2 = this.tl;
        if (view2 == null) {
            view2 = null;
        }
        if (Intrinsics.areEqual(view, view2)) {
            return PrivacyDotCorner.TopLeft;
        }
        View view3 = this.tr;
        if (view3 == null) {
            view3 = null;
        }
        if (Intrinsics.areEqual(view, view3)) {
            return PrivacyDotCorner.TopRight;
        }
        View view4 = this.bl;
        if (view4 == null) {
            view4 = null;
        }
        if (Intrinsics.areEqual(view, view4)) {
            return PrivacyDotCorner.BottomLeft;
        }
        View view5 = this.br;
        if (view5 == null) {
            view5 = null;
        }
        if (Intrinsics.areEqual(view, view5)) {
            return PrivacyDotCorner.BottomRight;
        }
        Path$$ExternalSyntheticBUOutline0.m("not a corner view");
        return null;
    }

    @Override // com.android.systemui.statusbar.events.PrivacyDotViewController
    public ViewState getCurrentViewState() {
        return this.currentViewState;
    }

    public final boolean getIsMiddleOrHighAnimLevel(Context context) {
        if (this.cachedIsMiddleOrHighAnimLevel == null) {
            this.cachedIsMiddleOrHighAnimLevel = Boolean.valueOf(ScrimUtil.isMiddleOrHighAnimLevel(context, false));
        }
        return Intrinsics.areEqual(this.cachedIsMiddleOrHighAnimLevel, Boolean.TRUE);
    }

    @Override // com.android.systemui.statusbar.events.PrivacyDotViewController
    public PrivacyDotViewController.ShowingListener getShowingListener() {
        return this.showingListener;
    }

    public final DelayableExecutor getUiExecutor() {
        return this.uiExecutor;
    }

    @Override // com.android.systemui.statusbar.events.PrivacyDotViewController
    public Sequence getViews() {
        View view = this.tl;
        if (view == null) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        View[] viewArr = new View[4];
        if (view == null) {
            view = null;
        }
        viewArr[0] = view;
        View view2 = this.tr;
        if (view2 == null) {
            view2 = null;
        }
        viewArr[1] = view2;
        View view3 = this.br;
        if (view3 == null) {
            view3 = null;
        }
        viewArr[2] = view3;
        View view4 = this.bl;
        viewArr[3] = view4 != null ? view4 : null;
        return SequencesKt__SequencesKt.sequenceOf((Object[]) viewArr);
    }

    @Override // com.android.systemui.statusbar.events.PrivacyDotViewController
    public void hideDotView(View view, boolean z) {
        view.clearAnimation();
        Trace.traceBegin(8L, "PrivacyDotView#hideAnimation animate=" + z);
        if (z) {
            ViewPropertyAnimator viewPropertyAnimatorAlpha = view.animate().setDuration(160L).setInterpolator(Interpolators.ALPHA_OUT).alpha(0.0f);
            RunnableC16291 runnableC16291 = new RunnableC16291();
            runnableC16291.$dot = view;
            runnableC16291.this$0 = this;
            VarHandle.storeStoreFence();
            viewPropertyAnimatorAlpha.withEndAction(runnableC16291).start();
        } else {
            view.setVisibility(4);
            PrivacyDotViewController.ShowingListener showingListener = getShowingListener();
            if (showingListener != null) {
                ((ScreenDecorations.AnonymousClass2) showingListener).onPrivacyDotHidden(view);
            }
        }
        Trace.traceEnd(8L);
    }

    @Override // com.android.systemui.statusbar.events.PrivacyDotViewController
    public void initialize(View view, View view2, View view3, View view4) {
        PhoneStatusBarViewEx phoneStatusBarViewEx;
        View view5 = this.tl;
        if (view5 != null && this.tr != null && this.bl != null && this.br != null && Intrinsics.areEqual(view5, view)) {
            View view6 = this.tr;
            if (view6 == null) {
                view6 = null;
            }
            if (Intrinsics.areEqual(view6, view2)) {
                View view7 = this.bl;
                if (view7 == null) {
                    view7 = null;
                }
                if (Intrinsics.areEqual(view7, view3)) {
                    View view8 = this.br;
                    if (view8 == null) {
                        view8 = null;
                    }
                    if (Intrinsics.areEqual(view8, view4)) {
                        return;
                    }
                }
            }
        }
        PrivacyDotViewControllerKt.debug = true;
        this.tl = view;
        this.tr = view2;
        this.bl = view3;
        this.br = view4;
        boolean zIsLayoutRtl = this.configurationController.isLayoutRtl();
        View view9 = this.tl;
        if (view9 == null) {
            view9 = null;
        }
        View viewSelectDesignatedCorner = selectDesignatedCorner(RotationUtils.getExactRotation(view9.getContext()), zIsLayoutRtl);
        PrivacyDotCorner privacyDotCornerCornerForView = viewSelectDesignatedCorner != null ? cornerForView(viewSelectDesignatedCorner) : null;
        Executor executor = this.mainExecutor;
        RunnableC16301 runnableC16301 = new RunnableC16301(2);
        runnableC16301.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(runnableC16301);
        Rect statusBarContentAreaForRotation = this.contentInsetsProvider.getStatusBarContentAreaForRotation(3);
        int statusBarPaddingTop = 0;
        Rect statusBarContentAreaForRotation2 = this.contentInsetsProvider.getStatusBarContentAreaForRotation(0);
        Rect statusBarContentAreaForRotation3 = this.contentInsetsProvider.getStatusBarContentAreaForRotation(1);
        Rect statusBarContentAreaForRotation4 = this.contentInsetsProvider.getStatusBarContentAreaForRotation(2);
        HomeStatusBarComponent homeStatusBarComponent = (HomeStatusBarComponent) ((Map) this.homeStatusBarComponentRepository.getComponentsByDisplayId().getValue()).get(Integer.valueOf(this.displayId));
        if (homeStatusBarComponent != null && (phoneStatusBarViewEx = homeStatusBarComponent.getPhoneStatusBarViewEx()) != null) {
            statusBarPaddingTop = phoneStatusBarViewEx.getStatusBarPaddingTop(null);
        }
        int i = statusBarPaddingTop;
        View view10 = this.tl;
        int iM = StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.ongoing_appops_dot_diameter, view10 != null ? view10 : null);
        synchronized (this.lock) {
            setNextViewState(ViewState.copy$default(this.nextViewState, false, false, 0, false, false, false, false, statusBarContentAreaForRotation2, statusBarContentAreaForRotation3, statusBarContentAreaForRotation4, statusBarContentAreaForRotation, zIsLayoutRtl, 0, i, 0, privacyDotCornerCornerForView, viewSelectDesignatedCorner, null, 0, iM, 3359230));
        }
    }

    public final View selectDesignatedCorner(int i, boolean z) {
        View view = this.tl;
        if (view == null) {
            return null;
        }
        if (i == 0) {
            if (z) {
                if (view == null) {
                    return null;
                }
                return view;
            }
            View view2 = this.tr;
            if (view2 == null) {
                return null;
            }
            return view2;
        }
        if (i == 1) {
            if (z) {
                View view3 = this.tr;
                if (view3 == null) {
                    return null;
                }
                return view3;
            }
            View view4 = this.br;
            if (view4 == null) {
                return null;
            }
            return view4;
        }
        if (i == 2) {
            if (z) {
                View view5 = this.br;
                if (view5 == null) {
                    return null;
                }
                return view5;
            }
            View view6 = this.bl;
            if (view6 == null) {
                return null;
            }
            return view6;
        }
        if (i != 3) {
            Path$$ExternalSyntheticBUOutline0.m$1("unknown rotation");
            return null;
        }
        if (!z) {
            if (view == null) {
                return null;
            }
            return view;
        }
        View view7 = this.bl;
        if (view7 == null) {
            return null;
        }
        return view7;
    }

    @Override // com.android.systemui.statusbar.events.PrivacyDotViewController
    public void setCornerSizes(ViewState viewState) {
        boolean layoutRtl = viewState.getLayoutRtl();
        Point point = new Point();
        View view = this.tl;
        if (view == null) {
            view = null;
        }
        Display display = view.getContext().getDisplay();
        if (display != null) {
            display.getRealSize(point);
        }
        View view2 = this.tl;
        if (view2 == null) {
            view2 = null;
        }
        int exactRotation = RotationUtils.getExactRotation(view2.getContext());
        int i = (exactRotation == 1 || exactRotation == 3) ? point.y : point.x;
        View view3 = this.tl;
        if (view3 == null) {
            view3 = null;
        }
        Rect rectContentRectForRotation = viewState.contentRectForRotation(activeRotationForCorner(view3, layoutRtl));
        View view4 = this.tl;
        if (view4 == null) {
            view4 = null;
        }
        view4.setPadding(0, viewState.getPaddingTop(), 0, viewState.getPaddingBottom());
        View view5 = this.tl;
        if (view5 == null) {
            view5 = null;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view5.getLayoutParams();
        layoutParams.topMargin = rectContentRectForRotation.top;
        layoutParams.height = rectContentRectForRotation.height();
        layoutParams.width = viewState.getDotMargin() > 0 ? viewState.getDotMargin() : layoutRtl ? rectContentRectForRotation.left : i - rectContentRectForRotation.right;
        View view6 = this.tr;
        if (view6 == null) {
            view6 = null;
        }
        Rect rectContentRectForRotation2 = viewState.contentRectForRotation(activeRotationForCorner(view6, layoutRtl));
        View view7 = this.tr;
        if (view7 == null) {
            view7 = null;
        }
        view7.setPadding(0, viewState.getPaddingTop(), 0, viewState.getPaddingBottom());
        View view8 = this.tr;
        if (view8 == null) {
            view8 = null;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view8.getLayoutParams();
        layoutParams2.topMargin = rectContentRectForRotation2.top;
        layoutParams2.height = rectContentRectForRotation2.height();
        layoutParams2.width = viewState.getDotMargin() > 0 ? viewState.getDotMargin() : layoutRtl ? rectContentRectForRotation2.left : i - rectContentRectForRotation2.right;
        View view9 = this.br;
        if (view9 == null) {
            view9 = null;
        }
        Rect rectContentRectForRotation3 = viewState.contentRectForRotation(activeRotationForCorner(view9, layoutRtl));
        View view10 = this.br;
        if (view10 == null) {
            view10 = null;
        }
        view10.setPadding(0, viewState.getPaddingTop(), 0, viewState.getPaddingBottom());
        View view11 = this.br;
        if (view11 == null) {
            view11 = null;
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) view11.getLayoutParams();
        layoutParams3.topMargin = rectContentRectForRotation3.top;
        layoutParams3.height = rectContentRectForRotation3.height();
        layoutParams3.width = viewState.getDotMargin() > 0 ? viewState.getDotMargin() : layoutRtl ? rectContentRectForRotation3.left : i - rectContentRectForRotation3.right;
        View view12 = this.bl;
        if (view12 == null) {
            view12 = null;
        }
        Rect rectContentRectForRotation4 = viewState.contentRectForRotation(activeRotationForCorner(view12, layoutRtl));
        View view13 = this.bl;
        if (view13 == null) {
            view13 = null;
        }
        view13.setPadding(0, viewState.getPaddingTop(), 0, viewState.getPaddingBottom());
        View view14 = this.bl;
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) (view14 != null ? view14 : null).getLayoutParams();
        layoutParams4.topMargin = rectContentRectForRotation4.top;
        layoutParams4.height = rectContentRectForRotation4.height();
        layoutParams4.width = viewState.getDotMargin() > 0 ? viewState.getDotMargin() : layoutRtl ? rectContentRectForRotation4.left : i - rectContentRectForRotation4.right;
    }

    @Override // com.android.systemui.statusbar.events.PrivacyDotViewController
    public void setCurrentViewState(ViewState viewState) {
        this.currentViewState = viewState;
    }

    @Override // com.android.systemui.statusbar.events.PrivacyDotViewController
    public void setNewRotation(int i) throws Throwable {
        Object obj;
        PhoneStatusBarViewEx phoneStatusBarViewEx;
        PrivacyDotViewControllerKt.access$dlog("updateRotation: " + i);
        synchronized (this.lock) {
            if (i == this.nextViewState.getRotation()) {
                return;
            }
            boolean layoutRtl = this.nextViewState.getLayoutRtl();
            setCornerVisibilities(4);
            View viewSelectDesignatedCorner = selectDesignatedCorner(i, layoutRtl);
            PrivacyDotCorner privacyDotCornerCornerForView = viewSelectDesignatedCorner != null ? cornerForView(viewSelectDesignatedCorner) : null;
            HomeStatusBarComponent homeStatusBarComponent = (HomeStatusBarComponent) ((Map) this.homeStatusBarComponentRepository.getComponentsByDisplayId().getValue()).get(Integer.valueOf(this.displayId));
            int statusBarPaddingTop = (homeStatusBarComponent == null || (phoneStatusBarViewEx = homeStatusBarComponent.getPhoneStatusBarViewEx()) == null) ? 0 : phoneStatusBarViewEx.getStatusBarPaddingTop(Integer.valueOf(i));
            Object obj2 = this.lock;
            synchronized (obj2) {
                try {
                    obj = obj2;
                    try {
                        setNextViewState(ViewState.copy$default(this.nextViewState, false, false, 0, false, false, false, false, null, null, null, null, false, i, statusBarPaddingTop, 0, privacyDotCornerCornerForView, viewSelectDesignatedCorner, null, 0, 0, 7553023));
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = obj2;
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.events.PrivacyDotViewController
    public void setShowingListener(PrivacyDotViewController.ShowingListener showingListener) {
        this.showingListener = showingListener;
    }

    @Override // com.android.systemui.statusbar.events.PrivacyDotViewController
    public void showDotView(View view, boolean z) {
        view.clearAnimation();
        Trace.traceBegin(8L, "PrivacyDotView#showAnimation animate=" + z);
        if (z) {
            view.setVisibility(0);
            view.setAlpha(0.0f);
            view.animate().alpha(1.0f).setDuration(160L).setInterpolator(Interpolators.ALPHA_IN).start();
        } else {
            view.setVisibility(0);
            view.setAlpha(1.0f);
        }
        Trace.traceEnd(8L);
        PrivacyDotViewController.ShowingListener showingListener = getShowingListener();
        if (showingListener != null) {
            ((ScreenDecorations.AnonymousClass2) showingListener).onPrivacyDotShown(view);
        }
    }

    public final void stop() {
        StatusBarContentInsetsProvider statusBarContentInsetsProvider = this.contentInsetsProvider;
        PrivacyDotViewControllerImpl$insetsChangedListener$1 privacyDotViewControllerImpl$insetsChangedListener$1 = this.insetsChangedListener;
        StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = (StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider;
        statusBarContentInsetsProviderImpl.getClass();
        statusBarContentInsetsProviderImpl.removeCallback((StatusBarContentInsetsChangedListener) privacyDotViewControllerImpl$insetsChangedListener$1);
        this.configurationController.removeCallback(this.configurationListener);
        this.stateController.removeCallback(this.statusBarStateListener);
        Executor executor = this.mainExecutor;
        RunnableC16301 runnableC16301 = new RunnableC16301(0);
        runnableC16301.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(runnableC16301);
    }

    public final void updateCornerMarginAndPadding(int i, int i2, int i3) {
        DelayableExecutor delayableExecutor = this.uiExecutor;
        if (delayableExecutor != null) {
            RunnableC16311 runnableC16311 = new RunnableC16311();
            runnableC16311.this$0 = this;
            runnableC16311.$paddingTop = i2;
            runnableC16311.$paddingBottom = i3;
            runnableC16311.$dotMargin = i;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(runnableC16311);
        }
    }

    @Override // com.android.systemui.statusbar.events.PrivacyDotViewController
    public void updateDotView(ViewState viewState) {
        if (viewState.getDotSize() != getCurrentViewState().getDotSize()) {
            Iterator<Object> it = getViews().iterator();
            while (it.hasNext()) {
                ImageView imageView = (ImageView) ((View) it.next()).findViewById(R.id.privacy_dot);
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.system_animation_ongoing_dot);
                }
            }
        }
        boolean zShouldShowDot = viewState.shouldShowDot();
        boolean z = false;
        if (zShouldShowDot && viewState.getDesignatedCorner() != null) {
            View designatedCorner = viewState.getDesignatedCorner();
            Drawable drawable = ((ImageView) designatedCorner.findViewById(R.id.privacy_dot)).getDrawable();
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
            if (gradientDrawable != null) {
                viewState.getSystemPrivacyEventLocationOnlyIsActive();
                int persistentDotFillColorRes = viewState.getPersistentDotFillColorRes();
                PrivacyConfig.Companion.getClass();
                int color = designatedCorner.getContext().getColor(persistentDotFillColorRes);
                int color2 = designatedCorner.getContext().getColor(R.color.transparent);
                ColorStateList color3 = gradientDrawable.getColor();
                if (color3 == null || color3.getDefaultColor() != color) {
                    gradientDrawable.setColor(color);
                }
                gradientDrawable.setStroke(0, color2);
            }
        }
        if (zShouldShowDot != getCurrentViewState().shouldShowDot()) {
            if (zShouldShowDot && viewState.getDesignatedCorner() != null) {
                showDotView(viewState.getDesignatedCorner(), getIsMiddleOrHighAnimLevel(viewState.getDesignatedCorner().getContext()));
                return;
            }
            if (zShouldShowDot || viewState.getDesignatedCorner() == null) {
                return;
            }
            boolean isMiddleOrHighAnimLevel = getIsMiddleOrHighAnimLevel(viewState.getDesignatedCorner().getContext());
            View designatedCorner2 = viewState.getDesignatedCorner();
            if (!viewState.getShadeExpanded() && isMiddleOrHighAnimLevel) {
                z = true;
            }
            hideDotView(designatedCorner2, z);
        }
    }
}
