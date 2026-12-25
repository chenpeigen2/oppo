package com.oplus.systemui.qs.detail.flashlight;

import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.detail.flashlight.ProgressRenderMode;
import com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel;
import com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel$cardSwipeTouchHelper$1;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class FlashlightCardSwipeTouchHelper implements View.OnTouchListener {
    private static final String TAG = "FlashlightCardSwipeTouchHelper";
    private View card;
    public float designCardHeightPx;
    public float displayDensity;
    public float downRawX;
    public float downRawY;
    public float hProgressWhenActionDown;
    public boolean hasExceededTouchSlop;
    public final float horizontalMaxProcess;
    public final float horizontalMinProcess;
    public float horizontalProgress;
    public volatile boolean isTracking;
    private final FlashlightCardInteractionListener listener;
    public int touchSlopSquared;
    public float vProgressWhenActionDown;
    public float verticalProgress;
    public static final Companion Companion = new Companion();
    private static volatile Function1 factory = new FlashlightCardSwipeTouchHelper$$ExternalSyntheticLambda0();
    public float verticalMaxProgress = 1.0f;
    private final Rect cardHitRect = new Rect();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final Float access$resolveBounceTarget(Companion companion, float f, float f2, float f3) {
            companion.getClass();
            if (f < f2 && f >= f2 - 0.05f) {
                return Float.valueOf(f2);
            }
            if (f <= f3 || f > 0.05f + f3) {
                return null;
            }
            return Float.valueOf(f3);
        }

        public final FlashlightCardSwipeTouchHelper create(FlashlightCardInteractionListener flashlightCardInteractionListener) {
            return (FlashlightCardSwipeTouchHelper) FlashlightCardSwipeTouchHelper.factory.invoke(flashlightCardInteractionListener);
        }

        public final void installFactory(Function1 function1) {
            FlashlightCardSwipeTouchHelper.factory = function1;
        }
    }

    public FlashlightCardSwipeTouchHelper(FlashlightCardInteractionListener flashlightCardInteractionListener) {
        this.listener = flashlightCardInteractionListener;
        this.horizontalMaxProcess = 1.0f;
        if (FeatureOption.isSupportMultiModeFlashLight) {
            return;
        }
        this.horizontalMinProcess = 1.0f;
        this.horizontalMaxProcess = 1.0f;
    }

    public static float mapAxisProgress(float f, float f2, float f3, float f4) {
        return f < f2 ? MonoSpline$$ExternalSyntheticOutline0.m(1.0f, (float) Math.sin(RangesKt___RangesKt.coerceIn((f - (f2 - f4)) / f4, 0.0f, 1.0f) * 1.5707963267948966d), 0.05f, f2) : f <= f3 ? f : (((float) Math.sin(RangesKt___RangesKt.coerceIn((f - f3) / f4, 0.0f, 1.0f) * 1.5707963267948966d)) * 0.05f) + f3;
    }

    public final void attachTo(View view) {
        detach();
        this.card = view;
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.touchSlopSquared = scaledTouchSlop * scaledTouchSlop;
        Resources resources = view.getResources();
        this.designCardHeightPx = resources.getDimensionPixelSize(R.dimen.qs_flashlight_card_height);
        this.displayDensity = resources.getDisplayMetrics().density;
        onAttached(view);
        view.setOnTouchListener(this);
    }

    public final void detach() {
        View view = this.card;
        if (view != null) {
            view.setOnTouchListener(null);
        }
        this.card = null;
        this.designCardHeightPx = 0.0f;
        this.displayDensity = 0.0f;
        onDetached();
    }

    public final void dispatchProgress(MotionEvent motionEvent) {
        View view = this.card;
        if (view == null) {
            return;
        }
        float fResolveHorizontalFullDistancePx = resolveHorizontalFullDistancePx(view);
        float fComputeVerticalFullSwipeDistancePx = FlashlightSwipeGeometryHelper.Companion.computeVerticalFullSwipeDistancePx(view.getContext(), view.getHeight(), this.designCardHeightPx, this.displayDensity);
        if (fResolveHorizontalFullDistancePx <= 0.0f) {
            LogUtil.w$default(LogUtil.TAG_QS, TAG, Protection$$ExternalSyntheticOutline0.m(fResolveHorizontalFullDistancePx, "dispatchProgress: invalid fullDistancePx="), null, 8);
            return;
        }
        float rawX = motionEvent.getRawX() - this.downRawX;
        float rawY = motionEvent.getRawY() - this.downRawY;
        if (this.downRawX < this.cardHitRect.exactCenterX()) {
            rawX = -rawX;
        }
        float f = (-rawY) / fComputeVerticalFullSwipeDistancePx;
        float fCoerceIn = RangesKt___RangesKt.coerceIn(this.hProgressWhenActionDown + (rawX / fResolveHorizontalFullDistancePx), this.horizontalMinProcess - 0.6f, this.horizontalMaxProcess + 0.6f);
        float fCoerceIn2 = RangesKt___RangesKt.coerceIn(this.vProgressWhenActionDown + f, -0.8f, this.verticalMaxProgress + 0.8f);
        this.horizontalProgress = mapAxisProgress(fCoerceIn, this.horizontalMinProcess, this.horizontalMaxProcess, 0.6f);
        float fMapAxisProgress = mapAxisProgress(fCoerceIn2, 0.0f, this.verticalMaxProgress, 0.8f);
        this.verticalProgress = fMapAxisProgress;
        FlashlightDetailViewModel.access$onCardSwipeProgress(((FlashlightDetailViewModel$cardSwipeTouchHelper$1) this.listener).this$0, this.horizontalProgress, fMapAxisProgress);
    }

    public final View getCard() {
        return this.card;
    }

    public void onAttached(View view) {
    }

    public void onDetached() {
    }

    public final void onSwipeActionUp() {
        Companion companion = Companion;
        Float fAccess$resolveBounceTarget = Companion.access$resolveBounceTarget(companion, this.horizontalProgress, this.horizontalMinProcess, this.horizontalMaxProcess);
        float fFloatValue = fAccess$resolveBounceTarget != null ? fAccess$resolveBounceTarget.floatValue() : this.horizontalProgress;
        Float fAccess$resolveBounceTarget2 = Companion.access$resolveBounceTarget(companion, this.verticalProgress, 0.0f, this.verticalMaxProgress);
        float fFloatValue2 = fAccess$resolveBounceTarget2 != null ? fAccess$resolveBounceTarget2.floatValue() : this.verticalProgress;
        if (fFloatValue == this.horizontalProgress && fFloatValue2 == this.verticalProgress) {
            return;
        }
        this.horizontalProgress = fFloatValue;
        this.verticalProgress = fFloatValue2;
        ((FlashlightDetailViewModel$cardSwipeTouchHelper$1) this.listener).this$0.syncProgressToUi(fFloatValue, fFloatValue2, ProgressRenderMode.BounceAnimated.INSTANCE, false);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!shouldDeferTouchToChildControls(motionEvent)) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.isTracking = true;
                ((FlashlightDetailViewModel$cardSwipeTouchHelper$1) this.listener).this$0.levelCallbackBlocked = true;
                this.hasExceededTouchSlop = false;
                this.downRawX = motionEvent.getRawX();
                this.downRawY = motionEvent.getRawY();
                this.hProgressWhenActionDown = this.horizontalProgress;
                this.vProgressWhenActionDown = this.verticalProgress;
                View view2 = this.card;
                if (view2 != null && !view2.getGlobalVisibleRect(this.cardHitRect)) {
                    this.cardHitRect.setEmpty();
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("onTouchEvent: ACTION_DOWN in card, horizontalProgress=", this.horizontalProgress, " verticalProgress=", this.verticalProgress, "FlashlightCardSwipeTouchHelper-->"));
                }
            } else if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3 && this.isTracking) {
                        if (this.hasExceededTouchSlop) {
                            onSwipeActionUp();
                        }
                        FlashlightDetailViewModel.access$onCardSwipeTrackingEnded(((FlashlightDetailViewModel$cardSwipeTouchHelper$1) this.listener).this$0);
                        this.isTracking = false;
                        this.hasExceededTouchSlop = false;
                        this.downRawX = 0.0f;
                        this.downRawY = 0.0f;
                        return true;
                    }
                } else if (this.isTracking) {
                    if (this.hasExceededTouchSlop) {
                        dispatchProgress(motionEvent);
                        return true;
                    }
                    float rawX = motionEvent.getRawX() - this.downRawX;
                    float rawY = motionEvent.getRawY() - this.downRawY;
                    if ((rawY * rawY) + (rawX * rawX) > this.touchSlopSquared) {
                        this.hasExceededTouchSlop = true;
                        dispatchProgress(motionEvent);
                        return true;
                    }
                }
            } else if (this.isTracking) {
                if (this.hasExceededTouchSlop) {
                    dispatchProgress(motionEvent);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("onTouchEvent: ACTION_UP in card, horizontalProgress=", this.horizontalProgress, " verticalProgress=", this.verticalProgress, "FlashlightCardSwipeTouchHelper-->"));
                    }
                    onSwipeActionUp();
                } else {
                    FlashlightDetailViewModel.access$onCardClicked(((FlashlightDetailViewModel$cardSwipeTouchHelper$1) this.listener).this$0);
                }
                FlashlightDetailViewModel.access$onCardSwipeTrackingEnded(((FlashlightDetailViewModel$cardSwipeTouchHelper$1) this.listener).this$0);
                this.isTracking = false;
                this.hasExceededTouchSlop = false;
                this.downRawX = 0.0f;
                this.downRawY = 0.0f;
                return true;
            }
            return true;
        }
        return false;
    }

    public float resolveHorizontalFullDistancePx(View view) {
        return view.getWidth() / 4.0f;
    }

    public final void setCard(View view) {
        this.card = view;
    }

    public final void setInitialProgress(float f, float f2) {
        this.horizontalProgress = RangesKt___RangesKt.coerceIn(f, this.horizontalMinProcess, this.horizontalMaxProcess);
        this.verticalProgress = RangesKt___RangesKt.coerceIn(f2, 0.0f, this.verticalMaxProgress);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("setInitialProgress: horizontalProgress=", this.horizontalProgress, " verticalProgress=", this.verticalProgress, "FlashlightCardSwipeTouchHelper-->"));
        }
    }

    public final void setVerticalMaxProgress(float f) {
        this.verticalMaxProgress = f;
    }

    public boolean shouldDeferTouchToChildControls(MotionEvent motionEvent) {
        return false;
    }
}
