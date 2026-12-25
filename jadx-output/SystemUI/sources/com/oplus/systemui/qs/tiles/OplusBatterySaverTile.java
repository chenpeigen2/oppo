package com.oplus.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Switch;
import com.android.internal.logging.MetricsLogger;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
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
import com.android.systemui.qs.tiles.BatterySaverTile;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusBatterySaverTile extends BatterySaverTile {
    private static final String BATTERY_PACKAGE_NAME = "com.oplus.battery";
    public static final Companion Companion = new Companion();
    private static final String POWER_SAVE_CLASS_NAME = "com.oplus.powermanager.fuelgaue.PowerConsumptionActivity";
    private static final String SETTINGS_BATTERY_MODE_PREF = "battery_mode_pref";
    private static final String SETTINGS_FRAGMENT_ARGS_KEY = ":settings:fragment_args_key";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public OplusBatterySaverTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, BatteryController batteryController, SecureSettings secureSettings) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger, batteryController, secureSettings);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_battery_inactive);
    }

    @Override // com.android.systemui.qs.tiles.BatterySaverTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        Intent longClickIntent = super.getLongClickIntent();
        if (longClickIntent != null) {
            longClickIntent.setClassName(BATTERY_PACKAGE_NAME, POWER_SAVE_CLASS_NAME);
            longClickIntent.putExtra(":settings:fragment_args_key", SETTINGS_BATTERY_MODE_PREF);
        }
        return longClickIntent;
    }

    @Override // com.android.systemui.qs.tiles.BatterySaverTile, com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.state_button_powersavingmode);
    }

    @Override // com.android.systemui.qs.tiles.BatterySaverTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        super.handleClick(expandable);
        LogUtil.i$default(LogUtil.TAG_QS, this.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("handleClick state=", ((QSTile.BooleanState) getState()).state, ", mPowerSave=", this.mPowerSave), null, 8);
    }

    @Override // com.android.systemui.qs.tiles.BatterySaverTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        int i = this.mPowerSave ? 2 : 1;
        booleanState.state = i;
        booleanState.icon = QSTileImpl.ResourceIcon.get(i != 1 ? i != 2 ? R.drawable.status_bar_qs_battery_unavailable : R.drawable.status_bar_qs_battery_active : R.drawable.status_bar_qs_battery_inactive);
        String string = this.mContext.getString(R.string.state_button_powersavingmode);
        booleanState.label = string;
        booleanState.contentDescription = string;
        booleanState.value = this.mPowerSave;
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        if (FeatureOption.INSTANCE.isDisablePowerSave(this.mContext)) {
            return false;
        }
        QSFeatureOption qSFeatureOption = QSFeatureOption.INSTANCE;
        if (qSFeatureOption.isSuperPowerModeDisabled(this.mContext)) {
            return false;
        }
        qSFeatureOption.getClass();
        return !QSFeatureOption.isPowerSaveCustomTileSupport;
    }

    @Override // com.android.systemui.qs.tiles.BatterySaverTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.lottiePrefix = "qs_battery_lottie";
        booleanState.lottieSupport = 16;
        booleanState.toggleable = true;
        booleanState.colorfulConfig = QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_YELLOW_COLOR;
        return booleanState;
    }

    @Override // com.android.systemui.qs.tiles.BatterySaverTile, com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onBatteryLevelChanged(int i, boolean z, boolean z2) {
        String str = this.TAG;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("onBatteryLevelChanged level=", i, ", pluggedIn=", ", charging=", z);
        sbM.append(z2);
        LogUtil.i$default(LogUtil.TAG_QS, str, sbM.toString(), null, 8);
        super.onBatteryLevelChanged(i, z, z2);
    }

    @Override // com.android.systemui.qs.tiles.BatterySaverTile, com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onPowerSaveChanged(boolean z) {
        LogUtil.i$default(LogUtil.TAG_QS, this.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("onPowerSaveChanged isPowerSave=", z), null, 8);
        super.onPowerSaveChanged(z);
    }
}
