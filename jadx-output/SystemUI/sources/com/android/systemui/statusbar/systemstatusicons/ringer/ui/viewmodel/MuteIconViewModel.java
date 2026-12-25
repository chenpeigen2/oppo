package com.android.systemui.statusbar.systemstatusicons.ringer.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.State;
import com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MuteIconViewModel extends HydratedActivatable implements SystemStatusIconViewModel.Default {
    private final String slotName;
    private final State visible$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        MuteIconViewModel create(Context context);
    }

    public MuteIconViewModel(Context context, AudioVolumeInteractor audioVolumeInteractor) {
        super(3, null, false);
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.status_bar_system_status_icons_in_compose to be enabled.");
        this.slotName = context.getString(17042153);
        StateFlow ringerMode = audioVolumeInteractor.getRingerMode();
        MuteIconViewModel$special$$inlined$map$1 muteIconViewModel$special$$inlined$map$1 = new MuteIconViewModel$special$$inlined$map$1();
        muteIconViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = ringerMode;
        VarHandle.storeStoreFence();
        this.visible$delegate = hydratedStateOf(muteIconViewModel$special$$inlined$map$1, "SystemStatus.muteVisible", Boolean.FALSE);
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default
    public Icon getIcon() {
        if (getVisible()) {
            return new Icon.Resource(R.drawable.stat_sys_ringer_silent, new ContentDescription.Resource(R.string.accessibility_ringer_silent));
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
