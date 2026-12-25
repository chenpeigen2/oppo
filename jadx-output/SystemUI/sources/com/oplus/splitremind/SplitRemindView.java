package com.oplus.splitremind;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Property;
import android.util.Slog;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.internal.view.OneShotPreDrawListener;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.fullscreen.SmartMultiWindowStatisticHelper;
import com.android.wm.shell.splitscreen.tips.SplitTipsContainerView;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.coui.appcompat.slideview.COUISlideDeleteAnimation$$ExternalSyntheticOutline0;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.splitscreen.ISplitRecommendationCallback;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.splitscreen.observer.CloseSystemDialogObserver;
import com.oplus.splitscreen.observer.DisplayFoldObserver;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.util.OplusDarkModeUtil;
import com.oplus.view.ViewRootManager;
import com.oplus.zoom.common.ZoomSettingDispatcher;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class SplitRemindView implements CloseSystemDialogObserver.OnCloseSystemDialogListener {
    public static final boolean DEBUG_PANIC = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final String PREFERENCE_SPLIT_REMIND_SHOW = "split_remind_show";
    private static final String TAG = "SplitRemindView";
    public static final int TYPE_POLICY_APP_TOGGLE = 0;
    public static final int TYPE_POLICY_NEW_TASK_LAUNCH = 1;
    public static final int VIEW_CANCELING = 8;
    public static final int VIEW_CANCEL_ANIMATION = 6;
    public static final int VIEW_CLOSE_ANIMATION = 5;
    public static final int VIEW_CLOSING = 7;
    public static final int VIEW_DESTROY = 9;
    public static final int VIEW_NOT_SHOW = 0;
    public static final int VIEW_OPEN_ANIMATION = 4;
    public static final int VIEW_SHOWING = 1;
    public static final int VIEW_SHOWN = 2;
    public static final int VIEW_SHOWN_NO_ANIMATION = 3;
    private Context mContext;
    private GestureDetector mGestureDetector;
    private GestureDetector.SimpleOnGestureListener mGestureListener;
    private Handler mHandler;
    private View mInnerLayout;
    private ImageView mLeftIconView;
    private String mLeftP;
    private int mLeftUserId;
    private OnDismissCallback mOnDismissCallback;
    private int mPolicyType;
    private View mRemindLayout;
    private ImageView mRightIconView;
    private String mRightP;
    private int mRightUserId;
    private final Runnable mShowRunnable;
    private final Runnable mShowTipsRunnable;
    private ISplitRecommendationCallback mSplitRecommendationCallback;
    private SplitRemindController mSplitRemindController;
    private SplitRemindTipsManager mSplitRemindTipsManager;
    private int mStatus;
    private TextView mTextView;
    private ViewRootManager mViewManager;
    private WindowManager mWindowManager;
    private final int INT_BG_RADIUS = 32;
    private final int INT_LP_Y = 48;
    private final int INT_DELAY_TIME_DEFAULT = 5000;
    private final int INT_DELAY_TIME_FIRST = 8000;
    private final int INT_OPEN_ANIMATION_DURATION = 600;
    private final int INT_OPEN_ANIMATION_DELAY = 300;
    private final int INT_CLOSE_ANIMATION_DURATION = 600;
    private final int INT_CANCEL_ANIMATION_DURATION = 450;
    private final int INT_TIPS_DELAY_TIME = 50;
    private final int INT_TIPS_OFFSET_DP = 8;
    private final int INT_FLIP_CLOSE_ANIMATION_DURATION = 400;
    private final int INT_SLIDE_DISTANCE_THRESHOLD_IN_DX = 25;
    private final int INT_FLIP_DISMISS_DISTANCE = 360;
    private int mSplitRemindDelay = -1;
    private Drawable mbackgroundBlurDrawable = null;
    private WindowManager.LayoutParams mLp = new WindowManager.LayoutParams(0, 0, 2038, 8, -3);
    private AnimatorSet mOpenAnimSet = null;
    private AnimatorSet mCloseAnimSet = null;
    private AnimatorSet mCancelAnimSet = null;
    private AnimatorSet mFlipCloseAnimSet = null;
    private final DismissRunnable mDismissRunnable = new DismissRunnable(true, false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DismissRunnable implements Runnable {
        public boolean cancel;
        public boolean flipCancel;

        public DismissRunnable(boolean z, boolean z2) {
            this.cancel = z;
            this.flipCancel = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            SplitRemindView.this.dismissInner(this.cancel, this.flipCancel);
        }

        public void setCancel(boolean z) {
            this.cancel = z;
        }

        public void setFlipCancel(boolean z) {
            this.flipCancel = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnDismissCallback {
        void onDismiss();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SplitRemindTipsManager implements CloseSystemDialogObserver.OnCloseSystemDialogListener, ZoomSettingDispatcher.CallbackListener {
        private static final String AUTO_SHOW_SPLIT_NEW_TASK_TIP = "split_new_task_tip";
        private static final String AUTO_SHOW_SPLIT_TOGGLE_TIP = "split_toggle_tip";
        private static final String TAG = "SplitRemindTipsManager";
        private static final int TIPS_SHOW_CNT_MAX = 1;
        private static volatile SplitRemindTipsManager sDefaultTipsManager = null;
        private static int sSplitNewTaskTipsShowCnt = -1;
        private static int sSplitToggleTipsShowCnt = -1;
        private Rect mBounds;
        private final Context mContext;
        private int mCurrentUserId = ActivityManager.getCurrentUser();
        private PopupWindow.OnDismissListener mDismissListener;
        private float mOffset;
        private String mText;
        private COUIToolTips mTips;
        private SplitTipsContainerView mTipsContainerView;
        private int mTipsDirection;
        private final WindowManager mWM;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class TipDismissListener implements PopupWindow.OnDismissListener {
            private final int mType;
            private final SplitRemindView mView;

            public TipDismissListener(int i, SplitRemindView splitRemindView) {
                this.mType = i;
                this.mView = splitRemindView;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                SplitRemindView splitRemindView;
                if (SplitRemindTipsManager.this.isFirstShow(this.mType) && (splitRemindView = this.mView) != null) {
                    splitRemindView.dismissByTips();
                }
                SplitRemindTipsManager.this.tipsDismiss(this.mType);
            }
        }

        private SplitRemindTipsManager(Context context) {
            this.mContext = context;
            this.mWM = (WindowManager) context.getSystemService("window");
            ZoomSettingDispatcher.getInstance().addCallbackListener(this);
        }

        private void addTipsContainerView() {
            createView();
            LogUtil.debugD(TAG, "TipsContainerView addView");
            SplitTipsContainerView splitTipsContainerView = this.mTipsContainerView;
            if (splitTipsContainerView != null) {
                this.mWM.addView(splitTipsContainerView.getView(), this.mTipsContainerView.getWindowParams());
            }
        }

        private void computePosition(Rect rect, float f) {
            if (this.mTipsContainerView == null) {
                LogUtil.debugD(TAG, "mTipsContainerView null, computePosition error");
            }
            setPosition((rect.left + rect.right) / 2.0f, rect.bottom + f);
            this.mTipsDirection = 128;
        }

        private void createView() {
            COUIToolTips cOUIToolTips = new COUIToolTips(this.mContext);
            this.mTips = cOUIToolTips;
            cOUIToolTips.setOnDismissListener(this.mDismissListener);
            this.mTipsContainerView = new SplitTipsContainerView(this.mContext);
            LogUtil.debugD(TAG, "TipsContainerView createView start" + this.mTipsContainerView);
        }

        private void deleteTipsContainerView() {
            LogUtil.debugD(TAG, "TipsContainerView removeView");
            SplitTipsContainerView splitTipsContainerView = this.mTipsContainerView;
            if (splitTipsContainerView != null && splitTipsContainerView.getTipsView() != null && this.mTipsContainerView.getTipsView().isAttachedToWindow()) {
                this.mTipsContainerView.getTipsView().removeAllViews();
            }
            removeView();
        }

        public static SplitRemindTipsManager getInstance(Context context) {
            if (sDefaultTipsManager == null) {
                synchronized (SplitRemindTipsManager.class) {
                    try {
                        if (sDefaultTipsManager == null) {
                            sDefaultTipsManager = new SplitRemindTipsManager(context);
                        }
                    } finally {
                    }
                }
            }
            return sDefaultTipsManager;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isFirstShow(int i) {
            LogUtil.debugD(TAG, "isFirstShow " + this.mCurrentUserId);
            if (i == 0) {
                if (sSplitToggleTipsShowCnt < 0) {
                    sSplitToggleTipsShowCnt = PreferenceManager.getDefaultSharedPreferences(this.mContext).getInt(AUTO_SHOW_SPLIT_TOGGLE_TIP + this.mCurrentUserId, 0);
                }
                return sSplitToggleTipsShowCnt < 1;
            }
            if (i != 1) {
                LogUtil.debugD(TAG, "TipsContainerView isFirstShow type" + i);
                return false;
            }
            if (sSplitNewTaskTipsShowCnt < 0) {
                sSplitNewTaskTipsShowCnt = PreferenceManager.getDefaultSharedPreferences(this.mContext).getInt(AUTO_SHOW_SPLIT_NEW_TASK_TIP + this.mCurrentUserId, 0);
            }
            return sSplitNewTaskTipsShowCnt < 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$showTipsImpl$0() {
            SplitTipsContainerView splitTipsContainerView = this.mTipsContainerView;
            if (splitTipsContainerView == null || splitTipsContainerView.getTipsView() == null) {
                return;
            }
            this.mTips.showWithDirection(this.mTipsContainerView.getTipsView(), this.mTipsDirection, true);
            LogUtil.debugD(TAG, "showTipsImpl with MainExecutor");
        }

        private void removeView() {
            if (this.mTipsContainerView == null) {
                return;
            }
            LogUtil.debugD(TAG, "removeView() WM removes view : " + this.mTipsContainerView.getView());
            this.mWM.removeView(this.mTipsContainerView.getView());
            this.mTipsContainerView = null;
        }

        private void setPosition(float f, float f2) {
            SplitTipsContainerView splitTipsContainerView = this.mTipsContainerView;
            if (splitTipsContainerView != null) {
                splitTipsContainerView.getTipsView().setX(f);
                this.mTipsContainerView.getTipsView().setY(f2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void tipsDismiss(int i) {
            hideTips(i, true);
        }

        public void hideTips(int i, boolean z) {
            LogUtil.debugD(TAG, "hideTips " + this.mCurrentUserId);
            if (z) {
                if (i == 0) {
                    sSplitToggleTipsShowCnt++;
                    recordSharedPreferenceData(AUTO_SHOW_SPLIT_TOGGLE_TIP + this.mCurrentUserId, sSplitToggleTipsShowCnt);
                } else if (i != 1) {
                    LogUtil.debugD(TAG, "TipsContainerView hideTipsIfNeed type" + i);
                } else {
                    sSplitNewTaskTipsShowCnt++;
                    recordSharedPreferenceData(AUTO_SHOW_SPLIT_NEW_TASK_TIP + this.mCurrentUserId, sSplitNewTaskTipsShowCnt);
                }
            }
            try {
                if (this.mTipsContainerView != null) {
                    LogUtil.debugD(TAG, "hideTips final dismiss caller" + Log.getStackTraceString(new Throwable()));
                    if (!z) {
                        this.mTips.setOnDismissListener(null);
                    }
                    this.mTips.dismiss();
                    deleteTipsContainerView();
                }
            } catch (Exception e) {
                LogUtil.debugE(TAG, "hideTips error, e = " + e);
                deleteTipsContainerView();
            }
        }

        public void hideTipsIfNeed(int i, boolean z) {
            if (this.mTips == null || this.mTipsContainerView == null) {
                return;
            }
            hideTips(i, z);
        }

        public boolean isShowing() {
            COUIToolTips cOUIToolTips = this.mTips;
            return cOUIToolTips != null && cOUIToolTips.isShowing();
        }

        @Override // com.oplus.splitscreen.observer.CloseSystemDialogObserver.OnCloseSystemDialogListener
        public /* bridge */ /* synthetic */ void onCloseSystemDialog() {
        }

        @Override // com.oplus.zoom.common.ZoomSettingDispatcher.CallbackListener
        public void onUserSwitched(int i) {
            LogUtil.debugD(TAG, "onUserSwitched UserId" + i);
            this.mCurrentUserId = i;
            sSplitNewTaskTipsShowCnt = -1;
            sSplitToggleTipsShowCnt = -1;
        }

        public void recordSharedPreferenceData(String str, int i) {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.mContext).edit();
            editorEdit.putInt(str, i);
            editorEdit.commit();
        }

        public void showTips() {
            if (this.mTipsContainerView != null) {
                LogUtil.debugD(TAG, "showTips, mTipsContainerView != null, removeView");
                if (this.mTips.isShowing()) {
                    return;
                }
                removeView();
                return;
            }
            LogUtil.debugD(TAG, "showTips, mTipsContainerView need create");
            addTipsContainerView();
            computePosition(this.mBounds, this.mOffset);
            FrameLayout tipsView = this.mTipsContainerView.getTipsView();
            SplitRemindView$$ExternalSyntheticLambda2 splitRemindView$$ExternalSyntheticLambda2 = new SplitRemindView$$ExternalSyntheticLambda2(2);
            splitRemindView$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            OneShotPreDrawListener.add(tipsView, splitRemindView$$ExternalSyntheticLambda2);
        }

        public void showTipsIfNeed(Rect rect, int i, int i2, SplitRemindView splitRemindView) {
            this.mBounds = rect;
            this.mOffset = i;
            if (i2 == 0) {
                this.mText = this.mContext.getString(R.string.split_remind_tips_app_toggle);
            } else {
                if (i2 != 1) {
                    LogUtil.debugD(TAG, "TipsContainerView showTipsIfNeed type" + i2);
                    return;
                }
                this.mText = this.mContext.getString(R.string.split_remind_tips_new_task_launch);
            }
            if (isFirstShow(i2)) {
                this.mDismissListener = new TipDismissListener(i2, splitRemindView);
                showTips();
            }
        }

        public void showTipsImpl() {
            if (DisplayFoldObserver.getInstance().mDisplayFolded) {
                LogUtil.debugD(TAG, "showTipsImpl return if fold");
                return;
            }
            if (ReflectionHelper.FlexibleWindowManager_isInPocketStudio()) {
                LogUtil.debugD(TAG, "showTipsImpl return if in pocket studio");
                return;
            }
            if (this.mTipsContainerView == null) {
                return;
            }
            this.mTips.setContent(this.mText);
            Executor mainExecutor = this.mContext.getMainExecutor();
            SplitRemindView$$ExternalSyntheticLambda2 splitRemindView$$ExternalSyntheticLambda2 = new SplitRemindView$$ExternalSyntheticLambda2(1);
            splitRemindView$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            mainExecutor.execute(splitRemindView$$ExternalSyntheticLambda2);
        }

        public void updatePosition(Rect rect, int i) {
            if (this.mTipsContainerView == null) {
                LogUtil.debugD(TAG, "mTipsContainerView null, updatePosition error");
                return;
            }
            this.mBounds = rect;
            this.mOffset = i;
            setPosition((rect.left + rect.right) / 2.0f, rect.bottom + i);
        }
    }

    /* renamed from: -$$Nest$mdp2px, reason: not valid java name */
    public static /* bridge */ /* synthetic */ int m10119$$Nest$mdp2px(SplitRemindView splitRemindView, Context context) {
        return splitRemindView.dp2px(context, 25);
    }

    public SplitRemindView(Context context, WindowManager windowManager, SplitRemindController splitRemindController, String str, String str2, ISplitRecommendationCallback iSplitRecommendationCallback, Bundle bundle, Handler handler) {
        this.mPolicyType = -1;
        this.mLeftUserId = -1;
        this.mRightUserId = -1;
        SplitRemindView$$ExternalSyntheticLambda2 splitRemindView$$ExternalSyntheticLambda2 = new SplitRemindView$$ExternalSyntheticLambda2(0);
        splitRemindView$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mShowRunnable = splitRemindView$$ExternalSyntheticLambda2;
        this.mShowTipsRunnable = new Runnable() { // from class: com.oplus.splitremind.SplitRemindView.1
            @Override // java.lang.Runnable
            public void run() {
                SplitRemindView splitRemindView = SplitRemindView.this;
                splitRemindView.addTips(splitRemindView.mRemindLayout);
            }
        };
        this.mStatus = 0;
        this.mOnDismissCallback = null;
        this.mGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.oplus.splitremind.SplitRemindView.2
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                float f3 = x2 - x;
                float f4 = y - y2;
                boolean z = SplitRemindView.DEBUG_PANIC;
                if (z) {
                    StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("onFling startX=", x, " endX=", x2, " deltaX=");
                    VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, " startY=", y, " endY=");
                    sbM.append(y2);
                    sbM.append(" deltaY=");
                    sbM.append(f4);
                    Slog.d(SplitRemindView.TAG, sbM.toString());
                }
                double degrees = Math.toDegrees(Math.atan2(f4, f3));
                if (degrees < 0.0d) {
                    degrees += 360.0d;
                }
                Slog.d(SplitRemindView.TAG, "onFling actual angle: " + degrees);
                if (degrees < 35.0d || degrees > 145.0d) {
                    return false;
                }
                float fAbs = Math.abs(y2 - y);
                if (z) {
                    Slog.d(SplitRemindView.TAG, "onFling verticalDistance=" + fAbs);
                }
                SplitRemindView splitRemindView = SplitRemindView.this;
                if (fAbs <= SplitRemindView.m10119$$Nest$mdp2px(splitRemindView, splitRemindView.mContext)) {
                    return false;
                }
                SplitRemindView.this.dismiss(true, true);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                if (SplitRemindView.this.mStatus >= 5) {
                    Slog.d(SplitRemindView.TAG, "view is closing, don't handle this touch");
                    return true;
                }
                SplitRemindView.this.dismiss(false, false);
                return true;
            }
        };
        this.mContext = context;
        this.mWindowManager = windowManager;
        this.mSplitRemindController = splitRemindController;
        this.mSplitRecommendationCallback = iSplitRecommendationCallback;
        this.mSplitRemindTipsManager = SplitRemindTipsManager.getInstance(context);
        if (bundle != null) {
            bundle.getInt("leftTaskId", -1);
            this.mPolicyType = bundle.getInt("policyType", -1);
            this.mLeftUserId = bundle.getInt("leftUserId", -1);
            this.mRightUserId = bundle.getInt("rightUserId", -1);
        }
        this.mLeftP = str;
        this.mRightP = str2;
        this.mHandler = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTips(View view) {
        if (view == null) {
            return;
        }
        SplitRemindView$$ExternalSyntheticLambda0 splitRemindView$$ExternalSyntheticLambda0 = new SplitRemindView$$ExternalSyntheticLambda0(1);
        splitRemindView$$ExternalSyntheticLambda0.f$0 = this;
        splitRemindView$$ExternalSyntheticLambda0.f$1 = view;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(view, splitRemindView$$ExternalSyntheticLambda0);
    }

    private void callOnDismissCallbackIfNeed() {
        OnDismissCallback onDismissCallback = this.mOnDismissCallback;
        if (onDismissCallback != null) {
            onDismissCallback.onDismiss();
            this.mOnDismissCallback = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissInner(boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder("dismiss \nstatus = ");
        sb.append(this.mStatus);
        sb.append("\nHasCancelAnim = ");
        sb.append(this.mCancelAnimSet != null);
        sb.append("\nHasCloseAnim = ");
        sb.append(this.mCloseAnimSet != null);
        sb.append("\nHasOpenAnim = ");
        sb.append(this.mOpenAnimSet != null);
        Slog.d(TAG, sb.toString());
        removeTips(true);
        if (isClosing()) {
            return;
        }
        ISplitRecommendationCallback iSplitRecommendationCallback = this.mSplitRecommendationCallback;
        if (iSplitRecommendationCallback != null) {
            if (z) {
                try {
                    iSplitRecommendationCallback.onCanceled();
                    SmartMultiWindowStatisticHelper.eventTracking(this.mContext, this.mLeftP, this.mRightP, this.mPolicyType, false);
                } catch (Exception unused) {
                    Slog.d(TAG, "SplitRecommendationCallback error");
                }
            } else {
                try {
                    iSplitRecommendationCallback.onConfirmed();
                    SmartMultiWindowStatisticHelper.eventTracking(this.mContext, this.mLeftP, this.mRightP, this.mPolicyType, true);
                } catch (Exception unused2) {
                    Slog.d(TAG, "SplitRecommendationCallback error");
                }
            }
            this.mSplitRecommendationCallback = null;
        }
        AnimatorSet animatorSet = this.mOpenAnimSet;
        if (animatorSet != null) {
            animatorSet.end();
            startCancelAnimation(this.mRemindLayout);
        } else {
            int i = this.mStatus;
            if (i == 3) {
                removeSplitRemindView();
            } else if (i == 2 || i == 1) {
                View view = this.mRemindLayout;
                if (z2) {
                    startFlipCloseAnimation(view);
                } else {
                    startCloseAnimation(view);
                }
            } else {
                callOnDismissCallbackIfNeed();
                LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mStatus, TAG, new StringBuilder("dismiss view but something error. status = "));
            }
        }
        CloseSystemDialogObserver.getInstance().removeListener(this);
    }

    private int dp2px(Context context, int i) {
        return (int) ((context.getResources().getDisplayMetrics().density * i) + 0.5f);
    }

    private Drawable getAppIcon(String str, Context context) {
        try {
            return context.getPackageManager().getApplicationIcon(str);
        } catch (Exception e) {
            Slog.e(TAG, "getAppIcon Exception pkg = " + str);
            e.printStackTrace();
            return this.mContext.getResources().getDrawable(R.drawable.decor_zoom_closed_button_dark);
        } catch (OutOfMemoryError unused) {
            System.gc();
            Slog.e(TAG, "getAppIcon OutOfMemoryError pkg = " + str);
            return this.mContext.getResources().getDrawable(R.drawable.decor_zoom_closed_button_dark);
        }
    }

    private long getDelayedTime() {
        SharedPreferences defaultSharedPreferences;
        if (this.mSplitRemindDelay < 0) {
            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.mContext);
            this.mSplitRemindDelay = defaultSharedPreferences.getInt(PREFERENCE_SPLIT_REMIND_SHOW, 0);
        } else {
            defaultSharedPreferences = null;
        }
        int i = this.mSplitRemindDelay;
        if (i > 0) {
            return 5000L;
        }
        this.mSplitRemindDelay = i + 1;
        if (defaultSharedPreferences == null) {
            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.mContext);
        }
        SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
        editorEdit.putInt(PREFERENCE_SPLIT_REMIND_SHOW, this.mSplitRemindDelay);
        editorEdit.apply();
        return 8000L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addTips$0(View view) {
        if (this.mStatus >= 5) {
            if (DEBUG_PANIC) {
                Slog.d(TAG, "do not addTip, view is dismissing");
                return;
            }
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        int[] iArr = new int[2];
        view.getGlobalVisibleRect(rect2);
        view.getHitRect(rect3);
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        rect.left = (rect2.left + i) - rect3.left;
        rect.right = (i + rect2.right) - rect3.left;
        rect.top = (rect2.top + i2) - rect3.top;
        rect.bottom = (i2 + rect2.bottom) - rect3.top;
        if (DEBUG_PANIC) {
            Slog.d(TAG, "addTips rect = " + rect + "gRect = " + rect2 + "hRect = " + rect3);
        }
        this.mSplitRemindTipsManager.showTipsIfNeed(rect, dp2px(this.mContext, 8), this.mPolicyType, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateTipsPosition$1(View view) {
        Rect rect = new Rect();
        int[] iArr = new int[2];
        view.getGlobalVisibleRect(rect);
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        rect.left += i;
        rect.right += i;
        rect.top += i2;
        rect.bottom += i2;
        if (DEBUG_PANIC) {
            Slog.d(TAG, "updateTipsPosition rect = " + rect);
        }
        this.mSplitRemindTipsManager.updatePosition(rect, dp2px(this.mContext, 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSplitRemindView() {
        callOnDismissCallbackIfNeed();
        View view = this.mRemindLayout;
        if (view == null) {
            Slog.d(TAG, "View is null");
            return;
        }
        try {
            view.setVisibility(4);
            this.mWindowManager.removeView(this.mRemindLayout);
            Slog.d(TAG, "removeView status = " + this.mStatus);
            this.mStatus = 9;
            if (DEBUG_PANIC) {
                Slog.d(TAG, "status change to " + this.mStatus);
            }
            this.mRemindLayout = null;
            this.mInnerLayout = null;
            this.mLeftIconView = null;
            this.mRightIconView = null;
            this.mTextView = null;
            this.mViewManager = null;
            this.mbackgroundBlurDrawable = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void removeTips(boolean z) {
        this.mSplitRemindTipsManager.hideTipsIfNeed(this.mPolicyType, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBlurDrawable(View view, int i) throws Resources.NotFoundException {
        try {
            this.mViewManager = new ViewRootManager(view);
            OplusBlurParam oplusBlurParam = new OplusBlurParam();
            this.mbackgroundBlurDrawable = this.mViewManager.getBackgroundBlurDrawable();
            int color = this.mContext.getResources().getColor(R.color.remind_blend_blur);
            int color2 = this.mContext.getResources().getColor(R.color.remind_mixnd_blur);
            int i2 = OplusDarkModeUtil.isNightMode(view.getContext()) ? 2 : 3;
            float[] fArr = {((color >> 16) & 255) / 255.0f, ((color >> 8) & 255) / 255.0f, (color & 255) / 255.0f, ((color >> 24) & 255) / 255.0f};
            float[] fArr2 = {((color2 >> 16) & 255) / 255.0f, ((color2 >> 8) & 255) / 255.0f, (color2 & 255) / 255.0f, ((color2 >> 24) & 255) / 255.0f};
            oplusBlurParam.setBlurType(2);
            oplusBlurParam.setMaterialParams(i2, fArr, fArr2);
            this.mViewManager.setBlurParams(oplusBlurParam);
            this.mViewManager.setCornerRadius(dp2px(this.mContext, 32));
            this.mViewManager.setBlurRadius(dp2px(this.mContext, 32));
            this.mbackgroundBlurDrawable.setAlpha(i);
            if (DEBUG_PANIC) {
                Slog.d(TAG, "setBlurDrawable =>\nblend =>" + Arrays.toString(fArr) + "\n mix =>" + Arrays.toString(fArr2) + this.mbackgroundBlurDrawable.toString());
            }
            view.setBackground(this.mbackgroundBlurDrawable);
        } catch (Exception e) {
            Slog.e(TAG, "setBlurDrawable error --- " + e + "," + Log.getStackTraceString(e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showInner() {
        this.mStatus = 1;
        boolean z = DEBUG_PANIC;
        if (z) {
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mStatus, TAG, new StringBuilder("status change to "));
        }
        CloseSystemDialogObserver.getInstance().addListener(this);
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.split_remind, (ViewGroup) null);
        this.mRemindLayout = viewInflate;
        this.mInnerLayout = viewInflate.findViewById(R.id.layout_inner);
        this.mTextView = (TextView) this.mRemindLayout.findViewById(R.id.remind);
        this.mLeftIconView = (ImageView) this.mRemindLayout.findViewById(R.id.left_icon);
        this.mRightIconView = (ImageView) this.mRemindLayout.findViewById(R.id.right_icon);
        if (z) {
            Slog.d(TAG, "getAppIcon start");
        }
        int currentUser = ActivityManager.getCurrentUser();
        int i = this.mLeftUserId;
        if (i == -1) {
            i = currentUser;
        }
        int i2 = this.mRightUserId;
        if (i2 != -1) {
            currentUser = i2;
        }
        Context contextCreateContextAsUser = this.mContext.createContextAsUser(new UserHandle(i), 0);
        Context contextCreateContextAsUser2 = i == currentUser ? contextCreateContextAsUser : this.mContext.createContextAsUser(new UserHandle(currentUser), 0);
        Drawable appIcon = getAppIcon(this.mLeftP, contextCreateContextAsUser);
        Drawable appIcon2 = getAppIcon(this.mRightP, contextCreateContextAsUser2);
        if (z) {
            Slog.d(TAG, "getAppIcon end");
        }
        this.mLeftIconView.setImageDrawable(appIcon);
        this.mRightIconView.setImageDrawable(appIcon2);
        this.mRemindLayout.setOutlineProvider(new ViewOutlineProvider() { // from class: com.oplus.splitremind.SplitRemindView.3
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), 32.0f);
                if (SplitRemindView.this.mInnerLayout != null) {
                    outline.setAlpha(SplitRemindView.this.mInnerLayout.getAlpha());
                }
                view.setClipToOutline(true);
            }
        });
        ShadowUtils.setElevationToView(this.mRemindLayout, 2, 0, 0);
        this.mRemindLayout.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.oplus.splitremind.SplitRemindView.4
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) throws Resources.NotFoundException {
                if (view == null || SplitRemindView.this.mInnerLayout == null) {
                    return;
                }
                SplitRemindView.this.mInnerLayout.setAlpha(0.0f);
                SplitRemindView.this.setBlurDrawable(view, 0);
                SplitRemindView.this.startOpenAnimation(view);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
            }
        });
        this.mRemindLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.splitremind.SplitRemindView.5
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                SplitRemindView.this.updateTipsPosition(view);
            }
        });
        WindowManager.LayoutParams layoutParams = this.mLp;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.y = dp2px(this.mContext, 48);
        WindowManager.LayoutParams layoutParams2 = this.mLp;
        layoutParams2.gravity = 49;
        layoutParams2.token = new Binder();
        this.mLp.setTitle(TAG);
        WindowManager.LayoutParams layoutParams3 = this.mLp;
        layoutParams3.flags |= 16777472;
        layoutParams3.privateFlags |= 536870992;
        this.mGestureDetector = new GestureDetector(this.mContext, this.mGestureListener);
        this.mRemindLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.splitremind.SplitRemindView.6
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return SplitRemindView.this.mGestureDetector.onTouchEvent(motionEvent);
            }
        });
        try {
            this.mWindowManager.addView(this.mRemindLayout, this.mLp);
            this.mStatus = 3;
            if (z) {
                Slog.d(TAG, "status change to " + this.mStatus);
            }
            Slog.d(TAG, "addView");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void startCancelAnimation(View view) {
        if (view == null || this.mInnerLayout == null) {
            Slog.d(TAG, "startCancelAnimation view is null");
            callOnDismissCallbackIfNeed();
            return;
        }
        Slog.d(TAG, "startCancelAnimation status = " + this.mStatus);
        this.mCancelAnimSet = new AnimatorSet();
        this.mStatus = 8;
        if (DEBUG_PANIC) {
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mStatus, TAG, new StringBuilder("status change to "));
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mInnerLayout, (Property<View, Float>) View.ALPHA, 0.0f);
        COUISpringInterpolator cOUISpringInterpolator = new COUISpringInterpolator(0.6000000238418579d, 0.0d);
        objectAnimatorOfFloat.setInterpolator(cOUISpringInterpolator);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt((Object) null, "alpha", 255, 0);
        objectAnimatorOfInt.setInterpolator(cOUISpringInterpolator);
        objectAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.splitremind.SplitRemindView.13
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (SplitRemindView.this.mbackgroundBlurDrawable != null) {
                    SplitRemindView.this.mbackgroundBlurDrawable.setAlpha(((Integer) valueAnimator.getAnimatedValue("alpha")).intValue());
                }
            }
        });
        this.mCancelAnimSet.setDuration(450L);
        this.mCancelAnimSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfInt);
        this.mCancelAnimSet.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.splitremind.SplitRemindView.14
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                Slog.d(SplitRemindView.TAG, "onCancelAnimationCancel");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                Slog.d(SplitRemindView.TAG, "onCancelAnimationEnd");
                SplitRemindView.this.mCancelAnimSet = null;
                SplitRemindView.this.removeSplitRemindView();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                Slog.d(SplitRemindView.TAG, "onCancelAnimationStart");
                SplitRemindView.this.mStatus = 6;
                if (SplitRemindView.DEBUG_PANIC) {
                    Slog.d(SplitRemindView.TAG, "status change to " + SplitRemindView.this.mStatus);
                }
            }
        });
        this.mCancelAnimSet.start();
    }

    private void startCloseAnimation(View view) {
        if (view == null || this.mInnerLayout == null) {
            Slog.d(TAG, "startCloseAnimation view is null");
            callOnDismissCallbackIfNeed();
            return;
        }
        Slog.d(TAG, "startCloseAnimation status = " + this.mStatus);
        this.mCloseAnimSet = new AnimatorSet();
        this.mStatus = 7;
        if (DEBUG_PANIC) {
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mStatus, TAG, new StringBuilder("status change to "));
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f, 0.3f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.3f);
        COUISpringInterpolator cOUISpringInterpolator = new COUISpringInterpolator(0.6000000238418579d, 0.25d);
        objectAnimatorOfFloat.setInterpolator(cOUISpringInterpolator);
        objectAnimatorOfFloat2.setInterpolator(cOUISpringInterpolator);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mInnerLayout, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        COUISpringInterpolator cOUISpringInterpolator2 = new COUISpringInterpolator(0.4000000059604645d, 0.0d);
        objectAnimatorOfFloat3.setInterpolator(cOUISpringInterpolator2);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt((Object) null, "alpha", 255, 0);
        objectAnimatorOfInt.setInterpolator(cOUISpringInterpolator2);
        objectAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.splitremind.SplitRemindView.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (SplitRemindView.this.mbackgroundBlurDrawable != null) {
                    SplitRemindView.this.mbackgroundBlurDrawable.setAlpha(((Integer) valueAnimator.getAnimatedValue("alpha")).intValue());
                }
            }
        });
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat((Object) null, "blur", 0.0f, 50.0f);
        objectAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.splitremind.SplitRemindView.11
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (SplitRemindView.this.mInnerLayout != null) {
                    SplitRemindView.this.mInnerLayout.setRenderEffect(RenderEffect.createBlurEffect(((Float) valueAnimator.getAnimatedValue("blur")).floatValue(), ((Float) valueAnimator.getAnimatedValue("blur")).floatValue(), Shader.TileMode.REPEAT));
                }
            }
        });
        objectAnimatorOfFloat4.setInterpolator(cOUISpringInterpolator2);
        this.mCloseAnimSet.setDuration(600L);
        this.mCloseAnimSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfInt, objectAnimatorOfFloat4);
        this.mCloseAnimSet.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.splitremind.SplitRemindView.12
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                Slog.d(SplitRemindView.TAG, "onCloseAnimationCancel");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                Slog.d(SplitRemindView.TAG, "onCloseAnimationEnd");
                SplitRemindView.this.mCloseAnimSet = null;
                SplitRemindView.this.removeSplitRemindView();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                Slog.d(SplitRemindView.TAG, "onCloseAnimationStart");
                SplitRemindView.this.mStatus = 5;
                if (SplitRemindView.DEBUG_PANIC) {
                    Slog.d(SplitRemindView.TAG, "status change to " + SplitRemindView.this.mStatus);
                }
            }
        });
        this.mCloseAnimSet.start();
    }

    private void startFlipCloseAnimation(View view) {
        if (view == null || this.mInnerLayout == null) {
            Slog.d(TAG, "startFlipCloseAnimation view is null");
            callOnDismissCallbackIfNeed();
            return;
        }
        Slog.d(TAG, "startFlipCloseAnimation status = " + this.mStatus);
        this.mFlipCloseAnimSet = new AnimatorSet();
        this.mStatus = 7;
        if (DEBUG_PANIC) {
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mStatus, TAG, new StringBuilder("status change to "));
        }
        float y = view.getY();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.Y, y, y - 360.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat);
        this.mFlipCloseAnimSet.setDuration(400L);
        this.mFlipCloseAnimSet.playTogether(objectAnimatorOfFloat);
        this.mFlipCloseAnimSet.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.splitremind.SplitRemindView.15
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                Slog.d(SplitRemindView.TAG, "onFlipCloseAnimationCancel");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                Slog.d(SplitRemindView.TAG, "onFlipCloseAnimationEnd");
                SplitRemindView.this.mFlipCloseAnimSet = null;
                SplitRemindView.this.removeSplitRemindView();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                Slog.d(SplitRemindView.TAG, "onFlipCloseAnimationStart");
                SplitRemindView.this.mStatus = 5;
                if (SplitRemindView.DEBUG_PANIC) {
                    Slog.d(SplitRemindView.TAG, "status change to " + SplitRemindView.this.mStatus);
                }
            }
        });
        this.mFlipCloseAnimSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startOpenAnimation(View view) {
        if (view == null || this.mInnerLayout == null) {
            Slog.d(TAG, "startOpenAnimation view is null");
            return;
        }
        int i = this.mStatus;
        if (i != 3) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "startOpenAnimation but status = ", TAG);
            return;
        }
        Slog.d(TAG, "startOpenAnimation status = " + i);
        this.mOpenAnimSet = new AnimatorSet();
        this.mStatus = 4;
        if (DEBUG_PANIC) {
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mStatus, TAG, new StringBuilder("status change to "));
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 0.3f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.3f, 1.0f);
        COUISpringInterpolator cOUISpringInterpolator = new COUISpringInterpolator(0.6000000238418579d, 0.25d);
        objectAnimatorOfFloat.setInterpolator(cOUISpringInterpolator);
        objectAnimatorOfFloat2.setInterpolator(cOUISpringInterpolator);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mInnerLayout, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        COUISpringInterpolator cOUISpringInterpolator2 = new COUISpringInterpolator(0.4000000059604645d, 0.0d);
        objectAnimatorOfFloat3.setInterpolator(cOUISpringInterpolator2);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt((Object) null, "alpha", 0, 255);
        objectAnimatorOfInt.setInterpolator(cOUISpringInterpolator2);
        objectAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.splitremind.SplitRemindView.7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (SplitRemindView.this.mbackgroundBlurDrawable != null) {
                    SplitRemindView.this.mbackgroundBlurDrawable.setAlpha(((Integer) valueAnimator.getAnimatedValue("alpha")).intValue());
                }
            }
        });
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat((Object) null, "blur", 50.0f, 0.0f);
        objectAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.splitremind.SplitRemindView.8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (SplitRemindView.this.mInnerLayout != null) {
                    SplitRemindView.this.mInnerLayout.setRenderEffect(RenderEffect.createBlurEffect(((Float) valueAnimator.getAnimatedValue("blur")).floatValue(), ((Float) valueAnimator.getAnimatedValue("blur")).floatValue(), Shader.TileMode.REPEAT));
                }
            }
        });
        objectAnimatorOfFloat4.setInterpolator(cOUISpringInterpolator2);
        this.mOpenAnimSet.setDuration(600L);
        this.mOpenAnimSet.setStartDelay(300L);
        this.mOpenAnimSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfInt, objectAnimatorOfFloat4);
        this.mOpenAnimSet.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.splitremind.SplitRemindView.9
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                Slog.d(SplitRemindView.TAG, "onOpenAnimationCancel");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                Slog.d(SplitRemindView.TAG, "onOpenAnimationEnd");
                SplitRemindView.this.mOpenAnimSet = null;
                SplitRemindView.this.mStatus = 2;
                if (SplitRemindView.DEBUG_PANIC) {
                    Slog.d(SplitRemindView.TAG, "status change to " + SplitRemindView.this.mStatus);
                }
                if (SplitRemindView.this.mInnerLayout != null) {
                    SplitRemindView.this.mInnerLayout.setRenderEffect(null);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                Slog.d(SplitRemindView.TAG, "onOpenAnimationStart");
                if (SplitRemindView.this.mSplitRemindTipsManager.isFirstShow(SplitRemindView.this.mPolicyType)) {
                    SplitRemindView.this.mHandler.removeCallbacks(SplitRemindView.this.mShowTipsRunnable);
                    SplitRemindView.this.mHandler.postDelayed(SplitRemindView.this.mShowTipsRunnable, 50L);
                }
            }
        });
        this.mOpenAnimSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTipsPosition(View view) {
        if (view == null || !this.mSplitRemindTipsManager.isShowing()) {
            return;
        }
        SplitRemindView$$ExternalSyntheticLambda0 splitRemindView$$ExternalSyntheticLambda0 = new SplitRemindView$$ExternalSyntheticLambda0(0);
        splitRemindView$$ExternalSyntheticLambda0.f$0 = this;
        splitRemindView$$ExternalSyntheticLambda0.f$1 = view;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(view, splitRemindView$$ExternalSyntheticLambda0);
    }

    public void dismiss(boolean z, boolean z2) {
        this.mHandler.removeCallbacks(this.mShowRunnable);
        this.mHandler.removeCallbacks(this.mDismissRunnable);
        this.mHandler.removeCallbacks(this.mShowTipsRunnable);
        this.mDismissRunnable.setCancel(z);
        this.mDismissRunnable.setFlipCancel(z2);
        this.mHandler.post(this.mDismissRunnable);
    }

    public void dismissByTips() {
        this.mHandler.removeCallbacks(this.mShowRunnable);
        this.mHandler.removeCallbacks(this.mDismissRunnable);
        this.mHandler.removeCallbacks(this.mShowTipsRunnable);
        this.mDismissRunnable.setCancel(true);
        this.mHandler.postDelayed(this.mDismissRunnable, 5000L);
    }

    public int getStatus() {
        return this.mStatus;
    }

    public boolean isClosing() {
        int i = this.mStatus;
        return i == 5 || i == 6 || i == 7;
    }

    public boolean isShowing() {
        int i = this.mStatus;
        return i == 1 || i == 3 || i == 4 || i == 2;
    }

    public boolean isShown() {
        int i = this.mStatus;
        return i == 3 || i == 4 || i == 2;
    }

    @Override // com.oplus.splitscreen.observer.CloseSystemDialogObserver.OnCloseSystemDialogListener
    public void onCloseSystemDialog() {
        Slog.d(TAG, "onCloseSystemDialog");
    }

    public void setOnDismissCallback(OnDismissCallback onDismissCallback) {
        this.mOnDismissCallback = onDismissCallback;
    }

    public void show() {
        this.mHandler.removeCallbacks(this.mShowRunnable);
        this.mHandler.removeCallbacks(this.mDismissRunnable);
        if (this.mStatus > 0) {
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mStatus, TAG, new StringBuilder("View has Shown in status = "));
            return;
        }
        this.mHandler.post(this.mShowRunnable);
        if (this.mSplitRemindTipsManager.isFirstShow(this.mPolicyType)) {
            return;
        }
        this.mDismissRunnable.setCancel(true);
        this.mDismissRunnable.setFlipCancel(false);
        this.mHandler.postDelayed(this.mDismissRunnable, 5000L);
    }
}
