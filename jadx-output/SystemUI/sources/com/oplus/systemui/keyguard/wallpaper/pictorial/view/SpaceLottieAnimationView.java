package com.oplus.systemui.keyguard.wallpaper.pictorial.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.airbnb.lottie.LottieAnimationView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SpaceLottieAnimationView extends LottieAnimationView {
    private final Path path;
    public RectF rectF;

    public SpaceLottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.path = new Path();
    }

    public final int convertDpToPixel(float f, Context context) {
        return (int) ((context.getResources().getDisplayMetrics().densityDpi / 160.0f) * f);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.clipPath(this.path);
        super.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.rectF = new RectF(0.0f, 0.0f, i, i2);
        this.path.reset();
        int iConvertDpToPixel = convertDpToPixel(1.0f, getContext());
        Path path = this.path;
        RectF rectF = this.rectF;
        if (rectF == null) {
            rectF = null;
        }
        float f = iConvertDpToPixel;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        this.path.close();
    }

    public SpaceLottieAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public /* synthetic */ SpaceLottieAnimationView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public SpaceLottieAnimationView(Context context) {
        this(context, null, 6, 0);
    }
}
