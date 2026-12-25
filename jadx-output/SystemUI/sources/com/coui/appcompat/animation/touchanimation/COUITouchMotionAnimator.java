package com.coui.appcompat.animation.touchanimation;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.TouchAnimatorParamProvider;
import com.coui.appcompat.animation.touchanimation.param.DragDirection;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class COUITouchMotionAnimator extends COUIComposeMotionAnimator {
    public static final boolean DEBUG = Log.isLoggable("TouchMotionAnimator", 3);
    public final TouchMotionCollector mCollector;
    public Context mCtx;
    public boolean mDeformationCollectorOnly;
    public float mEnlargeScale;
    public MotionEvent mGestureDownEvent;
    public boolean mIsDisabled;
    public MotionEvent mLatestTouchEvent;
    public TouchAnimatorParamProvider.OlivelinkDefault mParamProvider;
    public boolean mReleased;
    public boolean mRubberCollectorOnly;
    public View mTarget;
    public boolean mTouchGestureActive;
    public TouchMotionParamConfig mTouchMotionParamConfig;
    public boolean mUseEnlargePressSpring;
    public final COUIVelocityTrackerHelper mVelocityHelper;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationParamsType {
        public static final /* synthetic */ AnimationParamsType[] $VALUES;
        public static final AnimationParamsType MAX;
        public static final AnimationParamsType MIN;
        public static final AnimationParamsType SLIDE;

        static {
            AnimationParamsType animationParamsType = new AnimationParamsType("MIN", 0);
            MIN = animationParamsType;
            AnimationParamsType animationParamsType2 = new AnimationParamsType("MID", 1);
            AnimationParamsType animationParamsType3 = new AnimationParamsType("MAX", 2);
            MAX = animationParamsType3;
            AnimationParamsType animationParamsType4 = new AnimationParamsType("SLIDE", 3);
            SLIDE = animationParamsType4;
            $VALUES = new AnimationParamsType[]{animationParamsType, animationParamsType2, animationParamsType3, animationParamsType4};
        }

        public static AnimationParamsType valueOf(String str) {
            return (AnimationParamsType) Enum.valueOf(AnimationParamsType.class, str);
        }

        public static AnimationParamsType[] values() {
            return (AnimationParamsType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class DeformAnchor {
        public static final /* synthetic */ DeformAnchor[] $VALUES;
        public static final DeformAnchor BOTTOM_CENTER;
        public static final DeformAnchor CENTER;
        public static final DeformAnchor LEFT_CENTER;
        public static final DeformAnchor RIGHT_CENTER;
        public static final DeformAnchor TOP_CENTER;

        static {
            DeformAnchor deformAnchor = new DeformAnchor("TOP_CENTER", 0);
            TOP_CENTER = deformAnchor;
            DeformAnchor deformAnchor2 = new DeformAnchor("LEFT_CENTER", 1);
            LEFT_CENTER = deformAnchor2;
            DeformAnchor deformAnchor3 = new DeformAnchor("BOTTOM_CENTER", 2);
            BOTTOM_CENTER = deformAnchor3;
            DeformAnchor deformAnchor4 = new DeformAnchor("CENTER", 3);
            CENTER = deformAnchor4;
            DeformAnchor deformAnchor5 = new DeformAnchor("RIGHT_CENTER", 4);
            RIGHT_CENTER = deformAnchor5;
            $VALUES = new DeformAnchor[]{deformAnchor, deformAnchor2, deformAnchor3, deformAnchor4, deformAnchor5};
        }

        public static DeformAnchor valueOf(String str) {
            return (DeformAnchor) Enum.valueOf(DeformAnchor.class, str);
        }

        public static DeformAnchor[] values() {
            return (DeformAnchor[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TouchMotionCollector implements COUIIComposeMotionUnit.ContributeSink {
        public float mAlpha;
        public DeformAnchor mAutoDeformAnchor;
        public TouchAnimatorParamProvider mParamProvider;
        public boolean mPivotSet;
        public float mScaleX;
        public float mScaleY;
        public float mTranslateX;
        public float mTranslateY;
        public int mViewHeight;
        public int mViewWidth;

        @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit.ContributeSink
        public float getAlpha() {
            return this.mAlpha;
        }

        public DeformAnchor getAutoDeformAnchor() {
            return this.mAutoDeformAnchor;
        }

        @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit.ContributeSink
        public float getScaleX() {
            return this.mScaleX;
        }

        @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit.ContributeSink
        public float getScaleY() {
            return this.mScaleY;
        }

        @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit.ContributeSink
        public float getTranslateX() {
            TouchAnimatorParamProvider touchAnimatorParamProvider;
            TouchAnimatorParamProvider touchAnimatorParamProvider2;
            TouchAnimatorParamProvider touchAnimatorParamProvider3;
            if (this.mViewWidth > 0 && (touchAnimatorParamProvider = this.mParamProvider) != null && touchAnimatorParamProvider.getCommonParams() != null) {
                if (this.mPivotSet || ((touchAnimatorParamProvider3 = this.mParamProvider) != null && (this.mAutoDeformAnchor != null || touchAnimatorParamProvider3.mDeformAnchorSet))) {
                    float f = this.mTranslateX;
                    float pivotX = 0.0f;
                    if (this.mViewWidth > 0 && (touchAnimatorParamProvider2 = this.mParamProvider) != null && touchAnimatorParamProvider2.getCommonParams() != null) {
                        float f2 = this.mViewWidth * 0.5f;
                        DeformAnchor deformAnchor = this.mAutoDeformAnchor;
                        if (deformAnchor == null) {
                            TouchAnimatorParamProvider touchAnimatorParamProvider4 = this.mParamProvider;
                            deformAnchor = (touchAnimatorParamProvider4 == null || !touchAnimatorParamProvider4.mDeformAnchorSet) ? null : touchAnimatorParamProvider4.getDeformAnchor();
                        }
                        if (deformAnchor != null) {
                            int iOrdinal = deformAnchor.ordinal();
                            if (iOrdinal != 1) {
                                int i = this.mViewWidth;
                                pivotX = iOrdinal != 4 ? i * 0.5f : i;
                            }
                        } else {
                            pivotX = this.mParamProvider.getCommonParams().getPivotX();
                        }
                        float f3 = f2 - pivotX;
                        float f4 = this.mScaleX - 1.0f;
                        float f5 = f3 * f4;
                        if (COUITouchMotionAnimator.DEBUG) {
                            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("computePivotCompensationX: defaultPivotX=", f2, " actualPivotX=", pivotX, " pivotDelta=");
                            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, " scaleDelta=", f4, " compensation=");
                            ChildHelper$$ExternalSyntheticOutline0.m(f5, "TouchMotionAnimator", sbM);
                        }
                        pivotX = f5;
                    }
                    return f + pivotX;
                }
                boolean z = COUITouchMotionAnimator.DEBUG;
            }
            return this.mTranslateX;
        }

        @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit.ContributeSink
        public float getTranslateY() {
            TouchAnimatorParamProvider touchAnimatorParamProvider;
            TouchAnimatorParamProvider touchAnimatorParamProvider2;
            TouchAnimatorParamProvider touchAnimatorParamProvider3;
            if (this.mViewHeight > 0 && (touchAnimatorParamProvider = this.mParamProvider) != null && touchAnimatorParamProvider.getCommonParams() != null) {
                if (this.mPivotSet || ((touchAnimatorParamProvider3 = this.mParamProvider) != null && (this.mAutoDeformAnchor != null || touchAnimatorParamProvider3.mDeformAnchorSet))) {
                    float f = this.mTranslateY;
                    float pivotY = 0.0f;
                    if (this.mViewHeight > 0 && (touchAnimatorParamProvider2 = this.mParamProvider) != null && touchAnimatorParamProvider2.getCommonParams() != null) {
                        float f2 = this.mViewHeight * 0.5f;
                        DeformAnchor deformAnchor = this.mAutoDeformAnchor;
                        if (deformAnchor == null) {
                            TouchAnimatorParamProvider touchAnimatorParamProvider4 = this.mParamProvider;
                            deformAnchor = (touchAnimatorParamProvider4 == null || !touchAnimatorParamProvider4.mDeformAnchorSet) ? null : touchAnimatorParamProvider4.getDeformAnchor();
                        }
                        if (deformAnchor != null) {
                            int iOrdinal = deformAnchor.ordinal();
                            if (iOrdinal != 0) {
                                int i = this.mViewHeight;
                                pivotY = iOrdinal != 2 ? i * 0.5f : i;
                            }
                        } else {
                            pivotY = this.mParamProvider.getCommonParams().getPivotY();
                        }
                        float f3 = f2 - pivotY;
                        float f4 = this.mScaleY - 1.0f;
                        float f5 = f3 * f4;
                        if (COUITouchMotionAnimator.DEBUG) {
                            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("computePivotCompensationY: defaultPivotY=", f2, " actualPivotY=", pivotY, " pivotDelta=");
                            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, " scaleDelta=", f4, " compensation=");
                            ChildHelper$$ExternalSyntheticOutline0.m(f5, "TouchMotionAnimator", sbM);
                        }
                        pivotY = f5;
                    }
                    return f + pivotY;
                }
                boolean z = COUITouchMotionAnimator.DEBUG;
            }
            return this.mTranslateY;
        }

        public final void put(COUIIComposeMotionUnit.Property property, float f) {
            int iOrdinal = property.ordinal();
            if (iOrdinal == 0) {
                this.mTranslateX += f;
                return;
            }
            if (iOrdinal == 1) {
                this.mTranslateY += f;
                return;
            }
            if (iOrdinal == 3) {
                this.mScaleX = (f - 1.0f) + this.mScaleX;
            } else if (iOrdinal == 4) {
                this.mScaleY = (f - 1.0f) + this.mScaleY;
            } else {
                if (iOrdinal != 5) {
                    return;
                }
                this.mAlpha *= f;
            }
        }

        public final void reset() {
            this.mAlpha = 1.0f;
            this.mTranslateX = 0.0f;
            this.mTranslateY = 0.0f;
            this.mScaleX = 1.0f;
            this.mScaleY = 1.0f;
        }

        public void setAutoDeformAnchor(DeformAnchor deformAnchor) {
            this.mAutoDeformAnchor = deformAnchor;
        }

        public void setTouchMotionCollector(TouchAnimatorParamProvider touchAnimatorParamProvider) {
            this.mParamProvider = touchAnimatorParamProvider;
        }
    }

    public COUITouchMotionAnimator(Context context, int i) {
        this.mAnimationLists = new ArrayList();
        this.mUpdateCallbacks = new ArrayList();
        COUIComposeMotionAnimator.AnimationScheduler animationScheduler = new COUIComposeMotionAnimator.AnimationScheduler();
        animationScheduler.this$0 = this;
        animationScheduler.DEBUG = Log.isLoggable("AnimationScheduler", 3);
        animationScheduler.mAnimations = new ArrayList();
        animationScheduler.mAnimationCount = new AtomicInteger(0);
        animationScheduler.mAnimationCalled = new AtomicInteger(0);
        VarHandle.storeStoreFence();
        this.mScheduler = animationScheduler;
        COUIVelocityTrackerHelper cOUIVelocityTrackerHelper = new COUIVelocityTrackerHelper();
        cOUIVelocityTrackerHelper.mVelocityTracker = null;
        cOUIVelocityTrackerHelper.mVelocityUnits = 1;
        cOUIVelocityTrackerHelper.mMaxVelocity = Float.MAX_VALUE;
        cOUIVelocityTrackerHelper.mVelocityX = 0.0f;
        cOUIVelocityTrackerHelper.mVelocityY = 0.0f;
        cOUIVelocityTrackerHelper.mActivePointerId = -1;
        this.mVelocityHelper = cOUIVelocityTrackerHelper;
        this.mUseEnlargePressSpring = false;
        this.mEnlargeScale = Float.NaN;
        this.mDeformationCollectorOnly = false;
        this.mRubberCollectorOnly = false;
        this.mTouchMotionParamConfig = null;
        this.mIsDisabled = false;
        this.mReleased = false;
        this.mGestureDownEvent = null;
        this.mLatestTouchEvent = null;
        this.mTouchGestureActive = false;
        this.mCtx = context;
        TouchAnimatorParamProvider.OlivelinkDefault olivelinkDefault = new TouchAnimatorParamProvider.OlivelinkDefault(context);
        this.mParamProvider = olivelinkDefault;
        TouchMotionCollector touchMotionCollector = new TouchMotionCollector();
        touchMotionCollector.mTranslateX = 0.0f;
        touchMotionCollector.mTranslateY = 0.0f;
        touchMotionCollector.mScaleX = 1.0f;
        touchMotionCollector.mScaleY = 1.0f;
        touchMotionCollector.mAlpha = 1.0f;
        touchMotionCollector.mPivotSet = false;
        touchMotionCollector.mViewWidth = 0;
        touchMotionCollector.mViewHeight = 0;
        touchMotionCollector.mAutoDeformAnchor = null;
        touchMotionCollector.mParamProvider = olivelinkDefault;
        this.mCollector = touchMotionCollector;
    }

    private int getActivePointerId() {
        return this.mVelocityHelper.getActivePointerId();
    }

    private COUIDeformAnimatorUnit getDeformAnimatorUnit() {
        for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : this.mAnimationLists) {
            if (cOUIIComposeMotionUnit instanceof COUIDeformAnimatorUnit) {
                return (COUIDeformAnimatorUnit) cOUIIComposeMotionUnit;
            }
        }
        return null;
    }

    private COUIPressAnimatorUnit getPressAnimatorUnit() {
        for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : this.mAnimationLists) {
            if (cOUIIComposeMotionUnit instanceof COUIPressAnimatorUnit) {
                return (COUIPressAnimatorUnit) cOUIIComposeMotionUnit;
            }
        }
        return null;
    }

    private COUIRubberAnimatorUnit getRubberAnimatorUnit() {
        for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : this.mAnimationLists) {
            if (cOUIIComposeMotionUnit instanceof COUIRubberAnimatorUnit) {
                return (COUIRubberAnimatorUnit) cOUIIComposeMotionUnit;
            }
        }
        return null;
    }

    private void setActivePointerId(int i) {
        this.mVelocityHelper.setActivePointerId(i);
    }

    public final void clearGestureSnapshot() {
        MotionEvent motionEvent = this.mGestureDownEvent;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.mGestureDownEvent = null;
        }
        MotionEvent motionEvent2 = this.mLatestTouchEvent;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
            this.mLatestTouchEvent = null;
        }
        this.mTouchGestureActive = false;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator
    public void collect() {
        TouchMotionCollector touchMotionCollector = this.mCollector;
        touchMotionCollector.reset();
        for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : this.mAnimationLists) {
            if (cOUIIComposeMotionUnit != null) {
                cOUIIComposeMotionUnit.contribute(touchMotionCollector);
            }
        }
        ArrayList arrayList = this.mUpdateCallbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            COUIComposeMotionAnimator.OnAnimationUpdateCallback onAnimationUpdateCallback = (COUIComposeMotionAnimator.OnAnimationUpdateCallback) obj;
            if (onAnimationUpdateCallback != null) {
                onAnimationUpdateCallback.onAnimationUpdate(touchMotionCollector);
            }
        }
    }

    public final void config(TouchMotionParamConfig touchMotionParamConfig) {
        this.mTouchMotionParamConfig = touchMotionParamConfig;
        this.mParamProvider.configureParams(touchMotionParamConfig, this.mViewWidth, this.mViewHeight);
        for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : this.mAnimationLists) {
            if (cOUIIComposeMotionUnit != null) {
                cOUIIComposeMotionUnit.onSizeChanged(this.mViewWidth, this.mViewHeight);
            }
        }
        if (touchMotionParamConfig != null) {
            int i = touchMotionParamConfig.mSetFlags;
            if ((i & 8) == 0 && (i & 16) == 0 && (65536 & i) == 0 && (i & 131072) == 0) {
                return;
            }
            TouchMotionCollector touchMotionCollector = this.mCollector;
            touchMotionCollector.mPivotSet = true;
            if ((i & 131072) == 0 || touchMotionParamConfig.mAutoDeformAnchorEnable) {
                return;
            }
            touchMotionCollector.mAutoDeformAnchor = null;
        }
    }

    public final void dispose() {
        if (this.mReleased) {
            return;
        }
        this.mReleased = true;
        release();
    }

    public TouchMotionParamConfig getConfig() {
        return this.mParamProvider.toConfig(this.mCtx);
    }

    public TouchAnimatorParamProvider getParamProvider() {
        return this.mParamProvider;
    }

    public final boolean handleTouchEvent(MotionEvent motionEvent) {
        COUIITouchMotionUnit cOUIITouchMotionUnit;
        int i;
        int iFindPointerIndex;
        if (!this.mIsDisabled) {
            if (motionEvent != null) {
                if (motionEvent.getActionMasked() == 0) {
                    clearGestureSnapshot();
                    this.mGestureDownEvent = MotionEvent.obtain(motionEvent);
                    this.mTouchGestureActive = true;
                }
                if (this.mTouchGestureActive) {
                    MotionEvent motionEvent2 = this.mLatestTouchEvent;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    this.mLatestTouchEvent = MotionEvent.obtain(motionEvent);
                }
            }
            COUIVelocityTrackerHelper cOUIVelocityTrackerHelper = this.mVelocityHelper;
            cOUIVelocityTrackerHelper.getClass();
            if (motionEvent.getActionMasked() == 0 && cOUIVelocityTrackerHelper.mVelocityTracker == null) {
                cOUIVelocityTrackerHelper.mVelocityTracker = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker = cOUIVelocityTrackerHelper.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (DEBUG) {
                Log.d("TouchMotionAnimator", "handleTouchEvent: " + motionEvent.getActionMasked());
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                setActivePointerId(motionEvent.getPointerId(0));
                for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : this.mAnimationLists) {
                    if (cOUIIComposeMotionUnit instanceof COUIITouchMotionUnit) {
                        ((COUIITouchMotionUnit) cOUIIComposeMotionUnit).handleTouchDown(motionEvent);
                    }
                }
                return false;
            }
            if (actionMasked == 1) {
                cOUIVelocityTrackerHelper.computeCurrentVelocity();
                float velocityX = cOUIVelocityTrackerHelper.getVelocityX();
                float velocityY = cOUIVelocityTrackerHelper.getVelocityY();
                for (COUIIComposeMotionUnit cOUIIComposeMotionUnit2 : this.mAnimationLists) {
                    if (cOUIIComposeMotionUnit2 instanceof COUIITouchMotionUnit) {
                        ((COUIITouchMotionUnit) cOUIIComposeMotionUnit2).handleTouchUp(velocityX, velocityY, motionEvent);
                    }
                }
                cOUIVelocityTrackerHelper.recycle();
                cOUIVelocityTrackerHelper.setActivePointerId(-1);
                clearGestureSnapshot();
                return false;
            }
            if (actionMasked == 2) {
                cOUIVelocityTrackerHelper.computeCurrentVelocity();
                float velocityX2 = cOUIVelocityTrackerHelper.getVelocityX();
                float velocityY2 = cOUIVelocityTrackerHelper.getVelocityY();
                for (COUIIComposeMotionUnit cOUIIComposeMotionUnit3 : this.mAnimationLists) {
                    if ((cOUIIComposeMotionUnit3 instanceof COUIITouchMotionUnit) && (i = (cOUIITouchMotionUnit = (COUIITouchMotionUnit) cOUIIComposeMotionUnit3).mActivePointerId) != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        cOUIITouchMotionUnit.refreshDragEffectsAllowedForLocalPosition(x, y);
                        DragDirection dragDirection = cOUIITouchMotionUnit.mTouchParams.getDragDirection();
                        float f = (dragDirection == DragDirection.X || dragDirection == DragDirection.XY) ? x - cOUIITouchMotionUnit.mDragStartX : 0.0f;
                        float f2 = (dragDirection == DragDirection.Y || dragDirection == DragDirection.XY) ? y - cOUIITouchMotionUnit.mDragStartY : 0.0f;
                        boolean z = COUIITouchMotionUnit.DEBUG;
                        if (z) {
                            StringBuilder sb = new StringBuilder("handleTouchMove: dragDirection=");
                            sb.append(dragDirection);
                            sb.append(", rawDx=");
                            sb.append(f);
                            sb.append(", rawDy=");
                            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, f2, ", x=", x, ", y=");
                            ChildHelper$$ExternalSyntheticOutline0.m(y, "COUIITouchMotionUnit", sb);
                        }
                        float deadZone = cOUIITouchMotionUnit.mTouchParams.getDeadZone();
                        if (z) {
                            Log.d("COUIITouchMotionUnit", "checkDeadZone: deadZone=" + deadZone);
                        }
                        if (Math.abs(f) >= deadZone || Math.abs(f2) >= deadZone) {
                            cOUIITouchMotionUnit.moveAnimate(f, f2, velocityX2, velocityY2);
                        }
                    }
                }
            } else {
                if (actionMasked == 3) {
                    for (COUIIComposeMotionUnit cOUIIComposeMotionUnit4 : this.mAnimationLists) {
                        if (cOUIIComposeMotionUnit4 instanceof COUIITouchMotionUnit) {
                            ((COUIITouchMotionUnit) cOUIIComposeMotionUnit4).handleTouchCancel(motionEvent);
                        }
                    }
                    cOUIVelocityTrackerHelper.recycle();
                    cOUIVelocityTrackerHelper.setActivePointerId(-1);
                    clearGestureSnapshot();
                    return false;
                }
                if (actionMasked == 5) {
                    int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                    cOUIVelocityTrackerHelper.computeCurrentVelocity();
                    cOUIVelocityTrackerHelper.setActivePointerId(pointerId);
                    cOUIVelocityTrackerHelper.computeCurrentVelocity();
                    for (COUIIComposeMotionUnit cOUIIComposeMotionUnit5 : this.mAnimationLists) {
                        if (cOUIIComposeMotionUnit5 instanceof COUIITouchMotionUnit) {
                            COUIITouchMotionUnit cOUIITouchMotionUnit2 = (COUIITouchMotionUnit) cOUIIComposeMotionUnit5;
                            int actionIndex = motionEvent.getActionIndex();
                            int i2 = cOUIITouchMotionUnit2.mActivePointerId;
                            int pointerId2 = motionEvent.getPointerId(actionIndex);
                            cOUIITouchMotionUnit2.mActivePointerId = pointerId2;
                            if (COUIITouchMotionUnit.DEBUG) {
                                ExifInterface$$ExternalSyntheticOutline1.m("onPointerDown: switching from pointer ", i2, pointerId2, " to ", "COUIITouchMotionUnit");
                            }
                            cOUIITouchMotionUnit2.handlePointerSwitch(motionEvent, actionIndex, i2, pointerId2);
                            cOUIITouchMotionUnit2.refreshDragEffectsAllowedForLocalPosition(motionEvent.getX(actionIndex), motionEvent.getY(actionIndex));
                        }
                    }
                } else if (actionMasked == 6) {
                    int actionIndex2 = motionEvent.getActionIndex();
                    int pointerId3 = motionEvent.getPointerId(actionIndex2);
                    int pointerCount = motionEvent.getPointerCount();
                    if (pointerId3 == cOUIVelocityTrackerHelper.mActivePointerId) {
                        cOUIVelocityTrackerHelper.computeCurrentVelocity();
                        int i3 = pointerCount - 1;
                        while (true) {
                            if (i3 < 0) {
                                i3 = -1;
                                break;
                            }
                            if (i3 != actionIndex2) {
                                break;
                            }
                            i3--;
                        }
                        if (i3 != -1) {
                            cOUIVelocityTrackerHelper.setActivePointerId(motionEvent.getPointerId(i3));
                            cOUIVelocityTrackerHelper.computeCurrentVelocity();
                        }
                    }
                    for (COUIIComposeMotionUnit cOUIIComposeMotionUnit6 : this.mAnimationLists) {
                        if (cOUIIComposeMotionUnit6 instanceof COUIITouchMotionUnit) {
                            COUIITouchMotionUnit cOUIITouchMotionUnit3 = (COUIITouchMotionUnit) cOUIIComposeMotionUnit6;
                            boolean z2 = COUIITouchMotionUnit.DEBUG;
                            int actionIndex3 = motionEvent.getActionIndex();
                            int pointerId4 = motionEvent.getPointerId(actionIndex3);
                            if (pointerId4 == cOUIITouchMotionUnit3.mActivePointerId) {
                                int pointerCount2 = motionEvent.getPointerCount();
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= pointerCount2) {
                                        i4 = -1;
                                        break;
                                    }
                                    if (i4 != actionIndex3) {
                                        break;
                                    }
                                    i4++;
                                }
                                if (i4 >= 0) {
                                    int i5 = cOUIITouchMotionUnit3.mActivePointerId;
                                    int pointerId5 = motionEvent.getPointerId(i4);
                                    cOUIITouchMotionUnit3.mActivePointerId = pointerId5;
                                    cOUIITouchMotionUnit3.handlePointerSwitch(motionEvent, i4, i5, pointerId5);
                                    if (z2) {
                                        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onPointerUp: active pointer lifted, switching from ", i5, pointerId5, " to ", " (pointerCount=");
                                        sbM.append(motionEvent.getPointerCount());
                                        sbM.append(")");
                                        Log.d("COUIITouchMotionUnit", sbM.toString());
                                    }
                                } else if (z2) {
                                    Log.d("COUIITouchMotionUnit", "onPointerUp: active pointer lifted, no valid pointer to switch to");
                                }
                            } else if (z2) {
                                StringBuilder sbM2 = ListPopupWindow$$ExternalSyntheticOutline0.m(pointerId4, "onPointerUp: non-active pointer ", " lifted, active remains ");
                                sbM2.append(cOUIITouchMotionUnit3.mActivePointerId);
                                sbM2.append(" (remaining pointers=");
                                sbM2.append(motionEvent.getPointerCount() - 1);
                                ExifInterface$$ExternalSyntheticOutline1.m(sbM2, ")", "COUIITouchMotionUnit");
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void onSizeChange(int i, int i2) {
        if (DEBUG) {
            ExifInterface$$ExternalSyntheticOutline1.m("onSizeChange: ", i, i2, " ", "TouchMotionAnimator");
        }
        this.mParamProvider.configureParams(this.mTouchMotionParamConfig, i, i2);
        this.mViewWidth = i;
        this.mViewHeight = i2;
        TouchMotionCollector touchMotionCollector = this.mCollector;
        touchMotionCollector.mViewWidth = i;
        touchMotionCollector.mViewHeight = i2;
        for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : this.mAnimationLists) {
            if (cOUIIComposeMotionUnit != null) {
                cOUIIComposeMotionUnit.onSizeChanged(i, i2);
            }
        }
    }

    public void release() {
        this.mAnimationEndListener = null;
        for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : this.mAnimationLists) {
            if (cOUIIComposeMotionUnit != null) {
                cOUIIComposeMotionUnit.unbind();
            }
        }
        this.mVelocityHelper.recycle();
        clearGestureSnapshot();
        TouchMotionCollector touchMotionCollector = this.mCollector;
        touchMotionCollector.setTouchMotionCollector(null);
        touchMotionCollector.mViewWidth = 0;
        touchMotionCollector.mViewHeight = 0;
        touchMotionCollector.mAutoDeformAnchor = null;
        touchMotionCollector.reset();
        this.mUpdateCallbacks.clear();
        this.mAnimationLists.clear();
        this.mTouchMotionParamConfig = null;
        this.mParamProvider = null;
        this.mCtx = null;
    }

    public final void reset(boolean z) {
        for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : this.mAnimationLists) {
            if (cOUIIComposeMotionUnit != null) {
                cOUIIComposeMotionUnit.reset(z);
            }
        }
        if (!z) {
            COUIVelocityTrackerHelper cOUIVelocityTrackerHelper = this.mVelocityHelper;
            cOUIVelocityTrackerHelper.recycle();
            cOUIVelocityTrackerHelper.mVelocityX = 0.0f;
            cOUIVelocityTrackerHelper.mVelocityY = 0.0f;
            cOUIVelocityTrackerHelper.setActivePointerId(-1);
            clearGestureSnapshot();
            TouchMotionCollector touchMotionCollector = this.mCollector;
            touchMotionCollector.reset();
            touchMotionCollector.mAutoDeformAnchor = null;
            ArrayList arrayList = this.mUpdateCallbacks;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                COUIComposeMotionAnimator.OnAnimationUpdateCallback onAnimationUpdateCallback = (COUIComposeMotionAnimator.OnAnimationUpdateCallback) obj;
                if (onAnimationUpdateCallback != null) {
                    onAnimationUpdateCallback.onAnimationUpdate(touchMotionCollector);
                }
            }
            View view = this.mTarget;
            if (view != null) {
                view.setScaleX(1.0f);
                this.mTarget.setScaleY(1.0f);
                this.mTarget.setTranslationX(0.0f);
                this.mTarget.setTranslationY(0.0f);
            }
        }
        if (DEBUG) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("reset: animator state reset. with anim = ", "TouchMotionAnimator", z);
        }
    }

    public final COUITouchMotionAnimator setDeformationCollectorOnly(boolean z) {
        if (this.mDeformationCollectorOnly != z) {
            this.mDeformationCollectorOnly = z;
            if (getDeformAnimatorUnit() != null) {
                setDeformationEnable(false);
                setDeformationEnable(true);
            }
        }
        return this;
    }

    public final COUITouchMotionAnimator setDeformationEnable(boolean z) {
        MotionEvent motionEvent;
        if (!z) {
            COUIDeformAnimatorUnit deformAnimatorUnit = getDeformAnimatorUnit();
            if (deformAnimatorUnit != null) {
                this.mAnimationLists.remove(deformAnimatorUnit);
                deformAnimatorUnit.unbind();
            }
            if (deformAnimatorUnit != null) {
                collect();
            }
        } else if (getDeformAnimatorUnit() == null) {
            COUIDeformAnimatorUnit cOUIDeformAnimatorUnit = new COUIDeformAnimatorUnit(this.mCtx);
            addUnit(cOUIDeformAnimatorUnit);
            if (this.mTouchGestureActive && this.mGestureDownEvent != null && (motionEvent = this.mLatestTouchEvent) != null) {
                cOUIDeformAnimatorUnit.handleTouchDown(motionEvent);
                return this;
            }
        }
        return this;
    }

    public final COUITouchMotionAnimator setEnlargeScale(float f) {
        this.mEnlargeScale = f;
        COUIPressAnimatorUnit pressAnimatorUnit = getPressAnimatorUnit();
        if (pressAnimatorUnit != null) {
            pressAnimatorUnit.setEnlargeScale(f);
        }
        return this;
    }

    public final COUITouchMotionAnimator setPressScaleEnable(boolean z) {
        if (z) {
            COUIPressAnimatorUnit pressAnimatorUnit = getPressAnimatorUnit();
            if (pressAnimatorUnit == null) {
                pressAnimatorUnit = new COUIPressAnimatorUnit(this.mCtx);
                addUnit(pressAnimatorUnit);
            }
            pressAnimatorUnit.setUseEnlargePressSpring(this.mUseEnlargePressSpring);
            if (!Float.isNaN(this.mEnlargeScale)) {
                pressAnimatorUnit.setEnlargeScale(this.mEnlargeScale);
                return this;
            }
        } else {
            COUIPressAnimatorUnit pressAnimatorUnit2 = getPressAnimatorUnit();
            if (pressAnimatorUnit2 != null) {
                this.mAnimationLists.remove(pressAnimatorUnit2);
                pressAnimatorUnit2.unbind();
            }
        }
        return this;
    }

    public final COUITouchMotionAnimator setRubberCollectorOnly(boolean z) {
        if (this.mRubberCollectorOnly != z) {
            this.mRubberCollectorOnly = z;
            if (getRubberAnimatorUnit() != null) {
                setRubberEnable(false);
                setRubberEnable(true);
            }
        }
        return this;
    }

    public final COUITouchMotionAnimator setRubberEnable(boolean z) {
        MotionEvent motionEvent;
        if (!z) {
            COUIRubberAnimatorUnit rubberAnimatorUnit = getRubberAnimatorUnit();
            if (rubberAnimatorUnit != null) {
                this.mAnimationLists.remove(rubberAnimatorUnit);
                rubberAnimatorUnit.unbind();
            }
            if (rubberAnimatorUnit != null) {
                collect();
            }
        } else if (getRubberAnimatorUnit() == null) {
            COUIRubberAnimatorUnit cOUIRubberAnimatorUnit = new COUIRubberAnimatorUnit(this.mCtx);
            addUnit(cOUIRubberAnimatorUnit);
            if (this.mTouchGestureActive && this.mGestureDownEvent != null && (motionEvent = this.mLatestTouchEvent) != null) {
                cOUIRubberAnimatorUnit.handleTouchDown(motionEvent);
                return this;
            }
        }
        return this;
    }

    public void setTouchMotionTarget(View view) {
        this.mTarget = view;
    }

    public final COUITouchMotionAnimator setUseEnlargePressSpring(boolean z) {
        this.mUseEnlargePressSpring = z;
        COUIPressAnimatorUnit pressAnimatorUnit = getPressAnimatorUnit();
        if (pressAnimatorUnit != null) {
            pressAnimatorUnit.setUseEnlargePressSpring(z);
        }
        return this;
    }

    public COUITouchMotionAnimator(Context context) {
        this(context, 0);
    }
}
