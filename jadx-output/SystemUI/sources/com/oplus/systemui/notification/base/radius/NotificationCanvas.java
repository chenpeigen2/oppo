package com.oplus.systemui.notification.base.radius;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.oplus.graphics.IOplusCanvas;
import com.oplus.graphics.OplusCanvas;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationCanvas implements IOplusCanvas {
    private final IOplusCanvas oplusCanvas;

    public NotificationCanvas(Canvas canvas) {
        this.oplusCanvas = new OplusCanvas(canvas);
    }

    public void drawSmoothRoundRect(RectF rectF, float f, float f2, Paint paint) {
        this.oplusCanvas.drawSmoothRoundRect(rectF, f, f2, paint, SmoothRoundEx.INSTANCE.getDefaultWeight());
    }

    public void drawSmoothRoundRect(float f, float f2, float f3, float f4, float f5, float f6, Paint paint) {
        this.oplusCanvas.drawSmoothRoundRect(f, f2, f3, f4, f5, f6, paint);
    }

    public void drawSmoothRoundRect(RectF rectF, float f, float f2, Paint paint, float f3) {
        this.oplusCanvas.drawSmoothRoundRect(rectF, f, f2, paint, f3);
    }

    public void drawSmoothRoundRect(float f, float f2, float f3, float f4, float f5, float f6, Paint paint, float f7) {
        this.oplusCanvas.drawSmoothRoundRect(f, f2, f3, f4, f5, f6, paint, f7);
    }
}
