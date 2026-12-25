package com.oplus.systemui.subdisplay.keyguard;

import android.content.Context;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubKeyguardBgColorUtils {
    private final View containerView;

    public SubKeyguardBgColorUtils(View view) {
        this.containerView = view;
    }

    public final int getDefaultColor(Context context) {
        if (SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
            return -16777216;
        }
        return context.getColor(R.color.sub_keyguard_bg_color);
    }

    public final void setKeyguardBgColor(Context context) {
        boolean z = SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState;
        View view = this.containerView;
        if (z) {
            if (view != null) {
                view.setBackgroundColor(-16777216);
            }
        } else if (view != null) {
            view.setBackgroundColor(context.getColor(R.color.coui_color_mask));
        }
    }
}
