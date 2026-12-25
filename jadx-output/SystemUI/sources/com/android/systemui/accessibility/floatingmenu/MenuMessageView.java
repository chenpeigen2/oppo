package com.android.systemui.accessibility.floatingmenu;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MenuMessageView extends LinearLayout implements ViewTreeObserver.OnComputeInternalInsetsListener, ComponentCallbacks {
    public TextView mTextView;
    public Button mUndoButton;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        setLayoutParams(layoutParams);
        setGravity(16);
        this.mUndoButton.setBackground(null);
        updateResources();
        MenuMessageView$$ExternalSyntheticLambda0 menuMessageView$$ExternalSyntheticLambda0 = new MenuMessageView$$ExternalSyntheticLambda0();
        menuMessageView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        setOnApplyWindowInsetsListener(menuMessageView$$ExternalSyntheticLambda0);
        getContext().registerComponentCallbacks(this);
        getViewTreeObserver().addOnComputeInternalInsetsListener(this);
    }

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        internalInsetsInfo.setTouchableInsets(3);
        if (getVisibility() == 0) {
            int x = (int) getX();
            int y = (int) getY();
            internalInsetsInfo.touchableRegion.union(new Rect(x, y, getWidth() + x, getHeight() + y));
        }
    }

    @Override // android.view.View, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        updateResources();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getContext().unregisterComponentCallbacks(this);
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    public void setUndoListener(View.OnClickListener onClickListener) {
        this.mUndoButton.setOnClickListener(onClickListener);
    }

    public final void updateResources() throws Resources.NotFoundException {
        Resources resources = getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.accessibility_floating_menu_message_container_horizontal_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.accessibility_floating_menu_message_margin);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
        setLayoutParams(layoutParams);
        setBackground(resources.getDrawable(R.drawable.accessibility_floating_message_background));
        setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        setMinimumWidth(resources.getDimensionPixelSize(R.dimen.accessibility_floating_menu_message_min_width));
        setMinimumHeight(resources.getDimensionPixelSize(R.dimen.accessibility_floating_menu_message_min_height));
        setElevation(resources.getDimensionPixelSize(R.dimen.accessibility_floating_menu_message_elevation));
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.accessibility_floating_menu_message_text_vertical_padding);
        int color = resources.getColor(R.color.accessibility_floating_menu_message_text);
        int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.accessibility_floating_menu_message_text_size);
        this.mTextView.setPadding(0, dimensionPixelSize3, 0, dimensionPixelSize3);
        float f = dimensionPixelSize4;
        this.mTextView.setTextSize(0, f);
        this.mTextView.setTextColor(color);
        this.mTextView.setHyphenationFrequency(1);
        this.mUndoButton.setText(resources.getString(R.string.accessibility_floating_button_undo));
        this.mUndoButton.setTextSize(0, f);
        this.mUndoButton.setTextColor(color);
        this.mUndoButton.setAllCaps(true);
    }
}
