package com.oplus.systemui.keyguard.wallpaper.pictorial.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.oplus.systemui.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class IconImageView extends AppCompatImageView {
    public float mHeight;
    public int mLeftBottomRadius;
    public int mLeftTopRadius;
    public int mRadius;
    public int mRightBottomRadius;
    public int mRightTopRadius;
    public float mWidth;

    public IconImageView(Context context) {
        this(context, null);
        init(context, null);
    }

    public final void init(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Icon_Round_Image_View);
        this.mRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
        this.mLeftTopRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.mRightTopRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, 0);
        this.mRightBottomRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        this.mLeftBottomRadius = dimensionPixelOffset;
        if (this.mLeftTopRadius == 0) {
            this.mLeftTopRadius = this.mRadius;
        }
        if (this.mRightTopRadius == 0) {
            this.mRightTopRadius = this.mRadius;
        }
        if (this.mRightBottomRadius == 0) {
            this.mRightBottomRadius = this.mRadius;
        }
        if (dimensionPixelOffset == 0) {
            this.mLeftBottomRadius = this.mRadius;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        int iMax = Math.max(this.mRightTopRadius, this.mRightBottomRadius) + Math.max(this.mLeftTopRadius, this.mLeftBottomRadius);
        int iMax2 = Math.max(this.mLeftBottomRadius, this.mRightBottomRadius) + Math.max(this.mLeftTopRadius, this.mRightTopRadius);
        if (this.mWidth >= iMax && this.mHeight > iMax2) {
            Path path = new Path();
            path.moveTo(this.mLeftTopRadius, 0.0f);
            path.lineTo(this.mWidth - this.mRightTopRadius, 0.0f);
            float f = this.mWidth;
            path.quadTo(f, 0.0f, f, this.mRightTopRadius);
            path.lineTo(this.mWidth, this.mHeight - this.mRightBottomRadius);
            float f2 = this.mWidth;
            float f3 = this.mHeight;
            path.quadTo(f2, f3, f2 - this.mRightBottomRadius, f3);
            path.lineTo(this.mLeftBottomRadius, this.mHeight);
            float f4 = this.mHeight;
            path.quadTo(0.0f, f4, 0.0f, f4 - this.mLeftBottomRadius);
            path.lineTo(0.0f, this.mLeftTopRadius);
            path.quadTo(0.0f, 0.0f, this.mLeftTopRadius, 0.0f);
            canvas.clipPath(path);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mWidth = getWidth();
        this.mHeight = getHeight();
    }

    public IconImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        init(context, attributeSet);
    }

    public IconImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }
}
