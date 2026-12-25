package com.android.systemui.qs.tiles;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.safetycenter.SafetyCenterManager;
import android.text.TextUtils;
import android.widget.Switch;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.manager.OplusSystemUiManagerEx;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.OplusQuickSettingsExKt;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.qs.tiles.OplusCameraToggleTile;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class SensorPrivacyToggleTile extends QSTileImpl implements IndividualSensorPrivacyController.Callback {
    public boolean mIsSafetyCenterEnabled;
    public final KeyguardStateController mKeyguard;
    public final SafetyCenterManager mSafetyCenterManager;
    public final IndividualSensorPrivacyController mSensorPrivacyController;

    public SensorPrivacyToggleTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, MetricsLogger metricsLogger, FalsingManager falsingManager, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, IndividualSensorPrivacyController individualSensorPrivacyController, KeyguardStateController keyguardStateController, SafetyCenterManager safetyCenterManager) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mSensorPrivacyController = individualSensorPrivacyController;
        this.mKeyguard = keyguardStateController;
        this.mSafetyCenterManager = safetyCenterManager;
    }

    public abstract int getIconRes(boolean z);

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return this.mIsSafetyCenterEnabled ? new Intent("android.settings.PRIVACY_CONTROLS") : new Intent("android.settings.PRIVACY_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 0;
    }

    public abstract String getRestriction();

    public abstract int getSensorId();

    public int getUnavailableIconRes() {
        return getIconRes(true);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        int sensorId = getSensorId();
        IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl = (IndividualSensorPrivacyControllerImpl) this.mSensorPrivacyController;
        boolean zIsSensorBlocked = individualSensorPrivacyControllerImpl.isSensorBlocked(sensorId);
        if (individualSensorPrivacyControllerImpl.mSensorPrivacyManager.requiresAuthentication()) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguard;
            if (keyguardStateControllerImpl.mSecure && keyguardStateControllerImpl.mShowing) {
                Context context = this.mContext;
                SensorPrivacyToggleTile$$ExternalSyntheticLambda0 sensorPrivacyToggleTile$$ExternalSyntheticLambda0 = new SensorPrivacyToggleTile$$ExternalSyntheticLambda0(0);
                sensorPrivacyToggleTile$$ExternalSyntheticLambda0.f$0 = this;
                sensorPrivacyToggleTile$$ExternalSyntheticLambda0.f$1 = zIsSensorBlocked;
                VarHandle.storeStoreFence();
                OplusQuickSettingsExKt.postQSRunnableUnlockDevice(this.mActivityStarter, context, sensorPrivacyToggleTile$$ExternalSyntheticLambda0);
                return;
            }
        }
        if (!((OplusSystemUiManagerEx) DependencyEx.sDependency.getDependency(OplusSystemUiManagerEx.class)).isCalledPreviewStatusFalse() || !(this instanceof OplusCameraToggleTile)) {
            individualSensorPrivacyControllerImpl.setSensorBlocked(1, getSensorId(), !zIsSensorBlocked);
            return;
        }
        SensorPrivacyToggleTile$$ExternalSyntheticLambda0 sensorPrivacyToggleTile$$ExternalSyntheticLambda02 = new SensorPrivacyToggleTile$$ExternalSyntheticLambda0(1);
        sensorPrivacyToggleTile$$ExternalSyntheticLambda02.f$0 = this;
        sensorPrivacyToggleTile$$ExternalSyntheticLambda02.f$1 = zIsSensorBlocked;
        VarHandle.storeStoreFence();
        this.mHandler.postDelayed(sensorPrivacyToggleTile$$ExternalSyntheticLambda02, 200L);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleDestroy() {
        super.handleDestroy();
        ((IndividualSensorPrivacyControllerImpl) this.mSensorPrivacyController).removeCallback(this);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        this.mIsSafetyCenterEnabled = this.mSafetyCenterManager.isSafetyCenterEnabled();
        ((IndividualSensorPrivacyControllerImpl) this.mSensorPrivacyController).addCallback(this);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        if (isTileUnavailable()) {
            booleanState.icon = QSTileImpl.ResourceIcon.get(getUnavailableIconRes());
            booleanState.state = 0;
            booleanState.value = false;
            booleanState.secondaryLabel = this.mContext.getString(R.string.quick_settings_camera_mic_blocked);
            CharSequence tileLabel = getTileLabel();
            booleanState.label = tileLabel;
            booleanState.contentDescription = tileLabel;
            booleanState.expandedAccessibilityClassName = Switch.class.getName();
            return;
        }
        boolean zIsSensorBlocked = obj == null ? ((IndividualSensorPrivacyControllerImpl) this.mSensorPrivacyController).isSensorBlocked(getSensorId()) : ((Boolean) obj).booleanValue();
        checkIfRestrictionEnforcedByAdminOnly(getRestriction(), booleanState);
        booleanState.icon = QSTileImpl.maybeLoadResourceIcon(getIconRes(zIsSensorBlocked), this.mContext);
        booleanState.state = zIsSensorBlocked ? 1 : 2;
        booleanState.value = !zIsSensorBlocked;
        booleanState.label = getTileLabel();
        Context context = this.mContext;
        if (zIsSensorBlocked) {
            booleanState.secondaryLabel = context.getString(R.string.quick_settings_camera_mic_blocked);
        } else {
            booleanState.secondaryLabel = context.getString(R.string.quick_settings_camera_mic_available);
        }
        booleanState.contentDescription = TextUtils.concat(booleanState.label, ", ", booleanState.secondaryLabel);
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
    }

    public boolean isTileUnavailable() {
        return false;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = true;
        return booleanState;
    }

    @Override // com.android.systemui.statusbar.policy.IndividualSensorPrivacyController.Callback
    public final void onSensorBlockedChanged(int i, boolean z) {
        if (i == getSensorId()) {
            refreshState(Boolean.valueOf(z));
        }
    }
}
