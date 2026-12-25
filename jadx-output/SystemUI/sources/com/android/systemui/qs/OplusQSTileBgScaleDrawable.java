package com.android.systemui.qs;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import com.heytap.accessory.constant.AFConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OplusQSTileBgScaleDrawable extends DrawableWrapper {
    private final Rect bounds;
    public int gravity;
    public float scaleX;
    public float scaleY;
    private final Drawable source;

    public OplusQSTileBgScaleDrawable(Drawable drawable, float f, float f2, int i) {
        super(drawable);
        this.source = drawable;
        this.scaleX = f;
        this.scaleY = f2;
        this.gravity = i;
        this.bounds = new Rect();
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.bounds.set(rect);
        updateScaledBounds();
    }

    public final void setGravity(int i) {
        this.gravity = i;
        updateScaledBounds();
        invalidateSelf();
    }

    public final void updateScaledBounds() {
        int iCenterX;
        int iCenterY;
        int iWidth = (int) (this.bounds.width() * this.scaleX);
        int iHeight = (int) (this.bounds.height() * this.scaleY);
        int i = this.gravity & 7;
        if (i != 3) {
            Rect rect = this.bounds;
            iCenterX = i != 5 ? rect.centerX() - (iWidth / 2) : rect.right - iWidth;
        } else {
            iCenterX = this.bounds.left;
        }
        int i2 = this.gravity & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        if (i2 != 48) {
            Rect rect2 = this.bounds;
            iCenterY = i2 != 80 ? rect2.centerY() - (iHeight / 2) : rect2.bottom - iHeight;
        } else {
            iCenterY = this.bounds.top;
        }
        this.source.setBounds(iCenterX, iCenterY, iWidth + iCenterX, iHeight + iCenterY);
    }
}
