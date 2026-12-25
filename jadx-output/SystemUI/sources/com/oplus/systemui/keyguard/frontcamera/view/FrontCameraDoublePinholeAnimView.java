package com.oplus.systemui.keyguard.frontcamera.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import com.android.systemui.R;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.keyguard.frontcamera.animator.AsyncValueAnimator;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class FrontCameraDoublePinholeAnimView extends BaseFrontCameraAnimView {
    public AsyncValueAnimator mAntiMotionAnimator;
    public Bitmap mAntiMovingBitmap;
    public PathMeasure mAntiPathMeasure;
    public AsyncValueAnimator mFadeInAnimator;
    public AsyncValueAnimator mFadeOutAnimator;
    public int mHeight;
    public AsyncValueAnimator mMotionAnimator;
    public Path mMotionAntiPath;
    public Path mMotionPath;
    public RectF mMotionRectF;
    public int mMotionYRadius;
    public Bitmap mMovingBitmap;
    public PorterDuffXfermode mPDXferMode;
    public Paint mPaint;
    public PathMeasure mPathMeasure;
    public Path mPinholeActualPath;
    public RectF mPinholeActualRectF;
    public int mPinholeYRadius;
    public int mWidth;

    public FrontCameraDoublePinholeAnimView(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public AsyncValueAnimator[] getAnimators() {
        return new AsyncValueAnimator[]{this.mMotionAnimator, this.mAntiMotionAnimator, this.mFadeInAnimator, this.mFadeOutAnimator};
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public WindowManager.LayoutParams getWindowLayoutParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        int i = this.mLeft + this.mRight;
        int i2 = this.mWidth;
        layoutParams.x = (i - i2) / 2;
        int i3 = this.mTop + this.mBottom;
        int i4 = this.mHeight;
        layoutParams.y = (i3 - i4) / 2;
        layoutParams.width = i2;
        layoutParams.height = i4;
        layoutParams.format = -2;
        layoutParams.type = FlexibleUtils.FLEXIBLE_TASK_FULLSCREEN_TO_FLEXIBLE_CLICK_EVENT;
        layoutParams.gravity = 8388659;
        layoutParams.setTitle("OplusFrontCameraDoublePinholeView");
        layoutParams.flags = (layoutParams.flags | 1816) & (-16777217);
        layoutParams.privateFlags |= 16;
        return layoutParams;
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public final void initView(Context context) {
        KgdLogUtil.i("FrontCameraDoublePinholeAnimView", "initView");
        initPositionParamsIfNeed();
        this.mPaint = new Paint(1);
        this.mPDXferMode = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        setLayerType(1, null);
        this.mMovingBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.kgd_double_pinhole_anim);
        this.mAntiMovingBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.kgd_double_pinhole_anim);
        this.mWidth = this.mMovingBitmap.getWidth();
        this.mHeight = this.mMovingBitmap.getHeight();
        int i = this.mRight - this.mLeft;
        int i2 = this.mBottom - this.mTop;
        this.mPinholeActualPath = new Path();
        int i3 = this.mWidth;
        int i4 = this.mHeight;
        RectF rectF = new RectF((i3 - i) / 2, (i4 - i2) / 2, (i3 + i) / 2, (i4 + i2) / 2);
        this.mPinholeActualRectF = rectF;
        int i5 = (this.mBottom - this.mTop) / 2;
        this.mPinholeYRadius = i5;
        Path.Direction direction = Path.Direction.CCW;
        this.mPinholeActualPath.addRoundRect(rectF, i5, i5, direction);
        this.mMotionPath = new Path();
        int i6 = this.mWidth;
        int i7 = this.mHeight;
        RectF rectF2 = new RectF(((i6 - i) / 2) - 6, ((i7 - i2) / 2) - 6, ((i6 + i) / 2) + 6, ((i7 + i2) / 2) + 6);
        this.mMotionRectF = rectF2;
        int i8 = ((this.mBottom - this.mTop) + 12) / 2;
        this.mMotionYRadius = i8;
        this.mMotionPath.addRoundRect(rectF2, i8, i8, Path.Direction.CW);
        this.mPathMeasure = new PathMeasure(this.mMotionPath, true);
        Path path = new Path();
        this.mMotionAntiPath = path;
        RectF rectF3 = this.mMotionRectF;
        int i9 = this.mMotionYRadius;
        path.addRoundRect(rectF3, i9, i9, direction);
        this.mAntiPathMeasure = new PathMeasure(this.mMotionAntiPath, true);
        this.mMotionAnimator = AsyncValueAnimator.ofFloat(0.0f, this.mPathMeasure.getLength() * 1.78f).setDuration(2539L).setInterpolator(new PathInterpolator(0.17f, 0.17f, 0.0f, 1.0f));
        this.mAntiMotionAnimator = AsyncValueAnimator.ofFloat(0.0f, this.mAntiPathMeasure.getLength()).setDuration(2539L).setInterpolator(new PathInterpolator(0.17f, 0.17f, 0.0f, 1.0f));
        this.mFadeInAnimator = AsyncValueAnimator.ofInt(0, 255).setDuration(306L).setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        this.mFadeOutAnimator = AsyncValueAnimator.ofInt(255, 0).setStartDelay(922L).setDuration(567L).setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        setBackgroundColor(0);
        setFollowScreenRotation(true);
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public final void onDrawFrame(Canvas canvas) {
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        if (BaseFrontCameraAnimView.isBitmapAvailable(this.mMovingBitmap) && BaseFrontCameraAnimView.isBitmapAvailable(this.mAntiMovingBitmap)) {
            float fFloatValue = ((Float) animateValue(this.mMotionAnimator)).floatValue();
            if (fFloatValue >= this.mPathMeasure.getLength()) {
                fFloatValue -= this.mPathMeasure.getLength();
            }
            float[] fArr = new float[2];
            this.mPathMeasure.getPosTan(fFloatValue, fArr, null);
            float[] fArr2 = new float[2];
            this.mAntiPathMeasure.getPosTan(((Float) animateValue(this.mAntiMotionAnimator)).floatValue(), fArr2, null);
            this.mPaint.setAlpha(((Integer) animateValue(this.mFadeInAnimator, this.mFadeOutAnimator)).intValue());
            RectF rectF = this.mMotionRectF;
            float f = this.mMotionYRadius;
            RectF rectF2 = this.mPinholeActualRectF;
            float f2 = this.mPinholeYRadius;
            canvas.drawDoubleRoundRect(rectF, f, f, rectF2, f2, f2, this.mPaint);
            this.mPaint.setXfermode(this.mPDXferMode);
            canvas.drawBitmap(this.mMovingBitmap, (this.mWidth - fArr[0]) - (r2 / 2), (this.mHeight - fArr[1]) - (r2 / 2), this.mPaint);
            this.mPaint.setXfermode(null);
            int iSaveLayer = canvas.saveLayer(this.mMotionRectF, this.mPaint);
            RectF rectF3 = this.mMotionRectF;
            float f3 = this.mMotionYRadius;
            RectF rectF4 = this.mPinholeActualRectF;
            float f4 = this.mPinholeYRadius;
            canvas.drawDoubleRoundRect(rectF3, f3, f3, rectF4, f4, f4, this.mPaint);
            this.mPaint.setXfermode(this.mPDXferMode);
            canvas.drawBitmap(this.mAntiMovingBitmap, (this.mWidth - fArr2[0]) - (r2 / 2), (this.mHeight - fArr2[1]) - (r2 / 2), this.mPaint);
            this.mPaint.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
        }
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public final void onFrontCameraAnimationStop() {
        if (BaseFrontCameraAnimView.isBitmapAvailable(this.mMovingBitmap)) {
            this.mMovingBitmap.recycle();
        }
        if (BaseFrontCameraAnimView.isBitmapAvailable(this.mAntiMovingBitmap)) {
            this.mAntiMovingBitmap.recycle();
        }
    }
}
