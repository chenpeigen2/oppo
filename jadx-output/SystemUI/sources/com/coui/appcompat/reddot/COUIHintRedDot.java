package com.coui.appcompat.reddot;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.support.reddot.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIHintRedDot extends View {
    public final COUIHintRedDotHelper mCOUIHintRedDotHelper;
    public boolean mIsLaidOut;
    public final String mMoreText;
    public int mPointMode;
    public int mPointNumber;
    public String mPointText;
    public final RectF mRectF;
    public final String mRedDotDescription;
    public final int mRedDotWithNumberDescriptionId;
    public final Drawable mStrokeBackground;

    static {
        new COUIMoveEaseInterpolator();
    }

    public COUIHintRedDot(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        this.mPointMode = 0;
        this.mPointNumber = 0;
        this.mPointText = "";
        int[] iArr = R$styleable.COUIHintRedDot;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        this.mPointMode = typedArrayObtainStyledAttributes.getInteger(7, 0);
        setPointNumber(typedArrayObtainStyledAttributes.getInteger(8, 0));
        this.mPointText = typedArrayObtainStyledAttributes.getString(9);
        typedArrayObtainStyledAttributes.recycle();
        this.mCOUIHintRedDotHelper = new COUIHintRedDotHelper(i, i2, context, attributeSet, iArr);
        this.mRectF = new RectF();
        this.mRedDotDescription = getResources().getString(R.string.red_dot_description);
        this.mRedDotWithNumberDescriptionId = R.plurals.red_dot_with_number_description;
        Drawable drawable = context.getResources().getDrawable(R.drawable.red_dot_stroke_circle);
        this.mStrokeBackground = drawable;
        if (this.mPointMode == 4) {
            setBackground(drawable);
        }
        this.mMoreText = context.getString(R.string.red_dot_more);
    }

    public boolean getIsLaidOut() {
        return this.mIsLaidOut;
    }

    public int getPointMode() {
        return this.mPointMode;
    }

    public int getPointNumber() {
        return this.mPointNumber;
    }

    public String getPointText() {
        return this.mPointText;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mIsLaidOut = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.mRectF;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = getWidth();
        this.mRectF.bottom = getHeight();
        int i = this.mPointNumber;
        if (i == 0 || i < 1000) {
            this.mCOUIHintRedDotHelper.drawRedPoint(canvas, this.mPointMode, this.mPointText, this.mRectF);
        } else {
            this.mCOUIHintRedDotHelper.drawRedPoint(canvas, this.mPointMode, this.mMoreText, this.mRectF);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mIsLaidOut = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r6, int r7) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.reddot.COUIHintRedDot.onMeasure(int, int):void");
    }

    public void setBgColor(int i) {
        this.mCOUIHintRedDotHelper.setBgColor(i);
    }

    public void setCornerRadius(int i) {
        this.mCOUIHintRedDotHelper.setCornerRadius(i);
    }

    public void setDotDiameter(int i) {
        this.mCOUIHintRedDotHelper.setDotDiameter(i);
    }

    public void setEllipsisDiameter(int i) {
        this.mCOUIHintRedDotHelper.setEllipsisDiameter(i);
    }

    public void setLargeWidth(int i) {
        this.mCOUIHintRedDotHelper.setLargeWidth(i);
    }

    public void setMediumWidth(int i) {
        this.mCOUIHintRedDotHelper.setMediumWidth(i);
    }

    public void setPointMode(int i) {
        if (this.mPointMode != i) {
            this.mPointMode = i;
            if (i == 4) {
                setBackground(this.mStrokeBackground);
            }
            requestLayout();
            int i2 = this.mPointMode;
            if (i2 == 1 || i2 == 4) {
                setContentDescription(this.mRedDotDescription);
            } else if (i2 == 0) {
                setContentDescription("");
            }
        }
    }

    public void setPointNumber(int i) {
        this.mPointNumber = i;
        if (i != 0) {
            setPointText(String.valueOf(i));
        } else {
            setPointText("");
        }
        if (i > 0) {
            StringBuilder sb = new StringBuilder(",");
            Resources resources = getResources();
            int i2 = this.mRedDotWithNumberDescriptionId;
            int i3 = this.mPointNumber;
            sb.append(resources.getQuantityString(i2, i3, Integer.valueOf(i3)));
            setContentDescription(sb.toString());
        }
    }

    public void setPointText(String str) {
        this.mPointText = str;
        requestLayout();
    }

    public void setSmallWidth(int i) {
        this.mCOUIHintRedDotHelper.setSmallWidth(i);
    }

    public void setTextColor(int i) {
        this.mCOUIHintRedDotHelper.setTextColor(i);
    }

    public void setTextSize(int i) {
        this.mCOUIHintRedDotHelper.setTextSize(i);
    }

    public void setViewHeight(int i) {
        this.mCOUIHintRedDotHelper.setViewHeight(i);
    }

    public COUIHintRedDot(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiHintRedDotStyle);
    }

    public COUIHintRedDot(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.Widget_COUI_COUIHintRedDot);
    }

    public COUIHintRedDot(Context context) {
        this(context, null);
    }
}
