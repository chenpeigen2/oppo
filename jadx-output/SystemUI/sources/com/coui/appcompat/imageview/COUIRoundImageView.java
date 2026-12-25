package com.coui.appcompat.imageview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.material3.carousel.KeylinesKt$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.roundRect.COUIRoundRectUtil;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.support.appcompat.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class COUIRoundImageView extends AppCompatImageView {
    public Bitmap mBitmap;
    public int mBitmapHeight;
    public final Paint mBitmapPaint;
    public BitmapShader mBitmapShader;
    public int mBitmapWidth;
    public Paint mBorderPaint;
    public int mBorderRadius;
    public final RectF mBorderRect;
    public final int mBorderWidth;
    public final Context mContext;
    public Drawable mDrawable;
    public boolean mHasBorder;
    public final Matrix mMatrix;
    public RectF mOutBorderRect;
    public final Paint mOutCircle;
    public float mRadius;
    public RectF mRoundRect;
    public float mScale;
    public Bitmap mShadowBitmap;
    public BitmapShader mShadowBitmapShader;
    public int mShadowBorderWidth;
    public final Drawable mShadowDrawable;
    public final int mShadowDrawableHeight;
    public final int mShadowDrawableWidth;
    public final RectF mShadowInsideRect;
    public final int mSourceDrawableHeight;
    public final int mSourceDrawableWidth;
    public int mType;
    public int mWidth;

    public COUIRoundImageView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.mShadowInsideRect = new RectF();
        this.mBorderRect = new RectF();
        this.mBorderWidth = 2;
        if (attributeSet != null) {
            attributeSet.getStyleAttribute();
        }
        this.mMatrix = new Matrix();
        this.mContext = context;
        Paint paint = new Paint();
        this.mBitmapPaint = paint;
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        initBorderPaint();
        Paint paint2 = new Paint();
        this.mOutCircle = paint2;
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(2.0f);
        paint2.setStyle(Paint.Style.STROKE);
        Drawable drawable = context.getResources().getDrawable(R.drawable.coui_round_image_view_shadow);
        this.mShadowDrawable = drawable;
        this.mShadowDrawableWidth = drawable.getIntrinsicWidth();
        this.mShadowDrawableHeight = drawable.getIntrinsicHeight();
        int dimension = (int) context.getResources().getDimension(R.dimen.coui_roundimageView_src_width);
        this.mSourceDrawableWidth = dimension;
        this.mSourceDrawableHeight = dimension;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIRoundImageView);
        this.mBorderRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, (int) TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics()));
        this.mType = typedArrayObtainStyledAttributes.getInt(4, 0);
        this.mHasBorder = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.getBoolean(2, true);
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(3, getResources().getColor(R.color.coui_roundimageview_outcircle_color_dark)));
        initShadow();
        setupShader(getDrawable());
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setupShader(Drawable drawable) {
        Bitmap bitmap;
        Drawable drawable2 = getDrawable();
        this.mDrawable = drawable2;
        if (drawable2 == null || drawable == null) {
            return;
        }
        if (drawable2 != drawable) {
            this.mDrawable = drawable;
        }
        this.mBitmapWidth = this.mDrawable.getIntrinsicWidth();
        this.mBitmapHeight = this.mDrawable.getIntrinsicHeight();
        Drawable drawable3 = this.mDrawable;
        if (drawable3 instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) drawable3).getBitmap();
        } else {
            int iMax = Math.max(1, drawable3.getIntrinsicHeight());
            int iMax2 = Math.max(1, drawable3.getIntrinsicWidth());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax2, iMax, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable3.setBounds(0, 0, iMax2, iMax);
            drawable3.draw(canvas);
            bitmap = bitmapCreateBitmap;
        }
        this.mBitmap = bitmap;
        if (this.mType == 2) {
            this.mMatrix.reset();
            float f = (this.mSourceDrawableWidth * 1.0f) / this.mBitmapWidth;
            float f2 = (this.mSourceDrawableHeight * 1.0f) / this.mBitmapHeight;
            if (f <= 1.0f) {
                f = 1.0f;
            }
            float fMax = Math.max(f, f2 > 1.0f ? f2 : 1.0f);
            float f3 = (this.mSourceDrawableWidth - (this.mBitmapWidth * fMax)) * 0.5f;
            float f4 = (this.mSourceDrawableHeight - (this.mBitmapHeight * fMax)) * 0.5f;
            this.mMatrix.setScale(fMax, fMax);
            float f5 = this.mShadowBorderWidth / 2.0f;
            this.mMatrix.postTranslate(((int) (f3 + 0.5f)) + f5, f5 + ((int) (f4 + 0.5f)));
            Bitmap bitmap2 = this.mBitmap;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
            this.mShadowBitmapShader = bitmapShader;
            bitmapShader.setLocalMatrix(this.mMatrix);
            this.mBitmapPaint.setShader(this.mShadowBitmapShader);
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.mShadowDrawableWidth, this.mShadowDrawableHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            this.mBorderRadius = this.mSourceDrawableWidth / 2;
            COUIRoundRectUtil cOUIRoundRectUtil = COUIRoundRectUtil.getInstance();
            RectF rectF = this.mShadowInsideRect;
            float f6 = this.mBorderRadius;
            Path path = cOUIRoundRectUtil.mPath;
            COUIShapePath.getRoundRectPath(path, rectF, f6);
            canvas2.drawPath(path, this.mBitmapPaint);
            this.mShadowDrawable.setBounds(0, 0, this.mShadowDrawableWidth, this.mShadowDrawableHeight);
            this.mShadowDrawable.draw(canvas2);
            this.mShadowBitmap = bitmapCreateBitmap2;
            this.mShadowBitmapShader = new BitmapShader(this.mShadowBitmap, tileMode, tileMode);
        }
        Bitmap bitmap3 = this.mBitmap;
        if (bitmap3 == null || bitmap3.isRecycled()) {
            return;
        }
        Bitmap bitmap4 = this.mBitmap;
        Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
        this.mBitmapShader = new BitmapShader(bitmap4, tileMode2, tileMode2);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.mDrawable != null) {
            this.mDrawable.setState(getDrawableState());
            setupShader(this.mDrawable);
            invalidate();
        }
    }

    public final void initBorderPaint() {
        Paint paint = new Paint();
        this.mBorderPaint = paint;
        paint.setStrokeWidth(this.mBorderWidth);
        this.mBorderPaint.setStyle(Paint.Style.STROKE);
        this.mBorderPaint.setAntiAlias(true);
        this.mBorderPaint.setColor(getResources().getColor(R.color.coui_border));
    }

    public final void initShadow() {
        this.mBorderRect.set(0.0f, 0.0f, this.mShadowDrawableWidth, this.mShadowDrawableHeight);
        this.mShadowBorderWidth = this.mShadowDrawableWidth - this.mSourceDrawableWidth;
        this.mShadowInsideRect.set(this.mBorderRect);
        RectF rectF = this.mShadowInsideRect;
        int i = this.mShadowBorderWidth;
        rectF.inset(i / 2, i / 2);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        float fM;
        float fM2;
        this.mScale = 1.0f;
        Bitmap bitmap = this.mBitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            int i = this.mType;
            if (i == 0) {
                this.mScale = (this.mWidth * 1.0f) / Math.min(this.mBitmap.getWidth(), this.mBitmap.getHeight());
            } else if (i == 1) {
                this.mScale = Math.max((getWidth() * 1.0f) / this.mBitmap.getWidth(), (getHeight() * 1.0f) / this.mBitmap.getHeight());
            } else if (i == 2) {
                this.mScale = Math.max((getWidth() * 1.0f) / this.mShadowDrawableWidth, (getHeight() * 1.0f) / this.mShadowDrawableHeight);
                this.mMatrix.reset();
                Matrix matrix = this.mMatrix;
                float f = this.mScale;
                matrix.setScale(f, f);
                this.mShadowBitmapShader.setLocalMatrix(this.mMatrix);
                this.mBitmapPaint.setShader(this.mShadowBitmapShader);
                canvas.drawRect(this.mRoundRect, this.mBitmapPaint);
                return;
            }
            if (getWidth() < this.mBitmap.getWidth() * this.mScale) {
                fM = KeylinesKt$$ExternalSyntheticOutline0.m(this.mBitmap.getWidth(), this.mScale, getWidth(), 2.0f);
            } else {
                fM = 0.0f;
            }
            if (getHeight() < this.mBitmap.getHeight() * this.mScale) {
                fM2 = KeylinesKt$$ExternalSyntheticOutline0.m(this.mBitmap.getHeight(), this.mScale, getHeight(), 2.0f);
            } else {
                fM2 = 0.0f;
            }
            Matrix matrix2 = this.mMatrix;
            float f2 = this.mScale;
            matrix2.setScale(f2, f2);
            this.mMatrix.postTranslate(fM, fM2);
            BitmapShader bitmapShader = this.mBitmapShader;
            if (bitmapShader != null) {
                bitmapShader.setLocalMatrix(this.mMatrix);
                this.mBitmapPaint.setShader(this.mBitmapShader);
            }
        }
        int i2 = this.mType;
        if (i2 == 0) {
            boolean z = this.mHasBorder;
            float f3 = this.mRadius;
            Paint paint = this.mBitmapPaint;
            if (!z) {
                canvas.drawCircle(f3, f3, f3, paint);
                return;
            }
            canvas.drawCircle(f3, f3, f3, paint);
            float f4 = this.mRadius;
            canvas.drawCircle(f4, f4, f4 - 0.5f, this.mOutCircle);
            return;
        }
        if (i2 == 1) {
            if (this.mRoundRect == null) {
                this.mRoundRect = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            }
            if (this.mOutBorderRect == null) {
                float f5 = this.mBorderWidth / 2.0f;
                this.mOutBorderRect = new RectF(f5, f5, getWidth() - (this.mBorderWidth / 2.0f), getHeight() - (this.mBorderWidth / 2.0f));
            }
            if (!this.mHasBorder) {
                COUIRoundRectUtil cOUIRoundRectUtil = COUIRoundRectUtil.getInstance();
                RectF rectF = this.mRoundRect;
                float f6 = this.mBorderRadius;
                Path path = cOUIRoundRectUtil.mPath;
                COUIShapePath.getRoundRectPath(path, rectF, f6);
                canvas.drawPath(path, this.mBitmapPaint);
                return;
            }
            COUIRoundRectUtil cOUIRoundRectUtil2 = COUIRoundRectUtil.getInstance();
            RectF rectF2 = this.mRoundRect;
            float f7 = this.mBorderRadius;
            Path path2 = cOUIRoundRectUtil2.mPath;
            COUIShapePath.getRoundRectPath(path2, rectF2, f7);
            canvas.drawPath(path2, this.mBitmapPaint);
            COUIRoundRectUtil cOUIRoundRectUtil3 = COUIRoundRectUtil.getInstance();
            Path path3 = cOUIRoundRectUtil3.mPath;
            COUIShapePath.getRoundRectPath(path3, this.mOutBorderRect, this.mBorderRadius - (this.mBorderWidth / 2.0f));
            canvas.drawPath(path3, this.mOutCircle);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mType == 0) {
            int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
            if (iMin == 0) {
                iMin = this.mWidth;
            }
            this.mWidth = iMin;
            this.mRadius = iMin / 2.0f;
            setMeasuredDimension(iMin, iMin);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = this.mType;
        if (i5 == 1 || i5 == 2) {
            this.mRoundRect = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            float f = this.mBorderWidth / 2.0f;
            this.mOutBorderRect = new RectF(f, f, getWidth() - (this.mBorderWidth / 2.0f), getHeight() - (this.mBorderWidth / 2.0f));
        }
    }

    public void setBorderRectRadius(int i) {
        this.mBorderRadius = i;
        invalidate();
    }

    public void setHasBorder(boolean z) {
        this.mHasBorder = z;
    }

    public void setHasDefaultPic(boolean z) {
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        setupShader(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        setupShader(AppCompatResources.getDrawable(this.mContext, i));
    }

    public void setOutCircleColor(int i) {
        this.mOutCircle.setColor(i);
        invalidate();
    }

    public void setType(int i) {
        if (this.mType != i) {
            this.mType = i;
            if (i == 0) {
                int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
                if (iMin == 0) {
                    iMin = this.mWidth;
                }
                this.mWidth = iMin;
                this.mRadius = iMin / 2.0f;
            }
            invalidate();
        }
    }

    public COUIRoundImageView(Context context) {
        super(context);
        this.mShadowInsideRect = new RectF();
        this.mBorderRect = new RectF();
        this.mBorderWidth = 2;
        this.mMatrix = new Matrix();
        this.mContext = context;
        Paint paint = new Paint();
        this.mBitmapPaint = paint;
        paint.setAntiAlias(true);
        initBorderPaint();
        Paint paint2 = new Paint();
        this.mOutCircle = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(getResources().getColor(R.color.coui_roundimageview_outcircle_color));
        paint2.setStrokeWidth(1.0f);
        paint2.setStyle(Paint.Style.STROKE);
        this.mType = 0;
        this.mWidth = getResources().getDimensionPixelSize(R.dimen.coui_roundimageview_default_radius);
        setupShader(getDrawable());
    }

    public COUIRoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mShadowInsideRect = new RectF();
        this.mBorderRect = new RectF();
        this.mBorderWidth = 2;
        initShadow();
    }
}
