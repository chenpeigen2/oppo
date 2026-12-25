package com.oplus.deviceplugin.sdk.ui.view.battery;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BatteryIconContainer extends FrameLayout {
    public final Paint a;
    public final Drawable b;
    public View c;

    public BatteryIconContainer(Context context) {
        super(context);
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.a = paint;
        Drawable drawable = getContext().getDrawable(R.drawable.battery_charge_bolt_hole);
        this.b = drawable != null ? drawable.mutate() : null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable drawable;
        View view = this.c;
        if (view == null || view.getVisibility() != 0) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() == R.id.charging && (drawable = this.b) != null && view.getWidth() > 0 && view.getHeight() > 0) {
                int iSaveLayer2 = canvas.saveLayer(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), this.a);
                canvas.translate(view.getLeft(), view.getTop());
                drawable.setBounds(0, 0, view.getWidth(), view.getHeight());
                drawable.draw(canvas);
                canvas.restoreToCount(iSaveLayer2);
            }
            drawChild(canvas, childAt, getDrawingTime());
        }
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.c = findViewById(R.id.charging);
    }

    public BatteryIconContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.a = paint;
        Drawable drawable = getContext().getDrawable(R.drawable.battery_charge_bolt_hole);
        this.b = drawable != null ? drawable.mutate() : null;
    }
}
