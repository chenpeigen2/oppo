package com.oplus.systemui;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Size;
import com.android.systemui.OplusScreenDecorHwcLayerEx;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusScreenDecorHwcLayerExImpl extends OplusScreenDecorHwcLayerEx {
    public boolean hasBottomRoundedCorner;
    public boolean hasCutout;
    public boolean hasTopRoundedCorner;
    private Drawable oplusCutoutDrawable;
    private Drawable oplusRoundedCornerDrawableBottomLeft;
    private Drawable oplusRoundedCornerDrawableBottomRight;
    private Drawable oplusRoundedCornerDrawableTopLeft;
    private Drawable oplusRoundedCornerDrawableTopRight;
    private Size oplusRoundedCornerTopSize = new Size(0, 0);
    private Size oplusRoundedCornerBottomSize = new Size(0, 0);
    private Size oplusCutoutSize = new Size(0, 0);

    public static void drawAt(Canvas canvas, Function3 function3, Drawable drawable, Size size, int i, int i2) {
        canvas.save();
        canvas.translate(i, i2);
        function3.invoke(canvas, drawable, size);
        canvas.restore();
    }

    @Override // com.android.systemui.OplusScreenDecorHwcLayerEx
    public void drawCutout(Canvas canvas, int i, int i2, Function3 function3) {
        if (this.hasCutout) {
            Drawable drawable = this.oplusCutoutDrawable;
            Size size = this.oplusRoundedCornerTopSize;
            drawAt(canvas, function3, drawable, size, (i - size.getWidth()) / 2, 0);
        }
    }

    @Override // com.android.systemui.OplusScreenDecorHwcLayerEx
    public void drawRoundedCorners(Canvas canvas, int i, int i2, Function3 function3) {
        boolean z = this.hasTopRoundedCorner;
        if (z || this.hasBottomRoundedCorner) {
            if (z) {
                drawAt(canvas, function3, this.oplusRoundedCornerDrawableTopLeft, this.oplusRoundedCornerTopSize, 0, 0);
                Drawable drawable = this.oplusRoundedCornerDrawableTopRight;
                Size size = this.oplusRoundedCornerTopSize;
                drawAt(canvas, function3, drawable, size, i - size.getWidth(), 0);
            }
            if (this.hasBottomRoundedCorner) {
                Drawable drawable2 = this.oplusRoundedCornerDrawableBottomLeft;
                Size size2 = this.oplusRoundedCornerBottomSize;
                drawAt(canvas, function3, drawable2, size2, 0, i2 - size2.getHeight());
                Drawable drawable3 = this.oplusRoundedCornerDrawableBottomRight;
                Size size3 = this.oplusRoundedCornerBottomSize;
                drawAt(canvas, function3, drawable3, size3, i - size3.getWidth(), i2 - this.oplusRoundedCornerBottomSize.getHeight());
            }
        }
    }

    @Override // com.android.systemui.OplusScreenDecorHwcLayerEx
    public boolean isRoundedCornerExistenceAndSizeSame(boolean z, boolean z2, Size size, Size size2) {
        return z == this.hasTopRoundedCorner && z2 == this.hasBottomRoundedCorner && Intrinsics.areEqual(size, this.oplusRoundedCornerTopSize) && Intrinsics.areEqual(size2, this.oplusRoundedCornerBottomSize);
    }

    @Override // com.android.systemui.OplusScreenDecorHwcLayerEx
    public void updateCutoutDrawable(Drawable drawable) {
        this.oplusCutoutDrawable = drawable;
        if (drawable != null) {
            drawable.setBounds(0, 0, this.oplusCutoutSize.getWidth(), this.oplusCutoutSize.getHeight());
        }
    }

    @Override // com.android.systemui.OplusScreenDecorHwcLayerEx
    public boolean updateCutoutExistenceAndSize(boolean z, Size size) {
        if (this.hasCutout == z && Intrinsics.areEqual(size, this.oplusCutoutSize)) {
            return false;
        }
        this.hasCutout = z;
        this.oplusCutoutSize = size;
        Drawable drawable = this.oplusCutoutDrawable;
        if (drawable == null) {
            return true;
        }
        drawable.setBounds(0, 0, size.getWidth(), this.oplusCutoutSize.getHeight());
        return true;
    }

    @Override // com.android.systemui.OplusScreenDecorHwcLayerEx
    public void updateRoundedCornerDrawable(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        this.oplusRoundedCornerDrawableTopLeft = drawable;
        this.oplusRoundedCornerDrawableTopRight = drawable2;
        this.oplusRoundedCornerDrawableBottomLeft = drawable3;
        this.oplusRoundedCornerDrawableBottomRight = drawable4;
        updateRoundedCornerDrawableBounds();
    }

    public final void updateRoundedCornerDrawableBounds() {
        Drawable drawable = this.oplusRoundedCornerDrawableTopLeft;
        if (drawable != null) {
            drawable.setBounds(0, 0, this.oplusRoundedCornerTopSize.getWidth(), this.oplusRoundedCornerTopSize.getHeight());
        }
        Drawable drawable2 = this.oplusRoundedCornerDrawableTopRight;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, this.oplusRoundedCornerTopSize.getWidth(), this.oplusRoundedCornerTopSize.getHeight());
        }
        Drawable drawable3 = this.oplusRoundedCornerDrawableBottomLeft;
        if (drawable3 != null) {
            drawable3.setBounds(0, 0, this.oplusRoundedCornerBottomSize.getWidth(), this.oplusRoundedCornerBottomSize.getHeight());
        }
        Drawable drawable4 = this.oplusRoundedCornerDrawableBottomRight;
        if (drawable4 != null) {
            drawable4.setBounds(0, 0, this.oplusRoundedCornerBottomSize.getWidth(), this.oplusRoundedCornerBottomSize.getHeight());
        }
    }

    @Override // com.android.systemui.OplusScreenDecorHwcLayerEx
    public boolean updateRoundedCornerExistenceAndSize(boolean z, boolean z2, Size size, Size size2) {
        if (z == this.hasTopRoundedCorner && z2 == this.hasBottomRoundedCorner && Intrinsics.areEqual(size, this.oplusRoundedCornerTopSize) && Intrinsics.areEqual(size2, this.oplusRoundedCornerBottomSize)) {
            return false;
        }
        this.hasTopRoundedCorner = z;
        this.hasBottomRoundedCorner = z2;
        this.oplusRoundedCornerTopSize = size;
        this.oplusRoundedCornerBottomSize = size2;
        updateRoundedCornerDrawableBounds();
        return true;
    }
}
