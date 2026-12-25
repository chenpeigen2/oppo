package com.coui.appcompat.shadowedge;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIShadowEdgeDrawable extends Drawable {
    public float mDensity;
    private final Paint mPaint = new Paint(1);
    public boolean mDrawableEnabled = true;
    private ShadowEdgeShader mShader = new ShadowEdgeShader();
    private BlendMode mBlendMode = BlendMode.SRC_OVER;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.mDrawableEnabled && canvas.isHardwareAccelerated()) {
            Paint paint = this.mPaint;
            ShadowEdgeShader shadowEdgeShader = this.mShader;
            paint.setShader(shadowEdgeShader != null ? shadowEdgeShader.getRuntimeShader() : null);
            this.mPaint.setBlendMode(this.mBlendMode);
            canvas.drawPaint(this.mPaint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Context context;
        super.onBoundsChange(rect);
        if (rect.width() < 0 || rect.height() < 0) {
            return;
        }
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setResolution(rect.width(), rect.height());
            shadowEdgeShader.setSize(rect.width(), rect.height());
            if (this.mDensity <= 0.0f && (getCallback() instanceof View) && (context = ((View) getCallback()).getContext()) != null) {
                shadowEdgeShader.setDensity(context.getResources().getDisplayMetrics().density);
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mPaint.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public final COUIShadowEdgeDrawable setCornerRadius(float f) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setCornerRadius(f);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setCornerType(int i) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setCornerType(i);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setDensity(float f) {
        if (this.mDensity == f) {
            return this;
        }
        this.mDensity = f;
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setDensity(f);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setDrawableEnabled(boolean z) {
        if (this.mDrawableEnabled != z) {
            this.mDrawableEnabled = z;
            invalidateSelf();
        }
        return this;
    }

    public final COUIShadowEdgeDrawable setEdgeEnable(boolean z) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setEdgeEnable(z);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setEdgeStyle(IShadowEdgeEffect.EdgeStyle edgeStyle) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setEdgeStyle(edgeStyle);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setFadeAlpha(float f, float f2) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setFadeAlpha(f, f2);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setFadeWidthScale(float f) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setFadeWidthScale(f);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setIsDarkMode(boolean z) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setIsDarkMode(z);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setLineAlpha(float f) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setLineAlpha(f);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setLineAngle(float f) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setLineAngle(f);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setLineWidth(float f) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setLineWidth(f);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setPaintBlendMode(BlendMode blendMode) {
        this.mBlendMode = blendMode;
        return this;
    }

    public final COUIShadowEdgeDrawable setResolution(float f, float f2) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setResolution(f, f2);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setShadowEnable(boolean z) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setShadowEnable(z);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setShadowStyle(IShadowEdgeEffect.ShadowStyle shadowStyle) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setShadowStyle(shadowStyle);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setSize(float f, float f2) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setSize(f, f2);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setWeight(float f) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setWeight(f);
        }
        invalidateSelf();
        return this;
    }

    public final COUIShadowEdgeDrawable setCornerRadius(float f, float f2, float f3, float f4) {
        ShadowEdgeShader shadowEdgeShader = this.mShader;
        if (shadowEdgeShader != null) {
            shadowEdgeShader.setCornerRadius(f, f2, f3, f4);
        }
        invalidateSelf();
        return this;
    }
}
