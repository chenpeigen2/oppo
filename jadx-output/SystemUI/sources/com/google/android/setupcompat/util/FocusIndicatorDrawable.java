package com.google.android.setupcompat.util;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.StateSet;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FocusIndicatorDrawable {
    public static final FocusIndicatorDrawable INSTANCE = new FocusIndicatorDrawable();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public int color;
        private final Context context;
        private float[] cornerRadiiPx;
        public int cornerRadiusDp = 2;
        public int horizontalOffsetDp;
        public int horizontalPaddingAdjustmentDp;
        public int verticalPaddingAdjustmentDp;

        public Builder(Context context) {
            this.context = context;
            FocusIndicatorDrawable.INSTANCE.getClass();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.colorPrimary});
            int color = typedArrayObtainStyledAttributes.getColor(0, -65281);
            typedArrayObtainStyledAttributes.recycle();
            this.color = color;
        }

        public final Drawable build() {
            if (this.cornerRadiiPx == null) {
                withCornerRadius(this.cornerRadiusDp);
            }
            float[] fArr = this.cornerRadiiPx;
            fArr.getClass();
            FocusIndicatorDrawable focusIndicatorDrawable = FocusIndicatorDrawable.INSTANCE;
            ClippedBoundsOutlineDrawable clippedBoundsOutlineDrawable = new ClippedBoundsOutlineDrawable(fArr, FocusIndicatorDrawable.access$dpToPx(focusIndicatorDrawable, this.context, 3), FocusIndicatorDrawable.access$dpToPx(focusIndicatorDrawable, this.context, 3), FocusIndicatorDrawable.access$dpToPx(focusIndicatorDrawable, this.context, this.horizontalPaddingAdjustmentDp), FocusIndicatorDrawable.access$dpToPx(focusIndicatorDrawable, this.context, this.verticalPaddingAdjustmentDp), FocusIndicatorDrawable.access$dpToPx(focusIndicatorDrawable, this.context, this.horizontalOffsetDp), this.color);
            ColorDrawable colorDrawable = new ColorDrawable(0);
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{R.attr.state_focused}, clippedBoundsOutlineDrawable);
            stateListDrawable.addState(StateSet.WILD_CARD, colorDrawable);
            return stateListDrawable;
        }

        public final Builder withColor(int i) {
            FocusIndicatorDrawable focusIndicatorDrawable = FocusIndicatorDrawable.INSTANCE;
            Context context = this.context;
            focusIndicatorDrawable.getClass();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i});
            int color = typedArrayObtainStyledAttributes.getColor(0, -65281);
            typedArrayObtainStyledAttributes.recycle();
            this.color = color;
            return this;
        }

        public final Builder withColorInt(int i) {
            this.color = i;
            return this;
        }

        public final Builder withColorRes(int i) {
            this.color = this.context.getColor(i);
            return this;
        }

        public final Builder withCornerRadii(int i, int i2, int i3, int i4) {
            FocusIndicatorDrawable focusIndicatorDrawable = FocusIndicatorDrawable.INSTANCE;
            float fAccess$dpToPx = FocusIndicatorDrawable.access$dpToPx(focusIndicatorDrawable, this.context, i);
            float fAccess$dpToPx2 = FocusIndicatorDrawable.access$dpToPx(focusIndicatorDrawable, this.context, i2);
            float fAccess$dpToPx3 = FocusIndicatorDrawable.access$dpToPx(focusIndicatorDrawable, this.context, i3);
            float fAccess$dpToPx4 = FocusIndicatorDrawable.access$dpToPx(focusIndicatorDrawable, this.context, i4);
            this.cornerRadiiPx = new float[]{fAccess$dpToPx, fAccess$dpToPx, fAccess$dpToPx2, fAccess$dpToPx2, fAccess$dpToPx3, fAccess$dpToPx3, fAccess$dpToPx4, fAccess$dpToPx4};
            return this;
        }

        public final Builder withCornerRadius(int i) {
            this.cornerRadiusDp = i;
            float fAccess$dpToPx = FocusIndicatorDrawable.access$dpToPx(FocusIndicatorDrawable.INSTANCE, this.context, i);
            this.cornerRadiiPx = new float[]{fAccess$dpToPx, fAccess$dpToPx, fAccess$dpToPx, fAccess$dpToPx, fAccess$dpToPx, fAccess$dpToPx, fAccess$dpToPx, fAccess$dpToPx};
            return this;
        }

        public final Builder withHorizontalOffset(int i) {
            this.horizontalOffsetDp = i;
            return this;
        }

        public final Builder withHorizontalPaddingAdjustment(int i) {
            this.horizontalPaddingAdjustmentDp = i;
            return this;
        }

        public final Builder withPositionalCornerRadii(int i, int i2) {
            FocusIndicatorDrawable focusIndicatorDrawable = FocusIndicatorDrawable.INSTANCE;
            float fAccess$dpToPx = FocusIndicatorDrawable.access$dpToPx(focusIndicatorDrawable, this.context, this.cornerRadiusDp);
            float fAccess$dpToPx2 = FocusIndicatorDrawable.access$dpToPx(focusIndicatorDrawable, this.context, 3);
            float[] fArr = {fAccess$dpToPx2, fAccess$dpToPx2, fAccess$dpToPx2, fAccess$dpToPx2, fAccess$dpToPx2, fAccess$dpToPx2, fAccess$dpToPx2, fAccess$dpToPx2};
            boolean z = i == 0;
            boolean z2 = i == i2 - 1;
            if (z) {
                fArr[0] = fAccess$dpToPx;
                fArr[1] = fAccess$dpToPx;
                fArr[2] = fAccess$dpToPx;
                fArr[3] = fAccess$dpToPx;
            }
            if (z2) {
                fArr[4] = fAccess$dpToPx;
                fArr[5] = fAccess$dpToPx;
                fArr[6] = fAccess$dpToPx;
                fArr[7] = fAccess$dpToPx;
            }
            this.cornerRadiiPx = fArr;
            return this;
        }

        public final Builder withVerticalPaddingAdjustment(int i) {
            this.verticalPaddingAdjustmentDp = i;
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClippedBoundsOutlineDrawable extends Drawable {
        private final GradientDrawable gradientDrawable;
        public final int horizontalOffsetPx;
        public final int horizontalPaddingAdjustmentPx;
        public final int insetPx;
        private final Rect tempRect;
        public final int verticalPaddingAdjustmentPx;

        public ClippedBoundsOutlineDrawable(float[] fArr, int i, int i2, int i3, int i4, int i5, int i6) {
            this.insetPx = i2;
            this.horizontalPaddingAdjustmentPx = i3;
            this.verticalPaddingAdjustmentPx = i4;
            this.horizontalOffsetPx = i5;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(0);
            gradientDrawable.setStroke(i, i6);
            gradientDrawable.setCornerRadii(fArr);
            this.gradientDrawable = gradientDrawable;
            this.tempRect = new Rect();
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (canvas.getClipBounds(this.tempRect)) {
                Rect rect = this.tempRect;
                int i = rect.left;
                int i2 = this.horizontalPaddingAdjustmentPx;
                int i3 = this.insetPx;
                int i4 = this.horizontalOffsetPx;
                int i5 = ((i + i2) + i3) - i4;
                int i6 = rect.top;
                int i7 = this.verticalPaddingAdjustmentPx;
                int i8 = i6 + i7 + i3;
                int i9 = ((rect.right - i2) - i3) - i4;
                int i10 = (rect.bottom - i7) - i3;
                if (i5 >= i9 || i8 >= i10) {
                    return;
                }
                this.gradientDrawable.setBounds(i5, i8, i9, i10);
                this.gradientDrawable.draw(canvas);
            }
        }

        @Override // android.graphics.drawable.Drawable
        @Deprecated
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.gradientDrawable.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.gradientDrawable.setColorFilter(colorFilter);
        }
    }

    public static final int access$dpToPx(FocusIndicatorDrawable focusIndicatorDrawable, Context context, int i) {
        focusIndicatorDrawable.getClass();
        return (int) RowView$$ExternalSyntheticOutline0.m(context, 1, i);
    }
}
