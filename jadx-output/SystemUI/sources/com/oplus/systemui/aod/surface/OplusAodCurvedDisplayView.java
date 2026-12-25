package com.oplus.systemui.aod.surface;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Notification;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import androidx.compose.material3.carousel.KeylinesKt$$ExternalSyntheticOutline0;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.android.internal.util.ContrastColorUtil;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.helper.PrivacyHelper;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.common.CurvedDisplayManager;
import com.oplus.systemui.aod.common.CurvedDisplayManager$$ExternalSyntheticLambda0;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.utils.SurfaceData;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.systemui.statusbar.notification.helper.NotificationKeyguardHelper;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAodCurvedDisplayView extends View {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ColorCurvedDisplayView";
    public final int AOD_NOTIFICATION_FADE_DURATION;
    public final int AOD_NOTIFICATION_ICON_DELAY;
    public final float AOD_NOTIFICATION_ICON_SCALE;
    private final String BLUE;
    public final int FADE_IN_ALPHA_END;
    public final int FADE_OUT_ALPHA_START;
    private final String GOLD;
    public final float NOTIFICATION_FADEOUT_BEZIER_CONTROL_ONE_X;
    public final float NOTIFICATION_FADEOUT_BEZIER_CONTROL_TWO_X;
    public final float NOTIFICATION_FADEOUT_BEZIER_CONTROL_TWO_Y;
    public final float NOTIFICATION_ICON_BEZIER_CONTROL_ONE_X;
    public final float NOTIFICATION_ICON_BEZIER_CONTROL_ONE_Y;
    public final float NOTIFICATION_ICON_BEZIER_CONTROL_TWO_X;
    public final float NOTIFICATION_ICON_BEZIER_CONTROL_TWO_Y;
    public final float NOTIFICATION_MASK_BEZIER_CONTROL_ONE_X;
    public final float NOTIFICATION_MASK_BEZIER_CONTROL_ONE_Y;
    public final float NOTIFICATION_MASK_BEZIER_CONTROL_TWO_X;
    public final float NOTIFICATION_MASK_BEZIER_CONTROL_TWO_Y;
    public final int NUM_1;
    public final int NUM_MINUS_1;
    private final String ORANGE;
    private final String RED;
    public final int TRANSITION_DURATION;
    public boolean isMultiTransitionColor;
    public boolean isNeedDelay;
    public final boolean isSettingInterface;
    public final boolean isShowNotificationIcon;
    public final float leftMargin;
    public int mAnimRepeatCount;
    public final int mAnimRepeatTotalCount;
    private AnimationEndListener mAnimationEndListener;
    private AnimatorListenerSet mAnimatorListener;
    public final RectF mBitmapDstLeftRect;
    public final RectF mBitmapDstRightRect;
    public final float mBitmapLeftMargin;
    public final float mBitmapScaleWidth;
    public float mBitmapWidth;
    public float mCanvasDrawingHeight;
    public final RectF mClipRect;
    private String mColor;
    private ColorCurvedDisplayUpdateListener mColorCurvedDisplayUpdateListener;
    public int mCurrentColorPosition;
    private Paint mFadeInIconPaint;
    private OpIncomingNotificationPaint mIncomingNotiPaint;
    public boolean mIsAttached;
    public final Paint mMaskPaint;
    private ValueAnimator mNoneFadeOutAnimator;
    private AnimatorSet mNotificationAnimatorSet;
    public final int mNotificationDisplayTime;
    private ValueAnimator mNotificationFadeInAnimator;
    private Bitmap mNotificationFadeInIcon;
    private ValueAnimator mNotificationFadeInIconAnimator;
    private ValueAnimator mNotificationFadeOutAnimator;
    public final int mNotificationFadeOutDelay;
    public final int mNotificationFadeOutDuration;
    private AnimatorSet mNotificationIconAnimatorSet;
    public final int mNotificationIconDuration;
    public int mNotificationIconSpace;
    private ValueAnimator mNotificationMaskAnimator;
    public final int mNotificationMaskMoveDuration;
    public final float mNotificationTop;
    private Bitmap mNotificationTranslateIcon;
    private ValueAnimator mNotificationTranslateIconAnimator;
    public float mNotificationTranslateIconPosition;
    public final Paint[] mPaintList;
    public float mProgress;
    public float mScaleHeight;
    public float mScaleIcon;
    public float mScaleWidth;
    public final int mScreenHeight;
    public final int mScreenWidth;
    public long mTime;
    private ValueAnimator mTransitionAnimator;
    private final int[] mTransitionStartPaintAlpha;
    private Paint mTranslateIconPaint;
    public final int mViewHeight;
    public final Bitmap[] mViewLeftList;
    public final Bitmap[] mViewRightList;
    public float mViewRightX;
    public final int mViewWidth;
    private final CurvedDisplayManager manager;
    public final float rightMargin;
    public final float topOrBottomMargin;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AnimationEndListener {
        void onAnimationEnd(Animator animator);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimatorListenerSet implements Animator.AnimatorListener {
        private final OplusAodCurvedDisplayView mOplusCurvedDisplayView;

        public AnimatorListenerSet(WeakReference<OplusAodCurvedDisplayView> weakReference) {
            this.mOplusCurvedDisplayView = weakReference.get();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("AnimatorListenerSet: onAnimationCancel ", "ColorCurvedDisplayView-->", "SystemUi--Aod", this.mOplusCurvedDisplayView != null);
            }
            OplusAodCurvedDisplayView oplusAodCurvedDisplayView = this.mOplusCurvedDisplayView;
            if (oplusAodCurvedDisplayView == null || !Intrinsics.areEqual(animator, oplusAodCurvedDisplayView.mNotificationAnimatorSet)) {
                return;
            }
            AnimatorSet animatorSet = oplusAodCurvedDisplayView.mNotificationAnimatorSet;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
            }
            oplusAodCurvedDisplayView.mNotificationAnimatorSet = null;
            ValueAnimator valueAnimator = oplusAodCurvedDisplayView.mNotificationMaskAnimator;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator2 = oplusAodCurvedDisplayView.mNotificationFadeOutAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllUpdateListeners();
            }
            oplusAodCurvedDisplayView.mNotificationMaskAnimator = null;
            oplusAodCurvedDisplayView.mNotificationFadeOutAnimator = null;
            oplusAodCurvedDisplayView.mAnimRepeatCount = 0;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("AnimatorListenerSet: onAnimationEnd ", "ColorCurvedDisplayView-->", "SystemUi--Aod", this.mOplusCurvedDisplayView != null);
            }
            OplusAodCurvedDisplayView oplusAodCurvedDisplayView = this.mOplusCurvedDisplayView;
            if (oplusAodCurvedDisplayView == null || !Intrinsics.areEqual(animator, oplusAodCurvedDisplayView.mNotificationAnimatorSet)) {
                return;
            }
            oplusAodCurvedDisplayView.isNeedDelay = false;
            if (oplusAodCurvedDisplayView.isSettingInterface) {
                return;
            }
            int i = oplusAodCurvedDisplayView.mAnimRepeatCount;
            if (i < oplusAodCurvedDisplayView.mAnimRepeatTotalCount && oplusAodCurvedDisplayView.mIsAttached) {
                oplusAodCurvedDisplayView.mAnimRepeatCount = i + 1;
                AnimatorSet animatorSet = oplusAodCurvedDisplayView.mNotificationAnimatorSet;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            }
            if (oplusAodCurvedDisplayView.mAnimationEndListener != null) {
                int i2 = oplusAodCurvedDisplayView.mNotificationDisplayTime;
                long jCurrentTimeMillis = i2 > 0 ? i2 - (System.currentTimeMillis() - oplusAodCurvedDisplayView.mTime) : 0L;
                if (jCurrentTimeMillis <= 0 || !oplusAodCurvedDisplayView.mIsAttached) {
                    oplusAodCurvedDisplayView.invalidate();
                    AnimationEndListener animationEndListener = oplusAodCurvedDisplayView.mAnimationEndListener;
                    if (animationEndListener != null) {
                        ((CurvedDisplayManager$$ExternalSyntheticLambda0) animationEndListener).onAnimationEnd(animator);
                    }
                } else {
                    OplusAodCurvedDisplayView$AnimatorListenerSet$onAnimationEnd$2$1 oplusAodCurvedDisplayView$AnimatorListenerSet$onAnimationEnd$2$1 = new OplusAodCurvedDisplayView$AnimatorListenerSet$onAnimationEnd$2$1();
                    oplusAodCurvedDisplayView$AnimatorListenerSet$onAnimationEnd$2$1.$it = oplusAodCurvedDisplayView;
                    oplusAodCurvedDisplayView$AnimatorListenerSet$onAnimationEnd$2$1.$animator = animator;
                    VarHandle.storeStoreFence();
                    oplusAodCurvedDisplayView.postDelayed(oplusAodCurvedDisplayView$AnimatorListenerSet$onAnimationEnd$2$1, jCurrentTimeMillis);
                }
            }
            AnimatorSet animatorSet2 = oplusAodCurvedDisplayView.mNotificationAnimatorSet;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
            }
            oplusAodCurvedDisplayView.mNotificationAnimatorSet = null;
            ValueAnimator valueAnimator = oplusAodCurvedDisplayView.mNotificationMaskAnimator;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator2 = oplusAodCurvedDisplayView.mNotificationFadeOutAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllUpdateListeners();
            }
            oplusAodCurvedDisplayView.mNotificationMaskAnimator = null;
            oplusAodCurvedDisplayView.mNotificationFadeOutAnimator = null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("AnimatorListenerSet: onAnimationStart ", "ColorCurvedDisplayView-->", "SystemUi--Aod", this.mOplusCurvedDisplayView != null);
            }
            OplusAodCurvedDisplayView oplusAodCurvedDisplayView = this.mOplusCurvedDisplayView;
            if (oplusAodCurvedDisplayView == null || !Intrinsics.areEqual(animator, oplusAodCurvedDisplayView.mTransitionAnimator)) {
                return;
            }
            Paint[] paintArr = oplusAodCurvedDisplayView.mPaintList;
            if (paintArr == null) {
                paintArr = null;
            }
            int length = paintArr.length;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                int[] iArr = oplusAodCurvedDisplayView.mTransitionStartPaintAlpha;
                Paint[] paintArr2 = oplusAodCurvedDisplayView.mPaintList;
                if (paintArr2 == null) {
                    paintArr2 = null;
                }
                iArr[i2] = paintArr2[i2].getAlpha();
                if (oplusAodCurvedDisplayView.mCurrentColorPosition != i2) {
                    Paint[] paintArr3 = oplusAodCurvedDisplayView.mPaintList;
                    if (paintArr3 == null) {
                        paintArr3 = null;
                    }
                    if (paintArr3[i2].getAlpha() > 0) {
                        i++;
                    }
                }
            }
            oplusAodCurvedDisplayView.isMultiTransitionColor = i > 1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ColorCurvedDisplayUpdateListener implements ValueAnimator.AnimatorUpdateListener {
        private final OplusAodCurvedDisplayView mOplusCurvedDisplayView;

        public ColorCurvedDisplayUpdateListener(WeakReference<OplusAodCurvedDisplayView> weakReference) {
            this.mOplusCurvedDisplayView = weakReference.get();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            OplusAodCurvedDisplayView oplusAodCurvedDisplayView = this.mOplusCurvedDisplayView;
            if (oplusAodCurvedDisplayView != null) {
                if (Intrinsics.areEqual(valueAnimator, oplusAodCurvedDisplayView.mNotificationTranslateIconAnimator)) {
                    oplusAodCurvedDisplayView.mNotificationTranslateIconPosition = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    return;
                }
                if (Intrinsics.areEqual(valueAnimator, oplusAodCurvedDisplayView.mNotificationFadeInIconAnimator)) {
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    Paint paint = oplusAodCurvedDisplayView.mFadeInIconPaint;
                    if (paint != null) {
                        paint.setAlpha((int) (255.0f * fFloatValue));
                    }
                    oplusAodCurvedDisplayView.mScaleIcon = fFloatValue;
                    oplusAodCurvedDisplayView.invalidate();
                    return;
                }
                if (Intrinsics.areEqual(valueAnimator, oplusAodCurvedDisplayView.mNotificationFadeInAnimator)) {
                    int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    Paint[] paintArr = oplusAodCurvedDisplayView.mPaintList;
                    (paintArr != null ? paintArr : null)[oplusAodCurvedDisplayView.mCurrentColorPosition].setAlpha(iIntValue);
                    return;
                }
                if (Intrinsics.areEqual(valueAnimator, oplusAodCurvedDisplayView.mNotificationMaskAnimator)) {
                    oplusAodCurvedDisplayView.mProgress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    oplusAodCurvedDisplayView.invalidate();
                    return;
                }
                if (Intrinsics.areEqual(valueAnimator, oplusAodCurvedDisplayView.mNotificationFadeOutAnimator)) {
                    int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    Paint[] paintArr2 = oplusAodCurvedDisplayView.mPaintList;
                    if (paintArr2 == null) {
                        paintArr2 = null;
                    }
                    paintArr2[oplusAodCurvedDisplayView.mCurrentColorPosition].setAlpha(iIntValue2);
                    Paint paint2 = oplusAodCurvedDisplayView.mMaskPaint;
                    (paint2 != null ? paint2 : null).setAlpha(iIntValue2);
                    return;
                }
                if (!Intrinsics.areEqual(valueAnimator, oplusAodCurvedDisplayView.mTransitionAnimator)) {
                    if (Intrinsics.areEqual(valueAnimator, oplusAodCurvedDisplayView.mNoneFadeOutAnimator)) {
                        int iIntValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        Paint[] paintArr3 = oplusAodCurvedDisplayView.mPaintList;
                        if (paintArr3 == null) {
                            paintArr3 = null;
                        }
                        int length = paintArr3.length;
                        for (int i = 0; i < length; i++) {
                            Paint[] paintArr4 = oplusAodCurvedDisplayView.mPaintList;
                            if (paintArr4 == null) {
                                paintArr4 = null;
                            }
                            if (paintArr4[i].getAlpha() > iIntValue3) {
                                Paint[] paintArr5 = oplusAodCurvedDisplayView.mPaintList;
                                if (paintArr5 == null) {
                                    paintArr5 = null;
                                }
                                paintArr5[i].setAlpha(iIntValue3);
                            }
                        }
                        oplusAodCurvedDisplayView.invalidate();
                        return;
                    }
                    return;
                }
                int iIntValue4 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                Paint[] paintArr6 = oplusAodCurvedDisplayView.mPaintList;
                if (paintArr6 == null) {
                    paintArr6 = null;
                }
                int length2 = paintArr6.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    int i3 = oplusAodCurvedDisplayView.mCurrentColorPosition;
                    Paint[] paintArr7 = oplusAodCurvedDisplayView.mPaintList;
                    if (i3 == i2) {
                        if (paintArr7 == null) {
                            paintArr7 = null;
                        }
                        paintArr7[i2].setAlpha(iIntValue4 < 255 ? iIntValue4 : 255);
                    } else {
                        if (paintArr7 == null) {
                            paintArr7 = null;
                        }
                        if (paintArr7[i2].getAlpha() > 0) {
                            int iRint = !oplusAodCurvedDisplayView.isMultiTransitionColor ? 255 - iIntValue4 : (int) Math.rint(((255 - iIntValue4) / 255.0d) * oplusAodCurvedDisplayView.mTransitionStartPaintAlpha[i2]);
                            Paint[] paintArr8 = oplusAodCurvedDisplayView.mPaintList;
                            if (paintArr8 == null) {
                                paintArr8 = null;
                            }
                            Paint paint3 = paintArr8[i2];
                            if (iRint <= 0) {
                                iRint = 0;
                            }
                            paint3.setAlpha(iRint);
                        }
                    }
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.surface.OplusAodCurvedDisplayView$onAttachedToWindow$3, reason: invalid class name */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ OplusAodCurvedDisplayView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            AnimationEndListener animationEndListener = this.this$0.mAnimationEndListener;
            if (animationEndListener != null) {
                ((CurvedDisplayManager$$ExternalSyntheticLambda0) animationEndListener).onAnimationEnd(null);
            }
        }
    }

    public OplusAodCurvedDisplayView(Context context, String str, boolean z, boolean z2, boolean z3, CurvedDisplayManager curvedDisplayManager) throws Resources.NotFoundException {
        super(context);
        this.manager = curvedDisplayManager;
        this.RED = "red";
        this.ORANGE = "orange";
        this.BLUE = "blue";
        this.GOLD = "gold";
        this.AOD_NOTIFICATION_ICON_DELAY = 500;
        this.AOD_NOTIFICATION_FADE_DURATION = 300;
        this.TRANSITION_DURATION = 450;
        this.NOTIFICATION_MASK_BEZIER_CONTROL_ONE_X = 0.37f;
        this.NOTIFICATION_MASK_BEZIER_CONTROL_ONE_Y = 0.37f;
        this.NOTIFICATION_MASK_BEZIER_CONTROL_TWO_X = 0.16f;
        this.NOTIFICATION_MASK_BEZIER_CONTROL_TWO_Y = 0.77f;
        this.NOTIFICATION_FADEOUT_BEZIER_CONTROL_ONE_X = 0.5f;
        this.NOTIFICATION_FADEOUT_BEZIER_CONTROL_TWO_X = 0.85f;
        this.NOTIFICATION_FADEOUT_BEZIER_CONTROL_TWO_Y = 1.0f;
        this.NOTIFICATION_ICON_BEZIER_CONTROL_ONE_X = 0.2f;
        this.NOTIFICATION_ICON_BEZIER_CONTROL_ONE_Y = 0.1f;
        this.NOTIFICATION_ICON_BEZIER_CONTROL_TWO_X = 0.1f;
        this.NOTIFICATION_ICON_BEZIER_CONTROL_TWO_Y = 1.0f;
        this.FADE_IN_ALPHA_END = 255;
        this.FADE_OUT_ALPHA_START = 255;
        this.NUM_1 = 1;
        this.NUM_MINUS_1 = -1;
        this.isSettingInterface = z;
        this.isShowNotificationIcon = z2;
        this.isNeedDelay = z3;
        this.mNotificationDisplayTime = -1;
        this.mTransitionStartPaintAlpha = new int[3];
        this.mScaleWidth = -1.0f;
        this.mScaleHeight = -1.0f;
        this.mScaleIcon = 1.0f;
        setAlpha(1.0f);
        this.mColor = str;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("color= ", this.mColor, "ColorCurvedDisplayView-->", "SystemUi--Aod");
        }
        Point point = new Point();
        WindowManager windowManager = (WindowManager) ((View) this).mContext.getSystemService("window");
        windowManager.getDefaultDisplay().getRealSize(point);
        this.mScreenWidth = windowManager.getCurrentWindowMetrics().getBounds().width();
        this.mScreenHeight = windowManager.getCurrentWindowMetrics().getBounds().height();
        this.AOD_NOTIFICATION_ICON_SCALE = getResources().getDimensionPixelSize(R.dimen.aod_surface_notification_width) / getResources().getDimensionPixelSize(R.dimen.aod_surface_screen_width);
        int dimensionPixelSize = ((View) this).mContext.getResources().getDimensionPixelSize(R.dimen.aod_surface_screen_width);
        float dimensionPixelSize2 = dimensionPixelSize / ((View) this).mContext.getResources().getDimensionPixelSize(R.dimen.aod_surface_screen_width_standard);
        float dimensionPixelSize3 = ((View) this).mContext.getResources().getDimensionPixelSize(R.dimen.aod_surface_screen_height);
        float dimensionPixelSize4 = dimensionPixelSize3 / ((View) this).mContext.getResources().getDimensionPixelSize(R.dimen.aod_surface_screen_height_standard);
        this.mNotificationTop = ((View) this).mContext.getResources().getDimensionPixelSize(R.dimen.aod_surface_notification_top) / dimensionPixelSize3;
        this.mBitmapScaleWidth = getResources().getInteger(R.integer.aod_surface_bitmap_scale_width) / 100.0f;
        this.mBitmapLeftMargin = getResources().getInteger(R.integer.aod_surface_bitmap_left_margin);
        getResources().getInteger(R.integer.aod_surface_bitmap_right_margin);
        int i = this.mScreenWidth;
        this.mViewWidth = z ? (int) (i * dimensionPixelSize2) : i;
        int i2 = this.mScreenHeight;
        this.mViewHeight = z ? (int) (i2 * dimensionPixelSize4) : i2;
        float dimensionPixelSize5 = z ? ((View) this).mContext.getResources().getDimensionPixelSize(R.dimen.aod_surface_background_frame_width) - ((View) this).mContext.getResources().getInteger(R.integer.aod_surface_background_frame_left_offset) : 0.0f;
        this.leftMargin = dimensionPixelSize5;
        this.rightMargin = z ? dimensionPixelSize5 - ((View) this).mContext.getResources().getInteger(R.integer.aod_surface_background_frame_right_offset) : 0.0f;
        this.topOrBottomMargin = z ? ((View) this).mContext.getResources().getDimensionPixelSize(R.dimen.aod_surface_background_frame_height) : 0.0f;
        this.mNotificationMaskMoveDuration = getResources().getInteger(R.integer.config_notification_mask_move_duration);
        this.mNotificationFadeOutDelay = getResources().getInteger(R.integer.config_notification_fade_out_delay);
        this.mNotificationFadeOutDuration = getResources().getInteger(R.integer.config_notification_fade_out_duration);
        this.mNotificationIconDuration = getResources().getInteger(R.integer.config_notification_icon_duration);
        this.mAnimRepeatTotalCount = getContext().getResources().getInteger(R.integer.config_anim_repeat_total_count_oneplus);
        this.mNotificationDisplayTime = getContext().getResources().getInteger(R.integer.config_notification_display_time);
        this.mColorCurvedDisplayUpdateListener = new ColorCurvedDisplayUpdateListener(new WeakReference(this));
        this.mAnimatorListener = new AnimatorListenerSet(new WeakReference(this));
        this.mPaintList = new Paint[]{new Paint(1), new Paint(1), new Paint(1)};
        int i3 = 0;
        while (true) {
            if (i3 >= 3) {
                break;
            }
            Paint[] paintArr = this.mPaintList;
            (paintArr == null ? null : paintArr)[i3].setAlpha(0);
            Paint[] paintArr2 = this.mPaintList;
            if (paintArr2 == null) {
                paintArr2 = null;
            }
            paintArr2[i3].setXfermode(null);
            i3++;
        }
        recordColor(this.mColor);
        this.mMaskPaint = new Paint(1);
        if (this.isShowNotificationIcon) {
            this.mTranslateIconPaint = new Paint(1);
            Paint paint = new Paint(1);
            this.mFadeInIconPaint = paint;
            paint.setAlpha(0);
        }
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.MULTIPLY);
        Paint paint2 = this.mMaskPaint;
        (paint2 != null ? paint2 : null).setXfermode(porterDuffXfermode);
        this.mViewLeftList = new Bitmap[3];
        this.mViewRightList = new Bitmap[3];
        initResource(this.mCurrentColorPosition, context);
        if (this.mClipRect == null) {
            this.mClipRect = new RectF();
        }
        float f = this.leftMargin - this.mBitmapLeftMargin;
        float f2 = this.topOrBottomMargin;
        this.mBitmapDstLeftRect = new RectF(f, f2, this.mBitmapWidth, this.mViewHeight - f2);
        float f3 = this.mViewRightX;
        float f4 = f3 - this.mBitmapWidth;
        float f5 = this.topOrBottomMargin;
        this.mBitmapDstRightRect = new RectF(f4, f5, f3 + this.mBitmapLeftMargin, this.mViewHeight - f5);
        if (this.isSettingInterface) {
            if (this.mTransitionAnimator == null) {
                ValueAnimator valueAnimator = new ValueAnimator();
                valueAnimator.addUpdateListener(this.mColorCurvedDisplayUpdateListener);
                valueAnimator.addListener(this.mAnimatorListener);
                this.mTransitionAnimator = valueAnimator;
            }
            if (this.isShowNotificationIcon && this.mNotificationTranslateIcon != null && this.mNotificationFadeInIcon != null) {
                ValueAnimator valueAnimator2 = new ValueAnimator();
                Bitmap bitmap = this.mNotificationTranslateIcon;
                bitmap.getClass();
                float width = bitmap.getWidth() / 2;
                this.mNotificationTranslateIcon.getClass();
                valueAnimator2.setFloatValues(width, r7.getWidth() + this.mNotificationIconSpace);
                valueAnimator2.setDuration(this.mNotificationIconDuration);
                valueAnimator2.setInterpolator(new PathInterpolator(this.NOTIFICATION_ICON_BEZIER_CONTROL_ONE_X, this.NOTIFICATION_ICON_BEZIER_CONTROL_ONE_Y, this.NOTIFICATION_ICON_BEZIER_CONTROL_TWO_X, this.NOTIFICATION_ICON_BEZIER_CONTROL_TWO_Y));
                valueAnimator2.addUpdateListener(this.mColorCurvedDisplayUpdateListener);
                this.mNotificationTranslateIconAnimator = valueAnimator2;
                ValueAnimator valueAnimator3 = new ValueAnimator();
                valueAnimator3.setFloatValues(0.0f, 1.0f);
                valueAnimator3.setDuration(this.mNotificationIconDuration);
                valueAnimator3.setInterpolator(new PathInterpolator(this.NOTIFICATION_ICON_BEZIER_CONTROL_ONE_X, this.NOTIFICATION_ICON_BEZIER_CONTROL_ONE_Y, this.NOTIFICATION_ICON_BEZIER_CONTROL_TWO_X, this.NOTIFICATION_ICON_BEZIER_CONTROL_TWO_Y));
                valueAnimator3.addUpdateListener(this.mColorCurvedDisplayUpdateListener);
                this.mNotificationFadeInIconAnimator = valueAnimator3;
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.addListener(this.mAnimatorListener);
                animatorSet.play(this.mNotificationTranslateIconAnimator).with(this.mNotificationFadeInIconAnimator);
                this.mNotificationIconAnimatorSet = animatorSet;
            }
        }
        this.mIncomingNotiPaint = new OpIncomingNotificationPaint(((View) this).mContext);
    }

    public static Bitmap convertBitmap(Bitmap bitmap, float f, float f2) {
        if (f2 == 1.0f || bitmap == null) {
            return bitmap;
        }
        try {
            Matrix matrix = new Matrix();
            matrix.postScale(f, f2);
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                bitmap.recycle();
                return bitmapCreateBitmap;
            } catch (Exception unused) {
                return bitmap;
            }
        } catch (Exception unused2) {
            return bitmap;
        }
    }

    public static Bitmap getBitmapFromVectorDrawable(int i, Context context) {
        Drawable drawable = context.getDrawable(i);
        if (!(drawable instanceof VectorDrawable) && !(drawable instanceof VectorDrawableCompat)) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static void recycleAnimator(Animator animator) {
        stopAnimator(animator);
        if (animator != null) {
            animator.removeAllListeners();
        }
    }

    public static void stopAnimator(Animator animator) {
        if (animator == null || !animator.isRunning()) {
            return;
        }
        animator.end();
    }

    public final int getScreenHeight() {
        return this.mScreenHeight;
    }

    public final int getScreenWidth() {
        return this.mScreenWidth;
    }

    public final int getViewHeight() {
        return this.mViewHeight;
    }

    public final int getViewWidth() {
        return this.mViewWidth;
    }

    public final void initResource(int i, Context context) throws Resources.NotFoundException {
        float width;
        if (this.isSettingInterface && this.isShowNotificationIcon && this.mNotificationTranslateIcon == null) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isExpRegion()) {
                this.mNotificationTranslateIcon = getBitmapFromVectorDrawable(R.drawable.aod_notifacation_translate_icon_exp, context);
            } else {
                this.mNotificationTranslateIcon = getBitmapFromVectorDrawable(R.drawable.aod_notifacation_translate_icon, context);
            }
            Bitmap bitmapFromVectorDrawable = getBitmapFromVectorDrawable(R.drawable.aod_notifacation_fade_in_icon, context);
            this.mNotificationFadeInIcon = bitmapFromVectorDrawable;
            if (this.mNotificationTranslateIcon == null || bitmapFromVectorDrawable == null) {
                return;
            }
            this.mScaleIcon = (this.AOD_NOTIFICATION_ICON_SCALE * this.mViewWidth) / r1.getWidth();
            this.mNotificationTranslateIconPosition = r1.getWidth() / 2;
            Bitmap bitmap = this.mNotificationTranslateIcon;
            float f = this.mScaleIcon;
            this.mNotificationTranslateIcon = convertBitmap(bitmap, f, f);
            Bitmap bitmap2 = this.mNotificationFadeInIcon;
            float f2 = this.mScaleIcon;
            this.mNotificationFadeInIcon = convertBitmap(bitmap2, f2, f2);
            this.mNotificationIconSpace = getResources().getDimensionPixelOffset(R.dimen.aod_surface_setting_curved_width);
        }
        Paint paint = this.mMaskPaint;
        if (paint == null) {
            paint = null;
        }
        paint.setAlpha(255);
        String str = this.mColor;
        if (TextUtils.isEmpty(str) || PersonalityData.NONE_LIVE_CLOCK.equals(str)) {
            return;
        }
        Bitmap[] bitmapArr = this.mViewLeftList;
        if ((bitmapArr == null ? null : bitmapArr)[i] != null) {
            if (bitmapArr == null) {
                bitmapArr = null;
            }
            Bitmap bitmap3 = bitmapArr[i];
            bitmap3.getClass();
            if (!bitmap3.isRecycled()) {
                return;
            }
        }
        Resources resources = context.getResources();
        SurfaceData surfaceData = SurfaceData.getInstance(context);
        SurfaceData.StyleItem styleInner = surfaceData.getStyleInner(this.mColor);
        if (styleInner == null) {
            styleInner = surfaceData.getDefaultStyle();
        }
        if (styleInner == null) {
            return;
        }
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(styleInner.getAnimRes());
        int length = typedArrayObtainTypedArray.length();
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = typedArrayObtainTypedArray.getResourceId(i2, this.NUM_MINUS_1);
        }
        typedArrayObtainTypedArray.recycle();
        Bitmap[] bitmapArr2 = this.mViewLeftList;
        if (bitmapArr2 == null) {
            bitmapArr2 = null;
        }
        bitmapArr2[i] = BitmapFactory.decodeResource(resources, iArr[0]);
        Bitmap[] bitmapArr3 = this.mViewRightList;
        if (bitmapArr3 == null) {
            bitmapArr3 = null;
        }
        bitmapArr3[i] = BitmapFactory.decodeResource(resources, iArr[this.NUM_1]);
        if (this.mScaleHeight < 0.0f) {
            float f3 = this.mViewHeight - (this.topOrBottomMargin * 2.0f);
            Bitmap[] bitmapArr4 = this.mViewLeftList;
            if (bitmapArr4 == null) {
                bitmapArr4 = null;
            }
            bitmapArr4[i].getClass();
            this.mScaleHeight = f3 / r0.getHeight();
            if (this.isSettingInterface) {
                float f4 = this.mViewWidth * this.mBitmapScaleWidth;
                Bitmap[] bitmapArr5 = this.mViewLeftList;
                if (bitmapArr5 == null) {
                    bitmapArr5 = null;
                }
                Bitmap bitmap4 = bitmapArr5[i];
                bitmap4.getClass();
                int width2 = bitmap4.getWidth();
                Bitmap[] bitmapArr6 = this.mViewRightList;
                if (bitmapArr6 == null) {
                    bitmapArr6 = null;
                }
                bitmapArr6[i].getClass();
                width = f4 / (r2.getWidth() + width2);
            } else {
                width = 1.0f;
            }
            this.mScaleWidth = width;
        }
        Bitmap[] bitmapArr7 = this.mViewLeftList;
        Bitmap[] bitmapArr8 = bitmapArr7 == null ? null : bitmapArr7;
        if (bitmapArr7 == null) {
            bitmapArr7 = null;
        }
        bitmapArr8[i] = convertBitmap(bitmapArr7[i], this.mScaleWidth, this.mScaleHeight);
        Bitmap[] bitmapArr9 = this.mViewRightList;
        Bitmap[] bitmapArr10 = bitmapArr9 == null ? null : bitmapArr9;
        if (bitmapArr9 == null) {
            bitmapArr9 = null;
        }
        bitmapArr10[i] = convertBitmap(bitmapArr9[i], this.mScaleWidth, this.mScaleHeight);
        Bitmap[] bitmapArr11 = this.mViewLeftList;
        if (bitmapArr11 == null) {
            bitmapArr11 = null;
        }
        bitmapArr11[i].getClass();
        this.mBitmapWidth = r9.getWidth();
        Bitmap[] bitmapArr12 = this.mViewLeftList;
        Bitmap bitmap5 = (bitmapArr12 != null ? bitmapArr12 : null)[i];
        bitmap5.getClass();
        bitmap5.getHeight();
        this.mViewRightX = this.mViewWidth - this.rightMargin;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        AnimatorSet animatorSet;
        super.onAttachedToWindow();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "ColorCurvedDisplayView-->onAttachedToWindow");
        }
        this.mTime = System.currentTimeMillis();
        this.mIsAttached = true;
        if (this.isSettingInterface && this.isShowNotificationIcon && (animatorSet = this.mNotificationIconAnimatorSet) != null) {
            animatorSet.setStartDelay(this.AOD_NOTIFICATION_ICON_DELAY);
            animatorSet.start();
        }
        String str = this.mColor;
        if (!TextUtils.isEmpty(str) && !PersonalityData.NONE_LIVE_CLOCK.equals(str)) {
            startAnimation();
            return;
        }
        if (this.isSettingInterface || !TextUtils.equals(this.mColor, getContext().getString(R.string.oplus_curved_display_style_none))) {
            return;
        }
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        postDelayed(anonymousClass3, this.mNotificationDisplayTime);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "ColorCurvedDisplayView-->onDetachedFromWindow");
        }
        this.mIsAttached = false;
        stopAnimator(this.mNotificationTranslateIconAnimator);
        stopAnimator(this.mNotificationFadeInIconAnimator);
        stopAnimator(this.mNotificationIconAnimatorSet);
        stopAnimator(this.mTransitionAnimator);
        stopAnimator(this.mNotificationMaskAnimator);
        stopAnimator(this.mNotificationFadeInAnimator);
        stopAnimator(this.mNotificationFadeOutAnimator);
        stopAnimator(this.mNotificationAnimatorSet);
        stopAnimator(this.mNoneFadeOutAnimator);
        Paint[] paintArr = this.mPaintList;
        if (paintArr == null) {
            paintArr = null;
        }
        int length = paintArr.length;
        for (int i = 0; i < length; i++) {
            this.mTransitionStartPaintAlpha[i] = 0;
            Paint[] paintArr2 = this.mPaintList;
            if (paintArr2 == null) {
                paintArr2 = null;
            }
            paintArr2[i].setAlpha(0);
            Bitmap[] bitmapArr = this.mViewLeftList;
            Bitmap[] bitmapArr2 = bitmapArr == null ? null : bitmapArr;
            if (bitmapArr == null) {
                bitmapArr = null;
            }
            Bitmap bitmap = bitmapArr[i];
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
                bitmap = null;
            }
            bitmapArr2[i] = bitmap;
            Bitmap[] bitmapArr3 = this.mViewRightList;
            Bitmap[] bitmapArr4 = bitmapArr3 == null ? null : bitmapArr3;
            if (bitmapArr3 == null) {
                bitmapArr3 = null;
            }
            Bitmap bitmap2 = bitmapArr3[i];
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap2.recycle();
                bitmap2 = null;
            }
            bitmapArr4[i] = bitmap2;
        }
        Bitmap bitmap3 = this.mNotificationTranslateIcon;
        if (bitmap3 != null && !bitmap3.isRecycled()) {
            Bitmap bitmap4 = this.mNotificationTranslateIcon;
            bitmap4.getClass();
            bitmap4.recycle();
            this.mNotificationTranslateIcon = null;
        }
        Bitmap bitmap5 = this.mNotificationFadeInIcon;
        if (bitmap5 != null && !bitmap5.isRecycled()) {
            Bitmap bitmap6 = this.mNotificationFadeInIcon;
            bitmap6.getClass();
            bitmap6.recycle();
            this.mNotificationFadeInIcon = null;
        }
        recycleAnimator(this.mNotificationTranslateIconAnimator);
        this.mNotificationTranslateIconAnimator = null;
        recycleAnimator(this.mNotificationFadeInIconAnimator);
        this.mNotificationFadeInIconAnimator = null;
        recycleAnimator(this.mNotificationIconAnimatorSet);
        this.mNotificationIconAnimatorSet = null;
        recycleAnimator(this.mTransitionAnimator);
        this.mTransitionAnimator = null;
        recycleAnimator(this.mNotificationMaskAnimator);
        this.mNotificationMaskAnimator = null;
        recycleAnimator(this.mNotificationFadeInAnimator);
        this.mNotificationFadeInAnimator = null;
        recycleAnimator(this.mNotificationFadeOutAnimator);
        this.mNotificationFadeOutAnimator = null;
        recycleAnimator(this.mNotificationAnimatorSet);
        this.mNotificationAnimatorSet = null;
        recycleAnimator(this.mNoneFadeOutAnimator);
        this.mNoneFadeOutAnimator = null;
        this.mAnimationEndListener = null;
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        CurvedDisplayManager curvedDisplayManager;
        super.onDraw(canvas);
        if (!this.isSettingInterface) {
            if (AODDisplayUtil.getInstance(((View) this).mContext).getPerformAodType() != 0 && (curvedDisplayManager = this.manager) != null && curvedDisplayManager.getCurvedDisplayNotificationSwitchState() == 1) {
                OpIncomingNotificationPaint opIncomingNotificationPaint = this.mIncomingNotiPaint;
                if (opIncomingNotificationPaint != null) {
                    canvas.drawColor(-16777216);
                    int height = (canvas.getHeight() - opIncomingNotificationPaint.mLayoutHeight) / 2;
                    if (opIncomingNotificationPaint.mDrawable != null) {
                        canvas.save();
                        canvas.translate(0.0f, height);
                        opIncomingNotificationPaint.mDrawable.draw(canvas);
                        canvas.restore();
                    }
                    if (opIncomingNotificationPaint.mHeaderLayout != null) {
                        canvas.save();
                        Point point = opIncomingNotificationPaint.mHeaderPoint;
                        canvas.translate(point.x, point.y + height);
                        opIncomingNotificationPaint.mPaint.setColor(opIncomingNotificationPaint.mMainColor);
                        opIncomingNotificationPaint.mHeaderLayout.draw(canvas);
                        canvas.restore();
                    }
                    opIncomingNotificationPaint.mPaint.setColor(-1);
                    if (opIncomingNotificationPaint.mTitleLayout != null) {
                        canvas.save();
                        Point point2 = opIncomingNotificationPaint.mTitlePoint;
                        canvas.translate(point2.x, point2.y + height);
                        opIncomingNotificationPaint.mTitleLayout.draw(canvas);
                        canvas.restore();
                    }
                    if (opIncomingNotificationPaint.mMessageLayout != null) {
                        canvas.save();
                        Point point3 = opIncomingNotificationPaint.mMessagePoint;
                        canvas.translate(point3.x, height + point3.y);
                        opIncomingNotificationPaint.mMessageLayout.draw(canvas);
                        canvas.restore();
                    }
                }
            } else if (this.mIncomingNotiPaint != null) {
                canvas.drawColor(-16777216);
            }
        }
        Bitmap bitmap = this.mNotificationTranslateIcon;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (this.mViewWidth / 2) - this.mNotificationTranslateIconPosition, this.mViewHeight * this.mNotificationTop, this.mTranslateIconPaint);
        }
        Bitmap bitmap2 = this.mNotificationFadeInIcon;
        if (bitmap2 != null) {
            Paint paint = this.mFadeInIconPaint;
            paint.getClass();
            if (paint.getAlpha() > 0) {
                canvas.save();
                canvas.translate((((1.0f - this.mScaleIcon) * bitmap2.getWidth()) / 2.0f) + (this.mViewWidth / 2) + this.mNotificationIconSpace, (((1.0f - this.mScaleIcon) * bitmap2.getHeight()) / 2.0f) + (this.mViewHeight * this.mNotificationTop));
                float f = this.mScaleIcon;
                canvas.scale(f, f);
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, this.mFadeInIconPaint);
                canvas.restore();
            }
        }
        canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        RectF rectF = this.mClipRect;
        if (rectF == null) {
            rectF = null;
        }
        float f2 = this.leftMargin;
        float f3 = this.topOrBottomMargin;
        rectF.set(f2, f3, this.mViewWidth - this.rightMargin, this.mViewHeight - f3);
        RectF rectF2 = this.mClipRect;
        if (rectF2 == null) {
            rectF2 = null;
        }
        canvas.clipRect(rectF2);
        float fM = KeylinesKt$$ExternalSyntheticOutline0.m(this.mViewHeight, this.mProgress, canvas.getHeight(), 2.0f);
        this.mCanvasDrawingHeight = fM;
        canvas.translate(0.0f, fM);
        canvas.scale(1.0f, this.mProgress);
        RectF rectF3 = this.mBitmapDstRightRect;
        (rectF3 == null ? null : rectF3).right = this.mViewRightX + this.mBitmapLeftMargin;
        float f4 = (this.mViewHeight / 2.0f) - this.mCanvasDrawingHeight;
        float f5 = this.mBitmapWidth;
        boolean z = f4 < f5 / 2.0f;
        RectF rectF4 = this.mBitmapDstLeftRect;
        RectF rectF5 = rectF4 == null ? null : rectF4;
        if (rectF4 == null) {
            rectF4 = null;
        }
        rectF5.right = rectF4.left + (z ? f4 * 2.0f : f5);
        RectF rectF6 = rectF3 == null ? null : rectF3;
        if (rectF3 == null) {
            rectF3 = null;
        }
        float f6 = rectF3.right;
        if (z) {
            f5 = f4 * 2.0f;
        }
        rectF6.left = f6 - f5;
        Paint[] paintArr = this.mPaintList;
        if (paintArr == null) {
            paintArr = null;
        }
        int length = paintArr.length;
        for (int i = 0; i < length; i++) {
            Paint[] paintArr2 = this.mPaintList;
            if (paintArr2 == null) {
                paintArr2 = null;
            }
            if (paintArr2[i].getAlpha() > 0) {
                Bitmap[] bitmapArr = this.mViewLeftList;
                if (bitmapArr == null) {
                    bitmapArr = null;
                }
                Bitmap bitmap3 = bitmapArr[i];
                if (bitmap3 != null) {
                    RectF rectF7 = this.mBitmapDstLeftRect;
                    if (rectF7 == null) {
                        rectF7 = null;
                    }
                    Paint[] paintArr3 = this.mPaintList;
                    if (paintArr3 == null) {
                        paintArr3 = null;
                    }
                    canvas.drawBitmap(bitmap3, (Rect) null, rectF7, paintArr3[i]);
                }
                Bitmap[] bitmapArr2 = this.mViewRightList;
                if (bitmapArr2 == null) {
                    bitmapArr2 = null;
                }
                Bitmap bitmap4 = bitmapArr2[i];
                if (bitmap4 != null) {
                    RectF rectF8 = this.mBitmapDstRightRect;
                    if (rectF8 == null) {
                        rectF8 = null;
                    }
                    Paint[] paintArr4 = this.mPaintList;
                    if (paintArr4 == null) {
                        paintArr4 = null;
                    }
                    canvas.drawBitmap(bitmap4, (Rect) null, rectF8, paintArr4[i]);
                }
            }
        }
        canvas.restore();
    }

    public final void recordColor(String str) {
        if (str != null) {
            this.mColor = str;
            this.mCurrentColorPosition = Intrinsics.areEqual(str, this.RED) ? 0 : Intrinsics.areEqual(str, this.BLUE) ? 1 : 2;
        }
    }

    public final void removeAnimationEndListener() {
        this.mAnimationEndListener = null;
    }

    public final void setAnimationEndListener(AnimationEndListener animationEndListener) {
        this.mAnimationEndListener = animationEndListener;
    }

    public final void setColor(String str, boolean z) throws Resources.NotFoundException {
        if (TextUtils.isEmpty(str) || ((View) this).mContext == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "ColorCurvedDisplayView-->color or mContext is null return");
                return;
            }
            return;
        }
        str.getClass();
        AnimatorSet animatorSet = this.mNotificationAnimatorSet;
        if (animatorSet != null && animatorSet.isRunning() && animatorSet.getCurrentPlayTime() >= this.mNotificationFadeOutDelay) {
            if (z) {
                return;
            }
            animatorSet.end();
            recordColor(str);
            initResource(this.mCurrentColorPosition, ((View) this).mContext);
            startAnimation();
            return;
        }
        recordColor(str);
        initResource(this.mCurrentColorPosition, ((View) this).mContext);
        AnimatorSet animatorSet2 = this.mNotificationAnimatorSet;
        if (animatorSet2 == null || !animatorSet2.isRunning()) {
            Paint[] paintArr = this.mPaintList;
            (paintArr != null ? paintArr : null)[this.mCurrentColorPosition].setAlpha(255);
            startAnimation();
            return;
        }
        if (this.mTransitionAnimator == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.addUpdateListener(this.mColorCurvedDisplayUpdateListener);
            valueAnimator.addListener(this.mAnimatorListener);
            this.mTransitionAnimator = valueAnimator;
        }
        ValueAnimator valueAnimator2 = this.mTransitionAnimator;
        if (valueAnimator2 != null) {
            if (valueAnimator2.isRunning()) {
                valueAnimator2.cancel();
            }
            Paint[] paintArr2 = this.mPaintList;
            if (paintArr2 == null) {
                paintArr2 = null;
            }
            if (paintArr2[this.mCurrentColorPosition].getAlpha() > 0) {
                Paint[] paintArr3 = this.mPaintList;
                if (paintArr3 == null) {
                    paintArr3 = null;
                }
                valueAnimator2.setIntValues(paintArr3[this.mCurrentColorPosition].getAlpha(), 255);
                valueAnimator2.setDuration(this.TRANSITION_DURATION - (((this.mPaintList != null ? r3 : null)[this.mCurrentColorPosition].getAlpha() * this.TRANSITION_DURATION) / 255));
            } else {
                valueAnimator2.setIntValues(0, 255);
                valueAnimator2.setDuration(this.TRANSITION_DURATION);
            }
            valueAnimator2.start();
        }
    }

    public final void setIsFirstChoice(boolean z) {
    }

    public final void startAnimation() {
        if (this.mNotificationAnimatorSet == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.setDuration(this.mNotificationMaskMoveDuration);
            valueAnimator.setInterpolator(new PathInterpolator(this.NOTIFICATION_MASK_BEZIER_CONTROL_ONE_X, this.NOTIFICATION_MASK_BEZIER_CONTROL_ONE_Y, this.NOTIFICATION_MASK_BEZIER_CONTROL_TWO_X, this.NOTIFICATION_MASK_BEZIER_CONTROL_TWO_Y));
            valueAnimator.addUpdateListener(this.mColorCurvedDisplayUpdateListener);
            this.mNotificationMaskAnimator = valueAnimator;
            ValueAnimator valueAnimator2 = new ValueAnimator();
            valueAnimator2.setIntValues(0, this.FADE_IN_ALPHA_END);
            valueAnimator2.setDuration(this.AOD_NOTIFICATION_FADE_DURATION);
            valueAnimator2.addUpdateListener(this.mColorCurvedDisplayUpdateListener);
            this.mNotificationFadeInAnimator = valueAnimator2;
            ValueAnimator valueAnimator3 = new ValueAnimator();
            valueAnimator3.setIntValues(this.FADE_OUT_ALPHA_START, 0);
            valueAnimator3.setInterpolator(new PathInterpolator(this.NOTIFICATION_FADEOUT_BEZIER_CONTROL_ONE_X, 0.0f, this.NOTIFICATION_FADEOUT_BEZIER_CONTROL_TWO_X, this.NOTIFICATION_FADEOUT_BEZIER_CONTROL_TWO_Y));
            valueAnimator3.setDuration(this.mNotificationFadeOutDuration);
            valueAnimator3.setStartDelay(this.mNotificationFadeOutDelay);
            valueAnimator3.addUpdateListener(this.mColorCurvedDisplayUpdateListener);
            this.mNotificationFadeOutAnimator = valueAnimator3;
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(this.mNotificationMaskAnimator).with(this.mNotificationFadeInAnimator).with(this.mNotificationFadeOutAnimator);
            animatorSet.addListener(this.mAnimatorListener);
            this.mNotificationAnimatorSet = animatorSet;
        }
        AnimatorSet animatorSet2 = this.mNotificationAnimatorSet;
        animatorSet2.getClass();
        animatorSet2.setStartDelay((this.isSettingInterface && this.isNeedDelay) ? this.AOD_NOTIFICATION_ICON_DELAY + 250 : 0L);
        AnimatorSet animatorSet3 = this.mNotificationAnimatorSet;
        animatorSet3.getClass();
        animatorSet3.start();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "ColorCurvedDisplayView-->startAnimation");
        }
    }

    public final void updateReceiveNotification(StatusBarNotification statusBarNotification) throws Resources.NotFoundException {
        String strValueOf;
        CharSequence charSequence;
        int i;
        OpIncomingNotificationPaint opIncomingNotificationPaint = this.mIncomingNotiPaint;
        if (opIncomingNotificationPaint != null) {
            int i2 = opIncomingNotificationPaint.mMessageMarginTop;
            int i3 = opIncomingNotificationPaint.mTitleMarginTop;
            int i4 = opIncomingNotificationPaint.mHeaderMarginStart;
            boolean z = opIncomingNotificationPaint.mIsRTL;
            int i5 = opIncomingNotificationPaint.mScreenWidth;
            if (statusBarNotification == null || statusBarNotification.getNotification() == null) {
                opIncomingNotificationPaint.mLayoutHeight = 0;
                return;
            }
            int i6 = statusBarNotification.getNotification().color;
            opIncomingNotificationPaint.mMainColor = i6 == 0 ? -1 : ContrastColorUtil.changeColorLightness(i6, 25);
            int height = opIncomingNotificationPaint.mIconSize;
            Drawable applicationIcon = CommonUtils.getApplicationIcon(opIncomingNotificationPaint.mContext, statusBarNotification.getPackageName());
            if (applicationIcon != null) {
                opIncomingNotificationPaint.mDrawable = applicationIcon;
                applicationIcon.setBounds(opIncomingNotificationPaint.mIconRect);
            } else {
                opIncomingNotificationPaint.mDrawable = null;
            }
            Notification notification = statusBarNotification.getNotification();
            try {
                strValueOf = Notification.Builder.recoverBuilder(opIncomingNotificationPaint.mContext, notification).loadHeaderAppName();
            } catch (RuntimeException e) {
                Log.e("OpIncomingNotificationPaint", "Unable to recover builder", e);
                Parcelable parcelable = notification.extras.getParcelable("android.appInfo");
                strValueOf = parcelable instanceof ApplicationInfo ? String.valueOf(((ApplicationInfo) parcelable).loadLabel(opIncomingNotificationPaint.mContext.getPackageManager())) : null;
            }
            TextDirectionHeuristic textDirectionHeuristic = z ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            opIncomingNotificationPaint.mPaint.getFontMetrics();
            if (strValueOf != null) {
                Rect rect = opIncomingNotificationPaint.mIconRect;
                if (z) {
                    i = rect.left - i4;
                    i4 = opIncomingNotificationPaint.mHeaderPoint.x;
                } else {
                    i = i5 - rect.right;
                }
                StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(strValueOf.toString(), 0, strValueOf.length(), opIncomingNotificationPaint.mPaint, i - i4).setTextDirection(textDirectionHeuristic).setMaxLines(1).setEllipsize(TextUtils.TruncateAt.END).build();
                opIncomingNotificationPaint.mHeaderLayout = staticLayoutBuild;
                height = Math.max(height, staticLayoutBuild.getHeight());
                opIncomingNotificationPaint.mHeaderPoint.y = Math.abs(height - opIncomingNotificationPaint.mHeaderLayout.getHeight()) / 2;
            } else {
                opIncomingNotificationPaint.mHeaderLayout = null;
            }
            Bundle bundle = statusBarNotification.getNotification().extras;
            CharSequence charSequence2 = bundle.getCharSequence("android.text");
            if (((NotificationKeyguardHelper) DependencyEx.sDependency.getDependency(NotificationKeyguardHelper.class)).mLockScreenNotificationState == 2 || ((PrivacyHelper) DependencyEx.sDependency.getDependency(PrivacyHelper.class)).needEncrypted(statusBarNotification.getPackageName(), statusBarNotification.getUid(), statusBarNotification.getKey())) {
                charSequence2 = opIncomingNotificationPaint.mContext.getResources().getQuantityString(R.plurals.notification_hidden_content, 1, 1);
                charSequence = null;
            } else {
                charSequence = Notification.MessagingStyle.class.equals(statusBarNotification.getNotification().getNotificationStyle()) ? bundle.getCharSequence("android.conversationTitle") : bundle.getCharSequence("android.title");
                CharSequence[] charSequenceArray = bundle.getCharSequenceArray("android.textLines");
                if (charSequenceArray != null && charSequenceArray.length != 0) {
                    charSequence2 = OpIncomingNotificationPaint.LAST_NOTIFICATION_FIRST[0].equals(statusBarNotification.getPackageName()) ? charSequenceArray[0] : charSequenceArray[charSequenceArray.length - 1];
                }
            }
            if (charSequence != null) {
                StaticLayout staticLayoutBuild2 = StaticLayout.Builder.obtain(charSequence.toString(), 0, charSequence.length(), opIncomingNotificationPaint.mPaint, i5 - (opIncomingNotificationPaint.mTitlePoint.x * 2)).setTextDirection(textDirectionHeuristic).setMaxLines(1).setEllipsize(TextUtils.TruncateAt.END).build();
                opIncomingNotificationPaint.mTitleLayout = staticLayoutBuild2;
                opIncomingNotificationPaint.mTitlePoint.y = height + i3;
                height += staticLayoutBuild2.getHeight() + i3;
            } else {
                opIncomingNotificationPaint.mTitleLayout = null;
            }
            if (charSequence2 == null || charSequence2.length() <= 0) {
                Log.i("OpIncomingNotificationPaint", "small text content is empty");
                opIncomingNotificationPaint.mMessageLayout = null;
            } else {
                StaticLayout staticLayoutBuild3 = StaticLayout.Builder.obtain(charSequence2.toString(), 0, charSequence2.length(), opIncomingNotificationPaint.mPaint, i5 - (opIncomingNotificationPaint.mMessagePoint.x * 2)).setTextDirection(textDirectionHeuristic).setMaxLines(6).setEllipsize(TextUtils.TruncateAt.END).build();
                opIncomingNotificationPaint.mMessageLayout = staticLayoutBuild3;
                opIncomingNotificationPaint.mMessagePoint.y = height + i2;
                height += staticLayoutBuild3.getHeight() + i2;
            }
            opIncomingNotificationPaint.mLayoutHeight = height;
        }
    }

    public OplusAodCurvedDisplayView(Context context, String str, boolean z) {
        this(context, str, z, false, false, 56);
    }

    public OplusAodCurvedDisplayView(Context context, String str, boolean z, boolean z2) {
        this(context, str, z, z2, false, 48);
    }

    public OplusAodCurvedDisplayView(Context context, String str, boolean z, boolean z2, boolean z3) {
        this(context, str, z, z2, z3, 32);
    }

    public /* synthetic */ OplusAodCurvedDisplayView(Context context, String str, boolean z, boolean z2, boolean z3, int i) {
        this(context, str, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3, (CurvedDisplayManager) null);
    }

    public OplusAodCurvedDisplayView(Context context, String str) {
        this(context, str, false, false, false, 60);
    }
}
