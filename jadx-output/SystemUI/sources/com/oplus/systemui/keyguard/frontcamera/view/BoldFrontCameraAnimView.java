package com.oplus.systemui.keyguard.frontcamera.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.os.Handler;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.keyguard.frontcamera.animator.AsyncValueAnimator;
import com.oplus.systemui.keyguard.helper.ScreenResolutionHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BoldFrontCameraAnimView extends BaseFrontCameraAnimView {
    public final BaseFrontCameraAnimView mAnimView;
    public Paint mBlackPaint;
    public AsyncValueAnimator mBoldExpandAnimator;
    public AsyncValueAnimator mBoldShrinkAnimator;
    public Method mDrawFrameMethod;
    public AsyncValueAnimator mFadeInAlphaAnimator;
    public int mPinholeRealHeight;
    public int mPinholeRealWidth;
    public final RectF mRealRect;

    public BoldFrontCameraAnimView(Context context, BaseFrontCameraAnimView baseFrontCameraAnimView) {
        super(context);
        this.mRealRect = new RectF();
        this.mAnimView = baseFrontCameraAnimView;
    }

    private Method getDrawFrameMethod() {
        try {
            BaseFrontCameraAnimView baseFrontCameraAnimView = this.mAnimView;
            if (baseFrontCameraAnimView != null) {
                return baseFrontCameraAnimView.getClass().getDeclaredMethod("onDrawFrame", Canvas.class);
            }
            return null;
        } catch (NoSuchMethodException unused) {
            KgdLogUtil.e("BoldFrontCameraAnimView", "expandPinholeSize no such method");
            return null;
        }
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public final void cancelAnimation() {
        stopAnimation(false);
        this.mIsFadingOut = true;
        Handler handler = this.mWorkHandler;
        BoldFrontCameraAnimView$$ExternalSyntheticLambda0 boldFrontCameraAnimView$$ExternalSyntheticLambda0 = new BoldFrontCameraAnimView$$ExternalSyntheticLambda0();
        boldFrontCameraAnimView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(boldFrontCameraAnimView$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public AsyncValueAnimator[] getAnimators() {
        if (this.mAnimView == null) {
            return null;
        }
        if (this.mIsFadingOut) {
            return new AsyncValueAnimator[]{this.mBoldShrinkAnimator};
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(this.mAnimView.getAnimators()));
        arrayList.add(this.mFadeInAlphaAnimator);
        arrayList.add(this.mBoldExpandAnimator);
        return (AsyncValueAnimator[]) arrayList.toArray(new AsyncValueAnimator[0]);
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public WindowManager.LayoutParams getWindowLayoutParams() {
        BaseFrontCameraAnimView baseFrontCameraAnimView = this.mAnimView;
        if (baseFrontCameraAnimView != null) {
            return baseFrontCameraAnimView.getWindowLayoutParams();
        }
        return null;
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public final void initView(Context context) {
        if (this.mAnimView == null) {
            return;
        }
        setStayOnWhenDrawEnd(true);
        initPositionParamsIfNeed();
        int i = this.mRight;
        int i2 = this.mLeft;
        this.mPinholeRealWidth = i - i2;
        int i3 = this.mBottom;
        int i4 = this.mTop;
        this.mPinholeRealHeight = i3 - i4;
        BaseFrontCameraAnimView baseFrontCameraAnimView = this.mAnimView;
        float f = this.mExpandSize;
        baseFrontCameraAnimView.mLeft = (int) (i2 - f);
        baseFrontCameraAnimView.mTop = (int) (i4 - f);
        baseFrontCameraAnimView.mRight = (int) (i + f);
        baseFrontCameraAnimView.mBottom = (int) (i3 + f);
        baseFrontCameraAnimView.initView(context);
        float displayChangeProportion = ScreenResolutionHelper.Companion.getInstance(((SurfaceView) this).mContext).getDisplayChangeProportion();
        if (displayChangeProportion != 1.0f) {
            this.mLeft = (int) (this.mLeft * displayChangeProportion);
            this.mTop = (int) (this.mTop * displayChangeProportion);
            this.mPinholeRealWidth = (int) (this.mPinholeRealWidth * displayChangeProportion);
            this.mPinholeRealHeight = (int) (this.mPinholeRealHeight * displayChangeProportion);
            this.mExpandSize *= displayChangeProportion;
        }
        Paint paint = new Paint(1);
        this.mBlackPaint = paint;
        paint.setColor(-16777216);
        PathInterpolator pathInterpolator = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
        this.mBoldExpandAnimator = AsyncValueAnimator.ofFloat(0.0f, this.mExpandSize).setDuration(180L).setInterpolator(pathInterpolator);
        this.mFadeInAlphaAnimator = AsyncValueAnimator.ofFloat(0.0f, 1.0f).setDuration(180L).setInterpolator(pathInterpolator);
        this.mBoldShrinkAnimator = AsyncValueAnimator.ofFloat(this.mExpandSize, 0.0f).setDuration(100L);
        setFollowScreenRotation(true);
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public final void onDrawFrame(Canvas canvas) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        BaseFrontCameraAnimView baseFrontCameraAnimView;
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        float fFloatValue = ((Float) animateValue(this.mIsFadingOut ? this.mBoldShrinkAnimator : this.mBoldExpandAnimator)).floatValue();
        this.mRealRect.set(((canvas.getWidth() - this.mPinholeRealWidth) / 2.0f) - fFloatValue, ((canvas.getHeight() - this.mPinholeRealHeight) / 2.0f) - fFloatValue, ((canvas.getWidth() + this.mPinholeRealWidth) / 2.0f) + fFloatValue, ((canvas.getHeight() + this.mPinholeRealHeight) / 2.0f) + fFloatValue);
        float f = ((fFloatValue * 2.0f) + this.mPinholeRealHeight) / 2.0f;
        if (this.mIsFadingOut) {
            canvas.drawRoundRect(this.mRealRect, f, f, this.mBlackPaint);
            return;
        }
        this.mBlackPaint.setAlpha((int) (((Float) animateValue(this.mFadeInAlphaAnimator)).floatValue() * 255.0f));
        canvas.drawRoundRect(this.mRealRect, f, f, this.mBlackPaint);
        int iSaveLayer = canvas.saveLayer(null, null);
        if (this.mDrawFrameMethod == null) {
            this.mDrawFrameMethod = getDrawFrameMethod();
        }
        try {
            Method method = this.mDrawFrameMethod;
            if (method != null && (baseFrontCameraAnimView = this.mAnimView) != null) {
                method.invoke(baseFrontCameraAnimView, canvas);
            }
        } catch (IllegalAccessException unused) {
            KgdLogUtil.i("BoldFrontCameraAnimView", "doDrawFrame illegal access");
        } catch (InvocationTargetException unused2) {
            KgdLogUtil.e("BoldFrontCameraAnimView", "doDrawFrame invocation target");
        }
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView
    public final void onFrontCameraAnimationStop() {
        BaseFrontCameraAnimView baseFrontCameraAnimView = this.mAnimView;
        if (baseFrontCameraAnimView != null) {
            baseFrontCameraAnimView.onFrontCameraAnimationStop();
        }
    }

    @Override // com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView, android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        super.surfaceCreated(surfaceHolder);
        BaseFrontCameraAnimView baseFrontCameraAnimView = this.mAnimView;
        if (baseFrontCameraAnimView != null) {
            baseFrontCameraAnimView.setAsyncValueAnimatorManager(getAsyncValueAnimatorManager());
        }
    }
}
