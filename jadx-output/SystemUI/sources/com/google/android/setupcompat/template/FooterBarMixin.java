package com.google.android.setupcompat.template;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.PersistableBundle;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.car.app.navigation.model.Maneuver;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.google.android.material.button.MaterialButton;
import com.google.android.setupcompat.PartnerCustomizationLayout;
import com.google.android.setupcompat.R$styleable;
import com.google.android.setupcompat.internal.FooterButtonPartnerConfig;
import com.google.android.setupcompat.internal.Preconditions;
import com.google.android.setupcompat.logging.CustomEvent;
import com.google.android.setupcompat.logging.LoggingObserver;
import com.google.android.setupcompat.logging.internal.FooterBarMixinMetrics;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.template.FooterButton;
import com.google.android.setupcompat.util.FocusIndicatorDrawable;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupcompat.view.ButtonBarLayout;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Optional;
import java.util.WeakHashMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class FooterBarMixin implements Mixin {
    public static final Logger LOG = new Logger("FooterBarMixin");
    final boolean applyDynamicColor;
    final boolean applyPartnerResources;
    public LinearLayout buttonContainer;
    public int containerVisibility;
    public final Context context;
    int defaultPadding;
    public boolean downButtonEnable;
    int footerBarButtonMiddleSpacing;
    int footerBarButtonStackMiddleSpacing;
    public boolean footerBarHiddenByIme;
    public int footerBarPaddingBottom;
    int footerBarPaddingEnd;
    int footerBarPaddingStart;
    public int footerBarPaddingTop;
    public final int footerBarPrimaryBackgroundColor;
    public final int footerBarPrimaryButtonDisabledTextColor;
    public final int footerBarPrimaryButtonEnabledTextColor;
    public final int footerBarSecondaryBackgroundColor;
    public final int footerBarSecondaryButtonDisabledTextColor;
    public final int footerBarSecondaryButtonEnabledTextColor;
    final boolean footerButtonAlignEnd;
    public final ViewStub footerStub;
    public String hostFragmentName;
    public String hostFragmentTag;
    public AnonymousClass2 imeVisibilityGuard;
    public final int landMiddleHorizontalSpacing;
    public final FooterBarMixinMetrics metrics;
    public int originalFooterVisibility;
    public FooterButton primaryButton;
    public int primaryButtonId;
    public FooterButtonPartnerConfig primaryButtonPartnerConfigForTesting;
    public FooterButton secondaryButton;
    public int secondaryButtonId;
    public FooterButtonPartnerConfig secondaryButtonPartnerConfigForTesting;
    public FooterButton tertiaryButton;
    public int tertiaryButtonId;
    public FooterButtonPartnerConfig tertiaryButtonPartnerConfigForTesting;
    final boolean useFullDynamicColor;
    public int windowInsetLeft = 0;
    public int windowInsetRight = 0;
    public boolean removeFooterBarWhenEmpty = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupcompat.template.FooterBarMixin$1, reason: invalid class name */
    public final class AnonymousClass1 implements FooterButton.OnButtonEventListener {
        public /* synthetic */ FooterBarMixin this$0;
        public /* synthetic */ int val$id;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupcompat.template.FooterBarMixin$2, reason: invalid class name */
    public final class AnonymousClass2 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ FooterBarMixin this$0;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            FooterBarMixin footerBarMixin = this.this$0;
            boolean z = footerBarMixin.footerBarHiddenByIme;
            LinearLayout linearLayout = footerBarMixin.buttonContainer;
            if (z) {
                if (linearLayout.getVisibility() == 8) {
                    return true;
                }
                this.this$0.buttonContainer.setVisibility(8);
                return false;
            }
            if (linearLayout.getViewTreeObserver().isAlive()) {
                this.this$0.buttonContainer.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            this.this$0.imeVisibilityGuard = null;
            return true;
        }
    }

    /* renamed from: $r8$lambda$760sbrsygVk-tjbFNAunfy9bvH0, reason: not valid java name */
    public static void m8964$r8$lambda$760sbrsygVktjbFNAunfy9bvH0(FooterBarMixin footerBarMixin) throws Resources.NotFoundException {
        int measuredWidth = (footerBarMixin.buttonContainer.getMeasuredWidth() - footerBarMixin.windowInsetLeft) - footerBarMixin.windowInsetRight;
        Button primaryButtonView = footerBarMixin.getPrimaryButtonView();
        Button secondaryButtonView = footerBarMixin.getSecondaryButtonView();
        Button tertiaryButtonView = footerBarMixin.getTertiaryButtonView();
        if (footerBarMixin.context.getResources().getBoolean(R.bool.sucTwoPaneLayoutStyle)) {
            measuredWidth /= 2;
            footerBarMixin.buttonContainer.setGravity(8388613);
        }
        PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(footerBarMixin.context);
        PartnerConfig partnerConfig = PartnerConfig.CONFIG_FOOTER_BUTTON_MIDDLE_SPACE;
        if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig)) {
            footerBarMixin.footerBarButtonMiddleSpacing = (int) PartnerConfigHelper.get(footerBarMixin.context).getDimension(footerBarMixin.context, partnerConfig, 0.0f);
        }
        int landMiddleHorizontalSpacing = (((measuredWidth - footerBarMixin.footerBarPaddingStart) - footerBarMixin.footerBarPaddingEnd) - footerBarMixin.footerBarButtonMiddleSpacing) - footerBarMixin.getLandMiddleHorizontalSpacing();
        int i = landMiddleHorizontalSpacing / 2;
        boolean z = tertiaryButtonView != null && tertiaryButtonView.getVisibility() == 0;
        Logger logger = LOG;
        logger.atDebug("isTertiaryButtonVisible=" + z);
        if (z && isBothButtons(primaryButtonView, secondaryButtonView)) {
            footerBarMixin.forceStackButtonInThreeButtonMode(primaryButtonView, secondaryButtonView, tertiaryButtonView, landMiddleHorizontalSpacing);
        } else if (!isBothButtons(primaryButtonView, secondaryButtonView)) {
            boolean z2 = primaryButtonView != null && secondaryButtonView == null;
            boolean z3 = (primaryButtonView == null || secondaryButtonView == null || secondaryButtonView.getVisibility() == 0) ? false : true;
            logger.atDebug("isPrimaryOnly=" + z2 + ", isPrimaryOnlyButSecondaryInvisible=" + z3);
            if (z2 || z3) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) primaryButtonView.getLayoutParams();
                if (layoutParams != null) {
                    if (footerBarMixin.downButtonEnable) {
                        footerBarMixin.setDownButtonForExpressiveStyle();
                    } else {
                        layoutParams.width = landMiddleHorizontalSpacing;
                    }
                    primaryButtonView.setLayoutParams(layoutParams);
                }
            } else {
                boolean z4 = secondaryButtonView != null && primaryButtonView == null;
                boolean z5 = (secondaryButtonView == null || primaryButtonView == null || primaryButtonView.getVisibility() == 0) ? false : true;
                logger.atDebug("isSecondaryOnly=" + z4 + ", isSecondaryOnlyButPrimaryInvisible=" + z5);
                if (z4 || z5) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) secondaryButtonView.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.width = landMiddleHorizontalSpacing;
                        secondaryButtonView.setLayoutParams(layoutParams2);
                    }
                } else {
                    logger.atInfo("There are no button visible in the footer bar.");
                }
            }
        } else if (!footerBarMixin.stackButtonIfTextOverFlow(primaryButtonView, secondaryButtonView, i, landMiddleHorizontalSpacing)) {
            int marginStart = ((landMiddleHorizontalSpacing - ((LinearLayout.LayoutParams) primaryButtonView.getLayoutParams()).getMarginStart()) - ((LinearLayout.LayoutParams) secondaryButtonView.getLayoutParams()).getMarginEnd()) / 2;
            setPrimaryButtonLayoutParams(primaryButtonView, marginStart, 0, Optional.of(Integer.valueOf(footerBarMixin.footerBarButtonMiddleSpacing / 2)));
            setSecondaryButtonLayoutParams(secondaryButtonView, marginStart, 0, Optional.of(Integer.valueOf(footerBarMixin.footerBarButtonMiddleSpacing / 2)));
        }
        footerBarMixin.buttonContainer.setVisibility(footerBarMixin.containerVisibility);
    }

    public FooterBarMixin(PartnerCustomizationLayout partnerCustomizationLayout, AttributeSet attributeSet, int i) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        XmlResourceParser xml;
        FooterBarMixinMetrics footerBarMixinMetrics = new FooterBarMixinMetrics();
        footerBarMixinMetrics.primaryButtonVisibility = "Unknown";
        footerBarMixinMetrics.secondaryButtonVisibility = "Unknown";
        footerBarMixinMetrics.tertiaryButtonVisibility = "Unknown";
        footerBarMixinMetrics.buttonClickOrder = new ArrayList();
        this.metrics = footerBarMixinMetrics;
        this.footerBarHiddenByIme = false;
        this.originalFooterVisibility = 0;
        Context context = partnerCustomizationLayout.getContext();
        this.context = context;
        this.footerStub = (ViewStub) partnerCustomizationLayout.findManagedViewById(R.id.suc_layout_footer);
        FooterButtonStyleUtils.defaultTextColor.clear();
        this.applyPartnerResources = partnerCustomizationLayout.shouldApplyPartnerResource();
        this.applyDynamicColor = partnerCustomizationLayout.shouldApplyDynamicColor();
        this.useFullDynamicColor = partnerCustomizationLayout.useFullDynamicColor();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SucFooterBarMixin, i, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(19, 0);
        this.defaultPadding = dimensionPixelSize;
        this.footerBarPaddingTop = typedArrayObtainStyledAttributes.getDimensionPixelSize(18, dimensionPixelSize);
        this.footerBarPaddingBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, this.defaultPadding);
        this.footerBarPaddingStart = typedArrayObtainStyledAttributes.getDimensionPixelSize(17, 0);
        this.footerBarPaddingEnd = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, 0);
        this.footerBarPrimaryBackgroundColor = typedArrayObtainStyledAttributes.getColor(20, 0);
        this.footerBarSecondaryBackgroundColor = typedArrayObtainStyledAttributes.getColor(24, 0);
        this.footerButtonAlignEnd = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.footerBarPrimaryButtonEnabledTextColor = typedArrayObtainStyledAttributes.getColor(23, 0);
        this.footerBarSecondaryButtonEnabledTextColor = typedArrayObtainStyledAttributes.getColor(27, 0);
        this.footerBarPrimaryButtonDisabledTextColor = typedArrayObtainStyledAttributes.getColor(22, 0);
        this.footerBarSecondaryButtonDisabledTextColor = typedArrayObtainStyledAttributes.getColor(26, 0);
        this.footerBarButtonMiddleSpacing = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        this.footerBarButtonStackMiddleSpacing = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        this.landMiddleHorizontalSpacing = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(21, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(25, 0);
        typedArrayObtainStyledAttributes.recycle();
        FooterButtonInflater footerButtonInflater = new FooterButtonInflater(context);
        if (resourceId2 != 0) {
            xml = footerButtonInflater.getResources().getXml(resourceId2);
            try {
                FooterButton footerButtonInflate = footerButtonInflater.inflate(xml);
                xml.close();
                setSecondaryButton(footerButtonInflate);
                footerBarMixinMetrics.secondaryButtonVisibility = footerBarMixinMetrics.secondaryButtonVisibility.equals("Unknown") ? "VisibleUsingXml" : footerBarMixinMetrics.secondaryButtonVisibility;
            } finally {
            }
        }
        if (resourceId != 0) {
            xml = footerButtonInflater.getResources().getXml(resourceId);
            try {
                FooterButton footerButtonInflate2 = footerButtonInflater.inflate(xml);
                xml.close();
                setPrimaryButton(footerButtonInflate2);
                footerBarMixinMetrics.primaryButtonVisibility = footerBarMixinMetrics.primaryButtonVisibility.equals("Unknown") ? "VisibleUsingXml" : footerBarMixinMetrics.primaryButtonVisibility;
            } finally {
            }
        }
    }

    public static PartnerConfig getDrawablePartnerConfig(int i) {
        switch (i) {
            case 1:
                return PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_ADD_ANOTHER;
            case 2:
                return PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_CANCEL;
            case 3:
                return PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_CLEAR;
            case 4:
                return PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_DONE;
            case 5:
                return PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_NEXT;
            case 6:
                return PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_OPT_IN;
            case 7:
                return PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_SKIP;
            case 8:
                return PartnerConfig.CONFIG_FOOTER_BUTTON_ICON_STOP;
            default:
                return null;
        }
    }

    private int getLandMiddleHorizontalSpacing() {
        PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(this.context);
        PartnerConfig partnerConfig = PartnerConfig.CONFIG_LAND_MIDDLE_HORIZONTAL_SPACING;
        boolean zIsPartnerConfigAvailable = partnerConfigHelper.isPartnerConfigAvailable(partnerConfig);
        int dimension = (int) PartnerConfigHelper.get(this.context).getDimension(this.context, partnerConfig, 0.0f);
        boolean z = this.context.getResources().getBoolean(R.bool.sucTwoPaneLayoutStyle) && zIsPartnerConfigAvailable;
        Locale locale = Locale.US;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("validLandMiddleHorizontalSpacing: ", dimension, ", configuredLandHorizontalSpacing: ", ", landMiddleHorizontalSpacing: ", z);
        int i = this.landMiddleHorizontalSpacing;
        sbM.append(i);
        LOG.atInfo(sbM.toString());
        if (z) {
            return (dimension - i) / 2;
        }
        return 0;
    }

    public static boolean isBothButtons(Button button, Button button2) {
        boolean z = button != null && button.getVisibility() == 0;
        boolean z2 = button2 != null && button2.getVisibility() == 0;
        LOG.atDebug("isPrimaryVisible=" + z + ", isSecondaryVisible=" + z2);
        return z && z2;
    }

    private void setDownButtonRadius(Button button) throws Resources.NotFoundException {
        float dimension = this.context.getResources().getDimension(R.dimen.suc_glif_expressive_down_button_radius);
        if (button != null) {
            if (button instanceof MaterialButton) {
                ((MaterialButton) button).setCornerRadius((int) dimension);
                return;
            }
            GradientDrawable gradientDrawable = FooterButtonStyleUtils.getGradientDrawable(button);
            if (gradientDrawable != null) {
                gradientDrawable.setCornerRadius(dimension);
            }
        }
    }

    private void setDownButtonStyle(Button button) throws Resources.NotFoundException {
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.suc_glif_expressive_down_button_width);
        int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R.dimen.suc_glif_expressive_down_button_height);
        if (button != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
            layoutParams.width = dimensionPixelSize;
            layoutParams.height = dimensionPixelSize2;
            button.setLayoutParams(layoutParams);
        }
        setDownButtonRadius(button);
    }

    public static void setPrimaryButtonLayoutParams(Button button, int i, int i2, Optional optional) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.width = i;
        layoutParams.bottomMargin = i2;
        FooterBarMixin$$ExternalSyntheticLambda0 footerBarMixin$$ExternalSyntheticLambda0 = new FooterBarMixin$$ExternalSyntheticLambda0(1);
        footerBarMixin$$ExternalSyntheticLambda0.f$0 = layoutParams;
        VarHandle.storeStoreFence();
        optional.ifPresent(footerBarMixin$$ExternalSyntheticLambda0);
        button.setLayoutParams(layoutParams);
    }

    public static void setSecondaryButtonLayoutParams(Button button, int i, int i2, Optional optional) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.width = i;
        layoutParams.topMargin = i2;
        FooterBarMixin$$ExternalSyntheticLambda0 footerBarMixin$$ExternalSyntheticLambda0 = new FooterBarMixin$$ExternalSyntheticLambda0(0);
        footerBarMixin$$ExternalSyntheticLambda0.f$0 = layoutParams;
        VarHandle.storeStoreFence();
        optional.ifPresent(footerBarMixin$$ExternalSyntheticLambda0);
        button.setLayoutParams(layoutParams);
    }

    public static void updateTextColorForButton(Button button, boolean z, int i) {
        if (z) {
            HashMap map = FooterButtonStyleUtils.defaultTextColor;
            if (i != 0) {
                button.setTextColor(ColorStateList.valueOf(i));
                return;
            }
            return;
        }
        HashMap map2 = FooterButtonStyleUtils.defaultTextColor;
        if (i != 0) {
            button.setTextColor(ColorStateList.valueOf(i));
        }
    }

    public final void applyFocusRingDrawable(int i, View view) {
        if (PartnerConfigHelper.isSuwUseFocusRingEnabled(this.context)) {
            view.setForeground(new FocusIndicatorDrawable.Builder(this.context).withColorInt(i).withCornerRadius(999).build());
        }
    }

    public final void autoSetButtonBarVisibility() {
        Button primaryButtonView = getPrimaryButtonView();
        Button secondaryButtonView = getSecondaryButtonView();
        int i = 0;
        boolean z = primaryButtonView != null && primaryButtonView.getVisibility() == 0;
        boolean z2 = secondaryButtonView != null && secondaryButtonView.getVisibility() == 0;
        LinearLayout linearLayout = this.buttonContainer;
        if (linearLayout != null) {
            if (!z && !z2) {
                i = this.removeFooterBarWhenEmpty ? 8 : 4;
            }
            linearLayout.setVisibility(i);
        }
    }

    public final void ensureFooterBarGuard() {
        LinearLayout linearLayout = this.buttonContainer;
        if (linearLayout == null || this.imeVisibilityGuard != null) {
            return;
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.imeVisibilityGuard = anonymousClass2;
        linearLayout.getViewTreeObserver().addOnPreDrawListener(this.imeVisibilityGuard);
    }

    public final LinearLayout ensureFooterInflated() {
        FooterBarMixin footerBarMixin;
        int dimension;
        if (this.buttonContainer != null) {
            footerBarMixin = this;
        } else {
            if (this.footerStub == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Footer stub is not found in this template");
                return null;
            }
            this.footerStub.setLayoutInflater(LayoutInflater.from(new ContextThemeWrapper(this.context, R.style.SucPartnerCustomizationButtonBar_Stackable)));
            this.footerStub.setLayoutResource(R.layout.suc_footer_button_bar);
            LinearLayout linearLayout = (LinearLayout) this.footerStub.inflate();
            this.buttonContainer = linearLayout;
            if (linearLayout == null) {
                footerBarMixin = this;
            } else {
                if (linearLayout.getId() == -1) {
                    linearLayout.setId(View.generateViewId());
                }
                footerBarMixin = this;
                footerBarMixin.updateFooterBarPadding(linearLayout, this.footerBarPaddingStart + this.windowInsetLeft, this.footerBarPaddingTop, this.footerBarPaddingEnd + this.windowInsetRight, this.footerBarPaddingBottom);
                if (footerBarMixin.isFooterButtonAlignedEnd()) {
                    linearLayout.setGravity(8388629);
                }
            }
            LinearLayout linearLayout2 = footerBarMixin.buttonContainer;
            if (linearLayout2 != null && footerBarMixin.applyPartnerResources) {
                if (!footerBarMixin.useFullDynamicColor) {
                    linearLayout2.setBackgroundColor(PartnerConfigHelper.get(footerBarMixin.context).getColor(footerBarMixin.context, PartnerConfig.CONFIG_FOOTER_BAR_BG_COLOR));
                }
                PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(footerBarMixin.context);
                PartnerConfig partnerConfig = PartnerConfig.CONFIG_FOOTER_BUTTON_PADDING_TOP;
                if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig)) {
                    footerBarMixin.footerBarPaddingTop = (int) PartnerConfigHelper.get(footerBarMixin.context).getDimension(footerBarMixin.context, partnerConfig, 0.0f);
                }
                PartnerConfigHelper partnerConfigHelper2 = PartnerConfigHelper.get(footerBarMixin.context);
                PartnerConfig partnerConfig2 = PartnerConfig.CONFIG_FOOTER_BUTTON_PADDING_BOTTOM;
                if (partnerConfigHelper2.isPartnerConfigAvailable(partnerConfig2)) {
                    footerBarMixin.footerBarPaddingBottom = (int) PartnerConfigHelper.get(footerBarMixin.context).getDimension(footerBarMixin.context, partnerConfig2, 0.0f);
                }
                PartnerConfigHelper partnerConfigHelper3 = PartnerConfigHelper.get(footerBarMixin.context);
                PartnerConfig partnerConfig3 = PartnerConfig.CONFIG_FOOTER_BAR_PADDING_START;
                if (partnerConfigHelper3.isPartnerConfigAvailable(partnerConfig3)) {
                    footerBarMixin.footerBarPaddingStart = (int) PartnerConfigHelper.get(footerBarMixin.context).getDimension(footerBarMixin.context, partnerConfig3, 0.0f);
                }
                PartnerConfigHelper partnerConfigHelper4 = PartnerConfigHelper.get(footerBarMixin.context);
                PartnerConfig partnerConfig4 = PartnerConfig.CONFIG_FOOTER_BAR_PADDING_END;
                if (partnerConfigHelper4.isPartnerConfigAvailable(partnerConfig4)) {
                    footerBarMixin.footerBarPaddingEnd = (int) PartnerConfigHelper.get(footerBarMixin.context).getDimension(footerBarMixin.context, partnerConfig4, 0.0f);
                }
                footerBarMixin.updateFooterBarPadding(linearLayout2, footerBarMixin.footerBarPaddingStart + footerBarMixin.windowInsetLeft, footerBarMixin.footerBarPaddingTop, footerBarMixin.footerBarPaddingEnd + footerBarMixin.windowInsetRight, footerBarMixin.footerBarPaddingBottom);
                PartnerConfigHelper partnerConfigHelper5 = PartnerConfigHelper.get(footerBarMixin.context);
                PartnerConfig partnerConfig5 = PartnerConfig.CONFIG_FOOTER_BAR_MIN_HEIGHT;
                if (partnerConfigHelper5.isPartnerConfigAvailable(partnerConfig5) && (dimension = (int) PartnerConfigHelper.get(footerBarMixin.context).getDimension(footerBarMixin.context, partnerConfig5, 0.0f)) > 0) {
                    linearLayout2.setMinimumHeight(dimension);
                }
            }
        }
        return footerBarMixin.buttonContainer;
    }

    public void forceStackButtonInThreeButtonMode(Button button, Button button2, Button button3, int i) {
        LinearLayout linearLayout = this.buttonContainer;
        if (linearLayout instanceof ButtonBarLayout) {
            updateStackMiddleSpacing();
            ((ButtonBarLayout) linearLayout).setStackedButtonForExpressiveStyle(true);
            int i2 = this.footerBarButtonStackMiddleSpacing / 2;
            setPrimaryButtonLayoutParams(button, i, i2, Optional.empty());
            setSecondaryButtonLayoutParams(button2, i, i2, Optional.empty());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button3.getLayoutParams();
            layoutParams.width = i;
            layoutParams.topMargin = i2;
            layoutParams.bottomMargin = i2;
            button3.setLayoutParams(layoutParams);
        }
    }

    public LinearLayout getButtonContainer() {
        return this.buttonContainer;
    }

    @SuppressLint({"ObsoleteSdkInt"})
    @TargetApi(Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED)
    public PersistableBundle getLoggingMetrics() {
        LOG.atDebug("FooterBarMixin fragment name=" + this.hostFragmentName + ", Tag=" + this.hostFragmentTag);
        PersistableBundle metrics = this.metrics.getMetrics();
        if (PartnerConfigHelper.isEnhancedSetupDesignMetricsEnabled(this.context)) {
            String str = this.hostFragmentName;
            if (str != null) {
                metrics.putString("HostFragmentName", CustomEvent.trimsStringOverMaxLength(str));
            }
            String str2 = this.hostFragmentTag;
            if (str2 != null) {
                metrics.putString("HostFragmentTag", CustomEvent.trimsStringOverMaxLength(str2));
            }
        }
        return metrics;
    }

    public int getOriginalFooterVisibility() {
        return this.originalFooterVisibility;
    }

    public int getPaddingBottom() {
        LinearLayout linearLayout = this.buttonContainer;
        return linearLayout != null ? linearLayout.getPaddingBottom() : this.footerStub.getPaddingBottom();
    }

    public int getPaddingTop() {
        LinearLayout linearLayout = this.buttonContainer;
        return linearLayout != null ? linearLayout.getPaddingTop() : this.footerStub.getPaddingTop();
    }

    public final int getPartnerTheme(FooterButton footerButton, int i, boolean z, boolean z2, PartnerConfig partnerConfig) {
        int theme = footerButton.getTheme();
        if (footerButton.getTheme() != 0 && !this.applyPartnerResources && !PartnerConfigHelper.isGlifExpressiveEnabled(this.context)) {
            i = theme;
        }
        return this.applyPartnerResources ? (PartnerConfigHelper.get(this.context).getColor(this.context, partnerConfig) == 0 || (!z && z2)) ? PartnerConfigHelper.isGlifExpressiveEnabled(this.context) ? R.style.SucGlifMaterialButton_Secondary : R.style.SucPartnerCustomizationButton_Secondary : PartnerConfigHelper.isGlifExpressiveEnabled(this.context) ? R.style.SucGlifMaterialButton_Primary : R.style.SucPartnerCustomizationButton_Primary : i;
    }

    public FooterButton getPrimaryButton() {
        return this.primaryButton;
    }

    public Button getPrimaryButtonView() {
        LinearLayout linearLayout = this.buttonContainer;
        if (linearLayout == null) {
            return null;
        }
        return (Button) linearLayout.findViewById(this.primaryButtonId);
    }

    public FooterButton getSecondaryButton() {
        return this.secondaryButton;
    }

    public Button getSecondaryButtonView() {
        LinearLayout linearLayout = this.buttonContainer;
        if (linearLayout == null) {
            return null;
        }
        return (Button) linearLayout.findViewById(this.secondaryButtonId);
    }

    public FooterButton getTertiaryButton() {
        return this.tertiaryButton;
    }

    public Button getTertiaryButtonView() {
        if (!PartnerConfigHelper.isGlifExpressiveEnabled(this.context)) {
            LOG.atDebug("Cannot get tertiary button when glif expressive is not enabled.");
            return null;
        }
        LinearLayout linearLayout = this.buttonContainer;
        if (linearLayout == null) {
            return null;
        }
        return (Button) linearLayout.findViewById(this.tertiaryButtonId);
    }

    public int getVisibility() {
        return this.buttonContainer.getVisibility();
    }

    public final IFooterActionButton inflateButton(FooterButton footerButton, FooterButtonPartnerConfig footerButtonPartnerConfig) {
        IFooterActionButton materialFooterActionButton;
        Context context = this.context;
        int partnerTheme = footerButtonPartnerConfig.getPartnerTheme();
        boolean zIsGlifExpressiveEnabled = PartnerConfigHelper.isGlifExpressiveEnabled(context);
        Logger logger = LOG;
        if (zIsGlifExpressiveEnabled) {
            try {
                materialFooterActionButton = partnerTheme == 2132018448 ? new MaterialFooterActionButton(new ContextThemeWrapper(context, partnerTheme), null, R.attr.sucMaterialButtonStyle) : new MaterialFooterActionButton(new ContextThemeWrapper(context, partnerTheme), null, R.attr.sucMaterialOutlinedButtonStyle);
            } catch (IllegalArgumentException e) {
                logger.e("Applyed invalid material theme: " + e);
                partnerTheme = partnerTheme == 2132018448 ? R.style.SucPartnerCustomizationButton_Primary : R.style.SucPartnerCustomizationButton_Secondary;
            }
        } else {
            materialFooterActionButton = (IFooterActionButton) LayoutInflater.from(new ContextThemeWrapper(context, partnerTheme)).inflate(R.layout.suc_button, (ViewGroup) null, false);
        }
        Button button = (Button) materialFooterActionButton;
        button.setId(View.generateViewId());
        button.setText(footerButton.getText());
        FooterBarMixin$$ExternalSyntheticLambda8 footerBarMixin$$ExternalSyntheticLambda8 = new FooterBarMixin$$ExternalSyntheticLambda8();
        footerBarMixin$$ExternalSyntheticLambda8.f$0 = this;
        footerBarMixin$$ExternalSyntheticLambda8.f$1 = footerButton;
        VarHandle.storeStoreFence();
        button.setOnClickListener(footerBarMixin$$ExternalSyntheticLambda8);
        button.setVisibility(footerButton.getVisibility());
        button.setEnabled(footerButton.enabled);
        if (materialFooterActionButton instanceof MaterialFooterActionButton) {
            ((MaterialFooterActionButton) materialFooterActionButton).setFooterButton(footerButton);
        } else if (button instanceof FooterActionButton) {
            ((FooterActionButton) materialFooterActionButton).setFooterButton(footerButton);
        } else {
            logger.e("Set the footer button error!");
        }
        int id = button.getId();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$id = id;
        VarHandle.storeStoreFence();
        footerButton.setOnButtonEventListener(anonymousClass1);
        return materialFooterActionButton;
    }

    public boolean isFooterBarHiddenByIme() {
        return this.footerBarHiddenByIme;
    }

    public final boolean isFooterButtonAlignedEnd() {
        PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(this.context);
        PartnerConfig partnerConfig = PartnerConfig.CONFIG_FOOTER_BUTTON_ALIGNED_END;
        return partnerConfigHelper.isPartnerConfigAvailable(partnerConfig) ? PartnerConfigHelper.get(this.context).getBoolean(this.context, partnerConfig, false) : this.footerButtonAlignEnd;
    }

    public boolean isPrimaryButtonVisible() {
        return getPrimaryButtonView() != null && getPrimaryButtonView().getVisibility() == 0;
    }

    public boolean isSecondaryButtonVisible() {
        return getSecondaryButtonView() != null && getSecondaryButtonView().getVisibility() == 0;
    }

    public boolean isTertiaryButtonVisible() {
        return getTertiaryButtonView() != null && getTertiaryButtonView().getVisibility() == 0;
    }

    public final void onDetachedFromWindow() {
        FooterBarMixinMetrics footerBarMixinMetrics = this.metrics;
        boolean zIsPrimaryButtonVisible = isPrimaryButtonVisible();
        boolean zIsSecondaryButtonVisible = isSecondaryButtonVisible();
        boolean zIsTertiaryButtonVisible = isTertiaryButtonVisible();
        footerBarMixinMetrics.primaryButtonVisibility = FooterBarMixinMetrics.updateButtonVisibilityState(footerBarMixinMetrics.primaryButtonVisibility, zIsPrimaryButtonVisible);
        footerBarMixinMetrics.secondaryButtonVisibility = FooterBarMixinMetrics.updateButtonVisibilityState(footerBarMixinMetrics.secondaryButtonVisibility, zIsSecondaryButtonVisible);
        footerBarMixinMetrics.tertiaryButtonVisibility = FooterBarMixinMetrics.updateButtonVisibilityState(footerBarMixinMetrics.tertiaryButtonVisibility, zIsTertiaryButtonVisible);
    }

    public final void onFooterButtonApplyPartnerResource(Button button, FooterButtonPartnerConfig footerButtonPartnerConfig) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        Drawable drawable;
        if (this.applyPartnerResources) {
            Context context = this.context;
            boolean z = this.applyDynamicColor;
            boolean z2 = button.getId() == this.primaryButtonId;
            FooterButtonStyleUtils.defaultTextColor.put(Integer.valueOf(button.getId()), button.getTextColors());
            if (!z) {
                if (button.isEnabled()) {
                    int color = PartnerConfigHelper.get(context).getColor(context, footerButtonPartnerConfig.getButtonTextColorConfig());
                    if (color != 0) {
                        button.setTextColor(ColorStateList.valueOf(color));
                    }
                } else {
                    FooterButtonStyleUtils.updateButtonTextDisabledColorWithPartnerConfig(context, button, footerButtonPartnerConfig.getButtonDisableTextColorConfig());
                }
                PartnerConfig buttonBackgroundConfig = footerButtonPartnerConfig.getButtonBackgroundConfig();
                PartnerConfig buttonDisableAlphaConfig = footerButtonPartnerConfig.getButtonDisableAlphaConfig();
                PartnerConfig buttonDisableBackgroundConfig = footerButtonPartnerConfig.getButtonDisableBackgroundConfig();
                int color2 = PartnerConfigHelper.get(context).getColor(context, buttonBackgroundConfig);
                float fraction = PartnerConfigHelper.get(context).getFraction(context, buttonDisableAlphaConfig);
                int color3 = PartnerConfigHelper.get(context).getColor(context, buttonDisableBackgroundConfig);
                int[] iArr = {-16842910};
                int[] iArr2 = new int[0];
                if (color2 != 0) {
                    if (fraction <= 0.0f) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{android.R.attr.disabledAlpha});
                        float f = typedArrayObtainStyledAttributes.getFloat(0, 0.26f);
                        typedArrayObtainStyledAttributes.recycle();
                        fraction = f;
                    }
                    if (color3 == 0) {
                        color3 = color2;
                    }
                    ColorStateList colorStateList = new ColorStateList(new int[][]{iArr, iArr2}, new int[]{Color.argb((int) (fraction * 255.0f), Color.red(color3), Color.green(color3), Color.blue(color3)), color2});
                    button.getBackground().mutate().setState(new int[0]);
                    button.refreshDrawableState();
                    button.setBackgroundTintList(colorStateList);
                }
            }
            PartnerConfig buttonTextColorConfig = footerButtonPartnerConfig.getButtonTextColorConfig();
            PartnerConfig buttonRippleColorAlphaConfig = footerButtonPartnerConfig.getButtonRippleColorAlphaConfig();
            int defaultColor = z ? button.getTextColors().getDefaultColor() : PartnerConfigHelper.get(context).getColor(context, buttonTextColorConfig);
            float fraction2 = PartnerConfigHelper.get(context).getFraction(context, buttonRippleColorAlphaConfig);
            Drawable background = button.getBackground();
            RippleDrawable rippleDrawable = background instanceof InsetDrawable ? (RippleDrawable) ((InsetDrawable) background).getDrawable() : background instanceof RippleDrawable ? (RippleDrawable) background : null;
            if (rippleDrawable != null) {
                int[] iArr3 = {android.R.attr.state_pressed};
                int[] iArr4 = {android.R.attr.state_focused};
                int iArgb = Color.argb((int) (fraction2 * 255.0f), Color.red(defaultColor), Color.green(defaultColor), Color.blue(defaultColor));
                ColorStateList colorStateList2 = new ColorStateList(new int[][]{iArr3, iArr4, StateSet.NOTHING}, new int[]{iArgb, iArgb, 0});
                if (PartnerConfigHelper.isGlifExpressiveEnabled(context) && (button instanceof MaterialFooterActionButton)) {
                    ((MaterialFooterActionButton) button).setRippleColor(colorStateList2);
                } else {
                    rippleDrawable.setColor(colorStateList2);
                }
            }
            PartnerConfig buttonMarginStartConfig = footerButtonPartnerConfig.getButtonMarginStartConfig();
            ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
            if (PartnerConfigHelper.get(context).isPartnerConfigAvailable(buttonMarginStartConfig) && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins((int) PartnerConfigHelper.get(context).getDimension(context, buttonMarginStartConfig, 0.0f), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            }
            float dimension = PartnerConfigHelper.get(context).getDimension(context, footerButtonPartnerConfig.getButtonTextSizeConfig(), 0.0f);
            if (dimension > 0.0f) {
                button.setTextSize(0, dimension);
            }
            PartnerConfig buttonMinHeightConfig = footerButtonPartnerConfig.getButtonMinHeightConfig();
            if (PartnerConfigHelper.get(context).isPartnerConfigAvailable(buttonMinHeightConfig)) {
                float dimension2 = PartnerConfigHelper.get(context).getDimension(context, buttonMinHeightConfig, 0.0f);
                if (dimension2 > 0.0f) {
                    button.setMinHeight((int) dimension2);
                }
            }
            PartnerConfig buttonTextTypeFaceConfig = footerButtonPartnerConfig.getButtonTextTypeFaceConfig();
            PartnerConfig buttonTextWeightConfig = footerButtonPartnerConfig.getButtonTextWeightConfig();
            PartnerConfig buttonTextStyleConfig = footerButtonPartnerConfig.getButtonTextStyleConfig();
            String string = PartnerConfigHelper.get(context).getString(context, buttonTextTypeFaceConfig);
            int integer = PartnerConfigHelper.get(context).isPartnerConfigAvailable(buttonTextStyleConfig) ? PartnerConfigHelper.get(context).getInteger(context, buttonTextStyleConfig, 0) : 0;
            Typeface typefaceCreate = (PartnerConfigHelper.isFontWeightEnabled(context) && PartnerConfigHelper.get(context).isPartnerConfigAvailable(buttonTextWeightConfig)) ? Typeface.create(Typeface.create(string, integer), PartnerConfigHelper.get(context).getInteger(context, buttonTextWeightConfig, 400), false) : Typeface.create(string, integer);
            if (typefaceCreate != null) {
                button.setTypeface(typefaceCreate);
            }
            float dimension3 = PartnerConfigHelper.get(context).getDimension(context, footerButtonPartnerConfig.getButtonRadiusConfig(), 0.0f);
            if (PartnerConfigHelper.isGlifExpressiveEnabled(context) && (button instanceof MaterialFooterActionButton)) {
                ((MaterialFooterActionButton) button).setCornerRadius((int) dimension3);
            } else {
                GradientDrawable gradientDrawable = FooterButtonStyleUtils.getGradientDrawable(button);
                if (gradientDrawable != null) {
                    gradientDrawable.setCornerRadius(dimension3);
                }
            }
            PartnerConfig buttonIconConfig = footerButtonPartnerConfig.getButtonIconConfig();
            Drawable drawable2 = buttonIconConfig != null ? PartnerConfigHelper.get(context).getDrawable(context, buttonIconConfig) : null;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
            }
            if (z2) {
                drawable = drawable2;
                drawable2 = null;
            } else {
                drawable = null;
            }
            button.setCompoundDrawablesRelative(drawable2, null, drawable, null);
            if (this.applyDynamicColor) {
                return;
            }
            PartnerConfig buttonTextColorConfig2 = footerButtonPartnerConfig.getButtonTextColorConfig();
            PartnerConfig buttonDisableTextColorConfig = footerButtonPartnerConfig.getButtonDisableTextColorConfig();
            boolean zIsEnabled = button.isEnabled();
            Context context2 = this.context;
            if (!zIsEnabled) {
                FooterButtonStyleUtils.updateButtonTextDisabledColorWithPartnerConfig(context2, button, buttonDisableTextColorConfig);
                return;
            }
            int color4 = PartnerConfigHelper.get(context2).getColor(context2, buttonTextColorConfig2);
            if (color4 != 0) {
                button.setTextColor(ColorStateList.valueOf(color4));
            }
        }
    }

    public final void onFooterButtonInflated(Button button, int i) {
        if (!this.applyDynamicColor && i != 0) {
            HashMap map = FooterButtonStyleUtils.defaultTextColor;
            button.getBackground().mutate().setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        }
        this.buttonContainer.addView(button);
        autoSetButtonBarVisibility();
    }

    public final void repopulateButtons() {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout linearLayoutEnsureFooterInflated = ensureFooterInflated();
        Button primaryButtonView = getPrimaryButtonView();
        Button secondaryButtonView = getSecondaryButtonView();
        View tertiaryButtonView = getTertiaryButtonView();
        linearLayoutEnsureFooterInflated.removeAllViews();
        int i = this.context.getResources().getConfiguration().orientation;
        if (PartnerConfigHelper.isGlifExpressiveEnabled(this.context)) {
            int visibility = linearLayoutEnsureFooterInflated.getVisibility();
            this.containerVisibility = visibility;
            if (visibility == 0) {
                linearLayoutEnsureFooterInflated.setVisibility(4);
            }
        }
        if (secondaryButtonView != null) {
            applyFocusRingDrawable(this.footerBarPrimaryBackgroundColor, secondaryButtonView);
            linearLayoutEnsureFooterInflated.addView(secondaryButtonView);
        }
        if (!isFooterButtonAlignedEnd() && !PartnerConfigHelper.isGlifExpressiveEnabled(this.context)) {
            LinearLayout linearLayoutEnsureFooterInflated2 = ensureFooterInflated();
            View view = new View(this.context);
            view.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
            view.setVisibility(4);
            linearLayoutEnsureFooterInflated2.addView(view);
        }
        boolean zIsGlifExpressiveEnabled = PartnerConfigHelper.isGlifExpressiveEnabled(this.context);
        int i2 = this.footerBarPrimaryButtonEnabledTextColor;
        if (zIsGlifExpressiveEnabled && tertiaryButtonView != null) {
            if (isBothButtons(primaryButtonView, secondaryButtonView)) {
                applyFocusRingDrawable(i2, tertiaryButtonView);
                linearLayoutEnsureFooterInflated.addView(tertiaryButtonView);
            } else {
                LOG.atDebug("Cannot add tertiary button when primary or secondary button is null.");
            }
        }
        if (primaryButtonView != null) {
            applyFocusRingDrawable(i2, primaryButtonView);
            linearLayoutEnsureFooterInflated.addView(primaryButtonView);
        }
        if (primaryButtonView != null && (layoutParams2 = (LinearLayout.LayoutParams) primaryButtonView.getLayoutParams()) != null) {
            layoutParams2.width = -2;
            layoutParams2.weight = 0.0f;
            primaryButtonView.setLayoutParams(layoutParams2);
        }
        if (secondaryButtonView != null && (layoutParams = (LinearLayout.LayoutParams) secondaryButtonView.getLayoutParams()) != null) {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
            secondaryButtonView.setLayoutParams(layoutParams);
        }
        if (PartnerConfigHelper.isGlifExpressiveEnabled(this.context)) {
            LinearLayout linearLayout = this.buttonContainer;
            FooterBarMixin$$ExternalSyntheticLambda7 footerBarMixin$$ExternalSyntheticLambda7 = new FooterBarMixin$$ExternalSyntheticLambda7();
            footerBarMixin$$ExternalSyntheticLambda7.f$0 = this;
            VarHandle.storeStoreFence();
            linearLayout.post(footerBarMixin$$ExternalSyntheticLambda7);
        }
        linearLayoutEnsureFooterInflated.requestApplyInsets();
    }

    public void setDownButtonEnabled(boolean z) {
        if (PartnerConfigHelper.isGlifExpressiveEnabled(this.context)) {
            this.downButtonEnable = z;
        } else {
            this.downButtonEnable = false;
        }
    }

    public final void setDownButtonForExpressiveStyle() throws Resources.NotFoundException {
        Button primaryButtonView = getPrimaryButtonView();
        if (primaryButtonView == null) {
            LOG.atDebug("Primary button is null when setting down button for expressive style, skip.");
            return;
        }
        this.downButtonEnable = true;
        setDownButtonStyle(primaryButtonView);
        LinearLayout linearLayout = this.buttonContainer;
        FooterBarMixin$$ExternalSyntheticLambda1 footerBarMixin$$ExternalSyntheticLambda1 = new FooterBarMixin$$ExternalSyntheticLambda1(3);
        footerBarMixin$$ExternalSyntheticLambda1.f$0 = this;
        footerBarMixin$$ExternalSyntheticLambda1.f$1 = primaryButtonView;
        VarHandle.storeStoreFence();
        linearLayout.post(footerBarMixin$$ExternalSyntheticLambda1);
    }

    public void setFragmentInfo(Fragment fragment) {
        if (fragment != null) {
            this.hostFragmentName = fragment.getClass().getSimpleName();
            this.hostFragmentTag = fragment.getTag();
        }
    }

    public void setLoggingObserver(LoggingObserver loggingObserver) {
        if (this.primaryButtonId != 0) {
            new LoggingObserver.SetupCompatUiEvent.ButtonInflatedEvent(getPrimaryButtonView(), LoggingObserver.ButtonType.PRIMARY);
            throw null;
        }
        if (this.secondaryButtonId != 0) {
            new LoggingObserver.SetupCompatUiEvent.ButtonInflatedEvent(getSecondaryButtonView(), LoggingObserver.ButtonType.SECONDARY);
            throw null;
        }
        if (this.tertiaryButtonId == 0) {
            return;
        }
        new LoggingObserver.SetupCompatUiEvent.ButtonInflatedEvent(getSecondaryButtonView(), LoggingObserver.ButtonType.TERTIARY);
        throw null;
    }

    public void setPrimaryButton(FooterButton footerButton) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        Preconditions.ensureOnMainThread("setPrimaryButton");
        ensureFooterInflated();
        int i = PartnerConfigHelper.isGlifExpressiveEnabled(this.context) ? R.style.SucGlifMaterialButton_Primary : R.style.SucPartnerCustomizationButton_Primary;
        FooterButtonPartnerConfig.Builder builder = new FooterButtonPartnerConfig.Builder(footerButton);
        boolean z = this.applyDynamicColor;
        PartnerConfig partnerConfig = PartnerConfig.CONFIG_FOOTER_PRIMARY_BUTTON_BG_COLOR;
        FooterButtonPartnerConfig footerButtonPartnerConfigBuild = builder.setPartnerTheme(getPartnerTheme(footerButton, i, true, z, partnerConfig)).setButtonBackgroundConfig(partnerConfig).setButtonDisableAlphaConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_DISABLED_ALPHA).setButtonDisableBackgroundConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_DISABLED_BG_COLOR).setButtonDisableTextColorConfig(PartnerConfig.CONFIG_FOOTER_PRIMARY_BUTTON_DISABLED_TEXT_COLOR).setButtonIconConfig(getDrawablePartnerConfig(footerButton.getButtonType())).setButtonRadiusConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_RADIUS).setButtonRippleColorAlphaConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_RIPPLE_COLOR_ALPHA).setTextColorConfig(PartnerConfig.CONFIG_FOOTER_PRIMARY_BUTTON_TEXT_COLOR).setMarginStartConfig(PartnerConfig.CONFIG_FOOTER_PRIMARY_BUTTON_MARGIN_START).setTextSizeConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_TEXT_SIZE).setButtonMinHeight(PartnerConfig.CONFIG_FOOTER_BUTTON_MIN_HEIGHT).setTextTypeFaceConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_FONT_FAMILY).setTextWeightConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_FONT_WEIGHT).setTextStyleConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_TEXT_STYLE).build();
        Object objInflateButton = inflateButton(footerButton, footerButtonPartnerConfigBuild);
        Button button = (Button) objInflateButton;
        this.primaryButtonId = button.getId();
        if (objInflateButton instanceof MaterialFooterActionButton) {
            ((MaterialFooterActionButton) objInflateButton).setPrimaryButtonStyle(true);
        } else if (button instanceof FooterActionButton) {
            ((FooterActionButton) objInflateButton).setPrimaryButtonStyle(true);
        } else {
            LOG.e("Set the primary button style error when setting primary button.");
        }
        this.primaryButton = footerButton;
        this.primaryButtonPartnerConfigForTesting = footerButtonPartnerConfigBuild;
        onFooterButtonInflated(button, this.footerBarPrimaryBackgroundColor);
        if (PartnerConfigHelper.isGlifExpressiveEnabled(this.context)) {
            boolean z2 = this.primaryButton.enabled;
            updateTextColorForButton(button, z2, z2 ? this.footerBarPrimaryButtonEnabledTextColor : this.footerBarPrimaryButtonDisabledTextColor);
        }
        onFooterButtonApplyPartnerResource(button, footerButtonPartnerConfigBuild);
        repopulateButtons();
        FooterBarMixin$$ExternalSyntheticLambda1 footerBarMixin$$ExternalSyntheticLambda1 = new FooterBarMixin$$ExternalSyntheticLambda1(0);
        footerBarMixin$$ExternalSyntheticLambda1.f$0 = this;
        footerBarMixin$$ExternalSyntheticLambda1.f$1 = button;
        VarHandle.storeStoreFence();
        button.post(footerBarMixin$$ExternalSyntheticLambda1);
    }

    public void setRemoveFooterBarWhenEmpty(boolean z) {
        this.removeFooterBarWhenEmpty = z;
        autoSetButtonBarVisibility();
    }

    public void setSecondaryButton(FooterButton footerButton) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        Preconditions.ensureOnMainThread("setSecondaryButton");
        ensureFooterInflated();
        int i = PartnerConfigHelper.isGlifExpressiveEnabled(this.context) ? R.style.SucGlifMaterialButton_Secondary : R.style.SucPartnerCustomizationButton_Secondary;
        FooterButtonPartnerConfig.Builder builder = new FooterButtonPartnerConfig.Builder(footerButton);
        boolean z = this.applyDynamicColor;
        PartnerConfig partnerConfig = PartnerConfig.CONFIG_FOOTER_SECONDARY_BUTTON_BG_COLOR;
        FooterButtonPartnerConfig footerButtonPartnerConfigBuild = builder.setPartnerTheme(getPartnerTheme(footerButton, i, false, z, partnerConfig)).setButtonBackgroundConfig(partnerConfig).setButtonDisableAlphaConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_DISABLED_ALPHA).setButtonDisableBackgroundConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_DISABLED_BG_COLOR).setButtonDisableTextColorConfig(PartnerConfig.CONFIG_FOOTER_SECONDARY_BUTTON_DISABLED_TEXT_COLOR).setButtonIconConfig(getDrawablePartnerConfig(footerButton.getButtonType())).setButtonRadiusConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_RADIUS).setButtonRippleColorAlphaConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_RIPPLE_COLOR_ALPHA).setTextColorConfig(PartnerConfig.CONFIG_FOOTER_SECONDARY_BUTTON_TEXT_COLOR).setMarginStartConfig(PartnerConfig.CONFIG_FOOTER_SECONDARY_BUTTON_MARGIN_START).setTextSizeConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_TEXT_SIZE).setButtonMinHeight(PartnerConfig.CONFIG_FOOTER_BUTTON_MIN_HEIGHT).setTextTypeFaceConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_FONT_FAMILY).setTextWeightConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_FONT_WEIGHT).setTextStyleConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_TEXT_STYLE).build();
        Object objInflateButton = inflateButton(footerButton, footerButtonPartnerConfigBuild);
        Button button = (Button) objInflateButton;
        this.secondaryButtonId = button.getId();
        if (objInflateButton instanceof MaterialFooterActionButton) {
            ((MaterialFooterActionButton) objInflateButton).setPrimaryButtonStyle(false);
        } else if (button instanceof FooterActionButton) {
            ((FooterActionButton) objInflateButton).setPrimaryButtonStyle(false);
        } else {
            LOG.e("Set the primary button style error when setting secondary button.");
        }
        this.secondaryButton = footerButton;
        this.secondaryButtonPartnerConfigForTesting = footerButtonPartnerConfigBuild;
        onFooterButtonInflated(button, this.footerBarSecondaryBackgroundColor);
        if (PartnerConfigHelper.isGlifExpressiveEnabled(this.context)) {
            boolean z2 = this.secondaryButton.enabled;
            updateTextColorForButton(button, z2, z2 ? this.footerBarSecondaryButtonEnabledTextColor : this.footerBarSecondaryButtonDisabledTextColor);
        }
        onFooterButtonApplyPartnerResource(button, footerButtonPartnerConfigBuild);
        repopulateButtons();
        FooterBarMixin$$ExternalSyntheticLambda1 footerBarMixin$$ExternalSyntheticLambda1 = new FooterBarMixin$$ExternalSyntheticLambda1(1);
        footerBarMixin$$ExternalSyntheticLambda1.f$0 = this;
        footerBarMixin$$ExternalSyntheticLambda1.f$1 = button;
        VarHandle.storeStoreFence();
        button.post(footerBarMixin$$ExternalSyntheticLambda1);
    }

    public void setTertiaryButton(FooterButton footerButton) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        if (!PartnerConfigHelper.isGlifExpressiveEnabled(this.context)) {
            LOG.atDebug("Cannot set tertiary button when glif expressive is not enabled.");
            return;
        }
        Preconditions.ensureOnMainThread("setTertiaryButton");
        ensureFooterInflated();
        FooterButtonPartnerConfig.Builder builder = new FooterButtonPartnerConfig.Builder(footerButton);
        boolean z = this.applyDynamicColor;
        PartnerConfig partnerConfig = PartnerConfig.CONFIG_FOOTER_PRIMARY_BUTTON_BG_COLOR;
        FooterButtonPartnerConfig footerButtonPartnerConfigBuild = builder.setPartnerTheme(getPartnerTheme(footerButton, R.style.SucGlifMaterialButton_Primary, true, z, partnerConfig)).setButtonBackgroundConfig(partnerConfig).setButtonDisableAlphaConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_DISABLED_ALPHA).setButtonDisableBackgroundConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_DISABLED_BG_COLOR).setButtonDisableTextColorConfig(PartnerConfig.CONFIG_FOOTER_PRIMARY_BUTTON_DISABLED_TEXT_COLOR).setButtonIconConfig(getDrawablePartnerConfig(footerButton.getButtonType())).setButtonRadiusConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_RADIUS).setButtonRippleColorAlphaConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_RIPPLE_COLOR_ALPHA).setTextColorConfig(PartnerConfig.CONFIG_FOOTER_PRIMARY_BUTTON_TEXT_COLOR).setMarginStartConfig(PartnerConfig.CONFIG_FOOTER_PRIMARY_BUTTON_MARGIN_START).setTextSizeConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_TEXT_SIZE).setButtonMinHeight(PartnerConfig.CONFIG_FOOTER_BUTTON_MIN_HEIGHT).setTextTypeFaceConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_FONT_FAMILY).setTextWeightConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_FONT_WEIGHT).setTextStyleConfig(PartnerConfig.CONFIG_FOOTER_BUTTON_TEXT_STYLE).build();
        Object objInflateButton = inflateButton(footerButton, footerButtonPartnerConfigBuild);
        Button button = (Button) objInflateButton;
        this.tertiaryButtonId = button.getId();
        if (objInflateButton instanceof MaterialFooterActionButton) {
            ((MaterialFooterActionButton) objInflateButton).setPrimaryButtonStyle(true);
        }
        this.tertiaryButton = footerButton;
        this.tertiaryButtonPartnerConfigForTesting = footerButtonPartnerConfigBuild;
        onFooterButtonInflated(button, this.footerBarPrimaryBackgroundColor);
        boolean z2 = this.tertiaryButton.enabled;
        updateTextColorForButton(button, z2, z2 ? this.footerBarPrimaryButtonEnabledTextColor : this.footerBarPrimaryButtonDisabledTextColor);
        onFooterButtonApplyPartnerResource(button, footerButtonPartnerConfigBuild);
        repopulateButtons();
        FooterBarMixin$$ExternalSyntheticLambda1 footerBarMixin$$ExternalSyntheticLambda1 = new FooterBarMixin$$ExternalSyntheticLambda1(2);
        footerBarMixin$$ExternalSyntheticLambda1.f$0 = this;
        footerBarMixin$$ExternalSyntheticLambda1.f$1 = button;
        VarHandle.storeStoreFence();
        button.post(footerBarMixin$$ExternalSyntheticLambda1);
    }

    public final void setWindowInsets(int i, int i2) throws Resources.NotFoundException {
        LinearLayout linearLayout = this.buttonContainer;
        if (linearLayout != null) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            if (linearLayout.getLayoutDirection() == 1) {
                i2 = i;
                i = i2;
            }
        }
        if (PartnerConfigHelper.isGlifExpressiveEnabled(this.context)) {
            if (this.windowInsetLeft == i && this.windowInsetRight == i2) {
                return;
            }
            this.windowInsetLeft = i;
            this.windowInsetRight = i2;
            if (this.downButtonEnable) {
                setDownButtonForExpressiveStyle();
            } else {
                updateFooterBarPadding(this.buttonContainer, i + this.footerBarPaddingStart, this.footerBarPaddingTop, i2 + this.footerBarPaddingEnd, this.footerBarPaddingBottom);
            }
        }
    }

    public boolean stackButtonIfTextOverFlow(Button button, Button button2, float f, int i) {
        String string = button.getText().toString();
        Paint paint = new Paint();
        paint.setTypeface(button.getTypeface());
        paint.setTextSize(button.getTextSize());
        float fMeasureText = paint.measureText(string) + button.getPaddingLeft() + button.getPaddingRight() + button.getPaddingStart() + button.getPaddingEnd();
        boolean z = fMeasureText > f;
        StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("isPrimaryButtonTextOverFlowing= ", z, ", primaryButtonWidth= ", fMeasureText, ", maxButtonWidth= ");
        sbM.append(f);
        String string2 = sbM.toString();
        Logger logger = LOG;
        logger.atDebug(string2);
        String string3 = button2.getText().toString();
        Paint paint2 = new Paint();
        paint2.setTypeface(button2.getTypeface());
        paint2.setTextSize(button2.getTextSize());
        float fMeasureText2 = paint2.measureText(string3) + button2.getPaddingLeft() + button2.getPaddingRight() + button2.getPaddingStart() + button2.getPaddingEnd();
        boolean z2 = fMeasureText2 > f;
        StringBuilder sbM2 = NotificationPanelViewController$$ExternalSyntheticOutline0.m("isSecondaryButtonTextOverFlowing= ", z2, ", secondaryButtonWidth= ", fMeasureText2, ", maxButtonWidth= ");
        sbM2.append(f);
        logger.atDebug(sbM2.toString());
        if (z || z2) {
            LinearLayout linearLayout = this.buttonContainer;
            if (linearLayout instanceof ButtonBarLayout) {
                updateStackMiddleSpacing();
                ((ButtonBarLayout) linearLayout).setStackedButtonForExpressiveStyle(true);
                int i2 = this.footerBarButtonStackMiddleSpacing / 2;
                setPrimaryButtonLayoutParams(button, i, i2, Optional.empty());
                setSecondaryButtonLayoutParams(button2, i, i2, Optional.empty());
                return true;
            }
        } else {
            LinearLayout linearLayout2 = this.buttonContainer;
            if (linearLayout2 instanceof ButtonBarLayout) {
                ((ButtonBarLayout) linearLayout2).setStackedButtonForExpressiveStyle(false);
                setPrimaryButtonLayoutParams(button, i, 0, Optional.of(Integer.valueOf(this.footerBarButtonMiddleSpacing / 2)));
                setSecondaryButtonLayoutParams(button2, i, 0, Optional.of(Integer.valueOf(this.footerBarButtonMiddleSpacing / 2)));
                return false;
            }
        }
        return false;
    }

    public final void updateFooterBarPadding(LinearLayout linearLayout, int i, int i2, int i3, int i4) {
        if (linearLayout == null) {
            return;
        }
        linearLayout.setPaddingRelative(i, i2, i3, i4);
        if (PartnerConfigHelper.isGlifExpressiveEnabled(this.context)) {
            linearLayout.requestApplyInsets();
        }
    }

    public final void updateStackMiddleSpacing() {
        PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(this.context);
        PartnerConfig partnerConfig = PartnerConfig.CONFIG_FOOTER_BUTTON_STACK_MIDDLE_SPACE;
        if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig)) {
            this.footerBarButtonStackMiddleSpacing = (int) PartnerConfigHelper.get(this.context).getDimension(this.context, partnerConfig, 0.0f);
        }
    }
}
