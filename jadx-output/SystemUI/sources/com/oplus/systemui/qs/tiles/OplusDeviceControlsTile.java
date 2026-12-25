package com.oplus.systemui.qs.tiles;

import android.os.Handler;
import android.os.Looper;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.ui.SelectedItem;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.DeviceControlsTile;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusDeviceControlsTile extends DeviceControlsTile {
    private final ControlsComponent controlsComponent;

    public OplusDeviceControlsTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, ControlsComponent controlsComponent, PanelInteractor panelInteractor) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger, controlsComponent, panelInteractor);
        this.controlsComponent = controlsComponent;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_device_control_inactive);
    }

    @Override // com.android.systemui.qs.tiles.DeviceControlsTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleLongClick(Expandable expandable) {
        handleClick(expandable);
    }

    @Override // com.android.systemui.qs.tiles.DeviceControlsTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.State state, Object obj) {
        state.label = getTileLabel();
        state.functionName.setMainText(getTileLabel());
        state.contentDescription = state.label;
        if (!this.controlsComponent.featureEnabled || !getHasControlsApps().get()) {
            state.state = 0;
            state.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_device_control_unavailable);
            return;
        }
        if (this.controlsComponent.getVisibility() == ControlsComponent.Visibility.AVAILABLE) {
            SelectedItem preferredSelection = this.controlsComponent.getControlsController().get().getPreferredSelection();
            state.state = ((preferredSelection instanceof SelectedItem.StructureItem) && ((SelectedItem.StructureItem) preferredSelection).getStructure().getControls().isEmpty()) ? 1 : 2;
            CharSequence name = preferredSelection.getName();
            if (Intrinsics.areEqual(name, getTileLabel())) {
                name = null;
            }
            state.secondaryLabel = name;
            state.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_device_control_active);
        } else {
            state.state = 1;
            state.secondaryLabel = this.mContext.getText(R.string.controls_tile_locked);
            state.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_device_control_inactive);
        }
        state.stateDescription = state.secondaryLabel;
    }

    @Override // com.android.systemui.qs.tiles.DeviceControlsTile, com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return this.controlsComponent.getControlsController().isPresent();
    }

    @Override // com.android.systemui.qs.tiles.DeviceControlsTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.State newTileState() {
        QSTile.State state = new QSTile.State();
        state.state = 0;
        state.toggleable = true;
        return state;
    }
}
