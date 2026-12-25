package com.google.android.setupdesign.util;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class TextViewPartnerStyler {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TextPartnerConfigs {
        public PartnerConfig textColorConfig;
        public PartnerConfig textFontFamilyConfig;
        public PartnerConfig textFontVariationSettingsConfig = null;
        public PartnerConfig textFontWeightConfig;
        public int textGravity;
        public PartnerConfig textLinkFontFamilyConfig;
        public PartnerConfig textLinkedColorConfig;
        public PartnerConfig textMarginBottomConfig;
        public PartnerConfig textMarginTopConfig;
        public PartnerConfig textSizeConfig;

        public TextPartnerConfigs(PartnerConfig partnerConfig, PartnerConfig partnerConfig2, PartnerConfig partnerConfig3, PartnerConfig partnerConfig4, PartnerConfig partnerConfig5, PartnerConfig partnerConfig6, PartnerConfig partnerConfig7, PartnerConfig partnerConfig8, int i) {
            this.textColorConfig = partnerConfig;
            this.textLinkedColorConfig = partnerConfig2;
            this.textSizeConfig = partnerConfig3;
            this.textFontFamilyConfig = partnerConfig4;
            this.textFontWeightConfig = partnerConfig5;
            this.textLinkFontFamilyConfig = partnerConfig6;
            this.textMarginTopConfig = partnerConfig7;
            this.textMarginBottomConfig = partnerConfig8;
            this.textGravity = i;
        }

        public PartnerConfig getLinkTextFontFamilyConfig() {
            return this.textLinkFontFamilyConfig;
        }

        public PartnerConfig getTextColorConfig() {
            return this.textColorConfig;
        }

        public PartnerConfig getTextFontFamilyConfig() {
            return this.textFontFamilyConfig;
        }

        public PartnerConfig getTextFontVariationSettingsConfig() {
            return this.textFontVariationSettingsConfig;
        }

        public PartnerConfig getTextFontWeightConfig() {
            return this.textFontWeightConfig;
        }

        public int getTextGravity() {
            return this.textGravity;
        }

        public PartnerConfig getTextLinkedColorConfig() {
            return this.textLinkedColorConfig;
        }

        public PartnerConfig getTextMarginBottom() {
            return this.textMarginBottomConfig;
        }

        public PartnerConfig getTextMarginTop() {
            return this.textMarginTopConfig;
        }

        public PartnerConfig getTextSizeConfig() {
            return this.textSizeConfig;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void applyPartnerCustomizationStyle(android.widget.TextView r7, com.google.android.setupdesign.util.TextViewPartnerStyler.TextPartnerConfigs r8) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.setupdesign.util.TextViewPartnerStyler.applyPartnerCustomizationStyle(android.widget.TextView, com.google.android.setupdesign.util.TextViewPartnerStyler$TextPartnerConfigs):void");
    }

    public static void applyPartnerCustomizationVerticalMargins(TextView textView, TextPartnerConfigs textPartnerConfigs) {
        if (textPartnerConfigs.getTextMarginTop() == null && textPartnerConfigs.getTextMarginBottom() == null) {
            return;
        }
        Context context = textView.getContext();
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.setMargins(layoutParams2.leftMargin, (textPartnerConfigs.getTextMarginTop() == null || !PartnerConfigHelper.get(context).isPartnerConfigAvailable(textPartnerConfigs.getTextMarginTop())) ? layoutParams2.topMargin : (int) PartnerConfigHelper.get(context).getDimension(context, textPartnerConfigs.getTextMarginTop(), 0.0f), layoutParams2.rightMargin, (textPartnerConfigs.getTextMarginBottom() == null || !PartnerConfigHelper.get(context).isPartnerConfigAvailable(textPartnerConfigs.getTextMarginBottom())) ? layoutParams2.bottomMargin : (int) PartnerConfigHelper.get(context).getDimension(context, textPartnerConfigs.getTextMarginBottom(), 0.0f));
            textView.setLayoutParams(layoutParams);
        }
    }
}
