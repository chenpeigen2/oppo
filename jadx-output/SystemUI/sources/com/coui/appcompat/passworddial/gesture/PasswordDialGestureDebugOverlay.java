package com.coui.appcompat.passworddial.gesture;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PasswordDialGestureDebugOverlay extends View {
    private final Paint dashStrokePaint;
    private final Paint fillPaint;
    private final Paint labelPaint;
    private final Paint legendPaint;
    private PasswordDialGestureRegionSnapshot snapshot;
    private final Paint strokePaint;
    public static final Companion Companion = new Companion();
    public static final int COLOR_HOST_STROKE = Color.parseColor("#4FC3F7");
    public static final int COLOR_LEFT_FILL = Color.parseColor("#33F44336");
    public static final int COLOR_LEFT_STROKE = Color.parseColor("#CCF44336");
    public static final int COLOR_CENTER_FILL = Color.parseColor("#334CAF50");
    public static final int COLOR_CENTER_STROKE = Color.parseColor("#CC4CAF50");
    public static final int COLOR_RIGHT_FILL = Color.parseColor("#33FFEB3B");
    public static final int COLOR_RIGHT_STROKE = Color.parseColor("#CCFFEB3B");
    public static final int COLOR_ACTIVE_STROKE = -1;
    public static final int COLOR_DIAL_STROKE = Color.parseColor("#FFFF9800");
    public static final int COLOR_PANEL_STROKE = Color.parseColor("#FF03A9F4");
    public static final int COLOR_KEY_DEFER_FILL = Color.parseColor("#669C27B0");
    public static final int COLOR_KEY_HINT_FILL = Color.parseColor("#339C27B0");
    public static final int COLOR_KEY_DEFER_STROKE = Color.parseColor("#CC9C27B0");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PasswordDialGestureDebugOverlay(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(dp(1.5f));
        this.strokePaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(dp(1.0f));
        paint3.setPathEffect(new DashPathEffect(new float[]{dp(6.0f), dp(4.0f)}, 0.0f));
        this.dashStrokePaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(-1);
        paint4.setTextSize(dp(11.0f));
        paint4.setShadowLayer(dp(2.0f), 0.0f, 0.0f, -16777216);
        this.labelPaint = paint4;
        Paint paint5 = new Paint(1);
        paint5.setColor(Color.parseColor("#E6FFFFFF"));
        paint5.setTextSize(dp(10.0f));
        paint5.setShadowLayer(dp(2.0f), 0.0f, 0.0f, -16777216);
        this.legendPaint = paint5;
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(4);
        setWillNotDraw(false);
    }

    public final float dp(float f) {
        return f * getResources().getDisplayMetrics().density;
    }

    public final void drawBand(Canvas canvas, RectF rectF, int i, int i2, String str) {
        this.fillPaint.setColor(i);
        canvas.drawRect(rectF, this.fillPaint);
        this.strokePaint.setColor(i2);
        this.strokePaint.setStrokeWidth(dp(1.0f));
        canvas.drawRect(rectF, this.strokePaint);
        drawLabel(canvas, str, dp(6.0f) + rectF.left, dp(36.0f) + rectF.top, false);
    }

    public final void drawKeyDeferRects(Canvas canvas, List list, boolean z) {
        this.fillPaint.setColor(z ? COLOR_KEY_HINT_FILL : COLOR_KEY_DEFER_FILL);
        this.strokePaint.setColor(COLOR_KEY_DEFER_STROKE);
        this.strokePaint.setStrokeWidth(dp(1.5f));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RectF rectF = (RectF) it.next();
            canvas.drawRoundRect(rectF, dp(34.0f), dp(34.0f), this.fillPaint);
            canvas.drawRoundRect(rectF, dp(34.0f), dp(34.0f), this.strokePaint);
        }
        if (list.isEmpty()) {
            return;
        }
        RectF rectF2 = (RectF) list.get(0);
        drawLabel(canvas, z ? "按键区(面板模式仍绘制)" : "按键让位(不启抛滑)", rectF2.left, rectF2.top - dp(4.0f), true);
    }

    public final void drawLabel(Canvas canvas, String str, float f, float f2, boolean z) {
        Paint.FontMetrics fontMetrics = this.labelPaint.getFontMetrics();
        canvas.drawText(str, f, f2 - (z ? fontMetrics.descent : fontMetrics.ascent), this.labelPaint);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x01da  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDraw(android.graphics.Canvas r18) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.passworddial.gesture.PasswordDialGestureDebugOverlay.onDraw(android.graphics.Canvas):void");
    }

    public final void updateSnapshot(PasswordDialGestureRegionSnapshot passwordDialGestureRegionSnapshot) {
        this.snapshot = passwordDialGestureRegionSnapshot;
        invalidate();
    }

    public PasswordDialGestureDebugOverlay(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public /* synthetic */ PasswordDialGestureDebugOverlay(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public PasswordDialGestureDebugOverlay(Context context) {
        this(context, null, 6, 0);
    }
}
