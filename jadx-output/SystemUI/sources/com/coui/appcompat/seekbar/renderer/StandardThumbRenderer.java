package com.coui.appcompat.seekbar.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import com.coui.appcompat.seekbar.core.SeekBarState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class StandardThumbRenderer implements IThumbRenderer {
    public int mThumbColor;
    private final Paint mPaint = new Paint(1);
    private final RectF mThumbRect = new RectF();

    @Override // com.coui.appcompat.seekbar.renderer.IThumbRenderer
    public float calculateThumbPosition(SeekBarState seekBarState) {
        return seekBarState.getThumbPosition();
    }

    @Override // com.coui.appcompat.seekbar.renderer.IThumbRenderer
    public void drawThumb(Canvas canvas, SeekBarState seekBarState) {
        if (seekBarState.getShowThumb()) {
            fillThumbRect(seekBarState, this.mThumbRect);
            drawThumbRoundRect(canvas, seekBarState, this.mThumbRect);
        }
    }

    public void drawThumbRoundRect(Canvas canvas, SeekBarState seekBarState, RectF rectF) {
        float curThumbRadius = seekBarState.getCurThumbRadius();
        COUISeekBarCore view = seekBarState.getView();
        if (seekBarState.getThumbShadowRadiusSize() > 0 && view != null && view.isEnabled()) {
            this.mPaint.setStyle(Paint.Style.FILL);
            this.mPaint.setShadowLayer(seekBarState.getThumbShadowRadiusSize(), 0.0f, seekBarState.getThumbShadowOffsetY(), seekBarState.getThumbShadowColor());
        }
        this.mPaint.setColor(this.mThumbColor);
        this.mPaint.setStyle(Paint.Style.FILL);
        canvas.drawRoundRect(rectF, curThumbRadius, curThumbRadius, this.mPaint);
        if (seekBarState.getThumbShadowRadiusSize() <= 0 || view == null || !view.isEnabled()) {
            return;
        }
        this.mPaint.clearShadowLayer();
    }

    public void fillThumbRect(SeekBarState seekBarState, RectF rectF) {
        float fCalculateThumbPosition = calculateThumbPosition(seekBarState);
        float curThumbRadius = seekBarState.getCurThumbRadius();
        if (seekBarState.isVertical) {
            rectF.set(seekBarState.getCenterX() - curThumbRadius, fCalculateThumbPosition - curThumbRadius, seekBarState.getCenterX() + curThumbRadius, fCalculateThumbPosition + curThumbRadius);
        } else {
            rectF.set(fCalculateThumbPosition - curThumbRadius, seekBarState.getCenterY() - curThumbRadius, fCalculateThumbPosition + curThumbRadius, seekBarState.getCenterY() + curThumbRadius);
        }
    }

    public final Paint getMPaint() {
        return this.mPaint;
    }

    public final int getMThumbColor() {
        return this.mThumbColor;
    }

    public final RectF getMThumbRect() {
        return this.mThumbRect;
    }

    public final void setMThumbColor(int i) {
        this.mThumbColor = i;
    }

    @Override // com.coui.appcompat.seekbar.renderer.IThumbRenderer
    public void setThumbColor(int i) {
        this.mThumbColor = i;
        this.mPaint.setColor(i);
    }
}
