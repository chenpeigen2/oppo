package com.coui.appcompat.state;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.core.graphics.ColorUtils;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.log.COUILog;
import com.oplus.flashback.base.Repository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class COUIMaskEffectDrawable extends StatefulDrawable {
    public boolean mAnimateEnabled;
    public boolean mEnableFocusedState;
    public final boolean mEnableHoverState;
    public boolean mEnablePressedState;
    public boolean mEnableSelectedState;
    public final StateEffectAnimator mFocusAnimator;
    public final StateEffectAnimator mHoverAnimator;
    public Path mMaskPath;
    public float mMaskRadiusX;
    public float mMaskRadiusY;
    public RectF mMaskRect;
    public int mMaskType;
    public float mMinProgressForTouchEnterAnimation;
    public final Paint mPaint;
    public final StateEffectAnimator mPressAnimator;
    public boolean mRoundStyle;

    public COUIMaskEffectDrawable(Context context, int i) {
        super("COUIMaskEffectDrawable");
        this.mPaint = new Paint(1);
        this.mAnimateEnabled = true;
        this.mEnablePressedState = true;
        this.mEnableHoverState = true;
        this.mEnableSelectedState = true;
        this.mEnableFocusedState = true;
        this.mRoundStyle = true;
        this.mMaskRadiusX = 0.0f;
        this.mMaskRadiusY = 0.0f;
        this.mMinProgressForTouchEnterAnimation = 0.7f;
        this.mMaskType = i;
        StateEffectAnimator stateEffectAnimator = new StateEffectAnimator(this, null, "hover", COUIContextUtil.getAttrColor(context, R.attr.couiColorHover));
        this.mHoverAnimator = stateEffectAnimator;
        StateEffectAnimator stateEffectAnimator2 = new StateEffectAnimator(this, null, Repository.FUNC_REQUEST_FOCUS, COUIContextUtil.getAttrColor(context, R.attr.couiColorFocus));
        this.mFocusAnimator = stateEffectAnimator2;
        StateEffectAnimator stateEffectAnimator3 = new StateEffectAnimator(this, null, "press", COUIContextUtil.getAttrColor(context, R.attr.couiColorPress));
        this.mPressAnimator = stateEffectAnimator3;
        stateEffectAnimator.setSpringResponse(0.3f);
        stateEffectAnimator.setSpringBounce(0.0f);
        stateEffectAnimator2.setSpringResponse(0.3f);
        stateEffectAnimator2.setSpringBounce(0.0f);
        stateEffectAnimator3.setSpringResponse(0.3f);
        stateEffectAnimator3.setSpringBounce(0.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.mDrawableStateManager.mDrawableEnabled) {
            int i = this.mMaskType;
            if (i == 0) {
                if (this.mHoverAnimator.getCurrentMaskColor() != 0) {
                    this.mPaint.setColor(this.mHoverAnimator.getCurrentMaskColor());
                    drawPathOrRect$1(canvas);
                }
                int currentMaskColor = this.mPressAnimator.getCurrentMaskColor();
                if (currentMaskColor != 0) {
                    this.mPaint.setColor(currentMaskColor);
                    drawPathOrRect$1(canvas);
                    return;
                }
                return;
            }
            if (i != 1) {
                return;
            }
            if (this.mHoverAnimator.getCurrentMaskColor() != 0) {
                this.mPaint.setColor(this.mHoverAnimator.getCurrentMaskColor());
                drawPathOrRect$1(canvas);
            }
            if (this.mFocusAnimator.getCurrentMaskColor() != 0) {
                this.mPaint.setColor(this.mFocusAnimator.getCurrentMaskColor());
                drawPathOrRect$1(canvas);
            }
            int currentMaskColor2 = this.mPressAnimator.getCurrentMaskColor();
            if (currentMaskColor2 != 0) {
                this.mPaint.setColor(currentMaskColor2);
                drawPathOrRect$1(canvas);
            }
        }
    }

    public final void drawPathOrRect$1(Canvas canvas) {
        Path path = this.mMaskPath;
        if (path != null) {
            canvas.drawPath(path, this.mPaint);
            return;
        }
        RectF rectF = this.mMaskRect;
        if (rectF != null) {
            canvas.drawRoundRect(rectF, this.mMaskRadiusX, this.mMaskRadiusY, this.mPaint);
            return;
        }
        Rect bounds = getBounds();
        float fMax = this.mRoundStyle ? Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f : 0.0f;
        canvas.drawRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, this.mPaint);
    }

    public int getCompositeMaskColor() {
        return ColorUtils.compositeColors(this.mPressAnimator.getCurrentMaskColor(), ColorUtils.compositeColors(this.mFocusAnimator.getCurrentMaskColor(), this.mHoverAnimator.getCurrentMaskColor()));
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    public float getPressProgressFraction() {
        return this.mPressAnimator.getCurrentAnimatedFraction();
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void onViewStateChanged(int i) {
        if (i == 16842910 && !this.mDrawableStateManager.isEnabled()) {
            this.mPressAnimator.animateToProgress(0.0f, false);
            this.mHoverAnimator.animateToProgress(0.0f, false);
            this.mFocusAnimator.animateToProgress(0.0f, false);
            return;
        }
        if (this.mDrawableStateManager.isEnabled()) {
            if (!this.mEnablePressedState || i != 1 || this.mDrawableStateManager.isStateLocked(1)) {
                if (this.mEnableHoverState && i == 16843623 && !this.mDrawableStateManager.isStateLocked(android.R.attr.state_hovered)) {
                    StateEffectAnimator stateEffectAnimator = this.mHoverAnimator;
                    DrawableStateManager drawableStateManager = this.mDrawableStateManager;
                    stateEffectAnimator.animateToProgress((drawableStateManager.STATE_MAP.get(android.R.attr.state_hovered) & drawableStateManager.mStateFlag) != 0 ? 10000.0f : 0.0f, this.mAnimateEnabled);
                    return;
                }
                if (this.mEnableFocusedState && i == 16842908 && !this.mDrawableStateManager.isStateLocked(android.R.attr.state_focused)) {
                    if (this.mMaskType == 1) {
                        this.mFocusAnimator.animateToProgress(this.mDrawableStateManager.isFocused() ? 10000.0f : 0.0f, this.mAnimateEnabled);
                        return;
                    }
                    return;
                } else {
                    if (this.mEnableSelectedState && i == 16842913 && !this.mDrawableStateManager.isStateLocked(android.R.attr.state_selected) && this.mMaskType == 1) {
                        StateEffectAnimator stateEffectAnimator2 = this.mFocusAnimator;
                        DrawableStateManager drawableStateManager2 = this.mDrawableStateManager;
                        stateEffectAnimator2.animateToProgress((drawableStateManager2.STATE_MAP.get(android.R.attr.state_selected) & drawableStateManager2.mStateFlag) != 0 ? 10000.0f : 0.0f, this.mAnimateEnabled);
                        return;
                    }
                    return;
                }
            }
            int touchType = getTouchType();
            if (touchType != 0) {
                if (touchType != 1) {
                    return;
                }
                StateEffectAnimator stateEffectAnimator3 = this.mPressAnimator;
                DrawableStateManager drawableStateManager3 = this.mDrawableStateManager;
                stateEffectAnimator3.animateToProgress((drawableStateManager3.STATE_MAP.get(1) & drawableStateManager3.mStateFlag) != 0 ? 10000.0f : 0.0f, false);
                return;
            }
            DrawableStateManager drawableStateManager4 = this.mDrawableStateManager;
            boolean z = (drawableStateManager4.STATE_MAP.get(1) & drawableStateManager4.mStateFlag) != 0;
            StateEffectAnimator stateEffectAnimator4 = this.mPressAnimator;
            if (z) {
                stateEffectAnimator4.animateToProgress(10000.0f, true);
                return;
            }
            float f = this.mMinProgressForTouchEnterAnimation * 10000.0f;
            stateEffectAnimator4.ensureSpringAnimation();
            stateEffectAnimator4.mSpringAnimation.removeEndListener(stateEffectAnimator4.mResetEndListener);
            COUISpringAnimation cOUISpringAnimation = stateEffectAnimator4.mSpringAnimation;
            boolean z2 = cOUISpringAnimation.mRunning;
            float f2 = stateEffectAnimator4.mCurrentAnimatedValue;
            if (!z2) {
                cOUISpringAnimation.setStartValue(f2);
                stateEffectAnimator4.mSpringAnimation.animateToFinalPosition(0.0f);
                stateEffectAnimator4.mPendingThresholdValue = f;
            } else if (f2 <= f) {
                stateEffectAnimator4.mPendingThresholdValue = f;
            } else {
                cOUISpringAnimation.setStartValue(f2);
                stateEffectAnimator4.mSpringAnimation.animateToFinalPosition(0.0f);
            }
        }
    }

    @Override // com.coui.appcompat.state.IStateEffect
    public final void refresh(Context context) {
        this.mHoverAnimator.setEndMaskColor(COUIContextUtil.getAttrColor(context, R.attr.couiColorHover));
        this.mFocusAnimator.setEndMaskColor(COUIContextUtil.getAttrColor(context, R.attr.couiColorFocus));
        this.mPressAnimator.setEndMaskColor(COUIContextUtil.getAttrColor(context, R.attr.couiColorPress));
    }

    @Override // com.coui.appcompat.state.IStateEffect
    public final void reset() {
        this.mHoverAnimator.animateToProgress(0.0f, false);
        this.mFocusAnimator.animateToProgress(0.0f, false);
        this.mPressAnimator.animateToProgress(0.0f, false);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // com.coui.appcompat.state.StatefulDrawable, com.coui.appcompat.state.IStateEffect
    public void setAnimateEnabled(boolean z) {
        this.mAnimateEnabled = z;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // com.coui.appcompat.state.StatefulDrawable, com.coui.appcompat.state.DrawableStateProxy
    public void setDrawableEnabled(boolean z) {
        super.setDrawableEnabled(z);
        if (z) {
            return;
        }
        this.mPressAnimator.animateToProgress(0.0f, false);
        this.mHoverAnimator.animateToProgress(0.0f, false);
        this.mFocusAnimator.animateToProgress(0.0f, false);
    }

    public void setIsRoundStyle(boolean z) {
        this.mRoundStyle = z;
    }

    public void setMaskPath(Path path) {
        this.mMaskPath = path;
    }

    public final void setMaskRect(RectF rectF, float f, float f2) {
        this.mMaskRect = rectF;
        this.mMaskRadiusX = f;
        this.mMaskRadiusY = f2;
    }

    public void setMaskType(int i) {
        this.mMaskType = i;
    }

    public void setMinProgressForTouchEnterAnimation(float f) {
        if (f < 0.0f || f > 1.0f) {
            COUILog.e("COUIMaskEffectDrawable", "Touch enter min progress should be within range [0, 1]");
        } else {
            this.mMinProgressForTouchEnterAnimation = f;
        }
    }

    public void setPressEndMaskColor(int i) {
        this.mPressAnimator.setEndMaskColor(i);
        super.invalidateSelf();
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setStateLocked(int i, boolean z, boolean z2, boolean z3) {
        this.mDrawableStateManager.setStateLocked(i, z, z2, z3);
        if (i == 1) {
            this.mPressAnimator.animateToProgress(z2 ? 10000.0f : 0.0f, z3);
        }
        if (i == 16843623) {
            this.mHoverAnimator.animateToProgress(z2 ? 10000.0f : 0.0f, z3);
        }
        if (i == 16842908) {
            this.mFocusAnimator.animateToProgress(z2 ? 10000.0f : 0.0f, z3);
        }
    }

    public void setStatefulDrawableListener(StatefulDrawableListener statefulDrawableListener) {
    }
}
