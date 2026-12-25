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

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class StandardProgressRenderer implements IProgressRenderer {
    public static final Companion Companion = new Companion();
    private OplusCanvas mOplusCanvas;
    private Canvas mOplusCanvasRef;
    private final Paint mPaint = new Paint(1);
    private final RectF mProgressRect = new RectF();
    private final RectF mVerticalClipRect = new RectF();
    private final Path mVerticalClipPath = new Path();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    @Override // com.coui.appcompat.seekbar.renderer.IProgressRenderer
    public void drawProgress(Canvas canvas, SeekBarState seekBarState) {
        COUISeekBarCore view;
        IOrientationHandler mOrientationHandler;
        if (!seekBarState.getShowProgress() || (view = seekBarState.getView()) == null || (mOrientationHandler = view.getMOrientationHandler()) == null) {
            return;
        }
        ((HorizontalOrientationHandler) mOrientationHandler).calculateProgressRect(this.mProgressRect, seekBarState);
        this.mPaint.setColor(seekBarState.getProgressColor());
        this.mPaint.setStyle(Paint.Style.FILL);
        float progressRectHeight = view.getProgressRectHeight(seekBarState) / 2.0f;
        int smoothStyleType = RoundCornerUtil.getSmoothStyleType();
        if (smoothStyleType == 0) {
            if (seekBarState.getProgressRoundCornerWeight() == 0.0f) {
                canvas.drawRoundRect(this.mProgressRect, progressRectHeight, progressRectHeight, this.mPaint);
                return;
            }
            if (canvas != this.mOplusCanvasRef || this.mOplusCanvas == null) {
                this.mOplusCanvas = new OplusCanvas(canvas);
                this.mOplusCanvasRef = canvas;
            }
            OplusCanvas oplusCanvas = this.mOplusCanvas;
            oplusCanvas.getClass();
            oplusCanvas.drawSmoothRoundRect(this.mProgressRect, progressRectHeight, progressRectHeight, this.mPaint, seekBarState.getProgressRoundCornerWeight());
            return;
        }
        if (smoothStyleType != 1) {
            canvas.drawRoundRect(this.mProgressRect, progressRectHeight, progressRectHeight, this.mPaint);
            return;
        }
        COUISeekBarCore.SmoothRoundCornerHelper mProgressSmoothRoundCornerHelper = view.getMProgressSmoothRoundCornerHelper();
        OplusPathAdapter pathAdapter = mProgressSmoothRoundCornerHelper != null ? mProgressSmoothRoundCornerHelper.getPathAdapter() : null;
        if (pathAdapter == null) {
            canvas.drawRoundRect(this.mProgressRect, progressRectHeight, progressRectHeight, this.mPaint);
            return;
        }
        Path mProgressPath = view.getMProgressPath();
        mProgressPath.reset();
        canvas.save();
        pathAdapter.addSmoothRoundRect(this.mProgressRect, progressRectHeight, progressRectHeight, Path.Direction.CCW);
        canvas.clipPath(mProgressPath);
        canvas.drawColor(seekBarState.getProgressColor());
        canvas.restore();
    }

    @Override // com.coui.appcompat.seekbar.renderer.IProgressRenderer
    public void setProgressColor(ColorStateList colorStateList) {
        this.mPaint.setColor(colorStateList.getDefaultColor());
    }

    @Override // com.coui.appcompat.seekbar.renderer.IProgressRenderer
    public void setProgressColor(int i) {
        this.mPaint.setColor(i);
    }
}
