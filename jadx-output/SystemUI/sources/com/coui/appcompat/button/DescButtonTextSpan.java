package com.coui.appcompat.button;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DescButtonTextSpan extends ReplacementSpan {
    public TextPaint mDescPaint;
    public String mDescText;
    public int mDescTextWidth;
    public boolean mIsRtl;
    public String mText;
    public TextPaint mTextPaint;
    public int mTextWidth;
    public int mTopMargin;

    private int getEmptyWidth() {
        return ((int) this.mTextPaint.measureText(" ")) / 2;
    }

    private int getStartText() {
        return Math.abs(this.mTextWidth - this.mDescTextWidth) / 2;
    }

    public static String getSubStringByWidth(String str, int i, TextPaint textPaint) {
        return (TextUtils.isEmpty(str) || i < 0) ? "" : StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, i).setMaxLines(1).setEllipsize(TextUtils.TruncateAt.END).build().getText().toString();
    }

    private int getWidth() {
        if (TextUtils.isEmpty(this.mDescText) || TextUtils.isEmpty(this.mText)) {
            return 0;
        }
        return Math.max(this.mDescTextWidth, this.mTextWidth);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Paint.FontMetricsInt fontMetricsInt = this.mDescPaint.getFontMetricsInt();
        Paint.FontMetricsInt fontMetricsInt2 = this.mTextPaint.getFontMetricsInt();
        int i6 = fontMetricsInt.descent;
        int i7 = fontMetricsInt.ascent;
        int i8 = fontMetricsInt.leading;
        int i9 = i4 - ((((i6 - i7) + i8) + this.mTopMargin) / 2);
        int iAbs = Math.abs(i7) + fontMetricsInt2.bottom + i9 + i8 + this.mTopMargin;
        int emptyWidth = getEmptyWidth();
        int startText = getStartText();
        if (this.mIsRtl) {
            emptyWidth = -emptyWidth;
        }
        float f2 = f - emptyWidth;
        int i10 = this.mTextWidth;
        int i11 = this.mDescTextWidth;
        String str = this.mText;
        if (i10 > i11) {
            canvas.drawText(str, f2, i9, this.mTextPaint);
            canvas.drawText(this.mDescText, f2 + startText, iAbs, this.mDescPaint);
        } else {
            canvas.drawText(str, startText + f2, i9, this.mTextPaint);
            canvas.drawText(this.mDescText, f2, iAbs, this.mDescPaint);
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return getWidth();
    }
}
