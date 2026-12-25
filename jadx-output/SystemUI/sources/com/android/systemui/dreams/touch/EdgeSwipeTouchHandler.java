package com.android.systemui.dreams.touch;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.android.internal.policy.GestureNavigationSettingsObserver;
import com.android.systemui.R;
import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.dreams.DreamOverlayContainerView;
import com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel;
import com.android.systemui.navigationbar.gestural.GestureNavigationSettingsObserverFactory;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import com.android.systemui.statusbar.VibratorHelper;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EdgeSwipeTouchHandler implements TouchHandler {
    private final Handler backgroundHandler;
    private final DreamOverlayContainerView containerView;
    public float edgeWidthLeft;
    public float edgeWidthRight;
    private final GestureNavigationSettingsObserver gestureNavigationSettingsObserver;
    private final DreamTouchHandlerLogger logger;
    private final Handler mainHandler;
    private final DreamSwipeDelegate swipeDelegate;
    private final UserContextProvider userContextProvider;
    private VelocityTracker velocityTracker;
    private final VibratorHelper vibratorHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.touch.EdgeSwipeTouchHandler$onSessionStart$2, reason: invalid class name */
    public final class AnonymousClass2 implements InputChannelCompat$InputEventListener {
        public /* synthetic */ Ref$IntRef $activePointerId;
        public /* synthetic */ Ref$BooleanRef $gestureAccepted;
        public /* synthetic */ Ref$BooleanRef $hapticPerformed;
        public /* synthetic */ Ref$BooleanRef $isLeftEdge;
        public /* synthetic */ Ref$BooleanRef $isRightEdge;
        public /* synthetic */ Ref$FloatRef $startX;
        public /* synthetic */ Ref$FloatRef $swipeThreshold;
        public /* synthetic */ EdgeSwipeTouchHandler this$0;

        @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
        public final void onInputEvent(InputEvent inputEvent) {
            Ref$IntRef ref$IntRef = this.$activePointerId;
            Ref$BooleanRef ref$BooleanRef = this.$gestureAccepted;
            Ref$BooleanRef ref$BooleanRef2 = this.$isRightEdge;
            Ref$BooleanRef ref$BooleanRef3 = this.$isLeftEdge;
            EdgeSwipeTouchHandler edgeSwipeTouchHandler = this.this$0;
            if (inputEvent instanceof MotionEvent) {
                MotionEvent motionEvent = (MotionEvent) inputEvent;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    VelocityTracker velocityTracker = edgeSwipeTouchHandler.velocityTracker;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent);
                    }
                    if ((ref$BooleanRef3.element || ref$BooleanRef2.element) && ref$BooleanRef.element) {
                        float x = motionEvent.getX() - this.$startX.element;
                        boolean z = motionEvent.getAction() == 1 && (ref$BooleanRef3.element ? x : -x) > this.$swipeThreshold.element;
                        VelocityTracker velocityTracker2 = edgeSwipeTouchHandler.velocityTracker;
                        if (velocityTracker2 != null) {
                            velocityTracker2.computeCurrentVelocity(1000);
                        }
                        VelocityTracker velocityTracker3 = edgeSwipeTouchHandler.velocityTracker;
                        float xVelocity = velocityTracker3 != null ? velocityTracker3.getXVelocity(ref$IntRef.element) : 0.0f;
                        edgeSwipeTouchHandler.logger.logEdgeSwipeEnded(x, z, motionEvent.getAction());
                        ((DreamEdgeSwipeViewModel) edgeSwipeTouchHandler.swipeDelegate).onSwipeEnded(xVelocity, z);
                        ref$BooleanRef3.element = false;
                        ref$BooleanRef2.element = false;
                        this.$hapticPerformed.element = false;
                        ref$BooleanRef.element = false;
                        ref$IntRef.element = -1;
                    }
                    VelocityTracker velocityTracker4 = edgeSwipeTouchHandler.velocityTracker;
                    if (velocityTracker4 != null) {
                        velocityTracker4.recycle();
                    }
                    edgeSwipeTouchHandler.velocityTracker = null;
                }
            }
        }
    }

    public EdgeSwipeTouchHandler(DreamSwipeDelegate dreamSwipeDelegate, DreamOverlayContainerView dreamOverlayContainerView, Handler handler, Handler handler2, Context context, UserContextProvider userContextProvider, VibratorHelper vibratorHelper, DreamTouchHandlerLogger dreamTouchHandlerLogger, GestureNavigationSettingsObserverFactory gestureNavigationSettingsObserverFactory) {
        this.swipeDelegate = dreamSwipeDelegate;
        this.containerView = dreamOverlayContainerView;
        this.mainHandler = handler;
        this.backgroundHandler = handler2;
        this.userContextProvider = userContextProvider;
        this.vibratorHelper = vibratorHelper;
        this.logger = dreamTouchHandlerLogger;
        EdgeSwipeTouchHandler$gestureNavigationSettingsObserver$1 edgeSwipeTouchHandler$gestureNavigationSettingsObserver$1 = new EdgeSwipeTouchHandler$gestureNavigationSettingsObserver$1();
        edgeSwipeTouchHandler$gestureNavigationSettingsObserver$1.$tmp0 = this;
        VarHandle.storeStoreFence();
        GestureNavigationSettingsObserver gestureNavigationSettingsObserverCreate = gestureNavigationSettingsObserverFactory.create(handler, handler2, context, edgeSwipeTouchHandler$gestureNavigationSettingsObserver$1);
        this.gestureNavigationSettingsObserver = gestureNavigationSettingsObserverCreate;
        updateEdgeWidths();
        gestureNavigationSettingsObserverCreate.register();
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public final void onDestroy() {
        this.gestureNavigationSettingsObserver.unregister();
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.velocityTracker = null;
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public void onSessionStart(TouchHandler.TouchSession touchSession) {
        final Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        final Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
        final Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
        final Ref$BooleanRef ref$BooleanRef3 = new Ref$BooleanRef();
        final Ref$BooleanRef ref$BooleanRef4 = new Ref$BooleanRef();
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = -1;
        TouchMonitor.TouchSessionImpl touchSessionImpl = (TouchMonitor.TouchSessionImpl) touchSession;
        touchSessionImpl.registerGestureListener(new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.dreams.touch.EdgeSwipeTouchHandler.onSessionStart.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                ref$BooleanRef4.element = false;
                ref$BooleanRef.element = motionEvent.getX() < this.edgeWidthLeft;
                Ref$BooleanRef ref$BooleanRef5 = ref$BooleanRef2;
                float x = motionEvent.getX();
                float width = this.containerView.getWidth();
                EdgeSwipeTouchHandler edgeSwipeTouchHandler = this;
                ref$BooleanRef5.element = x > width - edgeSwipeTouchHandler.edgeWidthRight;
                if (!ref$BooleanRef.element && !ref$BooleanRef2.element) {
                    DreamTouchHandlerLogger dreamTouchHandlerLogger = edgeSwipeTouchHandler.logger;
                    float x2 = motionEvent.getX();
                    float y = motionEvent.getY();
                    EdgeSwipeTouchHandler edgeSwipeTouchHandler2 = this;
                    dreamTouchHandlerLogger.logEdgeSwipeIgnoredNonEdge(x2, y, edgeSwipeTouchHandler2.edgeWidthLeft, edgeSwipeTouchHandler2.edgeWidthRight, edgeSwipeTouchHandler2.containerView.getWidth());
                    return false;
                }
                if (!((DreamEdgeSwipeViewModel) edgeSwipeTouchHandler.swipeDelegate).onSwipeStarted(motionEvent.getY(), ref$BooleanRef.element)) {
                    this.logger.logEdgeSwipeRefused(motionEvent.getX(), motionEvent.getY());
                    return false;
                }
                ref$BooleanRef4.element = true;
                ref$FloatRef.element = motionEvent.getX();
                ref$IntRef.element = motionEvent.getPointerId(0);
                Ref$FloatRef ref$FloatRef3 = ref$FloatRef2;
                boolean z = ref$BooleanRef.element;
                EdgeSwipeTouchHandler edgeSwipeTouchHandler3 = this;
                ref$FloatRef3.element = (z ? edgeSwipeTouchHandler3.edgeWidthLeft : edgeSwipeTouchHandler3.edgeWidthRight) * 2.0f;
                ref$BooleanRef3.element = false;
                VelocityTracker velocityTracker = edgeSwipeTouchHandler3.velocityTracker;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                this.velocityTracker = VelocityTracker.obtain();
                VelocityTracker velocityTracker2 = this.velocityTracker;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
                this.logger.logEdgeSwipeDown(motionEvent.getX(), motionEvent.getY(), ref$FloatRef2.element, ref$BooleanRef.element, ref$BooleanRef2.element);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if ((!ref$BooleanRef.element && !ref$BooleanRef2.element) || !ref$BooleanRef4.element || motionEvent == null) {
                    return false;
                }
                VelocityTracker velocityTracker = this.velocityTracker;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent2);
                }
                float x = motionEvent2.getX() - ref$FloatRef.element;
                ((DreamEdgeSwipeViewModel) this.swipeDelegate).onSwipeProgress(x, ref$FloatRef2.element);
                if (!ref$BooleanRef.element) {
                    x = -x;
                }
                if (x > ref$FloatRef2.element && !ref$BooleanRef3.element) {
                    this.logger.logEdgeSwipeHapticPerformed();
                    VibratorHelper vibratorHelper = this.vibratorHelper;
                    DreamOverlayContainerView dreamOverlayContainerView = this.containerView;
                    vibratorHelper.getClass();
                    dreamOverlayContainerView.performHapticFeedback(26);
                    ref$BooleanRef3.element = true;
                }
                return true;
            }
        });
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$isLeftEdge = ref$BooleanRef;
        anonymousClass2.$isRightEdge = ref$BooleanRef2;
        anonymousClass2.$gestureAccepted = ref$BooleanRef4;
        anonymousClass2.$startX = ref$FloatRef;
        anonymousClass2.$swipeThreshold = ref$FloatRef2;
        anonymousClass2.$activePointerId = ref$IntRef;
        anonymousClass2.$hapticPerformed = ref$BooleanRef3;
        VarHandle.storeStoreFence();
        touchSessionImpl.mEventListeners.add(anonymousClass2);
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public /* bridge */ /* synthetic */ void setIsEnabled(Boolean bool) {
        super.setIsEnabled(bool);
    }

    public final void updateEdgeWidths() {
        Resources resources = this.userContextProvider.getUserContext().getResources();
        float dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.dream_switcher_swipe_edge_width_default);
        float leftSensitivity = this.gestureNavigationSettingsObserver.getLeftSensitivity(resources);
        this.edgeWidthLeft = leftSensitivity;
        if (leftSensitivity == 0.0f) {
            this.edgeWidthLeft = dimensionPixelSize;
        }
        float rightSensitivity = this.gestureNavigationSettingsObserver.getRightSensitivity(resources);
        this.edgeWidthRight = rightSensitivity;
        if (rightSensitivity == 0.0f) {
            this.edgeWidthRight = dimensionPixelSize;
        }
    }
}
