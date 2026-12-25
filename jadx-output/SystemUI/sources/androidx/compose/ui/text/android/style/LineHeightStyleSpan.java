package androidx.compose.ui.text.android.style;

import android.graphics.Paint;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import androidx.compose.ui.text.style.LineHeightStyle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LineHeightStyleSpan implements android.text.style.LineHeightSpan {
    public final int endIndex;
    public int firstAscentDiff;
    public int lastDescentDiff;
    public final float lineHeight;
    public final int mode;
    public final int startIndex;
    public final float topRatio;
    public final boolean trimFirstLineTop;
    public final boolean trimLastLineBottom;
    public int firstAscent = Integer.MIN_VALUE;
    public int ascent = Integer.MIN_VALUE;
    public int descent = Integer.MIN_VALUE;
    public int lastDescent = Integer.MIN_VALUE;

    public LineHeightStyleSpan(float f, int i, int i2, boolean z, boolean z2, float f2, int i3) {
        this.lineHeight = f;
        this.startIndex = i;
        this.endIndex = i2;
        this.trimFirstLineTop = z;
        this.trimLastLineBottom = z2;
        this.topRatio = f2;
        this.mode = i3;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            InlineClassHelperKt.throwIllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        if (LineHeightStyleSpan_androidKt.lineHeight(fontMetricsInt) <= 0) {
            return;
        }
        boolean z = i == this.startIndex;
        boolean z2 = i2 == this.endIndex;
        if (z && z2 && this.trimFirstLineTop && this.trimLastLineBottom && this.mode != LineHeightStyle.Mode.Companion.m4444getTightlzQqcRY()) {
            return;
        }
        if (this.firstAscent == Integer.MIN_VALUE) {
            int iCeil = (int) Math.ceil(this.lineHeight);
            int iLineHeight = iCeil - LineHeightStyleSpan_androidKt.lineHeight(fontMetricsInt);
            int i5 = this.mode;
            LineHeightStyle.Mode.Companion companion = LineHeightStyle.Mode.Companion;
            if (i5 != companion.m4443getMinimumlzQqcRY() || iLineHeight > 0) {
                float fAbs = this.topRatio;
                if (fAbs == -1.0f) {
                    fAbs = Math.abs(fontMetricsInt.ascent) / LineHeightStyleSpan_androidKt.lineHeight(fontMetricsInt);
                }
                int iCeil2 = fontMetricsInt.descent + ((int) (iLineHeight <= 0 ? Math.ceil(iLineHeight * fAbs) : Math.ceil((1.0f - fAbs) * iLineHeight)));
                this.descent = iCeil2;
                this.ascent = iCeil2 - iCeil;
                if (this.mode == companion.m4442getFixedlzQqcRY() || iLineHeight >= 0) {
                    int i6 = this.trimFirstLineTop ? fontMetricsInt.ascent : this.ascent;
                    this.firstAscent = i6;
                    int i7 = this.trimLastLineBottom ? fontMetricsInt.descent : this.descent;
                    this.lastDescent = i7;
                    this.firstAscentDiff = fontMetricsInt.ascent - i6;
                    this.lastDescentDiff = i7 - fontMetricsInt.descent;
                } else if (this.mode == companion.m4444getTightlzQqcRY()) {
                    boolean z3 = this.trimFirstLineTop;
                    int i8 = fontMetricsInt.ascent;
                    int i9 = this.ascent;
                    this.firstAscent = z3 ? Math.max(i8, i9) : Math.min(i8, i9);
                    boolean z4 = this.trimLastLineBottom;
                    int i10 = fontMetricsInt.descent;
                    int i11 = this.descent;
                    this.lastDescent = z4 ? Math.min(i10, i11) : Math.max(i10, i11);
                    this.firstAscentDiff = 0;
                    this.lastDescentDiff = 0;
                }
            } else {
                int i12 = fontMetricsInt.ascent;
                this.ascent = i12;
                int i13 = fontMetricsInt.descent;
                this.descent = i13;
                this.firstAscent = i12;
                this.lastDescent = i13;
                this.firstAscentDiff = 0;
                this.lastDescentDiff = 0;
            }
        }
        fontMetricsInt.ascent = z ? this.firstAscent : this.ascent;
        fontMetricsInt.descent = z2 ? this.lastDescent : this.descent;
    }

    public final LineHeightStyleSpan copy$ui_text(int i, int i2, boolean z) {
        return new LineHeightStyleSpan(this.lineHeight, i, i2, z, this.trimLastLineBottom, this.topRatio, this.mode);
    }

    public final int getFirstAscentDiff() {
        return this.firstAscentDiff;
    }

    public final int getLastDescentDiff() {
        return this.lastDescentDiff;
    }

    public final float getLineHeight() {
        return this.lineHeight;
    }

    /* renamed from: getMode-lzQqcRY, reason: not valid java name */
    public final int m4251getModelzQqcRY() {
        return this.mode;
    }

    public final boolean getTrimFirstLineTop() {
        return this.trimFirstLineTop;
    }

    public final boolean getTrimLastLineBottom() {
        return this.trimLastLineBottom;
    }
}
