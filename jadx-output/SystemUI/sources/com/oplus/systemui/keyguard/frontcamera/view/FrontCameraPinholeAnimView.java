package com.oplus.systemui.keyguard.frontcamera.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.SurfaceView;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import com.android.systemui.R;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.keyguard.frontcamera.animator.AsyncValueAnimator;
import com.oplus.systemui.keyguard.helper.ScreenResolutionHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class FrontCameraPinholeAnimView extends BaseFrontCameraAnimView {
    public float mAnnulusRadius;
    public Bitmap mArcShapedBitmap;
    public AsyncValueAnimator mArcShapedFadeInAnimator;
    public AsyncValueAnimator mArcShapedFadeOutAnimator;
    public Paint mArcShapedPaint;
    public AsyncValueAnimator mArcShapedRotateAnimator;
    public AsyncValueAnimator mInRoundAnimator;
    public Matrix mMatrix;
    public AsyncValueAnimator mOutRoundAnimator;
    public int mPinholeSize;
    public Bitmap mRoundBitmap;
    public AsyncValueAnimator mRoundFadeOutAnimator;
    public Paint mRoundPaint;
    public int mWindowSize;

    public FrontCameraPinholeAnimView(Context context) {
        super(context);
        this.mAnnulusRadius = 9.0f;
        this.mMatrix = new Matrix();
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public AsyncValueAnimator[] getAnimators() {
        return new AsyncValueAnimator[]{this.mOutRoundAnimator, this.mInRoundAnimator, this.mRoundFadeOutAnimator, this.mArcShapedRotateAnimator, this.mArcShapedFadeInAnimator, this.mArcShapedFadeOutAnimator};
    }

    public final Bitmap getBitmap(int i, Context context) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i);
        if (bitmapDecodeResource.getWidth() == this.mWindowSize && bitmapDecodeResource.getHeight() == this.mWindowSize) {
            return bitmapDecodeResource;
        }
        int i2 = this.mWindowSize;
        return Bitmap.createScaledBitmap(bitmapDecodeResource, i2, i2, true);
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public WindowManager.LayoutParams getWindowLayoutParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        float f = this.mLeft;
        float f2 = this.mAnnulusRadius;
        layoutParams.x = (int) (f - f2);
        layoutParams.y = (int) (this.mTop - f2);
        int i = this.mWindowSize;
        layoutParams.width = i;
        layoutParams.height = i;
        layoutParams.format = -2;
        layoutParams.type = FlexibleUtils.FLEXIBLE_TASK_FULLSCREEN_TO_FLEXIBLE_CLICK_EVENT;
        layoutParams.gravity = 8388659;
        layoutParams.setTitle("OplusFrontCameraPinholeView");
        layoutParams.flags = (layoutParams.flags | 1816) & (-16777217);
        layoutParams.privateFlags |= 16;
        return layoutParams;
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public final void initView(Context context) {
        KgdLogUtil.i("FrontCameraPinholeAnimView", "initView");
        initPositionParamsIfNeed();
        this.mPinholeSize = this.mRight - this.mLeft;
        this.mAnnulusRadius = context.getResources().getDimensionPixelSize(R.dimen.kgd_camera_pinhole_anim_annulus_radius);
        float displayChangeProportion = ScreenResolutionHelper.Companion.getInstance(((SurfaceView) this).mContext).getDisplayChangeProportion();
        if (displayChangeProportion != 1.0f) {
            this.mLeft = (int) (this.mLeft * displayChangeProportion);
            this.mTop = (int) (this.mTop * displayChangeProportion);
            this.mPinholeSize = (int) (this.mPinholeSize * displayChangeProportion);
        }
        this.mWindowSize = (int) ((this.mAnnulusRadius * 2.0f) + this.mPinholeSize);
        this.mRoundPaint = new Paint(1);
        this.mArcShapedPaint = new Paint(1);
        this.mRoundBitmap = getBitmap(R.drawable.kgd_camera_pinhole_round, context);
        this.mArcShapedBitmap = getBitmap(R.drawable.kgd_camera_pinhole_arc_shaped, context);
        float f = this.mPinholeSize / this.mWindowSize;
        this.mOutRoundAnimator = AsyncValueAnimator.ofFloat(f, 1.0f).setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f)).setDuration(467L);
        this.mInRoundAnimator = AsyncValueAnimator.ofFloat(f, 1.0f).setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f)).setStartDelay(200L).setDuration(467L);
        this.mRoundFadeOutAnimator = AsyncValueAnimator.ofInt(255, 0).setInterpolator(new PathInterpolator(0.3f, 0.0f, 1.0f, 1.0f)).setStartDelay(350L).setDuration(317L);
        this.mArcShapedRotateAnimator = AsyncValueAnimator.ofInt(0, 560).setInterpolator(new PathInterpolator(0.18f, 0.11f, 0.37f, 0.86f)).setStartDelay(250L).setDuration(1000L);
        this.mArcShapedFadeInAnimator = AsyncValueAnimator.ofInt(0, 255).setStartDelay(240L).setDuration(10L);
        this.mArcShapedFadeOutAnimator = AsyncValueAnimator.ofInt(255, 0).setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f)).setStartDelay(833L).setDuration(417L);
        setFollowScreenRotation(true);
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public final void onDrawFrame(Canvas canvas) {
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        if (BaseFrontCameraAnimView.isBitmapAvailable(this.mRoundBitmap) && BaseFrontCameraAnimView.isBitmapAvailable(this.mArcShapedBitmap)) {
            float fFloatValue = ((Float) animateValue(this.mOutRoundAnimator)).floatValue();
            float fFloatValue2 = ((Float) animateValue(this.mInRoundAnimator)).floatValue();
            int iSaveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), ((Integer) animateValue(this.mRoundFadeOutAnimator)).intValue());
            this.mMatrix.reset();
            this.mMatrix.postScale(fFloatValue, fFloatValue, canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f);
            canvas.drawBitmap(this.mRoundBitmap, this.mMatrix, this.mRoundPaint);
            this.mRoundPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            this.mMatrix.reset();
            this.mMatrix.postScale(fFloatValue2, fFloatValue2, canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f);
            canvas.drawBitmap(this.mRoundBitmap, this.mMatrix, this.mRoundPaint);
            this.mRoundPaint.setXfermode(null);
            canvas.restoreToCount(iSaveLayerAlpha);
            int iIntValue = ((Integer) animateValue(this.mArcShapedFadeInAnimator, this.mArcShapedFadeOutAnimator)).intValue();
            int iIntValue2 = ((Integer) animateValue(this.mArcShapedRotateAnimator)).intValue();
            this.mArcShapedPaint.setAlpha(iIntValue);
            canvas.rotate(iIntValue2, canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f);
            canvas.drawBitmap(this.mArcShapedBitmap, 0.0f, 0.0f, this.mArcShapedPaint);
        }
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public final void onFrontCameraAnimationStop() {
        if (BaseFrontCameraAnimView.isBitmapAvailable(this.mRoundBitmap)) {
            this.mRoundBitmap.recycle();
        }
        if (BaseFrontCameraAnimView.isBitmapAvailable(this.mArcShapedBitmap)) {
            this.mArcShapedBitmap.recycle();
        }
    }
}
