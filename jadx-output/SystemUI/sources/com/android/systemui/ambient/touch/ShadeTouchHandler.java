package com.android.systemui.ambient.touch;

import android.app.DreamManager;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.GestureDetector;
import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.NotificationShadeWindowViewController;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeTouchHandler implements TouchHandler {
    private Boolean capture;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final CommunalViewModel communalViewModel;
    private final DreamManager dreamManager;
    public final int initiationHeight;
    private final SceneInteractor sceneInteractor;
    private final ShadeViewController shadeViewController;
    private final Optional<CentralSurfaces> surfaces;
    public boolean touchAvailable;
    private final Lazy windowRootView$delegate;
    private final Optional<Provider> windowRootViewProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ambient.touch.ShadeTouchHandler$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.ambient.touch.ShadeTouchHandler$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00771 implements FlowCollector {
            public /* synthetic */ ShadeTouchHandler this$0;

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
            return ShadeTouchHandler.this.new AnonymousClass1(continuation);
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
                Flow glanceableTouchAvailable = ShadeTouchHandler.this.communalViewModel.getGlanceableTouchAvailable();
                ShadeTouchHandler shadeTouchHandler = ShadeTouchHandler.this;
                C00771 c00771 = new C00771();
                c00771.this$0 = shadeTouchHandler;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (glanceableTouchAvailable.collect(c00771, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.ambient.touch.ShadeTouchHandler$onSessionStart$1, reason: invalid class name and case insensitive filesystem */
    public final class C11901 implements TouchHandler.TouchSession.Callback {
        public /* synthetic */ ShadeTouchHandler this$0;

        @Override // com.android.systemui.ambient.touch.TouchHandler.TouchSession.Callback
        public final void onRemoved() {
            this.this$0.capture = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ambient.touch.ShadeTouchHandler$onSessionStart$2, reason: invalid class name */
    public final class AnonymousClass2 implements InputChannelCompat$InputEventListener {
        public /* synthetic */ TouchHandler.TouchSession $session;
        public /* synthetic */ ShadeTouchHandler this$0;

        @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
        public final void onInputEvent(InputEvent inputEvent) {
            ShadeTouchHandler shadeTouchHandler = this.this$0;
            if (inputEvent instanceof MotionEvent) {
                Boolean bool = shadeTouchHandler.capture;
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(bool, bool2)) {
                    ShadeTouchHandler.access$sendTouchEvent(shadeTouchHandler, (MotionEvent) inputEvent);
                }
                MotionEvent motionEvent = (MotionEvent) inputEvent;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (Intrinsics.areEqual(shadeTouchHandler.capture, bool2)) {
                        shadeTouchHandler.communalViewModel.onResetTouchState();
                    }
                    ((TouchMonitor.TouchSessionImpl) this.$session).pop();
                }
            }
        }
    }

    public static WindowRootView $r8$lambda$6gEyLOlPiwP7eZc0XZ4sS3sR7UQ(ShadeTouchHandler shadeTouchHandler) {
        return (WindowRootView) shadeTouchHandler.windowRootViewProvider.get().get();
    }

    public ShadeTouchHandler(CoroutineScope coroutineScope, Optional<CentralSurfaces> optional, ShadeViewController shadeViewController, DreamManager dreamManager, CommunalViewModel communalViewModel, CommunalSettingsInteractor communalSettingsInteractor, CommunalSceneInteractor communalSceneInteractor, SceneInteractor sceneInteractor, Optional<Provider> optional2, int i) {
        this.surfaces = optional;
        this.shadeViewController = shadeViewController;
        this.dreamManager = dreamManager;
        this.communalViewModel = communalViewModel;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
        this.sceneInteractor = sceneInteractor;
        this.windowRootViewProvider = optional2;
        this.initiationHeight = i;
        ShadeTouchHandler$$ExternalSyntheticLambda0 shadeTouchHandler$$ExternalSyntheticLambda0 = new ShadeTouchHandler$$ExternalSyntheticLambda0();
        shadeTouchHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowRootView$delegate = LazyKt__LazyJVMKt.lazy(shadeTouchHandler$$ExternalSyntheticLambda0);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }

    public static final void access$sendTouchEvent(ShadeTouchHandler shadeTouchHandler, MotionEvent motionEvent) {
        if (!shadeTouchHandler.communalSettingsInteractor.isCommunalFlagEnabled() || shadeTouchHandler.dreamManager.isDreaming()) {
            shadeTouchHandler.shadeViewController.handleExternalTouch(motionEvent);
            return;
        }
        if (((Boolean) shadeTouchHandler.communalSceneInteractor.isIdleOnCommunal().getValue()).booleanValue()) {
            NotificationShadeWindowViewController notificationShadeWindowViewController = ((CentralSurfacesImpl) shadeTouchHandler.surfaces.get()).getNotificationShadeWindowViewController();
            NotificationShadeWindowView notificationShadeWindowView = notificationShadeWindowViewController.mView;
            boolean z = true;
            try {
                notificationShadeWindowViewController.mHandlingExternalTouch = true;
                if (motionEvent.getActionMasked() == 0) {
                    notificationShadeWindowViewController.mExternalTouchIntercepted = false;
                }
                if (!notificationShadeWindowView.dispatchTouchEvent(motionEvent)) {
                    notificationShadeWindowViewController.mHandlingExternalTouch = false;
                    return;
                }
                if (!notificationShadeWindowViewController.mUseDragDownHelperForTouch || !notificationShadeWindowViewController.mDragDownHelper.isDraggingDown) {
                    z = false;
                }
                notificationShadeWindowViewController.mExternalTouchIntercepted = z;
                if (!z) {
                    notificationShadeWindowViewController.mExternalTouchIntercepted = notificationShadeWindowView.onInterceptTouchEvent(motionEvent);
                }
                if (notificationShadeWindowViewController.mExternalTouchIntercepted) {
                    notificationShadeWindowView.onTouchEvent(motionEvent);
                }
                notificationShadeWindowViewController.mHandlingExternalTouch = false;
            } catch (Throwable th) {
                notificationShadeWindowViewController.mHandlingExternalTouch = false;
                throw th;
            }
        }
    }

    private final WindowRootView getWindowRootView() {
        return (WindowRootView) this.windowRootView$delegate.getValue();
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public void getTouchInitiationRegion(Rect rect, Region region, Rect rect2) {
        Region.Op op = Region.Op.UNION;
        region.op(rect, op);
        if (rect2 != null) {
            region.op(rect2, Region.Op.DIFFERENCE);
        }
        Rect rect3 = new Rect(rect);
        rect3.inset(0, 0, 0, rect3.height() - this.initiationHeight);
        region.op(rect3, op);
    }

    public final void onGlanceableTouchAvailable(boolean z) {
        this.touchAvailable = z;
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public void onSessionStart(TouchHandler.TouchSession touchSession) {
        if (this.surfaces.isEmpty()) {
            ((TouchMonitor.TouchSessionImpl) touchSession).pop();
            return;
        }
        C11901 c11901 = new C11901();
        c11901.this$0 = this;
        VarHandle.storeStoreFence();
        TouchMonitor.TouchSessionImpl touchSessionImpl = (TouchMonitor.TouchSessionImpl) touchSession;
        touchSessionImpl.mCallbacks.add(c11901);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$session = touchSessionImpl;
        VarHandle.storeStoreFence();
        touchSessionImpl.mEventListeners.add(anonymousClass2);
        touchSessionImpl.registerGestureListener(new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.ambient.touch.ShadeTouchHandler.onSessionStart.3
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return Intrinsics.areEqual(ShadeTouchHandler.this.capture, Boolean.TRUE);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (ShadeTouchHandler.this.capture == null) {
                    ShadeTouchHandler.this.capture = Boolean.valueOf(Math.abs((double) f2) > Math.abs((double) f) && f2 < 0.0f && ShadeTouchHandler.this.touchAvailable);
                    if (Intrinsics.areEqual(ShadeTouchHandler.this.capture, Boolean.TRUE)) {
                        if (motionEvent != null) {
                            ShadeTouchHandler.access$sendTouchEvent(ShadeTouchHandler.this, motionEvent);
                        }
                        ShadeTouchHandler.access$sendTouchEvent(ShadeTouchHandler.this, motionEvent2);
                    }
                }
                return Intrinsics.areEqual(ShadeTouchHandler.this.capture, Boolean.TRUE);
            }
        });
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public /* bridge */ /* synthetic */ void setIsEnabled(Boolean bool) {
        super.setIsEnabled(bool);
    }
}
