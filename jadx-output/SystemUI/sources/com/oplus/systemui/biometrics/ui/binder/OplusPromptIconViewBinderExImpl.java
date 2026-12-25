package com.oplus.systemui.biometrics.ui.binder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.biometrics.ui.binder.OplusPromptIconViewBinderEx;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import kotlin.collections.CollectionsKt__CollectionsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPromptIconViewBinderExImpl extends OplusPromptIconViewBinderEx {
    public static final Companion Companion = new Companion();
    public float cachedButtonCornerRadius;
    public int cachedButtonMarginEnd;
    public int cachedButtonMarginStart;
    private TextView cachedCancel;
    private TextView cachedFallback;
    private TextView cachedNegative;
    public int cachedPanelWidth;
    private TextView cachedUseCredential;
    private TextView cachedUsePattern;
    private final Context context;
    private Resources subDisplayResources;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusPromptIconViewBinderExImpl(Context context) {
        this.context = context;
        Object systemService = context.getSystemService((Class<Object>) WindowManager.class);
        if (systemService != null) {
            this.windowManager = (WindowManager) systemService;
        } else {
            Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
            throw null;
        }
    }

    @Override // com.android.systemui.biometrics.ui.binder.OplusPromptIconViewBinderEx
    public void applySubDisplayBiometricIconLayout(ConstraintSet constraintSet, boolean z) throws Resources.NotFoundException {
        Resources resources = this.subDisplayResources;
        if (resources == null) {
            resources = this.context.getResources();
        }
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.oplus_sub_auth_biometric_icon_size);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.oplus_sub_auth_biometric_indicator_horizontal_margin);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.oplus_sub_auth_biometric_icon_bottom_target);
        int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.oplus_sub_auth_biometric_icon_indicator_gap);
        int dimensionPixelSize5 = resources.getDimensionPixelSize(R.dimen.oplus_sub_auth_biometric_content_icon_gap);
        constraintSet.constrainWidth(R.id.biometric_icon, dimensionPixelSize);
        constraintSet.constrainHeight(R.id.biometric_icon, dimensionPixelSize);
        constraintSet.connect(R.id.indicator, 6, 0, 6, dimensionPixelSize2);
        constraintSet.connect(R.id.indicator, 7, 0, 7, dimensionPixelSize2);
        constraintSet.connect(R.id.indicator, 4, 0, 4);
        constraintSet.clear(R.id.scrollView, 4);
        if (!z) {
            constraintSet.clear(R.id.indicator, 3);
            constraintSet.connect(R.id.scrollView, 4, R.id.bottomGuideline, 3);
            return;
        }
        constraintSet.clear(R.id.biometric_icon, 3);
        constraintSet.clear(R.id.biometric_icon, 4);
        constraintSet.connect(R.id.biometric_icon, 4, 0, 4, dimensionPixelSize3);
        constraintSet.clear(R.id.indicator, 3);
        constraintSet.connect(R.id.indicator, 3, R.id.biometric_icon, 4, dimensionPixelSize4);
        constraintSet.connect(R.id.indicator, 4, 0, 4);
        constraintSet.setVerticalBias(R.id.indicator, 0.0f);
        constraintSet.connect(R.id.biometric_icon, 6, 0, 6);
        constraintSet.connect(R.id.biometric_icon, 7, 0, 7);
        constraintSet.connect(R.id.scrollView, 4, R.id.biometric_icon, 3, dimensionPixelSize5);
        constraintSet.connect(R.id.tv_info, 4, R.id.biometric_icon, 3, dimensionPixelSize5);
        constraintSet.setVerticalBias(R.id.tv_info, 0.0f);
    }

    @Override // com.android.systemui.biometrics.ui.binder.OplusPromptIconViewBinderEx
    public void applySubDisplayToolbarLayout(ConstraintSet constraintSet, int i, View view) {
        int width;
        TextView textView;
        if (this.subDisplayResources == null) {
            this.subDisplayResources = view != null ? view.getResources() : null;
        }
        Resources resources = this.subDisplayResources;
        if (resources == null) {
            resources = this.context.getResources();
        }
        constraintSet.setGuidelineBegin(R.id.topGuideline, resources.getDimensionPixelSize(R.dimen.oplus_sub_auth_biometric_panel_top));
        constraintSet.clear(R.id.button_bar, 4);
        constraintSet.connect(R.id.button_bar, 3, R.id.topGuideline, 3);
        constraintSet.connect(R.id.button_bar, 4, R.id.scrollView, 3);
        constraintSet.connect(R.id.button_bar, 6, R.id.panel, 6);
        constraintSet.connect(R.id.button_bar, 7, R.id.panel, 7);
        constraintSet.constrainWidth(R.id.button_bar, 0);
        constraintSet.setVisibility(R.id.button_bar, 0);
        constraintSet.clear(R.id.scrollView, 3);
        constraintSet.connect(R.id.scrollView, 3, R.id.button_bar, 4);
        if (view != null) {
            TextView textView2 = this.cachedCancel;
            if ((textView2 != null ? textView2.getParent() : null) != view) {
                this.cachedPanelWidth = 0;
                this.cachedCancel = (TextView) view.findViewById(R.id.button_cancel);
                this.cachedNegative = (TextView) view.findViewById(R.id.button_negative);
                this.cachedFallback = (TextView) view.findViewById(R.id.button_fallback);
                this.cachedUseCredential = (TextView) view.findViewById(R.id.button_use_credential);
                this.cachedUsePattern = (TextView) view.findViewById(R.id.button_use_pattern);
                TextView textView3 = this.cachedCancel;
                ViewGroup.LayoutParams layoutParams = textView3 != null ? textView3.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                this.cachedButtonMarginStart = marginLayoutParams != null ? marginLayoutParams.getMarginStart() : 0;
                TextView textView4 = this.cachedNegative;
                ViewGroup.LayoutParams layoutParams2 = textView4 != null ? textView4.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                this.cachedButtonMarginEnd = marginLayoutParams2 != null ? marginLayoutParams2.getMarginEnd() : 0;
            }
            if (view.getWidth() > 0) {
                width = view.getWidth();
                this.cachedPanelWidth = width;
            } else {
                width = this.cachedPanelWidth;
                if (width <= 0) {
                    width = view.getResources().getDisplayMetrics().widthPixels;
                }
            }
            int i2 = ((width - this.cachedButtonMarginStart) - this.cachedButtonMarginEnd) / 2;
            this.cachedButtonCornerRadius = resources.getDimension(R.dimen.oplus_sub_auth_panel_corner_radius);
            for (TextView textView5 : CollectionsKt__CollectionsKt.listOf((Object[]) new TextView[]{this.cachedCancel, this.cachedNegative, this.cachedFallback, this.cachedUseCredential, this.cachedUsePattern})) {
                if (textView5 != null) {
                    textView5.setSelected(true);
                    textView5.setMaxWidth(i2);
                    textView5.setOutlineProvider(new ViewOutlineProvider() { // from class: com.oplus.systemui.biometrics.ui.binder.OplusPromptIconViewBinderExImpl$applySubDisplayToolbarLayout$1$1$1$1
                        @Override // android.view.ViewOutlineProvider
                        public final void getOutline(View view2, Outline outline) {
                            outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), this.this$0.cachedButtonCornerRadius);
                        }
                    });
                    textView5.setClipToOutline(true);
                }
            }
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup == null || (textView = (TextView) viewGroup.findViewById(R.id.indicator)) == null) {
                return;
            }
            textView.setSelected(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.biometrics.ui.binder.OplusPromptIconViewBinderEx
    public void bindSubDisplayTitle(View view, CharSequence charSequence, CharSequence charSequence2, TextView textView, TextView textView2, TextView textView3) {
        TextView textView4;
        boolean z = view instanceof ViewGroup;
        int i = 0;
        if (z) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getId() == R.id.tv_info) {
                    if (!(childAt instanceof TextView)) {
                        childAt = null;
                    }
                    textView4 = (TextView) childAt;
                }
            }
            textView4 = null;
        } else {
            textView4 = null;
        }
        if (textView4 == null) {
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.context.getString(R.string.sub_biometric_title);
            charSequence.getClass();
        }
        textView4.setText(charSequence);
        textView4.setVisibility(0);
        textView4.setSelected(true);
        if (z) {
            ViewGroup viewGroup2 = (ViewGroup) view;
            int childCount2 = viewGroup2.getChildCount();
            while (true) {
                if (i >= childCount2) {
                    break;
                }
                View childAt2 = viewGroup2.getChildAt(i);
                if (childAt2.getId() == R.id.tv_description) {
                    textView = childAt2 instanceof TextView ? childAt2 : null;
                } else {
                    i++;
                }
            }
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
        textView.setVisibility(8);
        textView2.setVisibility(8);
        textView3.setVisibility(8);
    }

    @Override // com.android.systemui.biometrics.ui.binder.OplusPromptIconViewBinderEx
    public int getFingerIconMarginBottom(Rect rect) {
        return KeyguardFingerprintUtils.INSTANCE.getIconMarginBottom() - 108;
    }

    @Override // com.android.systemui.biometrics.ui.binder.OplusPromptIconViewBinderEx
    public int getFingerprintErrorNotMatchStr() {
        return R.string.oplus_biometric_auth_dialog_finger_fail_continue_or_input_password;
    }

    @Override // com.android.systemui.biometrics.ui.binder.OplusPromptIconViewBinderEx
    public int getHelpForSuccessfulAuthentication() {
        return R.string.oplus_biometric_dialog_continue_with_face;
    }

    @Override // com.android.systemui.biometrics.ui.binder.OplusPromptIconViewBinderEx
    public int getMoreStr() {
        return R.string.oplus_biometric_auth_dialog_btn_more;
    }

    @Override // com.android.systemui.biometrics.ui.binder.OplusPromptIconViewBinderEx
    public final int getSfpsFingerIconMarginBottom(int i) {
        int i2 = this.windowManager.getMaximumWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.navigationBars()).bottom;
        return i2 > 100 ? i + i2 + 23 : i + i2 + 76;
    }

    @Override // com.android.systemui.biometrics.ui.binder.OplusPromptIconViewBinderEx
    public int getUseFingerPrintInsteadStr() {
        return R.string.oplus_biometric_auth_dialog_face_fail_pls_use_other_methods_to_verify;
    }

    public final WindowManager getWindowManager() {
        return this.windowManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.biometrics.ui.binder.OplusPromptIconViewBinderEx
    public void hideSubDisplayTitle(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getId() == R.id.tv_info) {
                    textView = childAt instanceof TextView ? childAt : null;
                } else {
                    i++;
                }
            }
        }
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Override // com.android.systemui.biometrics.ui.binder.OplusPromptIconViewBinderEx
    public void setIndicatorPositon(ConstraintSet constraintSet, int i) {
        constraintSet.clear(R.id.indicator, 3);
        constraintSet.clear(R.id.indicator, 4);
        if (i >= 500) {
            constraintSet.connect(R.id.indicator, 3, R.id.biometric_icon, 4, 89);
        } else {
            constraintSet.connect(R.id.indicator, 4, R.id.biometric_icon, 3, 16);
        }
    }
}
