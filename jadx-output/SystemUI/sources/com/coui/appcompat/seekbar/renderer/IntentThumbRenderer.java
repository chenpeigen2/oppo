package com.coui.appcompat.seekbar.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import com.coui.appcompat.seekbar.core.SeekBarState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class IntentThumbRenderer implements IThumbRenderer {
    public static final Companion Companion = new Companion();
    private static final String TAG = "IntentThumbRenderer";
    private final Paint mPaint = new Paint(1);
    public int mThumbColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    public IntentThumbRenderer() {
        COUILog.i(TAG, "IntentThumbRenderer created");
    }

    @Override // com.coui.appcompat.seekbar.renderer.IThumbRenderer
    public float calculateThumbPosition(SeekBarState seekBarState) {
        return seekBarState.getThumbPosition();
    }

    @Override // com.coui.appcompat.seekbar.renderer.IThumbRenderer
    public void drawThumb(Canvas canvas, SeekBarState seekBarState) {
        float centerX;
        float centerX2;
        float centerY;
        if (seekBarState.getShowThumb()) {
            float fCalculateThumbPosition = calculateThumbPosition(seekBarState);
            float curThumbRadius = seekBarState.getCurThumbRadius();
            if (seekBarState.isVertical) {
                centerX = seekBarState.getCenterX() - curThumbRadius;
                centerX2 = seekBarState.getCenterX() + curThumbRadius;
                centerY = fCalculateThumbPosition - curThumbRadius;
            } else {
                centerX = fCalculateThumbPosition - curThumbRadius;
                centerX2 = fCalculateThumbPosition + curThumbRadius;
                centerY = seekBarState.getCenterY() - curThumbRadius;
                fCalculateThumbPosition = seekBarState.getCenterY();
            }
            float f = fCalculateThumbPosition + curThumbRadius;
            float f2 = centerX2;
            float f3 = centerX;
            COUISeekBarCore view = seekBarState.getView();
            if (seekBarState.getThumbShadowRadiusSize() > 0 && view != null && view.isEnabled()) {
                this.mPaint.setStyle(Paint.Style.FILL);
                this.mPaint.setShadowLayer(seekBarState.getThumbShadowRadiusSize(), 0.0f, seekBarState.getThumbShadowOffsetY(), seekBarState.getThumbShadowColor());
            }
            this.mPaint.setColor(this.mThumbColor);
            this.mPaint.setStyle(Paint.Style.FILL);
            canvas.drawRoundRect(f3, centerY, f2, f, curThumbRadius, curThumbRadius, this.mPaint);
            if (seekBarState.getThumbShadowRadiusSize() <= 0 || view == null || !view.isEnabled()) {
                return;
            }
            this.mPaint.clearShadowLayer();
        }
    }

    @Override // com.coui.appcompat.seekbar.renderer.IThumbRenderer
    public void setThumbColor(int i) {
        this.mThumbColor = i;
        this.mPaint.setColor(i);
    }
}
