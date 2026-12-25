package com.android.systemui.qs.tiles;

import android.annotation.Nullable;
import android.bluetooth.BluetoothClass;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Button;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.Utils;
import com.android.settingslib.bluetooth.BatteryLevelsInfo;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.satellite.SatelliteDialogUtils;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.BluetoothController;
import com.android.systemui.statusbar.policy.BluetoothControllerImpl;
import com.android.systemui.util.PluralMessageFormaterKt;
import com.heytap.accessory.constant.AFConstants;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class BluetoothTile extends QSTileImpl {
    public static final Intent BLUETOOTH_SETTINGS = new Intent("android.settings.BLUETOOTH_SETTINGS");
    public CachedBluetoothDevice mBatteryCallbackRegisteredDevice;
    public final BluetoothTile$$ExternalSyntheticLambda2 mBatteryChangedCallback;

    @Nullable
    Job mClickJob;
    public final BluetoothController mController;
    public final Lazy mDetailsContentViewModel;
    public final Executor mExecutor;
    public final FeatureFlags mFeatureFlags;

    public BluetoothTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, BluetoothController bluetoothController, FeatureFlags featureFlags, Lazy lazy) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mBatteryCallbackRegisteredDevice = null;
        BluetoothTile$$ExternalSyntheticLambda2 bluetoothTile$$ExternalSyntheticLambda2 = new BluetoothTile$$ExternalSyntheticLambda2();
        bluetoothTile$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBatteryChangedCallback = bluetoothTile$$ExternalSyntheticLambda2;
        this.mController = bluetoothController;
        this.mExecutor = new HandlerExecutor(handler);
        this.mFeatureFlags = featureFlags;
        this.mDetailsContentViewModel = lazy;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean getDetailsViewModel(Consumer consumer) {
        BluetoothTile$$ExternalSyntheticLambda0 bluetoothTile$$ExternalSyntheticLambda0 = new BluetoothTile$$ExternalSyntheticLambda0(1);
        bluetoothTile$$ExternalSyntheticLambda0.f$0 = this;
        bluetoothTile$$ExternalSyntheticLambda0.f$1 = consumer;
        VarHandle.storeStoreFence();
        handleClickWithSatelliteCheck(bluetoothTile$$ExternalSyntheticLambda0);
        return true;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return new Intent("android.settings.BLUETOOTH_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return AFConstants.ACTION_DEVICE_CONNECTION_FAILED;
    }

    public final String getSecondaryLabel(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        int overallBatteryLevel;
        if (z2) {
            return this.mContext.getString(R.string.quick_settings_connecting);
        }
        if (z4) {
            return this.mContext.getString(R.string.quick_settings_bluetooth_secondary_label_transient);
        }
        List<CachedBluetoothDevice> connectedDevices = this.mController.getConnectedDevices();
        if (!z || !z3 || connectedDevices.isEmpty()) {
            return null;
        }
        if (connectedDevices.size() > 1) {
            unregisterBatteryChangedCallback();
            return PluralMessageFormaterKt.icuMessageFormat(this.mContext.getResources(), R.string.quick_settings_hotspot_secondary_label_num_devices, connectedDevices.size());
        }
        CachedBluetoothDevice cachedBluetoothDevice = connectedDevices.get(0);
        BatteryLevelsInfo batteryLevelsInfo = cachedBluetoothDevice.getBatteryLevelsInfo();
        if (batteryLevelsInfo != null) {
            overallBatteryLevel = batteryLevelsInfo.getOverallBatteryLevel();
            if (!cachedBluetoothDevice.equals(this.mBatteryCallbackRegisteredDevice)) {
                unregisterBatteryChangedCallback();
                cachedBluetoothDevice.registerCallback(this.mExecutor, this.mBatteryChangedCallback);
                this.mBatteryCallbackRegisteredDevice = cachedBluetoothDevice;
            }
        } else {
            unregisterBatteryChangedCallback();
            overallBatteryLevel = -1;
        }
        if (z5) {
            return null;
        }
        if (overallBatteryLevel > -1) {
            return this.mContext.getString(R.string.quick_settings_bluetooth_secondary_label_battery_level, Utils.formatPercentage(overallBatteryLevel));
        }
        BluetoothClass btClass = cachedBluetoothDevice.getBtClass();
        if (btClass == null) {
            return null;
        }
        if (cachedBluetoothDevice.isHearingDevice()) {
            return this.mContext.getString(R.string.quick_settings_bluetooth_secondary_label_hearing_aids);
        }
        if (btClass.doesClassMatch(1)) {
            return this.mContext.getString(R.string.quick_settings_bluetooth_secondary_label_audio);
        }
        if (btClass.doesClassMatch(0)) {
            return this.mContext.getString(R.string.quick_settings_bluetooth_secondary_label_headset);
        }
        if (btClass.doesClassMatch(3)) {
            return this.mContext.getString(R.string.quick_settings_bluetooth_secondary_label_input);
        }
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_bluetooth_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        BluetoothTile$$ExternalSyntheticLambda0 bluetoothTile$$ExternalSyntheticLambda0 = new BluetoothTile$$ExternalSyntheticLambda0(0);
        bluetoothTile$$ExternalSyntheticLambda0.f$0 = this;
        bluetoothTile$$ExternalSyntheticLambda0.f$1 = expandable;
        VarHandle.storeStoreFence();
        handleClickWithSatelliteCheck(bluetoothTile$$ExternalSyntheticLambda0);
    }

    public final void handleClickWithSatelliteCheck(Runnable runnable) {
        Job job = this.mClickJob;
        if (job == null || job.isCompleted()) {
            Context context = this.mContext;
            BluetoothTile$$ExternalSyntheticLambda5 bluetoothTile$$ExternalSyntheticLambda5 = new BluetoothTile$$ExternalSyntheticLambda5();
            bluetoothTile$$ExternalSyntheticLambda5.f$0 = runnable;
            VarHandle.storeStoreFence();
            this.mClickJob = SatelliteDialogUtils.mayStartSatelliteWarningDialog(context, this, 1, bluetoothTile$$ExternalSyntheticLambda5);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleSecondaryClick(Expandable expandable) {
        BluetoothTile$$ExternalSyntheticLambda3 bluetoothTile$$ExternalSyntheticLambda3 = new BluetoothTile$$ExternalSyntheticLambda3();
        bluetoothTile$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        handleClickWithSatelliteCheck(bluetoothTile$$ExternalSyntheticLambda3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (z) {
            return;
        }
        unregisterBatteryChangedCallback();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        checkIfRestrictionEnforcedByAdminOnly("no_bluetooth", booleanState);
        boolean z = obj == QSTileImpl.ARG_SHOW_TRANSIENT_ENABLING;
        boolean z2 = obj == QSTileImpl.ARG_SHOW_TRANSIENT_DISABLING;
        BluetoothController bluetoothController = this.mController;
        boolean z3 = z || (((BluetoothControllerImpl) bluetoothController).mEnabled && !z2);
        int i = ((BluetoothControllerImpl) bluetoothController).mConnectionState;
        boolean z4 = i == 2;
        boolean z5 = i == 1;
        boolean z6 = z || z2 || z5 || bluetoothController.getBluetoothState() == 11 || bluetoothController.getBluetoothState() == 13;
        booleanState.isTransient = z6;
        if (!z3 || !z4 || z6) {
            unregisterBatteryChangedCallback();
        }
        booleanState.dualTarget = true;
        booleanState.value = z3;
        booleanState.label = this.mContext.getString(R.string.quick_settings_bluetooth_label);
        booleanState.secondaryLabel = TextUtils.emptyIfNull(getSecondaryLabel(z3, z5, z4, booleanState.isTransient && z, false));
        booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_bluetooth);
        booleanState.stateDescription = "";
        if (z3) {
            if (z4) {
                booleanState.icon = QSTileImpl.maybeLoadResourceIcon(R.drawable.qs_bluetooth_icon_on, this.mContext);
                if (!TextUtils.isEmpty(bluetoothController.getConnectedDeviceName())) {
                    booleanState.label = bluetoothController.getConnectedDeviceName();
                }
                booleanState.stateDescription = this.mContext.getString(R.string.accessibility_bluetooth_name, booleanState.label) + ", " + ((Object) booleanState.secondaryLabel);
            } else {
                boolean z7 = booleanState.isTransient;
                Context context = this.mContext;
                if (z7) {
                    booleanState.icon = QSTileImpl.maybeLoadResourceIcon(R.drawable.qs_bluetooth_icon_search, context);
                    booleanState.stateDescription = booleanState.secondaryLabel;
                } else {
                    booleanState.icon = QSTileImpl.maybeLoadResourceIcon(R.drawable.qs_bluetooth_icon_disconnected, context);
                    booleanState.stateDescription = this.mContext.getString(R.string.accessibility_not_connected);
                }
            }
            booleanState.state = 2;
        } else {
            booleanState.icon = QSTileImpl.maybeLoadResourceIcon(R.drawable.qs_bluetooth_icon_off, this.mContext);
            booleanState.state = 1;
        }
        booleanState.expandedAccessibilityClassName = Button.class.getName();
        booleanState.forceExpandIcon = this.mFeatureFlags.isEnabled(Flags.BLUETOOTH_QS_TILE_DIALOG);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return ((BluetoothControllerImpl) this.mController).mLocalBluetoothManager != null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.handlesSecondaryClick = true;
        return booleanState;
    }

    public final void unregisterBatteryChangedCallback() {
        CachedBluetoothDevice cachedBluetoothDevice = this.mBatteryCallbackRegisteredDevice;
        if (cachedBluetoothDevice == null) {
            return;
        }
        cachedBluetoothDevice.unregisterCallback(this.mBatteryChangedCallback);
        this.mBatteryCallbackRegisteredDevice = null;
    }
}
