package com.coui.appcompat.passworddial.key;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.rt.RtViewWrites;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.COUIViewTouchAnimator;
import com.coui.appcompat.animation.touchanimation.TouchMotionParamConfig;
import com.coui.appcompat.animation.touchanimation.param.DragDirection;
import com.coui.appcompat.passworddial.gesture.PasswordDialGestureLog;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialKeyTouchDeformHelper {
    public static final Companion Companion = new Companion();
    public float downLocalX;
    public float downLocalY;
    public long downUptimeMs;
    public boolean dragTranslationZActive;
    public boolean fullDragActive;
    public float gestureBaseTranslationX;
    public float gestureBaseTranslationY;
    private final View host;
    public float lastCollectorTranslateX;
    public float lastCollectorTranslateY;
    private Function2 onPressScaleChanged;
    private Function0 onPressScaleSettled;
    private Function0 onTouchMotionLayoutReleased;
    private final Runnable pendingSizeChangeRunnable;
    public boolean pointerDown;
    public long pressScaleLogUptimeMs;
    public boolean pressScaleOnly;
    public boolean pressScaleSettledDispatched;
    public boolean released;
    private final COUIViewTouchAnimator touchAnimator;
    private Function0 touchScaleSettledCallback;
    public final float touchSlop;
    public boolean touchDeformEnabled = true;
    public float lastCollectorScaleX = 1.0f;
    public float lastCollectorScaleY = 1.0f;
    public float pressScaleLogSx = Float.NaN;
    public float pressScaleLogSy = Float.NaN;
    public float pressScaleLogPivotX = Float.NaN;
    public float pressScaleLogPivotY = Float.NaN;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public static void $r8$lambda$GaIyeCcTxVjH07CnqtVxpOX3UmE(PasswordDialKeyTouchDeformHelper passwordDialKeyTouchDeformHelper) {
        if (!passwordDialKeyTouchDeformHelper.released && passwordDialKeyTouchDeformHelper.host.getWidth() > 0 && passwordDialKeyTouchDeformHelper.host.getHeight() > 0) {
            passwordDialKeyTouchDeformHelper.touchAnimator.onSizeChange(passwordDialKeyTouchDeformHelper.host.getWidth(), passwordDialKeyTouchDeformHelper.host.getHeight());
        }
    }

    /* renamed from: $r8$lambda$HDTh5M5BlMRacBij-jXlVsMFjJE, reason: not valid java name */
    public static void m8912$r8$lambda$HDTh5M5BlMRacBijjXlVsMFjJE(PasswordDialKeyTouchDeformHelper passwordDialKeyTouchDeformHelper, COUIIComposeMotionUnit.ContributeSink contributeSink) {
        contributeSink.getClass();
        float pivotX = passwordDialKeyTouchDeformHelper.host.getPivotX();
        float pivotY = passwordDialKeyTouchDeformHelper.host.getPivotY();
        passwordDialKeyTouchDeformHelper.ensureViewPivotCenter();
        COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
        passwordDialKeyTouchDeformHelper.lastCollectorTranslateX = touchMotionCollector.getTranslateX();
        passwordDialKeyTouchDeformHelper.lastCollectorTranslateY = touchMotionCollector.getTranslateY();
        float scaleX = touchMotionCollector.getScaleX();
        float scaleY = touchMotionCollector.getScaleY();
        passwordDialKeyTouchDeformHelper.lastCollectorScaleX = scaleX;
        passwordDialKeyTouchDeformHelper.lastCollectorScaleY = scaleY;
        float scaleX2 = passwordDialKeyTouchDeformHelper.host.getScaleX();
        float scaleY2 = passwordDialKeyTouchDeformHelper.host.getScaleY();
        passwordDialKeyTouchDeformHelper.touchAnimator.getClass();
        RtViewWrites.setScaleXY(passwordDialKeyTouchDeformHelper.host, scaleX, scaleY, false);
        if (passwordDialKeyTouchDeformHelper.isTouchMotionAffectingLayout()) {
            RtViewWrites.setTranslationXY(passwordDialKeyTouchDeformHelper.host, passwordDialKeyTouchDeformHelper.gestureBaseTranslationX + passwordDialKeyTouchDeformHelper.lastCollectorTranslateX, passwordDialKeyTouchDeformHelper.gestureBaseTranslationY + passwordDialKeyTouchDeformHelper.lastCollectorTranslateY, false);
        }
        Function2 function2 = passwordDialKeyTouchDeformHelper.onPressScaleChanged;
        if (function2 != null) {
            function2.invoke(Float.valueOf(scaleX), Float.valueOf(scaleY));
        }
        if (!passwordDialKeyTouchDeformHelper.pointerDown) {
            passwordDialKeyTouchDeformHelper.dispatchTouchMotionLayoutReleasedIfReady();
        }
        float scaleX3 = passwordDialKeyTouchDeformHelper.host.getScaleX();
        float scaleY3 = passwordDialKeyTouchDeformHelper.host.getScaleY();
        float pivotX2 = passwordDialKeyTouchDeformHelper.host.getPivotX();
        float pivotY2 = passwordDialKeyTouchDeformHelper.host.getPivotY();
        float translateX = touchMotionCollector.getTranslateX();
        float translateY = touchMotionCollector.getTranslateY();
        PasswordDialGestureLog passwordDialGestureLog = PasswordDialGestureLog.INSTANCE;
        passwordDialGestureLog.getClass();
        if (PasswordDialGestureLog.isDebugEnabled()) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            boolean z = Float.isNaN(passwordDialKeyTouchDeformHelper.pressScaleLogSx) || Math.abs(scaleX - passwordDialKeyTouchDeformHelper.pressScaleLogSx) > 0.02f || Math.abs(scaleY - passwordDialKeyTouchDeformHelper.pressScaleLogSy) > 0.02f;
            boolean z2 = Math.abs(pivotX2 - passwordDialKeyTouchDeformHelper.pressScaleLogPivotX) > 0.5f || Math.abs(pivotY2 - passwordDialKeyTouchDeformHelper.pressScaleLogPivotY) > 0.5f || Math.abs(pivotX2 - pivotX) > 0.5f || Math.abs(pivotY2 - pivotY) > 0.5f;
            boolean z3 = Math.abs(scaleX2 - scaleX) > 0.02f || Math.abs(scaleX3 - scaleX) > 0.02f || Math.abs(scaleY3 - scaleY) > 0.02f;
            boolean z4 = z2;
            boolean z5 = jUptimeMillis - passwordDialKeyTouchDeformHelper.pressScaleLogUptimeMs >= 32;
            if (z || z4 || z3 || z5) {
                passwordDialKeyTouchDeformHelper.pressScaleLogUptimeMs = jUptimeMillis;
                passwordDialKeyTouchDeformHelper.pressScaleLogSx = scaleX;
                passwordDialKeyTouchDeformHelper.pressScaleLogSy = scaleY;
                passwordDialKeyTouchDeformHelper.pressScaleLogPivotX = pivotX2;
                passwordDialKeyTouchDeformHelper.pressScaleLogPivotY = pivotY2;
                StringBuilder sb = new StringBuilder();
                if (z) {
                    sb.append("SCALE_JUMP ");
                }
                if (z4) {
                    sb.append("PIVOT_JUMP ");
                }
                if (z3) {
                    sb.append("DUAL_WRITE ");
                }
                passwordDialGestureLog.pressScale("apply id=" + passwordDialKeyTouchDeformHelper.host.getId() + ' ' + StringsKt__StringsKt.trim(sb.toString()).toString() + " coll=(" + scaleX + ',' + scaleY + ") hostBefore=(" + scaleX2 + ',' + scaleY2 + ") hostAfter=(" + scaleX3 + ',' + scaleY3 + ") pivotBefore=(" + pivotX + ',' + pivotY + ") pivotAfter=(" + pivotX2 + ',' + pivotY2 + ") rt=false ptr=" + passwordDialKeyTouchDeformHelper.pointerDown + " full=" + passwordDialKeyTouchDeformHelper.fullDragActive + " txTy=(" + translateX + ',' + translateY + ')');
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void $r8$lambda$MwRYeoQ8pyvYmdx1jCdQ5Ch5OLQ(com.coui.appcompat.passworddial.key.PasswordDialKeyTouchDeformHelper r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.passworddial.key.PasswordDialKeyTouchDeformHelper.$r8$lambda$MwRYeoQ8pyvYmdx1jCdQ5Ch5OLQ(com.coui.appcompat.passworddial.key.PasswordDialKeyTouchDeformHelper, android.view.MotionEvent):void");
    }

    public PasswordDialKeyTouchDeformHelper(View view) {
        this.host = view;
        this.touchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        COUIViewTouchAnimator cOUIViewTouchAnimator = new COUIViewTouchAnimator(view.getContext(), view);
        cOUIViewTouchAnimator.setTranslationCollectorOnly(true);
        cOUIViewTouchAnimator.setUseEnlargePressSpring(true);
        cOUIViewTouchAnimator.setPressScaleEnable(true);
        PasswordDialKeyTouchDeformHelper$$ExternalSyntheticLambda1 passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda1 = new PasswordDialKeyTouchDeformHelper$$ExternalSyntheticLambda1();
        passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        cOUIViewTouchAnimator.addOnAnimationUpdateCallback(passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda1);
        PasswordDialKeyTouchDeformHelper$$ExternalSyntheticLambda2 passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda2 = new PasswordDialKeyTouchDeformHelper$$ExternalSyntheticLambda2();
        passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        cOUIViewTouchAnimator.mAnimationEndListener = passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda2;
        this.touchAnimator = cOUIViewTouchAnimator;
        PasswordDialKeyTouchDeformHelper$$ExternalSyntheticLambda3 passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda3 = new PasswordDialKeyTouchDeformHelper$$ExternalSyntheticLambda3();
        passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        view.setOnTouchListener(passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda3);
        PasswordDialKeyTouchDeformHelper$$ExternalSyntheticLambda0 passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda0 = new PasswordDialKeyTouchDeformHelper$$ExternalSyntheticLambda0(2);
        passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.pendingSizeChangeRunnable = passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda0;
    }

    public final void cancelTouchScaleSettledWait() {
        this.touchScaleSettledCallback = null;
    }

    public final void captureGestureBaseStrippingCollector() {
        this.gestureBaseTranslationX = this.host.getTranslationX() - this.lastCollectorTranslateX;
        this.gestureBaseTranslationY = this.host.getTranslationY() - this.lastCollectorTranslateY;
    }

    public final void clearDragTranslationZ() {
        if (this.dragTranslationZActive) {
            this.host.setTranslationZ(0.0f);
            this.dragTranslationZActive = false;
        }
    }

    public final TouchMotionParamConfig createFullDragConfig() {
        return new TouchMotionParamConfig().setAnimationParamsType(COUITouchMotionAnimator.AnimationParamsType.MIN).setDragDirection(DragDirection.XY).setPivotX(this.host.getWidth() > 0 ? this.host.getWidth() * 0.5f : this.downLocalX).setPivotY(this.host.getHeight() > 0 ? this.host.getHeight() * 0.5f : this.downLocalY);
    }

    public final TouchMotionParamConfig createGatedDragConfig() {
        return new TouchMotionParamConfig().setAnimationParamsType(COUITouchMotionAnimator.AnimationParamsType.MIN).setDragDirection(DragDirection.XY).setPivotX(this.host.getWidth() > 0 ? this.host.getWidth() * 0.5f : this.downLocalX).setPivotY(this.host.getHeight() > 0 ? this.host.getHeight() * 0.5f : this.downLocalY).setDeadZone(this.touchSlop);
    }

    public final void dispatchTouchMotionLayoutReleasedIfReady() {
        Function0 function0;
        if (isTouchMotionAffectingLayout() || (function0 = this.onTouchMotionLayoutReleased) == null) {
            return;
        }
        function0.invoke();
    }

    public final void dispatchTouchScaleSettledIfReady() {
        Function0 function0 = this.touchScaleSettledCallback;
        if (function0 != null && isTouchScaleAtRest()) {
            this.touchScaleSettledCallback = null;
            View view = this.host;
            PasswordDialKeyTouchDeformHelper$$ExternalSyntheticLambda0 passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda0 = new PasswordDialKeyTouchDeformHelper$$ExternalSyntheticLambda0(1);
            passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda0.f$0 = function0;
            VarHandle.storeStoreFence();
            view.post(passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda0);
        }
        if (this.pointerDown || this.pressScaleSettledDispatched) {
            return;
        }
        markPressScaleSettled();
    }

    public final void ensureViewPivotCenter() {
        PasswordDialKeyPivot.INSTANCE.applyCenterPivot(this.host);
    }

    public final void forceReleaseForHide() {
        this.fullDragActive = false;
        this.pointerDown = false;
        clearDragTranslationZ();
        ensureViewPivotCenter();
        this.touchAnimator.reset(true);
    }

    public final Function2 getOnPressScaleChanged() {
        return this.onPressScaleChanged;
    }

    public final Function0 getOnPressScaleSettled() {
        return this.onPressScaleSettled;
    }

    public final Function0 getOnTouchMotionLayoutReleased() {
        return this.onTouchMotionLayoutReleased;
    }

    public final boolean hasActivePressScale() {
        return Math.abs(this.lastCollectorScaleX - 1.0f) > 0.02f || Math.abs(this.lastCollectorScaleY - 1.0f) > 0.02f;
    }

    public final boolean isTouchMotionAffectingLayout() {
        return this.pointerDown || Math.abs(this.lastCollectorTranslateX) > 0.5f || Math.abs(this.lastCollectorTranslateY) > 0.5f || hasActivePressScale();
    }

    public final boolean isTouchScaleAtRest() {
        return !this.pointerDown && Math.abs(this.lastCollectorScaleX - 1.0f) <= 0.02f && Math.abs(this.lastCollectorScaleY - 1.0f) <= 0.02f;
    }

    public final void logPressScaleEvent(String str, float f, float f2, float f3, float f4, String str2) {
        PasswordDialGestureLog passwordDialGestureLog = PasswordDialGestureLog.INSTANCE;
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("touch|", str, " id=");
        sbM.append(this.host.getId());
        sbM.append(" coll=(");
        sbM.append(f);
        sbM.append(',');
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f2, ") hostBefore=", f3, " hostAfter=");
        sbM.append(f4);
        sbM.append(" rt=false pivot=(");
        sbM.append(this.host.getPivotX());
        sbM.append(',');
        sbM.append(this.host.getPivotY());
        sbM.append(") ptr=");
        sbM.append(this.pointerDown);
        sbM.append(" full=");
        sbM.append(this.fullDragActive);
        sbM.append(' ');
        sbM.append(str2);
        passwordDialGestureLog.pressScale(sbM.toString());
    }

    public final void markPressScaleSettled() {
        if (this.pressScaleSettledDispatched) {
            return;
        }
        this.pressScaleSettledDispatched = true;
        this.lastCollectorScaleX = 1.0f;
        this.lastCollectorScaleY = 1.0f;
        Function0 function0 = this.onPressScaleSettled;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void onAttachedToWindow() {
        this.host.removeCallbacks(this.pendingSizeChangeRunnable);
        this.host.post(this.pendingSizeChangeRunnable);
    }

    public final void onChainTranslationChanged(float f) {
        if (isTouchMotionAffectingLayout()) {
            this.gestureBaseTranslationY = f;
            this.touchAnimator.getClass();
            RtViewWrites.setTranslationXY(this.host, this.gestureBaseTranslationX + this.lastCollectorTranslateX, this.gestureBaseTranslationY + this.lastCollectorTranslateY, false);
        }
    }

    public final void onChainTranslationXChanged(float f) {
        if (isTouchMotionAffectingLayout()) {
            this.gestureBaseTranslationX = f;
            this.touchAnimator.getClass();
            RtViewWrites.setTranslationXY(this.host, this.gestureBaseTranslationX + this.lastCollectorTranslateX, this.gestureBaseTranslationY + this.lastCollectorTranslateY, false);
        }
    }

    public final void onSizeChanged(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        ensureViewPivotCenter();
        this.touchAnimator.onSizeChange(i, i2);
        if (this.pointerDown) {
            PasswordDialGestureLog.INSTANCE.pressScale("sizeChange id=" + this.host.getId() + " w=" + i + " h=" + i2 + " ptr=" + this.pointerDown + " full=" + this.fullDragActive);
            this.touchAnimator.config(this.fullDragActive ? createFullDragConfig() : createGatedDragConfig());
        }
    }

    public final void release() {
        this.released = true;
        this.host.removeCallbacks(this.pendingSizeChangeRunnable);
        this.pointerDown = false;
        this.fullDragActive = false;
        clearDragTranslationZ();
        this.host.setOnTouchListener(null);
        this.touchAnimator.dispose();
        snapToGestureBase();
    }

    public final void releaseForPanelGestureTakeover() {
        this.fullDragActive = false;
        this.pointerDown = false;
        clearDragTranslationZ();
        this.touchAnimator.reset(false);
        ensureViewPivotCenter();
        this.host.setScaleX(1.0f);
        this.host.setScaleY(1.0f);
        this.lastCollectorScaleX = 1.0f;
        this.lastCollectorScaleY = 1.0f;
        markPressScaleSettled();
        captureGestureBaseStrippingCollector();
    }

    public final void runAfterTouchScaleSettled(Function0 function0) {
        this.touchScaleSettledCallback = null;
        if (!isTouchScaleAtRest()) {
            this.touchScaleSettledCallback = function0;
            return;
        }
        View view = this.host;
        PasswordDialKeyTouchDeformHelper$$ExternalSyntheticLambda0 passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda0 = new PasswordDialKeyTouchDeformHelper$$ExternalSyntheticLambda0(0);
        passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda0.f$0 = function0;
        VarHandle.storeStoreFence();
        view.post(passwordDialKeyTouchDeformHelper$$ExternalSyntheticLambda0);
    }

    public final void setOnPressScaleChanged(Function2 function2) {
        this.onPressScaleChanged = function2;
    }

    public final void setOnPressScaleSettled(Function0 function0) {
        this.onPressScaleSettled = function0;
    }

    public final void setOnTouchMotionLayoutReleased(Function0 function0) {
        this.onTouchMotionLayoutReleased = function0;
    }

    public final void setPressScaleOnly(boolean z) {
        if (this.pressScaleOnly == z) {
            return;
        }
        this.pressScaleOnly = z;
        if (z) {
            this.fullDragActive = false;
            clearDragTranslationZ();
        }
        this.touchAnimator.setPressScaleEnable(true);
        this.touchAnimator.setDeformationEnable(!this.pressScaleOnly);
        this.touchAnimator.setRubberEnable(!this.pressScaleOnly);
    }

    public final void setTouchDeformEnabled(boolean z) {
        if (this.touchDeformEnabled == z) {
            return;
        }
        this.touchDeformEnabled = z;
        if (z) {
            return;
        }
        this.touchScaleSettledCallback = null;
        this.pointerDown = false;
        this.fullDragActive = false;
        clearDragTranslationZ();
        this.touchAnimator.reset(false);
        snapToGestureBase();
        markPressScaleSettled();
    }

    public final void snapToGestureBase() {
        ensureViewPivotCenter();
        this.host.setScaleX(1.0f);
        this.host.setScaleY(1.0f);
        this.lastCollectorTranslateX = 0.0f;
        this.lastCollectorTranslateY = 0.0f;
        this.lastCollectorScaleX = 1.0f;
        this.lastCollectorScaleY = 1.0f;
        this.host.setTranslationX(this.gestureBaseTranslationX);
        this.host.setTranslationY(this.gestureBaseTranslationY);
        clearDragTranslationZ();
    }
}
