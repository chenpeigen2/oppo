package com.oplus.flexibletask.tips;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.android.wm.shell.R;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.flexibletask.baseview.BaseViewManager;
import com.oplus.flexibletask.common.FlexibleTaskPositionInfo;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexibletask.utils.LogUtils;
import com.oplus.zoom.common.ZoomDisplayController;
import com.oplus.zoom.common.ZoomUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class TipsManager extends BaseViewManager<TipsContainerView> {
    public static final String AUTO_SHOW_BOTTOM_HANDLE_TIP = "bottom_handle_tip";
    public static final String AUTO_SHOW_DOUBLE_TAP_SWITCH_APP_TIP = "double_tap_switch_app_tip";
    public static final String AUTO_SHOW_DRAG_TO_FLOAT_TIP = "drag_to_float_tip";
    public static final String AUTO_SHOW_FLEXIBLE_LING_GUANG_TIP = "flexible_task_lingguang_tip";
    public static final String AUTO_SHOW_FLING_TO_FLOAT_TIP = "fling_to_float_tip";
    public static final String AUTO_SHOW_MINI_GESTURE_CLOSE_TIP = "mini_gesture_close_tip";
    public static final String AUTO_SHOW_MINI_TIP = "mini_tip";
    public static final int DELAY_AUTO_HIDE_TIME = 5000;
    public static final int DELAY_SING_TAP_HIDE_TIME = 2000;
    public static final int DONT_HIDE = -1;
    public static final int FLAG_ANIMATE_DEFAULT = -1;
    public static final int FLAG_ANIMATE_DRAG = 10;
    public static final int FLAG_ANIMATE_FLEXIBLE_LONG_CLICK = 12;
    public static final int FLAG_ANIMATE_POINT = 11;
    private static final int HIDE_TIPS = 1;
    private static final int HIGHLIGHT_WIDTH = 24;
    public static final int NO_DELAY_TIME = 0;
    public static final int POSITION_CORRECTION_VALUE_200 = 200;
    public static final int POSITION_CORRECTION_VALUE_30 = 30;
    public static final int POSITION_CORRECTION_VALUE_40 = 40;
    public static final int POSITION_CORRECTION_VALUE_50 = 50;
    public static final int POSITION_CORRECTION_VALUE_70 = 70;
    private static final int ROTATION_OF_CLOSE = 180;
    private static final String TAG = "TipsManager";
    private static final int TEXT_MAX_LINES = 2;
    public static final int TIPS_SHOW_TIMES_1 = 1;
    public static final int TIPS_SHOW_TIMES_2 = 2;
    public static final int TIPS_SHOW_TIMES_3 = 3;
    public static final int TIP_BOTTOM_HANDLE = 103;
    public static final int TIP_BOTTOM_LING_GUANG_HANDLE = 105;
    public static final int TIP_DOUBLE_TAP_SWITCH_APP = 106;
    public static final int TIP_DRAG_TO_FLOAT = 104;
    public static final int TIP_FLING_TO_FLOAT = 102;
    public static final int TIP_MINI_ZOOM = 100;
    public static final int TIP_MINI_ZOOM_GESTURE_CLOSE = 101;
    private static final float WIDTH_HEIGHT_HALF = 2.0f;
    private int mAnimateFlag;
    private Context mContext;
    private float mDensity;
    private PopupWindow.OnDismissListener mDismissListener;
    private boolean mHasHided;
    private boolean mIsFlip;
    private boolean mIsFoldScreen;
    private boolean mIsShowDirection;
    private boolean mIsTabletScreen;
    private TipsHideListener mListener;
    private Executor mMainExecutor;
    private float mPositionX;
    private float mPositionY;
    private String mText;
    private COUIToolTips mTips;
    private TipsContainerView mTipsContainerView;
    private int mTipsDerection;
    private FlexibleTaskPositionInfo mZoomWindowInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface TipsHideListener {
        void onTipsHide(FlexibleTaskPositionInfo flexibleTaskPositionInfo);
    }

    public TipsManager(Context context) {
        super(context);
        this.mIsShowDirection = true;
        this.mAnimateFlag = -1;
        this.mHasHided = false;
        this.mMainExecutor = null;
        TipsManager$$ExternalSyntheticLambda2 tipsManager$$ExternalSyntheticLambda2 = new TipsManager$$ExternalSyntheticLambda2();
        tipsManager$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDismissListener = tipsManager$$ExternalSyntheticLambda2;
        this.mContext = context;
        this.mMainExecutor = context.getMainExecutor();
        this.mIsTabletScreen = ZoomUtil.isTabletDevice();
        this.mIsFoldScreen = ZoomUtil.isFoldDevice();
        this.mIsFlip = ZoomUtil.isFlipDevice();
        this.mDensity = this.mContext.getResources().getDisplayMetrics().density;
    }

    private void addTipsContainerView() {
        if (!initTargetView()) {
            LogUtils.d(TAG, "Failed to showTipsContainerView(): initTargetView failed");
        } else {
            LogUtils.d(TAG, "TipsContainerView addView");
            addView();
        }
    }

    private void computeBottomHandleTipPosition(Rect rect, boolean z) {
        this.mText = this.mContext.getString(R.string.flexible_task_bottom_operation_tip);
        this.mTipsDerection = 128;
        setPosition((rect.width() / 2.0f) + rect.left, rect.bottom);
    }

    private void computeDoubleTapSwitchAppTipPosition(Rect rect, boolean z) {
        this.mText = this.mContext.getString(R.string.double_tap_to_switch_apps);
        this.mTipsDerection = 128;
        setPosition(rect.right - (rect.width() / 2.0f), rect.bottom);
    }

    private void computeDragToFloatTipPosition(EffectiveAnimationView effectiveAnimationView, Rect rect, boolean z) {
        this.mText = this.mContext.getString(R.string.flexible_task_drag_to_float_tip);
        this.mTipsDerection = 32;
        setPosition(ZoomDisplayController.getInstance().getScreenWidth() - FlexibleUtils.dip2px(this.mContext, 24.0f), rect.top);
        effectiveAnimationView.setAnimation(R.raw.float_highlight_area_animation);
        effectiveAnimationView.setRotation(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(effectiveAnimationView.getLayoutParams());
        layoutParams.width = FlexibleUtils.dip2px(this.mContext, 24.0f);
        layoutParams.height = ZoomDisplayController.getInstance().getScreenHeight();
        effectiveAnimationView.setLayoutParams(layoutParams);
        effectiveAnimationView.setX(ZoomDisplayController.getInstance().getScreenWidth() - effectiveAnimationView.getLayoutParams().width);
        effectiveAnimationView.setY(0.0f);
        this.mAnimateFlag = 10;
    }

    private void computeFlingToFloatTipPosition(EffectiveAnimationView effectiveAnimationView, Rect rect, boolean z) {
        this.mText = this.mContext.getString(R.string.flexible_task_fling_to_float_tip);
        this.mTipsDerection = 128;
        setPosition((rect.width() / 2.0f) + rect.left, rect.bottom);
        effectiveAnimationView.setAnimation(R.raw.animation_slide);
        effectiveAnimationView.setRotation(270.0f);
        effectiveAnimationView.setX((rect.right - (rect.width() / 2.0f)) - 50.0f);
        effectiveAnimationView.setY((rect.bottom - effectiveAnimationView.getLayoutParams().width) - 70);
        this.mAnimateFlag = -1;
    }

    private void computeMiniGestureCloseTipPosition(Rect rect, boolean z) {
        this.mText = this.mContext.getString(R.string.flexible_task_mini_up_close_tip);
        this.mTipsDerection = 128;
        setPosition(rect.right - (rect.width() / 2.0f), rect.bottom);
    }

    private void computeMiniTipPosition(Rect rect) {
        this.mText = this.mContext.getString(R.string.flexible_task_click_expand_tip);
        if (ZoomUtil.isRTL()) {
            if ((rect.width() / 2.0f) + rect.left > ZoomDisplayController.getInstance().getScreenWidth() / 2.0f) {
                this.mTipsDerection = 64;
                setPosition(rect.left, (rect.height() / 2.0f) + rect.top);
                return;
            } else {
                this.mTipsDerection = 32;
                setPosition(rect.right, (rect.height() / 2.0f) + rect.top);
                return;
            }
        }
        if ((rect.width() / 2.0f) + rect.left > ZoomDisplayController.getInstance().getScreenWidth() / 2.0f) {
            this.mTipsDerection = 32;
            setPosition(rect.left, (rect.height() / 2.0f) + rect.top);
        } else {
            this.mTipsDerection = 64;
            setPosition(rect.right, (rect.height() / 2.0f) + rect.top);
        }
    }

    private void computePositionForLand(Rect rect, int i) {
        EffectiveAnimationView dragAnimationViewRight = ((TipsContainerView) this.mTarget).getDragAnimationViewRight();
        switch (i) {
            case 100:
                computeMiniTipPosition(rect);
                break;
            case 101:
                computeMiniGestureCloseTipPosition(rect, true);
                break;
            case 102:
                computeFlingToFloatTipPosition(dragAnimationViewRight, rect, true);
                break;
            case 103:
                computeBottomHandleTipPosition(rect, true);
                break;
            case 104:
                computeDragToFloatTipPosition(dragAnimationViewRight, rect, true);
                break;
            case 106:
                computeDoubleTapSwitchAppTipPosition(rect, true);
                break;
        }
    }

    private void computePositionForPort(Rect rect, int i) {
        EffectiveAnimationView dragAnimationViewRight = ((TipsContainerView) this.mTarget).getDragAnimationViewRight();
        this.mIsShowDirection = true;
        switch (i) {
            case 100:
                computeMiniTipPosition(rect);
                break;
            case 101:
                computeMiniGestureCloseTipPosition(rect, false);
                break;
            case 102:
                computeFlingToFloatTipPosition(dragAnimationViewRight, rect, false);
                break;
            case 103:
                computeBottomHandleTipPosition(rect, false);
                break;
            case 104:
                computeDragToFloatTipPosition(dragAnimationViewRight, rect, false);
                break;
            case 106:
                computeDoubleTapSwitchAppTipPosition(rect, false);
                break;
        }
    }

    private void deleteTipsContainerView() {
        LogUtils.d(TAG, "TipsContainerView removeView");
        T t = this.mTarget;
        if (t != 0 && ((TipsContainerView) t).getTipsView() != null && ((TipsContainerView) this.mTarget).getTipsView().isAttachedToWindow()) {
            ((TipsContainerView) this.mTarget).getTipsView().removeAllViews();
            this.mHasHided = true;
        }
        if (this.mState == 2) {
            removeView(false);
        }
    }

    public static String getTipsFlagName(int i) {
        switch (i) {
            case 100:
                return "mini_tip";
            case 101:
                return "mini_gesture_close_tip";
            case 102:
                return AUTO_SHOW_FLING_TO_FLOAT_TIP;
            case 103:
                return AUTO_SHOW_BOTTOM_HANDLE_TIP;
            case 104:
                return AUTO_SHOW_DRAG_TO_FLOAT_TIP;
            case 105:
                return AUTO_SHOW_FLEXIBLE_LING_GUANG_TIP;
            case 106:
                return AUTO_SHOW_DOUBLE_TAP_SWITCH_APP_TIP;
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideTips$2() {
        try {
            if (this.mTarget != 0) {
                LogUtils.d(TAG, "hideTips final dismiss");
                this.mTips.dismiss();
                deleteTipsContainerView();
            }
        } catch (Exception e) {
            LogUtils.e(TAG, "hideTips error");
            e.printStackTrace();
            deleteTipsContainerView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showTips$1(FlexibleTaskPositionInfo flexibleTaskPositionInfo, int i) {
        try {
            this.mZoomWindowInfo = flexibleTaskPositionInfo;
            if (this.mTarget != 0) {
                LogUtils.d(TAG, "showTips, mTarget != null, removeView");
                if (this.mTips.isShowing()) {
                    return;
                }
                removeView(false);
                return;
            }
            int rotation = ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay().getRotation();
            LogUtils.d(TAG, "showTips,  rotation:" + rotation + " flag: " + i);
            addTipsContainerView();
            computePosition(flexibleTaskPositionInfo.getScaleRect(), rotation, i);
        } catch (Exception e) {
            LogUtils.e(TAG, "showTips error");
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTipsImpl() {
        TextView textView;
        this.mTips.setContent(this.mText);
        if (((TipsContainerView) this.mTarget).getTipsView() != null) {
            this.mTips.showWithDirection(((TipsContainerView) this.mTarget).getTipsView(), this.mTipsDerection, this.mIsShowDirection);
            View contentView = this.mTips.getContentView();
            if (this.mAnimateFlag == 12 && contentView != null && (textView = (TextView) contentView.findViewById(R.id.contentTv)) != null) {
                textView.setMaxLines(2);
            }
            LogUtils.d(TAG, "showTipsImpl");
        }
        int i = this.mAnimateFlag;
        if (i == 0) {
            ((TipsContainerView) this.mTarget).getDragAnimationViewRight().setVisibility(4);
            return;
        }
        if (i == 10 || i == 12) {
            ((TipsContainerView) this.mTarget).getDragAnimationViewRight().setVisibility(0);
            ((TipsContainerView) this.mTarget).getDragAnimationViewRight().playAnimation();
            LogUtils.d(TAG, "playAnimation, flag: " + this.mAnimateFlag);
        }
    }

    public void computePosition(Rect rect, int i, int i2) {
        if (this.mTarget == 0) {
            LogUtils.d(TAG, "mTarget null, computePosition error");
        } else if (i == 0 || i == 2) {
            computePositionForPort(rect, i2);
        } else {
            computePositionForLand(rect, i2);
        }
    }

    @Override // com.oplus.flexibletask.baseview.BaseViewManager
    public TipsContainerView createView() {
        LogUtils.d(TAG, "TipsContainerView createView start");
        COUIToolTips cOUIToolTips = new COUIToolTips(this.mContext);
        this.mTips = cOUIToolTips;
        cOUIToolTips.setOnDismissListener(this.mDismissListener);
        TipsContainerView tipsContainerView = new TipsContainerView(this.mContext);
        this.mTipsContainerView = tipsContainerView;
        tipsContainerView.setHook(this);
        return this.mTipsContainerView;
    }

    /* renamed from: hideTips, reason: merged with bridge method [inline-methods] */
    public void lambda$new$0() {
        Executor executor = this.mMainExecutor;
        TipsManager$$ExternalSyntheticLambda1 tipsManager$$ExternalSyntheticLambda1 = new TipsManager$$ExternalSyntheticLambda1();
        tipsManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(tipsManager$$ExternalSyntheticLambda1);
    }

    public boolean isTipsShowing() {
        COUIToolTips cOUIToolTips = this.mTips;
        if (cOUIToolTips != null) {
            return cOUIToolTips.isShowing();
        }
        return false;
    }

    @Override // com.oplus.flexibletask.baseview.BaseViewManager, com.oplus.flexibletask.baseview.ViewHook
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        T t = this.mTarget;
        if (t != 0 && ((TipsContainerView) t).getView() != null && !this.mHasHided) {
            ((TipsContainerView) this.mTarget).getView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.oplus.flexibletask.tips.TipsManager.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    LogUtils.d(TipsManager.TAG, "TipsManager: onGlobalLayout");
                    TipsManager.this.showTipsImpl();
                    TipsManager.this.getView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
        }
        this.mHasHided = false;
    }

    @Override // com.oplus.flexibletask.baseview.BaseViewManager, com.oplus.flexibletask.baseview.ViewHook
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LogUtils.d(TAG, "TipsManager: onDetachedFromWindow");
        this.mAnimateFlag = -1;
        TipsHideListener tipsHideListener = this.mListener;
        if (tipsHideListener != null) {
            tipsHideListener.onTipsHide(this.mZoomWindowInfo);
        }
    }

    public void setPosition(float f, float f2) {
        this.mPositionX = f;
        this.mPositionY = f2;
        T t = this.mTarget;
        if (t != 0) {
            ((TipsContainerView) t).getTipsView().setX(this.mPositionX);
            ((TipsContainerView) this.mTarget).getTipsView().setY(this.mPositionY);
        }
    }

    public void setTipsChangeListener(TipsHideListener tipsHideListener) {
        this.mListener = tipsHideListener;
    }

    public void showTips(FlexibleTaskPositionInfo flexibleTaskPositionInfo, int i) {
        Executor executor = this.mMainExecutor;
        TipsManager$$ExternalSyntheticLambda0 tipsManager$$ExternalSyntheticLambda0 = new TipsManager$$ExternalSyntheticLambda0();
        tipsManager$$ExternalSyntheticLambda0.f$0 = this;
        tipsManager$$ExternalSyntheticLambda0.f$1 = flexibleTaskPositionInfo;
        tipsManager$$ExternalSyntheticLambda0.f$2 = i;
        VarHandle.storeStoreFence();
        executor.execute(tipsManager$$ExternalSyntheticLambda0);
    }
}
