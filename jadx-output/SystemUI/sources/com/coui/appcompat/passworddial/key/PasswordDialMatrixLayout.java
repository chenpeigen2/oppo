package com.coui.appcompat.passworddial.key;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.android.systemui.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PasswordDialMatrixLayout extends FrameLayout {
    public static final Companion Companion = new Companion();
    public final int cellSize;
    private final Map<Integer, int[]> rowColById;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public PasswordDialMatrixLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cellSize = getResources().getDimensionPixelSize(R.dimen.coui_numeric_keyboard_view_size);
        this.rowColById = MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(R.id.password_dial_key_00), new int[]{0, 0}), TuplesKt.to(Integer.valueOf(R.id.password_dial_key_01), new int[]{0, 1}), TuplesKt.to(Integer.valueOf(R.id.password_dial_key_02), new int[]{0, 2}), TuplesKt.to(Integer.valueOf(R.id.password_dial_key_10), new int[]{1, 0}), TuplesKt.to(Integer.valueOf(R.id.password_dial_key_11), new int[]{1, 1}), TuplesKt.to(Integer.valueOf(R.id.password_dial_key_12), new int[]{1, 2}), TuplesKt.to(Integer.valueOf(R.id.password_dial_key_20), new int[]{2, 0}), TuplesKt.to(Integer.valueOf(R.id.password_dial_key_21), new int[]{2, 1}), TuplesKt.to(Integer.valueOf(R.id.password_dial_key_22), new int[]{2, 2}), TuplesKt.to(Integer.valueOf(R.id.password_dial_key_30), new int[]{3, 0}), TuplesKt.to(Integer.valueOf(R.id.password_dial_key_31), new int[]{3, 1}), TuplesKt.to(Integer.valueOf(R.id.password_dial_key_32), new int[]{3, 2}));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        int width = (((getWidth() - getPaddingLeft()) - getPaddingRight()) - (this.cellSize * 3)) / 2;
        if (width < 0) {
            width = 0;
        }
        getWidth();
        int iVerticalSpacingForWidth = verticalSpacingForWidth(width);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            int[] iArr = this.rowColById.get(Integer.valueOf(childAt.getId()));
            if (iArr != null) {
                int i6 = iArr[0];
                int paddingLeft = ((this.cellSize + width) * iArr[1]) + getPaddingLeft();
                int paddingTop = getPaddingTop();
                int i7 = this.cellSize;
                int i8 = ((i7 + iVerticalSpacingForWidth) * i6) + paddingTop;
                childAt.layout(paddingLeft, i8, paddingLeft + i7, i7 + i8);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = (((size - getPaddingLeft()) - getPaddingRight()) - (this.cellSize * 3)) / 2;
        if (paddingLeft < 0) {
            paddingLeft = 0;
        }
        int iVerticalSpacingForWidth = (verticalSpacingForWidth(paddingLeft) * 3) + (this.cellSize * 4) + getPaddingBottom() + getPaddingTop();
        View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        View.MeasureSpec.makeMeasureSpec(iVerticalSpacingForWidth, 1073741824);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.cellSize, 1073741824);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).measure(iMakeMeasureSpec, iMakeMeasureSpec);
        }
        setMeasuredDimension(FrameLayout.resolveSize(size, i), FrameLayout.resolveSize(iVerticalSpacingForWidth, i2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        return isEnabled() && (view != null ? view.isEnabled() : true);
    }

    public final int verticalSpacingForWidth(int i) throws Resources.NotFoundException {
        int dimensionPixelSize = (((getResources().getDimensionPixelSize(R.dimen.coui_numeric_keyboard_view_height) - getPaddingTop()) - getPaddingBottom()) - (this.cellSize * 4)) / 3;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.coui_password_dial_row_gap_min);
        if (dimensionPixelSize < dimensionPixelSize2) {
            dimensionPixelSize = dimensionPixelSize2;
        }
        int i2 = i / 2;
        return dimensionPixelSize < i2 ? i2 : dimensionPixelSize;
    }

    public PasswordDialMatrixLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ PasswordDialMatrixLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public PasswordDialMatrixLayout(Context context) {
        this(context, null, 0, 6, null);
    }
}
