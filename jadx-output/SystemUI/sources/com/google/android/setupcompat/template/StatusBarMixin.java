package com.google.android.setupcompat.template;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.setupcompat.PartnerCustomizationLayout;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.view.StatusBarBackgroundLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StatusBarMixin implements Mixin {
    public View decorView;
    public LinearLayout linearLayout;
    public PartnerCustomizationLayout partnerCustomizationLayout;
    public StatusBarBackgroundLayout statusBarLayout;

    public Drawable getStatusBarBackground() {
        StatusBarBackgroundLayout statusBarBackgroundLayout = this.statusBarLayout;
        return statusBarBackgroundLayout == null ? this.linearLayout.getBackground() : statusBarBackgroundLayout.getStatusBarBackground();
    }

    public void setLightStatusBar(boolean z) {
        PartnerCustomizationLayout partnerCustomizationLayout = this.partnerCustomizationLayout;
        if (partnerCustomizationLayout.shouldApplyPartnerResource()) {
            Context context = partnerCustomizationLayout.getContext();
            z = PartnerConfigHelper.get(context).getBoolean(context, PartnerConfig.CONFIG_LIGHT_STATUS_BAR, false);
        }
        View view = this.decorView;
        if (z) {
            view.setSystemUiVisibility(view.getSystemUiVisibility() | 8192);
        } else {
            view.setSystemUiVisibility(view.getSystemUiVisibility() & (-8193));
        }
    }

    public void setStatusBarBackground(Drawable drawable) {
        PartnerCustomizationLayout partnerCustomizationLayout = this.partnerCustomizationLayout;
        if (partnerCustomizationLayout.shouldApplyPartnerResource() && !partnerCustomizationLayout.useFullDynamicColor()) {
            Context context = partnerCustomizationLayout.getContext();
            drawable = PartnerConfigHelper.get(context).getDrawable(context, PartnerConfig.CONFIG_STATUS_BAR_BACKGROUND);
        }
        StatusBarBackgroundLayout statusBarBackgroundLayout = this.statusBarLayout;
        if (statusBarBackgroundLayout == null) {
            this.linearLayout.setBackgroundDrawable(drawable);
        } else {
            statusBarBackgroundLayout.setStatusBarBackground(drawable);
        }
    }

    public void setStatusBarBackground(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }
}
