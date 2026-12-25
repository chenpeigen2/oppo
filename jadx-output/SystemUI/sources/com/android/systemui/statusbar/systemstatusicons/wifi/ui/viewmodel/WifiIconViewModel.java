package com.android.systemui.statusbar.systemstatusicons.wifi.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.State;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon;
import com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModel;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WifiIconViewModel extends HydratedActivatable implements SystemStatusIconViewModel.Wifi {
    private final Context context;
    private final State isActivityContainerVisible$delegate;
    private final State isActivityInVisible$delegate;
    private final State isActivityOutVisible$delegate;
    private final String slotName;
    private final State wifiIcon$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        WifiIconViewModel create(Context context);
    }

    public WifiIconViewModel(Context context, WifiViewModel wifiViewModel) {
        super(3, null, false);
        this.context = context;
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.status_bar_system_status_icons_in_compose to be enabled.");
        this.slotName = context.getString(17042170);
        this.wifiIcon$delegate = hydratedStateOf(wifiViewModel.getWifiIcon(), "SystemStatus.wifiIcon", WifiIcon.Hidden.INSTANCE);
        Flow flowIsActivityContainerVisible = wifiViewModel.isActivityContainerVisible();
        Boolean bool = Boolean.FALSE;
        this.isActivityContainerVisible$delegate = hydratedStateOf(flowIsActivityContainerVisible, "SystemStatus.wifiIcon.activityContainerVisible", bool);
        this.isActivityInVisible$delegate = hydratedStateOf(wifiViewModel.isActivityInViewVisible(), "SystemStatus.wifiIcon.activityInVisible", bool);
        this.isActivityOutVisible$delegate = hydratedStateOf(wifiViewModel.isActivityOutViewVisible(), "SystemStatus.wifiIcon.activityOutVisible", bool);
    }

    private final WifiIcon getWifiIcon() {
        return (WifiIcon) this.wifiIcon$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Wifi
    public Icon getIcon() {
        WifiIcon wifiIcon = getWifiIcon();
        WifiIcon.Visible visible = wifiIcon instanceof WifiIcon.Visible ? (WifiIcon.Visible) wifiIcon : null;
        if (visible != null) {
            return visible.getIcon();
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Wifi, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public String getSlotName() {
        return this.slotName;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Wifi, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public boolean getVisible() {
        return getWifiIcon() instanceof WifiIcon.Visible;
    }
}
