package com.android.systemui.statusbar.notification.collection.coordinator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CenterAlignedImageSpan extends ImageSpan {
    public CenterAlignedImageSpan(Drawable drawable) {
        super(drawable);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable = getDrawable();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int iHeight = (((fontMetricsInt.ascent + fontMetricsInt.descent) / 2) + i4) - (drawable.getBounds().height() / 2);
        canvas.save();
        canvas.translate(f, iHeight);
        drawable.draw(canvas);
        canvas.restore();
    }
}
