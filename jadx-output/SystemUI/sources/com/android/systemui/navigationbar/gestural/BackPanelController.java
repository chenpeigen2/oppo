package com.android.systemui.navigationbar.gestural;

import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.util.MathUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import androidx.core.animation.Interpolator;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.util.LatencyTracker;
import com.android.systemui.navigationbar.gestural.EdgePanelParams;
import com.android.systemui.navigationbar.gestural.Step;
import com.android.systemui.plugins.NavigationEdgeBackPlugin;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BackPanelController extends ViewController implements NavigationEdgeBackPlugin {
    public NavigationEdgeBackPlugin.BackCallback backCallback;
    private final ConfigurationController configurationController;
    private final BackPanelController$configurationListener$1 configurationListener;
    private GestureState currentState;
    private final Point displaySize;
    public float entryToActiveDelay;
    private final Function0 entryToActiveDelayCalculation;
    private final Runnable failsafeRunnable;
    public float fullyStretchedThreshold;
    public long gestureEntryTime;
    public long gestureInactiveTime;
    public boolean hasPassedDragSlop;
    private final InteractionJankMonitor interactionJankMonitor;
    public WindowManager.LayoutParams layoutParams;
    private final Handler mainHandler;
    public int minFlingDistance;
    private final DelayedOnAnimationEndListener onAlphaEndSetGoneStateListener;
    private final DelayedOnAnimationEndListener onEndSetCommittedStateListener;
    private final DelayedOnAnimationEndListener onEndSetGoneStateListener;
    private EdgePanelParams params;
    public long pastThresholdWhileEntryOrInactiveTime;
    private Interpolator previousPreThresholdWidthInterpolator;
    private GestureState previousState;
    public float previousXTranslation;
    public float previousXTranslationOnActiveOffset;
    private Boolean startIsLeft;
    public float startX;
    public float startY;
    private final SystemClock systemClock;
    public float totalTouchDeltaActive;
    public float totalTouchDeltaInactive;
    public float touchDeltaStartX;
    private VelocityTracker velocityTracker;
    private final VibratorHelper vibratorHelper;
    private final ViewConfiguration viewConfiguration;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class DelayedOnAnimationEndListener implements DynamicAnimation.OnAnimationEndListener {
        private final Handler handler;
        private final Runnable runnable;
        public final long runnableDelay;

        public DelayedOnAnimationEndListener(Handler handler, long j, Runnable runnable) {
            this.handler = handler;
            this.runnableDelay = j;
            this.runnable = runnable;
        }

        public final Runnable getRunnable() {
            return this.runnable;
        }

        @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
        public void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            ArrayList arrayList = dynamicAnimation.mEndListeners;
            int iIndexOf = arrayList.indexOf(this);
            if (iIndexOf >= 0) {
                arrayList.set(iIndexOf, null);
            }
            if (z) {
                return;
            }
            this.handler.postDelayed(this.runnable, Math.max(0L, this.runnableDelay - BackPanelController.this.getElapsedTimeSinceEntry()));
        }

        public final void run$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            this.runnable.run();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        BackPanelController create(Context context, WindowManager windowManager, Handler handler);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class GestureState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GestureState[] $VALUES;
        public static final GestureState ACTIVE;
        public static final GestureState CANCELLED;
        public static final GestureState COMMITTED;
        public static final GestureState ENTRY;
        public static final GestureState FLUNG;
        public static final GestureState GONE;
        public static final GestureState INACTIVE;

        static {
            GestureState gestureState = new GestureState("GONE", 0);
            GONE = gestureState;
            GestureState gestureState2 = new GestureState("ENTRY", 1);
            ENTRY = gestureState2;
            GestureState gestureState3 = new GestureState("ACTIVE", 2);
            ACTIVE = gestureState3;
            GestureState gestureState4 = new GestureState("INACTIVE", 3);
            INACTIVE = gestureState4;
            GestureState gestureState5 = new GestureState("FLUNG", 4);
            FLUNG = gestureState5;
            GestureState gestureState6 = new GestureState("COMMITTED", 5);
            COMMITTED = gestureState6;
            GestureState gestureState7 = new GestureState("CANCELLED", 6);
            CANCELLED = gestureState7;
            GestureState[] gestureStateArr = {gestureState, gestureState2, gestureState3, gestureState4, gestureState5, gestureState6, gestureState7};
            $VALUES = gestureStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gestureStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static GestureState valueOf(String str) {
            return (GestureState) Enum.valueOf(GestureState.class, str);
        }

        public static GestureState[] values() {
            return (GestureState[]) $VALUES.clone();
        }
    }

    /* renamed from: $r8$lambda$rv8dx7j74a6c-64Vd2pJqGfQyKc, reason: not valid java name */
    public static float m6127$r8$lambda$rv8dx7j74a6c64Vd2pJqGfQyKc(BackPanelController backPanelController) {
        float fSmoothStep;
        VelocityTracker velocityTracker = backPanelController.getVelocityTracker();
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1);
            fSmoothStep = MathUtils.smoothStep(0.5f, 1.0f, Math.abs(velocityTracker.getXVelocity()));
        } else {
            fSmoothStep = 10.0f;
        }
        return MathUtils.lerp(10.0f, 100.0f, 1.0f - fSmoothStep);
    }

    public BackPanelController(Context context, WindowManager windowManager, ViewConfiguration viewConfiguration, Handler handler, SystemClock systemClock, VibratorHelper vibratorHelper, ConfigurationController configurationController, LatencyTracker latencyTracker, InteractionJankMonitor interactionJankMonitor) {
        super(new BackPanel(context, latencyTracker));
        this.windowManager = windowManager;
        this.viewConfiguration = viewConfiguration;
        this.mainHandler = handler;
        this.systemClock = systemClock;
        this.vibratorHelper = vibratorHelper;
        this.configurationController = configurationController;
        this.interactionJankMonitor = interactionJankMonitor;
        this.params = new EdgePanelParams(getResources());
        GestureState gestureState = GestureState.GONE;
        this.currentState = gestureState;
        this.previousState = gestureState;
        this.displaySize = new Point();
        int i = 1;
        BackPanelController$$ExternalSyntheticLambda0 backPanelController$$ExternalSyntheticLambda0 = new BackPanelController$$ExternalSyntheticLambda0(i);
        backPanelController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.entryToActiveDelayCalculation = backPanelController$$ExternalSyntheticLambda0;
        BackPanelController$failsafeRunnable$1 backPanelController$failsafeRunnable$1 = new BackPanelController$failsafeRunnable$1(0);
        backPanelController$failsafeRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.failsafeRunnable = backPanelController$failsafeRunnable$1;
        BackPanelController$failsafeRunnable$1 backPanelController$failsafeRunnable$12 = new BackPanelController$failsafeRunnable$1(2);
        backPanelController$failsafeRunnable$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.onEndSetCommittedStateListener = new DelayedOnAnimationEndListener(handler, 0L, backPanelController$failsafeRunnable$12);
        BackPanelController$failsafeRunnable$1 backPanelController$failsafeRunnable$13 = new BackPanelController$failsafeRunnable$1(3);
        backPanelController$failsafeRunnable$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.onEndSetGoneStateListener = new DelayedOnAnimationEndListener(handler, 0L, backPanelController$failsafeRunnable$13);
        BackPanelController$failsafeRunnable$1 backPanelController$failsafeRunnable$14 = new BackPanelController$failsafeRunnable$1(i);
        backPanelController$failsafeRunnable$14.this$0 = this;
        VarHandle.storeStoreFence();
        this.onAlphaEndSetGoneStateListener = new DelayedOnAnimationEndListener(handler, 0L, backPanelController$failsafeRunnable$14);
        BackPanelController$configurationListener$1 backPanelController$configurationListener$1 = new BackPanelController$configurationListener$1();
        backPanelController$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = backPanelController$configurationListener$1;
        this.previousPreThresholdWidthInterpolator = this.params.getEntryWidthInterpolator();
    }

    public static /* synthetic */ void getCurrentState$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getElapsedTimeSinceEntry() {
        ((SystemClockImpl) this.systemClock).getClass();
        return android.os.SystemClock.uptimeMillis() - this.gestureEntryTime;
    }

    private final long getElapsedTimeSinceInactive() {
        ((SystemClockImpl) this.systemClock).getClass();
        return android.os.SystemClock.uptimeMillis() - this.gestureInactiveTime;
    }

    public static /* synthetic */ void getParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    private final VelocityTracker getVelocityTracker() {
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        return this.velocityTracker;
    }

    public static boolean isFlungAwayFromEdge$default(BackPanelController backPanelController, float f) {
        float fFloatValue;
        float f2 = backPanelController.touchDeltaStartX;
        float f3 = ((BackPanel) backPanelController.mView).isLeftPanel ? f - f2 : f2 - f;
        VelocityTracker velocityTracker = backPanelController.getVelocityTracker();
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
            Float fValueOf = Float.valueOf(velocityTracker.getXVelocity());
            if (!((BackPanel) backPanelController.mView).isLeftPanel) {
                fValueOf = null;
            }
            fFloatValue = fValueOf != null ? fValueOf.floatValue() : velocityTracker.getXVelocity() * (-1.0f);
        } else {
            fFloatValue = 0.0f;
        }
        return f3 > ((float) backPanelController.minFlingDistance) && ((fFloatValue > ((float) backPanelController.viewConfiguration.getScaledMinimumFlingVelocity()) ? 1 : (fFloatValue == ((float) backPanelController.viewConfiguration.getScaledMinimumFlingVelocity()) ? 0 : -1)) > 0);
    }

    public static boolean isPastThresholdToActive$default(BackPanelController backPanelController, boolean z, Function0 function0, int i) {
        Float fValueOf = Float.valueOf(160.0f);
        if ((i & 2) != 0) {
            fValueOf = null;
        }
        int i2 = 0;
        Function0 function02 = function0;
        if ((i & 4) != 0) {
            BackPanelController$$ExternalSyntheticLambda0 backPanelController$$ExternalSyntheticLambda0 = new BackPanelController$$ExternalSyntheticLambda0(i2);
            backPanelController$$ExternalSyntheticLambda0.f$0 = fValueOf;
            VarHandle.storeStoreFence();
            function02 = backPanelController$$ExternalSyntheticLambda0;
        }
        boolean z2 = backPanelController.pastThresholdWhileEntryOrInactiveTime == 0;
        if (!z) {
            backPanelController.pastThresholdWhileEntryOrInactiveTime = 0L;
            return false;
        }
        if (z2) {
            ((SystemClockImpl) backPanelController.systemClock).getClass();
            backPanelController.pastThresholdWhileEntryOrInactiveTime = android.os.SystemClock.uptimeMillis();
            backPanelController.entryToActiveDelay = ((Number) function02.invoke()).floatValue();
        }
        ((SystemClockImpl) backPanelController.systemClock).getClass();
        return ((float) (android.os.SystemClock.uptimeMillis() - backPanelController.pastThresholdWhileEntryOrInactiveTime)) > backPanelController.entryToActiveDelay;
    }

    private final void setArrowStrokeAlpha(Float f) {
        EdgePanelParams.BackIndicatorDimens entryIndicator;
        Step.Value value;
        switch (this.currentState.ordinal()) {
            case 0:
            case 6:
                f = Float.valueOf(0.0f);
                break;
            case 1:
            case 3:
                break;
            case 2:
            case 4:
            case 5:
                f = Float.valueOf(1.0f);
                break;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
        }
        int iOrdinal = this.currentState.ordinal();
        if (iOrdinal == 1) {
            entryIndicator = this.params.getEntryIndicator();
        } else if (iOrdinal != 2) {
            EdgePanelParams edgePanelParams = this.params;
            entryIndicator = iOrdinal != 3 ? edgePanelParams.getPreThresholdIndicator() : edgePanelParams.getPreThresholdIndicator();
        } else {
            entryIndicator = this.params.getActiveIndicator();
        }
        if (f != null) {
            float fFloatValue = f.floatValue();
            Step alphaSpring = entryIndicator.getArrowDimens().getAlphaSpring();
            if (alphaSpring == null || (value = alphaSpring.get(fFloatValue)) == null) {
                return;
            }
            if (!value.isNewState) {
                value = null;
            }
            if (value != null) {
                ((BackPanel) this.mView).popArrowAlpha(0.0f, (SpringForce) value.getValue());
            }
        }
    }

    private final void setVelocityTracker(VelocityTracker velocityTracker) {
        VelocityTracker velocityTracker2;
        if (!Intrinsics.areEqual(this.velocityTracker, velocityTracker) && (velocityTracker2 = this.velocityTracker) != null) {
            velocityTracker2.recycle();
        }
        this.velocityTracker = velocityTracker;
    }

    private final void setVerticalTranslation(float f) {
        float fAbs = Math.abs(f);
        float height = (((BackPanel) this.mView).getHeight() - this.params.getEntryIndicator().getBackgroundDimens().getHeight()) / 2.0f;
        ((BackPanel) this.mView).animateVertically(Math.signum(f) * this.params.getVerticalTranslationInterpolator().getInterpolation(MathUtils.saturate(fAbs / (15.0f * height))) * height);
    }

    public final void cancelFailsafe() {
        this.mainHandler.removeCallbacks(this.failsafeRunnable);
    }

    @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin
    public void dump(String str, PrintWriter printWriter) {
        printWriter.println(str + "BackPanelController:");
        printWriter.println(str + "  currentState=" + this.currentState);
        printWriter.println(str + "  isLeftPanel=" + ((BackPanel) this.mView).isLeftPanel);
    }

    public final BackPanel getBackPanelView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return (BackPanel) this.mView;
    }

    public final GestureState getCurrentState$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.currentState;
    }

    public final Runnable getFailsafeRunnable$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.failsafeRunnable;
    }

    public final EdgePanelParams getParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.params;
    }

    @Override // com.android.systemui.plugins.Plugin
    public final void onDestroy() {
        cancelFailsafe();
        this.windowManager.removeView(this.mView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v34, types: [android.os.Handler] */
    /* JADX WARN: Type inference failed for: r1v43, types: [android.os.Handler] */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v87 */
    /* JADX WARN: Type inference failed for: r3v75 */
    /* JADX WARN: Type inference failed for: r3v76 */
    /* JADX WARN: Type inference failed for: r3v77 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin
    public void onMotionEvent(MotionEvent motionEvent) {
        boolean z;
        float f;
        Step.Value value;
        Interpolator entryWidthInterpolator;
        Step.Value value2;
        VelocityTracker velocityTracker = getVelocityTracker();
        velocityTracker.getClass();
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        Float fValueOf = null;
        if (actionMasked == 0) {
            cancelFailsafe();
            ((BackPanel) this.mView).cancelAnimations();
            this.mainHandler.removeCallbacks(this.onEndSetCommittedStateListener.getRunnable());
            this.mainHandler.removeCallbacks(this.onEndSetGoneStateListener.getRunnable());
            this.mainHandler.removeCallbacks(this.onAlphaEndSetGoneStateListener.getRunnable());
            this.startX = motionEvent.getX();
            this.startY = motionEvent.getY();
            updateArrowState(GestureState.GONE, false);
            float fMax = Math.max(this.startY - this.params.getFingerOffset(), this.params.getMinArrowYPosition());
            WindowManager.LayoutParams layoutParams = this.layoutParams;
            (layoutParams != null ? layoutParams : null).y = MathUtils.constrain((int) (fMax - ((layoutParams == null ? null : layoutParams).height / 2.0f)), 0, this.displaySize.y);
            this.startIsLeft = Boolean.valueOf(((BackPanel) this.mView).isLeftPanel);
            this.hasPassedDragSlop = false;
            ((BackPanel) this.mView).resetStretch();
            return;
        }
        int i = 4;
        if (actionMasked == 1) {
            switch (this.currentState.ordinal()) {
                case 0:
                case 4:
                case 5:
                case 6:
                    updateArrowState(GestureState.CANCELLED, false);
                    break;
                case 1:
                    if (!isFlungAwayFromEdge$default(this, motionEvent.getX()) && this.previousXTranslation <= this.params.getStaticTriggerThreshold()) {
                        updateArrowState(GestureState.CANCELLED, false);
                        break;
                    } else {
                        updateArrowState(GestureState.FLUNG, false);
                        break;
                    }
                    break;
                case 2:
                    if (this.previousState == GestureState.ENTRY && getElapsedTimeSinceEntry() < 100) {
                        updateArrowState(GestureState.FLUNG, false);
                        break;
                    } else if (this.previousState == GestureState.INACTIVE && getElapsedTimeSinceInactive() < 400) {
                        ?? r1 = this.mainHandler;
                        BackPanelController$failsafeRunnable$1 backPanelController$failsafeRunnable$1 = new BackPanelController$failsafeRunnable$1(5);
                        backPanelController$failsafeRunnable$1.this$0 = this;
                        VarHandle.storeStoreFence();
                        r1.postDelayed(backPanelController$failsafeRunnable$1, 130L);
                        break;
                    } else {
                        updateArrowState(GestureState.COMMITTED, false);
                        break;
                    }
                    break;
                case 3:
                    if (!isFlungAwayFromEdge$default(this, motionEvent.getX())) {
                        updateArrowState(GestureState.CANCELLED, false);
                        break;
                    } else {
                        NavigationEdgeBackPlugin.BackCallback backCallback = this.backCallback;
                        if (backCallback == null) {
                            backCallback = null;
                        }
                        backCallback.setTriggerBack(true);
                        ?? r12 = this.mainHandler;
                        BackPanelController$failsafeRunnable$1 backPanelController$failsafeRunnable$12 = new BackPanelController$failsafeRunnable$1(i);
                        backPanelController$failsafeRunnable$12.this$0 = this;
                        VarHandle.storeStoreFence();
                        r12.postDelayed(backPanelController$failsafeRunnable$12, 50L);
                        break;
                    }
                default:
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
            }
            setVelocityTracker(null);
            return;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return;
            }
            this.interactionJankMonitor.cancel(88);
            updateArrowState(GestureState.GONE, false);
            setVelocityTracker(null);
            return;
        }
        float x = motionEvent.getX();
        float f2 = this.startX;
        if (this.hasPassedDragSlop) {
            z = true;
        } else {
            if (Math.abs(x - f2) > this.viewConfiguration.getScaledEdgeSlop()) {
                updateArrowState(GestureState.ENTRY, false);
                WindowManager windowManager = this.windowManager;
                View view = this.mView;
                WindowManager.LayoutParams layoutParams2 = this.layoutParams;
                if (layoutParams2 == null) {
                    layoutParams2 = null;
                }
                windowManager.updateViewLayout(view, layoutParams2);
                ((BackPanel) this.mView).startTrackingShowBackArrowLatency();
                this.hasPassedDragSlop = true;
            }
            z = this.hasPassedDragSlop;
        }
        if (z) {
            float x2 = motionEvent.getX();
            float y = motionEvent.getY() - this.startY;
            float fAbs = Math.abs(y);
            boolean z2 = ((BackPanel) this.mView).isLeftPanel;
            float f3 = this.startX;
            float f4 = z2 ? x2 - f3 : f3 - x2;
            float fFloatValue = 0.0f;
            float fMax2 = Math.max(0.0f, f4);
            float f5 = fMax2 - this.previousXTranslation;
            this.previousXTranslation = fMax2;
            if (Math.abs(f5) > 0.0f) {
                ?? r14 = Math.signum(f5) == Math.signum(this.totalTouchDeltaActive);
                f = 2.0f;
                boolean zContains = this.params.getDynamicTriggerThresholdRange().contains(Float.valueOf(this.totalTouchDeltaActive));
                if (r14 == true || zContains) {
                    this.totalTouchDeltaActive += f5;
                } else {
                    this.totalTouchDeltaActive = f5;
                    this.touchDeltaStartX = x2;
                }
                float f6 = -this.viewConfiguration.getScaledTouchSlop();
                float f7 = this.totalTouchDeltaInactive + f5;
                if (f7 >= f6) {
                    f6 = f7;
                }
                this.totalTouchDeltaInactive = f6;
            } else {
                f = 2.0f;
            }
            ?? r13 = fMax2 * f >= fAbs;
            boolean z3 = fMax2 > this.params.getStaticTriggerThreshold();
            int iOrdinal = this.currentState.ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    ?? r3 = this.totalTouchDeltaActive <= this.params.getDeactivationTriggerThreshold();
                    ?? r6 = getElapsedTimeSinceEntry() > 300;
                    if ((r13 == false || r3 != false) && r6 != false) {
                        updateArrowState(GestureState.INACTIVE, false);
                    }
                } else if (iOrdinal == 3) {
                    if (isPastThresholdToActive$default(this, z3 && ((this.totalTouchDeltaInactive > this.params.getReactivationTriggerThreshold() ? 1 : (this.totalTouchDeltaInactive == this.params.getReactivationTriggerThreshold() ? 0 : -1)) >= 0) == true && r13 == true, null, 4)) {
                        updateArrowState(GestureState.ACTIVE, false);
                    }
                }
            } else if (isPastThresholdToActive$default(this, z3, this.entryToActiveDelayCalculation, 2)) {
                updateArrowState(GestureState.ACTIVE, false);
            }
            int iOrdinal2 = this.currentState.ordinal();
            if (iOrdinal2 == 1) {
                fValueOf = Float.valueOf(MathUtils.saturate(fMax2 / this.params.getStaticTriggerThreshold()));
            } else if (iOrdinal2 == 2) {
                fValueOf = Float.valueOf(MathUtils.saturate((fMax2 - this.previousXTranslationOnActiveOffset) / this.fullyStretchedThreshold));
            } else if (iOrdinal2 == 3) {
                fValueOf = Float.valueOf(MathUtils.saturate(this.totalTouchDeltaInactive / this.params.getReactivationTriggerThreshold()));
            }
            if (fValueOf != null) {
                int iOrdinal3 = this.currentState.ordinal();
                if (iOrdinal3 == 1) {
                    float fFloatValue2 = fValueOf.floatValue();
                    BackPanel backPanel = (BackPanel) this.mView;
                    float interpolation = this.params.getArrowAngleInterpolator().getInterpolation(fFloatValue2);
                    float interpolation2 = this.params.getEntryWidthInterpolator().getInterpolation(fFloatValue2);
                    float interpolation3 = this.params.getHeightInterpolator().getInterpolation(fFloatValue2);
                    Step alphaInterpolator = this.params.getEntryIndicator().getArrowDimens().getAlphaInterpolator();
                    if (alphaInterpolator != null && (value = alphaInterpolator.get(fFloatValue2)) != null) {
                        fFloatValue = ((Number) value.getValue()).floatValue();
                    }
                    backPanel.setStretch(0.0f, interpolation, fFloatValue, 1.0f, interpolation2, interpolation3, this.params.getEdgeCornerInterpolator().getInterpolation(fFloatValue2), this.params.getFarCornerInterpolator().getInterpolation(fFloatValue2), this.params.getPreThresholdIndicator());
                } else if (iOrdinal3 == 2) {
                    float fFloatValue3 = fValueOf.floatValue();
                    ((BackPanel) this.mView).setStretch(this.params.getHorizontalTranslationInterpolator().getInterpolation(fFloatValue3), this.params.getArrowAngleInterpolator().getInterpolation(fFloatValue3), 1.0f, 1.0f, this.params.getActiveWidthInterpolator().getInterpolation(fFloatValue3), 1.0f, 1.0f, 1.0f, this.params.getFullyStretchedIndicator());
                } else if (iOrdinal3 == 3) {
                    float fFloatValue4 = fValueOf.floatValue();
                    BackPanel backPanel2 = (BackPanel) this.mView;
                    float interpolation4 = this.params.getArrowAngleInterpolator().getInterpolation(fFloatValue4);
                    if (this.totalTouchDeltaInactive > this.viewConfiguration.getScaledTouchSlop()) {
                        float f8 = this.totalTouchDeltaInactive;
                        EdgePanelParams edgePanelParams = this.params;
                        entryWidthInterpolator = f8 > 0.0f ? edgePanelParams.getEntryWidthInterpolator() : edgePanelParams.getEntryWidthTowardsEdgeInterpolator();
                    } else {
                        entryWidthInterpolator = this.previousPreThresholdWidthInterpolator;
                    }
                    this.previousPreThresholdWidthInterpolator = entryWidthInterpolator;
                    float interpolation5 = entryWidthInterpolator.getInterpolation(fFloatValue4);
                    float f9 = interpolation5 < 0.0f ? 0.0f : interpolation5;
                    float interpolation6 = this.params.getHeightInterpolator().getInterpolation(fFloatValue4);
                    Step alphaInterpolator2 = this.params.getPreThresholdIndicator().getArrowDimens().getAlphaInterpolator();
                    if (alphaInterpolator2 != null && (value2 = alphaInterpolator2.get(fFloatValue4)) != null) {
                        fFloatValue = ((Number) value2.getValue()).floatValue();
                    }
                    backPanel2.setStretch(0.0f, interpolation4, fFloatValue, 1.0f, f9, interpolation6, this.params.getEdgeCornerInterpolator().getInterpolation(fFloatValue4), this.params.getFarCornerInterpolator().getInterpolation(fFloatValue4), this.params.getPreThresholdIndicator());
                }
            }
            setArrowStrokeAlpha(fValueOf);
            setVerticalTranslation(y);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        updateConfiguration$3();
        ((BackPanel) this.mView).setArrowsPointLeft(this.configurationController.isLayoutRtl());
        updateArrowState(GestureState.GONE, true);
        updateRestingArrowDimens();
        this.configurationController.addCallback(this.configurationListener);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.configurationController.removeCallback(this.configurationListener);
    }

    public final void playWithBackgroundWidthAnimation(DelayedOnAnimationEndListener delayedOnAnimationEndListener, long j) {
        if (j == 0) {
            updateRestingArrowDimens();
            View view = this.mView;
            if (((BackPanel) view).addAnimationEndListener(((BackPanel) view).getBackgroundWidth(), delayedOnAnimationEndListener)) {
                return;
            }
            scheduleFailsafe();
            return;
        }
        Handler handler = this.mainHandler;
        BackPanelController$playWithBackgroundWidthAnimation$$inlined$postDelayed$default$1 backPanelController$playWithBackgroundWidthAnimation$$inlined$postDelayed$default$1 = new BackPanelController$playWithBackgroundWidthAnimation$$inlined$postDelayed$default$1();
        backPanelController$playWithBackgroundWidthAnimation$$inlined$postDelayed$default$1.this$0 = this;
        backPanelController$playWithBackgroundWidthAnimation$$inlined$postDelayed$default$1.$onEnd$inlined = delayedOnAnimationEndListener;
        VarHandle.storeStoreFence();
        handler.postDelayed(backPanelController$playWithBackgroundWidthAnimation$$inlined$postDelayed$default$1, j);
    }

    public final void scheduleFailsafe() {
        cancelFailsafe();
        this.mainHandler.postDelayed(this.failsafeRunnable, 350L);
    }

    @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin
    public void setBackCallback(NavigationEdgeBackPlugin.BackCallback backCallback) {
        this.backCallback = backCallback;
    }

    public final void setCurrentState$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(GestureState gestureState) {
        this.currentState = gestureState;
    }

    @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin
    public void setDisplaySize(Point point) {
        this.displaySize.set(point.x, point.y);
        this.fullyStretchedThreshold = Math.min(point.x, this.params.getSwipeProgressThreshold());
    }

    @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin
    public void setIsLeftPanel(boolean z) {
        ((BackPanel) this.mView).setLeftPanel(z);
        WindowManager.LayoutParams layoutParams = this.layoutParams;
        if (layoutParams == null) {
            layoutParams = null;
        }
        layoutParams.gravity = z ? 51 : 53;
    }

    @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin
    public void setLayoutParams(WindowManager.LayoutParams layoutParams) {
        this.layoutParams = layoutParams;
        this.windowManager.addView(this.mView, layoutParams);
    }

    public final void setParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(EdgePanelParams edgePanelParams) {
        this.params = edgePanelParams;
    }

    public final void updateArrowState(GestureState gestureState, boolean z) {
        Step.Value value;
        if (z || this.currentState != gestureState) {
            this.previousState = this.currentState;
            this.currentState = gestureState;
            int iOrdinal = gestureState.ordinal();
            if (iOrdinal == 0) {
                this.interactionJankMonitor.end(88);
            } else if (iOrdinal == 1) {
                this.interactionJankMonitor.cancel(88);
                this.interactionJankMonitor.begin(this.mView, 88);
            }
            SpringForce springForce = null;
            switch (this.currentState.ordinal()) {
                case 0:
                    break;
                case 1:
                case 3:
                    NavigationEdgeBackPlugin.BackCallback backCallback = this.backCallback;
                    if (backCallback == null) {
                        backCallback = null;
                    }
                    backCallback.setTriggerBack(false);
                    break;
                case 2:
                    NavigationEdgeBackPlugin.BackCallback backCallback2 = this.backCallback;
                    if (backCallback2 == null) {
                        backCallback2 = null;
                    }
                    backCallback2.setTriggerBack(true);
                    break;
                case 4:
                case 5:
                    if (this.previousState != GestureState.FLUNG) {
                        NavigationEdgeBackPlugin.BackCallback backCallback3 = this.backCallback;
                        if (backCallback3 == null) {
                            backCallback3 = null;
                        }
                        backCallback3.triggerBack();
                        break;
                    }
                    break;
                case 6:
                    NavigationEdgeBackPlugin.BackCallback backCallback4 = this.backCallback;
                    if (backCallback4 == null) {
                        backCallback4 = null;
                    }
                    backCallback4.cancelBack();
                    break;
                default:
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
            }
            switch (this.currentState.ordinal()) {
                case 0:
                    updateRestingArrowDimens();
                    this.mView.setVisibility(8);
                    break;
                case 1:
                    this.mView.setVisibility(0);
                    updateRestingArrowDimens();
                    ((SystemClockImpl) this.systemClock).getClass();
                    this.gestureEntryTime = android.os.SystemClock.uptimeMillis();
                    break;
                case 2:
                    this.previousXTranslationOnActiveOffset = this.previousXTranslation;
                    updateRestingArrowDimens();
                    VibratorHelper vibratorHelper = this.vibratorHelper;
                    View view = this.mView;
                    vibratorHelper.getClass();
                    view.performHapticFeedback(23);
                    ((BackPanel) this.mView).popOffEdge(this.previousState == GestureState.INACTIVE ? 4.7f : 4.5f);
                    break;
                case 3:
                    ((SystemClockImpl) this.systemClock).getClass();
                    this.gestureInactiveTime = android.os.SystemClock.uptimeMillis();
                    this.totalTouchDeltaInactive = this.params.getDeactivationTriggerThreshold();
                    ((BackPanel) this.mView).popOffEdge(-1.5f);
                    VibratorHelper vibratorHelper2 = this.vibratorHelper;
                    View view2 = this.mView;
                    vibratorHelper2.getClass();
                    view2.performHapticFeedback(24);
                    updateRestingArrowDimens();
                    break;
                case 4:
                    if (this.previousState != GestureState.ACTIVE) {
                        VibratorHelper vibratorHelper3 = this.vibratorHelper;
                        View view3 = this.mView;
                        vibratorHelper3.getClass();
                        view3.performHapticFeedback(23);
                    }
                    Handler handler = this.mainHandler;
                    BackPanelController$failsafeRunnable$1 backPanelController$failsafeRunnable$1 = new BackPanelController$failsafeRunnable$1(6);
                    backPanelController$failsafeRunnable$1.this$0 = this;
                    VarHandle.storeStoreFence();
                    handler.postDelayed(backPanelController$failsafeRunnable$1, 60L);
                    this.mainHandler.postDelayed(this.onEndSetCommittedStateListener.getRunnable(), 160L);
                    updateRestingArrowDimens();
                    break;
                case 5:
                    if (this.previousState != GestureState.FLUNG) {
                        ((BackPanel) this.mView).popScale(3.0f);
                        this.mainHandler.postDelayed(this.onAlphaEndSetGoneStateListener.getRunnable(), 80L);
                        break;
                    } else {
                        updateRestingArrowDimens();
                        this.mainHandler.postDelayed(this.onEndSetGoneStateListener.getRunnable(), 120L);
                        break;
                    }
                case 6:
                    playWithBackgroundWidthAnimation(this.onEndSetGoneStateListener, Math.max(0L, 200 - getElapsedTimeSinceEntry()));
                    Step alphaSpring = this.params.getCancelledIndicator().getArrowDimens().getAlphaSpring();
                    if (alphaSpring != null && (value = alphaSpring.get(0.0f)) != null) {
                        springForce = (SpringForce) value.getValue();
                    }
                    ((BackPanel) this.mView).popArrowAlpha(0.0f, springForce);
                    break;
                default:
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    break;
            }
        }
    }

    public final void updateConfiguration$3() {
        this.params.update(getResources());
        ((BackPanel) this.mView).updateArrowPaint$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(this.params.getArrowThickness());
        this.minFlingDistance = this.viewConfiguration.getScaledTouchSlop() * 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0328  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateRestingArrowDimens() {
        /*
            Method dump skipped, instructions count: 1070
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.gestural.BackPanelController.updateRestingArrowDimens():void");
    }
}
