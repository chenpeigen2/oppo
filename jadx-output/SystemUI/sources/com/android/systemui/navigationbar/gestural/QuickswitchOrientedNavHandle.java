package com.android.systemui.navigationbar.gestural;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class QuickswitchOrientedNavHandle extends NavigationHandle {
    public int mDeltaRotation;
    public final RectF mTmpBoundsRectF;
    public final int mWidth;

    public QuickswitchOrientedNavHandle(Context context) {
        super(context);
        this.mTmpBoundsRectF = new RectF();
        this.mWidth = context.getResources().getDimensionPixelSize(R.dimen.navigation_home_handle_width);
    }

    public final RectF computeHomeHandleBounds() {
        float width;
        float f;
        float width2;
        float height;
        float f2;
        float f3 = this.mRadius * 2.0f;
        int i = getLocationOnScreen()[1];
        int i2 = this.mDeltaRotation;
        if (i2 == 1) {
            float f4 = this.mBottom;
            width = f4 + f3;
            int i3 = this.mWidth;
            float height2 = ((getHeight() / 2.0f) - (i3 / 2.0f)) - (i / 2.0f);
            f = i3 + height2;
            width2 = f4;
            height = height2;
        } else {
            if (i2 != 3) {
                float f5 = this.mRadius * 2.0f;
                width2 = (getWidth() / 2.0f) - (this.mWidth / 2.0f);
                height = (getHeight() - this.mBottom) - f5;
                width = (this.mWidth / 2.0f) + (getWidth() / 2.0f);
                f2 = f5 + height;
                this.mTmpBoundsRectF.set(width2, height, width, f2);
                return this.mTmpBoundsRectF;
            }
            width = getWidth() - this.mBottom;
            int i4 = this.mWidth;
            height = ((getHeight() / 2.0f) - (i4 / 2.0f)) - (i / 2.0f);
            f = i4 + height;
            width2 = width - f3;
        }
        f2 = f;
        this.mTmpBoundsRectF.set(width2, height, width, f2);
        return this.mTmpBoundsRectF;
    }

    @Override // com.android.systemui.navigationbar.gestural.NavigationHandle, android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectFComputeHomeHandleBounds = computeHomeHandleBounds();
        float f = this.mRadius;
        canvas.drawRoundRect(rectFComputeHomeHandleBounds, f, f, this.mPaint);
    }

    public void setDeltaRotation(int i) {
        this.mDeltaRotation = i;
    }
}
