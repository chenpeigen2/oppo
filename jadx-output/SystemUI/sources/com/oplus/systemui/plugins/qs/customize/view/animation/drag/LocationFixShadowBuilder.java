package com.oplus.systemui.plugins.qs.customize.view.animation.drag;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.HardwareRenderer;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RenderNode;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class LocationFixShadowBuilder extends View.DragShadowBuilder {
    private Bitmap bitmap;
    public final int initialShadowPointX;
    public final int initialShadowPointY;

    public LocationFixShadowBuilder(int i, int i2, View view, boolean z) {
        super(view);
        this.initialShadowPointX = i;
        this.initialShadowPointY = i2;
        if (z) {
            RenderNode renderNode = new RenderNode("Bitmap CloneContent");
            renderNode.setPosition(0, 0, view.getWidth(), view.getHeight());
            view.draw(renderNode.beginRecording());
            renderNode.endRecording();
            this.bitmap = HardwareRenderer.createHardwareBitmap(renderNode, view.getWidth(), view.getHeight());
        }
    }

    @Override // android.view.View.DragShadowBuilder
    public void onDrawShadow(Canvas canvas) {
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View.DragShadowBuilder
    public void onProvideShadowMetrics(Point point, Point point2) {
        point.set(getView().getWidth(), getView().getHeight());
        point2.set(this.initialShadowPointX, this.initialShadowPointY);
    }
}
