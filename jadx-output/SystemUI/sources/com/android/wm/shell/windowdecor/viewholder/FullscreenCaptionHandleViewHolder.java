package com.android.wm.shell.windowdecor.viewholder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.util.Property;
import android.util.Slog;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.preference.PreferenceManager;
import com.android.internal.view.OneShotPreDrawListener;
import com.android.systemui.R;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.splitscreen.tips.SplitTipsContainerView;
import com.android.wm.shell.windowdecor.FullScreenCornerGuideTipManager;
import com.android.wm.shell.windowdecor.FullscreenTaskImageView;
import com.android.wm.shell.windowdecor.FullscreenTaskIndicatorManager;
import com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController;
import com.android.wm.shell.windowdecor.FullscreenTaskWindowDecoration;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.splitscreen.DividerUtils;
import com.oplus.splitscreen.observer.CloseSystemDialogObserver;
import com.support.appcompat.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class FullscreenCaptionHandleViewHolder {
    private static final String PREFERENCE_WINDOW_DECOR_SHOW_CNT = "fullscreen_window_decor_show_cnt";
    private static final long ROTATE_ANIM_RESPONSE_MS = 1500;
    private static final String TAG = "FullscreenCaptionHandleViewHolder";
    private static final int WINDOW_DECOR_SHOW_CNT_MAX = 3;
    private final ImageButton mCaptionHandle;
    private final ImageView mCaptionHandleBg;
    private final ViewGroup mCaptionHandleContainer;
    private final Context mContext;
    private FullscreenTaskWindowDecoration mDecoration;
    private final FullscreenTaskImageView mIndicatorView;
    private final InnerSplitTips mInnerSplitTips;
    private boolean mIsExternalDisplay;
    private final View mRootView;
    private AnimatorSet mRunningRotationAnimator;
    private FullscreenTaskIndicatorManager mTaskIndicatorManager;
    private static Boolean DEBUG = Boolean.valueOf(SystemProperties.getBoolean("persist.sys.assert.panic", false));
    private static int sWindowDecorShowCnt = -1;
    private ActivityManager.RunningTaskInfo mTaskInfo = null;
    private StatusBarInputLayer mStatusBarInputLayer = null;
    private AnimatorSet mCaptionHandleBgAnimatorForTouch = null;
    private AnimatorSet mCaptionHandleBgAnimatorForHover = null;
    private HandleViewAnimator mRunningHandleViewAnimator = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    interface HandleViewAnimator {
        default void start() {
        }

        default void stop() {
        }

        default void updateDrawableTintList() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class HandleViewEnterAnimator implements HandleViewAnimator {
        private final Animatable2.AnimationCallback mAnimCallback;
        private final ImageView mHostView;
        private final AnimatedVectorDrawable mImageDrawable;

        public HandleViewEnterAnimator(ImageView imageView, int i, Animatable2.AnimationCallback animationCallback) {
            this.mHostView = imageView;
            this.mImageDrawable = (AnimatedVectorDrawable) AppCompatResources.getDrawable(imageView.getContext(), i);
            this.mAnimCallback = animationCallback;
        }

        @Override // com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder.HandleViewAnimator
        public void start() {
            AnimatedVectorDrawable animatedVectorDrawable = this.mImageDrawable;
            if (animatedVectorDrawable == null) {
                return;
            }
            this.mHostView.setImageDrawable(animatedVectorDrawable);
            this.mImageDrawable.forceAnimationOnUI();
            this.mImageDrawable.registerAnimationCallback(this.mAnimCallback);
            this.mImageDrawable.start();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class InnerSplitTips implements CloseSystemDialogObserver.OnCloseSystemDialogListener {
        private static final int MSG_HIDE_SPLIT_TIPS = 2;
        private static final int MSG_SHOW_SPLIT_TIPS = 1;
        private static final int MSG_UPDATE_SPLIT_TIPS = 3;
        private static final String PREFERENCE_INNER_SPLIT_TIPS_SHOW_CNT = "inner_split_tip_show_cnt";
        private static final String TAG = "InnerSplitTips";
        private static final int TIPS_SHOW_CNT_MAX = 1;
        private static final Object mCntSyncObject = new Object();
        private static int sInnerSplitTipsShowCnt = -1;
        private final Context mContext;
        private final Handler mMainHandler;
        private PopupWindow.OnDismissListener mOnDismissCallback;
        private COUIToolTips mTips;
        private SplitTipsContainerView mTipsContainerView;
        private final WindowManager mWM;
        private final Rect mLastCaptionBounds = new Rect();
        private volatile boolean mIsShowing = false;

        public InnerSplitTips(Context context, Looper looper) {
            this.mContext = context;
            this.mWM = (WindowManager) context.getSystemService("window");
            this.mMainHandler = new Handler(looper) { // from class: com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder.InnerSplitTips.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    super.handleMessage(message);
                    int i = message.what;
                    if (i == 1) {
                        InnerSplitTips.this.showTipsInner((Rect) message.obj);
                    } else if (i == 2) {
                        InnerSplitTips.this.hideTipsInner(message.arg1 > 0);
                    } else {
                        if (i != 3) {
                            return;
                        }
                        InnerSplitTips.this.updateTipsInner((Rect) message.obj);
                    }
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void hideTipsInner(boolean z) {
            if (this.mIsShowing) {
                try {
                    CloseSystemDialogObserver.getInstance().removeListener(this);
                } catch (Exception unused) {
                }
                removeTipsView();
                this.mIsShowing = false;
                if (z) {
                    synchronized (mCntSyncObject) {
                        sInnerSplitTipsShowCnt++;
                        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.mContext).edit();
                        editorEdit.putInt(PREFERENCE_INNER_SPLIT_TIPS_SHOW_CNT, sInnerSplitTipsShowCnt);
                        editorEdit.apply();
                    }
                }
                PopupWindow.OnDismissListener onDismissListener = this.mOnDismissCallback;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$showTipsView$0() {
            hideTipsInner(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$showTipsView$1(View view) {
            this.mTips.showWithDirection(view, 128, true);
        }

        private void removeTipsView() {
            SplitTipsContainerView splitTipsContainerView = this.mTipsContainerView;
            if (splitTipsContainerView != null) {
                this.mWM.removeView(splitTipsContainerView);
                this.mTipsContainerView = null;
            }
            COUIToolTips cOUIToolTips = this.mTips;
            if (cOUIToolTips != null) {
                cOUIToolTips.dismiss();
                this.mTips = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void showTipsInner(Rect rect) {
            if (this.mIsShowing) {
                return;
            }
            showTipsView(rect);
            try {
                CloseSystemDialogObserver.getInstance().addListener(this);
            } catch (Exception unused) {
            }
            this.mIsShowing = true;
        }

        private void showTipsView(Rect rect) {
            Context contextThemeWrapper = this.mContext;
            boolean z = false;
            if (contextThemeWrapper != null) {
                TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.getTheme().obtainStyledAttributes(R$styleable.COUITheme);
                z = typedArrayObtainStyledAttributes.getBoolean(4, false);
                typedArrayObtainStyledAttributes.recycle();
            }
            if (!z) {
                contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, R.style.Theme_COUI);
            }
            COUIToolTips cOUIToolTips = new COUIToolTips(contextThemeWrapper);
            this.mTips = cOUIToolTips;
            FullscreenCaptionHandleViewHolder$InnerSplitTips$$ExternalSyntheticLambda0 fullscreenCaptionHandleViewHolder$InnerSplitTips$$ExternalSyntheticLambda0 = new FullscreenCaptionHandleViewHolder$InnerSplitTips$$ExternalSyntheticLambda0();
            fullscreenCaptionHandleViewHolder$InnerSplitTips$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            cOUIToolTips.setOnCloseIconClickListener(fullscreenCaptionHandleViewHolder$InnerSplitTips$$ExternalSyntheticLambda0);
            this.mTips.setContent(this.mContext.getString(com.android.wm.shell.R.string.caption_tips_text_inner_split));
            SplitTipsContainerView splitTipsContainerView = new SplitTipsContainerView(this.mContext);
            this.mTipsContainerView = splitTipsContainerView;
            FrameLayout tipsView = splitTipsContainerView.getTipsView();
            tipsView.setX(rect.centerX());
            tipsView.setY(DividerUtils.dpToPx(8.0f, this.mContext.getResources()) + rect.bottom);
            FullscreenCaptionHandleViewHolder$InnerSplitTips$$ExternalSyntheticLambda1 fullscreenCaptionHandleViewHolder$InnerSplitTips$$ExternalSyntheticLambda1 = new FullscreenCaptionHandleViewHolder$InnerSplitTips$$ExternalSyntheticLambda1();
            fullscreenCaptionHandleViewHolder$InnerSplitTips$$ExternalSyntheticLambda1.f$0 = this;
            fullscreenCaptionHandleViewHolder$InnerSplitTips$$ExternalSyntheticLambda1.f$1 = tipsView;
            VarHandle.storeStoreFence();
            OneShotPreDrawListener.add(tipsView, fullscreenCaptionHandleViewHolder$InnerSplitTips$$ExternalSyntheticLambda1);
            WindowManager windowManager = this.mWM;
            SplitTipsContainerView splitTipsContainerView2 = this.mTipsContainerView;
            windowManager.addView(splitTipsContainerView2, splitTipsContainerView2.getWindowParams());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateTipsInner(Rect rect) {
            SplitTipsContainerView splitTipsContainerView;
            if (!this.mIsShowing || (splitTipsContainerView = this.mTipsContainerView) == null || this.mTips == null) {
                return;
            }
            FrameLayout tipsView = splitTipsContainerView.getTipsView();
            tipsView.setX(rect.centerX());
            tipsView.setY(DividerUtils.dpToPx(8.0f, this.mContext.getResources()) + rect.bottom);
            if (this.mTips.isShowing()) {
                this.mTips.refreshWhileLayoutChange();
            }
        }

        public void hideTips(boolean z) {
            if (this.mIsShowing) {
                this.mMainHandler.removeMessages(1);
                this.mMainHandler.removeMessages(2);
                Handler handler = this.mMainHandler;
                handler.sendMessage(Message.obtain(handler, 2, 1, 0));
            }
        }

        @Override // com.oplus.splitscreen.observer.CloseSystemDialogObserver.OnCloseSystemDialogListener
        public void onCloseSystemDialog() {
            hideTips(false);
        }

        public void setOnDismissCallback(PopupWindow.OnDismissListener onDismissListener) {
            this.mOnDismissCallback = onDismissListener;
        }

        public boolean showTipsIfNeed(int i, int i2, int i3, int i4) {
            synchronized (mCntSyncObject) {
                try {
                    if (sInnerSplitTipsShowCnt < 0) {
                        sInnerSplitTipsShowCnt = PreferenceManager.getDefaultSharedPreferences(this.mContext).getInt(PREFERENCE_INNER_SPLIT_TIPS_SHOW_CNT, 0);
                    }
                    if (sInnerSplitTipsShowCnt >= 1) {
                        return false;
                    }
                    this.mMainHandler.removeMessages(2);
                    this.mMainHandler.removeMessages(1);
                    Rect rect = new Rect(i, i2, i3, i4);
                    this.mLastCaptionBounds.set(rect);
                    Handler handler = this.mMainHandler;
                    handler.sendMessage(Message.obtain(handler, 1, rect));
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void updateTipsIfNeed(int i, int i2, int i3, int i4) {
            if (this.mIsShowing) {
                Rect rect = new Rect(i, i2, i3, i4);
                if (this.mLastCaptionBounds.equals(rect)) {
                    return;
                }
                this.mLastCaptionBounds.set(rect);
                this.mMainHandler.removeMessages(3);
                Handler handler = this.mMainHandler;
                handler.sendMessage(Message.obtain(handler, 3, rect));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class NoDisplayView extends View {
        public NoDisplayView(Context context) {
            super(context);
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SplitStrongHintAnimator implements HandleViewAnimator {
        private static final int MAX_SHOW_TIME = 2400;
        private final Animatable2.AnimationCallback mAnimCallback;
        private final boolean mAutoFinish;
        private final Supplier<ColorStateList> mForegroundColorSupplier;
        private final AnimatedVectorDrawable mForegroundDrawableEnter;
        private final AnimatedVectorDrawable mForegroundDrawableExit;
        private final ImageView mHostView;
        private final AnimatedVectorDrawable mImageDrawableEnter;
        private final AnimatedVectorDrawable mImageDrawableExit;
        private long mStartTime;
        private boolean mStopping;
        private final Runnable mTimeout;

        public SplitStrongHintAnimator(ImageView imageView, int i, int i2, int i3, int i4, Supplier<ColorStateList> supplier, boolean z, final Animatable2.AnimationCallback animationCallback, final Runnable runnable) {
            FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0 fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0 = new FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0(1);
            fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mTimeout = fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0;
            this.mHostView = imageView;
            Context context = imageView.getContext();
            this.mImageDrawableEnter = (AnimatedVectorDrawable) AppCompatResources.getDrawable(context, i);
            this.mImageDrawableExit = (AnimatedVectorDrawable) AppCompatResources.getDrawable(context, i2);
            this.mForegroundDrawableEnter = (AnimatedVectorDrawable) AppCompatResources.getDrawable(context, i3);
            this.mForegroundDrawableExit = (AnimatedVectorDrawable) AppCompatResources.getDrawable(context, i4);
            this.mForegroundColorSupplier = supplier;
            this.mAutoFinish = z;
            this.mAnimCallback = new Animatable2.AnimationCallback() { // from class: com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder.SplitStrongHintAnimator.1
                @Override // android.graphics.drawable.Animatable2.AnimationCallback
                public void onAnimationEnd(Drawable drawable) {
                    SplitStrongHintAnimator.this.mStopping = false;
                    SplitStrongHintAnimator.this.mHostView.setForeground(null);
                    Animatable2.AnimationCallback animationCallback2 = animationCallback;
                    if (animationCallback2 != null) {
                        animationCallback2.onAnimationEnd(drawable);
                    }
                    runnable.run();
                }

                @Override // android.graphics.drawable.Animatable2.AnimationCallback
                public void onAnimationStart(Drawable drawable) {
                    Animatable2.AnimationCallback animationCallback2 = animationCallback;
                    if (animationCallback2 != null) {
                        animationCallback2.onAnimationStart(drawable);
                    }
                }
            };
            updateDrawableTintListInner();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void stopInner() {
            AnimatedVectorDrawable animatedVectorDrawable = this.mImageDrawableExit;
            if (animatedVectorDrawable == null || this.mForegroundDrawableExit == null) {
                return;
            }
            this.mHostView.setImageDrawable(animatedVectorDrawable);
            this.mHostView.setForeground(this.mForegroundDrawableExit);
            this.mImageDrawableExit.forceAnimationOnUI();
            this.mForegroundDrawableExit.forceAnimationOnUI();
            this.mImageDrawableExit.registerAnimationCallback(this.mAnimCallback);
            this.mImageDrawableExit.start();
            this.mForegroundDrawableExit.start();
        }

        private void updateDrawableTintListInner() {
            ColorStateList colorStateList = this.mForegroundColorSupplier.get();
            AnimatedVectorDrawable animatedVectorDrawable = this.mForegroundDrawableEnter;
            if (animatedVectorDrawable != null) {
                animatedVectorDrawable.setTintList(colorStateList);
            }
            AnimatedVectorDrawable animatedVectorDrawable2 = this.mForegroundDrawableExit;
            if (animatedVectorDrawable2 != null) {
                animatedVectorDrawable2.setTintList(colorStateList);
            }
        }

        @Override // com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder.HandleViewAnimator
        public void start() {
            AnimatedVectorDrawable animatedVectorDrawable = this.mImageDrawableEnter;
            if (animatedVectorDrawable == null || this.mForegroundDrawableEnter == null) {
                return;
            }
            this.mStopping = false;
            this.mHostView.setImageDrawable(animatedVectorDrawable);
            this.mHostView.setForeground(this.mForegroundDrawableEnter);
            this.mImageDrawableEnter.forceAnimationOnUI();
            this.mForegroundDrawableEnter.forceAnimationOnUI();
            this.mImageDrawableEnter.start();
            this.mForegroundDrawableEnter.start();
            this.mStartTime = SystemClock.elapsedRealtime();
            if (this.mAutoFinish) {
                this.mHostView.postDelayed(this.mTimeout, 2400L);
            }
        }

        @Override // com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder.HandleViewAnimator
        public void stop() {
            if (this.mImageDrawableEnter == null || this.mForegroundDrawableEnter == null || this.mStopping) {
                return;
            }
            this.mStopping = true;
            this.mHostView.removeCallbacks(this.mTimeout);
            if (!this.mImageDrawableEnter.isRunning()) {
                this.mHostView.post(this.mTimeout);
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.mStartTime;
            long totalDuration = (int) (this.mImageDrawableEnter.getTotalDuration() * 0.5f);
            AnimatedVectorDrawable animatedVectorDrawable = this.mImageDrawableEnter;
            if (jElapsedRealtime > totalDuration) {
                animatedVectorDrawable.registerAnimationCallback(new Animatable2.AnimationCallback() { // from class: com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder.SplitStrongHintAnimator.2
                    @Override // android.graphics.drawable.Animatable2.AnimationCallback
                    public void onAnimationEnd(Drawable drawable) {
                        SplitStrongHintAnimator.this.mHostView.post(SplitStrongHintAnimator.this.mTimeout);
                    }
                });
                return;
            }
            animatedVectorDrawable.registerAnimationCallback(this.mAnimCallback);
            this.mImageDrawableEnter.reverse();
            this.mForegroundDrawableEnter.reverse();
        }

        @Override // com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder.HandleViewAnimator
        public void updateDrawableTintList() {
            updateDrawableTintListInner();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SplitWeakHintAnimator implements HandleViewAnimator {
        private static final int MAX_SHOW_TIME = 1200;
        private final Animatable2.AnimationCallback mAnimCallback;
        private final ImageView mHostView;
        private final AnimatedVectorDrawable mImageDrawableEnter;
        private final AnimatedVectorDrawable mImageDrawableExit;
        private long mStartTime;
        private final Runnable mTimeout;

        public SplitWeakHintAnimator(ImageView imageView, int i, int i2, Animatable2.AnimationCallback animationCallback) {
            FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0 fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0 = new FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0(2);
            fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mTimeout = fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0;
            this.mHostView = imageView;
            Context context = imageView.getContext();
            this.mImageDrawableEnter = (AnimatedVectorDrawable) AppCompatResources.getDrawable(context, i);
            this.mImageDrawableExit = (AnimatedVectorDrawable) AppCompatResources.getDrawable(context, i2);
            this.mAnimCallback = animationCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void stopInner() {
            AnimatedVectorDrawable animatedVectorDrawable = this.mImageDrawableExit;
            if (animatedVectorDrawable == null) {
                return;
            }
            this.mHostView.setImageDrawable(animatedVectorDrawable);
            this.mImageDrawableExit.forceAnimationOnUI();
            this.mImageDrawableExit.registerAnimationCallback(this.mAnimCallback);
            this.mImageDrawableExit.start();
        }

        @Override // com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder.HandleViewAnimator
        public void start() {
            AnimatedVectorDrawable animatedVectorDrawable = this.mImageDrawableEnter;
            if (animatedVectorDrawable == null) {
                return;
            }
            this.mHostView.setImageDrawable(animatedVectorDrawable);
            this.mImageDrawableEnter.forceAnimationOnUI();
            this.mImageDrawableEnter.start();
            this.mStartTime = SystemClock.elapsedRealtime();
            this.mHostView.postDelayed(this.mTimeout, 1200L);
        }

        @Override // com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder.HandleViewAnimator
        public void stop() {
            AnimatedVectorDrawable animatedVectorDrawable = this.mImageDrawableEnter;
            if (animatedVectorDrawable == null || !animatedVectorDrawable.isRunning() || SystemClock.elapsedRealtime() - this.mStartTime > ((int) (this.mImageDrawableEnter.getTotalDuration() * 0.6666667f))) {
                return;
            }
            this.mHostView.removeCallbacks(this.mTimeout);
            this.mImageDrawableEnter.registerAnimationCallback(this.mAnimCallback);
            this.mImageDrawableEnter.reverse();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class StatusBarInputLayer {
        private final View mView;
        private final WindowManager mWindowManager;

        public StatusBarInputLayer(Context context, int i, int i2, int i3, int i4, int i5) {
            WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
            this.mWindowManager = windowManager;
            NoDisplayView noDisplayView = new NoDisplayView(context);
            this.mView = noDisplayView;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i4, i5, i2, i3, 2041, 8, -2);
            layoutParams.setTitle("StatusBar InputLayer of Task=" + i);
            layoutParams.gravity = 8388659;
            layoutParams.setTrustedOverlay();
            windowManager.addView(noDisplayView, layoutParams);
        }

        public View getView() {
            return this.mView;
        }

        public void releaseView() {
            try {
                this.mWindowManager.removeViewImmediate(this.mView);
            } catch (Exception unused) {
            }
        }

        public void setPosition(int i, int i2) {
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.mView.getLayoutParams();
            if (layoutParams.x != i || layoutParams.y != i2) {
                layoutParams.x = i;
                layoutParams.y = i2;
            }
            this.mWindowManager.updateViewLayout(this.mView, layoutParams);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public FullscreenCaptionHandleViewHolder(View view, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener, FullscreenTaskIndicatorManager fullscreenTaskIndicatorManager, FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration) {
        Context context = view.getContext();
        this.mContext = context;
        this.mDecoration = fullscreenTaskWindowDecoration;
        InnerSplitTips innerSplitTips = new InnerSplitTips(context, context.getMainLooper());
        this.mInnerSplitTips = innerSplitTips;
        FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda3 fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda3 = new FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda3();
        fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        innerSplitTips.setOnDismissCallback(fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda3);
        this.mCaptionHandleContainer = (ViewGroup) view.findViewById(com.android.wm.shell.R.id.caption_handle_container);
        this.mCaptionHandleBg = (ImageView) view.findViewById(com.android.wm.shell.R.id.caption_handle_bg);
        ImageButton imageButton = (ImageButton) view.requireViewById(com.android.wm.shell.R.id.caption_handle);
        this.mCaptionHandle = imageButton;
        this.mRootView = view.requireViewById(com.android.wm.shell.R.id.fullscreen_caption);
        this.mTaskIndicatorManager = fullscreenTaskIndicatorManager;
        FullscreenTaskImageView fullscreenTaskImageView = (FullscreenTaskImageView) view.requireViewById(fullscreenTaskIndicatorManager.getIndicatorId());
        this.mIndicatorView = fullscreenTaskImageView;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mDecoration.mTaskInfo;
        int i = runningTaskInfo != null ? runningTaskInfo.displayId : -1;
        int i2 = 0;
        int i3 = 1;
        this.mIsExternalDisplay = i != 0 && FlexibleUtils.isExternalDisplay(i, context);
        if (!FullscreenTaskIndicatorManager.isPanoramaWorkBranchEnable() || this.mIsExternalDisplay) {
            fullscreenTaskImageView.setVisibility(8);
        } else {
            fullscreenTaskImageView.setVisibility(0);
            fullscreenTaskImageView.setAlpha(0.0f);
            fullscreenTaskImageView.setOnTouchListener(this.mTaskIndicatorManager);
            fullscreenTaskImageView.setClickable(true);
            FullScreenCornerGuideTipManager.getsInstance().init(context);
        }
        FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda4 fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda4 = new FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda4();
        fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda4.f$0 = this;
        fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda4.f$1 = onTouchListener;
        VarHandle.storeStoreFence();
        imageButton.setOnTouchListener(fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda4);
        FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda5 fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda5 = new FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda5(i2);
        fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        imageButton.setOnHoverListener(fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda5);
        imageButton.setOnClickListener(onClickListener);
        FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1 fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1 = new FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1(i3);
        fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(imageButton, fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1);
        showEnterAnimIfNeed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRunningEnterAnimator() {
        AnimatorSet animatorSet = this.mRunningRotationAnimator;
        if (animatorSet != null) {
            this.mRunningRotationAnimator = null;
            animatorSet.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRunningHandleViewAnimator() {
        if (this.mRunningHandleViewAnimator != null) {
            this.mRunningHandleViewAnimator = null;
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void createStatusBarInputLayer(Point point, int i, int i2, int i3) {
        StatusBarInputLayer statusBarInputLayer = new StatusBarInputLayer(FlexibleUtils.getDisplayContext(i3, this.mContext), this.mTaskInfo.taskId, point.x, point.y, i, i2);
        this.mStatusBarInputLayer = statusBarInputLayer;
        View view = statusBarInputLayer.getView();
        view.setScreenReaderFocusable(true);
        view.setContentDescription(this.mCaptionHandle.getContentDescription());
        FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda9 fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda9 = new FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda9();
        fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        view.setOnTouchListener(fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda9);
        FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda5 fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda5 = new FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda5(1);
        fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        view.setOnHoverListener(fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ShellMainThread
    public void endSplitHintAnim() {
        HandleViewAnimator handleViewAnimator = this.mRunningHandleViewAnimator;
        if (handleViewAnimator != null) {
            handleViewAnimator.stop();
        }
    }

    private ColorStateList getCaptionHandleBarColor(ActivityManager.RunningTaskInfo runningTaskInfo) {
        boolean zShouldUseLightCaptionColors = shouldUseLightCaptionColors(runningTaskInfo);
        Context context = this.mContext;
        return zShouldUseLightCaptionColors ? context.getColorStateList(com.android.wm.shell.R.color.fullscreen_caption_handle_bar_light) : context.getColorStateList(com.android.wm.shell.R.color.fullscreen_caption_handle_bar_dark);
    }

    private ColorStateList getCaptionHandleBgColor(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return ColorStateList.valueOf(shouldUseLightCaptionColors(runningTaskInfo) ? -1 : -16777216);
    }

    private ColorStateList getFullScreenIndicatorColor(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return ColorStateList.valueOf(shouldUseLightIndicatorColors(runningTaskInfo) ? -8355712 : -10066330);
    }

    private ColorStateList getInnerSplitIconColor(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return ColorStateList.valueOf(shouldUseLightCaptionColors(runningTaskInfo) ? -436207616 : -419430401);
    }

    private boolean hasStatusBarInputLayer() {
        return this.mStatusBarInputLayer != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$createStatusBarInputLayer$7(View view, MotionEvent motionEvent) {
        this.mCaptionHandle.dispatchTouchEvent(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$createStatusBarInputLayer$8(View view, MotionEvent motionEvent) {
        this.mCaptionHandle.dispatchGenericMotionEvent(motionEvent);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        ShellExecutor executor = com.android.wm.shell.ShellMainThread.getExecutor();
        FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1 fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1 = new FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1(3);
        fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$new$1(View.OnTouchListener onTouchListener, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            updateControlBarBgForTouch(false);
        } else if (action == 1 || action == 3 || action == 5) {
            updateControlBarBgForTouch(true);
        }
        return onTouchListener.onTouch(view, motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$new$2(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 9) {
            updateControlBarBgForHover(false);
        } else if (action == 10) {
            updateControlBarBgForHover(true);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3() {
        View view = (View) this.mCaptionHandle.getParent();
        if (view != null) {
            Rect rect = new Rect();
            view.getHitRect(rect);
            view.setTouchDelegate(new TouchDelegate(rect, this.mCaptionHandle));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showSplitHintAnim$4() {
        this.mCaptionHandle.setImageResource(com.android.wm.shell.R.drawable.fullscreen_caption_handle_drawable_selector);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ColorStateList lambda$showSplitHintAnim$5() {
        return getInnerSplitIconColor(this.mTaskInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startRotateAnimForIvy$6() {
        AnimatorSet animatorSet = this.mRunningRotationAnimator;
        if (animatorSet == null || animatorSet.isRunning()) {
            return;
        }
        this.mRunningRotationAnimator.start();
    }

    private boolean shouldUseLightCaptionColors(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int taskTopOpaqueSystemBarsAppearance = FlexibleUtils.getTaskTopOpaqueSystemBarsAppearance(runningTaskInfo);
        if (taskTopOpaqueSystemBarsAppearance < 0) {
            ActivityManager.TaskDescription taskDescription = runningTaskInfo.taskDescription;
            taskTopOpaqueSystemBarsAppearance = taskDescription != null ? taskDescription.getTopOpaqueSystemBarsAppearance() : 0;
        }
        return (taskTopOpaqueSystemBarsAppearance & 8) == 0;
    }

    private boolean shouldUseLightIndicatorColors(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo.getWindowingMode() == 120) {
            return false;
        }
        int taskTopOpaqueSystemBarsAppearance = FlexibleUtils.getTaskTopOpaqueSystemBarsAppearance(runningTaskInfo);
        if (taskTopOpaqueSystemBarsAppearance < 0) {
            ActivityManager.TaskDescription taskDescription = runningTaskInfo.taskDescription;
            taskTopOpaqueSystemBarsAppearance = taskDescription != null ? taskDescription.getTopOpaqueSystemBarsAppearance() : 0;
        }
        return (taskTopOpaqueSystemBarsAppearance & 8) == 0;
    }

    private void showEnterAnimIfNeed() {
        if (sWindowDecorShowCnt < 0) {
            sWindowDecorShowCnt = PreferenceManager.getDefaultSharedPreferences(this.mContext).getInt(PREFERENCE_WINDOW_DECOR_SHOW_CNT, 0);
        }
        int i = sWindowDecorShowCnt;
        if (i < 3) {
            startHandleViewAnimator(new HandleViewEnterAnimator(this.mCaptionHandle, com.android.wm.shell.R.drawable.fullscreen_caption_handle_animator_enter, new Animatable2.AnimationCallback() { // from class: com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder.2
                @Override // android.graphics.drawable.Animatable2.AnimationCallback
                public void onAnimationEnd(Drawable drawable) {
                    FullscreenCaptionHandleViewHolder.this.clearRunningHandleViewAnimator();
                }

                @Override // android.graphics.drawable.Animatable2.AnimationCallback
                public void onAnimationStart(Drawable drawable) {
                    if (FullscreenCaptionHandleViewHolder.this.mRootView.getVisibility() == 0) {
                        FullscreenCaptionHandleViewHolder.sWindowDecorShowCnt++;
                        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(FullscreenCaptionHandleViewHolder.this.mContext).edit();
                        editorEdit.putInt(FullscreenCaptionHandleViewHolder.PREFERENCE_WINDOW_DECOR_SHOW_CNT, FullscreenCaptionHandleViewHolder.sWindowDecorShowCnt);
                        editorEdit.apply();
                    }
                }
            }));
        } else if (i == 3) {
            sWindowDecorShowCnt = i + 1;
        }
    }

    @ShellMainThread
    private void showSplitHintAnim(boolean z) {
        if (this.mRootView.getVisibility() != 0) {
            return;
        }
        Animatable2.AnimationCallback animationCallback = new Animatable2.AnimationCallback() { // from class: com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder.1
            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public void onAnimationEnd(Drawable drawable) {
                FullscreenCaptionHandleViewHolder.this.clearRunningHandleViewAnimator();
            }
        };
        FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1 fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1 = new FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1(0);
        fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ImageButton imageButton = this.mCaptionHandle;
        int i = com.android.wm.shell.R.drawable.fullscreen_caption_handle_split_strong_hint_enter;
        int i2 = com.android.wm.shell.R.drawable.fullscreen_caption_handle_split_strong_hint_exit;
        int i3 = com.android.wm.shell.R.drawable.fullscreen_caption_handle_split_strong_hint_icon_enter;
        int i4 = com.android.wm.shell.R.drawable.fullscreen_caption_handle_split_strong_hint_icon_exit;
        FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda2 fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda2 = new FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda2();
        fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        startHandleViewAnimator(new SplitStrongHintAnimator(imageButton, i, i2, i3, i4, fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda2, z, animationCallback, fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1));
    }

    private boolean startHandleViewAnimator(HandleViewAnimator handleViewAnimator) {
        int i = 0;
        if (this.mRunningHandleViewAnimator != null) {
            return false;
        }
        this.mRunningHandleViewAnimator = handleViewAnimator;
        ImageButton imageButton = this.mCaptionHandle;
        Objects.requireNonNull(handleViewAnimator);
        FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0 fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0 = new FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0(i);
        fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0.f$0 = handleViewAnimator;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(imageButton, fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0);
        this.mCaptionHandle.postInvalidate();
        return true;
    }

    private void startRotateAnimForIvy() {
        FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = this.mDecoration;
        if (fullscreenTaskWindowDecoration == null || !fullscreenTaskWindowDecoration.isFullscreenTaskRotationChange() || this.mCaptionHandle == null) {
            return;
        }
        AnimatorSet animatorSet = this.mRunningRotationAnimator;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.mRunningRotationAnimator.cancel();
        }
        this.mCaptionHandle.setAlpha(0.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mCaptionHandle, (Property<ImageButton, Float>) View.ALPHA, 0.0f, 1.0f);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.mRunningRotationAnimator = animatorSet2;
        animatorSet2.play(objectAnimatorOfFloat);
        this.mRunningRotationAnimator.setDuration(ROTATE_ANIM_RESPONSE_MS);
        this.mRunningRotationAnimator.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
        this.mRunningRotationAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                FullscreenCaptionHandleViewHolder.this.clearRunningEnterAnimator();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                FullscreenCaptionHandleViewHolder.this.clearRunningEnterAnimator();
                FullscreenCaptionHandleViewHolder.this.mDecoration.setIsFullscreenTaskRotationChange(false);
                FullscreenCaptionHandleViewHolder.this.mCaptionHandle.setImageResource(com.android.wm.shell.R.drawable.fullscreen_caption_handle_drawable_selector);
            }
        });
        ImageButton imageButton = this.mCaptionHandle;
        FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1 fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1 = new FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1(2);
        fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(imageButton, fullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda1);
        this.mCaptionHandle.postInvalidate();
    }

    @ShellMainThread
    private void toggleSplitHintAnimIfNeed(ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2, Point point, int i, int i2) {
        if (FlexibleUtils.getTopRunningActivityHash(runningTaskInfo) == FlexibleUtils.getTopRunningActivityHash(runningTaskInfo2)) {
            InnerSplitTips innerSplitTips = this.mInnerSplitTips;
            int i3 = point.x;
            int i4 = point.y;
            innerSplitTips.updateTipsIfNeed(i3, i4, i + i3, i2 + i4);
            return;
        }
        boolean zIsTopSupportAppInnerSplit = FlexibleUtils.isTopSupportAppInnerSplit(runningTaskInfo2);
        boolean zShowTipsIfNeed = false;
        if (!zIsTopSupportAppInnerSplit) {
            endSplitHintAnim();
            this.mInnerSplitTips.hideTips(false);
            return;
        }
        if (this.mRootView.getVisibility() == 0) {
            InnerSplitTips innerSplitTips2 = this.mInnerSplitTips;
            int i5 = point.x;
            int i6 = point.y;
            zShowTipsIfNeed = innerSplitTips2.showTipsIfNeed(i5, i6, i + i5, i2 + i6);
        }
        showSplitHintAnim(!zShowTipsIfNeed);
    }

    private void updateControlBarBgForHover(boolean z) {
        if (this.mCaptionHandleBg == null) {
            return;
        }
        AnimatorSet animatorSet = this.mCaptionHandleBgAnimatorForTouch;
        if (animatorSet != null && animatorSet.isRunning()) {
            if (DEBUG.booleanValue()) {
                Slog.d(TAG, "updateControlBarBgForHover need return");
                return;
            }
            return;
        }
        AnimatorSet animatorSet2 = this.mCaptionHandleBgAnimatorForHover;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            this.mCaptionHandleBgAnimatorForHover.cancel();
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.mCaptionHandleBgAnimatorForHover = animatorSet3;
        updateControlBarBgWithAnim(z, animatorSet3);
    }

    private void updateControlBarBgForTouch(boolean z) {
        if (this.mCaptionHandleBg == null) {
            return;
        }
        AnimatorSet animatorSet = this.mCaptionHandleBgAnimatorForHover;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.mCaptionHandleBgAnimatorForHover.cancel();
            if (DEBUG.booleanValue()) {
                Slog.d(TAG, "updateControlBarBgForTouch cancel mCaptionHandleBgAnimatorForHover");
            }
        }
        AnimatorSet animatorSet2 = this.mCaptionHandleBgAnimatorForTouch;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            this.mCaptionHandleBgAnimatorForTouch.cancel();
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.mCaptionHandleBgAnimatorForTouch = animatorSet3;
        updateControlBarBgWithAnim(z, animatorSet3);
    }

    private void updateControlBarBgWithAnim(boolean z, AnimatorSet animatorSet) {
        ImageView imageView = this.mCaptionHandleBg;
        if (imageView == null) {
            return;
        }
        if (imageView.getAlpha() == 0.0f && z) {
            return;
        }
        float f = shouldUseLightCaptionColors(this.mTaskInfo) ? 0.2f : 0.1f;
        ImageView imageView2 = this.mCaptionHandleBg;
        Property property = View.ALPHA;
        float f2 = z ? f : 0.0f;
        if (z) {
            f = 0.0f;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, f2, f), ObjectAnimator.ofFloat(this.mCaptionHandleBg, (Property<ImageView, Float>) View.SCALE_X, z ? 1.0f : 0.625f, z ? 0.625f : 1.0f));
        animatorSet.setDuration(217L);
        animatorSet.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
        animatorSet.start();
    }

    private void updateStatusBarInputLayer(Point point) {
        StatusBarInputLayer statusBarInputLayer = this.mStatusBarInputLayer;
        if (statusBarInputLayer != null) {
            statusBarInputLayer.setPosition(point.x, point.y);
        }
    }

    private void updateViewTintList(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mCaptionHandle.setImageTintList(getCaptionHandleBarColor(runningTaskInfo));
        this.mCaptionHandleBg.setImageTintList(getCaptionHandleBgColor(runningTaskInfo));
        if (FullscreenTaskIndicatorManager.isPanoramaWorkBranchEnable()) {
            this.mIndicatorView.setImageTintList(getFullScreenIndicatorColor(runningTaskInfo));
            this.mIndicatorView.invalidate();
        }
        HandleViewAnimator handleViewAnimator = this.mRunningHandleViewAnimator;
        if (handleViewAnimator != null) {
            handleViewAnimator.updateDrawableTintList();
        }
    }

    public void bindData(ActivityManager.RunningTaskInfo runningTaskInfo, Point point, int i, int i2, boolean z, boolean z2, boolean z3) {
        if (FullscreenTaskWindowDecorController.IS_IVY_PAD) {
            startRotateAnimForIvy();
        }
        updateViewTintList(runningTaskInfo);
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mTaskInfo;
        this.mTaskInfo = runningTaskInfo;
        if (z) {
            if (hasStatusBarInputLayer()) {
                updateStatusBarInputLayer(point);
            } else {
                createStatusBarInputLayer(point, i, i2, runningTaskInfo.displayId);
            }
        } else if (hasStatusBarInputLayer()) {
            disposeStatusBarInputLayer();
        }
        FullScreenCornerGuideTipManager.getsInstance().showGuideIfNeeded(this.mRootView, this.mDecoration, this.mIndicatorView, runningTaskInfo2, this.mTaskInfo, this.mTaskIndicatorManager.isSupportFlexibleTask());
        updateFullscreenTaskIndicatorVisibility(z2, z3);
        toggleSplitHintAnimIfNeed(runningTaskInfo2, this.mTaskInfo, point, i, i2);
    }

    public void disposeStatusBarInputLayer() {
        StatusBarInputLayer statusBarInputLayer = this.mStatusBarInputLayer;
        if (statusBarInputLayer != null) {
            statusBarInputLayer.releaseView();
            this.mStatusBarInputLayer = null;
        }
        this.mInnerSplitTips.hideTips(false);
    }

    public IBinder getInputToken() {
        StatusBarInputLayer statusBarInputLayer = this.mStatusBarInputLayer;
        return statusBarInputLayer != null ? statusBarInputLayer.getView().getViewRootImpl().getInputToken() : this.mCaptionHandle.getViewRootImpl().getInputToken();
    }

    public void onHandleMenuClosed() {
    }

    public void onHandleMenuOpened() {
        endSplitHintAnim();
        this.mInnerSplitTips.hideTips(true);
    }

    public void onRecentAnimationStart() {
        Slog.d("FullScreenCornerGuideTipManager", "onRecentAnimationStart");
        endSplitHintAnim();
        this.mInnerSplitTips.hideTips(true);
    }

    public void onTaskDescriptionChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        updateViewTintList(runningTaskInfo);
    }

    public void setHandleViewBottomPadding(int i) {
        ViewGroup viewGroup = this.mCaptionHandleContainer;
        viewGroup.setPadding(viewGroup.getPaddingLeft(), this.mCaptionHandleContainer.getPaddingTop(), this.mCaptionHandleContainer.getPaddingRight(), i);
    }

    public void updateFullscreenTaskIndicatorVisibility(boolean z, boolean z2) {
        if (!FullscreenTaskIndicatorManager.isPanoramaWorkBranchEnable() || this.mIsExternalDisplay) {
            return;
        }
        FullscreenTaskImageView fullscreenTaskImageView = this.mIndicatorView;
        if (!z) {
            fullscreenTaskImageView.setAlpha(0.0f);
            this.mIndicatorView.setAlphaByAnimation(0.0f);
            this.mIndicatorView.setVisibility(8);
            return;
        }
        fullscreenTaskImageView.setVisibility(0);
        if (!this.mTaskIndicatorManager.isSupportFlexibleTask() || z2 || FullScreenCornerGuideTipManager.getsInstance().isCoePlaying()) {
            this.mIndicatorView.setAlpha(1.0f);
            this.mIndicatorView.setAlphaByAnimation(0.0f);
        } else {
            this.mIndicatorView.setAlpha(1.0f);
            this.mIndicatorView.setAlphaByAnimation(1.0f);
        }
    }
}
