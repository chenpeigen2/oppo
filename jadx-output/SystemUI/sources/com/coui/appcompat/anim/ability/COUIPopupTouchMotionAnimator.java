package com.coui.appcompat.anim.ability;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.OnAnimationEndListener;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIPopupTouchMotionAnimator extends COUITouchMotionAnimator {
    public final COUIPopupTouchMotionAnimator$$ExternalSyntheticLambda0 mCollectRunnable;
    public volatile AnimationType mCurrentPopupType;
    public final COUITouchMotionAnimator.TouchMotionCollector mGlobalCollector;
    public final PopupMotionAnimateKitBridgeUnit mKitBridge;
    public final PopupMotionAnimateKitController mKitController;
    public final Handler mMainHandler;
    public float mPivotXRatio;
    public float mPivotYRatio;
    public OnAnimationEndListener mPopupMotionEndListener;
    public volatile boolean mReleased;
    public boolean mSkipPivotCorrection;
    public int mTargetHeight;
    public int mTargetWidth;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationType {
        public static final /* synthetic */ AnimationType[] $VALUES;
        public static final AnimationType DISMISS;
        public static final AnimationType NONE;
        public static final AnimationType POPUP;

        static {
            AnimationType animationType = new AnimationType("NONE", 0);
            NONE = animationType;
            AnimationType animationType2 = new AnimationType("POPUP", 1);
            POPUP = animationType2;
            AnimationType animationType3 = new AnimationType("DISMISS", 2);
            DISMISS = animationType3;
            $VALUES = new AnimationType[]{animationType, animationType2, animationType3};
        }

        public static AnimationType valueOf(String str) {
            return (AnimationType) Enum.valueOf(AnimationType.class, str);
        }

        public static AnimationType[] values() {
            return (AnimationType[]) $VALUES.clone();
        }
    }

    public COUIPopupTouchMotionAnimator(Context context, int i) {
        super(context, 0);
        this.mCurrentPopupType = AnimationType.NONE;
        this.mPivotXRatio = 0.5f;
        this.mPivotYRatio = 0.5f;
        this.mSkipPivotCorrection = false;
        this.mReleased = false;
        this.mMainHandler = new Handler(Looper.getMainLooper());
        COUIPopupTouchMotionAnimator$$ExternalSyntheticLambda0 cOUIPopupTouchMotionAnimator$$ExternalSyntheticLambda0 = new COUIPopupTouchMotionAnimator$$ExternalSyntheticLambda0();
        cOUIPopupTouchMotionAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCollectRunnable = cOUIPopupTouchMotionAnimator$$ExternalSyntheticLambda0;
        COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = new COUITouchMotionAnimator.TouchMotionCollector();
        touchMotionCollector.mTranslateX = 0.0f;
        touchMotionCollector.mTranslateY = 0.0f;
        touchMotionCollector.mScaleX = 1.0f;
        touchMotionCollector.mScaleY = 1.0f;
        touchMotionCollector.mAlpha = 1.0f;
        touchMotionCollector.mPivotSet = false;
        touchMotionCollector.mViewWidth = 0;
        touchMotionCollector.mViewHeight = 0;
        touchMotionCollector.mAutoDeformAnchor = null;
        this.mGlobalCollector = touchMotionCollector;
        PopupMotionAnimateKitController popupMotionAnimateKitController = new PopupMotionAnimateKitController(this);
        this.mKitController = popupMotionAnimateKitController;
        PopupMotionAnimateKitBridgeUnit bridge = popupMotionAnimateKitController.getBridge();
        this.mKitBridge = bridge;
        addUnit(bridge);
    }

    private static float getDensity() {
        try {
            return Resources.getSystem().getDisplayMetrics().density;
        } catch (Exception unused) {
            return 2.0f;
        }
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator
    public final void cancel() {
        super.cancel();
        this.mKitController.cancelKitAnimations();
        this.mCurrentPopupType = AnimationType.NONE;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator, com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator
    public final void collect() {
        COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = this.mGlobalCollector;
        touchMotionCollector.reset();
        for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : this.mAnimationLists) {
            if (cOUIIComposeMotionUnit != null && !(cOUIIComposeMotionUnit instanceof MenuTransitionUnit)) {
                cOUIIComposeMotionUnit.contribute(touchMotionCollector);
            }
        }
        if (!this.mSkipPivotCorrection) {
            float currentScale = this.mKitBridge.getCurrentScale();
            float fComputePivotCorrectionX = computePivotCorrectionX(currentScale);
            float fComputePivotCorrectionY = computePivotCorrectionY(currentScale);
            touchMotionCollector.put(COUIIComposeMotionUnit.Property.TRANSLATE_X, fComputePivotCorrectionX);
            touchMotionCollector.put(COUIIComposeMotionUnit.Property.TRANSLATE_Y, fComputePivotCorrectionY);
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

    public final float computePivotCorrectionX(float f) {
        if (this.mSkipPivotCorrection) {
            return 0.0f;
        }
        return (1.0f - f) * (0.5f - this.mPivotXRatio) * this.mTargetWidth;
    }

    public final float computePivotCorrectionY(float f) {
        if (this.mSkipPivotCorrection) {
            return 0.0f;
        }
        return (1.0f - f) * (0.5f - this.mPivotYRatio) * this.mTargetHeight;
    }

    public PopupMotionAnimateKitController getPopupMotionKitController() {
        return this.mKitController;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator
    public final void release() {
        this.mReleased = true;
        this.mMainHandler.removeCallbacks(this.mCollectRunnable);
        this.mKitController.cancelKitAnimations();
        this.mCurrentPopupType = AnimationType.NONE;
        this.mKitController.clearPopupMotionAnimationState();
        this.mPopupMotionEndListener = null;
        super.release();
    }

    public final void requestCollect() {
        if (this.mReleased) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            collect();
        } else {
            this.mMainHandler.removeCallbacks(this.mCollectRunnable);
            this.mMainHandler.post(this.mCollectRunnable);
        }
    }

    public void setIsAboveAnchor(boolean z) {
    }

    public void setIsCenter(boolean z) {
    }

    public void setIsLeft(boolean z) {
    }

    public final void setPivotPx(float f, float f2, float f3, float f4) {
        this.mPivotXRatio = f3 > 0.0f ? Math.max(0.0f, Math.min(1.0f, f / f3)) : 0.5f;
        this.mPivotYRatio = f4 > 0.0f ? Math.max(0.0f, Math.min(1.0f, f2 / f4)) : 0.5f;
    }

    public void setPopupMotionEndListener(OnAnimationEndListener onAnimationEndListener) {
        this.mPopupMotionEndListener = onAnimationEndListener;
    }

    public void setSkipPivotCorrection(boolean z) {
        this.mSkipPivotCorrection = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startPopupAnim() {
        /*
            r8 = this;
            com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator$AnimationType r0 = com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator.AnimationType.NONE
            com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator$AnimationType r1 = r8.mCurrentPopupType
            com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator$AnimationType r2 = com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator.AnimationType.POPUP
            if (r1 != r2) goto L9
            return
        L9:
            com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator$AnimationType r1 = r8.mCurrentPopupType
            com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator$AnimationType r3 = com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator.AnimationType.DISMISS
            r4 = 1
            r5 = 0
            if (r1 != r3) goto L13
            r6 = r4
            goto L14
        L13:
            r6 = r5
        L14:
            com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator$AnimationType r7 = r8.mCurrentPopupType
            if (r7 != r3) goto L1f
            com.coui.appcompat.anim.ability.PopupMotionAnimateKitController r3 = r8.mKitController
            r3.cancelKitAnimations()
            r8.mCurrentPopupType = r0
        L1f:
            r8.mCurrentPopupType = r2
            if (r6 == 0) goto L3f
            com.coui.appcompat.anim.ability.PopupMotionAnimateKitBridgeUnit r2 = r8.mKitBridge
            float r2 = r2.getCurrentScale()
            com.coui.appcompat.anim.ability.PopupMotionAnimateKitBridgeUnit r3 = r8.mKitBridge
            float r3 = r3.getCurrentAlpha()
            r6 = 1058642330(0x3f19999a, float:0.6)
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 < 0) goto L3f
            r2 = 1041865114(0x3e19999a, float:0.15)
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 > 0) goto L3f
            r2 = r4
            goto L40
        L3f:
            r2 = r5
        L40:
            if (r1 == r0) goto L46
            if (r2 == 0) goto L45
            goto L46
        L45:
            r4 = r5
        L46:
            com.coui.appcompat.anim.ability.PopupMotionAnimateKitController r8 = r8.mKitController
            r8.startOpenPopupMotion(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator.startPopupAnim():void");
    }

    public COUIPopupTouchMotionAnimator(Context context) {
        this(context, 0);
    }
}
