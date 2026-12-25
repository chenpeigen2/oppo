package com.coui.appcompat.cardview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RoundRectDrawable extends Drawable {
    public ColorStateList mBackground;
    public final RectF mBoundsF;
    public final Rect mBoundsI;
    public float mCardRoundCornerRadius;
    public float mPadding;
    public float mRadius;
    public ColorStateList mTint;
    public PorterDuffColorFilter mTintFilter;
    public float mWeight;
    public boolean mInsetForPadding = false;
    public boolean mInsetForRadius = true;
    public PorterDuff.Mode mTintMode = PorterDuff.Mode.SRC_IN;
    public final Paint mPaint = new Paint(5);

    public RoundRectDrawable(ColorStateList colorStateList, float f, float f2, float f3) {
        this.mRadius = f;
        this.mWeight = f2;
        this.mCardRoundCornerRadius = f3;
        setBackground(colorStateList);
        this.mBoundsF = new RectF();
        this.mBoundsI = new Rect();
        RoundCornerUtil.isVersionSupport();
    }

    private Context getContextFromCallback() {
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private void setBackground(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.mBackground = colorStateList;
        this.mPaint.setColor(colorStateList.getColorForState(getState(), this.mBackground.getDefaultColor()));
    }

    public final PorterDuffColorFilter createTintFilter(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        Paint paint = this.mPaint;
        if (this.mTintFilter == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.mTintFilter);
            z = true;
        }
        canvas.drawColor(paint.getColor());
        if (z) {
            paint.setColorFilter(null);
        }
    }

    public float getCardRoundCornerRadius() {
        return this.mCardRoundCornerRadius;
    }

    public ColorStateList getColor() {
        return this.mBackground;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        if (RoundCornerUtil.getSmoothStyleType() >= 1 && this.mCardRoundCornerRadius != 0.0f) {
            OplusOutlineAdapter oplusOutlineAdapter = new OplusOutlineAdapter(outline, 1);
            if (COUIVersionUtil.getOSVersionCode() <= 37) {
                oplusOutlineAdapter.setSmoothRoundRect(this.mBoundsI, this.mCardRoundCornerRadius);
                return;
            }
            Context contextFromCallback = getContextFromCallback();
            Rect rect = this.mBoundsI;
            if (contextFromCallback != null) {
                oplusOutlineAdapter.setSmoothRoundRect(rect, RoundCornerUtil.getRoundCornerForOS17(contextFromCallback, (int) this.mCardRoundCornerRadius), 3.0f);
                return;
            } else {
                oplusOutlineAdapter.setSmoothRoundRect(rect, this.mCardRoundCornerRadius);
                return;
            }
        }
        if ((RoundCornerUtil.getSmoothStyleType() == 0 && this.mRadius != 0.0f && this.mWeight != 0.0f) || (RoundCornerUtil.getSmoothStyleType() == 1 && this.mCardRoundCornerRadius == 0.0f && this.mRadius != 0.0f && this.mWeight != 0.0f)) {
            new OplusOutline(outline).setSmoothRoundRect(this.mBoundsI, this.mRadius, this.mWeight);
            return;
        }
        Rect rect2 = this.mBoundsI;
        float f = this.mCardRoundCornerRadius;
        if (f == 0.0f) {
            f = this.mRadius;
        }
        outline.setRoundRect(rect2, f);
    }

    public float getPadding() {
        return this.mPadding;
    }

    public float getRadius() {
        return this.mRadius;
    }

    public float getWeight() {
        return this.mWeight;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.mTint;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.mBackground;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        updateBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.mBackground;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z = colorForState != this.mPaint.getColor();
        if (z) {
            this.mPaint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.mTint;
        if (colorStateList2 == null || (mode = this.mTintMode) == null) {
            return z;
        }
        this.mTintFilter = createTintFilter(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mPaint.setAlpha(i);
    }

    public void setCardRoundCornerRadius(float f) {
        if (f == this.mCardRoundCornerRadius) {
            return;
        }
        this.mCardRoundCornerRadius = f;
        updateBounds(null);
        invalidateSelf();
    }

    public void setColor(ColorStateList colorStateList) {
        setBackground(colorStateList);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }

    public void setRadius(float f) {
        if (f == this.mRadius) {
            return;
        }
        this.mRadius = f;
        updateBounds(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.mTint = colorStateList;
        this.mTintFilter = createTintFilter(colorStateList, this.mTintMode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.mTintMode = mode;
        this.mTintFilter = createTintFilter(this.mTint, mode);
        invalidateSelf();
    }

    public void setWeight(float f) {
        if (f == this.mWeight) {
            return;
        }
        this.mWeight = f;
        updateBounds(null);
        invalidateSelf();
    }

    public final void updateBounds(Rect rect) {
        float f;
        if (rect == null) {
            rect = getBounds();
        }
        this.mBoundsF.set(rect.left, rect.top, rect.right, rect.bottom);
        this.mBoundsI.set(rect);
        if (this.mInsetForPadding) {
            float f2 = this.mPadding;
            float f3 = this.mRadius;
            boolean z = this.mInsetForRadius;
            if (z) {
                f = (float) (((1.0d - RoundRectDrawableWithShadow.COS_45) * f3) + (1.5f * f2));
            } else {
                int i = RoundRectDrawableWithShadow.$r8$clinit;
                f = 1.5f * f2;
            }
            if (z) {
                f2 = (float) (((1.0d - RoundRectDrawableWithShadow.COS_45) * f3) + f2);
            }
            this.mBoundsI.inset((int) Math.ceil(f2), (int) Math.ceil(f));
            this.mBoundsF.set(this.mBoundsI);
        }
    }
}
