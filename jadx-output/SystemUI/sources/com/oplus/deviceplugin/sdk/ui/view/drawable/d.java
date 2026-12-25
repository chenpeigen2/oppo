package com.oplus.deviceplugin.sdk.ui.view.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class d extends Drawable {
    public final COUIShadowEdgeDrawable a;
    public final Paint b = new Paint(1);
    public int c;

    public d(COUIShadowEdgeDrawable cOUIShadowEdgeDrawable) {
        this.a = cOUIShadowEdgeDrawable;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.a.setBounds(getBounds());
        canvas.drawRect(getBounds(), this.b);
        this.a.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.setColor(this.c);
        Paint paint = this.b;
        paint.setAlpha((paint.getAlpha() * i) / 255);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
    }
}
