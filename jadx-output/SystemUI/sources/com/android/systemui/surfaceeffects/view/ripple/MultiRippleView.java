package com.android.systemui.surfaceeffects.view.ripple;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MultiRippleView extends View {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MultiRippleView";
    private final Paint ripplePaint;
    private final ArrayList<RippleAnimation> ripples;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MultiRippleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ripples = new ArrayList<>();
        this.ripplePaint = new Paint();
    }

    public static /* synthetic */ void getRipples$annotations() {
    }

    public final ArrayList<RippleAnimation> getRipples() {
        return this.ripples;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (canvas.isHardwareAccelerated()) {
            ArrayList<RippleAnimation> arrayList = this.ripples;
            int size = arrayList.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                RippleAnimation rippleAnimation = arrayList.get(i);
                i++;
                RippleAnimation rippleAnimation2 = rippleAnimation;
                this.ripplePaint.setShader(rippleAnimation2.getRippleShader());
                canvas.drawPaint(this.ripplePaint);
                z = z || rippleAnimation2.isPlaying();
            }
            if (z) {
                invalidate();
            }
        }
    }
}
