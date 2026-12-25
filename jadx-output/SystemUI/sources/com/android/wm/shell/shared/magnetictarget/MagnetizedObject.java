package com.android.wm.shell.shared.magnetictarget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class MagnetizedObject<T> {
    public static final Companion Companion = new Companion(null);
    private final PhysicsAnimator<T> animator;
    private final Context context;
    private PhysicsAnimator.SpringConfig flungIntoTargetSpringConfig;
    public MagnetListener magnetListener;
    private boolean movedBeyondSlop;
    private PhysicsAnimator.EndListener<T> physicsAnimatorEndListener;
    private PhysicsAnimator.UpdateListener<T> physicsAnimatorUpdateListener;
    private PhysicsAnimator.SpringConfig springConfig;
    private MagneticTarget targetObjectIsStuckTo;
    private int touchSlop;
    private final T underlyingObject;
    private final Vibrator vibrator;
    private final FloatPropertyCompat xProperty;
    private final FloatPropertyCompat yProperty;
    private final int[] objectLocationOnScreen = new int[2];
    private final ArrayList<MagneticTarget> associatedTargets = new ArrayList<>();
    private final VelocityTracker velocityTracker = VelocityTracker.obtain();
    private final VibrationAttributes vibrationAttributes = VibrationAttributes.createForUsage(18);
    private PointF touchDown = new PointF();
    private Function5 animateStuckToTarget = new MagnetizedObject$animateStuckToTarget$1(this);
    private boolean flingToTargetEnabled = true;
    private float flingToTargetWidthPercent = 3.0f;
    private float flingToTargetMinVelocity = 4000.0f;
    private float flingUnstuckFromTargetMinVelocity = 4000.0f;
    private float stickToTargetMaxXVelocity = 2000.0f;
    private boolean hapticsEnabled = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MagnetListener {
        void onReleasedInTarget(MagneticTarget magneticTarget, MagnetizedObject<?> magnetizedObject);

        void onStuckToTarget(MagneticTarget magneticTarget, MagnetizedObject<?> magnetizedObject);

        void onUnstuckFromTarget(MagneticTarget magneticTarget, MagnetizedObject<?> magnetizedObject, float f, float f2, boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class MagneticTarget {
        private int magneticFieldRadiusPx;
        private int screenVerticalOffset;
        private final View targetView;
        private final PointF centerOnScreen = new PointF();
        private final int[] tempLoc = new int[2];

        public MagneticTarget(View view, int i) {
            this.targetView = view;
            this.magneticFieldRadiusPx = i;
        }

        public final float centerOnDisplayX() {
            return this.centerOnScreen.x;
        }

        public final float centerOnDisplayY() {
            return this.centerOnScreen.y + this.screenVerticalOffset;
        }

        public final PointF getCenterOnScreen() {
            return this.centerOnScreen;
        }

        public final int getMagneticFieldRadiusPx() {
            return this.magneticFieldRadiusPx;
        }

        public final int getScreenVerticalOffset() {
            return this.screenVerticalOffset;
        }

        public final View getTargetView() {
            return this.targetView;
        }

        public final void setMagneticFieldRadiusPx(int i) {
            this.magneticFieldRadiusPx = i;
        }

        public final void setScreenVerticalOffset(int i) {
            this.screenVerticalOffset = i;
        }

        public final void updateLocationOnScreen() {
            this.targetView.post(new Runnable() { // from class: com.android.wm.shell.shared.magnetictarget.MagnetizedObject$MagneticTarget$updateLocationOnScreen$1
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0.getTargetView().getLocationOnScreen(this.this$0.tempLoc);
                    this.this$0.getCenterOnScreen().set(((this.this$0.getTargetView().getWidth() / 2.0f) + this.this$0.tempLoc[0]) - this.this$0.getTargetView().getTranslationX(), ((this.this$0.getTargetView().getHeight() / 2.0f) + this.this$0.tempLoc[1]) - this.this$0.getTargetView().getTranslationY());
                }
            });
        }
    }

    public MagnetizedObject(Context context, T t, FloatPropertyCompat floatPropertyCompat, FloatPropertyCompat floatPropertyCompat2) {
        this.context = context;
        this.underlyingObject = t;
        this.xProperty = floatPropertyCompat;
        this.yProperty = floatPropertyCompat2;
        this.animator = PhysicsAnimator.Companion.getInstance(t);
        this.vibrator = (Vibrator) context.getSystemService("vibrator");
        PhysicsAnimator.SpringConfig springConfig = new PhysicsAnimator.SpringConfig(1500.0f, 1.0f);
        this.springConfig = springConfig;
        this.flungIntoTargetSpringConfig = springConfig;
    }

    private final void addMovement(MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        this.velocityTracker.addMovement(motionEvent);
        motionEvent.offsetLocation(-rawX, -rawY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateStuckToTargetInternal(MagneticTarget magneticTarget, float f, float f2, boolean z, Function0 function0) {
        magneticTarget.updateLocationOnScreen();
        getLocationOnScreen(this.underlyingObject, this.objectLocationOnScreen);
        float width = (magneticTarget.getCenterOnScreen().x - (getWidth(this.underlyingObject) / 2.0f)) - this.objectLocationOnScreen[0];
        float height = (magneticTarget.getCenterOnScreen().y - (getHeight(this.underlyingObject) / 2.0f)) - this.objectLocationOnScreen[1];
        PhysicsAnimator.SpringConfig springConfig = z ? this.flungIntoTargetSpringConfig : this.springConfig;
        cancelAnimations$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared();
        PhysicsAnimator<T> physicsAnimator = this.animator;
        FloatPropertyCompat floatPropertyCompat = this.xProperty;
        PhysicsAnimator<T> physicsAnimatorSpring = physicsAnimator.spring(floatPropertyCompat, floatPropertyCompat.getValue(this.underlyingObject) + width, f, springConfig);
        FloatPropertyCompat floatPropertyCompat2 = this.yProperty;
        physicsAnimatorSpring.spring(floatPropertyCompat2, floatPropertyCompat2.getValue(this.underlyingObject) + height, f2, springConfig);
        PhysicsAnimator.UpdateListener<T> updateListener = this.physicsAnimatorUpdateListener;
        if (updateListener != null) {
            PhysicsAnimator<T> physicsAnimator2 = this.animator;
            updateListener.getClass();
            physicsAnimator2.addUpdateListener(updateListener);
        }
        PhysicsAnimator.EndListener<T> endListener = this.physicsAnimatorEndListener;
        if (endListener != null) {
            PhysicsAnimator<T> physicsAnimator3 = this.animator;
            endListener.getClass();
            physicsAnimator3.addEndListener(endListener);
        }
        if (function0 != null) {
            this.animator.withEndActions(function0);
        }
        this.animator.start();
    }

    public static /* synthetic */ void animateStuckToTargetInternal$default(MagnetizedObject magnetizedObject, MagneticTarget magneticTarget, float f, float f2, boolean z, Function0 function0, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: animateStuckToTargetInternal");
            return;
        }
        if ((i & 16) != 0) {
            function0 = null;
        }
        magnetizedObject.animateStuckToTargetInternal(magneticTarget, f, f2, z, function0);
    }

    private final boolean isForcefulFlingTowardsTarget(MagneticTarget magneticTarget, float f, float f2, float f3, float f4) {
        if (!this.flingToTargetEnabled) {
            return false;
        }
        float fCenterOnDisplayY = magneticTarget.centerOnDisplayY();
        float f5 = this.flingToTargetMinVelocity;
        if (f2 >= fCenterOnDisplayY ? f4 < (-f5) : f4 > f5) {
            if (f3 != 0.0f) {
                float f6 = f4 / f3;
                f = (magneticTarget.centerOnDisplayY() - (f2 - (f * f6))) / f6;
            }
            float width = (magneticTarget.getTargetView().getWidth() * this.flingToTargetWidthPercent) / 2.0f;
            if (f > magneticTarget.centerOnDisplayX() - width && f < magneticTarget.centerOnDisplayX() + width) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Incorrect types in method signature: <T:Landroid/view/View;>(TT;)Lcom/android/wm/shell/shared/magnetictarget/MagnetizedObject<TT;>; */
    public static final MagnetizedObject magnetizeView(View view) {
        return Companion.magnetizeView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit maybeConsumeMotionEvent$lambda$3(MagnetizedObject magnetizedObject, MagneticTarget magneticTarget) {
        magnetizedObject.getMagnetListener().onReleasedInTarget(magneticTarget, magnetizedObject);
        magnetizedObject.targetObjectIsStuckTo = null;
        magnetizedObject.vibrateIfEnabled(5);
        return Unit.INSTANCE;
    }

    @SuppressLint({"MissingPermission"})
    private final void vibrateIfEnabled(int i) {
        if (this.hapticsEnabled) {
            this.vibrator.vibrate(VibrationEffect.createPredefined(i), this.vibrationAttributes);
        }
    }

    public final void addTarget(MagneticTarget magneticTarget) {
        this.associatedTargets.add(magneticTarget);
        magneticTarget.updateLocationOnScreen();
    }

    public final void cancelAnimations$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
        this.animator.cancel(this.xProperty, this.yProperty);
    }

    public final void clearAllTargets() {
        this.associatedTargets.clear();
    }

    public final Function5 getAnimateStuckToTarget() {
        return this.animateStuckToTarget;
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean getFlingToTargetEnabled() {
        return this.flingToTargetEnabled;
    }

    public final float getFlingToTargetMinVelocity() {
        return this.flingToTargetMinVelocity;
    }

    public final float getFlingToTargetWidthPercent() {
        return this.flingToTargetWidthPercent;
    }

    public final float getFlingUnstuckFromTargetMinVelocity() {
        return this.flingUnstuckFromTargetMinVelocity;
    }

    public final PhysicsAnimator.SpringConfig getFlungIntoTargetSpringConfig() {
        return this.flungIntoTargetSpringConfig;
    }

    public final boolean getHapticsEnabled() {
        return this.hapticsEnabled;
    }

    public abstract float getHeight(T t);

    public abstract void getLocationOnScreen(T t, int[] iArr);

    public final MagnetListener getMagnetListener() {
        MagnetListener magnetListener = this.magnetListener;
        if (magnetListener != null) {
            return magnetListener;
        }
        return null;
    }

    public final boolean getObjectStuckToTarget() {
        return this.targetObjectIsStuckTo != null;
    }

    public final PhysicsAnimator.EndListener<T> getPhysicsAnimatorEndListener() {
        return this.physicsAnimatorEndListener;
    }

    public final PhysicsAnimator.UpdateListener<T> getPhysicsAnimatorUpdateListener() {
        return this.physicsAnimatorUpdateListener;
    }

    public final PhysicsAnimator.SpringConfig getSpringConfig() {
        return this.springConfig;
    }

    public final float getStickToTargetMaxXVelocity() {
        return this.stickToTargetMaxXVelocity;
    }

    public final T getUnderlyingObject() {
        return this.underlyingObject;
    }

    public abstract float getWidth(T t);

    public final FloatPropertyCompat getXProperty() {
        return this.xProperty;
    }

    public final FloatPropertyCompat getYProperty() {
        return this.yProperty;
    }

    public final boolean maybeConsumeMotionEvent(MotionEvent motionEvent) {
        MagneticTarget magneticTarget;
        int i;
        MagnetizedObject<T> magnetizedObject = this;
        if (magnetizedObject.associatedTargets.size() == 0) {
            return false;
        }
        MagneticTarget magneticTarget2 = null;
        if (motionEvent.getAction() == 0) {
            magnetizedObject.updateTargetViews$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared();
            magnetizedObject.velocityTracker.clear();
            magnetizedObject.targetObjectIsStuckTo = null;
            magnetizedObject.touchDown.set(motionEvent.getRawX(), motionEvent.getRawY());
            magnetizedObject.movedBeyondSlop = false;
        }
        addMovement(motionEvent);
        if (!magnetizedObject.movedBeyondSlop) {
            if (((float) Math.hypot(motionEvent.getRawX() - magnetizedObject.touchDown.x, motionEvent.getRawY() - magnetizedObject.touchDown.y)) <= magnetizedObject.touchSlop) {
                return false;
            }
            magnetizedObject.movedBeyondSlop = true;
        }
        ArrayList<MagneticTarget> arrayList = magnetizedObject.associatedTargets;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                magneticTarget = null;
                break;
            }
            magneticTarget = arrayList.get(i2);
            i2++;
            MagneticTarget magneticTarget3 = magneticTarget;
            if (((float) Math.hypot(motionEvent.getRawX() - magneticTarget3.centerOnDisplayX(), motionEvent.getRawY() - magneticTarget3.centerOnDisplayY())) < magneticTarget3.getMagneticFieldRadiusPx()) {
                break;
            }
        }
        MagneticTarget magneticTarget4 = magneticTarget;
        boolean z = (magnetizedObject.getObjectStuckToTarget() || magneticTarget4 == null) ? false : true;
        boolean z2 = (!magnetizedObject.getObjectStuckToTarget() || magneticTarget4 == null || Intrinsics.areEqual(magnetizedObject.targetObjectIsStuckTo, magneticTarget4)) ? false : true;
        if (z || z2) {
            magnetizedObject.velocityTracker.computeCurrentVelocity(1000);
            float xVelocity = magnetizedObject.velocityTracker.getXVelocity();
            float yVelocity = magnetizedObject.velocityTracker.getYVelocity();
            if (z && Math.abs(xVelocity) > magnetizedObject.stickToTargetMaxXVelocity) {
                return false;
            }
            magnetizedObject.targetObjectIsStuckTo = magneticTarget4;
            magnetizedObject.cancelAnimations$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared();
            MagnetListener magnetListener = magnetizedObject.getMagnetListener();
            magneticTarget4.getClass();
            magnetListener.onStuckToTarget(magneticTarget4, magnetizedObject);
            i = 1000;
            magnetizedObject.animateStuckToTarget.invoke(magneticTarget4, Float.valueOf(xVelocity), Float.valueOf(yVelocity), Boolean.FALSE, null);
            magnetizedObject.vibrateIfEnabled(5);
        } else {
            if (magneticTarget4 == null && magnetizedObject.getObjectStuckToTarget()) {
                magnetizedObject.velocityTracker.computeCurrentVelocity(1000);
                magnetizedObject.cancelAnimations$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared();
                MagnetListener magnetListener2 = magnetizedObject.getMagnetListener();
                MagneticTarget magneticTarget5 = magnetizedObject.targetObjectIsStuckTo;
                magneticTarget5.getClass();
                magnetListener2.onUnstuckFromTarget(magneticTarget5, magnetizedObject, magnetizedObject.velocityTracker.getXVelocity(), magnetizedObject.velocityTracker.getYVelocity(), false);
                magnetizedObject.targetObjectIsStuckTo = null;
                magnetizedObject.vibrateIfEnabled(2);
            }
            i = 1000;
        }
        if (motionEvent.getAction() != 1) {
            return magnetizedObject.getObjectStuckToTarget();
        }
        magnetizedObject.velocityTracker.computeCurrentVelocity(i);
        float xVelocity2 = magnetizedObject.velocityTracker.getXVelocity();
        float yVelocity2 = magnetizedObject.velocityTracker.getYVelocity();
        magnetizedObject.cancelAnimations$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared();
        if (magnetizedObject.getObjectStuckToTarget()) {
            if ((-yVelocity2) > magnetizedObject.flingUnstuckFromTargetMinVelocity) {
                MagnetListener magnetListener3 = magnetizedObject.getMagnetListener();
                MagneticTarget magneticTarget6 = magnetizedObject.targetObjectIsStuckTo;
                magneticTarget6.getClass();
                magnetListener3.onUnstuckFromTarget(magneticTarget6, magnetizedObject, xVelocity2, yVelocity2, true);
            } else {
                MagnetListener magnetListener4 = magnetizedObject.getMagnetListener();
                MagneticTarget magneticTarget7 = magnetizedObject.targetObjectIsStuckTo;
                magneticTarget7.getClass();
                magnetListener4.onReleasedInTarget(magneticTarget7, magnetizedObject);
                magnetizedObject.vibrateIfEnabled(5);
            }
            magnetizedObject.targetObjectIsStuckTo = null;
            return true;
        }
        ArrayList<MagneticTarget> arrayList2 = magnetizedObject.associatedTargets;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                break;
            }
            MagneticTarget magneticTarget8 = arrayList2.get(i3);
            int i4 = i3 + 1;
            float f = yVelocity2;
            float f2 = xVelocity2;
            boolean zIsForcefulFlingTowardsTarget = isForcefulFlingTowardsTarget(magneticTarget8, motionEvent.getRawX(), motionEvent.getRawY(), f2, f);
            magnetizedObject = this;
            xVelocity2 = f2;
            yVelocity2 = f;
            if (zIsForcefulFlingTowardsTarget) {
                magneticTarget2 = magneticTarget8;
                break;
            }
            i3 = i4;
        }
        MagneticTarget magneticTarget9 = magneticTarget2;
        if (magneticTarget9 == null) {
            return false;
        }
        magnetizedObject.getMagnetListener().onStuckToTarget(magneticTarget9, magnetizedObject);
        magnetizedObject.targetObjectIsStuckTo = magneticTarget9;
        Function5 function5 = magnetizedObject.animateStuckToTarget;
        Float fValueOf = Float.valueOf(xVelocity2);
        Float fValueOf2 = Float.valueOf(yVelocity2);
        Boolean bool = Boolean.TRUE;
        MagnetizedObject$$ExternalSyntheticLambda0 magnetizedObject$$ExternalSyntheticLambda0 = new MagnetizedObject$$ExternalSyntheticLambda0();
        magnetizedObject$$ExternalSyntheticLambda0.f$0 = magnetizedObject;
        magnetizedObject$$ExternalSyntheticLambda0.f$1 = magneticTarget9;
        VarHandle.storeStoreFence();
        function5.invoke(magneticTarget9, fValueOf, fValueOf2, bool, magnetizedObject$$ExternalSyntheticLambda0);
        return true;
    }

    public final void removeTarget(MagneticTarget magneticTarget) {
        this.associatedTargets.remove(magneticTarget);
    }

    public final void setAnimateStuckToTarget(Function5 function5) {
        this.animateStuckToTarget = function5;
    }

    public final void setFlingToTargetEnabled(boolean z) {
        this.flingToTargetEnabled = z;
    }

    public final void setFlingToTargetMinVelocity(float f) {
        this.flingToTargetMinVelocity = f;
    }

    public final void setFlingToTargetWidthPercent(float f) {
        this.flingToTargetWidthPercent = f;
    }

    public final void setFlingUnstuckFromTargetMinVelocity(float f) {
        this.flingUnstuckFromTargetMinVelocity = f;
    }

    public final void setFlungIntoTargetSpringConfig(PhysicsAnimator.SpringConfig springConfig) {
        this.flungIntoTargetSpringConfig = springConfig;
    }

    public final void setHapticsEnabled(boolean z) {
        this.hapticsEnabled = z;
    }

    public final void setMagnetListener(MagnetListener magnetListener) {
        this.magnetListener = magnetListener;
    }

    public final void setPhysicsAnimatorEndListener(PhysicsAnimator.EndListener<T> endListener) {
        this.physicsAnimatorEndListener = endListener;
    }

    public final void setPhysicsAnimatorUpdateListener(PhysicsAnimator.UpdateListener<T> updateListener) {
        this.physicsAnimatorUpdateListener = updateListener;
    }

    public final void setSpringConfig(PhysicsAnimator.SpringConfig springConfig) {
        this.springConfig = springConfig;
    }

    public final void setStickToTargetMaxXVelocity(float f) {
        this.stickToTargetMaxXVelocity = f;
    }

    public final void updateTargetViews$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
        ArrayList<MagneticTarget> arrayList = this.associatedTargets;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            MagneticTarget magneticTarget = arrayList.get(i);
            i++;
            magneticTarget.updateLocationOnScreen();
        }
        if (this.associatedTargets.size() > 0) {
            this.touchSlop = ViewConfiguration.get(this.associatedTargets.get(0).getTargetView().getContext()).getScaledTouchSlop();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Incorrect types in method signature: <T:Landroid/view/View;>(TT;)Lcom/android/wm/shell/shared/magnetictarget/MagnetizedObject<TT;>; */
        public final MagnetizedObject magnetizeView(final View view) {
            final Context context = view.getContext();
            final DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_X;
            final DynamicAnimation.AnonymousClass1 anonymousClass12 = DynamicAnimation.TRANSLATION_Y;
            return new MagnetizedObject<View>(view, context, anonymousClass1, anonymousClass12) { // from class: com.android.wm.shell.shared.magnetictarget.MagnetizedObject$Companion$magnetizeView$1
                {
                    context.getClass();
                    anonymousClass1.getClass();
                    anonymousClass12.getClass();
                }

                @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
                public void getLocationOnScreen(View view2, int[] iArr) {
                    view2.getLocationOnScreen(iArr);
                }

                @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
                public float getHeight(View view2) {
                    return view2.getHeight();
                }

                @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
                public float getWidth(View view2) {
                    return view2.getWidth();
                }
            };
        }

        private Companion() {
        }
    }

    public final MagneticTarget addTarget(View view, int i) {
        MagneticTarget magneticTarget = new MagneticTarget(view, i);
        addTarget(magneticTarget);
        return magneticTarget;
    }
}
