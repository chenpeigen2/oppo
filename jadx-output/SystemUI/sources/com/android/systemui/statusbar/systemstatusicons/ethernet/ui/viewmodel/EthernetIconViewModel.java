package com.android.systemui.statusbar.systemstatusicons.ethernet.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.State;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class EthernetIconViewModel extends HydratedActivatable implements SystemStatusIconViewModel.Default {
    private final State icon$delegate;
    private final String slotName;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        EthernetIconViewModel create(Context context);
    }

    public EthernetIconViewModel(Context context, EthernetInteractor ethernetInteractor) {
        super(3, null, false);
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.status_bar_system_status_icons_in_compose to be enabled.");
        this.slotName = context.getString(17042145);
        this.icon$delegate = hydratedStateOf(ethernetInteractor.getIcon(), null, null);
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default
    public Icon getIcon() {
        return (Icon) this.icon$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public String getSlotName() {
        return this.slotName;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public boolean getVisible() {
        return getIcon() != null;
    }
}
