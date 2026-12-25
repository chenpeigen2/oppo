package com.oplus.systemui.volume.utils.material;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.systemui.volume.utils.material.OplusVolumeBarMaterialHost;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusVolumeBackgroundWrapper extends Drawable implements Drawable.Callback {
    private final Drawable content;
    private OplusVolumeShapeGeometryResolver geometryResolver;
    private OplusVolumeShapeGeometry shapeGeometry = OplusVolumeShapeGeometry.EMPTY;
    private final Path blurClipPath = new Path();

    public OplusVolumeBackgroundWrapper(Drawable drawable) {
        this.content = drawable;
        drawable.setCallback(this);
    }

    public final void applyShapeGeometry(OplusVolumeShapeGeometry oplusVolumeShapeGeometry) {
        if (oplusVolumeShapeGeometry.isEmpty()) {
            return;
        }
        this.shapeGeometry = oplusVolumeShapeGeometry;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        OplusVolumeShapePressDrawOverride oplusVolumeShapePressDrawOverrideResolvePressDrawOverride;
        OplusVolumeShapeGeometryResolver oplusVolumeShapeGeometryResolver = this.geometryResolver;
        if (oplusVolumeShapeGeometryResolver != null) {
            oplusVolumeShapePressDrawOverrideResolvePressDrawOverride = ((OplusVolumeBarMaterialHost.AnonymousClass1) oplusVolumeShapeGeometryResolver).this$0.resolvePressDrawOverride(getBounds());
        } else {
            oplusVolumeShapePressDrawOverrideResolvePressDrawOverride = null;
        }
        if (oplusVolumeShapePressDrawOverrideResolvePressDrawOverride != null) {
            if (oplusVolumeShapePressDrawOverrideResolvePressDrawOverride.getDrawBounds().isEmpty() || oplusVolumeShapePressDrawOverrideResolvePressDrawOverride.getShapeClipRect().isEmpty()) {
                this.content.draw(canvas);
                return;
            }
            Rect rect = new Rect(getBounds());
            try {
                setBounds(oplusVolumeShapePressDrawOverrideResolvePressDrawOverride.getDrawBounds());
                OplusVolumeBlurDrawableFinder.syncTintCornerRadius(this, oplusVolumeShapePressDrawOverrideResolvePressDrawOverride.getCornerRadius());
                int iSave = canvas.save();
                OplusVolumeShapePathHelper.buildClipPath(this.blurClipPath, oplusVolumeShapePressDrawOverrideResolvePressDrawOverride.getShapeClipRect(), oplusVolumeShapePressDrawOverrideResolvePressDrawOverride.getCornerRadius(), oplusVolumeShapePressDrawOverrideResolvePressDrawOverride.getCornerWeight(), oplusVolumeShapePressDrawOverrideResolvePressDrawOverride.getSmoothCorner());
                canvas.clipPath(this.blurClipPath);
                OplusVolumeBlurDrawableFinder.drawPressBackgroundLayers(this.content, canvas, oplusVolumeShapePressDrawOverrideResolvePressDrawOverride.getDrawBounds(), oplusVolumeShapePressDrawOverrideResolvePressDrawOverride.getCornerRadius(), oplusVolumeShapePressDrawOverrideResolvePressDrawOverride.getBlurBoundsOutsetPx());
                canvas.restoreToCount(iSave);
                return;
            } finally {
                setBounds(rect);
            }
        }
        boolean z = false;
        if (!getBounds().isEmpty() && !this.shapeGeometry.isEmpty()) {
            AutoBlurDrawable autoBlurDrawableFindPlatformAutoBlurDrawable = OplusVolumeBlurDrawableFinder.findPlatformAutoBlurDrawable(this);
            if (autoBlurDrawableFindPlatformAutoBlurDrawable != null) {
                BlurConfig blurConfig = autoBlurDrawableFindPlatformAutoBlurDrawable.getViewBlurProxy().getBlurConfig();
                if (blurConfig.getEnableStaticBlurCorner() || blurConfig.getGradientStrokeLineParam() != null) {
                    z = true;
                }
            }
            z = !z;
        }
        if (!z) {
            this.content.draw(canvas);
            return;
        }
        int iSave2 = canvas.save();
        OplusVolumeShapePathHelper.buildBlurClipPath(this.blurClipPath, this.shapeGeometry);
        canvas.clipPath(this.blurClipPath);
        this.content.draw(canvas);
        canvas.restoreToCount(iSave2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.content.getAlpha();
    }

    public final Drawable getContent() {
        return this.content;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.content.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (drawable == this.content && (callback instanceof View)) {
            ((View) callback).invalidate();
        } else if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.content.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.content.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.content.setColorFilter(colorFilter);
    }

    public final void setGeometryResolver(OplusVolumeShapeGeometryResolver oplusVolumeShapeGeometryResolver) {
        this.geometryResolver = oplusVolumeShapeGeometryResolver;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}
