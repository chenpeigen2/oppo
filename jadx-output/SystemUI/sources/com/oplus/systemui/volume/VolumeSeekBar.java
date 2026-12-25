package com.oplus.systemui.volume;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.SeekBar;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.oplus.physicsengine.engine.BaseBehavior;
import com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay;
import com.oplus.systemui.volume.utils.VolumeAnimUtil;
import com.oplus.systemui.volume.view.OplusVolumeDialogView;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.view.OplusFlingSeekBar;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class VolumeSeekBar extends OplusFlingSeekBar implements OplusFlingSeekBar.AnimationUpdateListener {
    public static final Interpolator VOLUME_SCALE_WIDTH_INTERPOLATOR = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public static boolean sIsDefaultVolumeTheme;
    public final Paint mArcSuperVolumePaint;
    public final Context mContext;
    public final Paint mDrawPaint;
    public final Handler mHandler;
    public boolean mIsDisabled;
    public boolean mIsStartTrack;
    public boolean mIsSuperVolumeOn;
    public boolean mIsTrackingTouch;
    public boolean mIsVerticalOrientation;
    public float mLeftPadding;
    public boolean mNeedColorAnim;
    public float mOffsetExpandWidth;
    public OnSeekBarChangeListener mOnChangeListener;
    public final Path mPath;
    public final VolumeSeekBar$$ExternalSyntheticLambda1 mRunnable;
    public final AnonymousClass1 mSeekBarListener;
    public int mSuperVolumeAlpha;
    public ValueAnimator mSuperVolumeAlphaAnimator;
    public final float mSuperVolumeGadientWidth;
    public final float mSuperVolumeOffset;
    public final Paint mSuperVolumePaint;
    public int mTrackTouch;
    public int mTrackingTouchSleepTime;
    public int mVolumeSeekBarHeight;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.VolumeSeekBar$1, reason: invalid class name */
    public final class AnonymousClass1 implements SeekBar.OnSeekBarChangeListener {
        public /* synthetic */ VolumeSeekBar this$0;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            VolumeSeekBar volumeSeekBar;
            OnSeekBarChangeListener onSeekBarChangeListener;
            VolumeSeekBar volumeSeekBar2 = this.this$0;
            if ((volumeSeekBar2.mTrackTouch == 0 || volumeSeekBar2.isAccessibilityFocused()) && (onSeekBarChangeListener = (volumeSeekBar = this.this$0).mOnChangeListener) != null) {
                ((VolumeDialogImplSubDisplay.VolumeSeekBarChangeListener) onSeekBarChangeListener).onProgressChanged(volumeSeekBar, i, z);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            VolumeSeekBar volumeSeekBar = this.this$0;
            volumeSeekBar.mIsTrackingTouch = true;
            volumeSeekBar.mIsStartTrack = true;
            volumeSeekBar.mHandler.removeCallbacks(volumeSeekBar.mRunnable);
            this.this$0.startExpandAnim();
            VolumeSeekBar volumeSeekBar2 = this.this$0;
            if (volumeSeekBar2.mTrackTouch == -1) {
                volumeSeekBar2.setTrackTouch(0);
                VolumeSeekBar volumeSeekBar3 = this.this$0;
                OnSeekBarChangeListener onSeekBarChangeListener = volumeSeekBar3.mOnChangeListener;
                if (onSeekBarChangeListener != null) {
                    VolumeDialogImplSubDisplay.VolumeSeekBarChangeListener volumeSeekBarChangeListener = (VolumeDialogImplSubDisplay.VolumeSeekBarChangeListener) onSeekBarChangeListener;
                    VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = volumeSeekBarChangeListener.this$0;
                    VolumeDialogImplSubDisplay.VolumeRow volumeRow = volumeSeekBarChangeListener.mRow;
                    if (LogUtil.getNormalDebug()) {
                        ClipboardOverlayView$$ExternalSyntheticOutline0.m(volumeRow.stream, LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", new StringBuilder("onStartTrackingTouch "));
                    }
                    volumeDialogImplSubDisplay.mVolumeRowAnimSubDisplay.startTouchEffect(false, false, false, true);
                    volumeDialogImplSubDisplay.mController.setActiveStream(volumeRow.stream, false);
                    volumeRow.tracking = true;
                    volumeSeekBarChangeListener.mRecordProgressWhenStartTouch = volumeSeekBar3.getProgress();
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            VolumeSeekBar volumeSeekBar = this.this$0;
            volumeSeekBar.mIsTrackingTouch = false;
            if (volumeSeekBar.mTrackTouch == 0) {
                OnSeekBarChangeListener onSeekBarChangeListener = volumeSeekBar.mOnChangeListener;
                if (onSeekBarChangeListener != null) {
                    ((VolumeDialogImplSubDisplay.VolumeSeekBarChangeListener) onSeekBarChangeListener).onStopTrackingTouch(volumeSeekBar, false);
                }
                this.this$0.endExpandAnim(6.0f, 3.0f, 300, VolumeSeekBar.VOLUME_SCALE_WIDTH_INTERPOLATOR, 0);
                VolumeSeekBar volumeSeekBar2 = this.this$0;
                volumeSeekBar2.mHandler.postDelayed(volumeSeekBar2.mRunnable, volumeSeekBar2.mTrackingTouchSleepTime);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnSeekBarChangeListener {
    }

    public static /* synthetic */ void $r8$lambda$ZT6GI16NR27UXviir8cMiWVZIag(VolumeSeekBar volumeSeekBar) {
        volumeSeekBar.mIsStartTrack = false;
        volumeSeekBar.setTrackTouch(-1);
    }

    static {
        new PathInterpolator(0.3f, 0.0f, 0.67f, 1.0f);
        sIsDefaultVolumeTheme = true;
    }

    public VolumeSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsStartTrack = false;
        this.mIsSuperVolumeOn = false;
        this.mNeedColorAnim = false;
        this.mIsTrackingTouch = false;
        this.mIsDisabled = false;
        this.mOffsetExpandWidth = 0.0f;
        this.mSuperVolumeGadientWidth = 30.0f;
        this.mLeftPadding = 0.0f;
        this.mTrackTouch = -1;
        this.mTrackingTouchSleepTime = 0;
        this.mPath = new Path();
        this.mHandler = new Handler();
        this.mSuperVolumeAlpha = 255;
        this.mSuperVolumeOffset = 1.0f;
        VolumeSeekBar$$ExternalSyntheticLambda1 volumeSeekBar$$ExternalSyntheticLambda1 = new VolumeSeekBar$$ExternalSyntheticLambda1();
        volumeSeekBar$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRunnable = volumeSeekBar$$ExternalSyntheticLambda1;
        this.mContext = context;
        setBackgroundResource(0);
        Paint paint = new Paint();
        this.mDrawPaint = paint;
        paint.setFilterBitmap(false);
        this.mDrawPaint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.mSuperVolumePaint = paint2;
        paint2.setFilterBitmap(false);
        this.mSuperVolumePaint.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.mArcSuperVolumePaint = paint3;
        paint3.setFilterBitmap(false);
        this.mArcSuperVolumePaint.setAntiAlias(true);
        setFlingLinearDamping(25.0f);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSeekBarListener = anonymousClass1;
        setOnSeekBarChangeListener(anonymousClass1);
    }

    public static void setIsDefaultVolumeTheme(boolean z) {
        sIsDefaultVolumeTheme = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setTrackTouch(int i) {
        this.mTrackTouch = i;
    }

    private void setTrackingTouchSleepTime(int i) {
        this.mTrackingTouchSleepTime = i;
    }

    public void endExpandAnim(float f, float f2, int i, Interpolator interpolator, int i2) {
        setTrackingTouchSleepTime(300);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(6.0f, 3.0f);
        VolumeSeekBar$$ExternalSyntheticLambda0 volumeSeekBar$$ExternalSyntheticLambda0 = new VolumeSeekBar$$ExternalSyntheticLambda0(1);
        volumeSeekBar$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(volumeSeekBar$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setStartDelay(0L);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        valueAnimatorOfFloat.start();
    }

    public boolean getDisabled() {
        return this.mIsDisabled;
    }

    public boolean getIsSuperVolumeOn() {
        return this.mIsSuperVolumeOn;
    }

    @Override // android.widget.ProgressBar
    public int getMaxHeight() {
        return super.getMaxHeight();
    }

    @Override // android.widget.ProgressBar
    public int getMinHeight() {
        return super.getMinHeight();
    }

    @Override // com.oplusos.systemui.view.OplusFlingSeekBar, com.oplus.physicsengine.engine.AnimationListener
    public final void onAnimationCancel(BaseBehavior baseBehavior) {
        OnSeekBarChangeListener onSeekBarChangeListener = this.mOnChangeListener;
        if (onSeekBarChangeListener != null) {
            ((VolumeDialogImplSubDisplay.VolumeSeekBarChangeListener) onSeekBarChangeListener).onStopTrackingTouch(this, true);
        }
    }

    @Override // com.oplusos.systemui.view.OplusFlingSeekBar, com.oplus.physicsengine.engine.AnimationListener
    public final void onAnimationEnd(BaseBehavior baseBehavior) {
        OnSeekBarChangeListener onSeekBarChangeListener = this.mOnChangeListener;
        if (onSeekBarChangeListener != null) {
            ((VolumeDialogImplSubDisplay.VolumeSeekBarChangeListener) onSeekBarChangeListener).onStopTrackingTouch(this, true);
        }
    }

    @Override // com.oplusos.systemui.view.OplusFlingSeekBar, com.oplus.physicsengine.engine.AnimationUpdateListener
    public final void onAnimationUpdate(BaseBehavior baseBehavior) {
        float f;
        OnSeekBarChangeListener onSeekBarChangeListener;
        if (baseBehavior.getAnimatedValue() == null) {
            return;
        }
        float fFloatValue = ((Float) baseBehavior.getAnimatedValue()).floatValue();
        int seekBarWidth = getSeekBarWidth();
        if (isLayoutRtl()) {
            f = seekBarWidth;
            fFloatValue = f - fFloatValue;
        } else {
            f = seekBarWidth;
        }
        float fMax = Math.max(0.0f, Math.min(fFloatValue / f, 1.0f));
        float progress = getProgress();
        int iMax = Math.max(0, Math.min(Math.round(fMax * getMax()), getMax()));
        setProgress(iMax);
        invalidate();
        if (progress == iMax || iMax < 0 || (onSeekBarChangeListener = this.mOnChangeListener) == null) {
            return;
        }
        ((VolumeDialogImplSubDisplay.VolumeSeekBarChangeListener) onSeekBarChangeListener).onProgressChanged(this, iMax, true);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        try {
            float fSeekBarExpandDp2Px = (this.mIsTrackingTouch || this.mIsStartTrack) ? seekBarExpandDp2Px(this.mOffsetExpandWidth) : seekBarExpandDp2Px(3.0f);
            float f = this.mVolumeSeekBarHeight / 2.0f;
            float f2 = this.mIsVerticalOrientation ? this.mLeftPadding : 0.0f;
            float width = getWidth() - f2;
            canvas.translate(f2, 0.0f);
            this.mDrawPaint.setColor(this.mContext.getColor(R.color.oplus_volume_seekbar_background));
            float fSeekBarExpandDp2Px2 = seekBarExpandDp2Px(this.mSuperVolumeGadientWidth);
            int color = this.mContext.getColor(sIsDefaultVolumeTheme ? R.color.oplus_super_volume_seekbar_progress_start : R.color.oplus_volume_seekbar_background);
            int color2 = this.mContext.getColor(R.color.oplus_super_volume_seekbar_progress_end);
            this.mSuperVolumePaint.setColor(this.mContext.getColor(R.color.oplus_volume_seekbar_background));
            this.mSuperVolumePaint.setAlpha(this.mSuperVolumeAlpha);
            this.mArcSuperVolumePaint.setColor(this.mContext.getColor(R.color.oplus_super_volume_seekbar_progress_end));
            float f3 = f - fSeekBarExpandDp2Px;
            float f4 = f + fSeekBarExpandDp2Px;
            canvas.drawRoundRect(0.0f, f3, width, f4, fSeekBarExpandDp2Px, fSeekBarExpandDp2Px, this.mDrawPaint);
            if (getMax() != 0) {
                this.mDrawPaint.setColor(this.mContext.getColor(R.color.oplus_volume_seekbar_progress));
                float progress = (int) ((getProgress() / getMax()) * width);
                if (progress <= fSeekBarExpandDp2Px) {
                    canvas.drawArc(0.0f, f3, fSeekBarExpandDp2Px * 2.0f, f4, (float) Math.toDegrees(Math.acos((progress - fSeekBarExpandDp2Px) / fSeekBarExpandDp2Px)), ((float) Math.toDegrees(Math.acos((fSeekBarExpandDp2Px - progress) / fSeekBarExpandDp2Px))) * 2.0f, false, this.mDrawPaint);
                } else {
                    float f5 = width - fSeekBarExpandDp2Px;
                    Paint paint = this.mDrawPaint;
                    if (progress <= f5) {
                        canvas.drawArc(0.0f, f3, fSeekBarExpandDp2Px * 2.0f, f4, 90.0f, 180.0f, false, paint);
                        canvas.drawRect(fSeekBarExpandDp2Px - 0.3f, f3, progress, f4, this.mDrawPaint);
                    } else {
                        float f6 = fSeekBarExpandDp2Px * 2.0f;
                        canvas.drawArc(0.0f, f3, f6, f4, 90.0f, 180.0f, false, paint);
                        float f7 = fSeekBarExpandDp2Px - 0.3f;
                        float f8 = f5 + 0.3f;
                        canvas.drawRect(f7, f3, f8, f4, this.mDrawPaint);
                        this.mPath.moveTo(f5, f3);
                        float f9 = width - f6;
                        float f10 = (progress - width) + fSeekBarExpandDp2Px;
                        double d = f10 / fSeekBarExpandDp2Px;
                        this.mPath.addArc(f9, f3, width, f4, 270.0f, (float) Math.toDegrees(Math.asin(d)));
                        this.mPath.lineTo(progress, f + ((float) Math.sqrt(Math.max(0.0d, (fSeekBarExpandDp2Px * fSeekBarExpandDp2Px) - Math.pow(f10, 2.0d)))));
                        this.mPath.addArc(f9, f3, width, f4, 90.0f, (float) (-Math.toDegrees(Math.asin(d))));
                        this.mPath.lineTo(f5, f3);
                        canvas.drawPath(this.mPath, this.mDrawPaint);
                        this.mPath.reset();
                        if (this.mIsSuperVolumeOn || this.mNeedColorAnim) {
                            seekBarExpandDp2Px(this.mSuperVolumeOffset);
                            this.mSuperVolumePaint.setShader(new LinearGradient((width - fSeekBarExpandDp2Px2) + 0.3f, f3, f8, f4, color, color2, Shader.TileMode.CLAMP));
                            canvas.drawRect(f7, f3, f8, f4, this.mSuperVolumePaint);
                            canvas.drawArc(f9, f3, width, f4, 270.0f, 180.0f, true, this.mSuperVolumePaint);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.mVolumeSeekBarHeight = getMeasuredHeight();
        this.mIsVerticalOrientation = getRotation() == -90.0f;
        this.mLeftPadding = this.mContext.getResources().getDimension(R.dimen.volume_vertical_seek_bar_left_padding);
    }

    @Override // com.oplusos.systemui.view.OplusFlingSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mVolumeSeekBarHeight = i2;
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    @Override // android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            boolean r0 = r5.mIsPhysicsEnable
            if (r0 == 0) goto Ld9
            com.oplusos.systemui.common.feature.FlavorOneFeatureOption r0 = com.oplusos.systemui.common.feature.FlavorOneFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FlavorOneFeatureOption.isFlavorOneDevice()
            if (r0 == 0) goto L19
            com.oplusos.systemui.common.feature.VolumeFeatureOption r0 = com.oplusos.systemui.common.feature.VolumeFeatureOption.INSTANCE
            boolean r0 = r0.getSFlavorOneMultiMediaDevice()
            if (r0 == 0) goto L19
            goto Ld9
        L19:
            boolean r0 = r5.isEnabled()
            r1 = 0
            if (r0 != 0) goto L21
            return r1
        L21:
            int r0 = r6.getAction()
            if (r0 == 0) goto Lb8
            r2 = 1
            if (r0 == r2) goto L43
            r3 = 2
            if (r0 == r3) goto L32
            r3 = 3
            if (r0 == r3) goto L43
            goto Ld4
        L32:
            android.view.VelocityTracker r0 = r5.mVelocityTracker
            if (r0 != 0) goto L3c
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r5.mVelocityTracker = r0
        L3c:
            android.view.VelocityTracker r0 = r5.mVelocityTracker
            r0.addMovement(r6)
            goto Ld4
        L43:
            boolean r0 = r5.isLayoutRtl()
            if (r0 == 0) goto L50
            boolean r0 = r5.mIsVerticalOrientation
            if (r0 != 0) goto L50
            r5.setModifyResourceFromOut(r1)
        L50:
            com.oplus.systemui.volume.VolumeSeekBar$1 r0 = r5.mSeekBarListener
            android.view.VelocityTracker r1 = r5.mVelocityTracker
            if (r1 != 0) goto L58
            goto Ld4
        L58:
            r3 = 1000(0x3e8, float:1.401E-42)
            r4 = 1174011904(0x45fa0000, float:8000.0)
            r1.computeCurrentVelocity(r3, r4)
            android.view.VelocityTracker r1 = r5.mVelocityTracker
            float r1 = r1.getXVelocity()
            r5.mFlingVelocity = r1
            boolean r3 = r5.mIsModifyFromOut
            if (r3 != 0) goto L70
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r1 = r1 * r3
            r5.mFlingVelocity = r1
        L70:
            r5.setModifyResourceFromOut(r2)
            android.view.VelocityTracker r1 = r5.mVelocityTracker
            if (r1 == 0) goto L7d
            r1.recycle()
            r1 = 0
            r5.mVelocityTracker = r1
        L7d:
            boolean r1 = r5.mIsPhysicsEnable
            if (r1 == 0) goto Lb4
            float r0 = r5.mFlingVelocity
            int r1 = r5.getSeekBarWidth()
            float r1 = (float) r1
            int r2 = r5.getMax()
            float r2 = (float) r2
            float r1 = r1 / r2
            boolean r2 = r5.isLayoutRtl()
            com.oplus.physicsengine.engine.FloatValueHolder r3 = r5.mFlingValueHolder
            if (r2 == 0) goto La5
            int r2 = r5.getMax()
            int r4 = r5.getProgress()
            int r2 = r2 - r4
            float r2 = (float) r2
            float r2 = r2 * r1
            r3.setStartValue(r2)
            goto Lae
        La5:
            int r2 = r5.getProgress()
            float r2 = (float) r2
            float r2 = r2 * r1
            r3.setStartValue(r2)
        Lae:
            com.oplus.physicsengine.engine.FlingBehavior r1 = r5.mFlingBehavior
            r1.start(r0)
            goto Ld4
        Lb4:
            r0.onStopTrackingTouch(r5)
            goto Ld4
        Lb8:
            boolean r0 = r5.mIsPhysicsEnable
            if (r0 == 0) goto Lc1
            com.oplus.physicsengine.engine.FlingBehavior r0 = r5.mFlingBehavior
            r0.stopBehavior()
        Lc1:
            android.view.VelocityTracker r0 = r5.mVelocityTracker
            if (r0 != 0) goto Lcc
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r5.mVelocityTracker = r0
            goto Lcf
        Lcc:
            r0.clear()
        Lcf:
            android.view.VelocityTracker r0 = r5.mVelocityTracker
            r0.addMovement(r6)
        Ld4:
            boolean r5 = super.onTouchEvent(r6)
            return r5
        Ld9:
            boolean r5 = super.onTouchEvent(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.VolumeSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final float seekBarExpandDp2Px(float f) {
        OplusVolumeDialogView.Companion companion = OplusVolumeDialogView.Companion;
        return companion.getSScale() != 0.0f ? companion.getSScale() * f : f * this.mContext.getResources().getDisplayMetrics().density;
    }

    public void setDisabled(boolean z) {
        this.mIsDisabled = z;
    }

    public void setIsSuperVolumeOn(boolean z) {
        if (!(z != this.mIsSuperVolumeOn)) {
            this.mIsSuperVolumeOn = z;
            invalidate();
            return;
        }
        this.mIsSuperVolumeOn = z;
        this.mNeedColorAnim = true;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(z ? 0 : 255, z ? 255 : 0);
        this.mSuperVolumeAlphaAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(z ? 783L : 600L);
        this.mSuperVolumeAlphaAnimator.setInterpolator(VolumeAnimUtil.SUPER_VOLUME_SLIDER_COLOR_INTERPOLATOR);
        ValueAnimator valueAnimator = this.mSuperVolumeAlphaAnimator;
        VolumeSeekBar$$ExternalSyntheticLambda0 volumeSeekBar$$ExternalSyntheticLambda0 = new VolumeSeekBar$$ExternalSyntheticLambda0(0);
        volumeSeekBar$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(volumeSeekBar$$ExternalSyntheticLambda0);
        this.mSuperVolumeAlphaAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.volume.VolumeSeekBar.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                VolumeSeekBar volumeSeekBar = VolumeSeekBar.this;
                volumeSeekBar.mNeedColorAnim = false;
                volumeSeekBar.invalidate();
            }
        });
        this.mSuperVolumeAlphaAnimator.start();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public synchronized void setMax(int i) {
        super.setMax(i);
        postInvalidate();
    }

    public void setOnSeekBarChangeListener(OnSeekBarChangeListener onSeekBarChangeListener) {
        this.mOnChangeListener = onSeekBarChangeListener;
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        super.setProgress(i);
    }

    public void startExpandAnim() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(3.0f, 6.0f);
        VolumeSeekBar$$ExternalSyntheticLambda0 volumeSeekBar$$ExternalSyntheticLambda0 = new VolumeSeekBar$$ExternalSyntheticLambda0(2);
        volumeSeekBar$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(volumeSeekBar$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(VOLUME_SCALE_WIDTH_INTERPOLATOR);
        valueAnimatorOfFloat.start();
    }

    public VolumeSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public VolumeSeekBar(Context context) {
        this(context, null);
    }
}
