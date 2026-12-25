package com.google.android.setupdesign.util;

import android.content.Context;
import android.view.View;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.util.FocusIndicatorDrawable;
import com.google.android.setupcompat.util.Logger;
import com.oplus.systemui.seedlingservice.flashlight.FlashlightLiveAlertCard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ItemStyler {
    public static final Logger LOG = new Logger("ItemStyler");

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FocusIndicatorShape {
        public static final /* synthetic */ FocusIndicatorShape[] $VALUES;
        public static final FocusIndicatorShape BOTTOM_ROUNDED_RECTANGLE;
        public static final FocusIndicatorShape CIRCLE;
        public static final FocusIndicatorShape RECTANGLE;
        public static final FocusIndicatorShape ROUNDED_RECTANGLE;
        public static final FocusIndicatorShape TOP_ROUNDED_RECTANGLE;

        static {
            FocusIndicatorShape focusIndicatorShape = new FocusIndicatorShape(FlashlightLiveAlertCard.SHAPE_RECTANGLE, 0);
            RECTANGLE = focusIndicatorShape;
            FocusIndicatorShape focusIndicatorShape2 = new FocusIndicatorShape(FlashlightLiveAlertCard.SHAPE_CIRCLE, 1);
            CIRCLE = focusIndicatorShape2;
            FocusIndicatorShape focusIndicatorShape3 = new FocusIndicatorShape("ROUNDED_RECTANGLE", 2);
            ROUNDED_RECTANGLE = focusIndicatorShape3;
            FocusIndicatorShape focusIndicatorShape4 = new FocusIndicatorShape("TOP_ROUNDED_RECTANGLE", 3);
            TOP_ROUNDED_RECTANGLE = focusIndicatorShape4;
            FocusIndicatorShape focusIndicatorShape5 = new FocusIndicatorShape("BOTTOM_ROUNDED_RECTANGLE", 4);
            BOTTOM_ROUNDED_RECTANGLE = focusIndicatorShape5;
            $VALUES = new FocusIndicatorShape[]{focusIndicatorShape, focusIndicatorShape2, focusIndicatorShape3, focusIndicatorShape4, focusIndicatorShape5};
        }

        public static FocusIndicatorShape valueOf(String str) {
            return (FocusIndicatorShape) Enum.valueOf(FocusIndicatorShape.class, str);
        }

        public static FocusIndicatorShape[] values() {
            return (FocusIndicatorShape[]) $VALUES.clone();
        }
    }

    public static void applyFocusRingDrawable(Context context, View view, FocusIndicatorShape focusIndicatorShape) {
        if (context == null || !PartnerConfigHelper.isSuwUseFocusRingEnabled(context) || view == null) {
            return;
        }
        LOG.atInfo("Adding focus ring drawable with shape: " + focusIndicatorShape);
        FocusIndicatorDrawable.Builder builderWithVerticalPaddingAdjustment = new FocusIndicatorDrawable.Builder(context).withHorizontalPaddingAdjustment(-1).withVerticalPaddingAdjustment(-1);
        int iOrdinal = focusIndicatorShape.ordinal();
        if (iOrdinal == 1) {
            builderWithVerticalPaddingAdjustment.withCornerRadius(999);
        } else if (iOrdinal == 2) {
            builderWithVerticalPaddingAdjustment.withCornerRadius(20).withHorizontalPaddingAdjustment(3).withVerticalPaddingAdjustment(3);
        } else if (iOrdinal == 3) {
            builderWithVerticalPaddingAdjustment.withCornerRadii(20, 20, 2, 2);
        } else if (iOrdinal == 4) {
            builderWithVerticalPaddingAdjustment.withCornerRadii(2, 2, 20, 20);
        }
        view.setForeground(builderWithVerticalPaddingAdjustment.build());
    }

    public static void applyPartnerCustomizationItemViewBackgroundColor(View view) {
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        if (PartnerConfigHelper.isGlifExpressiveEnabled(context)) {
            Logger logger = ThemeHelper.LOG;
            if (PartnerConfigHelper.isSetupWizardDynamicColorEnabled(context)) {
                return;
            }
            PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(context);
            PartnerConfig partnerConfig = PartnerConfig.CONFIG_ITEMS_BACKGROUND_COLOR;
            if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig)) {
                view.setBackgroundColor(PartnerConfigHelper.get(context).getColor(context, partnerConfig));
            }
        }
    }

    public static void applyPartnerCustomizationItemViewLayoutStyle(View view) {
        Context context = view.getContext();
        PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(context);
        PartnerConfig partnerConfig = PartnerConfig.CONFIG_ITEMS_PADDING_TOP;
        float dimension = partnerConfigHelper.isPartnerConfigAvailable(partnerConfig) ? PartnerConfigHelper.get(context).getDimension(context, partnerConfig, 0.0f) : view.getPaddingTop();
        PartnerConfigHelper partnerConfigHelper2 = PartnerConfigHelper.get(context);
        PartnerConfig partnerConfig2 = PartnerConfig.CONFIG_ITEMS_PADDING_BOTTOM;
        float dimension2 = partnerConfigHelper2.isPartnerConfigAvailable(partnerConfig2) ? PartnerConfigHelper.get(context).getDimension(context, partnerConfig2, 0.0f) : view.getPaddingBottom();
        if (dimension != view.getPaddingTop() || dimension2 != view.getPaddingBottom()) {
            view.setPadding(view.getPaddingStart(), (int) dimension, view.getPaddingEnd(), (int) dimension2);
        }
        PartnerConfigHelper partnerConfigHelper3 = PartnerConfigHelper.get(context);
        PartnerConfig partnerConfig3 = PartnerConfig.CONFIG_ITEMS_MIN_HEIGHT;
        if (partnerConfigHelper3.isPartnerConfigAvailable(partnerConfig3)) {
            view.setMinimumHeight((int) PartnerConfigHelper.get(context).getDimension(context, partnerConfig3, 0.0f));
        }
    }
}
