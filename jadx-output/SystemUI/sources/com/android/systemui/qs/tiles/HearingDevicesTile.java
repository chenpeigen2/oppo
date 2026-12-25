package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import com.android.app.tracing.TraceUtils;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.accessibility.hearingaid.HearingDevicesChecker;
import com.android.systemui.accessibility.hearingaid.HearingDevicesDialogManager;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.BluetoothController;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class HearingDevicesTile extends QSTileImpl {
    public final AnonymousClass1 mCallback;
    public final HearingDevicesChecker mDevicesChecker;
    public final HearingDevicesDialogManager mDialogManager;
    public Boolean mIsHearingDevicesSupported;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.HearingDevicesTile$1, reason: invalid class name */
    public final class AnonymousClass1 implements BluetoothController.Callback {
        public /* synthetic */ HearingDevicesTile this$0;

        @Override // com.android.systemui.statusbar.policy.BluetoothController.Callback
        public final void onBluetoothDevicesChanged() {
            this.this$0.refreshState(null);
        }

        @Override // com.android.systemui.statusbar.policy.BluetoothController.Callback
        public final void onBluetoothStateChange(boolean z) {
            this.this$0.refreshState(null);
        }
    }

    public HearingDevicesTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, HearingDevicesDialogManager hearingDevicesDialogManager, HearingDevicesChecker hearingDevicesChecker, BluetoothController bluetoothController) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = anonymousClass1;
        this.mDialogManager = hearingDevicesDialogManager;
        this.mDevicesChecker = hearingDevicesChecker;
        bluetoothController.observe(getLifecycle(), anonymousClass1);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.qs_hearing_devices_icon);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return new Intent("android.settings.HEARING_DEVICES_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_hearing_devices_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        HearingDevicesTile$$ExternalSyntheticLambda0 hearingDevicesTile$$ExternalSyntheticLambda0 = new HearingDevicesTile$$ExternalSyntheticLambda0();
        hearingDevicesTile$$ExternalSyntheticLambda0.f$0 = this;
        hearingDevicesTile$$ExternalSyntheticLambda0.f$1 = expandable;
        VarHandle.storeStoreFence();
        this.mUiHandler.post(hearingDevicesTile$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        checkIfRestrictionEnforcedByAdminOnly("no_bluetooth", booleanState);
        String string = this.mContext.getString(R.string.quick_settings_hearing_devices_label);
        booleanState.label = string;
        booleanState.contentDescription = string;
        booleanState.icon = QSTileImpl.maybeLoadResourceIcon(R.drawable.qs_hearing_devices_icon, this.mContext);
        booleanState.forceExpandIcon = true;
        booleanState.expandedAccessibilityClassName = Button.class.getName();
        HearingDevicesChecker hearingDevicesChecker = this.mDevicesChecker;
        boolean zIsAnyPairedHearingDevice = hearingDevicesChecker.isAnyPairedHearingDevice();
        if (hearingDevicesChecker.isAnyActiveHearingDevice()) {
            booleanState.state = 2;
            booleanState.secondaryLabel = this.mContext.getString(R.string.quick_settings_hearing_devices_connected);
        } else if (zIsAnyPairedHearingDevice) {
            booleanState.state = 1;
            booleanState.secondaryLabel = this.mContext.getString(R.string.quick_settings_hearing_devices_disconnected);
        } else {
            booleanState.state = 1;
            booleanState.secondaryLabel = "";
        }
        booleanState.stateDescription = booleanState.secondaryLabel;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        if (this.mIsHearingDevicesSupported == null) {
            HearingDevicesChecker hearingDevicesChecker = this.mDevicesChecker;
            Objects.requireNonNull(hearingDevicesChecker);
            HearingDevicesTile$$ExternalSyntheticLambda1 hearingDevicesTile$$ExternalSyntheticLambda1 = new HearingDevicesTile$$ExternalSyntheticLambda1();
            hearingDevicesTile$$ExternalSyntheticLambda1.f$0 = hearingDevicesChecker;
            VarHandle.storeStoreFence();
            this.mIsHearingDevicesSupported = (Boolean) TraceUtils.trace("HearingDevicesTile#isHearingDeviceSupported", hearingDevicesTile$$ExternalSyntheticLambda1);
        }
        return this.mIsHearingDevicesSupported.booleanValue();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.BooleanState();
    }
}
