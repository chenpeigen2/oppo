package com.oplus.systemui.keyguard.anim.transition;

import android.animation.Animator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.view.SurfaceControl;
import android.view.View;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.animation.TransitionAnimator;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.coui.appcompat.animation.dynamicanimation.COUIRtAnimationImpl;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.keyguard.KeyguardAffordanceHelper;
import com.oplus.view.OplusRenderNodeAnimator;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQuickLaunchRTAnimator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQuickLaunchRTAnimator";
    private final View container;
    public final boolean enableBlur;
    public float endCorner;
    public volatile boolean hasMoveUpAppSc;
    public boolean hasResetAppScBlur;
    public float iconEndScale;
    private final Matrix iconMatrix;
    public float iconStartScale;
    public final boolean isLaunching;
    private final KeyguardAffordanceHelper keyguardAffordanceHelper;
    public boolean needNotifyAnimStart;
    private Function0 onEnd;
    private final Object pendingAppLayerLock;
    private SurfaceControl pendingAppLeash;
    public int resetDelayFrameCount;
    public boolean rtCenterXDone;
    public boolean rtCenterXLogicalDone;
    public boolean rtCenterXUpdated;
    public boolean rtCenterYDone;
    public boolean rtCenterYLogicalDone;
    public boolean rtCenterYUpdated;
    public float rtCurrentAlpha;
    public float rtCurrentCenterX;
    public float rtCurrentCenterY;
    public volatile float rtProgress;
    public boolean rtScaleDone;
    public boolean rtScaleUpdated;
    public float rtStartScale;
    private final TransitionAnimator.State rtState;
    public volatile boolean rtWindowAnimStarted;
    private final CopyOnWriteArrayList<Animator> rtWindowAnimators;
    private final Rect rtWindowCrop;
    private final RectF rtWindowCropF;
    private final Matrix rtWindowInvertMatrix;
    private final Matrix rtWindowMatrix;
    private final CopyOnWriteArrayList<COUISpringAnimation> rtWindowSprings;
    private AnimatedSurface rtWindowTarget;
    public int startBlurRadius;
    public float startCorner;
    private final float[] tempArray;
    private Rect startRect = new Rect();
    private Rect endRect = new Rect();
    public float rtEndScale = 1.0f;
    public float rtCurrentScale = 1.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RTSpingParams {
        public final float alphaDampingRatio;
        public final long alphaDelay;
        public final float alphaStiffness;
        public final float scaleDampingRatio;
        public final float scaleStiffness;
        public final float scaleVelocity;
        public final float xDampingRatio;
        public final float xStiffness;
        private final Float xVelocity;
        public final float yDampingRatio;
        public final float yStiffness;
        private final Float yVelocity;

        public RTSpingParams(float f, float f2, Float f3, float f4, float f5, Float f6, float f7, float f8, float f9, float f10, float f11, long j) {
            this.xStiffness = f;
            this.xDampingRatio = f2;
            this.xVelocity = f3;
            this.yStiffness = f4;
            this.yDampingRatio = f5;
            this.yVelocity = f6;
            this.scaleStiffness = f7;
            this.scaleDampingRatio = f8;
            this.scaleVelocity = f9;
            this.alphaStiffness = f10;
            this.alphaDampingRatio = f11;
            this.alphaDelay = j;
        }

        public final Float component3() {
            return this.xVelocity;
        }

        public final Float component6() {
            return this.yVelocity;
        }

        public final RTSpingParams copy(float f, float f2, Float f3, float f4, float f5, Float f6, float f7, float f8, float f9, float f10, float f11, long j) {
            return new RTSpingParams(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RTSpingParams)) {
                return false;
            }
            RTSpingParams rTSpingParams = (RTSpingParams) obj;
            return Float.compare(this.xStiffness, rTSpingParams.xStiffness) == 0 && Float.compare(this.xDampingRatio, rTSpingParams.xDampingRatio) == 0 && Intrinsics.areEqual((Object) this.xVelocity, (Object) rTSpingParams.xVelocity) && Float.compare(this.yStiffness, rTSpingParams.yStiffness) == 0 && Float.compare(this.yDampingRatio, rTSpingParams.yDampingRatio) == 0 && Intrinsics.areEqual((Object) this.yVelocity, (Object) rTSpingParams.yVelocity) && Float.compare(this.scaleStiffness, rTSpingParams.scaleStiffness) == 0 && Float.compare(this.scaleDampingRatio, rTSpingParams.scaleDampingRatio) == 0 && Float.compare(this.scaleVelocity, rTSpingParams.scaleVelocity) == 0 && Float.compare(this.alphaStiffness, rTSpingParams.alphaStiffness) == 0 && Float.compare(this.alphaDampingRatio, rTSpingParams.alphaDampingRatio) == 0 && this.alphaDelay == rTSpingParams.alphaDelay;
        }

        public final float getAlphaDampingRatio() {
            return this.alphaDampingRatio;
        }

        public final long getAlphaDelay() {
            return this.alphaDelay;
        }

        public final float getAlphaStiffness() {
            return this.alphaStiffness;
        }

        public final float getScaleDampingRatio() {
            return this.scaleDampingRatio;
        }

        public final float getScaleStiffness() {
            return this.scaleStiffness;
        }

        public final float getScaleVelocity() {
            return this.scaleVelocity;
        }

        public final float getXDampingRatio() {
            return this.xDampingRatio;
        }

        public final float getXStiffness() {
            return this.xStiffness;
        }

        public final Float getXVelocity() {
            return this.xVelocity;
        }

        public final float getYDampingRatio() {
            return this.yDampingRatio;
        }

        public final float getYStiffness() {
            return this.yStiffness;
        }

        public final Float getYVelocity() {
            return this.yVelocity;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.xDampingRatio, Float.hashCode(this.xStiffness) * 31, 31);
            Float f = this.xVelocity;
            int iM2 = ChangeSize$$ExternalSyntheticOutline0.m(this.yDampingRatio, ChangeSize$$ExternalSyntheticOutline0.m(this.yStiffness, (iM + (f == null ? 0 : f.hashCode())) * 31, 31), 31);
            Float f2 = this.yVelocity;
            return Long.hashCode(this.alphaDelay) + ChangeSize$$ExternalSyntheticOutline0.m(this.alphaDampingRatio, ChangeSize$$ExternalSyntheticOutline0.m(this.alphaStiffness, ChangeSize$$ExternalSyntheticOutline0.m(this.scaleVelocity, ChangeSize$$ExternalSyntheticOutline0.m(this.scaleDampingRatio, ChangeSize$$ExternalSyntheticOutline0.m(this.scaleStiffness, (iM2 + (f2 != null ? f2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31);
        }

        public String toString() {
            Float f = this.xVelocity;
            Float f2 = this.yVelocity;
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("RTSpingParams(xStiffness=", this.xStiffness, ", xDampingRatio=", this.xDampingRatio, ", xVelocity=");
            sbM.append(f);
            sbM.append(", yStiffness=");
            sbM.append(this.yStiffness);
            sbM.append(", yDampingRatio=");
            sbM.append(this.yDampingRatio);
            sbM.append(", yVelocity=");
            sbM.append(f2);
            sbM.append(", scaleStiffness=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.scaleStiffness, ", scaleDampingRatio=", this.scaleDampingRatio, ", scaleVelocity=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.scaleVelocity, ", alphaStiffness=", this.alphaStiffness, ", alphaDampingRatio=");
            sbM.append(this.alphaDampingRatio);
            sbM.append(", alphaDelay=");
            sbM.append(this.alphaDelay);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.transition.OplusQuickLaunchRTAnimator$startRtWindowAnimation$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ COUISpringAnimation $alphaAnim;
        public /* synthetic */ View $view;
        public /* synthetic */ OplusQuickLaunchRTAnimator this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.rtWindowAnimStarted) {
                KgdLogUtil.i(OplusQuickLaunchRTAnimator.TAG, "startRtAnimator alphaAnim");
                this.this$0.startRtAnimator(this.$alphaAnim, this.$view);
            }
        }
    }

    public OplusQuickLaunchRTAnimator(boolean z, View view, boolean z2, KeyguardAffordanceHelper keyguardAffordanceHelper) {
        this.isLaunching = z;
        this.container = view;
        this.enableBlur = z2;
        this.keyguardAffordanceHelper = keyguardAffordanceHelper;
        this.rtCurrentAlpha = z ? 0.0f : 1.0f;
        this.iconMatrix = new Matrix();
        this.tempArray = new float[9];
        this.rtWindowMatrix = new Matrix();
        this.rtWindowInvertMatrix = new Matrix();
        this.rtState = new TransitionAnimator.State(0, 0, 0, 0, 0.0f, 0.0f, 0.0f, 127);
        this.rtWindowCrop = new Rect();
        this.rtWindowCropF = new RectF();
        this.rtWindowAnimators = new CopyOnWriteArrayList<>();
        this.rtWindowSprings = new CopyOnWriteArrayList<>();
        this.pendingAppLayerLock = new Object();
        this.resetDelayFrameCount = 1;
        this.needNotifyAnimStart = true;
    }

    public static /* synthetic */ COUISpringAnimation createSpringAnimator$default(OplusQuickLaunchRTAnimator oplusQuickLaunchRTAnimator, float f, float f2, float f3, float f4, Float f5, Function2 function2, int i) {
        if ((i & 16) != 0) {
            f5 = null;
        }
        return oplusQuickLaunchRTAnimator.createSpringAnimator(f, f2, f3, f4, f5, null, function2);
    }

    public final boolean attachAppLayerBelowRtWindowTarget(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        AnimatedSurface animatedSurface = this.rtWindowTarget;
        if (animatedSurface == null) {
            synchronized (this.pendingAppLayerLock) {
                this.pendingAppLeash = surfaceControl;
            }
            KgdLogUtil.i(TAG, "pending attachAppLayerBelowRtWindowTarget appLeash=" + surfaceControl + " t=" + transaction);
            transaction.apply();
            return false;
        }
        if (!this.rtWindowAnimStarted || !animatedSurface.leash.isValid() || !surfaceControl.isValid()) {
            KgdLogUtil.i(TAG, "attach target failed");
            transaction.apply();
            return false;
        }
        transaction.reparent(surfaceControl, animatedSurface.leash);
        transaction.setAlpha(surfaceControl, 1.0f);
        transaction.apply();
        KgdLogUtil.i(TAG, "attachAppLayerBelowRtWindowTarget appLeash=" + surfaceControl + " anchor=" + animatedSurface.leash);
        return true;
    }

    public final COUISpringAnimation createSpringAnimator(float f, float f2, float f3, float f4, Float f5, Function0 function0, Function2 function2) {
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setStiffness(f3);
        cOUISpringForce.setDampingRatio(f4);
        cOUISpringForce.setFinalPosition(f2);
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setStartValue(f);
        if (f5 != null) {
            cOUISpringAnimation.setStartVelocity(f5.floatValue());
        }
        cOUISpringAnimation.setMinimumVisibleChange(0.001f);
        OplusQuickLaunchRTAnimator$createSpringAnimator$1$1 oplusQuickLaunchRTAnimator$createSpringAnimator$1$1 = new OplusQuickLaunchRTAnimator$createSpringAnimator$1$1();
        oplusQuickLaunchRTAnimator$createSpringAnimator$1$1.$onUpdate = function2;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(oplusQuickLaunchRTAnimator$createSpringAnimator$1$1);
        OplusQuickLaunchRTAnimator$createSpringAnimator$1$2 oplusQuickLaunchRTAnimator$createSpringAnimator$1$2 = new OplusQuickLaunchRTAnimator$createSpringAnimator$1$2();
        oplusQuickLaunchRTAnimator$createSpringAnimator$1$2.$onLogicallyComplete = function0;
        VarHandle.storeStoreFence();
        if (!cOUISpringAnimation.mLogicallyCompleteListeners.contains(oplusQuickLaunchRTAnimator$createSpringAnimator$1$2)) {
            cOUISpringAnimation.mLogicallyCompleteListeners.add(oplusQuickLaunchRTAnimator$createSpringAnimator$1$2);
        }
        OplusQuickLaunchRTAnimator$createSpringAnimator$1$3 oplusQuickLaunchRTAnimator$createSpringAnimator$1$3 = new OplusQuickLaunchRTAnimator$createSpringAnimator$1$3();
        oplusQuickLaunchRTAnimator$createSpringAnimator$1$3.$onUpdate = function2;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(oplusQuickLaunchRTAnimator$createSpringAnimator$1$3);
        this.rtWindowSprings.add(cOUISpringAnimation);
        return cOUISpringAnimation;
    }

    public final float getRtProgress() {
        return this.rtProgress;
    }

    public final boolean isRtStateEqualEndState() {
        return this.rtState.getLeft() == this.endRect.left && this.rtState.getTop() == this.endRect.top && this.rtState.getRight() == this.endRect.right && this.rtState.getBottom() == this.endRect.bottom;
    }

    public final void markRtLogicalCompleteAndMaybeMotify(int i) {
        if (i == 1) {
            this.rtCenterXLogicalDone = true;
        } else if (i != 2) {
            return;
        } else {
            this.rtCenterYLogicalDone = true;
        }
        if (this.rtCenterXLogicalDone && this.rtCenterYLogicalDone) {
            this.rtCenterXLogicalDone = false;
            this.rtCenterYLogicalDone = false;
            KeyguardAffordanceHelper keyguardAffordanceHelper = this.keyguardAffordanceHelper;
            if (keyguardAffordanceHelper == null || this.isLaunching || keyguardAffordanceHelper.rtDragTranslationX != 0.0f || keyguardAffordanceHelper.isTouching || keyguardAffordanceHelper.clearForShowBouncer) {
                return;
            }
            KgdLogUtil.i(KeyguardAffordanceHelper.TAG, "onTransitionAnimationLogicallyComplete");
            keyguardAffordanceHelper.startSnapBackSurfaceCrossFade();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void markRtUpdateAndMaybeApply(int r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.transition.OplusQuickLaunchRTAnimator.markRtUpdateAndMaybeApply(int, boolean):void");
    }

    public final void startRtAnimator(COUISpringAnimation cOUISpringAnimation, View view) {
        Animator animatorCreateRtAnimator = OplusRenderNodeAnimator.createRtAnimator(new COUIRtAnimationImpl(cOUISpringAnimation), view);
        this.rtWindowAnimators.add(animatorCreateRtAnimator);
        animatorCreateRtAnimator.start();
    }

    public final void startRtWindowAnimation(AnimatedSurface animatedSurface, View view, Rect rect, float f, Rect rect2, float f2, float f3, float f4, RTSpingParams rTSpingParams, Function0 function0) {
        stopRtWindowAnimation(false);
        this.rtCenterXUpdated = false;
        this.rtCenterYUpdated = false;
        this.rtScaleUpdated = false;
        this.rtCenterXDone = false;
        this.rtCenterYDone = false;
        this.rtScaleDone = false;
        this.rtCenterXLogicalDone = false;
        this.rtCenterYLogicalDone = false;
        this.startRect.set(rect);
        this.startCorner = f;
        this.endRect.set(rect2);
        this.endCorner = f2;
        this.iconStartScale = f3;
        this.iconEndScale = f4;
        this.onEnd = function0;
        this.rtWindowTarget = animatedSurface;
        this.rtWindowAnimStarted = true;
        OplusMultiLayerBlurManager oplusMultiLayerBlurManager = OplusMultiLayerBlurManager.INSTANCE;
        this.startBlurRadius = oplusMultiLayerBlurManager.getLastBlurRadius();
        oplusMultiLayerBlurManager.getLastFactor();
        this.rtCurrentCenterX = rect.exactCenterX();
        this.rtCurrentCenterY = rect.exactCenterY();
        float fWidth = rect2.width();
        if (fWidth < 1.0f) {
            fWidth = 1.0f;
        }
        float fWidth2 = rect.width();
        if (fWidth2 < 1.0f) {
            fWidth2 = 1.0f;
        }
        boolean z = this.isLaunching;
        float f5 = z ? fWidth2 / fWidth : 1.0f;
        this.rtStartScale = f5;
        this.rtEndScale = z ? 1.0f : fWidth / fWidth2;
        this.rtCurrentScale = f5;
        this.rtCurrentAlpha = z ? 0.0f : 1.0f;
        this.rtProgress = 0.0f;
        KgdLogUtil.i(TAG, "rtStart startRect:" + rect + " iconStartScale:" + f3);
        float fExactCenterX = rect.exactCenterX();
        float fExactCenterX2 = rect2.exactCenterX();
        float xStiffness = rTSpingParams.getXStiffness();
        float xDampingRatio = rTSpingParams.getXDampingRatio();
        Float xVelocity = rTSpingParams.getXVelocity();
        OplusQuickLaunchRTAnimator$$ExternalSyntheticLambda0 oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda0 = new OplusQuickLaunchRTAnimator$$ExternalSyntheticLambda0(0);
        oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        OplusQuickLaunchRTAnimator$$ExternalSyntheticLambda1 oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda1 = new OplusQuickLaunchRTAnimator$$ExternalSyntheticLambda1(0);
        oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimator = createSpringAnimator(fExactCenterX, fExactCenterX2, xStiffness, xDampingRatio, xVelocity, oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda0, oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda1);
        float fExactCenterY = rect.exactCenterY();
        float fExactCenterY2 = rect2.exactCenterY();
        float yStiffness = rTSpingParams.getYStiffness();
        float yDampingRatio = rTSpingParams.getYDampingRatio();
        Float yVelocity = rTSpingParams.getYVelocity();
        OplusQuickLaunchRTAnimator$$ExternalSyntheticLambda0 oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda02 = new OplusQuickLaunchRTAnimator$$ExternalSyntheticLambda0(1);
        oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        OplusQuickLaunchRTAnimator$$ExternalSyntheticLambda1 oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda12 = new OplusQuickLaunchRTAnimator$$ExternalSyntheticLambda1(1);
        oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimator2 = createSpringAnimator(fExactCenterY, fExactCenterY2, yStiffness, yDampingRatio, yVelocity, oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda02, oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda12);
        float f6 = this.rtStartScale;
        float f7 = this.rtEndScale;
        float scaleStiffness = rTSpingParams.getScaleStiffness();
        float scaleDampingRatio = rTSpingParams.getScaleDampingRatio();
        Float fValueOf = Float.valueOf(rTSpingParams.getScaleVelocity());
        OplusQuickLaunchRTAnimator$$ExternalSyntheticLambda1 oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda13 = new OplusQuickLaunchRTAnimator$$ExternalSyntheticLambda1(2);
        oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimator$default = createSpringAnimator$default(this, f6, f7, scaleStiffness, scaleDampingRatio, fValueOf, oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda13, 64);
        boolean z2 = this.isLaunching;
        float f8 = z2 ? 0.0f : 1.0f;
        float f9 = z2 ? 1.0f : 0.0f;
        float alphaStiffness = rTSpingParams.getAlphaStiffness();
        float alphaDampingRatio = rTSpingParams.getAlphaDampingRatio();
        OplusQuickLaunchRTAnimator$$ExternalSyntheticLambda1 oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda14 = new OplusQuickLaunchRTAnimator$$ExternalSyntheticLambda1(3);
        oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimator$default2 = createSpringAnimator$default(this, f8, f9, alphaStiffness, alphaDampingRatio, null, oplusQuickLaunchRTAnimator$$ExternalSyntheticLambda14, 80);
        startRtAnimator(cOUISpringAnimationCreateSpringAnimator, view);
        startRtAnimator(cOUISpringAnimationCreateSpringAnimator2, view);
        startRtAnimator(cOUISpringAnimationCreateSpringAnimator$default, view);
        if (rTSpingParams.getAlphaDelay() == 0) {
            startRtAnimator(cOUISpringAnimationCreateSpringAnimator$default2, view);
            return;
        }
        Handler main = Handler.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$alphaAnim = cOUISpringAnimationCreateSpringAnimator$default2;
        anonymousClass1.$view = view;
        VarHandle.storeStoreFence();
        main.postDelayed(anonymousClass1, rTSpingParams.getAlphaDelay());
    }

    public final void stopRtWindowAnimation(boolean z) {
        KgdLogUtil.i(TAG, "rtStop");
        this.rtWindowAnimStarted = false;
        Iterator<T> it = this.rtWindowAnimators.iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).cancel();
        }
        this.rtWindowAnimators.clear();
        Iterator<T> it2 = this.rtWindowSprings.iterator();
        while (it2.hasNext()) {
            ((COUISpringAnimation) it2.next()).cancel();
        }
        this.rtWindowSprings.clear();
        this.rtCenterXUpdated = false;
        this.rtCenterYUpdated = false;
        this.rtScaleUpdated = false;
        this.rtCenterXDone = false;
        this.rtCenterYDone = false;
        this.rtScaleDone = false;
        this.rtCenterXLogicalDone = false;
        this.rtCenterYLogicalDone = false;
        this.hasMoveUpAppSc = false;
        this.hasResetAppScBlur = false;
        this.resetDelayFrameCount = 1;
        if (z) {
            OplusMultiLayerBlurManager oplusMultiLayerBlurManager = OplusMultiLayerBlurManager.INSTANCE;
            KeyguardAffordanceHelper keyguardAffordanceHelper = this.keyguardAffordanceHelper;
            oplusMultiLayerBlurManager.applyBlur(true, keyguardAffordanceHelper != null ? keyguardAffordanceHelper.getQuickAffordanceMirrorSurfaceControl() : null, 0, Float.valueOf(1.0f), null);
        }
    }
}
