package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.ColorKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.IntegerKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TextKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextLayer extends BaseLayer {
    public LongSparseArray codePointCache;
    public ColorKeyframeAnimation colorAnimation;
    public ValueCallbackKeyframeAnimation colorCallbackAnimation;
    public LottieComposition composition;
    public Map contentsForCharacter;
    public AnonymousClass1 fillPaint;
    public LottieDrawable lottieDrawable;
    public Matrix matrix;
    public IntegerKeyframeAnimation opacityAnimation;
    public RectF rectF;
    public StringBuilder stringBuilder;
    public ColorKeyframeAnimation strokeColorAnimation;
    public ValueCallbackKeyframeAnimation strokeColorCallbackAnimation;
    public AnonymousClass1 strokePaint;
    public FloatKeyframeAnimation strokeWidthAnimation;
    public ValueCallbackKeyframeAnimation strokeWidthCallbackAnimation;
    public TextKeyframeAnimation textAnimation;
    public IntegerKeyframeAnimation textRangeEndAnimation;
    public IntegerKeyframeAnimation textRangeOffsetAnimation;
    public IntegerKeyframeAnimation textRangeStartAnimation;
    public TextRangeUnits textRangeUnits;
    public ValueCallbackKeyframeAnimation textSizeCallbackAnimation;
    public List textSubLines;
    public FloatKeyframeAnimation trackingAnimation;
    public ValueCallbackKeyframeAnimation trackingCallbackAnimation;
    public ValueCallbackKeyframeAnimation typefaceCallbackAnimation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.airbnb.lottie.model.layer.TextLayer$1, reason: invalid class name */
    public final class AnonymousClass1 extends Paint {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TextSubLine {
        public String text;
        public float width;
    }

    public static void drawCharacter(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public static void drawGlyph(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    public final void addValueCallback(LottieValueCallback lottieValueCallback, Object obj) {
        super.addValueCallback(lottieValueCallback, obj);
        PointF pointF = LottieProperty.TRANSFORM_ANCHOR_POINT;
        if (obj == 1) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.colorCallbackAnimation;
            if (valueCallbackKeyframeAnimation != null) {
                removeAnimation(valueCallbackKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.colorCallbackAnimation = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
            this.colorCallbackAnimation = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.addUpdateListener(this);
            addAnimation(this.colorCallbackAnimation);
            return;
        }
        if (obj == 2) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation3 = this.strokeColorCallbackAnimation;
            if (valueCallbackKeyframeAnimation3 != null) {
                removeAnimation(valueCallbackKeyframeAnimation3);
            }
            if (lottieValueCallback == null) {
                this.strokeColorCallbackAnimation = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation4 = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
            this.strokeColorCallbackAnimation = valueCallbackKeyframeAnimation4;
            valueCallbackKeyframeAnimation4.addUpdateListener(this);
            addAnimation(this.strokeColorCallbackAnimation);
            return;
        }
        if (obj == LottieProperty.STROKE_WIDTH) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation5 = this.strokeWidthCallbackAnimation;
            if (valueCallbackKeyframeAnimation5 != null) {
                removeAnimation(valueCallbackKeyframeAnimation5);
            }
            if (lottieValueCallback == null) {
                this.strokeWidthCallbackAnimation = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation6 = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
            this.strokeWidthCallbackAnimation = valueCallbackKeyframeAnimation6;
            valueCallbackKeyframeAnimation6.addUpdateListener(this);
            addAnimation(this.strokeWidthCallbackAnimation);
            return;
        }
        if (obj == LottieProperty.TEXT_TRACKING) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation7 = this.trackingCallbackAnimation;
            if (valueCallbackKeyframeAnimation7 != null) {
                removeAnimation(valueCallbackKeyframeAnimation7);
            }
            if (lottieValueCallback == null) {
                this.trackingCallbackAnimation = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation8 = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
            this.trackingCallbackAnimation = valueCallbackKeyframeAnimation8;
            valueCallbackKeyframeAnimation8.addUpdateListener(this);
            addAnimation(this.trackingCallbackAnimation);
            return;
        }
        if (obj == LottieProperty.TEXT_SIZE) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation9 = this.textSizeCallbackAnimation;
            if (valueCallbackKeyframeAnimation9 != null) {
                removeAnimation(valueCallbackKeyframeAnimation9);
            }
            if (lottieValueCallback == null) {
                this.textSizeCallbackAnimation = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation10 = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
            this.textSizeCallbackAnimation = valueCallbackKeyframeAnimation10;
            valueCallbackKeyframeAnimation10.addUpdateListener(this);
            addAnimation(this.textSizeCallbackAnimation);
            return;
        }
        if (obj != LottieProperty.TYPEFACE) {
            if (obj == LottieProperty.TEXT) {
                this.textAnimation.setStringValueCallback(lottieValueCallback);
                return;
            }
            return;
        }
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation11 = this.typefaceCallbackAnimation;
        if (valueCallbackKeyframeAnimation11 != null) {
            removeAnimation(valueCallbackKeyframeAnimation11);
        }
        if (lottieValueCallback == null) {
            this.typefaceCallbackAnimation = null;
            return;
        }
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation12 = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
        this.typefaceCallbackAnimation = valueCallbackKeyframeAnimation12;
        valueCallbackKeyframeAnimation12.addUpdateListener(this);
        addAnimation(this.typefaceCallbackAnimation);
    }

    public final void configurePaint(DocumentData documentData, int i, int i2) {
        AnonymousClass1 anonymousClass1 = this.fillPaint;
        AnonymousClass1 anonymousClass12 = this.strokePaint;
        FloatKeyframeAnimation floatKeyframeAnimation = this.strokeWidthAnimation;
        IntegerKeyframeAnimation integerKeyframeAnimation = this.opacityAnimation;
        ColorKeyframeAnimation colorKeyframeAnimation = this.strokeColorAnimation;
        ColorKeyframeAnimation colorKeyframeAnimation2 = this.colorAnimation;
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.colorCallbackAnimation;
        if (valueCallbackKeyframeAnimation != null) {
            anonymousClass1.setColor(((Integer) valueCallbackKeyframeAnimation.getValue()).intValue());
        } else if (colorKeyframeAnimation2 == null || !isIndexInRangeSelection(i2)) {
            anonymousClass1.setColor(documentData.color);
        } else {
            anonymousClass1.setColor(((Integer) colorKeyframeAnimation2.getValue()).intValue());
        }
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = this.strokeColorCallbackAnimation;
        if (valueCallbackKeyframeAnimation2 != null) {
            anonymousClass12.setColor(((Integer) valueCallbackKeyframeAnimation2.getValue()).intValue());
        } else if (colorKeyframeAnimation == null || !isIndexInRangeSelection(i2)) {
            anonymousClass12.setColor(documentData.strokeColor);
        } else {
            anonymousClass12.setColor(((Integer) colorKeyframeAnimation.getValue()).intValue());
        }
        TransformKeyframeAnimation transformKeyframeAnimation = this.transform;
        int iIntValue = 100;
        int iIntValue2 = transformKeyframeAnimation.getOpacity() == null ? 100 : ((Integer) transformKeyframeAnimation.getOpacity().getValue()).intValue();
        if (integerKeyframeAnimation != null && isIndexInRangeSelection(i2)) {
            iIntValue = ((Integer) integerKeyframeAnimation.getValue()).intValue();
        }
        int iRound = Math.round((((iIntValue / 100.0f) * ((iIntValue2 * 255.0f) / 100.0f)) * i) / 255.0f);
        anonymousClass1.setAlpha(iRound);
        anonymousClass12.setAlpha(iRound);
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation3 = this.strokeWidthCallbackAnimation;
        if (valueCallbackKeyframeAnimation3 != null) {
            anonymousClass12.setStrokeWidth(((Float) valueCallbackKeyframeAnimation3.getValue()).floatValue());
        } else if (floatKeyframeAnimation == null || !isIndexInRangeSelection(i2)) {
            anonymousClass12.setStrokeWidth(Utils.dpScale() * documentData.strokeWidth);
        } else {
            anonymousClass12.setStrokeWidth(((Float) floatKeyframeAnimation.getValue()).floatValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02f1  */
    @Override // com.airbnb.lottie.model.layer.BaseLayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void drawLayer(android.graphics.Canvas r29, android.graphics.Matrix r30, int r31) {
        /*
            Method dump skipped, instructions count: 1076
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.model.layer.TextLayer.drawLayer(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }

    public final TextSubLine ensureEnoughSubLines(int i) {
        int size = ((ArrayList) this.textSubLines).size();
        while (true) {
            List list = this.textSubLines;
            if (size >= i) {
                return (TextSubLine) ((ArrayList) list).get(i - 1);
            }
            TextSubLine textSubLine = new TextSubLine();
            textSubLine.text = "";
            textSubLine.width = 0.0f;
            list.add(textSubLine);
            size++;
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.animation.content.DrawingContent
    public final void getBounds(RectF rectF, Matrix matrix, boolean z) {
        super.getBounds(rectF, matrix, z);
        LottieComposition lottieComposition = this.composition;
        rectF.set(0.0f, 0.0f, lottieComposition.getBounds().width(), lottieComposition.getBounds().height());
    }

    public final boolean isIndexInRangeSelection(int i) {
        IntegerKeyframeAnimation integerKeyframeAnimation = this.textRangeEndAnimation;
        int length = ((DocumentData) this.textAnimation.getValue()).text.length();
        IntegerKeyframeAnimation integerKeyframeAnimation2 = this.textRangeStartAnimation;
        if (integerKeyframeAnimation2 == null || integerKeyframeAnimation == null) {
            return true;
        }
        int iMin = Math.min(((Integer) integerKeyframeAnimation2.getValue()).intValue(), ((Integer) integerKeyframeAnimation.getValue()).intValue());
        int iMax = Math.max(((Integer) integerKeyframeAnimation2.getValue()).intValue(), ((Integer) integerKeyframeAnimation.getValue()).intValue());
        IntegerKeyframeAnimation integerKeyframeAnimation3 = this.textRangeOffsetAnimation;
        if (integerKeyframeAnimation3 != null) {
            int iIntValue = ((Integer) integerKeyframeAnimation3.getValue()).intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.textRangeUnits == TextRangeUnits.INDEX) {
            return i >= iMin && i < iMax;
        }
        float f = (i / length) * 100.0f;
        return f >= ((float) iMin) && f < ((float) iMax);
    }

    public final boolean offsetCanvas(Canvas canvas, DocumentData documentData, int i, float f) {
        PointF pointF = documentData.boxPosition;
        PointF pointF2 = documentData.boxSize;
        float fDpScale = Utils.dpScale();
        float fM = Cam$$ExternalSyntheticOutline0.m(i, documentData.lineHeight, fDpScale, pointF == null ? 0.0f : (documentData.lineHeight * fDpScale) + pointF.y);
        if (this.lottieDrawable.getClipTextToBoundingBox() && pointF2 != null && pointF != null && fM >= pointF.y + pointF2.y + documentData.size) {
            return false;
        }
        float f2 = pointF == null ? 0.0f : pointF.x;
        float f3 = pointF2 != null ? pointF2.x : 0.0f;
        int iOrdinal = documentData.justification.ordinal();
        if (iOrdinal == 0) {
            canvas.translate(f2, fM);
            return true;
        }
        if (iOrdinal == 1) {
            canvas.translate((f2 + f3) - f, fM);
            return true;
        }
        if (iOrdinal != 2) {
            return true;
        }
        canvas.translate(((f3 / 2.0f) + f2) - (f / 2.0f), fM);
        return true;
    }

    public final List splitGlyphTextIntoLines(String str, float f, Font font, float f2, float f3, boolean z) {
        float fMeasureText;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z) {
                FontCharacter fontCharacter = (FontCharacter) this.composition.getCharacters().get(FontCharacter.hashFor(font.getFamily(), cCharAt, font.getStyle()));
                if (fontCharacter != null) {
                    fMeasureText = (Utils.dpScale() * ((float) fontCharacter.getWidth()) * f2) + f3;
                }
            } else {
                fMeasureText = this.fillPaint.measureText(str.substring(i4, i4 + 1)) + f3;
            }
            if (cCharAt == ' ') {
                z2 = true;
                f6 = fMeasureText;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f5 = fMeasureText;
            } else {
                f5 += fMeasureText;
            }
            f4 += fMeasureText;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                TextSubLine textSubLineEnsureEnoughSubLines = ensureEnoughSubLines(i);
                if (i3 == i2) {
                    textSubLineEnsureEnoughSubLines.text = str.substring(i2, i4).trim();
                    textSubLineEnsureEnoughSubLines.width = (f4 - fMeasureText) - ((r9.length() - r7.length()) * f6);
                    i2 = i4;
                    i3 = i2;
                    f4 = fMeasureText;
                    f5 = f4;
                } else {
                    textSubLineEnsureEnoughSubLines.text = str.substring(i2, i3 - 1).trim();
                    textSubLineEnsureEnoughSubLines.width = ((f4 - f5) - ((r7.length() - r13.length()) * f6)) - f6;
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            TextSubLine textSubLineEnsureEnoughSubLines2 = ensureEnoughSubLines(i);
            textSubLineEnsureEnoughSubLines2.text = str.substring(i2);
            textSubLineEnsureEnoughSubLines2.width = f4;
        }
        return this.textSubLines.subList(0, i);
    }
}
