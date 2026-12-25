package com.oplus.systemui.navigationbar.gesture.swipeupgesture;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.systemui.keyguard.helper.ScreenSizeHelper;
import com.oplus.systemui.navigationbar.observer.SwipeUpGestureKeysModeObserver;
import com.oplus.systemui.navigationbar.utils.NavBarUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class GestureUpGuideBarView extends LinearLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public Context mContext;
    public int mGapEdge;
    public final boolean mIconDark;
    public boolean mIsLayoutRtl;
    public Drawable mLeftDrawable;
    public int mMiddleButtonHeight;
    public float mMiddleButtonWidth;
    public Drawable mMiddleDrawable;
    public boolean mOnlyHomeBar;
    public Drawable mRightDrawable;
    public int mRotation;
    public int mScreenHeight;
    public int mScreenWidth;
    public int mSideButtonHeight;
    public float mSideButtonWidth;
    public final Runnable mUpdateRunnable;

    public GestureUpGuideBarView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.mSideButtonHeight = 0;
        this.mSideButtonWidth = 0.0f;
        this.mMiddleButtonHeight = 0;
        this.mMiddleButtonWidth = 0.0f;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mRotation = 0;
        this.mIconDark = true;
        this.mOnlyHomeBar = false;
        GestureUpGuideBarView$$ExternalSyntheticLambda0 gestureUpGuideBarView$$ExternalSyntheticLambda0 = new GestureUpGuideBarView$$ExternalSyntheticLambda0();
        gestureUpGuideBarView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateRunnable = gestureUpGuideBarView$$ExternalSyntheticLambda0;
        if (NavBarUtils.isSubDisplayId(context, context.getDisplayId())) {
            return;
        }
        init(context);
    }

    public final Drawable getEdgeDrawable(boolean z) {
        if (this.mOnlyHomeBar) {
            return null;
        }
        boolean z2 = this.mIsLayoutRtl;
        boolean z3 = this.mIconDark;
        return z ? z2 ? z3 ? this.mContext.getDrawable(R.drawable.navbar_gesture_up_guide_right) : this.mRightDrawable : z3 ? this.mContext.getDrawable(R.drawable.navbar_gesture_up_guide_left) : this.mLeftDrawable : z2 ? z3 ? this.mContext.getDrawable(R.drawable.navbar_gesture_up_guide_left) : this.mLeftDrawable : z3 ? this.mContext.getDrawable(R.drawable.navbar_gesture_up_guide_right) : this.mRightDrawable;
    }

    public final void init(Context context) throws Resources.NotFoundException {
        this.mContext = context;
        this.mGapEdge = context.getResources().getDimensionPixelOffset(R.dimen.oplus_gesture_guide_bar_gap);
        this.mContext.getResources().getDimensionPixelOffset(R.dimen.oplus_gesture_guide_bar_height);
        this.mContext.getResources().getDimensionPixelOffset(R.dimen.oplus_gesture_guide_bar_icon_height);
        this.mRotation = this.mContext.getDisplay().getRotation();
        Rect screenRect = ScreenSizeHelper.getInstance(this.mContext).getScreenRect(this.mContext);
        this.mScreenWidth = screenRect.width();
        this.mScreenHeight = screenRect.height();
        boolean z = this.mOnlyHomeBar;
        Context context2 = this.mContext;
        if (z) {
            Drawable drawable = context2.getDrawable(R.drawable.navbar_gesture_up_guide_middle);
            this.mMiddleDrawable = drawable;
            this.mMiddleButtonHeight = drawable.getIntrinsicHeight();
            if (this.mRotation == 0) {
                this.mMiddleButtonWidth = this.mScreenWidth * 0.335f;
            } else {
                this.mMiddleButtonWidth = this.mScreenHeight * 0.257f;
            }
        } else {
            this.mLeftDrawable = context2.getDrawable(R.drawable.navbar_gesture_up_guide_left);
            this.mMiddleDrawable = this.mContext.getDrawable(R.drawable.navbar_gesture_up_guide_middle);
            this.mRightDrawable = this.mContext.getDrawable(R.drawable.navbar_gesture_up_guide_right);
            this.mMiddleButtonHeight = this.mMiddleDrawable.getIntrinsicHeight();
            this.mMiddleButtonWidth = this.mContext.getResources().getDimensionPixelOffset(R.dimen.oplus_gesture_up_guide_bar_icon_width);
        }
        this.mSideButtonHeight = this.mLeftDrawable.getIntrinsicHeight();
        this.mSideButtonWidth = this.mScreenWidth * 0.224f;
        this.mIsLayoutRtl = getLayoutDirection() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        boolean z = SwipeUpGestureKeysModeObserver.INSTANCE.getSwipeUpGestureKeysMode() == 1;
        if (this.mOnlyHomeBar != z) {
            this.mOnlyHomeBar = z;
            init(this.mContext);
            updateButtonViews();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int rotation = configuration.windowConfiguration.getRotation();
        if (NavBarUtils.isGestureUpMode()) {
            if (LogUtil.getNormalDebug()) {
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(rotation, "onRotationChanged rotation:", " oldRotation:");
                sbM.append(this.mRotation);
                sbM.append(" forceUpdate:true");
                LogUtil.d(LogUtil.TAG_NAVBAR, "HoverNavigationBarView", sbM.toString());
            }
            this.mRotation = rotation;
            post(this.mUpdateRunnable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final void setIconDark(ImageView imageView, boolean z) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "HoverNavigationBarView", "setIconDark dark:" + z + ", icon:" + imageView);
        }
        if (imageView != null) {
            int id = imageView.getId();
            imageView.setBackground(id == R.id.oplus_navigation_bar_recent ? getEdgeDrawable(true) : id == R.id.oplus_navigation_bar_back ? getEdgeDrawable(false) : id == R.id.oplus_navigation_bar_home ? this.mIconDark ? this.mContext.getDrawable(R.drawable.navbar_gesture_up_guide_middle) : this.mMiddleDrawable : null);
        }
    }

    public void setIconsDark(boolean z) {
        setIconDark((ImageView) findViewById(R.id.oplus_navigation_bar_recent), this.mIconDark);
        setIconDark((ImageView) findViewById(R.id.oplus_navigation_bar_home), this.mIconDark);
        setIconDark((ImageView) findViewById(R.id.oplus_navigation_bar_back), this.mIconDark);
    }

    public final void updateButtonViews() {
        Drawable drawable = this.mLeftDrawable;
        if (drawable == null || this.mMiddleDrawable == null) {
            return;
        }
        int i = this.mRotation;
        if (i == 1 || i == 3) {
            this.mSideButtonHeight = drawable.getIntrinsicHeight();
            this.mSideButtonWidth = this.mScreenHeight * 0.257f;
            this.mMiddleButtonHeight = this.mMiddleDrawable.getIntrinsicHeight();
            this.mMiddleButtonWidth = this.mScreenHeight * 0.257f;
        } else {
            this.mSideButtonHeight = drawable.getIntrinsicHeight();
            this.mSideButtonWidth = this.mScreenWidth * 0.224f;
            this.mMiddleButtonHeight = this.mMiddleDrawable.getIntrinsicHeight();
            boolean z = this.mOnlyHomeBar;
            int i2 = this.mScreenWidth;
            if (z) {
                this.mMiddleButtonWidth = i2 * 0.335f;
            } else {
                this.mMiddleButtonWidth = i2 * 0.224f;
            }
        }
        updateViewLayoutParams(R.id.oplus_navigation_bar_gap1, -1, this.mGapEdge);
        updateViewLayoutParams(R.id.oplus_navigation_bar_gap2, -1, this.mGapEdge);
        updateViewLayoutParams(R.id.oplus_navigation_bar_recent, this.mSideButtonHeight, (int) this.mSideButtonWidth);
        updateViewLayoutParams(R.id.oplus_navigation_bar_home, this.mMiddleButtonHeight, (int) this.mMiddleButtonWidth);
        updateViewLayoutParams(R.id.oplus_navigation_bar_back, this.mSideButtonHeight, (int) this.mSideButtonWidth);
        ImageView imageView = (ImageView) findViewById(R.id.oplus_navigation_bar_recent);
        ImageView imageView2 = (ImageView) findViewById(R.id.oplus_navigation_bar_home);
        ImageView imageView3 = (ImageView) findViewById(R.id.oplus_navigation_bar_back);
        this.mIsLayoutRtl = getLayoutDirection() == 1;
        if (imageView != null && imageView2 != null && imageView3 != null) {
            imageView2.setBackground(this.mIconDark ? this.mContext.getDrawable(R.drawable.navbar_gesture_up_guide_middle) : this.mMiddleDrawable);
            if (this.mOnlyHomeBar) {
                imageView.setVisibility(8);
                imageView3.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                imageView3.setVisibility(0);
            }
        }
        setIconsDark(this.mIconDark);
    }

    public final void updateViewLayoutParams(int i, int i2, int i3) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.height = i2;
            layoutParams.width = i3;
            viewFindViewById.setLayoutParams(layoutParams);
        }
    }

    public GestureUpGuideBarView(Context context) throws Resources.NotFoundException {
        super(context);
        this.mSideButtonHeight = 0;
        this.mSideButtonWidth = 0.0f;
        this.mMiddleButtonHeight = 0;
        this.mMiddleButtonWidth = 0.0f;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mRotation = 0;
        this.mIconDark = true;
        this.mOnlyHomeBar = false;
        GestureUpGuideBarView$$ExternalSyntheticLambda0 gestureUpGuideBarView$$ExternalSyntheticLambda0 = new GestureUpGuideBarView$$ExternalSyntheticLambda0();
        gestureUpGuideBarView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateRunnable = gestureUpGuideBarView$$ExternalSyntheticLambda0;
        init(context);
    }

    public GestureUpGuideBarView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mSideButtonHeight = 0;
        this.mSideButtonWidth = 0.0f;
        this.mMiddleButtonHeight = 0;
        this.mMiddleButtonWidth = 0.0f;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mRotation = 0;
        this.mIconDark = true;
        this.mOnlyHomeBar = false;
        GestureUpGuideBarView$$ExternalSyntheticLambda0 gestureUpGuideBarView$$ExternalSyntheticLambda0 = new GestureUpGuideBarView$$ExternalSyntheticLambda0();
        gestureUpGuideBarView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateRunnable = gestureUpGuideBarView$$ExternalSyntheticLambda0;
        init(context);
    }
}
