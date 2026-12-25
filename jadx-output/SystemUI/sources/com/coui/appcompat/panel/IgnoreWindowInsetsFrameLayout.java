package com.coui.appcompat.panel;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.coui.appcompat.uiutil.UIUtil;
import com.support.panel.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class IgnoreWindowInsetsFrameLayout extends FrameLayout {
    private boolean mCouiPanelEdgeToEdgeEnable;
    private boolean mIsIgnoreWindowInsetsBottom;
    private boolean mIsIgnoreWindowInsetsLeft;
    private boolean mIsIgnoreWindowInsetsRight;
    private boolean mIsIgnoreWindowInsetsTop;
    private boolean mUsingIgnoreWindowInsetsBottom;
    private int mWindowInsetsBottomOffset;
    private int mWindowInsetsLeftOffset;
    private int mWindowInsetsRightOffset;
    private int mWindowInsetsTopOffset;

    public IgnoreWindowInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsIgnoreWindowInsetsLeft = true;
        this.mIsIgnoreWindowInsetsTop = true;
        this.mIsIgnoreWindowInsetsRight = true;
        this.mIsIgnoreWindowInsetsBottom = true;
        this.mUsingIgnoreWindowInsetsBottom = true;
        initAttr(attributeSet);
    }

    private void initAttr(AttributeSet attributeSet) {
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.IgnoreWindowInsetsFrameLayout);
            this.mIsIgnoreWindowInsetsLeft = typedArrayObtainStyledAttributes.getBoolean(1, true);
            this.mIsIgnoreWindowInsetsTop = typedArrayObtainStyledAttributes.getBoolean(3, true);
            this.mIsIgnoreWindowInsetsRight = typedArrayObtainStyledAttributes.getBoolean(2, true);
            this.mIsIgnoreWindowInsetsBottom = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            syncIgnoreBottomInsetsForNavigationMode();
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        int iMax;
        syncIgnoreBottomInsetsForNavigationMode();
        int i = windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
        int iMax2 = this.mIsIgnoreWindowInsetsLeft ? 0 : Math.max(0, windowInsets.getSystemWindowInsetLeft() + this.mWindowInsetsLeftOffset);
        int iMax3 = this.mIsIgnoreWindowInsetsTop ? 0 : Math.max(0, windowInsets.getSystemWindowInsetTop() + this.mWindowInsetsTopOffset);
        int iMax4 = this.mIsIgnoreWindowInsetsRight ? 0 : Math.max(0, windowInsets.getSystemWindowInsetRight() + this.mWindowInsetsRightOffset);
        if (this.mUsingIgnoreWindowInsetsBottom) {
            iMax = 0;
        } else {
            if (this.mCouiPanelEdgeToEdgeEnable) {
                i = 0;
            }
            iMax = Math.max(0, i + this.mWindowInsetsBottomOffset);
        }
        setPadding(iMax2, iMax3, iMax4, iMax);
        this.mWindowInsetsLeftOffset = 0;
        this.mWindowInsetsTopOffset = 0;
        this.mWindowInsetsRightOffset = 0;
        this.mWindowInsetsBottomOffset = 0;
        return windowInsets.consumeSystemWindowInsets();
    }

    public void setCouiPanelEdgeToEdgeEnable(boolean z) {
        this.mCouiPanelEdgeToEdgeEnable = z;
    }

    public void setIgnoreWindowInsetsBottom(boolean z) {
        this.mIsIgnoreWindowInsetsBottom = z;
    }

    public void setIgnoreWindowInsetsLeft(boolean z) {
        this.mIsIgnoreWindowInsetsLeft = z;
    }

    public void setIgnoreWindowInsetsRight(boolean z) {
        this.mIsIgnoreWindowInsetsRight = z;
    }

    public void setIgnoreWindowInsetsTop(boolean z) {
        this.mIsIgnoreWindowInsetsTop = z;
    }

    public void setWindowInsetsBottomOffset(int i) {
        this.mWindowInsetsBottomOffset = i;
    }

    public void setWindowInsetsLeftOffset(int i) {
        this.mWindowInsetsLeftOffset = i;
    }

    public void setWindowInsetsRightOffset(int i) {
        this.mWindowInsetsRightOffset = i;
    }

    public void setWindowInsetsTopOffset(int i) {
        this.mWindowInsetsTopOffset = i;
    }

    public void syncIgnoreBottomInsetsForNavigationMode() {
        if (COUINavigationBarUtil.isGestureNavigation(getContext()) || UIUtil.isInFreeFormModeWindowMode(getContext())) {
            this.mUsingIgnoreWindowInsetsBottom = this.mIsIgnoreWindowInsetsBottom;
            return;
        }
        this.mUsingIgnoreWindowInsetsBottom = false;
        setFitsSystemWindows(false);
        setClipToPadding(true);
    }

    public IgnoreWindowInsetsFrameLayout(Context context) {
        super(context);
        this.mIsIgnoreWindowInsetsLeft = true;
        this.mIsIgnoreWindowInsetsTop = true;
        this.mIsIgnoreWindowInsetsRight = true;
        this.mIsIgnoreWindowInsetsBottom = true;
        this.mUsingIgnoreWindowInsetsBottom = true;
    }

    public IgnoreWindowInsetsFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsIgnoreWindowInsetsLeft = true;
        this.mIsIgnoreWindowInsetsTop = true;
        this.mIsIgnoreWindowInsetsRight = true;
        this.mIsIgnoreWindowInsetsBottom = true;
        this.mUsingIgnoreWindowInsetsBottom = true;
        initAttr(attributeSet);
    }
}
