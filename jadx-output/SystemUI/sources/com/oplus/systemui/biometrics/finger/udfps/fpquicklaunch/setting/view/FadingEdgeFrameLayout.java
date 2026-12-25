package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FadingEdgeFrameLayout extends FrameLayout {
    public int bottomFadeLength;
    private Shader bottomShader;
    private final Paint fadePaint;
    public int topFadeLength;
    private Shader topShader;

    public FadingEdgeFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.fadePaint = paint;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0 || (this.topFadeLength <= 0 && this.bottomFadeLength <= 0)) {
            super.dispatchDraw(canvas);
            return;
        }
        float f2 = width;
        float f3 = height;
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, f2, f3, null);
        super.dispatchDraw(canvas);
        if (this.topFadeLength > 0) {
            if (this.topShader == null) {
                this.topShader = new LinearGradient(0.0f, 0.0f, 0.0f, this.topFadeLength, 0, -16777216, Shader.TileMode.CLAMP);
            }
            this.fadePaint.setShader(this.topShader);
            canvas.drawRect(0.0f, 0.0f, f2, this.topFadeLength, this.fadePaint);
        }
        if (this.bottomFadeLength > 0) {
            if (this.bottomShader == null) {
                LinearGradient linearGradient = new LinearGradient(0.0f, height - this.bottomFadeLength, 0.0f, f3, -16777216, 0, Shader.TileMode.CLAMP);
                f = f3;
                this.bottomShader = linearGradient;
            } else {
                f = f3;
            }
            this.fadePaint.setShader(this.bottomShader);
            canvas2 = canvas;
            canvas2.drawRect(0.0f, height - this.bottomFadeLength, f2, f, this.fadePaint);
        } else {
            canvas2 = canvas;
        }
        canvas2.restoreToCount(iSaveLayer);
    }

    public final int getBottomFadeLength() {
        return this.bottomFadeLength;
    }

    public final int getTopFadeLength() {
        return this.topFadeLength;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.topShader = null;
        this.bottomShader = null;
    }

    public final void setBottomFadeLength(int i) {
        if (this.bottomFadeLength != i) {
            this.bottomFadeLength = i;
            this.bottomShader = null;
            invalidate();
        }
    }

    public final void setTopFadeLength(int i) {
        if (this.topFadeLength != i) {
            this.topFadeLength = i;
            this.topShader = null;
            invalidate();
        }
    }

    public FadingEdgeFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ FadingEdgeFrameLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public FadingEdgeFrameLayout(Context context) {
        this(context, null, 0, 6, null);
    }
}
