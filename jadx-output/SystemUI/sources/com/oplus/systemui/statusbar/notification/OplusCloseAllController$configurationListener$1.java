package com.oplus.systemui.statusbar.notification;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.statusbar.notification.view.OplusCloseAllButton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusCloseAllController$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ OplusCloseAllController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        OplusCloseAllController.updatePlatformBlurDrawable$default(this.this$0);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() throws Resources.NotFoundException {
        OplusCloseAllController oplusCloseAllController = this.this$0;
        int dimensionPixelSize = oplusCloseAllController.context.getResources().getDimensionPixelSize(R.dimen.close_all_icon_width);
        int dimensionPixelSize2 = oplusCloseAllController.context.getResources().getDimensionPixelSize(R.dimen.close_all_icon_height);
        int dimensionPixelSize3 = oplusCloseAllController.context.getResources().getDimensionPixelSize(R.dimen.close_all_icon_margin_top);
        int dimensionPixelSize4 = oplusCloseAllController.context.getResources().getDimensionPixelSize(R.dimen.close_all_icon_margin_bottom);
        OplusCloseAllButton oplusCloseAllButton = oplusCloseAllController.oplusCloseAllButton;
        if (oplusCloseAllButton != null) {
            oplusCloseAllButton.setTextSize(0, oplusCloseAllController.context.getResources().getDimensionPixelSize(R.dimen.stacked_notification_close_all_text_size));
            ViewGroup.LayoutParams layoutParams = oplusCloseAllButton.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = dimensionPixelSize;
                layoutParams.height = dimensionPixelSize2;
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = dimensionPixelSize3;
                    marginLayoutParams.bottomMargin = dimensionPixelSize4;
                }
            } else {
                layoutParams = null;
            }
            oplusCloseAllButton.setLayoutParams(layoutParams);
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onFontChanged(Configuration configuration) {
        OplusCloseAllController.access$updateFont(this.this$0);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLocaleListChanged() {
        OplusCloseAllController oplusCloseAllController = this.this$0;
        OplusCloseAllButton oplusCloseAllButton = oplusCloseAllController.oplusCloseAllButton;
        if (oplusCloseAllButton != null) {
            oplusCloseAllButton.setText(oplusCloseAllController.context.getString(R.string.lockscreen_notification_center_close_all));
        }
    }
}
