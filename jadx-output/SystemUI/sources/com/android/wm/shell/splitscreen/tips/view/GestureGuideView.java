package com.android.wm.shell.splitscreen.tips.view;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.android.wm.shell.R;
import com.android.wm.shell.splitscreen.tips.GestureGuideManager;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.splitscreen.SplitToggleHelper;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class GestureGuideView extends FrameLayout {
    private static final String TAG = "GestureGuideView";
    private static final int WINDOWING_MODE_COMPACTWINDOW = 120;
    private ActivityManager mAm;
    private Context mContext;
    private EffectiveAnimationView mGuideAnimation;
    private boolean mIsInflated;
    private String mShowForPkg;
    private PopupWindow mTips;
    private View mTipsLayout;
    private WindowManager mWm;

    public GestureGuideView(Context context) {
        super(context);
        this.mIsInflated = false;
        this.mContext = context;
        this.mAm = (ActivityManager) context.getSystemService("activity");
        this.mWm = (WindowManager) this.mContext.getSystemService("window");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(ValueAnimator valueAnimator) {
        if (GestureGuideManager.getInstance(this.mContext).isKeyGuardOrPowerOff()) {
            hide();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: startShow, reason: merged with bridge method [inline-methods] */
    public void lambda$show$1() {
        this.mGuideAnimation.setVisibility(0);
        this.mGuideAnimation.playAnimation();
        this.mTips.showAtLocation(getRootView(), 49, 0, getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        hide();
        return super.dispatchTouchEvent(motionEvent);
    }

    public void hide() {
        PopupWindow popupWindow;
        EffectiveAnimationView effectiveAnimationView = this.mGuideAnimation;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.cancelAnimation();
        }
        if (this.mWm == null || !isAttachedToWindow() || (popupWindow = this.mTips) == null) {
            return;
        }
        popupWindow.dismiss();
        this.mWm.removeView(this);
    }

    public void initView(int i, int i2) {
        if (!this.mIsInflated || getChildCount() == 0) {
            this.mIsInflated = true;
            FrameLayout.inflate(this.mContext, R.layout.gesture_guide_container, this);
        }
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) findViewById(R.id.zoom_gesture_guide_animate);
        this.mGuideAnimation = effectiveAnimationView;
        effectiveAnimationView.setAnimation(i);
        EffectiveAnimationView effectiveAnimationView2 = this.mGuideAnimation;
        GestureGuideView$$ExternalSyntheticLambda1 gestureGuideView$$ExternalSyntheticLambda1 = new GestureGuideView$$ExternalSyntheticLambda1();
        gestureGuideView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        effectiveAnimationView2.effectiveDrawable.animator.addUpdateListener(gestureGuideView$$ExternalSyntheticLambda1);
        this.mTipsLayout = LayoutInflater.from(this.mContext).inflate(R.layout.gesture_tips_layout, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(this.mTipsLayout, -2, -2, true);
        this.mTips = popupWindow;
        popupWindow.setFocusable(false);
        this.mTips.setTouchable(false);
        this.mTips.setOutsideTouchable(false);
        ((TextView) this.mTipsLayout.findViewById(R.id.contentTv)).setText(this.mContext.getString(i2));
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        hide();
    }

    public void setShowForSpecialPkg(String str) {
        this.mShowForPkg = str;
    }

    public boolean show() throws SecurityException {
        if (this.mGuideAnimation == null || this.mTips == null) {
            Log.d(TAG, "Some views are null!!!");
            return false;
        }
        if (isShown()) {
            Log.d(TAG, "GestureGuideView is showing.");
            return false;
        }
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = this.mAm.getRunningTasks(3);
            if (runningTasks != null && runningTasks.size() != 0) {
                int windowingMode = runningTasks.get(0).configuration.windowConfiguration.getWindowingMode();
                String str = runningTasks.get(0).topActivityInfo.packageName;
                String str2 = this.mShowForPkg;
                if (str2 != null) {
                    if (str2.equals(str) && (windowingMode == 1 || windowingMode == 120)) {
                        Log.d(TAG, "Show gesture guidance animation for special pkg:" + this.mShowForPkg);
                        this.mShowForPkg = null;
                    }
                    Log.d(TAG, "Cancel the gesture guidance animation. topAppPkgName=" + str + " topActivityWindowMode=" + windowingMode);
                    return false;
                }
            }
            if ((!SplitToggleHelper.getInstance().mIsFoldDevice && !SplitToggleHelper.getInstance().mIsTabletDevice) || SplitToggleHelper.getInstance().mIsFlipDevice) {
                Log.d(TAG, "Current is not inner screen.");
                return false;
            }
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            GestureGuideView$$ExternalSyntheticLambda0 gestureGuideView$$ExternalSyntheticLambda0 = new GestureGuideView$$ExternalSyntheticLambda0();
            gestureGuideView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            viewTreeObserver.addOnGlobalLayoutListener(gestureGuideView$$ExternalSyntheticLambda0);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.flags |= 16778504;
            layoutParams.format = 1;
            layoutParams.setTitle("ZoomGestureGuideView");
            layoutParams.type = FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT;
            this.mWm.addView(this, layoutParams);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
