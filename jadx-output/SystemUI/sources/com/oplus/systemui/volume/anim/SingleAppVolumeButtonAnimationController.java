package com.oplus.systemui.volume.anim;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FlingAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.volume.utils.VolumeAnimUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SingleAppVolumeButtonAnimationController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SingleAppVolumeButtonAnimationController";
    private Animator currentAnimator;
    private FlingAnimation flingAnimationX;
    private FlingAnimation flingAnimationY;
    public final float flingFriction;
    private SpringAnimation springAnimationX;
    private SpringAnimation springAnimationY;
    public final float springDamping;
    public final float springStiffness;
    private final View view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SingleAppVolumeButtonAnimationController(View view, float f, float f2, float f3) {
        this.view = view;
        this.springStiffness = f;
        this.springDamping = f2;
        this.flingFriction = f3;
    }

    public static final void access$flingThenSpring$stopYFlingAndStartSpring(Ref$BooleanRef ref$BooleanRef, SingleAppVolumeButtonAnimationController singleAppVolumeButtonAnimationController) {
        if (ref$BooleanRef.element) {
            return;
        }
        ref$BooleanRef.element = true;
        FlingAnimation flingAnimation = singleAppVolumeButtonAnimationController.flingAnimationY;
        if (flingAnimation != null && flingAnimation.mRunning) {
            flingAnimation.cancel();
        }
        singleAppVolumeButtonAnimationController.flingAnimationY = null;
    }

    public final void cancelAll() {
        Animator animator = this.currentAnimator;
        if (animator != null) {
            animator.cancel();
        }
        this.currentAnimator = null;
        FlingAnimation flingAnimation = this.flingAnimationX;
        if (flingAnimation != null) {
            flingAnimation.cancel();
        }
        this.flingAnimationX = null;
        FlingAnimation flingAnimation2 = this.flingAnimationY;
        if (flingAnimation2 != null) {
            flingAnimation2.cancel();
        }
        this.flingAnimationY = null;
        SpringAnimation springAnimation = this.springAnimationX;
        if (springAnimation != null) {
            springAnimation.cancel();
        }
        this.springAnimationX = null;
        SpringAnimation springAnimation2 = this.springAnimationY;
        if (springAnimation2 != null) {
            springAnimation2.cancel();
        }
        this.springAnimationY = null;
        this.view.animate().cancel();
    }

    public final void fadeout(Function0 function0) {
        cancelAll();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "SingleAppVolumeButtonAnimationController-->fadeout");
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(VolumeAnimUtil.DURATION_ROW_HIDE);
        valueAnimatorOfFloat.setInterpolator(VolumeAnimUtil.VOLUME_HIDE_INTERPOLATOR);
        int i = 1;
        SingleAppVolumeButtonAnimationController$flyIn$2$1 singleAppVolumeButtonAnimationController$flyIn$2$1 = new SingleAppVolumeButtonAnimationController$flyIn$2$1(i);
        singleAppVolumeButtonAnimationController$flyIn$2$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(singleAppVolumeButtonAnimationController$flyIn$2$1);
        valueAnimatorOfFloat.addListener(new SingleAppVolumeButtonAnimationController$flyIn$2$2(this, function0, i));
        valueAnimatorOfFloat.start();
        this.currentAnimator = valueAnimatorOfFloat;
    }

    public final void flingThenSpring(float f, float f2, float f3, Rect rect, Rect rect2, Function2 function2) {
        cancelAll();
        float x = this.view.getX();
        float y = this.view.getY();
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = y;
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        float f4 = rect.left;
        float f5 = rect.right;
        float f6 = rect.top;
        float f7 = rect.bottom;
        FlingAnimation flingAnimation = new FlingAnimation(DynamicAnimation.X, this.view);
        float f8 = this.flingFriction;
        flingAnimation.setFriction(f8);
        flingAnimation.setStartVelocity(f2);
        flingAnimation.setMinValue(Math.min(x, f4));
        flingAnimation.setMaxValue(Math.max(x, f5));
        SingleAppVolumeButtonAnimationController$flingThenSpring$1$1 singleAppVolumeButtonAnimationController$flingThenSpring$1$1 = new SingleAppVolumeButtonAnimationController$flingThenSpring$1$1();
        singleAppVolumeButtonAnimationController$flingThenSpring$1$1.$flingAnimMaxX = f5;
        singleAppVolumeButtonAnimationController$flingThenSpring$1$1.$flingAnimMinX = f4;
        singleAppVolumeButtonAnimationController$flingThenSpring$1$1.$yFlingStoppedByXBoundary = ref$BooleanRef;
        singleAppVolumeButtonAnimationController$flingThenSpring$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        flingAnimation.addUpdateListener(singleAppVolumeButtonAnimationController$flingThenSpring$1$1);
        SingleAppVolumeButtonAnimationController$flingThenSpring$1$2 singleAppVolumeButtonAnimationController$flingThenSpring$1$2 = new SingleAppVolumeButtonAnimationController$flingThenSpring$1$2();
        singleAppVolumeButtonAnimationController$flingThenSpring$1$2.this$0 = this;
        singleAppVolumeButtonAnimationController$flingThenSpring$1$2.$targetX = f;
        singleAppVolumeButtonAnimationController$flingThenSpring$1$2.$successCount = ref$IntRef;
        singleAppVolumeButtonAnimationController$flingThenSpring$1$2.$onFlingComplete = function2;
        singleAppVolumeButtonAnimationController$flingThenSpring$1$2.$endX = f;
        singleAppVolumeButtonAnimationController$flingThenSpring$1$2.$endY = ref$FloatRef;
        singleAppVolumeButtonAnimationController$flingThenSpring$1$2.$draggableBounds = rect2;
        VarHandle.storeStoreFence();
        flingAnimation.addEndListener(singleAppVolumeButtonAnimationController$flingThenSpring$1$2);
        flingAnimation.start();
        this.flingAnimationX = flingAnimation;
        FlingAnimation flingAnimation2 = new FlingAnimation(DynamicAnimation.Y, this.view);
        flingAnimation2.setFriction(f8);
        flingAnimation2.setStartVelocity(f3);
        flingAnimation2.setMinValue(Math.min(y, f6));
        flingAnimation2.setMaxValue(Math.max(y, f7));
        SingleAppVolumeButtonAnimationController$flingThenSpring$2$1 singleAppVolumeButtonAnimationController$flingThenSpring$2$1 = new SingleAppVolumeButtonAnimationController$flingThenSpring$2$1();
        singleAppVolumeButtonAnimationController$flingThenSpring$2$1.$yFlingStoppedByXBoundary = ref$BooleanRef;
        singleAppVolumeButtonAnimationController$flingThenSpring$2$1.$flingAnimMinY = f6;
        singleAppVolumeButtonAnimationController$flingThenSpring$2$1.$flingAnimMaxY = f7;
        singleAppVolumeButtonAnimationController$flingThenSpring$2$1.$endY = ref$FloatRef;
        singleAppVolumeButtonAnimationController$flingThenSpring$2$1.this$0 = this;
        singleAppVolumeButtonAnimationController$flingThenSpring$2$1.$successCount = ref$IntRef;
        singleAppVolumeButtonAnimationController$flingThenSpring$2$1.$onFlingComplete = function2;
        singleAppVolumeButtonAnimationController$flingThenSpring$2$1.$endX = f;
        singleAppVolumeButtonAnimationController$flingThenSpring$2$1.$draggableBounds = rect2;
        VarHandle.storeStoreFence();
        flingAnimation2.addEndListener(singleAppVolumeButtonAnimationController$flingThenSpring$2$1);
        flingAnimation2.start();
        this.flingAnimationY = flingAnimation2;
    }

    public final void flyIn(float f, float f2, float f3, Function0 function0) {
        cancelAll();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("flyIn: fromX=", f, ", toX=", f2, ", toY="), f3, "SingleAppVolumeButtonAnimationController-->", "SystemUi--Volume");
        }
        this.view.setX(f);
        this.view.setY(f3);
        this.view.setAlpha(1.0f);
        int i = 0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(VolumeAnimUtil.DURATION_ONE_ROW_SHOW);
        valueAnimatorOfFloat.setInterpolator(VolumeAnimUtil.VOLUME_SHOW_INTERPOLATOR);
        SingleAppVolumeButtonAnimationController$flyIn$2$1 singleAppVolumeButtonAnimationController$flyIn$2$1 = new SingleAppVolumeButtonAnimationController$flyIn$2$1(i);
        singleAppVolumeButtonAnimationController$flyIn$2$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(singleAppVolumeButtonAnimationController$flyIn$2$1);
        valueAnimatorOfFloat.addListener(new SingleAppVolumeButtonAnimationController$flyIn$2$2(this, function0, i));
        valueAnimatorOfFloat.start();
        this.currentAnimator = valueAnimatorOfFloat;
    }

    public final void flyOut(float f, Function0 function0) {
        cancelAll();
        float x = this.view.getX();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("flyOut: startX=", x, ", toX=", f, "SingleAppVolumeButtonAnimationController-->"));
        }
        int i = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(x, f);
        valueAnimatorOfFloat.setDuration(VolumeAnimUtil.DURATION_ROW_HIDE);
        valueAnimatorOfFloat.setInterpolator(VolumeAnimUtil.VOLUME_HIDE_INTERPOLATOR);
        SingleAppVolumeButtonAnimationController$flyIn$2$1 singleAppVolumeButtonAnimationController$flyIn$2$1 = new SingleAppVolumeButtonAnimationController$flyIn$2$1(i);
        singleAppVolumeButtonAnimationController$flyIn$2$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(singleAppVolumeButtonAnimationController$flyIn$2$1);
        valueAnimatorOfFloat.addListener(new SingleAppVolumeButtonAnimationController$flyIn$2$2(this, function0, i));
        valueAnimatorOfFloat.start();
        this.currentAnimator = valueAnimatorOfFloat;
    }

    public final float getCurrentX() {
        return this.view.getX();
    }

    public final float getCurrentY() {
        return this.view.getY();
    }

    public final void moveTo(float f, float f2) {
        cancelAll();
        this.view.setX(f);
        this.view.setY(f2);
    }

    public final void setFlyingOut(boolean z) {
    }
}
