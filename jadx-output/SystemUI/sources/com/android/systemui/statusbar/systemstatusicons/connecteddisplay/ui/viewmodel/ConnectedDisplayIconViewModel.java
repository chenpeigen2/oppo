package com.android.systemui.statusbar.systemstatusicons.connecteddisplay.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.State;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ConnectedDisplayIconViewModel extends HydratedActivatable implements SystemStatusIconViewModel.Default {
    private final Context context;
    private final String slotName;
    private final State visible$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        ConnectedDisplayIconViewModel create(Context context);
    }

    public ConnectedDisplayIconViewModel(Context context, ConnectedDisplayInteractor connectedDisplayInteractor) {
        super(3, null, false);
        this.context = context;
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.status_bar_system_status_icons_in_compose to be enabled.");
        this.slotName = context.getString(17042142);
        StateFlow connectedDisplayState = connectedDisplayInteractor.getConnectedDisplayState();
        ConnectedDisplayIconViewModel$special$$inlined$map$1 connectedDisplayIconViewModel$special$$inlined$map$1 = new ConnectedDisplayIconViewModel$special$$inlined$map$1();
        connectedDisplayIconViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = connectedDisplayState;
        connectedDisplayIconViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.visible$delegate = hydratedStateOf(connectedDisplayIconViewModel$special$$inlined$map$1, null, Boolean.FALSE);
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default
    public Icon getIcon() {
        if (getVisible()) {
            return new Icon.Resource(R.drawable.stat_sys_connected_display, new ContentDescription.Resource(R.string.connected_display_icon_desc));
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
