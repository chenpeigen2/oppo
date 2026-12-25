package com.coui.appcompat.seekbar.renderer;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import com.coui.appcompat.seekbar.core.SeekBarState;
import com.coui.appcompat.seekbar.handler.HorizontalOrientationHandler;
import com.coui.appcompat.seekbar.handler.IOrientationHandler;
import com.oplus.graphics.OplusCanvas;
import com.oplus.graphics.OplusPathAdapter;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SecondaryProgressRenderer implements IProgressRenderer {
    private OplusCanvas mOplusCanvas;
    private Canvas mOplusCanvasRef;
    private final Paint mPaint;
    private final RectF mSecondaryProgressRect;

    public SecondaryProgressRenderer() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.mPaint = paint;
        this.mSecondaryProgressRect = new RectF();
    }

    @Override // com.coui.appcompat.seekbar.renderer.IProgressRenderer
    public void drawProgress(Canvas canvas, SeekBarState seekBarState) {
        COUISeekBarCore view;
        IOrientationHandler mOrientationHandler;
        if (!seekBarState.getShowProgress() || !seekBarState.getShowSecondaryProgress() || seekBarState.getSecondaryProgress() <= seekBarState.getMin() || (view = seekBarState.getView()) == null || (mOrientationHandler = view.getMOrientationHandler()) == null) {
            return;
        }
        int max = seekBarState.getMax() - seekBarState.getMin();
        seekBarState.setSecondaryProgressScale(max > 0 ? (seekBarState.getSecondaryProgress() - seekBarState.getMin()) / max : 0.0f);
        seekBarState.setSecondaryProgressScale(RangesKt___RangesKt.coerceIn(seekBarState.getSecondaryProgressScale(), 0.0f, 1.0f));
        ((HorizontalOrientationHandler) mOrientationHandler).calculateSecondaryProgressRect(this.mSecondaryProgressRect, seekBarState);
        this.mPaint.setColor(seekBarState.getSecondaryProgressColor());
        float progressRectHeight = view.getProgressRectHeight(seekBarState) / 2.0f;
        int smoothStyleType = RoundCornerUtil.getSmoothStyleType();
        if (smoothStyleType == 0) {
            if (seekBarState.getProgressRoundCornerWeight() == 0.0f) {
                canvas.drawRoundRect(this.mSecondaryProgressRect, progressRectHeight, progressRectHeight, this.mPaint);
                return;
            }
            if (canvas != this.mOplusCanvasRef || this.mOplusCanvas == null) {
                this.mOplusCanvas = new OplusCanvas(canvas);
                this.mOplusCanvasRef = canvas;
            }
            OplusCanvas oplusCanvas = this.mOplusCanvas;
            oplusCanvas.getClass();
            oplusCanvas.drawSmoothRoundRect(this.mSecondaryProgressRect, progressRectHeight, progressRectHeight, this.mPaint, seekBarState.getProgressRoundCornerWeight());
            return;
        }
        if (smoothStyleType != 1) {
            canvas.drawRoundRect(this.mSecondaryProgressRect, progressRectHeight, progressRectHeight, this.mPaint);
            return;
        }
        COUISeekBarCore.SmoothRoundCornerHelper mProgressSmoothRoundCornerHelper = view.getMProgressSmoothRoundCornerHelper();
        OplusPathAdapter pathAdapter = mProgressSmoothRoundCornerHelper != null ? mProgressSmoothRoundCornerHelper.getPathAdapter() : null;
        Path mProgressPath = view.getMProgressPath();
        if (pathAdapter == null || mProgressPath == null) {
            canvas.drawRoundRect(this.mSecondaryProgressRect, progressRectHeight, progressRectHeight, this.mPaint);
            return;
        }
        mProgressPath.reset();
        canvas.save();
        pathAdapter.addSmoothRoundRect(this.mSecondaryProgressRect, progressRectHeight, progressRectHeight, Path.Direction.CCW);
        canvas.clipPath(mProgressPath);
        canvas.drawColor(seekBarState.getSecondaryProgressColor());
        canvas.restore();
    }

    @Override // com.coui.appcompat.seekbar.renderer.IProgressRenderer
    public void setProgressColor(ColorStateList colorStateList) {
        this.mPaint.setColor(colorStateList.getDefaultColor());
    }

    public final void setSecondaryProgressColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            setProgressColor(colorStateList);
        }
    }

    public final void setSecondaryProgressColor(int i) {
        setProgressColor(i);
    }

    @Override // com.coui.appcompat.seekbar.renderer.IProgressRenderer
    public void setProgressColor(int i) {
        this.mPaint.setColor(i);
    }
}
