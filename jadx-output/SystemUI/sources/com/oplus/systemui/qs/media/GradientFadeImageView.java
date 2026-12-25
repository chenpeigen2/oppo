package com.oplus.systemui.qs.media;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.android.systemui.R;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class GradientFadeImageView extends AppCompatImageView {
    public static final Companion Companion = new Companion();
    public final int fadeHeightPx;
    private final Paint fadePaint;
    private LinearGradient gradientShader;
    public final float middlePos;
    private final PorterDuffXfermode xfermode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public GradientFadeImageView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        Paint paint = new Paint(1);
        this.fadePaint = paint;
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        this.xfermode = porterDuffXfermode;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.oplus_media_cover_image_gradient_height);
        this.fadeHeightPx = dimensionPixelSize;
        this.middlePos = dimensionPixelSize * 0.3f;
        paint.setXfermode(porterDuffXfermode);
        setLayerType(2, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.gradientShader == null) {
            super.onDraw(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(-2.0f, -2.0f, getWidth() + 2.0f, getHeight() + 2.0f, null);
        super.onDraw(canvas);
        canvas.drawRect(-2.0f, -2.0f, getWidth() + 2.0f, getHeight() + 2.0f, this.fadePaint);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float f = i2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{-16777216, -16777216, 0, 0}, new float[]{0.0f, (f - this.fadeHeightPx) / f, (f - this.middlePos) / f, 1.0f}, Shader.TileMode.CLAMP);
        this.gradientShader = linearGradient;
        this.fadePaint.setShader(linearGradient);
    }

    public GradientFadeImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ GradientFadeImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public GradientFadeImageView(Context context) {
        this(context, null, 0, 6, null);
    }
}
