package com.oplus.systemui.keyguard.wallpaper.pictorial.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.oplus.systemui.R$styleable;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class GeneralFontVariationMoreTextView extends AppCompatTextView {
    public Bitmap mBackgroundBitmap;
    public Canvas mBackgroundCanvas;
    public final Paint mBackgroundPaint;
    public RectF mBackgroundRect;
    public Bitmap mTextBitmap;
    public Canvas mTextCanvas;
    public final Paint mTextPaint;

    public GeneralFontVariationMoreTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.GeneralFontVariationMoreTextView);
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.mTextPaint = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.mTextPaint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.mBackgroundPaint = paint2;
        paint2.setColor(color);
        this.mBackgroundPaint.setAntiAlias(true);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(this.mTextCanvas);
        float height = getHeight() >> 1;
        this.mBackgroundCanvas.drawRoundRect(this.mBackgroundRect, height, height, this.mBackgroundPaint);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null);
        canvas.drawBitmap(this.mBackgroundBitmap, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(this.mTextBitmap, 0.0f, 0.0f, this.mTextPaint);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        try {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            this.mBackgroundBitmap = Bitmap.createBitmap(i, i2, config);
            this.mBackgroundCanvas = new Canvas(this.mBackgroundBitmap);
            this.mTextBitmap = Bitmap.createBitmap(i, i2, config);
            this.mTextCanvas = new Canvas(this.mTextBitmap);
        } catch (IllegalArgumentException unused) {
            KgdLogUtil.i("GeneralFontVariationMoreTextView", "width and height must be > 0");
        }
        this.mBackgroundRect = new RectF(0.0f, 0.0f, getWidth(), getHeight());
    }

    public GeneralFontVariationMoreTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public GeneralFontVariationMoreTextView(Context context) {
        this(context, null);
    }
}
