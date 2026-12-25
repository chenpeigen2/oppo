package com.coui.appcompat.panel;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIPanelAdjustResizeHelperAfterR extends COUIAbsPanelAdjustResizeHelper {
    private static final float DEFAULT_SPRING_BOUNCE = 0.0f;
    private static final float DEFAULT_SPRING_RESPONSE = 0.3f;
    private static final String TAG = "AdjustResizeAfterR";
    private int mAnimMaxMargin;
    private int mAnimStartBottomMargin;
    private int mAnimStartOffset;
    private int mAnimStartPaddingBottom;
    private int mAnimTargetBottomMargin;
    private int mAnimTargetOffset;
    private int mAnimTargetPaddingBottom;
    private View mLastBottomDesignSheetOrPanelContentLayout;
    private View mLastCouiPanelContentLayout;
    private COUISpringAnimation mOffsetSpringAnimation;
    private FloatValueHolder mOffsetValueHolder;
    private int mWindowType = 2;
    private int mCurrentKeyboardHeight = 0;
    private int mBottomMarginOfDesignBottomSheet = 0;

    private void doMarginBottomAnim(int i, int i2, int i3) {
        this.mAnimMaxMargin = i;
        this.mAnimStartOffset = i2;
        this.mAnimTargetOffset = i3;
        int paddingBottom = this.mLastCouiPanelContentLayout.getPaddingBottom();
        int iMax = Math.max(0, i2 - paddingBottom);
        int iMin = Math.min(i3, i);
        int iMax2 = Math.max(i3 - i, 0);
        this.mAnimStartBottomMargin = iMax;
        this.mAnimStartPaddingBottom = paddingBottom;
        this.mAnimTargetBottomMargin = iMin;
        this.mAnimTargetPaddingBottom = iMax2;
        FloatValueHolder floatValueHolder = this.mOffsetValueHolder;
        if (floatValueHolder == null) {
            this.mOffsetValueHolder = new FloatValueHolder(i2);
        } else {
            floatValueHolder.setValue(i2);
        }
        COUISpringAnimation cOUISpringAnimation = this.mOffsetSpringAnimation;
        if (cOUISpringAnimation == null) {
            COUISpringAnimation cOUISpringAnimation2 = (COUISpringAnimation) new COUISpringAnimation(this.mOffsetValueHolder).setSpring(new COUISpringForce(i3).setBounce(0.0f).setResponse(0.3f)).setStartValue(i2);
            this.mOffsetSpringAnimation = cOUISpringAnimation2;
            COUIPanelAdjustResizeHelperAfterR$$ExternalSyntheticLambda0 cOUIPanelAdjustResizeHelperAfterR$$ExternalSyntheticLambda0 = new COUIPanelAdjustResizeHelperAfterR$$ExternalSyntheticLambda0();
            cOUIPanelAdjustResizeHelperAfterR$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation2.addUpdateListener(cOUIPanelAdjustResizeHelperAfterR$$ExternalSyntheticLambda0);
        } else {
            cOUISpringAnimation.setStartValue(i2);
            this.mOffsetSpringAnimation.getSpring().setFinalPosition(i3);
            this.mAnimStartOffset = i2;
            this.mAnimTargetOffset = i3;
        }
        COUISpringAnimation cOUISpringAnimation3 = this.mOffsetSpringAnimation;
        if (cOUISpringAnimation3.mRunning) {
            return;
        }
        cOUISpringAnimation3.start();
    }

    private int getCurrentBottomMargin(View view) {
        if (view == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        return 0;
    }

    private int getCurrentBottomOffset(View view, View view2) {
        FloatValueHolder floatValueHolder;
        COUISpringAnimation cOUISpringAnimation = this.mOffsetSpringAnimation;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning && (floatValueHolder = this.mOffsetValueHolder) != null) {
            return (int) floatValueHolder.getValue();
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return view2.getPaddingBottom() + (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doMarginBottomAnim$0(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        View view = this.mLastCouiPanelContentLayout;
        View view2 = this.mLastBottomDesignSheetOrPanelContentLayout;
        if (view2 == null || view == null) {
            return;
        }
        int i = this.mAnimTargetOffset;
        int i2 = this.mAnimStartOffset;
        float fMax = i != i2 ? Math.max(0.0f, Math.min(1.0f, (f - i2) / (i - i2))) : 1.0f;
        int iMax = Math.max(0, Math.min(this.mAnimStartBottomMargin + ((int) ((this.mAnimTargetBottomMargin - r6) * fMax)), this.mAnimMaxMargin));
        view.setPadding(0, 0, 0, Math.max(0, this.mAnimStartPaddingBottom + ((int) ((this.mAnimTargetPaddingBottom - r1) * fMax))));
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iMax;
            view2.setLayoutParams(layoutParams);
        }
    }

    private void resetPaddingAndMargin() {
        View view = this.mLastBottomDesignSheetOrPanelContentLayout;
        if (view != null) {
            if (this.mAnimTargetPaddingBottom == 0 && this.mAnimTargetBottomMargin == 0) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.mBottomMarginOfDesignBottomSheet;
                this.mLastBottomDesignSheetOrPanelContentLayout.setLayoutParams(layoutParams);
            }
            View view2 = this.mLastCouiPanelContentLayout;
            if (view2 != null) {
                view2.setPadding(0, 0, 0, 0);
            }
        }
    }

    private void setMarginBottomTo(View view, int i, WindowInsets windowInsets, View view2) {
        COUISpringAnimation cOUISpringAnimation;
        int i2;
        if (view != null) {
            View viewFindViewById = view2.findViewById(R.id.coui_panel_content_layout);
            if (viewFindViewById == null) {
                Log.e(TAG, "couiPanelContentLayout is null");
                return;
            }
            int measuredHeight = view2.getMeasuredHeight();
            int measuredHeight2 = view.getMeasuredHeight() - viewFindViewById.getPaddingBottom();
            if (i > measuredHeight * 0.9f) {
                Log.e(TAG, "KeyboardHeight > availableHeight * 0.9f, so not elevated");
                return;
            }
            Context context = view.getContext();
            View viewFindViewById2 = view2.findViewById(R.id.design_bottom_sheet);
            this.mBottomMarginOfDesignBottomSheet = COUIPanelMultiWindowUtils.getPanelMarginBottom(context, context.getResources().getConfiguration(), windowInsets, viewFindViewById2 instanceof COUIPanelPercentFrameLayout ? ((COUIPanelPercentFrameLayout) viewFindViewById2).isIsHandlePanel() : false, isCouiPanelEdgeToEdgeEnable());
            int iMax = Math.max(i > 0 ? (measuredHeight <= 0 || measuredHeight2 <= 0 || (i2 = measuredHeight2 + i) <= measuredHeight) ? i : i - (i2 - measuredHeight) : getCurrentBottomMargin(view), this.mBottomMarginOfDesignBottomSheet);
            if (i == 0) {
                i = this.mBottomMarginOfDesignBottomSheet;
            }
            int currentBottomOffset = getCurrentBottomOffset(view, viewFindViewById);
            if (currentBottomOffset == i && this.mLastBottomDesignSheetOrPanelContentLayout == view && this.mLastCouiPanelContentLayout == viewFindViewById && ((cOUISpringAnimation = this.mOffsetSpringAnimation) == null || !cOUISpringAnimation.mRunning)) {
                Log.w(TAG, "currentBottomOffset == targetBottomOffset, skip animation");
                return;
            }
            this.mLastBottomDesignSheetOrPanelContentLayout = view;
            this.mLastCouiPanelContentLayout = viewFindViewById;
            COUISpringAnimation cOUISpringAnimation2 = this.mOffsetSpringAnimation;
            if (cOUISpringAnimation2 == null || !cOUISpringAnimation2.mRunning) {
                doMarginBottomAnim(iMax, currentBottomOffset, i);
                return;
            }
            FloatValueHolder floatValueHolder = this.mOffsetValueHolder;
            int value = (int) (floatValueHolder != null ? floatValueHolder.getValue() : currentBottomOffset);
            this.mAnimMaxMargin = iMax;
            this.mAnimStartOffset = value;
            this.mAnimTargetOffset = i;
            this.mAnimStartBottomMargin = getCurrentBottomMargin(view);
            this.mAnimStartPaddingBottom = viewFindViewById.getPaddingBottom();
            this.mAnimTargetBottomMargin = Math.min(i, iMax);
            this.mAnimTargetPaddingBottom = Math.max(i - iMax, 0);
            FloatValueHolder floatValueHolder2 = this.mOffsetValueHolder;
            if (floatValueHolder2 != null) {
                floatValueHolder2.setValue(value);
            }
            this.mOffsetSpringAnimation.animateToFinalPosition(i);
        }
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void adjustResize(Context context, ViewGroup viewGroup, WindowInsets windowInsets, View view, boolean z) {
        if (z) {
            int iMax = Math.max(0, windowInsets.getInsets(WindowInsets.Type.ime()).bottom - windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom);
            if (iMax == this.mCurrentKeyboardHeight) {
                RecordingInputConnection$$ExternalSyntheticOutline0.m(iMax, "keyboardHeight is the same size, keyboardHeight :", TAG);
            } else {
                this.mCurrentKeyboardHeight = iMax;
                setMarginBottomTo(viewGroup, iMax, windowInsets, view);
            }
        }
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public int getMarginBottomValue() {
        return -1;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public int getPaddingBottomOffset() {
        return -1;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public float getTranslateOffset() {
        return -1.0f;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public int getWindowType() {
        return this.mWindowType;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void recoveryScrollingParentViewPaddingBottom(COUIPanelContentLayout cOUIPanelContentLayout) {
        if (cOUIPanelContentLayout != null) {
            cOUIPanelContentLayout.setPadding(0, 0, 0, 0);
        }
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public boolean releaseData() {
        resetInnerStatus();
        COUISpringAnimation cOUISpringAnimation = this.mOffsetSpringAnimation;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
            this.mOffsetSpringAnimation = null;
        }
        this.mOffsetValueHolder = null;
        resetPaddingAndMargin();
        this.mCurrentKeyboardHeight = 0;
        this.mBottomMarginOfDesignBottomSheet = 0;
        this.mLastBottomDesignSheetOrPanelContentLayout = null;
        this.mLastCouiPanelContentLayout = null;
        return true;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void resetInnerStatus() {
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void setIgnoreHideKeyboardAnim(boolean z) {
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void setWindowType(int i) {
        this.mWindowType = i;
    }
}
