package com.android.systemui.scene.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.systemui.compose.ComposeInitializer;
import com.android.systemui.res.R$styleable;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class WindowRootView extends FrameLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "WindowRootView";
    public LayoutInsetsController layoutInsetsController;
    public int leftInset;
    private WindowInsets previousInsets;
    public int rightInset;
    public WindowRootViewKeyEventHandler windowRootViewKeyEventHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface LayoutInsetsController {
        Pair<Integer, Integer> getinsets(WindowInsets windowInsets, DisplayCutout displayCutout);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LayoutParams extends FrameLayout.LayoutParams {
        public boolean ignoreRightInset;

        @SuppressLint({"CustomViewStyleable"})
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.StatusBarWindowView_Layout);
            this.ignoreRightInset = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        public final boolean getIgnoreRightInset() {
            return this.ignoreRightInset;
        }

        public final void setIgnoreRightInset(boolean z) {
            this.ignoreRightInset = z;
        }
    }

    public WindowRootView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void applyMargins() {
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getLayoutParams() instanceof LayoutParams) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (!layoutParams.getIgnoreRightInset()) {
                    int i2 = ((FrameLayout.LayoutParams) layoutParams).rightMargin;
                    int i3 = this.rightInset;
                    if (i2 != i3 || ((FrameLayout.LayoutParams) layoutParams).leftMargin != this.leftInset) {
                        layoutParams.setMargins(this.leftInset, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, i3, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                        z = true;
                    }
                }
            }
        }
        if (z) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        WindowRootViewKeyEventHandler windowRootViewKeyEventHandler = this.windowRootViewKeyEventHandler;
        if (windowRootViewKeyEventHandler == null) {
            windowRootViewKeyEventHandler = null;
        }
        windowRootViewKeyEventHandler.collectKeyEvent(keyEvent);
        WindowRootViewKeyEventHandler windowRootViewKeyEventHandler2 = this.windowRootViewKeyEventHandler;
        if (windowRootViewKeyEventHandler2 == null) {
            windowRootViewKeyEventHandler2 = null;
        }
        if (windowRootViewKeyEventHandler2.interceptMediaKey(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        WindowRootViewKeyEventHandler windowRootViewKeyEventHandler3 = this.windowRootViewKeyEventHandler;
        return (windowRootViewKeyEventHandler3 != null ? windowRootViewKeyEventHandler3 : null).dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        WindowRootViewKeyEventHandler windowRootViewKeyEventHandler = this.windowRootViewKeyEventHandler;
        if (windowRootViewKeyEventHandler == null) {
            windowRootViewKeyEventHandler = null;
        }
        return windowRootViewKeyEventHandler.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        Resources resources;
        Configuration configuration;
        if (Intrinsics.areEqual(windowInsets, this.previousInsets)) {
            return windowInsets;
        }
        Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars());
        if (getFitsSystemWindows()) {
            if (insetsIgnoringVisibility.top != getPaddingTop() || insetsIgnoringVisibility.bottom != getPaddingBottom()) {
                setPadding(0, 0, 0, 0);
            }
        } else if (getPaddingLeft() != 0 || getPaddingRight() != 0 || getPaddingTop() != 0 || getPaddingBottom() != 0) {
            setPadding(0, 0, 0, 0);
        }
        this.leftInset = 0;
        this.rightInset = 0;
        DisplayCutout displayCutout = getRootWindowInsets().getDisplayCutout();
        LayoutInsetsController layoutInsetsController = this.layoutInsetsController;
        if (layoutInsetsController == null) {
            layoutInsetsController = null;
        }
        Pair<Integer, Integer> pair = layoutInsetsController.getinsets(windowInsets, displayCutout);
        this.leftInset = ((Number) pair.first).intValue();
        int iIntValue = ((Number) pair.second).intValue();
        this.rightInset = iIntValue;
        int i = this.leftInset;
        String string = displayCutout != null ? displayCutout.toString() : null;
        DisplayCutout displayCutout2 = windowInsets.getDisplayCutout();
        String string2 = displayCutout2 != null ? displayCutout2.toString() : null;
        Context context = getContext();
        Integer numValueOf = (context == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null) ? null : Integer.valueOf(configuration.orientation);
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("leftInset:", i, iIntValue, " rightInset:", "  rootWindowInsets.displayCutout:");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, string, " windowInsets.displayCutout:", string2, " currentRotation:");
        sbM.append(numValueOf);
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, sbM.toString(), null, 8);
        applyMargins();
        this.previousInsets = new WindowInsets(windowInsets);
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object parent = getParent();
        if (!(parent instanceof View) || ((View) parent).getId() == 16908290) {
            ComposeInitializer.INSTANCE.onAttachedToWindow(this, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Object parent = getParent();
        if (!(parent instanceof View) || ((View) parent).getId() == 16908290) {
            ComposeInitializer.INSTANCE.onDetachedFromWindow(this);
        }
    }

    public final void setLayoutInsetsController(LayoutInsetsController layoutInsetsController) {
        this.layoutInsetsController = layoutInsetsController;
    }

    public final void setWindowRootViewKeyEventHandler(WindowRootViewKeyEventHandler windowRootViewKeyEventHandler) {
        this.windowRootViewKeyEventHandler = windowRootViewKeyEventHandler;
    }
}
