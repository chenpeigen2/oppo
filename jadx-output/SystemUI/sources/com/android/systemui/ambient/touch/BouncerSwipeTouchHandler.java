package com.android.systemui.ambient.touch;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.Log;
import android.view.GestureDetector;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.ambient.touch.BouncerSwipeTouchHandler;
import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.ambient.touch.dagger.BouncerSwipeModule$$ExternalSyntheticLambda0;
import com.android.systemui.ambient.touch.scrim.ScrimController;
import com.android.systemui.ambient.touch.scrim.ScrimManager;
import com.android.systemui.ambient.touch.scrim.ScrimManager$$ExternalSyntheticLambda0;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wm.shell.animation.FlingAnimationUtils;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerSwipeTouchHandler implements TouchHandler {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BouncerSwipeTouchHandler";
    private final ActivityStarter activityStarter;
    public final float bouncerZoneScreenPercentage;
    private Boolean capture;
    private final Optional<CentralSurfaces> centralSurfaces;
    private final CommunalViewModel communalViewModel;
    public float currentExpansion;
    private ScrimController currentScrimController;
    public boolean expanded;
    private final FlingAnimationUtils flingAnimationUtils;
    private final FlingAnimationUtils flingAnimationUtilsClosing;
    public boolean isKeyguardScreenRotationAllowed;
    public boolean isUserTrackingExpansionDisabled;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardStateController keyguardStateController;
    public final float minBouncerZoneScreenPercentage;
    private final NotificationShadeWindowController notificationShadeWindowController;
    private final GestureDetector.OnGestureListener onGestureListener;
    private final SceneInteractor sceneInteractor;
    private final ScrimManager scrimManager;
    private final ScrimManager.Callback scrimManagerCallback;
    private final ShadeRepository shadeRepository;
    public boolean touchAvailable;
    private TouchHandler.TouchSession touchSession;
    private final UiEventLogger uiEventLogger;
    private final ValueAnimatorCreator valueAnimatorCreator;
    private VelocityTracker velocityTracker;
    private final VelocityTrackerFactory velocityTrackerFactory;
    private final Lazy windowRootView$delegate;
    private final Optional<Provider> windowRootViewProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00761 implements FlowCollector {
            public /* synthetic */ BouncerSwipeTouchHandler this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.this$0.onGlanceableTouchAvailable(((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BouncerSwipeTouchHandler.this.new AnonymousClass1(continuation);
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
                Flow glanceableTouchAvailable = BouncerSwipeTouchHandler.this.communalViewModel.getGlanceableTouchAvailable();
                BouncerSwipeTouchHandler bouncerSwipeTouchHandler = BouncerSwipeTouchHandler.this;
                C00761 c00761 = new C00761();
                c00761.this$0 = bouncerSwipeTouchHandler;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (glanceableTouchAvailable.collect(c00761, this) == coroutine_suspended) {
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
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DreamEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DreamEvent[] $VALUES;
        public static final DreamEvent DREAM_BOUNCER_FULLY_VISIBLE;
        public static final DreamEvent DREAM_SWIPED;
        private final int mId;

        static {
            DreamEvent dreamEvent = new DreamEvent("DREAM_SWIPED", 0, 988);
            DREAM_SWIPED = dreamEvent;
            DreamEvent dreamEvent2 = new DreamEvent("DREAM_BOUNCER_FULLY_VISIBLE", 1, 1056);
            DREAM_BOUNCER_FULLY_VISIBLE = dreamEvent2;
            DreamEvent[] dreamEventArr = {dreamEvent, dreamEvent2};
            $VALUES = dreamEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dreamEventArr);
        }

        public DreamEvent(String str, int i, int i2) {
            this.mId = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static DreamEvent valueOf(String str) {
            return (DreamEvent) Enum.valueOf(DreamEvent.class, str);
        }

        public static DreamEvent[] values() {
            return (DreamEvent[]) $VALUES.clone();
        }

        public int getId() {
            return this.mId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ValueAnimatorCreator {
        ValueAnimator create(float f, float f2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface VelocityTrackerFactory {
        VelocityTracker obtain();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$onSessionStart$2, reason: invalid class name */
    public final class AnonymousClass2 implements TouchHandler.TouchSession.Callback {
        public /* synthetic */ BouncerSwipeTouchHandler this$0;

        @Override // com.android.systemui.ambient.touch.TouchHandler.TouchSession.Callback
        public final void onRemoved() {
            BouncerSwipeTouchHandler bouncerSwipeTouchHandler = this.this$0;
            if (Intrinsics.areEqual(bouncerSwipeTouchHandler.capture, Boolean.TRUE)) {
                bouncerSwipeTouchHandler.shadeRepository.setLegacyShadeTracking(false);
            }
            VelocityTracker velocityTracker = bouncerSwipeTouchHandler.velocityTracker;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            bouncerSwipeTouchHandler.velocityTracker = null;
            ScrimManager scrimManager = bouncerSwipeTouchHandler.scrimManager;
            ScrimManager.Callback callback = bouncerSwipeTouchHandler.scrimManagerCallback;
            Executor executor = scrimManager.mExecutor;
            ScrimManager$$ExternalSyntheticLambda0 scrimManager$$ExternalSyntheticLambda0 = new ScrimManager$$ExternalSyntheticLambda0(1);
            scrimManager$$ExternalSyntheticLambda0.f$0 = scrimManager;
            scrimManager$$ExternalSyntheticLambda0.f$1 = callback;
            VarHandle.storeStoreFence();
            executor.execute(scrimManager$$ExternalSyntheticLambda0);
            bouncerSwipeTouchHandler.capture = null;
            bouncerSwipeTouchHandler.touchSession = null;
            bouncerSwipeTouchHandler.isUserTrackingExpansionDisabled = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$onSessionStart$3, reason: invalid class name */
    public final class AnonymousClass3 implements InputChannelCompat$InputEventListener {
        public /* synthetic */ BouncerSwipeTouchHandler this$0;

        @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
        public final void onInputEvent(InputEvent inputEvent) {
            BouncerSwipeTouchHandler.access$onMotionEvent(this.this$0, inputEvent);
        }
    }

    /* renamed from: $r8$lambda$y44ft6vFfAkL8iS9uy2gnld7R-g, reason: not valid java name */
    public static WindowRootView m5457$r8$lambda$y44ft6vFfAkL8iS9uy2gnld7Rg(BouncerSwipeTouchHandler bouncerSwipeTouchHandler) {
        return (WindowRootView) bouncerSwipeTouchHandler.windowRootViewProvider.get().get();
    }

    public BouncerSwipeTouchHandler(CoroutineScope coroutineScope, ScrimManager scrimManager, Optional<CentralSurfaces> optional, NotificationShadeWindowController notificationShadeWindowController, ValueAnimatorCreator valueAnimatorCreator, VelocityTrackerFactory velocityTrackerFactory, CommunalViewModel communalViewModel, FlingAnimationUtils flingAnimationUtils, FlingAnimationUtils flingAnimationUtils2, float f, float f2, UiEventLogger uiEventLogger, ActivityStarter activityStarter, KeyguardInteractor keyguardInteractor, SceneInteractor sceneInteractor, ShadeRepository shadeRepository, Optional<Provider> optional2, KeyguardStateController keyguardStateController, final CommunalSettingsInteractor communalSettingsInteractor) {
        this.scrimManager = scrimManager;
        this.centralSurfaces = optional;
        this.notificationShadeWindowController = notificationShadeWindowController;
        this.valueAnimatorCreator = valueAnimatorCreator;
        this.velocityTrackerFactory = velocityTrackerFactory;
        this.communalViewModel = communalViewModel;
        this.flingAnimationUtils = flingAnimationUtils;
        this.flingAnimationUtilsClosing = flingAnimationUtils2;
        this.bouncerZoneScreenPercentage = f;
        this.minBouncerZoneScreenPercentage = f2;
        this.uiEventLogger = uiEventLogger;
        this.activityStarter = activityStarter;
        this.keyguardInteractor = keyguardInteractor;
        this.sceneInteractor = sceneInteractor;
        this.shadeRepository = shadeRepository;
        this.windowRootViewProvider = optional2;
        this.keyguardStateController = keyguardStateController;
        BouncerSwipeTouchHandler$scrimManagerCallback$1 bouncerSwipeTouchHandler$scrimManagerCallback$1 = new BouncerSwipeTouchHandler$scrimManagerCallback$1();
        bouncerSwipeTouchHandler$scrimManagerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.scrimManagerCallback = bouncerSwipeTouchHandler$scrimManagerCallback$1;
        BouncerSwipeTouchHandler$$ExternalSyntheticLambda0 bouncerSwipeTouchHandler$$ExternalSyntheticLambda0 = new BouncerSwipeTouchHandler$$ExternalSyntheticLambda0();
        bouncerSwipeTouchHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowRootView$delegate = LazyKt__LazyJVMKt.lazy(bouncerSwipeTouchHandler$$ExternalSyntheticLambda0);
        this.onGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$onGestureListener$1
            /* JADX WARN: Removed duplicated region for block: B:60:0x015d  */
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onScroll(android.view.MotionEvent r11, android.view.MotionEvent r12, float r13, float r14) {
                /*
                    Method dump skipped, instructions count: 360
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$onGestureListener$1.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
            }
        };
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }

    public static final void access$onMotionEvent(final BouncerSwipeTouchHandler bouncerSwipeTouchHandler, InputEvent inputEvent) {
        TouchHandler.TouchSession touchSession;
        ValueAnimator valueAnimator;
        if (!(inputEvent instanceof MotionEvent)) {
            Log.e(TAG, "non MotionEvent received:" + inputEvent);
            return;
        }
        MotionEvent motionEvent = (MotionEvent) inputEvent;
        int action = motionEvent.getAction();
        if (action != 1 && action != 3) {
            VelocityTracker velocityTracker = bouncerSwipeTouchHandler.velocityTracker;
            velocityTracker.getClass();
            velocityTracker.addMovement(motionEvent);
            return;
        }
        if (Intrinsics.areEqual(bouncerSwipeTouchHandler.capture, Boolean.TRUE)) {
            bouncerSwipeTouchHandler.communalViewModel.onResetTouchState();
        }
        TouchHandler.TouchSession touchSession2 = bouncerSwipeTouchHandler.touchSession;
        if (touchSession2 != null) {
            ((TouchMonitor.TouchSessionImpl) touchSession2).pop();
        }
        Boolean bool = bouncerSwipeTouchHandler.capture;
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        if (bouncerSwipeTouchHandler.isUserTrackingExpansionDisabled) {
            bouncerSwipeTouchHandler.isUserTrackingExpansionDisabled = false;
            return;
        }
        VelocityTracker velocityTracker2 = bouncerSwipeTouchHandler.velocityTracker;
        velocityTracker2.getClass();
        velocityTracker2.computeCurrentVelocity(1000);
        VelocityTracker velocityTracker3 = bouncerSwipeTouchHandler.velocityTracker;
        velocityTracker3.getClass();
        float yVelocity = velocityTracker3.getYVelocity();
        VelocityTracker velocityTracker4 = bouncerSwipeTouchHandler.velocityTracker;
        velocityTracker4.getClass();
        boolean zShouldExpandBouncer = bouncerSwipeTouchHandler.shouldExpandBouncer(yVelocity, velocityTracker4.getXVelocity(), 0.5f, bouncerSwipeTouchHandler.currentExpansion);
        bouncerSwipeTouchHandler.expanded = zShouldExpandBouncer;
        float f = zShouldExpandBouncer ? 0.0f : 1.0f;
        if (f == 0.0f) {
            bouncerSwipeTouchHandler.uiEventLogger.log(DreamEvent.DREAM_SWIPED);
        }
        if (!bouncerSwipeTouchHandler.centralSurfaces.isPresent() || ((Boolean) bouncerSwipeTouchHandler.keyguardInteractor.isKeyguardDismissible().getValue()).booleanValue() || (touchSession = bouncerSwipeTouchHandler.touchSession) == null) {
            return;
        }
        float fHeight = ((TouchMonitor.TouchSessionImpl) touchSession).getBounds().height();
        float f2 = bouncerSwipeTouchHandler.currentExpansion;
        float f3 = fHeight * f2;
        float f4 = fHeight * f;
        ValueAnimator valueAnimatorCreate = ((BouncerSwipeModule$$ExternalSyntheticLambda0) bouncerSwipeTouchHandler.valueAnimatorCreator).create(f2, f);
        BouncerSwipeTouchHandler$createExpansionAnimator$1 bouncerSwipeTouchHandler$createExpansionAnimator$1 = new BouncerSwipeTouchHandler$createExpansionAnimator$1();
        bouncerSwipeTouchHandler$createExpansionAnimator$1.this$0 = bouncerSwipeTouchHandler;
        VarHandle.storeStoreFence();
        valueAnimatorCreate.addUpdateListener(bouncerSwipeTouchHandler$createExpansionAnimator$1);
        if (f == 0.0f) {
            valueAnimatorCreate.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$createExpansionAnimator$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.this$0.uiEventLogger.log(BouncerSwipeTouchHandler.DreamEvent.DREAM_BOUNCER_FULLY_VISIBLE);
                }
            });
        }
        if (f == 1.0f) {
            valueAnimator = valueAnimatorCreate;
            bouncerSwipeTouchHandler.flingAnimationUtilsClosing.apply(valueAnimator, f3, f4, yVelocity, fHeight);
        } else {
            valueAnimator = valueAnimatorCreate;
            bouncerSwipeTouchHandler.flingAnimationUtils.apply(valueAnimator, f3, f4, yVelocity, fHeight);
        }
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WindowRootView getWindowRootView() {
        return (WindowRootView) this.windowRootView$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPanelExpansion(float f) {
        this.currentExpansion = f;
        ShadeExpansionChangeEvent shadeExpansionChangeEvent = new ShadeExpansionChangeEvent(f, this.expanded, true);
        ScrimController scrimController = this.currentScrimController;
        if (scrimController != null) {
            scrimController.expand(shadeExpansionChangeEvent);
        }
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public void getTouchInitiationRegion(Rect rect, Region region, Rect rect2) {
        int iWidth = rect.width();
        int iHeight = rect.height();
        float f = iHeight;
        int iRound = Math.round((1.0f - this.minBouncerZoneScreenPercentage) * f);
        Rect rect3 = new Rect(0, Math.round((1.0f - this.bouncerZoneScreenPercentage) * f), iWidth, iHeight);
        region.op(rect, Region.Op.UNION);
        if (rect2 != null) {
            region.op(rect2, Region.Op.DIFFERENCE);
        }
        if (rect2 != null) {
            rect3.top = (int) Math.max(rect3.top, (int) Math.min(Math.max(0.0d, rect2.bottom), iRound));
        }
        region.union(rect3);
    }

    public final void onGlanceableTouchAvailable(boolean z) {
        this.touchAvailable = z;
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public void onSessionStart(TouchHandler.TouchSession touchSession) {
        ((BouncerSwipeModule$$ExternalSyntheticLambda0) this.velocityTrackerFactory).getClass();
        VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
        this.velocityTracker = velocityTrackerObtain;
        this.touchSession = touchSession;
        if (velocityTrackerObtain != null) {
            velocityTrackerObtain.clear();
        }
        ScrimManager scrimManager = this.scrimManager;
        ScrimManager.Callback callback = this.scrimManagerCallback;
        Executor executor = scrimManager.mExecutor;
        ScrimManager$$ExternalSyntheticLambda0 scrimManager$$ExternalSyntheticLambda0 = new ScrimManager$$ExternalSyntheticLambda0(0);
        scrimManager$$ExternalSyntheticLambda0.f$0 = scrimManager;
        scrimManager$$ExternalSyntheticLambda0.f$1 = callback;
        VarHandle.storeStoreFence();
        executor.execute(scrimManager$$ExternalSyntheticLambda0);
        this.isKeyguardScreenRotationAllowed = ((KeyguardStateControllerImpl) this.keyguardStateController).mOplusKeyguardStateController.isKeyguardScreenRotationAllowed();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        TouchMonitor.TouchSessionImpl touchSessionImpl = (TouchMonitor.TouchSessionImpl) touchSession;
        touchSessionImpl.mCallbacks.add(anonymousClass2);
        touchSessionImpl.registerGestureListener(this.onGestureListener);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        touchSessionImpl.mEventListeners.add(anonymousClass3);
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public /* bridge */ /* synthetic */ void setIsEnabled(Boolean bool) {
        super.setIsEnabled(bool);
    }

    public final boolean shouldExpandBouncer(float f, float f2, float f3, float f4) {
        double dAbs = Math.abs((float) Math.hypot(f2, f));
        boolean z = false;
        if (dAbs >= this.flingAnimationUtils.getMinVelocityPxPerSecond() ? f > 0.0f : f4 > f3) {
            z = true;
        }
        return !z;
    }
}
