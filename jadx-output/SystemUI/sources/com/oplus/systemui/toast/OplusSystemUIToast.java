package com.oplus.systemui.toast;

import android.animation.Animator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.plugins.ToastPlugin;
import com.oplus.systemui.common.helper.ResponsiveUIModelHelper;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSystemUIToast implements ToastPlugin.Toast {
    public final Context mContext;
    public int mDefaultGravity;
    public int mDefaultY;
    public final boolean mHasIcon;
    public final ImageView mIconView;
    public final Animator mInAnimator;
    public final LayoutInflater mLayoutInflater;
    public final Animator mOutAnimator;
    public final ToastPlugin.Toast mPluginToast;
    public int mSubDefaultY;
    public int mSubIconSize;
    public final CharSequence mText;
    public final TextView mTextView;
    public final OplusToastBlurHelper mToastBlurHelper;
    public final boolean mToastMotionBlurEnabled;
    public final View mToastView;
    public final OplusToastContainer mToastcontainer;
    public final ResponsiveUIModelHelper mUiModelHelper;

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:31:0x011c
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Removed duplicated region for block: B:34:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OplusSystemUIToast(android.content.Context r6, java.lang.CharSequence r7, com.android.systemui.plugins.ToastPlugin.Toast r8, java.lang.String r9, int r10, int r11, com.oplus.systemui.common.helper.ResponsiveUIModelHelper r12, com.oplus.systemui.toast.OplusToastBlurHelper r13) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.toast.OplusSystemUIToast.<init>(android.content.Context, java.lang.CharSequence, com.android.systemui.plugins.ToastPlugin$Toast, java.lang.String, int, int, com.oplus.systemui.common.helper.ResponsiveUIModelHelper, com.oplus.systemui.toast.OplusToastBlurHelper):void");
    }

    private void setTextParams(boolean z) throws Resources.NotFoundException {
        if (z) {
            this.mSubDefaultY = this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_toast_min_height);
            if (this.mHasIcon && this.mIconView != null) {
                int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_sub_toast_padding_between_icon_text);
                int dimensionPixelSize2 = this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_sub_toast_icon_size);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mIconView.getLayoutParams();
                layoutParams.setMarginsRelative(0, 0, dimensionPixelSize, 0);
                layoutParams.width = dimensionPixelSize2;
                layoutParams.height = dimensionPixelSize2;
                this.mIconView.setLayoutParams(layoutParams);
            }
            OplusToastContainer oplusToastContainer = this.mToastcontainer;
            if (oplusToastContainer != null) {
                oplusToastContainer.setMinimumHeight(this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_sub_toast_min_height));
            }
            this.mTextView.setTextColor(this.mContext.getColor(R.color.oplus_sub_toast_text_color));
        }
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @NonNull
    public Integer getGravity() {
        if (isPluginToast$1()) {
            ToastPlugin.Toast toast = this.mPluginToast;
            if (toast.getGravity() != null) {
                return toast.getGravity();
            }
        }
        return Integer.valueOf(this.mDefaultGravity);
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @NonNull
    public Integer getHorizontalMargin() {
        if (isPluginToast$1()) {
            ToastPlugin.Toast toast = this.mPluginToast;
            if (toast.getHorizontalMargin() != null) {
                return toast.getHorizontalMargin();
            }
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @Nullable
    public Animator getInAnimation() {
        return this.mInAnimator;
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @Nullable
    public Animator getOutAnimation() {
        return this.mOutAnimator;
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @NonNull
    public Integer getVerticalMargin() {
        if (isPluginToast$1()) {
            ToastPlugin.Toast toast = this.mPluginToast;
            if (toast.getVerticalMargin() != null) {
                return toast.getVerticalMargin();
            }
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @NonNull
    public View getView() {
        return this.mToastView;
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @NonNull
    public Integer getXOffset() {
        if (isPluginToast$1()) {
            ToastPlugin.Toast toast = this.mPluginToast;
            if (toast.getXOffset() != null) {
                return toast.getXOffset();
            }
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @NonNull
    public Integer getYOffset() {
        int i;
        if (DeviceStateController.getInstance().isOpenOrHalfOpen()) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isFoldRemapDisabled()) {
                return Integer.valueOf(this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_toast_wm_offset_y));
            }
        }
        FeatureOption.INSTANCE.getClass();
        boolean zIsTablet = FeatureOption.isTablet();
        Context context = this.mContext;
        return zIsTablet ? Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.oplus_toast_wm_offset_pad_y)) : (!OplusSubDisplayUtils.Companion.getInstance(context).getBaseSubDisplayShow() || (i = this.mSubDefaultY) <= 0) ? Integer.valueOf(this.mDefaultY) : Integer.valueOf(i);
    }

    public final boolean isPluginToast$1() {
        return this.mPluginToast != null;
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    public final void onOrientationChange(int i) {
        ToastPlugin.Toast toast = this.mPluginToast;
        if (toast != null) {
            toast.onOrientationChange(i);
        }
        Context context = this.mContext;
        if (2 == i) {
            this.mDefaultY = context.getResources().getDimensionPixelSize(R.dimen.oplus_toast_wm_offset_landscape);
        } else {
            this.mDefaultY = context.getResources().getDimensionPixelSize(17105863) - this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_toast_wm_offset_bottom);
        }
        this.mDefaultGravity = this.mContext.getResources().getInteger(android.R.integer.leanback_setup_alpha_activity_out_bkg_delay);
    }

    public final void setTextViewMaxSize() throws Resources.NotFoundException {
        int dimensionPixelSize;
        if (this.mTextView == null) {
            return;
        }
        boolean baseSubDisplayShow = OplusSubDisplayUtils.Companion.getInstance(this.mContext).getBaseSubDisplayShow();
        int dimensionPixelSize2 = this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_toast_padding_start);
        int dimensionPixelSize3 = this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_toast_padding_end);
        int dimensionPixelSize4 = this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_toast_padding_between_icon_text) + this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_toast_icon_size);
        this.mSubIconSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_toast_padding_between_icon_text) + this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_sub_toast_icon_size);
        int dimensionPixelSize5 = this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_sub_toast_margin_width);
        int toastMaxWidth = this.mUiModelHelper.getToastMaxWidth();
        boolean z = this.mHasIcon;
        if (z) {
            if (baseSubDisplayShow) {
                dimensionPixelSize = ((toastMaxWidth - (this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_sub_toast_padding_width) * 2)) - (dimensionPixelSize5 * 2)) - this.mSubIconSize;
            } else {
                toastMaxWidth = (toastMaxWidth - dimensionPixelSize2) - dimensionPixelSize4;
                dimensionPixelSize = toastMaxWidth - dimensionPixelSize3;
            }
        } else if (baseSubDisplayShow) {
            dimensionPixelSize = (toastMaxWidth - (this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_sub_toast_no_icon_padding_width) * 2)) - (dimensionPixelSize5 * 2);
        } else {
            dimensionPixelSize3 *= 2;
            dimensionPixelSize = toastMaxWidth - dimensionPixelSize3;
        }
        if (dimensionPixelSize <= 0) {
            dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.oplus_toast_text_view_has_icon_max_single_width);
        }
        this.mTextView.setMaxWidth(dimensionPixelSize);
        this.mTextView.setText(this.mText);
        TextView textView = this.mTextView;
        if (z) {
            textView.measure(View.MeasureSpec.makeMeasureSpec(Integer.MIN_VALUE, textView.getMaxWidth()), 0);
            if (textView.getLineCount() >= 2) {
                textView.setMaxWidth(dimensionPixelSize);
            }
        }
        setTextParams(baseSubDisplayShow);
    }

    public final void startInAnimation() {
        if (getInAnimation() != null || getOutAnimation() != null) {
            View view = this.mToastView;
            if (view instanceof OplusToastLayout) {
                OplusToastLayout oplusToastLayout = (OplusToastLayout) view;
                OplusSystemUIToast$$ExternalSyntheticLambda0 oplusSystemUIToast$$ExternalSyntheticLambda0 = new OplusSystemUIToast$$ExternalSyntheticLambda0(0);
                oplusSystemUIToast$$ExternalSyntheticLambda0.f$0 = this;
                oplusSystemUIToast$$ExternalSyntheticLambda0.f$1 = oplusToastLayout;
                VarHandle.storeStoreFence();
                oplusToastLayout.setVisibilityChangedListener(oplusSystemUIToast$$ExternalSyntheticLambda0);
                OplusSystemUIToast$$ExternalSyntheticLambda0 oplusSystemUIToast$$ExternalSyntheticLambda02 = new OplusSystemUIToast$$ExternalSyntheticLambda0(1);
                oplusSystemUIToast$$ExternalSyntheticLambda02.f$0 = this;
                oplusSystemUIToast$$ExternalSyntheticLambda02.f$1 = oplusToastLayout;
                VarHandle.storeStoreFence();
                oplusToastLayout.mMotionBlurEnable = this.mToastMotionBlurEnabled;
                oplusToastLayout.mDrawableShowListener = oplusSystemUIToast$$ExternalSyntheticLambda02;
                return;
            }
        }
        Animator animator = this.mInAnimator;
        if (animator != null) {
            animator.start();
        }
    }
}
