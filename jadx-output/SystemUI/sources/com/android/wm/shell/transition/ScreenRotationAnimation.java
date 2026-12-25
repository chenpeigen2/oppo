package com.android.wm.shell.transition;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemProperties;
import android.util.RotationUtils;
import android.util.Slog;
import android.view.SurfaceControl;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.window.TransitionInfo;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.transition.DefaultSurfaceAnimator;
import com.oplus.refreshrate.AdfrV32FrameRateUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
class ScreenRotationAnimation {
    static final int FLAG_HAS_WALLPAPER = 1;
    static final boolean SCREEN_ROTATION_COLOROVERLAY_ENABLE = SystemProperties.getBoolean("persist.wm.debug.screen_rotation_coloroverlay_enable", false);
    public static final String SURFACEVIEW_RECT = "video_surfaceview_rect";
    public static final String VIDEO_ROTATE = "video_rotate";
    private final int mAnimHint;
    private final SurfaceControl mAnimLeash;
    private SurfaceControl mBackColorSurface;
    private SurfaceControl mBackEffectSurface;
    private final int mCaptureIdentificationForSurfaceFlinger;
    private final TransitionInfo.Change mChange;
    private SurfaceControl mColorOverlay;
    private final Context mContext;
    private final int mEndHeight;
    private float mEndLuma;
    private final int mEndRotation;
    private final int mEndWidth;
    private TransitionInfo mInfo;
    private final SurfaceControl mRootLeash;
    private Animation mRotateAlphaAnimation;
    private Animation mRotateEnterAnimation;
    private Animation mRotateExitAnimation;
    private SurfaceControl mScreenshotLayer;
    private final Rect mStartAbsBounds;
    private final int mStartHeight;
    private float mStartLuma;
    private final int mStartRotation;
    private final int mStartWidth;
    private final SurfaceControl mSurfaceControl;
    private final Rect mSurfaceViewRect;
    private final float[] mTmpFloats;
    private final TransactionPool mTransactionPool;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class LumaAnimation extends Animation {
        public LumaAnimation(long j) {
            setDuration(j);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class LumaAnimationAdapter extends DefaultSurfaceAnimator.AnimationAdapter {
        final float[] mColorArray;
        final float mEndLuma;
        final AccelerateInterpolator mInterpolation;
        final float mStartLuma;

        public LumaAnimationAdapter(@NonNull SurfaceControl surfaceControl, float f, float f2) {
            super(surfaceControl);
            this.mColorArray = new float[3];
            this.mStartLuma = f;
            this.mEndLuma = f2;
            float fMin = Math.min(3.0f, (Math.max(0.5f, f) - 0.5f) * 10.0f);
            Slog.d("ShellTransitions", "Luma=" + f + " factor=" + fMin);
            this.mInterpolation = fMin > 0.5f ? new AccelerateInterpolator(fMin) : null;
        }

        @Override // com.android.wm.shell.transition.DefaultSurfaceAnimator.AnimationAdapter
        public void applyTransformation(ValueAnimator valueAnimator, long j) {
            AccelerateInterpolator accelerateInterpolator = this.mInterpolation;
            float interpolation = accelerateInterpolator != null ? accelerateInterpolator.getInterpolation(valueAnimator.getAnimatedFraction()) : valueAnimator.getAnimatedFraction();
            float f = this.mStartLuma;
            float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(this.mEndLuma, f, interpolation, f);
            float[] fArr = this.mColorArray;
            fArr[0] = fM;
            fArr[1] = fM;
            fArr[2] = fM;
            this.mTransaction.setColor(this.mLeash, fArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0282 A[Catch: OutOfResourcesException -> 0x00da, TryCatch #0 {OutOfResourcesException -> 0x00da, blocks: (B:12:0x00bc, B:14:0x00c2, B:33:0x01cc, B:35:0x01d2, B:37:0x01d8, B:38:0x0215, B:40:0x0230, B:42:0x0236, B:44:0x0242, B:46:0x0282, B:47:0x0287, B:49:0x0290, B:18:0x00dd, B:22:0x00ed, B:23:0x0139, B:25:0x017c, B:27:0x0182, B:29:0x01bc, B:30:0x01c6), top: B:56:0x00bc }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0290 A[Catch: OutOfResourcesException -> 0x00da, TRY_LEAVE, TryCatch #0 {OutOfResourcesException -> 0x00da, blocks: (B:12:0x00bc, B:14:0x00c2, B:33:0x01cc, B:35:0x01d2, B:37:0x01d8, B:38:0x0215, B:40:0x0230, B:42:0x0236, B:44:0x0242, B:46:0x0282, B:47:0x0287, B:49:0x0290, B:18:0x00dd, B:22:0x00ed, B:23:0x0139, B:25:0x017c, B:27:0x0182, B:29:0x01bc, B:30:0x01c6), top: B:56:0x00bc }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ScreenRotationAnimation(android.content.Context r20, com.android.wm.shell.shared.TransactionPool r21, android.view.SurfaceControl.Transaction r22, android.window.TransitionInfo.Change r23, android.view.SurfaceControl r24, int r25, int r26, android.window.TransitionInfo r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.transition.ScreenRotationAnimation.<init>(android.content.Context, com.android.wm.shell.shared.TransactionPool, android.view.SurfaceControl$Transaction, android.window.TransitionInfo$Change, android.view.SurfaceControl, int, int, android.window.TransitionInfo, boolean):void");
    }

    private ValueAnimator buildLumaAnimation(float f, float f2, SurfaceControl surfaceControl, float f3) {
        long integer = (long) (this.mContext.getResources().getInteger(R.integer.device_idle_light_after_inactive_to_ms) * f3);
        LumaAnimation lumaAnimation = new LumaAnimation(integer);
        lumaAnimation.setStartOffset(this.mRotateEnterAnimation.getDuration() - integer);
        return DefaultSurfaceAnimator.buildSurfaceAnimation(lumaAnimation, null, this.mTransactionPool, null, new LumaAnimationAdapter(surfaceControl, f, f2));
    }

    private ValueAnimator buildScreenshotAlphaAnimation() {
        return DefaultSurfaceAnimator.createAnimator(this.mRotateAlphaAnimation, this.mAnimLeash, this.mTransactionPool, null, 0.0f, null);
    }

    private SurfaceControl getEnterSurface() {
        SurfaceControl surfaceControl = this.mBackEffectSurface;
        return surfaceControl != null ? surfaceControl : this.mSurfaceControl;
    }

    private boolean isCustomRotate() {
        int i = this.mAnimHint;
        return i == 1 || i == 2;
    }

    private void setScreenshotTransform(SurfaceControl.Transaction transaction) {
        if (this.mScreenshotLayer == null) {
            return;
        }
        Matrix matrix = new Matrix();
        int iDeltaRotation = RotationUtils.deltaRotation(this.mEndRotation, this.mStartRotation);
        if (iDeltaRotation == 0) {
            int i = this.mEndWidth;
            int i2 = this.mStartWidth;
            boolean z = i > i2;
            int i3 = this.mEndHeight;
            int i4 = this.mStartHeight;
            if (z == (i3 > i4) && (i != i2 || i3 != i4)) {
                float fMax = Math.max(i / i2, i3 / i4);
                matrix.setScale(fMax, fMax);
            }
        } else if (iDeltaRotation == 1) {
            matrix.setRotate(90.0f, 0.0f, 0.0f);
            matrix.postTranslate(this.mStartHeight, 0.0f);
        } else if (iDeltaRotation == 2) {
            matrix.setRotate(180.0f, 0.0f, 0.0f);
            matrix.postTranslate(this.mStartWidth, this.mStartHeight);
        } else if (iDeltaRotation == 3) {
            matrix.setRotate(270.0f, 0.0f, 0.0f);
            matrix.postTranslate(0.0f, this.mStartWidth);
        }
        matrix.getValues(this.mTmpFloats);
        float[] fArr = this.mTmpFloats;
        transaction.setPosition(this.mScreenshotLayer, fArr[2], fArr[5]);
        SurfaceControl surfaceControl = this.mScreenshotLayer;
        float[] fArr2 = this.mTmpFloats;
        transaction.setMatrix(surfaceControl, fArr2[0], fArr2[3], fArr2[1], fArr2[4]);
    }

    private WindowAnimation startDisplayRotation() {
        Bundle taskAnimExtraBundle = AdaptiveSmoothShellAnimManager.getInstance().getTaskAnimExtraBundle(this.mInfo);
        if (taskAnimExtraBundle == null) {
            taskAnimExtraBundle = new Bundle();
        }
        Bundle bundle = taskAnimExtraBundle;
        bundle.putString(AdfrV32FrameRateUtils.REFRESH_RATE_RECT, this.mStartAbsBounds.flattenToString());
        bundle.putInt(AdfrV32FrameRateUtils.KEY_ANIMATION_TYPE, TransitionAnimationUtil.isFoldDevice() && !TransitionAnimationUtil.isFlipDevice() && AdaptiveSmoothShellAnimManager.getInstance().isFoldChangeOpen(this.mInfo) ? AdfrV32FrameRateUtils.TYPE_FOLD_CHANGE_ANIMATION : AdfrV32FrameRateUtils.TYPE_ROTATION_ANIMATION);
        bundle.putBoolean(VIDEO_ROTATE, !this.mSurfaceViewRect.isEmpty());
        Slog.d("ShellTransitions", "screen rotation animation transfer value refresh rate rect: " + this.mStartAbsBounds.flattenToString());
        return DefaultSurfaceAnimator.buildWindowAnimation(this.mRotateEnterAnimation, this.mChange, getEnterSurface(), null, this.mTransactionPool, null, null, 0.0f, null, null, bundle);
    }

    private ValueAnimator startScreenshotRotationAnimation() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(VIDEO_ROTATE, !this.mSurfaceViewRect.isEmpty());
        return DefaultSurfaceAnimator.createAnimator(this.mRotateExitAnimation, this.mAnimLeash, this.mTransactionPool, null, 0.0f, null, bundle);
    }

    @NonNull
    public WindowAnimation buildAnimation(@NonNull Consumer<WindowAnimation> consumer, float f, @NonNull ShellExecutor shellExecutor) {
        WindowAnimation windowAnimationStartDisplayRotation;
        if (this.mScreenshotLayer == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        boolean zIsCustomRotate = isCustomRotate();
        if (zIsCustomRotate) {
            this.mRotateExitAnimation = AnimationUtils.loadAnimation(this.mContext, this.mAnimHint == 2 ? R.anim.screen_rotate_180_frame : R.anim.screen_rotate_alpha);
            this.mRotateEnterAnimation = AnimationUtils.loadAnimation(this.mContext, R.anim.screen_rotate_180_exit);
            this.mRotateAlphaAnimation = AnimationUtils.loadAnimation(this.mContext, R.anim.screen_rotate_start_enter);
        } else {
            int iDeltaRotation = RotationUtils.deltaRotation(this.mEndRotation, this.mStartRotation);
            if (iDeltaRotation == 0) {
                this.mRotateExitAnimation = AnimationUtils.loadAnimation(this.mContext, R.anim.screen_rotate_minus_90_enter);
                this.mRotateEnterAnimation = AnimationUtils.loadAnimation(this.mContext, R.anim.screen_rotate_180_exit);
            } else if (iDeltaRotation == 1) {
                this.mRotateExitAnimation = AnimationUtils.loadAnimation(this.mContext, R.anim.seekbar_thumb_pressed_to_unpressed_thumb_animation);
                this.mRotateEnterAnimation = AnimationUtils.loadAnimation(this.mContext, R.anim.search_bar_exit);
            } else if (iDeltaRotation == 2) {
                this.mRotateExitAnimation = AnimationUtils.loadAnimation(this.mContext, R.anim.screen_rotate_plus_90_enter);
                this.mRotateEnterAnimation = AnimationUtils.loadAnimation(this.mContext, R.anim.screen_rotate_minus_90_exit);
            } else if (iDeltaRotation == 3) {
                this.mRotateExitAnimation = AnimationUtils.loadAnimation(this.mContext, R.anim.search_bar_enter);
                this.mRotateEnterAnimation = AnimationUtils.loadAnimation(this.mContext, R.anim.screen_user_exit);
            }
            Animation[] animationArrHookRotationAnimation = AdaptiveSmoothShellAnimManager.getInstance().hookRotationAnimation(iDeltaRotation, this.mStartWidth, this.mStartHeight, this.mEndWidth, this.mEndHeight, this.mSurfaceControl, this.mInfo, this.mSurfaceViewRect);
            if (animationArrHookRotationAnimation != null) {
                this.mRotateExitAnimation = animationArrHookRotationAnimation[0];
                this.mRotateEnterAnimation = animationArrHookRotationAnimation[1];
            }
            if (this.mColorOverlay != null) {
                List<Animation> animations = ((AnimationSet) this.mRotateEnterAnimation).getAnimations();
                int size = animations.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    Animation animation = animations.get(size);
                    if (animation instanceof AlphaAnimation) {
                        animations.remove(size);
                        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                        alphaAnimation.setInterpolator(animation.getInterpolator());
                        alphaAnimation.setStartOffset(animation.getStartOffset());
                        alphaAnimation.setDuration(animation.getDuration());
                        alphaAnimation.scaleCurrentDuration(f);
                        arrayList.add(DefaultSurfaceAnimator.createAnimator(alphaAnimation, this.mColorOverlay, this.mTransactionPool, null, 0.0f, null));
                        break;
                    }
                    size--;
                }
            }
        }
        this.mRotateExitAnimation.initialize(this.mEndWidth, this.mEndHeight, this.mStartWidth, this.mStartHeight);
        this.mRotateExitAnimation.restrictDuration(1500L);
        this.mRotateExitAnimation.scaleCurrentDuration(f);
        this.mRotateEnterAnimation.initialize(this.mEndWidth, this.mEndHeight, this.mStartWidth, this.mStartHeight);
        this.mRotateEnterAnimation.restrictDuration(1500L);
        this.mRotateEnterAnimation.scaleCurrentDuration(f);
        if (zIsCustomRotate) {
            arrayList.add(buildScreenshotAlphaAnimation());
            windowAnimationStartDisplayRotation = startDisplayRotation();
        } else {
            WindowAnimation windowAnimationStartDisplayRotation2 = startDisplayRotation();
            arrayList.add(startScreenshotRotationAnimation());
            SurfaceControl surfaceControl = this.mBackEffectSurface;
            if (surfaceControl != null) {
                float f2 = this.mStartLuma;
                if (f2 > 0.1f) {
                    arrayList.add(buildLumaAnimation(f2, 0.0f, surfaceControl, f));
                }
            }
            windowAnimationStartDisplayRotation = windowAnimationStartDisplayRotation2;
        }
        TransitionJankTracker.getInstance().taskAnimationBegin(6, this.mRotateEnterAnimation.getDuration());
        MultiPartWindowAnimation multiPartWindowAnimation = new MultiPartWindowAnimation(windowAnimationStartDisplayRotation, arrayList);
        multiPartWindowAnimation.addFinishCallback(consumer, shellExecutor);
        return multiPartWindowAnimation;
    }

    public void kill(SurfaceControl.Transaction transaction) {
        SurfaceControl.Transaction transactionAcquire = transaction != null ? transaction : this.mTransactionPool.acquire();
        if (this.mAnimLeash.isValid()) {
            transactionAcquire.remove(this.mAnimLeash);
        }
        SurfaceControl surfaceControl = this.mScreenshotLayer;
        if (surfaceControl != null && surfaceControl.isValid()) {
            transactionAcquire.remove(this.mScreenshotLayer);
        }
        SurfaceControl surfaceControl2 = this.mBackColorSurface;
        if (surfaceControl2 != null && surfaceControl2.isValid()) {
            transactionAcquire.remove(this.mBackColorSurface);
        }
        SurfaceControl surfaceControl3 = this.mColorOverlay;
        if (surfaceControl3 != null && surfaceControl3.isValid()) {
            transactionAcquire.remove(this.mColorOverlay);
        }
        SurfaceControl surfaceControl4 = this.mBackEffectSurface;
        if (surfaceControl4 != null && surfaceControl4.isValid()) {
            transactionAcquire.remove(this.mBackEffectSurface);
        }
        if (transaction == null) {
            transactionAcquire.apply();
            this.mTransactionPool.release(transactionAcquire);
        }
    }

    public void kill() {
        kill(null);
    }

    public ScreenRotationAnimation(Context context, TransactionPool transactionPool, SurfaceControl.Transaction transaction, TransitionInfo.Change change, SurfaceControl surfaceControl, int i, int i2) {
        this(context, transactionPool, transaction, change, surfaceControl, i, i2, null, false);
    }
}
