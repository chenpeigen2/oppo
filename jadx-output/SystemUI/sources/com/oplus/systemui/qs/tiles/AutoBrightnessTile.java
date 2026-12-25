package com.oplus.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.oplus.systemui.qs.AutoBrightnessController;
import com.oplusos.systemui.common.feature.QSFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AutoBrightnessTile extends QSTileImpl implements AutoBrightnessController.AutomaticCallback {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "autobrightness";
    private final AutoBrightnessController controller;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AutoBrightnessTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, AutoBrightnessController autoBrightnessController) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.controller = autoBrightnessController;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_auto_brigtness_inactive);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return new Intent("android.settings.DISPLAY_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.state_button_brightness);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        this.controller.setAutoBrightnessOn(!((QSTile.BooleanState) this.mState).value);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        this.controller.setListening(z);
        AutoBrightnessController autoBrightnessController = this.controller;
        if (z) {
            autoBrightnessController.addCallback(this);
        } else {
            autoBrightnessController.removeCallback(this);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        boolean z = this.controller.mAutomatic;
        booleanState.label = this.mHost.getContext().getString(R.string.state_button_brightness);
        booleanState.value = z;
        booleanState.state = z ? 2 : 1;
        booleanState.icon = QSTileImpl.ResourceIcon.get(z ? R.drawable.status_bar_qs_auto_brigtness_active : R.drawable.status_bar_qs_auto_brigtness_inactive);
        booleanState.contentDescription = this.mContext.getString(R.string.state_button_brightness);
        booleanState.expandedAccessibilityClassName = Button.class.getName();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return QSFeatureOption.INSTANCE.getShouldRemoveAutoBrightness();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = true;
        return booleanState;
    }

    @Override // com.oplus.systemui.qs.AutoBrightnessController.AutomaticCallback
    public final void onAutoBrightnessChanged() {
        refreshState(null);
    }
}
