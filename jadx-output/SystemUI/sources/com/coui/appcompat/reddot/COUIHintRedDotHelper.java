package com.coui.appcompat.reddot;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.roundRect.COUIRoundRectUtil;
import com.coui.appcompat.roundRect.COUIShapePath;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class COUIHintRedDotHelper {
    public int mBgColor;
    public final Paint mBgPaint;
    public int mCornerRadius;
    public int mDotDiameter;
    public int mEllipsisDiameter;
    public final int mEllipsisSpacing;
    public int mLargeWidth;
    public int mMediumWidth;
    public final int mNaviSmallWidth;
    public int mSmallWidth;
    public final Paint mStrokePaint;
    public final int mStrokeWidth;
    public int mTextColor;
    public final TextPaint mTextPaint;
    public int mTextSize;
    public int mViewHeight;

    public COUIHintRedDotHelper(int i, int i2, Context context, AttributeSet attributeSet, int[] iArr) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        this.mBgColor = typedArrayObtainStyledAttributes.getColor(4, 0);
        this.mTextColor = typedArrayObtainStyledAttributes.getColor(5, 0);
        this.mTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        this.mSmallWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, 0);
        this.mMediumWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0);
        this.mLargeWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        this.mViewHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.mCornerRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.mDotDiameter = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.mEllipsisDiameter = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        typedArrayObtainStyledAttributes.recycle();
        context.getResources().getDimensionPixelSize(R.dimen.coui_hint_red_dot_rect_radius);
        this.mNaviSmallWidth = context.getResources().getDimensionPixelSize(R.dimen.coui_hint_red_dot_navi_small_width);
        this.mEllipsisSpacing = context.getResources().getDimensionPixelSize(R.dimen.coui_hint_red_dot_ellipsis_spacing);
        this.mStrokeWidth = context.getResources().getDimensionPixelSize(R.dimen.coui_dot_stroke_width);
        int color = context.getColor(R.color.coui_color_white);
        TextPaint textPaint = new TextPaint();
        this.mTextPaint = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setColor(this.mTextColor);
        textPaint.setTextSize(this.mTextSize);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        Paint paint = new Paint();
        this.mBgPaint = paint;
        paint.setAntiAlias(true);
        paint.setColor(this.mBgColor);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.mStrokePaint = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(color);
        paint2.setStyle(style);
    }

    private int getBgHeight() {
        return this.mViewHeight;
    }

    public final void drawNumber(Canvas canvas, int i, RectF rectF, boolean z) {
        if (i <= 0) {
            return;
        }
        if (z) {
            this.mTextPaint.setAlpha(Math.max(0, Math.min(255, 255)));
        }
        if (i < 1000) {
            String strValueOf = String.valueOf(i);
            Paint.FontMetricsInt fontMetricsInt = this.mTextPaint.getFontMetricsInt();
            int iMeasureText = (int) this.mTextPaint.measureText(strValueOf);
            float f = rectF.left;
            canvas.drawText(strValueOf, ChangeSize$$ExternalSyntheticOutline0.m(rectF.right - f, iMeasureText, 2.0f, f), (((rectF.top + rectF.bottom) - fontMetricsInt.ascent) - fontMetricsInt.descent) / 2.0f, this.mTextPaint);
        } else {
            float f2 = (rectF.left + rectF.right) / 2.0f;
            float f3 = (rectF.top + rectF.bottom) / 2.0f;
            for (int i2 = -1; i2 <= 1; i2++) {
                canvas.drawCircle(((this.mEllipsisSpacing + r1) * i2) + f2, f3, this.mEllipsisDiameter / 2.0f, this.mTextPaint);
            }
        }
        this.mTextPaint.setColor(this.mTextColor);
    }

    public final void drawRedPoint(Canvas canvas, int i, Object obj, RectF rectF) {
        Path path;
        if (i == 1) {
            float f = rectF.bottom;
            float f2 = rectF.top;
            float f3 = (f - f2) / 2.0f;
            canvas.drawCircle(rectF.left + f3, f2 + f3, f3, this.mBgPaint);
            return;
        }
        if (i == 2 || i == 3) {
            boolean z = obj instanceof String;
            if (z) {
                if (TextUtils.isEmpty((CharSequence) obj)) {
                    return;
                }
            } else if (!(obj instanceof Integer)) {
                Path$$ExternalSyntheticBUOutline0.m("params 'number' must be String or Integer!");
                return;
            } else if (((Integer) obj).intValue() <= 0) {
                return;
            }
            if (Math.min(rectF.right - rectF.left, rectF.bottom - rectF.top) < this.mCornerRadius * 2) {
                int iMin = ((int) Math.min(rectF.right - rectF.left, rectF.bottom - rectF.top)) / 2;
                path = COUIRoundRectUtil.getInstance().mPath;
                COUIShapePath.getRoundRectPath(path, rectF, iMin);
            } else {
                COUIRoundRectUtil cOUIRoundRectUtil = COUIRoundRectUtil.getInstance();
                float f4 = this.mCornerRadius;
                Path path2 = cOUIRoundRectUtil.mPath;
                COUIShapePath.getRoundRectPath(path2, rectF, f4);
                path = path2;
            }
            canvas.drawPath(path, this.mBgPaint);
            if (z) {
                drawText(canvas, (String) obj, rectF);
                return;
            } else {
                drawNumber(canvas, ((Integer) obj).intValue(), rectF, false);
                return;
            }
        }
        int i2 = this.mStrokeWidth;
        if (i == 4) {
            float f5 = rectF.bottom;
            float f6 = rectF.top;
            float f7 = (f5 - f6) / 2.0f;
            canvas.drawCircle(rectF.left + f7, f6 + f7, f7 - i2, this.mBgPaint);
            return;
        }
        if (i != 5) {
            return;
        }
        boolean z2 = obj instanceof String;
        if (z2) {
            if (TextUtils.isEmpty((CharSequence) obj)) {
                return;
            }
        } else if (!(obj instanceof Integer)) {
            Path$$ExternalSyntheticBUOutline0.m("params 'number' must be String or Integer!");
            return;
        } else if (((Integer) obj).intValue() <= 0) {
            return;
        }
        RectF rectF2 = new RectF();
        rectF2.left = 0.0f;
        float f8 = i2 * 2;
        float f9 = rectF.right - f8;
        rectF2.right = f9;
        rectF2.top = 0.0f;
        float f10 = rectF.bottom - f8;
        rectF2.bottom = f10;
        int iMin2 = ((int) Math.min(f9 - 0.0f, f10 - 0.0f)) / 2;
        COUIRoundRectUtil cOUIRoundRectUtil2 = COUIRoundRectUtil.getInstance();
        float f11 = this.mCornerRadius;
        Path path3 = cOUIRoundRectUtil2.mPath;
        COUIShapePath.getRoundRectPath(path3, rectF, f11);
        canvas.drawPath(path3, this.mStrokePaint);
        canvas.save();
        float f12 = i2;
        canvas.translate(f12, f12);
        Path path4 = COUIRoundRectUtil.getInstance().mPath;
        COUIShapePath.getRoundRectPath(path4, rectF2, iMin2);
        canvas.drawPath(path4, this.mBgPaint);
        canvas.restore();
        if (z2) {
            drawText(canvas, (String) obj, rectF);
        } else {
            drawNumber(canvas, ((Integer) obj).intValue(), rectF, false);
        }
    }

    public final void drawText(Canvas canvas, String str, RectF rectF) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        float fMeasureText = this.mTextPaint.measureText(str);
        if (fMeasureText < this.mTextPaint.measureText(String.valueOf(1000))) {
            Paint.FontMetricsInt fontMetricsInt = this.mTextPaint.getFontMetricsInt();
            float f = rectF.left;
            canvas.drawText(str, (((rectF.right - f) - fMeasureText) / 2.0f) + f, (((rectF.top + rectF.bottom) - fontMetricsInt.ascent) - fontMetricsInt.descent) / 2.0f, this.mTextPaint);
            return;
        }
        float f2 = (rectF.left + rectF.right) / 2.0f;
        float f3 = (rectF.top + rectF.bottom) / 2.0f;
        for (int i = -1; i <= 1; i++) {
            canvas.drawCircle(((this.mEllipsisSpacing + r1) * i) + f2, f3, this.mEllipsisDiameter / 2.0f, this.mTextPaint);
        }
    }

    public final int getBgWidth(int i) {
        if (i < 10) {
            return Math.max(this.mSmallWidth, this.mViewHeight);
        }
        if (i >= 100 && i < 1000) {
            return Math.max(this.mLargeWidth, this.mViewHeight);
        }
        return Math.max(this.mMediumWidth, this.mViewHeight);
    }

    public final int getViewHeight(int i) {
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        return 0;
                    }
                }
            }
            return getBgHeight();
        }
        return this.mDotDiameter;
    }

    public void setBgColor(int i) {
        this.mBgColor = i;
        this.mBgPaint.setColor(i);
    }

    public void setCornerRadius(int i) {
        this.mCornerRadius = i;
    }

    public void setDotDiameter(int i) {
        this.mDotDiameter = i;
    }

    public void setEllipsisDiameter(int i) {
        this.mEllipsisDiameter = i;
    }

    public void setLargeWidth(int i) {
        this.mLargeWidth = i;
    }

    public void setMediumWidth(int i) {
        this.mMediumWidth = i;
    }

    public void setSmallWidth(int i) {
        this.mSmallWidth = i;
    }

    public void setTextColor(int i) {
        this.mTextColor = i;
        this.mTextPaint.setColor(i);
    }

    public void setTextSize(int i) {
        this.mTextSize = i;
    }

    public void setViewHeight(int i) {
        this.mViewHeight = i;
        setCornerRadius(i / 2);
    }
}
