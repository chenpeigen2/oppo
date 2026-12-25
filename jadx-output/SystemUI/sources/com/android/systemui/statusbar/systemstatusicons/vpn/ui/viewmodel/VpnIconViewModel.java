package com.android.systemui.statusbar.systemstatusicons.vpn.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.State;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.policy.vpn.domain.interactor.VpnInteractor;
import com.android.systemui.statusbar.policy.vpn.shared.model.VpnState;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VpnIconViewModel extends HydratedActivatable implements SystemStatusIconViewModel.Default {
    private final Context context;
    private final String slotName;
    private final State vpnState$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        VpnIconViewModel create(Context context);
    }

    public VpnIconViewModel(Context context, VpnInteractor vpnInteractor) {
        super(3, null, false);
        this.context = context;
        this.vpnState$delegate = hydratedStateOf(vpnInteractor.getVpnState(), "SystemStatus.vpnState", new VpnState(false, false, false));
        this.slotName = context.getString(17042169);
    }

    private final VpnState getVpnState() {
        return (VpnState) this.vpnState$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default
    public Icon getIcon() {
        VpnState vpnState = getVpnState();
        if (!vpnState.isEnabled) {
            return null;
        }
        boolean z = vpnState.isBranded;
        boolean z2 = vpnState.isValidated;
        return new Icon.Resource(z ? z2 ? R.drawable.stat_sys_branded_vpn : R.drawable.stat_sys_no_internet_branded_vpn : z2 ? R.drawable.stat_sys_vpn_ic : R.drawable.stat_sys_no_internet_vpn_ic, new ContentDescription.Resource(R.string.accessibility_vpn_on));
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public String getSlotName() {
        return this.slotName;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public boolean getVisible() {
        return getVpnState().isEnabled;
    }
}
