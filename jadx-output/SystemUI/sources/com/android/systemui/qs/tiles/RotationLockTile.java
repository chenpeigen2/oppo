package com.android.systemui.qs.tiles;

import android.R;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.SensorPrivacyManager;
import android.os.Handler;
import android.os.Looper;
import android.widget.Switch;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.UserSettingObserver;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.rotation.impl.RotationPolicyWrapperImpl;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.RotationLockController;
import com.android.systemui.statusbar.policy.RotationLockControllerImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.wrapper.CameraRotationSettingProviderImpl;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class RotationLockTile extends QSTileImpl implements BatteryController.BatteryStateChangeCallback {
    public final boolean mAllowRotationResolver;
    public final BatteryController mBatteryController;
    public final RotationLockController mController;
    public final SensorPrivacyManager mPrivacyManager;
    public final RotationLockTile$$ExternalSyntheticLambda0 mSensorPrivacyChangedListener;
    public final AnonymousClass1 mSetting;

    /* JADX WARN: Type inference failed for: r2v3, types: [com.android.systemui.qs.tiles.RotationLockTile$1] */
    public RotationLockTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, RotationLockController rotationLockController, SensorPrivacyManager sensorPrivacyManager, BatteryController batteryController, SecureSettings secureSettings) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        QSTileImpl.maybeLoadResourceIcon(R.drawable.input_method_fullscreen_background, this.mContext);
        RotationLockTile$$ExternalSyntheticLambda0 rotationLockTile$$ExternalSyntheticLambda0 = new RotationLockTile$$ExternalSyntheticLambda0();
        rotationLockTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSensorPrivacyChangedListener = rotationLockTile$$ExternalSyntheticLambda0;
        this.mController = rotationLockController;
        this.mPrivacyManager = sensorPrivacyManager;
        this.mBatteryController = batteryController;
        this.mSetting = new UserSettingObserver(secureSettings, this.mHandler, qSHost.getUserContext().getUserId()) { // from class: com.android.systemui.qs.tiles.RotationLockTile.1
            @Override // com.android.systemui.qs.UserSettingObserver
            public final void handleValueChanged(int i, boolean z) {
                RotationLockTile.this.handleRefreshState(null);
            }
        };
        this.mAllowRotationResolver = this.mContext.getResources().getBoolean(R.bool.config_allowTheaterModeWakeFromLidSwitch);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return new Intent("android.settings.AUTO_ROTATE_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return AFConstants.ACTION_DEVICE_HANDLE_RECONNECT_INTENT;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return ((QSTile.BooleanState) getState()).label;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        boolean z = ((QSTile.BooleanState) this.mState).value;
        ((RotationLockControllerImpl) this.mController).mRotationPolicy.setRotationLock(z, "RotationLockTile#handleClick");
        refreshState(Boolean.valueOf(!z));
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleDestroy() {
        super.handleDestroy();
        setListening(false);
        this.mPrivacyManager.removeSensorPrivacyListener(2, this.mSensorPrivacyChangedListener);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleInitialize() {
        this.mPrivacyManager.addSensorPrivacyListener(2, this.mSensorPrivacyChangedListener);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        PackageManager packageManager;
        String rotationResolverPackageName;
        RotationLockControllerImpl rotationLockControllerImpl = (RotationLockControllerImpl) this.mController;
        boolean zIsRotationLocked = ((RotationPolicyWrapperImpl) rotationLockControllerImpl.mRotationPolicy).isRotationLocked();
        boolean z = this.mAllowRotationResolver && !((BatteryControllerImpl) this.mBatteryController).mPowerSave && !this.mPrivacyManager.isSensorPrivacyEnabled(2) && (rotationResolverPackageName = (packageManager = this.mContext.getPackageManager()).getRotationResolverPackageName()) != null && packageManager.checkPermission("android.permission.CAMERA", rotationResolverPackageName) == 0 && ((CameraRotationSettingProviderImpl) rotationLockControllerImpl.mCameraRotationSettingProvider).isCameraRotationEnabled();
        booleanState.value = !zIsRotationLocked;
        booleanState.label = this.mContext.getString(com.android.systemui.R.string.quick_settings_rotation_unlocked_label);
        booleanState.icon = QSTileImpl.maybeLoadResourceIcon(com.android.systemui.R.drawable.qs_auto_rotate_icon_off, this.mContext);
        booleanState.contentDescription = this.mContext.getString(com.android.systemui.R.string.accessibility_quick_settings_rotation);
        if (zIsRotationLocked) {
            booleanState.secondaryLabel = "";
        } else {
            booleanState.secondaryLabel = z ? this.mContext.getResources().getString(com.android.systemui.R.string.rotation_lock_camera_rotation_on) : "";
            booleanState.icon = QSTileImpl.maybeLoadResourceIcon(com.android.systemui.R.drawable.qs_auto_rotate_icon_on, this.mContext);
        }
        booleanState.stateDescription = booleanState.secondaryLabel;
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
        booleanState.state = booleanState.value ? 2 : 1;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUserSwitch(int i) {
        setUserId(i);
        handleRefreshState(null);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        return new QSTile.BooleanState();
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onPowerSaveChanged(boolean z) {
        refreshState(null);
    }
}
