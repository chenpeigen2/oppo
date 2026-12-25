package com.android.systemui.statusbar.systemstatusicons.datasaver.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.State;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.policy.domain.interactor.DataSaverStatusInteractor;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DataSaverIconViewModel extends HydratedActivatable implements SystemStatusIconViewModel.Default {
    private final String slotName;
    private final State visible$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        DataSaverIconViewModel create(Context context);
    }

    public DataSaverIconViewModel(Context context, DataSaverStatusInteractor dataSaverStatusInteractor) {
        super(3, null, false);
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.status_bar_system_status_icons_in_compose to be enabled.");
        this.slotName = context.getString(17042144);
        this.visible$delegate = hydratedStateOf(dataSaverStatusInteractor.isEnabled(), "SystemStatus.dataSaverVisible", Boolean.FALSE);
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default
    public Icon getIcon() {
        if (getVisible()) {
            return new Icon.Resource(R.drawable.stat_sys_data_saver, new ContentDescription.Resource(R.string.accessibility_data_saver_on));
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public String getSlotName() {
        return this.slotName;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public boolean getVisible() {
        return ((Boolean) this.visible$delegate.getValue()).booleanValue();
    }
}
