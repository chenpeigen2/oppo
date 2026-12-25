package com.oplus.systemui.volume.subDisplay;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import com.android.systemui.R;
import com.oplus.systemui.volume.VolumeSeekBar;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VolumeSeekBarSubDisplay extends VolumeSeekBar {
    public static final Companion Companion = new Companion();
    private static final String TAG = "VolumeSeekBarSubDisplay";
    public final int clickAreaRatio;
    public float currentH;
    public float currentW;
    public float downX;
    public float downY;
    private final Paint paint;
    private final Paint paintBg;
    private final Path path;
    private final Path pathOp;
    public float radius;
    public boolean shouldPerformClick;
    private final Lazy touchSlop$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public VolumeSeekBarSubDisplay(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.path = new Path();
        this.pathOp = new Path();
        Paint paint = new Paint();
        this.paint = paint;
        Paint paint2 = new Paint();
        this.paintBg = paint2;
        VolumeSeekBarSubDisplay$$ExternalSyntheticLambda0 volumeSeekBarSubDisplay$$ExternalSyntheticLambda0 = new VolumeSeekBarSubDisplay$$ExternalSyntheticLambda0();
        volumeSeekBarSubDisplay$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.touchSlop$delegate = LazyKt__LazyJVMKt.lazy(volumeSeekBarSubDisplay$$ExternalSyntheticLambda0);
        this.clickAreaRatio = 2;
        paint.setColor(-1);
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint.setStyle(style);
        paint2.setColor(getContext().getColor(R.color.volume_dragonfly_seekbar_bg_color));
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
    }

    private final int getTouchSlop() {
        return ((Number) this.touchSlop$delegate.getValue()).intValue();
    }

    @Override // com.oplus.systemui.volume.VolumeSeekBar
    public void endExpandAnim(float f, float f2, int i, Interpolator interpolator, int i2) {
    }

    @Override // com.oplus.systemui.volume.VolumeSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        this.path.reset();
        Path path = this.path;
        float progress = (this.currentW * getProgress()) / getMax();
        float f = this.currentH;
        Path.Direction direction = Path.Direction.CW;
        path.addRect(0.0f, 0.0f, progress, f, direction);
        Path path2 = this.path;
        Path path3 = this.pathOp;
        Path.Op op = Path.Op.INTERSECT;
        path2.op(path3, op);
        canvas.drawPath(this.path, this.paint);
        this.path.reset();
        this.path.addRect((this.currentW * getProgress()) / getMax(), 0.0f, this.currentW, this.currentH, direction);
        this.path.op(this.pathOp, op);
        canvas.drawPath(this.path, this.paintBg);
    }

    @Override // com.oplus.systemui.volume.VolumeSeekBar, com.oplusos.systemui.view.OplusFlingSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i2;
        this.currentH = f;
        float f2 = i;
        this.currentW = f2;
        if (f > f2) {
            f = f2;
        }
        this.radius = f / 2.0f;
        this.pathOp.reset();
        Path path = this.pathOp;
        float f3 = this.currentH;
        path.addArc(0.0f, 0.0f, f3, f3, -270.0f, 180.0f);
        Path path2 = this.pathOp;
        float f4 = this.radius;
        path2.addRect(f4, 0.0f, this.currentW - f4, this.currentH, Path.Direction.CW);
        Path path3 = this.pathOp;
        float f5 = this.currentW;
        float f6 = this.currentH;
        path3.addArc(f5 - f6, 0.0f, f5, f6, -90.0f, 180.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if (r4 != false) goto L19;
     */
    @Override // com.oplus.systemui.volume.VolumeSeekBar, android.widget.AbsSeekBar, android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            float r0 = r8.getX()
            float r1 = r8.getY()
            int r2 = r8.getAction()
            boolean r3 = r7.shouldPerformClick
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L38
            r6 = 2
            if (r2 != r6) goto L38
            float r2 = r7.downY
            float r1 = r1 - r2
            float r1 = java.lang.Math.abs(r1)
            int r2 = r7.getTouchSlop()
            float r2 = (float) r2
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L35
            float r1 = r7.downX
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            int r1 = r7.getTouchSlop()
            float r1 = (float) r1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L53
        L35:
            r7.shouldPerformClick = r4
            goto L71
        L38:
            if (r2 != 0) goto L54
            r7.downY = r1
            r7.downX = r0
            boolean r1 = r7.isClickable()
            if (r1 == 0) goto L4f
            float r1 = r7.radius
            int r2 = r7.clickAreaRatio
            float r2 = (float) r2
            float r1 = r1 * r2
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L4f
            r4 = r5
        L4f:
            r7.shouldPerformClick = r4
            if (r4 == 0) goto L71
        L53:
            return r5
        L54:
            if (r2 == r5) goto L59
            r1 = 3
            if (r2 != r1) goto L71
        L59:
            if (r3 == 0) goto L71
            boolean r1 = r7.isClickable()
            if (r1 == 0) goto L71
            if (r2 != r5) goto L71
            float r1 = r7.radius
            int r2 = r7.clickAreaRatio
            float r2 = (float) r2
            float r1 = r1 * r2
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L71
            r7.performClick()
            return r5
        L71:
            boolean r7 = super.onTouchEvent(r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.subDisplay.VolumeSeekBarSubDisplay.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void resetBackgroundColor(int i) {
        if (this.paintBg.getColor() != i) {
            this.paintBg.setColor(i);
        }
    }

    @Override // com.oplus.systemui.volume.VolumeSeekBar
    public final void startExpandAnim() {
    }

    public VolumeSeekBarSubDisplay(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VolumeSeekBarSubDisplay(Context context) {
        this(context, null);
    }
}
