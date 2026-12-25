package com.oplus.systemui.qs.tiles;

import android.content.Intent;
import android.hardware.SensorPrivacyManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Switch;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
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
import com.android.systemui.qs.tiles.RotationLockTile;
import com.android.systemui.rotation.impl.RotationPolicyWrapperImpl;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.RotationLockController;
import com.android.systemui.statusbar.policy.RotationLockControllerImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusRotationLockTile extends RotationLockTile {
    private final RotationLockController.RotationLockControllerCallback callback;
    private final RotationLockController rotationLockController;
    public boolean rotationLocked;

    public OplusRotationLockTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, RotationLockController rotationLockController, SensorPrivacyManager sensorPrivacyManager, BatteryController batteryController, SecureSettings secureSettings) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger, rotationLockController, sensorPrivacyManager, batteryController, secureSettings);
        this.rotationLockController = rotationLockController;
        OplusRotationLockTile$callback$1 oplusRotationLockTile$callback$1 = new OplusRotationLockTile$callback$1();
        oplusRotationLockTile$callback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.callback = oplusRotationLockTile$callback$1;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        super.dump(printWriter, strArr);
        printWriter.print("    ");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "rotationLocked：", this.rotationLocked);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_rotation_inactive);
    }

    @Override // com.android.systemui.qs.tiles.RotationLockTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return new Intent("android.settings.DISPLAY_SETTINGS");
    }

    @Override // com.android.systemui.qs.tiles.RotationLockTile, com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_rotation_unlocked_label);
    }

    @Override // com.android.systemui.qs.tiles.RotationLockTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        ((RotationLockControllerImpl) this.rotationLockController).mRotationPolicy.setRotationLock(((QSTile.BooleanState) this.mState).value, "RotationLockTile#handleClick");
        refreshState(null);
    }

    @Override // com.android.systemui.qs.tiles.RotationLockTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        ((RotationLockControllerImpl) this.rotationLockController).removeCallback(this.callback);
    }

    @Override // com.android.systemui.qs.tiles.RotationLockTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        super.handleInitialize();
        ((RotationLockControllerImpl) this.rotationLockController).addCallback(this.callback);
    }

    @Override // com.android.systemui.qs.tiles.RotationLockTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        this.rotationLocked = bool != null ? bool.booleanValue() : ((RotationPolicyWrapperImpl) ((RotationLockControllerImpl) this.rotationLockController).mRotationPolicy).isRotationLocked();
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            sbM16m.append("handleUpdateState: argBoolean=" + bool + " rotationLocked=" + this.rotationLocked);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        booleanState.value = !this.rotationLocked;
        booleanState.label = this.mContext.getString(R.string.quick_settings_rotation_unlocked_label);
        booleanState.icon = QSTileImpl.ResourceIcon.get(this.rotationLocked ? R.drawable.status_bar_qs_rotation_inactive : R.drawable.status_bar_qs_rotation_active);
        booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_rotation);
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
        booleanState.state = booleanState.value ? 2 : 1;
    }

    @Override // com.android.systemui.qs.tiles.RotationLockTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.lottiePrefix = "qs_rotation_lottie";
        booleanState.lottieSupport = 17;
        booleanState.toggleable = true;
        booleanState.colorfulConfig = QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_RED_COLOR;
        return booleanState;
    }
}
