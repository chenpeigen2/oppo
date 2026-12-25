package com.coui.appcompat.state;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import com.android.systemui.R;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.flashback.base.Repository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class COUIStrokeDrawable extends StatefulDrawable {
    public boolean mAnimateEnabled;
    public final Path mClipPath;
    public final StateEffectAnimator mFocusAnimator;
    public float mRadiusX;
    public float mRadiusY;
    public final Paint mStrokePaint;
    public Path mStrokePath;
    public RectF mStrokeRect;
    public int mStrokeType;

    public COUIStrokeDrawable(Context context) {
        super("COUIStrokeDrawable");
        Paint paint = new Paint(1);
        this.mStrokePaint = paint;
        this.mClipPath = new Path();
        this.mAnimateEnabled = true;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(context.getResources().getDimensionPixelOffset(R.dimen.default_focus_stroke_radius) * 2);
        StateEffectAnimator stateEffectAnimator = new StateEffectAnimator(this, null, Repository.FUNC_REQUEST_FOCUS, COUIContextUtil.getAttrColor(context, R.attr.couiColorFocusOutline));
        this.mFocusAnimator = stateEffectAnimator;
        stateEffectAnimator.setSpringBounce(0.0f);
        stateEffectAnimator.setSpringResponse(0.3f);
        this.mStrokeType = 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (!this.mDrawableStateManager.mDrawableEnabled || this.mFocusAnimator.getCurrentMaskColor() == 0) {
            return;
        }
        this.mStrokePaint.setColor(this.mFocusAnimator.getCurrentMaskColor());
        canvas.save();
        Path path = this.mStrokePath;
        if (path != null) {
            if (this.mStrokeType == 1) {
                canvas.clipPath(path);
            } else {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
            }
            canvas.drawPath(this.mStrokePath, this.mStrokePaint);
        } else if (this.mStrokeRect != null) {
            this.mClipPath.reset();
            this.mClipPath.addRoundRect(this.mStrokeRect, this.mRadiusX, this.mRadiusY, Path.Direction.CCW);
            int i = this.mStrokeType;
            Path path2 = this.mClipPath;
            if (i == 1) {
                canvas.clipPath(path2);
            } else {
                canvas.clipPath(path2, Region.Op.DIFFERENCE);
            }
            canvas.drawPath(this.mClipPath, this.mStrokePaint);
        } else {
            Rect bounds = getBounds();
            float fMax = Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f;
            this.mClipPath.reset();
            this.mClipPath.addRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, Path.Direction.CCW);
            int i2 = this.mStrokeType;
            Path path3 = this.mClipPath;
            if (i2 == 1) {
                canvas.clipPath(path3);
            } else {
                canvas.clipPath(path3, Region.Op.DIFFERENCE);
            }
            canvas.drawPath(this.mClipPath, this.mStrokePaint);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void onViewStateChanged(int i) {
        if (i == 16842910 && !this.mDrawableStateManager.isEnabled()) {
            this.mFocusAnimator.animateToProgress(0.0f, false);
        } else if (this.mDrawableStateManager.isEnabled() && i == 16842908) {
            this.mFocusAnimator.animateToProgress(this.mDrawableStateManager.isFocused() ? 10000.0f : 0.0f, this.mAnimateEnabled);
        }
    }

    @Override // com.coui.appcompat.state.IStateEffect
    public final void refresh(Context context) {
        this.mFocusAnimator.setEndMaskColor(COUIContextUtil.getAttrColor(context, R.attr.couiColorFocusOutline));
    }

    @Override // com.coui.appcompat.state.IStateEffect
    public final void reset() {
        this.mFocusAnimator.animateToProgress(0.0f, false);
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
        this.mFocusAnimator.animateToProgress(0.0f, false);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setStateLocked(int i, boolean z, boolean z2, boolean z3) {
        this.mDrawableStateManager.setStateLocked(i, z, z2, z3);
        if (i == 16842908) {
            this.mFocusAnimator.animateToProgress(z2 ? 10000.0f : 0.0f, z3);
        }
    }

    public void setStatefulDrawableListener(StatefulDrawableListener statefulDrawableListener) {
    }

    public void setStrokePath(Path path) {
        this.mStrokePath = path;
    }

    public void setStrokeType(int i) {
        this.mStrokeType = i;
    }
}
