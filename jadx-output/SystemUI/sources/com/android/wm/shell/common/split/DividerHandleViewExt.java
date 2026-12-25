package com.android.wm.shell.common.split;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.android.wm.shell.R;
import com.oplus.splitscreen.SplitToggleHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class DividerHandleViewExt {
    private static final int CIRCLE_NUM = 3;
    private final int mCircleDiameter;
    private final boolean mEnable;
    private final Paint mPaint;

    public DividerHandleViewExt(Context context) {
        Paint paint = new Paint();
        this.mPaint = paint;
        this.mEnable = SplitToggleHelper.getInstance().mHasColorSplitFeature;
        this.mCircleDiameter = context.getResources().getDimensionPixelSize(R.dimen.divider_handle_view_circle_diameter);
        paint.setColor(context.getResources().getColor(R.color.docked_divider_handle_color, null));
        paint.setAntiAlias(true);
    }

    public boolean onDraw(View view, Canvas canvas) {
        int i = 0;
        if (!this.mEnable) {
            return false;
        }
        int i2 = this.mCircleDiameter / 2;
        int width = view.getWidth();
        int height = view.getHeight();
        if (width < height) {
            int i3 = (width / 2) - i2;
            int i4 = (height / 2) - (i2 * 5);
            while (i < 3) {
                int i5 = i2 * 2;
                float f = i2;
                canvas.drawRoundRect(i3, i4, i3 + i5, i5 + i4, f, f, this.mPaint);
                i4 += i2 * 4;
                i++;
            }
            return true;
        }
        int i6 = (width / 2) - (i2 * 5);
        int i7 = (height / 2) - i2;
        while (i < 3) {
            int i8 = i2 * 2;
            float f2 = i2;
            canvas.drawRoundRect(i6, i7, i6 + i8, i8 + i7, f2, f2, this.mPaint);
            i6 += i2 * 4;
            i++;
        }
        return true;
    }

    public boolean setTouching(boolean z, boolean z2) {
        return this.mEnable;
    }
}
