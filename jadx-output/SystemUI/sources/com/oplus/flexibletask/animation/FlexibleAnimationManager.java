package com.oplus.flexibletask.animation;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import com.android.wm.shell.startingsurface.OplusShellStartingWindowUtils;
import com.oplus.animation.DynamicAnimation;
import com.oplus.animation.FloatPropertyCompat;
import com.oplus.animation.SpringAnimation;
import com.oplus.flexibletask.animation.FlexibleSpringAnimationSet;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexibletask.utils.LogUtils;
import com.oplus.zoom.common.ZoomDisplayController;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class FlexibleAnimationManager {
    private static final long DELAY_100 = 100;
    private static final long DELAY_150 = 150;
    private static final float FINAL_POSITION_0_2 = 0.2f;
    private static final float FINAL_POSITION_0_3 = 0.3f;
    private static final float FINAL_POSITION_1_3 = 1.3f;
    private static final float RESPONSE_0_1 = 0.1f;
    private static final float RESPONSE_0_2 = 0.2f;
    private static final float RESPONSE_0_28 = 0.28f;
    private static final float RESPONSE_0_3 = 0.3f;
    private static final float RESPONSE_0_4 = 0.4f;
    public static final String TAG = "FlexibleAnimationManager";
    private final Context mContext;
    private Point mFloatPoint;
    private Handler mMainHandler;
    private Rect mCurrentBounds = new Rect();
    private Point mMenuCenter = new Point();
    private FlexibleSpringAnimationSet mAnimationSet = new FlexibleSpringAnimationSet();
    private boolean mIsTabletDevice = FlexibleUtils.isTabletDevice();

    public FlexibleAnimationManager(Context context, Handler handler) {
        this.mContext = context;
        this.mMainHandler = handler;
    }

    private Point getFloatPoint() {
        Point point = this.mFloatPoint;
        if (point != null && point.x != 0 && point.y != 0) {
            return point;
        }
        int screenWidth = ZoomDisplayController.getInstance().getScreenWidth();
        return this.mCurrentBounds.centerX() > screenWidth / 2 ? new Point(screenWidth, this.mCurrentBounds.centerY()) : new Point(0, this.mCurrentBounds.centerY());
    }

    private com.oplus.animation.SpringForce getSpringForce(float f, float f2, float f3) {
        return new com.oplus.animation.SpringForce().setStiffness(FlexibleUtils.getStiffnessFromResponse(f)).setDampingRatio(FlexibleUtils.getDampingRatioFromBounce(f2)).setFinalPosition(f3);
    }

    private void startChangeAnimation(View view, View view2) {
        this.mAnimationSet.addSpringAnimation(getSpringAnimation(view, DynamicAnimation.ALPHA, getSpringForce(0.2f, 0.0f, 0.0f)));
        Handler handler = this.mMainHandler;
        FlexibleSpringAnimationSet flexibleSpringAnimationSet = this.mAnimationSet;
        Objects.requireNonNull(flexibleSpringAnimationSet);
        FlexibleAnimationManager$$ExternalSyntheticLambda0 flexibleAnimationManager$$ExternalSyntheticLambda0 = new FlexibleAnimationManager$$ExternalSyntheticLambda0();
        flexibleAnimationManager$$ExternalSyntheticLambda0.f$0 = flexibleSpringAnimationSet;
        VarHandle.storeStoreFence();
        handler.postAtFrontOfQueue(flexibleAnimationManager$$ExternalSyntheticLambda0);
    }

    public SpringAnimation getSpringAnimation(View view, FloatPropertyCompat floatPropertyCompat, com.oplus.animation.SpringForce springForce) {
        return new SpringAnimation(view, floatPropertyCompat).setSpring(springForce).setStartVelocity(0.0f);
    }

    public void setMenuInfo(Rect rect, Point point, Point point2) {
        this.mCurrentBounds = rect;
        this.mMenuCenter = point;
        this.mFloatPoint = point2;
    }

    public void startAnimation(View view, int i, FlexibleSpringAnimationSet.FlexibleAnimationAdapter flexibleAnimationAdapter, ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (view == null || !view.isAttachedToWindow()) {
            LogUtils.d(TAG, "startAnimation view null or is not attachedToWindow.");
            return;
        }
        if (view instanceof ViewGroup) {
            View childAt = ((ViewGroup) view).getChildAt(0);
            if (this.mAnimationSet.isAnimationRunning()) {
                this.mAnimationSet.clear();
            }
            LogUtils.d(TAG, "startAnimation menuView=" + childAt);
            this.mAnimationSet.setAnimationAdapter(flexibleAnimationAdapter);
            startSpringAnimation(childAt, childAt, i, runningTaskInfo);
        }
    }

    public void startCloseAnimation(View view, View view2) {
        this.mAnimationSet.addSpringAnimation(getSpringAnimation(view, DynamicAnimation.ALPHA, getSpringForce(RESPONSE_0_28, 0.0f, 0.0f)));
        com.oplus.animation.SpringForce springForce = getSpringForce(0.2f, 0.0f, 0.3f);
        SpringAnimation springAnimation = getSpringAnimation(view2, DynamicAnimation.SCALE_X, springForce);
        SpringAnimation springAnimation2 = getSpringAnimation(view2, DynamicAnimation.SCALE_Y, springForce);
        this.mAnimationSet.addSpringAnimation(springAnimation);
        this.mAnimationSet.addSpringAnimation(springAnimation2);
        this.mAnimationSet.addSpringAnimation(getSpringAnimation(view2, DynamicAnimation.TRANSLATION_X, getSpringForce(0.4f, 0.0f, 0.0f)));
        this.mAnimationSet.addSpringAnimation(getSpringAnimation(view2, DynamicAnimation.TRANSLATION_Y, getSpringForce(0.4f, 0.0f, this.mCurrentBounds.centerY() - this.mCurrentBounds.top)));
        Handler handler = this.mMainHandler;
        FlexibleSpringAnimationSet flexibleSpringAnimationSet = this.mAnimationSet;
        Objects.requireNonNull(flexibleSpringAnimationSet);
        FlexibleAnimationManager$$ExternalSyntheticLambda0 flexibleAnimationManager$$ExternalSyntheticLambda0 = new FlexibleAnimationManager$$ExternalSyntheticLambda0();
        flexibleAnimationManager$$ExternalSyntheticLambda0.f$0 = flexibleSpringAnimationSet;
        VarHandle.storeStoreFence();
        handler.postAtFrontOfQueue(flexibleAnimationManager$$ExternalSyntheticLambda0);
    }

    public void startFullAnimation(View view, View view2, ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo != null && this.mContext.getResources() != null && runningTaskInfo.configuration.orientation == 2 && this.mContext.getResources().getConfiguration().orientation == 1) {
            this.mAnimationSet.addSpringAnimation(getSpringAnimation(view, DynamicAnimation.ALPHA, getSpringForce(0.1f, 0.0f, 0.0f)));
            Handler handler = this.mMainHandler;
            FlexibleSpringAnimationSet flexibleSpringAnimationSet = this.mAnimationSet;
            Objects.requireNonNull(flexibleSpringAnimationSet);
            FlexibleAnimationManager$$ExternalSyntheticLambda0 flexibleAnimationManager$$ExternalSyntheticLambda0 = new FlexibleAnimationManager$$ExternalSyntheticLambda0();
            flexibleAnimationManager$$ExternalSyntheticLambda0.f$0 = flexibleSpringAnimationSet;
            VarHandle.storeStoreFence();
            handler.postAtFrontOfQueue(flexibleAnimationManager$$ExternalSyntheticLambda0);
            LogUtils.d(TAG, "startFullAnimation rotate scene");
            return;
        }
        this.mAnimationSet.addSpringAnimation(getSpringAnimation(view, DynamicAnimation.ALPHA, getSpringForce(0.2f, 0.0f, 0.0f)));
        if (!OplusShellStartingWindowUtils.LIGHT_OS_ANIM_LEVEL || !this.mIsTabletDevice) {
            com.oplus.animation.SpringForce springForce = getSpringForce(0.3f, 0.0f, FINAL_POSITION_1_3);
            SpringAnimation springAnimation = getSpringAnimation(view2, DynamicAnimation.SCALE_X, springForce);
            SpringAnimation springAnimation2 = getSpringAnimation(view2, DynamicAnimation.SCALE_Y, springForce);
            this.mAnimationSet.addSpringAnimation(springAnimation);
            this.mAnimationSet.addSpringAnimation(springAnimation2);
            this.mAnimationSet.addSpringAnimation(getSpringAnimation(view2, DynamicAnimation.TRANSLATION_X, getSpringForce(0.3f, 0.0f, (ZoomDisplayController.getInstance().getScreenWidth() / 2) - this.mCurrentBounds.centerX())));
            this.mAnimationSet.addSpringAnimation(getSpringAnimation(view2, DynamicAnimation.TRANSLATION_Y, getSpringForce(0.3f, 0.0f, -this.mCurrentBounds.top)));
        }
        Handler handler2 = this.mMainHandler;
        FlexibleSpringAnimationSet flexibleSpringAnimationSet2 = this.mAnimationSet;
        Objects.requireNonNull(flexibleSpringAnimationSet2);
        FlexibleAnimationManager$$ExternalSyntheticLambda0 flexibleAnimationManager$$ExternalSyntheticLambda02 = new FlexibleAnimationManager$$ExternalSyntheticLambda0();
        flexibleAnimationManager$$ExternalSyntheticLambda02.f$0 = flexibleSpringAnimationSet2;
        VarHandle.storeStoreFence();
        handler2.postDelayed(flexibleAnimationManager$$ExternalSyntheticLambda02, 150L);
    }

    public void startMiniAnimation(View view, View view2) {
        this.mAnimationSet.addSpringAnimation(getSpringAnimation(view, DynamicAnimation.ALPHA, getSpringForce(0.2f, 0.0f, 0.0f)));
        com.oplus.animation.SpringForce springForce = getSpringForce(RESPONSE_0_28, 0.0f, 0.2f);
        SpringAnimation springAnimation = getSpringAnimation(view2, DynamicAnimation.SCALE_X, springForce);
        SpringAnimation springAnimation2 = getSpringAnimation(view2, DynamicAnimation.SCALE_Y, springForce);
        this.mAnimationSet.addSpringAnimation(springAnimation);
        this.mAnimationSet.addSpringAnimation(springAnimation2);
        Point floatPoint = getFloatPoint();
        this.mAnimationSet.addSpringAnimation(getSpringAnimation(view2, DynamicAnimation.TRANSLATION_X, getSpringForce(0.4f, 0.0f, floatPoint.x - this.mCurrentBounds.centerX())));
        this.mAnimationSet.addSpringAnimation(getSpringAnimation(view2, DynamicAnimation.TRANSLATION_Y, getSpringForce(0.4f, 0.0f, floatPoint.y - this.mCurrentBounds.top)));
        Handler handler = this.mMainHandler;
        FlexibleSpringAnimationSet flexibleSpringAnimationSet = this.mAnimationSet;
        Objects.requireNonNull(flexibleSpringAnimationSet);
        FlexibleAnimationManager$$ExternalSyntheticLambda0 flexibleAnimationManager$$ExternalSyntheticLambda0 = new FlexibleAnimationManager$$ExternalSyntheticLambda0();
        flexibleAnimationManager$$ExternalSyntheticLambda0.f$0 = flexibleSpringAnimationSet;
        VarHandle.storeStoreFence();
        handler.postAtFrontOfQueue(flexibleAnimationManager$$ExternalSyntheticLambda0);
    }

    public void startSpringAnimation(View view, View view2, int i, ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (i != 2100) {
            switch (i) {
                case FlexibleUtils.FLEXIBLE_TASK_FULL_EVENT /* 2001 */:
                    startFullAnimation(view, view2, runningTaskInfo);
                    break;
                case FlexibleUtils.FLEXIBLE_TASK_MINI_EVENT /* 2002 */:
                    startMiniAnimation(view, view2);
                    break;
                case FlexibleUtils.FLEXIBLE_TASK_CHANGE_EVENT /* 2004 */:
                    startChangeAnimation(view, view2);
                    break;
            }
            return;
        }
        startCloseAnimation(view, view2);
    }
}
