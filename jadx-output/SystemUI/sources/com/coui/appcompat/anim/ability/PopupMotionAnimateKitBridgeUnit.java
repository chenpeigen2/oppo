package com.coui.appcompat.anim.ability;

import com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator;
import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.OnAnimationEndListener;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PopupMotionAnimateKitBridgeUnit implements COUIIComposeMotionUnit {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PopupMotionKitBridge";
    private COUIComposeMotionAnimator boundAnimator;
    private final PopupMotionAnimateKitController controller;
    public volatile float currentTx;
    public volatile float currentTy;
    private OnAnimationEndListener endListener;
    public volatile boolean kitAnimating;
    private final COUIPopupTouchMotionAnimator popupAnimator;
    public volatile int viewRtDriveMask;
    public volatile float bridgedScale = 1.0f;
    public volatile float bridgedAlpha = 1.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PopupMotionAnimateKitBridgeUnit(PopupMotionAnimateKitController popupMotionAnimateKitController, COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator) {
        this.controller = popupMotionAnimateKitController;
        this.popupAnimator = cOUIPopupTouchMotionAnimator;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public void addEndListener(OnAnimationEndListener onAnimationEndListener) {
        this.endListener = onAnimationEndListener;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public void bind(COUIComposeMotionAnimator cOUIComposeMotionAnimator) {
        this.boundAnimator = cOUIComposeMotionAnimator;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void cancel() {
        this.controller.cancelKitAnimations();
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public void contribute(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        int i = this.viewRtDriveMask;
        int i2 = i & 2;
        float f = i2 != 0 ? 0.0f : this.currentTx;
        float f2 = i2 == 0 ? this.currentTy : 0.0f;
        float f3 = (i & 1) != 0 ? 1.0f : this.bridgedScale;
        float f4 = (i & 4) == 0 ? this.bridgedAlpha : 1.0f;
        COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.TRANSLATE_X, f);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.TRANSLATE_Y, f2);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.SCALE_X, f3);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.SCALE_Y, f3);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.ALPHA, f4);
    }

    public final float getCurrentAlpha() {
        return this.bridgedAlpha;
    }

    public final float getCurrentScale() {
        boolean zIsViewRtDrivesScale = isViewRtDrivesScale();
        float f = this.bridgedScale;
        if (!zIsViewRtDrivesScale || f >= 0.0f) {
            return f;
        }
        return 0.0f;
    }

    public final float getCurrentTx() {
        return this.currentTx;
    }

    public final float getCurrentTy() {
        return this.currentTy;
    }

    public final boolean getKitAnimating() {
        return this.kitAnimating;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public CharSequence getTag() {
        return TAG;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final boolean isAnimationEnded() {
        return !this.kitAnimating;
    }

    public final boolean isViewRtDrivesScale() {
        return (this.viewRtDriveMask & 1) != 0;
    }

    public final void notifyPopupMotionEnd$coui_support_poplist_release(boolean z, boolean z2) {
        this.kitAnimating = false;
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.popupAnimator;
        cOUIPopupTouchMotionAnimator.mCurrentPopupType = COUIPopupTouchMotionAnimator.AnimationType.NONE;
        if (z2) {
            cOUIPopupTouchMotionAnimator.requestCollect();
        }
        OnAnimationEndListener onAnimationEndListener = cOUIPopupTouchMotionAnimator.mPopupMotionEndListener;
        cOUIPopupTouchMotionAnimator.mPopupMotionEndListener = null;
        if (onAnimationEndListener != null) {
            onAnimationEndListener.onAnimationEnd(cOUIPopupTouchMotionAnimator.mKitBridge, z, 0.0f, 0.0f);
        }
        OnAnimationEndListener onAnimationEndListener2 = this.endListener;
        if (onAnimationEndListener2 != null) {
            onAnimationEndListener2.onAnimationEnd(this, z, 0.0f, 0.0f);
        }
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void onSizeChanged(int i, int i2) {
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void reset(boolean z) {
        this.controller.cancelKitAnimations();
        this.kitAnimating = false;
        this.currentTx = 0.0f;
        this.currentTy = 0.0f;
        this.viewRtDriveMask = 0;
        this.bridgedScale = 1.0f;
        this.bridgedAlpha = 1.0f;
        this.popupAnimator.requestCollect();
    }

    public final void setCurrentAlpha(float f) {
        this.bridgedAlpha = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
    }

    public final void setCurrentTx(float f) {
        this.currentTx = f;
    }

    public final void setCurrentTy(float f) {
        this.currentTy = f;
    }

    public final void setKitAnimating(boolean z) {
        this.kitAnimating = z;
    }

    public final void setViewRtDriveMask$coui_support_poplist_release(int i) {
        this.viewRtDriveMask = i;
    }

    public final void syncAlphaFromKit$coui_support_poplist_release(float f) {
        this.bridgedAlpha = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        this.popupAnimator.requestCollect();
    }

    public final void syncScaleFromKit$coui_support_poplist_release(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.bridgedScale = f;
        this.popupAnimator.requestCollect();
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void unbind() {
        this.boundAnimator = null;
        this.endListener = null;
    }
}
