package com.google.android.setupcompat.internal;

import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.template.FooterButton;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FooterButtonPartnerConfig {
    public PartnerConfig buttonBackgroundConfig;
    public PartnerConfig buttonDisableAlphaConfig;
    public PartnerConfig buttonDisableBackgroundConfig;
    public PartnerConfig buttonDisableTextColorConfig;
    public PartnerConfig buttonIconConfig;
    public PartnerConfig buttonMarginStartConfig;
    public PartnerConfig buttonMinHeightConfig;
    public PartnerConfig buttonRadiusConfig;
    public PartnerConfig buttonRippleColorAlphaConfig;
    public PartnerConfig buttonTextColorConfig;
    public PartnerConfig buttonTextSizeConfig;
    public PartnerConfig buttonTextStyleConfig;
    public PartnerConfig buttonTextTypeFaceConfig;
    public PartnerConfig buttonTextWeightConfig;
    public int partnerTheme;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public int partnerTheme;
        public PartnerConfig buttonBackgroundConfig = null;
        public PartnerConfig buttonDisableAlphaConfig = null;
        public PartnerConfig buttonDisableBackgroundConfig = null;
        public PartnerConfig buttonDisableTextColorConfig = null;
        public PartnerConfig buttonIconConfig = null;
        public PartnerConfig buttonTextColorConfig = null;
        public PartnerConfig buttonMarginStartConfig = null;
        public PartnerConfig buttonTextSizeConfig = null;
        public PartnerConfig buttonMinHeight = null;
        public PartnerConfig buttonTextTypeFaceConfig = null;
        public PartnerConfig buttonTextWeightConfig = null;
        public PartnerConfig buttonTextStyleConfig = null;
        public PartnerConfig buttonRadiusConfig = null;
        public PartnerConfig buttonRippleColorAlphaConfig = null;

        public Builder(FooterButton footerButton) {
            if (footerButton != null) {
                this.partnerTheme = footerButton.getTheme();
            }
        }

        public final FooterButtonPartnerConfig build() {
            int i = this.partnerTheme;
            PartnerConfig partnerConfig = this.buttonBackgroundConfig;
            PartnerConfig partnerConfig2 = this.buttonDisableAlphaConfig;
            PartnerConfig partnerConfig3 = this.buttonDisableBackgroundConfig;
            PartnerConfig partnerConfig4 = this.buttonDisableTextColorConfig;
            PartnerConfig partnerConfig5 = this.buttonIconConfig;
            PartnerConfig partnerConfig6 = this.buttonTextColorConfig;
            PartnerConfig partnerConfig7 = this.buttonMarginStartConfig;
            PartnerConfig partnerConfig8 = this.buttonTextSizeConfig;
            PartnerConfig partnerConfig9 = this.buttonMinHeight;
            PartnerConfig partnerConfig10 = this.buttonTextTypeFaceConfig;
            PartnerConfig partnerConfig11 = this.buttonTextWeightConfig;
            PartnerConfig partnerConfig12 = this.buttonTextStyleConfig;
            PartnerConfig partnerConfig13 = this.buttonRadiusConfig;
            PartnerConfig partnerConfig14 = this.buttonRippleColorAlphaConfig;
            FooterButtonPartnerConfig footerButtonPartnerConfig = new FooterButtonPartnerConfig();
            footerButtonPartnerConfig.partnerTheme = i;
            footerButtonPartnerConfig.buttonTextColorConfig = partnerConfig6;
            footerButtonPartnerConfig.buttonMarginStartConfig = partnerConfig7;
            footerButtonPartnerConfig.buttonTextSizeConfig = partnerConfig8;
            footerButtonPartnerConfig.buttonMinHeightConfig = partnerConfig9;
            footerButtonPartnerConfig.buttonTextTypeFaceConfig = partnerConfig10;
            footerButtonPartnerConfig.buttonTextWeightConfig = partnerConfig11;
            footerButtonPartnerConfig.buttonTextStyleConfig = partnerConfig12;
            footerButtonPartnerConfig.buttonBackgroundConfig = partnerConfig;
            footerButtonPartnerConfig.buttonDisableAlphaConfig = partnerConfig2;
            footerButtonPartnerConfig.buttonDisableBackgroundConfig = partnerConfig3;
            footerButtonPartnerConfig.buttonDisableTextColorConfig = partnerConfig4;
            footerButtonPartnerConfig.buttonRadiusConfig = partnerConfig13;
            footerButtonPartnerConfig.buttonIconConfig = partnerConfig5;
            footerButtonPartnerConfig.buttonRippleColorAlphaConfig = partnerConfig14;
            VarHandle.storeStoreFence();
            return footerButtonPartnerConfig;
        }

        public Builder setButtonBackgroundConfig(PartnerConfig partnerConfig) {
            this.buttonBackgroundConfig = partnerConfig;
            return this;
        }

        public Builder setButtonDisableAlphaConfig(PartnerConfig partnerConfig) {
            this.buttonDisableAlphaConfig = partnerConfig;
            return this;
        }

        public Builder setButtonDisableBackgroundConfig(PartnerConfig partnerConfig) {
            this.buttonDisableBackgroundConfig = partnerConfig;
            return this;
        }

        public Builder setButtonDisableTextColorConfig(PartnerConfig partnerConfig) {
            this.buttonDisableTextColorConfig = partnerConfig;
            return this;
        }

        public Builder setButtonIconConfig(PartnerConfig partnerConfig) {
            this.buttonIconConfig = partnerConfig;
            return this;
        }

        public Builder setButtonMinHeight(PartnerConfig partnerConfig) {
            this.buttonMinHeight = partnerConfig;
            return this;
        }

        public Builder setButtonRadiusConfig(PartnerConfig partnerConfig) {
            this.buttonRadiusConfig = partnerConfig;
            return this;
        }

        public Builder setButtonRippleColorAlphaConfig(PartnerConfig partnerConfig) {
            this.buttonRippleColorAlphaConfig = partnerConfig;
            return this;
        }

        public Builder setMarginStartConfig(PartnerConfig partnerConfig) {
            this.buttonMarginStartConfig = partnerConfig;
            return this;
        }

        public Builder setPartnerTheme(int i) {
            this.partnerTheme = i;
            return this;
        }

        public Builder setTextColorConfig(PartnerConfig partnerConfig) {
            this.buttonTextColorConfig = partnerConfig;
            return this;
        }

        public Builder setTextSizeConfig(PartnerConfig partnerConfig) {
            this.buttonTextSizeConfig = partnerConfig;
            return this;
        }

        public Builder setTextStyleConfig(PartnerConfig partnerConfig) {
            this.buttonTextStyleConfig = partnerConfig;
            return this;
        }

        public Builder setTextTypeFaceConfig(PartnerConfig partnerConfig) {
            this.buttonTextTypeFaceConfig = partnerConfig;
            return this;
        }

        public Builder setTextWeightConfig(PartnerConfig partnerConfig) {
            this.buttonTextWeightConfig = partnerConfig;
            return this;
        }
    }

    public PartnerConfig getButtonBackgroundConfig() {
        return this.buttonBackgroundConfig;
    }

    public PartnerConfig getButtonDisableAlphaConfig() {
        return this.buttonDisableAlphaConfig;
    }

    public PartnerConfig getButtonDisableBackgroundConfig() {
        return this.buttonDisableBackgroundConfig;
    }

    public PartnerConfig getButtonDisableTextColorConfig() {
        return this.buttonDisableTextColorConfig;
    }

    public PartnerConfig getButtonIconConfig() {
        return this.buttonIconConfig;
    }

    public PartnerConfig getButtonMarginStartConfig() {
        return this.buttonMarginStartConfig;
    }

    public PartnerConfig getButtonMinHeightConfig() {
        return this.buttonMinHeightConfig;
    }

    public PartnerConfig getButtonRadiusConfig() {
        return this.buttonRadiusConfig;
    }

    public PartnerConfig getButtonRippleColorAlphaConfig() {
        return this.buttonRippleColorAlphaConfig;
    }

    public PartnerConfig getButtonTextColorConfig() {
        return this.buttonTextColorConfig;
    }

    public PartnerConfig getButtonTextSizeConfig() {
        return this.buttonTextSizeConfig;
    }

    public PartnerConfig getButtonTextStyleConfig() {
        return this.buttonTextStyleConfig;
    }

    public PartnerConfig getButtonTextTypeFaceConfig() {
        return this.buttonTextTypeFaceConfig;
    }

    public PartnerConfig getButtonTextWeightConfig() {
        return this.buttonTextWeightConfig;
    }

    public int getPartnerTheme() {
        return this.partnerTheme;
    }
}
