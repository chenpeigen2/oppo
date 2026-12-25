package com.oplus.systemui.qs.tiles;

import android.annotation.NonNull;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.telephony.SubscriptionManager;
import android.text.Html;
import android.text.TextUtils;
import android.widget.Switch;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.net.DataUsageController;
import com.android.systemui.Prefs;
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
import com.android.systemui.statusbar.connectivity.IconState;
import com.android.systemui.statusbar.connectivity.MobileDataIndicators;
import com.android.systemui.statusbar.connectivity.NetworkController;
import com.android.systemui.statusbar.connectivity.NetworkControllerImpl;
import com.android.systemui.statusbar.connectivity.SignalCallback;
import com.android.systemui.statusbar.connectivity.WifiIndicators;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.heytap.accessory.constant.AFConstants;
import com.oplusos.systemui.common.feature.StatusBarFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class CellularTile extends QSTileImpl {
    public final NetworkController mController;
    public final DataUsageController mDataController;
    public final KeyguardStateController mKeyguard;
    public boolean mLastWifiVisible;
    public final CellSignalCallback mSignalCallback;
    public boolean mWifiVisible;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CallbackInfo {
        public CharSequence dataContentDescription;
        public CharSequence dataSubscriptionName;
        public boolean multipleSubs;
        public boolean noSim;
        public boolean roaming;
        public int subId;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class CellSignalCallback implements SignalCallback {
        public CallbackInfo mInfo;
        public /* synthetic */ CellularTile this$0;

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setCallIndicator(IconState iconState, int i) {
            super.setCallIndicator(iconState, i);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setEthernetIndicators(IconState iconState) {
            super.setEthernetIndicators(iconState);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setHasAnySimReady(boolean z) {
            super.setHasAnySimReady(z);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setIsAirplaneMode(IconState iconState) {
            super.setIsAirplaneMode(iconState);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public void setMobileDataEnabled(boolean z) {
            this.this$0.toggleMobileDataEnabled(z);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public void setMobileDataIndicators(@NonNull MobileDataIndicators mobileDataIndicators) {
            CellularTile cellularTile = this.this$0;
            NetworkController networkController = cellularTile.mController;
            CallbackInfo callbackInfo = this.mInfo;
            if (mobileDataIndicators.qsIcon == null) {
                return;
            }
            callbackInfo.dataSubscriptionName = networkController.getMobileDataNetworkName();
            callbackInfo.dataContentDescription = mobileDataIndicators.qsDescription != null ? mobileDataIndicators.typeContentDescriptionHtml : null;
            callbackInfo.roaming = mobileDataIndicators.roaming;
            callbackInfo.multipleSubs = networkController.getNumberSubscriptions() > 1;
            callbackInfo.subId = mobileDataIndicators.subId;
            cellularTile.refreshState(callbackInfo);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public final void setNoSims(boolean z, boolean z2) {
            CellularTile cellularTile = this.this$0;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, cellularTile.TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("setNoSims show:", " simDetected:", z, z2));
            }
            CallbackInfo callbackInfo = this.mInfo;
            callbackInfo.noSim = z && !z2;
            cellularTile.refreshState(callbackInfo);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setSubs(List list) {
            super.setSubs(list);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public void setWifiIndicators(WifiIndicators wifiIndicators) {
            CellularTile cellularTile = this.this$0;
            StatusBarFeatureOption.INSTANCE.getClass();
            if (StatusBarFeatureOption.isSystemUiExpSignalUi) {
                IconState iconState = wifiIndicators.statusIcon;
                if (iconState != null) {
                    cellularTile.mWifiVisible = iconState.visible;
                }
                if (cellularTile.mLastWifiVisible != cellularTile.mWifiVisible) {
                    cellularTile.refreshState(cellularTile.mSignalCallback.mInfo);
                }
                cellularTile.mLastWifiVisible = cellularTile.mWifiVisible;
            }
        }
    }

    public CellularTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, NetworkController networkController, KeyguardStateController keyguardStateController) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        CellSignalCallback cellSignalCallback = new CellSignalCallback();
        cellSignalCallback.this$0 = this;
        cellSignalCallback.mInfo = new CallbackInfo();
        VarHandle.storeStoreFence();
        this.mSignalCallback = cellSignalCallback;
        this.mWifiVisible = false;
        this.mLastWifiVisible = false;
        this.mController = networkController;
        this.mKeyguard = keyguardStateController;
        this.mDataController = networkController.getMobileDataController();
    }

    public static Intent getCellularSettingIntent() {
        Intent intent = new Intent("android.settings.NETWORK_OPERATOR_SETTINGS");
        if (SubscriptionManager.getDefaultDataSubscriptionId() != -1) {
            intent.putExtra("android.provider.extra.SUB_ID", SubscriptionManager.getDefaultDataSubscriptionId());
        }
        return intent;
    }

    public CharSequence appendMobileDataType(CharSequence charSequence, CharSequence charSequence2) {
        return TextUtils.isEmpty(charSequence2) ? Html.fromHtml(((String) charSequence).toString(), 0) : TextUtils.isEmpty(charSequence) ? Html.fromHtml(charSequence2.toString(), 0) : Html.fromHtml(this.mContext.getString(R.string.mobile_carrier_text_format, charSequence, charSequence2), 0);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return ((QSTile.BooleanState) getState()).state == 0 ? new Intent("android.settings.WIRELESS_SETTINGS") : getCellularSettingIntent();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return AFConstants.ACTION_DEVICE_DETACHED;
    }

    public CharSequence getMobileDataContentName(CallbackInfo callbackInfo) {
        if (!callbackInfo.roaming || TextUtils.isEmpty(callbackInfo.dataContentDescription)) {
            return callbackInfo.roaming ? this.mContext.getString(R.string.data_connection_roaming) : callbackInfo.dataContentDescription;
        }
        return this.mContext.getString(R.string.mobile_data_text_format, this.mContext.getString(R.string.data_connection_roaming), callbackInfo.dataContentDescription.toString());
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_cellular_detail_title);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        if (((QSTile.BooleanState) getState()).state == 0) {
            return;
        }
        DataUsageController dataUsageController = this.mDataController;
        if (!dataUsageController.getTelephonyManager().isDataEnabled()) {
            dataUsageController.setMobileDataEnabled(true);
            return;
        }
        if (Prefs.getBoolean(this.mContext, "QsHasTurnedOffMobileData", false)) {
            dataUsageController.setMobileDataEnabled(false);
            return;
        }
        NetworkController networkController = this.mController;
        String mobileDataNetworkName = networkController.getMobileDataNetworkName();
        boolean zIsMobileDataNetworkInService = ((NetworkControllerImpl) networkController).isMobileDataNetworkInService();
        if (TextUtils.isEmpty(mobileDataNetworkName) || !zIsMobileDataNetworkInService) {
            mobileDataNetworkName = this.mContext.getString(R.string.mobile_data_disable_message_default_carrier);
        }
        AlertDialog.Builder negativeButton = new AlertDialog.Builder(this.mContext).setTitle(R.string.mobile_data_disable_title).setMessage(this.mContext.getString(R.string.mobile_data_disable_message, mobileDataNetworkName)).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null);
        CellularTile$$ExternalSyntheticLambda0 cellularTile$$ExternalSyntheticLambda0 = new CellularTile$$ExternalSyntheticLambda0();
        cellularTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AlertDialog alertDialogCreate = negativeButton.setPositiveButton(android.R.string.app_streaming_blocked_message_for_permission_request, cellularTile$$ExternalSyntheticLambda0).create();
        alertDialogCreate.getWindow().setType(2009);
        SystemUIDialog.setShowForAllUsers(alertDialogCreate, true);
        SystemUIDialog.registerDismissListener(alertDialogCreate, null);
        SystemUIDialog.setWindowOnTop(alertDialogCreate, ((KeyguardStateControllerImpl) this.mKeyguard).mShowing);
        alertDialogCreate.show();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleDestroy() {
        super.handleDestroy();
        ((NetworkControllerImpl) this.mController).removeCallback(this.mSignalCallback);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleInitialize() {
        ((NetworkControllerImpl) this.mController).addCallback(this.mSignalCallback);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleSecondaryClick(Expandable expandable) {
        handleLongClick(expandable);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        CallbackInfo callbackInfo = (CallbackInfo) obj;
        if (callbackInfo == null) {
            callbackInfo = this.mSignalCallback.mInfo;
        }
        Resources resources = this.mContext.getResources();
        booleanState.label = resources.getString(R.string.mobile_data);
        DataUsageController dataUsageController = this.mDataController;
        boolean z = dataUsageController.isMobileDataSupported() && dataUsageController.getTelephonyManager().isDataEnabled();
        booleanState.value = z;
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
        if (callbackInfo.noSim) {
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.ic_qs_no_sim);
        } else {
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.ic_swap_vert);
        }
        if (callbackInfo.noSim) {
            booleanState.state = 0;
            booleanState.secondaryLabel = resources.getString(R.string.keyguard_missing_sim_message_short);
        } else if (z) {
            booleanState.state = 2;
            booleanState.secondaryLabel = appendMobileDataType(callbackInfo.multipleSubs ? callbackInfo.dataSubscriptionName : "", getMobileDataContentName(callbackInfo));
        } else {
            booleanState.state = 1;
            booleanState.secondaryLabel = resources.getString(R.string.cell_data_off);
        }
        booleanState.contentDescription = booleanState.label;
        if (booleanState.state == 1) {
            booleanState.stateDescription = "";
        } else {
            booleanState.stateDescription = booleanState.secondaryLabel;
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public boolean isAvailable() {
        return ((NetworkControllerImpl) this.mController).mHasMobileDataFeature && this.mHost.getUserContext().getUserId() == 0;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = true;
        return booleanState;
    }

    public void toggleMobileDataEnabled(boolean z) {
    }
}
