package com.oplus.systemui.qs.base.seek;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.MotionEvent;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.TouchMotionParamConfig;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsSliderTouchAnimationDelegate {
    public static final Companion Companion = new Companion();
    private final TouchMotionParamConfig animationParam;
    private final COUIComposeMotionAnimator.OnAnimationUpdateCallback animationUpdateCallback;
    public boolean isDownEventLocatedValidBounds;
    public boolean isLastEventValidBounds;
    public boolean isSimulating;
    public boolean pendingSimulateUp;
    public float simulateCurrentY;
    public boolean simulateDirection;
    public long simulateDownTime;
    public long simulateEventTime;
    private final Handler simulateHandler = new Handler(Looper.getMainLooper());
    public int simulateMoveCount;
    private final Runnable simulateMoveRunnable;
    public float simulateStartX;
    public float simulateStartY;
    private final OplusQsVerticalSeekBar slider;
    private String tag;
    private Function3 touchAnimationCallback;
    private COUITouchMotionAnimator touchMotionAnimation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQsSliderTouchAnimationDelegate(String str, OplusQsVerticalSeekBar oplusQsVerticalSeekBar, TouchMotionParamConfig touchMotionParamConfig) {
        this.slider = oplusQsVerticalSeekBar;
        this.animationParam = touchMotionParamConfig;
        this.tag = FileProvider$$ExternalSyntheticOutline0.m("OplusQsSliderTouchAnimationDelegate-", str);
        OplusQsSliderTouchAnimationDelegate$simulateMoveRunnable$1 oplusQsSliderTouchAnimationDelegate$simulateMoveRunnable$1 = new OplusQsSliderTouchAnimationDelegate$simulateMoveRunnable$1();
        oplusQsSliderTouchAnimationDelegate$simulateMoveRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.simulateMoveRunnable = oplusQsSliderTouchAnimationDelegate$simulateMoveRunnable$1;
        OplusQsSliderTouchAnimationDelegate$animationUpdateCallback$1 oplusQsSliderTouchAnimationDelegate$animationUpdateCallback$1 = new OplusQsSliderTouchAnimationDelegate$animationUpdateCallback$1();
        oplusQsSliderTouchAnimationDelegate$animationUpdateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.animationUpdateCallback = oplusQsSliderTouchAnimationDelegate$animationUpdateCallback$1;
        COUITouchMotionAnimator cOUITouchMotionAnimator = new COUITouchMotionAnimator(oplusQsVerticalSeekBar.getContext());
        cOUITouchMotionAnimator.setDeformationEnable(true);
        cOUITouchMotionAnimator.setRubberEnable(true);
        cOUITouchMotionAnimator.setPressScaleEnable(false);
        cOUITouchMotionAnimator.addOnAnimationUpdateCallback(oplusQsSliderTouchAnimationDelegate$animationUpdateCallback$1);
        cOUITouchMotionAnimator.config(touchMotionParamConfig);
        this.touchMotionAnimation = cOUITouchMotionAnimator;
    }

    public static final void access$dispatchSimulateMove(OplusQsSliderTouchAnimationDelegate oplusQsSliderTouchAnimationDelegate) {
        if (oplusQsSliderTouchAnimationDelegate.isSimulating) {
            float f = ((oplusQsSliderTouchAnimationDelegate.simulateDirection ? -1.0f : 1.0f) * 30.0f) + oplusQsSliderTouchAnimationDelegate.simulateCurrentY;
            float f2 = oplusQsSliderTouchAnimationDelegate.simulateStartY;
            float fCoerceIn = RangesKt___RangesKt.coerceIn(f, f2 - 240.0f, f2 + 240.0f);
            oplusQsSliderTouchAnimationDelegate.simulateCurrentY = fCoerceIn;
            oplusQsSliderTouchAnimationDelegate.simulateEventTime += 16;
            oplusQsSliderTouchAnimationDelegate.dispatchSimulateTouchEvent(oplusQsSliderTouchAnimationDelegate.simulateStartX, fCoerceIn, 2);
            int i = oplusQsSliderTouchAnimationDelegate.simulateMoveCount + 1;
            oplusQsSliderTouchAnimationDelegate.simulateMoveCount = i;
            if (!oplusQsSliderTouchAnimationDelegate.pendingSimulateUp || i < 4) {
                oplusQsSliderTouchAnimationDelegate.simulateHandler.postDelayed(oplusQsSliderTouchAnimationDelegate.simulateMoveRunnable, 16L);
            } else {
                oplusQsSliderTouchAnimationDelegate.dispatchSimulateUp();
            }
        }
    }

    public final void destroy() {
        this.simulateHandler.removeCallbacksAndMessages(null);
        this.simulateHandler.removeCallbacks(this.simulateMoveRunnable);
        this.isSimulating = false;
        this.pendingSimulateUp = false;
        this.simulateMoveCount = 0;
        this.touchMotionAnimation.cancel();
        COUITouchMotionAnimator cOUITouchMotionAnimator = this.touchMotionAnimation;
        COUIComposeMotionAnimator.OnAnimationUpdateCallback onAnimationUpdateCallback = this.animationUpdateCallback;
        ArrayList arrayList = cOUITouchMotionAnimator.mUpdateCallbacks;
        int iIndexOf = arrayList.indexOf(onAnimationUpdateCallback);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
    }

    public final void dispatchNewTouchEvent(MotionEvent motionEvent, int i) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(i);
        if (i == 0) {
            this.touchMotionAnimation.config(this.animationParam);
        }
        this.touchMotionAnimation.handleTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public final void dispatchSimulateTouchEvent(float f, float f2, int i) {
        MotionEvent motionEventObtain = MotionEvent.obtain(this.simulateDownTime, this.simulateEventTime, i, f, f2, 0);
        motionEventObtain.getClass();
        handleTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public final void dispatchSimulateUp() {
        if (this.isSimulating) {
            this.simulateHandler.removeCallbacks(this.simulateMoveRunnable);
            this.simulateEventTime += 16;
            dispatchSimulateTouchEvent(this.simulateStartX, this.simulateCurrentY, 1);
            this.isSimulating = false;
            this.pendingSimulateUp = false;
        }
    }

    public final Function3 getTouchAnimationCallback() {
        return this.touchAnimationCallback;
    }

    public final void handleSimulateEventCode(int i) {
        if (i < 0) {
            return;
        }
        this.simulateDirection = (i & 2) == 2;
        if ((i & 1) != 1) {
            if (this.isSimulating) {
                if (this.simulateMoveCount >= 4) {
                    dispatchSimulateUp();
                    return;
                } else {
                    this.pendingSimulateUp = true;
                    return;
                }
            }
            return;
        }
        this.simulateHandler.removeCallbacks(this.simulateMoveRunnable);
        this.isSimulating = true;
        this.pendingSimulateUp = false;
        this.simulateMoveCount = 0;
        this.simulateStartX = this.slider.getWidth() / 2.0f;
        float height = this.simulateDirection ? 0.0f : this.slider.getHeight();
        this.simulateStartY = height;
        this.simulateCurrentY = height;
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.simulateDownTime = jUptimeMillis;
        this.simulateEventTime = jUptimeMillis;
        dispatchSimulateTouchEvent(this.simulateStartX, this.simulateCurrentY, 0);
        this.simulateHandler.postDelayed(this.simulateMoveRunnable, 16L);
    }

    public final void handleSizeChanged(int i, int i2, int i3, int i4) {
        LogUtil.i$default(LogUtil.TAG_QS, this.tag, Fragment$5$$ExternalSyntheticOutline0.m(FloatList$$ExternalSyntheticOutline0.m("onSizeChanged: w=", i, i2, ", h=", ", oldw="), i3, i4, ", oldh="), null, 8);
        this.touchMotionAnimation.onSizeChange(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            com.oplus.systemui.qs.base.seek.OplusQsVerticalSeekBar r0 = r5.slider
            int r0 = r0.getProgress()
            com.oplus.systemui.qs.base.seek.OplusQsVerticalSeekBar r1 = r5.slider
            int r1 = r1.getMax()
            float r0 = (float) r0
            float r1 = (float) r1
            r2 = 1048576000(0x3e800000, float:0.25)
            float r2 = r2 * r1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 <= 0) goto L21
            r2 = 1061158912(0x3f400000, float:0.75)
            float r1 = r1 * r2
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L1f
            goto L21
        L1f:
            r0 = r3
            goto L22
        L21:
            r0 = r4
        L22:
            int r1 = r6.getActionMasked()
            if (r1 == 0) goto L61
            if (r1 == r4) goto L55
            r2 = 2
            if (r1 == r2) goto L31
            r2 = 3
            if (r1 == r2) goto L55
            goto L71
        L31:
            boolean r1 = r5.isDownEventLocatedValidBounds
            if (r0 == 0) goto L45
            if (r1 != 0) goto L3f
            boolean r1 = r5.isLastEventValidBounds
            if (r1 != 0) goto L3f
            r5.dispatchNewTouchEvent(r6, r3)
            goto L71
        L3f:
            com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator r1 = r5.touchMotionAnimation
            r1.handleTouchEvent(r6)
            goto L71
        L45:
            if (r1 != 0) goto L4f
            boolean r1 = r5.isLastEventValidBounds
            if (r1 == 0) goto L71
            r5.dispatchNewTouchEvent(r6, r4)
            goto L71
        L4f:
            com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator r1 = r5.touchMotionAnimation
            r1.handleTouchEvent(r6)
            goto L71
        L55:
            if (r0 == 0) goto L5d
            com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator r1 = r5.touchMotionAnimation
            r1.handleTouchEvent(r6)
            goto L71
        L5d:
            r5.dispatchNewTouchEvent(r6, r4)
            goto L71
        L61:
            r5.isDownEventLocatedValidBounds = r0
            if (r0 == 0) goto L71
            com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator r1 = r5.touchMotionAnimation
            com.coui.appcompat.animation.touchanimation.TouchMotionParamConfig r2 = r5.animationParam
            r1.config(r2)
            com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator r1 = r5.touchMotionAnimation
            r1.handleTouchEvent(r6)
        L71:
            r5.isLastEventValidBounds = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.base.seek.OplusQsSliderTouchAnimationDelegate.handleTouchEvent(android.view.MotionEvent):void");
    }

    public final void setTouchAnimationCallback(Function3 function3) {
        this.touchAnimationCallback = function3;
    }
}
