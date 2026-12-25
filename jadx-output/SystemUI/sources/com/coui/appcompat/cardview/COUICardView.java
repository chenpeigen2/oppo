package com.coui.appcompat.cardview;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.support.cardview.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUICardView extends FrameLayout {
    public static final int[] COLOR_BACKGROUND_ATTR = {R.attr.colorBackground};
    public final AnonymousClass1 mCardViewDelegate;
    public boolean mCompatPadding;
    public final Rect mContentPadding;
    public boolean mPreventCornerOverlap;
    public final Rect mShadowBounds;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.cardview.COUICardView$1, reason: invalid class name */
    public final class AnonymousClass1 implements CardViewDelegate {
        public Drawable mCardBackground;

        public AnonymousClass1() {
        }

        @Override // com.coui.appcompat.cardview.CardViewDelegate
        public Drawable getCardBackground() {
            return this.mCardBackground;
        }

        @Override // com.coui.appcompat.cardview.CardViewDelegate
        public View getCardView() {
            return COUICardView.this;
        }

        @Override // com.coui.appcompat.cardview.CardViewDelegate
        public boolean getPreventCornerOverlap() {
            return COUICardView.this.getPreventCornerOverlap();
        }

        @Override // com.coui.appcompat.cardview.CardViewDelegate
        public boolean getUseCompatPadding() {
            return COUICardView.this.getUseCompatPadding();
        }

        @Override // com.coui.appcompat.cardview.CardViewDelegate
        public void setCardBackground(Drawable drawable) {
            this.mCardBackground = drawable;
            COUICardView.this.setBackgroundDrawable(drawable);
        }

        public final void setShadowPadding(int i, int i2, int i3, int i4) {
            COUICardView cOUICardView = COUICardView.this;
            cOUICardView.mShadowBounds.set(i, i2, i3, i4);
            Rect rect = cOUICardView.mContentPadding;
            COUICardView.super.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
        }
    }

    public COUICardView(Context context) {
        super(context);
        this.mContentPadding = new Rect();
        this.mShadowBounds = new Rect();
        this.mCardViewDelegate = new AnonymousClass1();
        initialize(context, null, 0);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((RoundRectDrawable) this.mCardViewDelegate.getCardBackground()).getColor();
    }

    public float getCardElevation() {
        return this.mCardViewDelegate.getCardView().getElevation();
    }

    public float getCardRoundCornerRadius() {
        return ((RoundRectDrawable) this.mCardViewDelegate.getCardBackground()).getCardRoundCornerRadius();
    }

    public int getContentPaddingBottom() {
        return this.mContentPadding.bottom;
    }

    public int getContentPaddingLeft() {
        return this.mContentPadding.left;
    }

    public int getContentPaddingRight() {
        return this.mContentPadding.right;
    }

    public int getContentPaddingTop() {
        return this.mContentPadding.top;
    }

    public float getMaxCardElevation() {
        return ((RoundRectDrawable) this.mCardViewDelegate.getCardBackground()).getPadding();
    }

    public boolean getPreventCornerOverlap() {
        return this.mPreventCornerOverlap;
    }

    public float getRadius() {
        return ((RoundRectDrawable) this.mCardViewDelegate.getCardBackground()).getRadius();
    }

    public boolean getUseCompatPadding() {
        return this.mCompatPadding;
    }

    public float getWeight() {
        return ((RoundRectDrawable) this.mCardViewDelegate.getCardBackground()).getWeight();
    }

    public final void initialize(Context context, AttributeSet attributeSet, int i) {
        ColorStateList colorStateListValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICardView, i, 0);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(COLOR_BACKGROUND_ATTR);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(com.android.systemui.R.color.cardview_light_background) : getResources().getColor(com.android.systemui.R.color.cardview_dark_background));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float f = typedArrayObtainStyledAttributes.getFloat(13, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(14, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.mCompatPadding = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.mPreventCornerOverlap = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        this.mContentPadding.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        this.mContentPadding.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        this.mContentPadding.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        this.mContentPadding.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        if (dimension3 > dimension4) {
            dimension4 = dimension3;
        }
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        AnonymousClass1 anonymousClass1 = this.mCardViewDelegate;
        anonymousClass1.setCardBackground(new RoundRectDrawable(colorStateListValueOf, dimension, f, dimension2));
        View cardView = anonymousClass1.getCardView();
        cardView.setClipToOutline(true);
        cardView.setElevation(dimension3);
        CardViewApi21Impl.setMaxElevation(anonymousClass1, dimension4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        AnonymousClass1 anonymousClass1 = this.mCardViewDelegate;
        ((RoundRectDrawable) anonymousClass1.getCardBackground()).setColor(ColorStateList.valueOf(i));
    }

    public void setCardElevation(float f) {
        this.mCardViewDelegate.getCardView().setElevation(f);
    }

    public void setCardRoundCornerRadius(float f) {
        ((RoundRectDrawable) this.mCardViewDelegate.getCardBackground()).setCardRoundCornerRadius(f);
    }

    public void setMaxCardElevation(float f) {
        CardViewApi21Impl.setMaxElevation(this.mCardViewDelegate, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.mPreventCornerOverlap) {
            this.mPreventCornerOverlap = z;
            AnonymousClass1 anonymousClass1 = this.mCardViewDelegate;
            CardViewApi21Impl.setMaxElevation(anonymousClass1, ((RoundRectDrawable) anonymousClass1.getCardBackground()).getPadding());
        }
    }

    public void setRadius(float f) {
        ((RoundRectDrawable) this.mCardViewDelegate.getCardBackground()).setRadius(f);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.mCompatPadding != z) {
            this.mCompatPadding = z;
            AnonymousClass1 anonymousClass1 = this.mCardViewDelegate;
            CardViewApi21Impl.setMaxElevation(anonymousClass1, ((RoundRectDrawable) anonymousClass1.getCardBackground()).getPadding());
        }
    }

    public void setWeight(float f) {
        ((RoundRectDrawable) this.mCardViewDelegate.getCardBackground()).setWeight(f);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        ((RoundRectDrawable) this.mCardViewDelegate.getCardBackground()).setColor(colorStateList);
    }

    public COUICardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContentPadding = new Rect();
        this.mShadowBounds = new Rect();
        this.mCardViewDelegate = new AnonymousClass1();
        initialize(context, attributeSet, 0);
    }

    public COUICardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContentPadding = new Rect();
        this.mShadowBounds = new Rect();
        this.mCardViewDelegate = new AnonymousClass1();
        initialize(context, attributeSet, i);
    }
}
