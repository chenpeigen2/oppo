package com.coui.appcompat.progressbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.android.systemui.R;
import com.support.progressbar.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIHorizontalProgressBar extends ProgressBar {
    public static final int DEFAULT_BACKGROUND_COLOR = Color.argb(12, 0, 0, 0);
    public static final int DEFAULT_PROGRESS_COLOR = Color.parseColor("#FF2AD181");
    public static final int[] mAttrArray = {R.attr.couiSeekBarProgressColorDisabled};
    public ColorStateList mBackgroundColor;
    public final RectF mBackgroundRect;
    public final boolean mNeedRadius;
    public final Paint mPaint;
    public final Path mPath;
    public ColorStateList mProgressColor;
    public final Path mProgressPath;
    public final RectF mProgressRect;
    public int mRadius;

    public COUIHorizontalProgressBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Paint paint = new Paint();
        this.mPaint = paint;
        this.mBackgroundRect = new RectF();
        this.mProgressRect = new RectF();
        this.mRadius = Integer.MAX_VALUE;
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(mAttrArray);
        typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIHorizontalProgressBar, i, i2);
        this.mBackgroundColor = typedArrayObtainStyledAttributes2.getColorStateList(0);
        this.mProgressColor = typedArrayObtainStyledAttributes2.getColorStateList(1);
        this.mNeedRadius = typedArrayObtainStyledAttributes2.getBoolean(2, true);
        typedArrayObtainStyledAttributes2.recycle();
        paint.setDither(true);
        paint.setAntiAlias(true);
        setLayerType(1, paint);
        this.mPath = new Path();
        this.mProgressPath = new Path();
    }

    public final boolean isLayoutRtl() {
        return getLayoutDirection() == 1;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        this.mProgressPath.reset();
        this.mPath.reset();
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        Paint paint = this.mPaint;
        ColorStateList colorStateList = this.mBackgroundColor;
        int colorForState = DEFAULT_BACKGROUND_COLOR;
        if (colorStateList != null) {
            colorForState = colorStateList.getColorForState(getDrawableState(), colorForState);
        }
        paint.setColor(colorForState);
        this.mBackgroundRect.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        Path path = this.mPath;
        RectF rectF = this.mBackgroundRect;
        float f = this.mRadius;
        Path.Direction direction = Path.Direction.CCW;
        path.addRoundRect(rectF, f, f, direction);
        canvas.clipPath(this.mPath);
        RectF rectF2 = this.mBackgroundRect;
        float f2 = this.mRadius;
        canvas.drawRoundRect(rectF2, f2, f2, this.mPaint);
        float progress = getProgress() / getMax();
        if (isLayoutRtl()) {
            this.mProgressRect.set(Math.round((getWidth() - getPaddingRight()) - (progress * width)), getPaddingTop(), r1 + width, getHeight() - getPaddingBottom());
        } else {
            this.mProgressRect.set(Math.round(getPaddingLeft() - ((1.0f - progress) * width)), getPaddingTop(), r1 + width, getHeight() - getPaddingBottom());
        }
        Paint paint2 = this.mPaint;
        ColorStateList colorStateList2 = this.mProgressColor;
        int colorForState2 = DEFAULT_PROGRESS_COLOR;
        if (colorStateList2 != null) {
            colorForState2 = colorStateList2.getColorForState(getDrawableState(), colorForState2);
        }
        paint2.setColor(colorForState2);
        this.mProgressPath.addRoundRect(this.mProgressRect, this.mRadius, 0.0f, direction);
        this.mProgressPath.op(this.mPath, Path.Op.INTERSECT);
        canvas.drawPath(this.mProgressPath, this.mPaint);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int paddingRight = (i - getPaddingRight()) - getPaddingLeft();
        int paddingTop = (i2 - getPaddingTop()) - getPaddingBottom();
        if (this.mNeedRadius) {
            this.mRadius = paddingRight >= paddingTop ? paddingTop / 2 : paddingRight / 2;
        } else {
            this.mRadius = 0;
        }
    }

    public void setBackgroundColor(ColorStateList colorStateList) {
        this.mBackgroundColor = colorStateList;
    }

    public void setProgressColor(ColorStateList colorStateList) {
        this.mProgressColor = colorStateList;
    }

    public COUIHorizontalProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiHorizontalProgressBarStyle);
    }

    public COUIHorizontalProgressBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.COUIProgressHorizontal);
    }

    public COUIHorizontalProgressBar(Context context) {
        this(context, null);
    }
}
