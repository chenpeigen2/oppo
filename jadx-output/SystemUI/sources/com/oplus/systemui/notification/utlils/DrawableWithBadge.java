package com.oplus.systemui.notification.utlils;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DrawableWithBadge extends DrawableWrapper {
    public float badgeCornerRadiusFraction;
    public float badgeSizeScale;
    public boolean badgeSquareBounds;
    private Drawable bottomRightBadge;
    private final Rect contentRect;
    private final Rect insetRect;
    public int intrinsicContentSizePx;
    private final Rect layoutBounds;
    private final Path mBottomBadgePath;
    private final Path mIconPath;
    private final Path mTopBadgePath;
    public float mainPaddingFactor;
    public int overflowBottomPx;
    public int overflowEndPx;
    private Drawable topRightBadge;
    public final boolean useFlavorTwoClip;

    public DrawableWithBadge(Drawable drawable) {
        super(drawable);
        this.mIconPath = new Path();
        this.mBottomBadgePath = new Path();
        this.mTopBadgePath = new Path();
        this.layoutBounds = new Rect();
        this.contentRect = new Rect();
        this.insetRect = new Rect();
        FlavorTwoFeatureOption.INSTANCE.getClass();
        this.useFlavorTwoClip = FlavorTwoFeatureOption.isFlavorTwoDeviceExpLessThanC();
    }

    public static void updatePath(Path path, Rect rect) {
        path.reset();
        RectF rectF = rect != null ? new RectF(rect) : new RectF();
        float fHeight = rectF.height() / 2.0f;
        path.addRoundRect(rectF, fHeight, fHeight, Path.Direction.CW);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!this.useFlavorTwoClip) {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                drawable.draw(canvas);
            }
            drawBadgeWithOptionalClip(canvas, this.bottomRightBadge, this.mBottomBadgePath);
            drawBadgeWithOptionalClip(canvas, this.topRightBadge, this.mTopBadgePath);
            return;
        }
        Path path = this.mIconPath;
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            Drawable drawable2 = getDrawable();
            if (drawable2 != null) {
                drawable2.draw(canvas);
            }
            canvas.restoreToCount(iSave);
            Drawable drawable3 = this.bottomRightBadge;
            if (drawable3 != null) {
                Path path2 = this.mBottomBadgePath;
                iSave = canvas.save();
                canvas.clipPath(path2);
                try {
                    drawable3.draw(canvas);
                } finally {
                }
            }
            Drawable drawable4 = this.topRightBadge;
            if (drawable4 != null) {
                Path path3 = this.mTopBadgePath;
                iSave = canvas.save();
                canvas.clipPath(path3);
                try {
                    drawable4.draw(canvas);
                } finally {
                }
            }
        } finally {
        }
    }

    public final void drawBadgeWithOptionalClip(Canvas canvas, Drawable drawable, Path path) {
        if (drawable == null) {
            return;
        }
        if (this.badgeCornerRadiusFraction <= 0.0f || path.isEmpty()) {
            drawable.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            drawable.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getIntrinsicHeight() {
        /*
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.getDrawable()
            if (r0 == 0) goto L1d
            int r0 = r0.getIntrinsicHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r0.intValue()
            if (r1 <= 0) goto L15
            goto L16
        L15:
            r0 = 0
        L16:
            if (r0 == 0) goto L1d
            int r0 = r0.intValue()
            goto L1f
        L1d:
            int r0 = r2.intrinsicContentSizePx
        L1f:
            int r2 = r2.overflowBottomPx
            int r0 = r0 + r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.utlils.DrawableWithBadge.getIntrinsicHeight():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getIntrinsicWidth() {
        /*
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.getDrawable()
            if (r0 == 0) goto L1d
            int r0 = r0.getIntrinsicWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r0.intValue()
            if (r1 <= 0) goto L15
            goto L16
        L15:
            r0 = 0
        L16:
            if (r0 == 0) goto L1d
            int r0 = r0.intValue()
            goto L1f
        L1d:
            int r0 = r2.intrinsicContentSizePx
        L1f:
            int r2 = r2.overflowEndPx
            int r0 = r0 + r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.utlils.DrawableWithBadge.getIntrinsicWidth():int");
    }

    public final void layoutChildren(Rect rect) {
        if (rect.isEmpty()) {
            return;
        }
        int iWidth = rect.width() - this.overflowEndPx;
        if (iWidth < 0) {
            iWidth = 0;
        }
        int iHeight = rect.height() - this.overflowBottomPx;
        int i = iHeight >= 0 ? iHeight : 0;
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = i2 + iWidth;
        int i5 = i + i3;
        this.contentRect.set(i2, i3, i4, i5);
        Rect rect2 = this.insetRect;
        Rect rect3 = this.contentRect;
        float f = this.mainPaddingFactor;
        if (f <= 0.0f) {
            rect2.set(rect3);
        } else {
            int iWidth2 = (int) (rect3.width() * f);
            rect2.set(rect3.left + iWidth2, rect3.top + iWidth2, rect3.right - iWidth2, rect3.bottom - iWidth2);
        }
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setBounds(this.insetRect);
        }
        int i6 = (int) (iWidth * this.badgeSizeScale);
        if (i6 < 1) {
            i6 = 1;
        }
        int i7 = (i4 - i6) + this.overflowEndPx;
        int i8 = (i5 - i6) + this.overflowBottomPx;
        boolean z = this.badgeSquareBounds;
        Drawable drawable2 = this.bottomRightBadge;
        if (z) {
            if (drawable2 != null) {
                drawable2.setBounds(i7, i8, i7 + i6, i8 + i6);
            }
            Drawable drawable3 = this.topRightBadge;
            if (drawable3 != null) {
                drawable3.setBounds(i7, i3, i7 + i6, i6 + i3);
            }
        } else {
            if (drawable2 != null) {
                drawable2.setBounds(i7, i8, rect.right, rect.bottom);
            }
            Drawable drawable4 = this.topRightBadge;
            if (drawable4 != null) {
                drawable4.setBounds(i7, i3, rect.right, i6 + i3);
            }
        }
        if (!this.useFlavorTwoClip) {
            Path path = this.mBottomBadgePath;
            Drawable drawable5 = this.bottomRightBadge;
            updateBadgeRoundRectPath(path, drawable5 != null ? drawable5.getBounds() : null);
            Path path2 = this.mTopBadgePath;
            Drawable drawable6 = this.topRightBadge;
            updateBadgeRoundRectPath(path2, drawable6 != null ? drawable6.getBounds() : null);
            return;
        }
        Path path3 = this.mIconPath;
        Drawable drawable7 = getDrawable();
        updatePath(path3, drawable7 != null ? drawable7.getBounds() : null);
        Path path4 = this.mBottomBadgePath;
        Drawable drawable8 = this.bottomRightBadge;
        updatePath(path4, drawable8 != null ? drawable8.getBounds() : null);
        Path path5 = this.mTopBadgePath;
        Drawable drawable9 = this.topRightBadge;
        updatePath(path5, drawable9 != null ? drawable9.getBounds() : null);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.layoutBounds.set(rect);
        layoutChildren(this.layoutBounds);
    }

    public final void relayoutIfHasBounds() {
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            return;
        }
        this.layoutBounds.set(bounds);
        layoutChildren(this.layoutBounds);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setAlpha(i);
        }
        Drawable drawable2 = this.bottomRightBadge;
        if (drawable2 != null) {
            drawable2.setAlpha(i);
        }
        Drawable drawable3 = this.topRightBadge;
        if (drawable3 != null) {
            drawable3.setAlpha(i);
        }
    }

    public final void setBadge(Drawable drawable, Drawable drawable2) {
        this.bottomRightBadge = drawable;
        this.topRightBadge = drawable2;
        relayoutIfHasBounds();
    }

    public final void setBadgeCornerRadiusFraction(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.badgeCornerRadiusFraction = f;
        relayoutIfHasBounds();
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setColorFilter(getColorFilter());
        }
        Drawable drawable2 = this.bottomRightBadge;
        if (drawable2 != null) {
            drawable2.setColorFilter(getColorFilter());
        }
        Drawable drawable3 = this.topRightBadge;
        if (drawable3 != null) {
            drawable3.setColorFilter(getColorFilter());
        }
    }

    public final void updateBadgeRoundRectPath(Path path, Rect rect) {
        path.reset();
        if (rect != null) {
            RectF rectF = new RectF(rect);
            if (this.badgeCornerRadiusFraction <= 0.0f) {
                return;
            }
            float fWidth = rectF.width() * this.badgeCornerRadiusFraction;
            float fHeight = rectF.height() / 2.0f;
            if (fWidth > fHeight) {
                fWidth = fHeight;
            }
            path.addRoundRect(rectF, fWidth, fWidth, Path.Direction.CW);
        }
    }

    public final void setBadge(Drawable drawable) {
        setBadge(drawable, null);
    }
}
