package com.android.systemui.statusbar.systemstatusicons.zenmode.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.State;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.statusbar.policy.domain.model.ZenModeInfo;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ZenModeIconViewModel extends HydratedActivatable implements SystemStatusIconViewModel.Default {
    private final Context context;
    private final String slotName;
    private final State zenModeState$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        ZenModeIconViewModel create(Context context);
    }

    public ZenModeIconViewModel(Context context, ZenModeInteractor zenModeInteractor) {
        super(3, null, false);
        this.context = context;
        this.slotName = context.getString(17042172);
        this.zenModeState$delegate = hydratedStateOf(zenModeInteractor.getMainActiveMode(), "SystemStatus.zenModeState", null);
    }

    private final ZenModeInfo getZenModeState() {
        return (ZenModeInfo) this.zenModeState$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default
    public Icon getIcon() {
        ZenModeInfo zenModeState = getZenModeState();
        if (zenModeState != null) {
            return zenModeState.getIcon();
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public String getSlotName() {
        return this.slotName;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public boolean getVisible() {
        return getZenModeState() != null;
    }
}
