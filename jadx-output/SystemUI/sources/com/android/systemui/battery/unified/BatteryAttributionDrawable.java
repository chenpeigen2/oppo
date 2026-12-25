package com.android.systemui.battery.unified;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BatteryAttributionDrawable extends DrawableWrapper {
    public int gravity;

    public BatteryAttributionDrawable(Drawable drawable) {
        super(drawable);
        this.gravity = 17;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return 0;
    }

    public final int getGravity() {
        return this.gravity;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        updateBoundsInner();
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.DrawableWrapper
    public void setDrawable(Drawable drawable) {
        super.setDrawable(drawable);
        updateBoundsInner();
    }

    public final void setGravity(int i) {
        this.gravity = i;
        updateBoundsInner();
    }

    public final void updateBoundsInner() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float fMin = Math.min(getBounds().width() / drawable.getIntrinsicWidth(), getBounds().height() / drawable.getIntrinsicHeight());
        float intrinsicWidth = drawable.getIntrinsicWidth() * fMin;
        float intrinsicHeight = fMin * drawable.getIntrinsicHeight();
        int i = this.gravity;
        if (i == 17) {
            float fWidth = (getBounds().width() - intrinsicWidth) / 2.0f;
            float fHeight = (getBounds().height() - intrinsicHeight) / 2.0f;
            drawable.setBounds(MathKt.roundToInt(getBounds().left + fWidth), MathKt.roundToInt(getBounds().top + fHeight), MathKt.roundToInt(getBounds().left + fWidth + intrinsicWidth), MathKt.roundToInt(getBounds().top + fHeight + intrinsicHeight));
        } else if (i == 3) {
            drawable.setBounds(getBounds().left, getBounds().top, (int) Math.ceil(getBounds().left + intrinsicWidth), (int) Math.ceil(getBounds().top + intrinsicHeight));
        }
    }
}
