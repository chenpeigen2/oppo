package com.android.systemui.statusbar.window;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.compose.ComposeInitializer;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.data.repository.HomeStatusBarComponentsRepository;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.systemui.util.MessageQueueDumpUtilEx;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class StatusBarWindowView extends FrameLayout {
    public StatusBarConfigurationController mConfigurationController;
    public boolean mIsMainDisplay;
    public int mLeftInset;
    public PhoneStatusBarView mPhoneStatusBarView;
    public int mRightInset;
    public int mTopInset;
    public float mTouchDownY;
    public boolean mTouchStreamHandled;

    public StatusBarWindowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLeftInset = 0;
        this.mRightInset = 0;
        this.mTopInset = 0;
        this.mIsMainDisplay = true;
        this.mTouchStreamHandled = false;
        this.mPhoneStatusBarView = null;
        this.mTouchDownY = 0.0f;
        setClipChildren(false);
    }

    private PhoneStatusBarView getPhoneStatusBarView() {
        HomeStatusBarComponent homeStatusBarComponent;
        PhoneStatusBarView phoneStatusBarView = this.mPhoneStatusBarView;
        if (phoneStatusBarView != null && phoneStatusBarView.getParent() != null) {
            return this.mPhoneStatusBarView;
        }
        HomeStatusBarComponentsRepository homeStatusBarComponentsRepository = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getHomeStatusBarComponentsRepository();
        if (homeStatusBarComponentsRepository != null && (homeStatusBarComponent = (HomeStatusBarComponent) ((Map) homeStatusBarComponentsRepository.getComponentsByDisplayId().getValue()).get(Integer.valueOf(((FrameLayout) this).mContext.getDisplayId()))) != null) {
            PhoneStatusBarView phoneStatusBarView2 = homeStatusBarComponent.getPhoneStatusBarView();
            this.mPhoneStatusBarView = phoneStatusBarView2;
            if (phoneStatusBarView2 != null) {
                return phoneStatusBarView2;
            }
        }
        return this.mPhoneStatusBarView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        PhoneStatusBarView phoneStatusBarView;
        if (!this.mIsMainDisplay) {
            return true;
        }
        if (motionEvent.getAction() == 0 && motionEvent.getRawY() > getHeight()) {
            this.mTouchDownY = motionEvent.getRawY();
            motionEvent.setLocation(motionEvent.getRawX(), this.mTopInset);
            EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.mTopInset, LogUtil.TAG_STATUSBAR, "PhoneStatusBarWindowView", new StringBuilder("dispatchTouchEvent: "));
            OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().modifyStatusBarWindowDownEvent(motionEvent, this.mTopInset);
        } else if (motionEvent.getAction() == 2 && this.mTouchDownY != 0.0f) {
            motionEvent.setLocation(motionEvent.getRawX(), (motionEvent.getRawY() + this.mTopInset) - this.mTouchDownY);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.mTouchDownY = 0.0f;
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mTouchStreamHandled = zDispatchTouchEvent;
            return zDispatchTouchEvent;
        }
        if (!this.mTouchStreamHandled || zDispatchTouchEvent || (!(actionMasked == 1 || actionMasked == 3) || (phoneStatusBarView = getPhoneStatusBarView()) == null)) {
            return zDispatchTouchEvent;
        }
        LogUtil.i(LogUtil.TAG_STATUSBAR, "PhoneStatusBarWindowView", "compose dropped touch, fallback to PhoneStatusBarView, action=" + MotionEvent.actionToString(actionMasked));
        Gefingerpoken gefingerpoken = phoneStatusBarView.mTouchEventHandler;
        if (gefingerpoken == null) {
            return true;
        }
        return gefingerpoken.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        HomeStatusBarComponent homeStatusBarComponent;
        Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars());
        this.mLeftInset = insetsIgnoringVisibility.left;
        this.mRightInset = insetsIgnoringVisibility.right;
        this.mTopInset = 0;
        DisplayCutout displayCutout = getRootWindowInsets().getDisplayCutout();
        if (displayCutout != null) {
            this.mTopInset = displayCutout.getWaterfallInsets().top;
        }
        HomeStatusBarComponentsRepository homeStatusBarComponentsRepository = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getHomeStatusBarComponentsRepository();
        if (homeStatusBarComponentsRepository != null && (homeStatusBarComponent = (HomeStatusBarComponent) ((Map) homeStatusBarComponentsRepository.getComponentsByDisplayId().getValue()).get(Integer.valueOf(((FrameLayout) this).mContext.getDisplayId()))) != null) {
            homeStatusBarComponent.getPhoneStatusBarViewEx().updateStatusBarMargin(this.mLeftInset, this.mTopInset, this.mRightInset);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                int i3 = this.mRightInset;
                if (i2 != i3 || layoutParams.leftMargin != this.mLeftInset || layoutParams.topMargin != this.mTopInset) {
                    layoutParams.rightMargin = i3;
                    layoutParams.leftMargin = this.mLeftInset;
                    layoutParams.topMargin = this.mTopInset;
                    childAt.requestLayout();
                }
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsMainDisplay = ((FrameLayout) this).mContext.getDisplayId() == 0;
        ComposeInitializer.INSTANCE.onAttachedToWindow(this);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        StatusBarConfigurationController statusBarConfigurationController = this.mConfigurationController;
        if (statusBarConfigurationController != null) {
            statusBarConfigurationController.onConfigurationChanged(configuration);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (ThreadUtils.isMainThread() || Looper.getMainLooper() == null || Looper.getMainLooper().getThread() == null) {
            return;
        }
        ((MessageQueueDumpUtilEx) DependencyEx.sDependency.getDependency(MessageQueueDumpUtilEx.class)).printStackTrace(Looper.getMainLooper().getThread().getName());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ComposeInitializer.INSTANCE.onDetachedFromWindow(this);
    }

    public void setStatusBarConfigurationController(StatusBarConfigurationController statusBarConfigurationController) {
        this.mConfigurationController = statusBarConfigurationController;
    }
}
