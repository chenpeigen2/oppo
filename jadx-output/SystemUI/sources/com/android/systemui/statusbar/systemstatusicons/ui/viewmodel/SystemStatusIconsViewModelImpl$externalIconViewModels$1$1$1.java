package com.android.systemui.statusbar.systemstatusicons.ui.viewmodel;

import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SystemStatusIconsViewModelImpl$externalIconViewModels$1$1$1 implements SystemStatusIconViewModel.External {
    public String slotName;
    public StatusBarIcon statusBarIcon;

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.External, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public String getSlotName() {
        return this.slotName;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.External
    public StatusBarIcon getStatusBarIcon() {
        return this.statusBarIcon;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.External, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public boolean getVisible() {
        return true;
    }
}
