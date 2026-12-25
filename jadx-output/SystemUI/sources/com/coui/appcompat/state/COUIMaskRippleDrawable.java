package com.coui.appcompat.state;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.log.COUILog;
import com.oplus.flashback.base.Repository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class COUIMaskRippleDrawable extends RippleStatefulDrawable {
    public static final int[] PRESS_ENTERED_STATE_SET = {R.attr.state_enabled, R.attr.state_pressed};
    public static final int[] PRESS_EXITED_STATE_SET = {R.attr.state_enabled};
    public boolean mAnimateEnabled;
    public final Path mClipPath;
    public final StateEffectAnimator mFocusAnimator;
    public final Rect mHostBounds;
    public final StateEffectAnimator mHoverAnimator;
    public Path mMaskPath;
    public final Paint mPaint;
    public int mRadius;
    public int mRippleMaskType;

    public COUIMaskRippleDrawable(Context context) {
        super(ColorStateList.valueOf(0), null, null);
        this.mDrawableStateManager = new DrawableStateManager("COUIMaskRippleDrawable", this);
        this.mClipPath = new Path();
        this.mPaint = new Paint(1);
        this.mAnimateEnabled = true;
        this.mHostBounds = getBounds();
        setColor(ColorStateList.valueOf(COUIContextUtil.getAttrColor(context, com.android.systemui.R.attr.couiColorPress)));
        setCircleRippleMask(0);
        StateEffectAnimator stateEffectAnimator = new StateEffectAnimator(this, null, "hover", COUIContextUtil.getAttrColor(context, com.android.systemui.R.attr.couiColorHover));
        this.mHoverAnimator = stateEffectAnimator;
        StateEffectAnimator stateEffectAnimator2 = new StateEffectAnimator(this, null, Repository.FUNC_REQUEST_FOCUS, COUIContextUtil.getAttrColor(context, com.android.systemui.R.attr.couiColorFocus));
        this.mFocusAnimator = stateEffectAnimator2;
        stateEffectAnimator.setSpringBounce(0.0f);
        stateEffectAnimator.setSpringResponse(0.3f);
        stateEffectAnimator2.setSpringBounce(0.0f);
        stateEffectAnimator2.setSpringResponse(0.3f);
    }

    public static int getMaskRippleRadiusByType(int i, Context context) {
        if (i == 0) {
            return context.getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.icon_ripple_bg_radius);
        }
        if (i == 1) {
            return context.getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.checkbox_ripple_bg_radius);
        }
        COUILog.e("COUIMaskRippleDrawable", "wrong mask type!");
        return 0;
    }

    private void setRadiusCompat(int i) {
        setRadius(i);
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.mDrawableStateManager.mDrawableEnabled) {
            if (this.mRippleMaskType == 1) {
                canvas.save();
                Path path = this.mMaskPath;
                if (path != null) {
                    canvas.clipPath(path);
                } else {
                    Rect bounds = getBounds();
                    float fMax = Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f;
                    this.mClipPath.reset();
                    this.mClipPath.addRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, Path.Direction.CCW);
                    canvas.clipPath(this.mClipPath);
                }
            }
            if (this.mHoverAnimator.getCurrentMaskColor() != 0) {
                this.mPaint.setColor(this.mHoverAnimator.getCurrentMaskColor());
                drawPathOrRect(canvas);
            }
            if (this.mFocusAnimator.getCurrentMaskColor() != 0) {
                this.mPaint.setColor(this.mFocusAnimator.getCurrentMaskColor());
                drawPathOrRect(canvas);
            }
            super.draw(canvas);
            if (this.mRippleMaskType == 1) {
                canvas.restore();
            }
        }
    }

    public final void drawPathOrRect(Canvas canvas) {
        int i = this.mRippleMaskType;
        if (i == 0) {
            canvas.drawCircle(this.mHostBounds.centerX(), this.mHostBounds.centerY(), this.mRadius, this.mPaint);
            return;
        }
        if (i == 1) {
            Path path = this.mMaskPath;
            if (path != null) {
                canvas.drawPath(path, this.mPaint);
                return;
            }
            Rect bounds = getBounds();
            float fMax = Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f;
            canvas.drawRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, this.mPaint);
        }
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        this.mDrawableStateManager.onStateChange(iArr);
        return false;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void onViewStateChanged(int i) {
        if (this.mDrawableStateManager.isEnabled()) {
            if (i == 16842908 && !this.mDrawableStateManager.isStateLocked(R.attr.state_focused)) {
                this.mFocusAnimator.animateToProgress(this.mDrawableStateManager.isFocused() ? 10000.0f : 0.0f, this.mAnimateEnabled);
                return;
            }
            if (i == 16843623 && !this.mDrawableStateManager.isStateLocked(R.attr.state_hovered)) {
                StateEffectAnimator stateEffectAnimator = this.mHoverAnimator;
                DrawableStateManager drawableStateManager = this.mDrawableStateManager;
                stateEffectAnimator.animateToProgress((drawableStateManager.STATE_MAP.get(R.attr.state_hovered) & drawableStateManager.mStateFlag) != 0 ? 10000.0f : 0.0f, this.mAnimateEnabled);
            } else if (i == 16842919) {
                DrawableStateManager drawableStateManager2 = this.mDrawableStateManager;
                int i2 = drawableStateManager2.STATE_MAP.get(R.attr.state_pressed) & drawableStateManager2.mStateFlag;
                DrawableStateManager drawableStateManager3 = this.mDrawableStateManager;
                if (i2 != 0) {
                    int[] iArr = PRESS_ENTERED_STATE_SET;
                    iArr[0] = drawableStateManager3.isEnabled() ? 16842910 : -16842910;
                    super.onStateChange(iArr);
                } else {
                    int[] iArr2 = PRESS_EXITED_STATE_SET;
                    iArr2[0] = drawableStateManager3.isEnabled() ? 16842910 : -16842910;
                    super.onStateChange(iArr2);
                }
                invalidateSelf();
            }
        }
    }

    @Override // com.coui.appcompat.state.IStateEffect
    public final void refresh(Context context) {
        this.mHoverAnimator.setEndMaskColor(COUIContextUtil.getAttrColor(context, com.android.systemui.R.attr.couiColorHover));
        this.mFocusAnimator.setEndMaskColor(COUIContextUtil.getAttrColor(context, com.android.systemui.R.attr.couiColorFocus));
        setColor(ColorStateList.valueOf(COUIContextUtil.getAttrColor(context, com.android.systemui.R.attr.couiColorPress)));
    }

    @Override // com.coui.appcompat.state.IStateEffect
    public final void reset() {
        this.mHoverAnimator.animateToProgress(0.0f, false);
        this.mFocusAnimator.animateToProgress(0.0f, false);
    }

    @Override // com.coui.appcompat.state.RippleStatefulDrawable, com.coui.appcompat.state.IStateEffect
    public void setAnimateEnabled(boolean z) {
        this.mAnimateEnabled = z;
    }

    public void setCircleRippleMask(int i) {
        if (i < 0) {
            COUILog.e("COUIMaskRippleDrawable", "radius should larger than 0!");
            return;
        }
        this.mRippleMaskType = 0;
        setRadiusCompat(i);
        this.mRadius = i;
    }

    public final void setCustomRippleMask() {
        this.mRippleMaskType = 1;
        setRadiusCompat(-1);
    }

    public void setMaskPath(Path path) {
        this.mMaskPath = path;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setStateLocked(int i, boolean z, boolean z2, boolean z3) {
        this.mDrawableStateManager.setStateLocked(i, z, z2, z3);
        if (i == 16842919) {
            COUILog.w("COUIMaskRippleDrawable", "Lock state press in COUIMaskRippleDrawable is not allowed!");
        }
        if (i == 16843623) {
            this.mHoverAnimator.animateToProgress(z2 ? 10000.0f : 0.0f, z3);
        }
        if (i == 16842908) {
            this.mFocusAnimator.animateToProgress(z2 ? 10000.0f : 0.0f, z3);
        }
    }
}
