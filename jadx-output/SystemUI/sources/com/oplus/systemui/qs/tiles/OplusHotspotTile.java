package com.oplus.systemui.qs.tiles;

import android.content.Context;
import android.content.Intent;
import android.net.wifi.SoftApConfiguration;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.text.BidiFormatter;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.TaskbarDelegate$1$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.data.utils.QSFlowExKt;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tile.QSTileEx;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.HotspotTile;
import com.android.systemui.statusbar.connectivity.IconState;
import com.android.systemui.statusbar.connectivity.MobileDataIndicators;
import com.android.systemui.statusbar.connectivity.NetworkController;
import com.android.systemui.statusbar.connectivity.NetworkControllerImpl;
import com.android.systemui.statusbar.connectivity.SignalCallback;
import com.android.systemui.statusbar.connectivity.WifiIndicators;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.AirplaneModeRepository;
import com.android.systemui.statusbar.policy.DataSaverController;
import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import com.android.systemui.statusbar.policy.HotspotController;
import com.android.systemui.statusbar.policy.HotspotControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.systemui.qs.base.dialog.OplusQSDetailItems;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;
import com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor;
import com.oplus.systemui.qs.receiver.WifiApStateReceiver;
import com.oplus.systemui.qs.utils.QsOperatorUtils;
import com.oplus.systemui.statusbar.phone.policy.SatellitePolicy;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusHotspotTile extends HotspotTile {
    public final AirplaneModeRepository mAirplaneModeRepository;
    public final CoroutineContext mBgCoroutineContext;
    public final HotspotAndDataSaverCallbacks mCallbacks;
    public int mDefaultDataPhoneId;
    public int mDefaultDataSubscriptionId;
    public final HostSpotDetailAdapter mDetailAdapter;
    public final OplusQSDetailInteractor mDetailInteractor;
    public boolean mIsLocalHotspotRunning;
    public final KeyguardStateController mKeyguard;
    public final NetworkController mNetworkController;
    public boolean mNoSimError;
    public final SatellitePolicy mOplusSatellitePolicy;
    public final PanelInteractor mPanelInteractor;
    public final AnonymousClass1 mSatellitePolicyCallback;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public final HotspotSignalCallback mSignalCallback;
    public final KeyguardUpdateMonitor mUpdateMonitor;
    public final VzAuthResult mVzAuthResult;
    public final OplusHotspotTile$$ExternalSyntheticLambda1 mWifiApStateChanged;
    public final WifiManager mWifiManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.OplusHotspotTile$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements SatellitePolicy.IConnectionCallback {
        public /* synthetic */ OplusHotspotTile this$0;

        @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
        public /* bridge */ /* synthetic */ void onCarrierNameChanged(String str) {
            super.onCarrierNameChanged(str);
        }

        @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
        public final void onSatelliteConnected() {
            this.this$0.refreshState(null);
        }

        @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
        public final void onSatelliteDisConnected() {
            this.this$0.refreshState(null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class HostSpotDetailAdapter implements DetailAdapter, HotspotController.Callback {
        public OplusQSDetailItems mItems;
        public /* synthetic */ OplusHotspotTile this$0;

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
            OplusQSDetailItems oplusQSDetailItemsConvertOrInflate = OplusQSDetailItems.convertOrInflate(context, viewGroup, z);
            this.mItems = oplusQSDetailItemsConvertOrInflate;
            oplusQSDetailItemsConvertOrInflate.setTagSuffix("hotspot");
            this.mItems.setTag("hotspot");
            ((HotspotControllerImpl) this.this$0.mHotspotController).addCallback(this);
            updateItem();
            return this.mItems;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public int getMetricsCategory() {
            return 120;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Intent getSettingsIntent() {
            return this.this$0.getLongClickIntent();
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public String getTag() {
            return "hotspot";
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public CharSequence getTitle() {
            return this.this$0.mContext.getString(R.string.qs_personal_hotspot_label);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Boolean getToggleState() {
            return Boolean.valueOf(((QSTile.BooleanState) this.this$0.mState).value);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final boolean hasFooterDivider() {
            return DeviceUtil.isLandscape(this.this$0.mContext);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final void onDismiss() {
            ((HotspotControllerImpl) this.this$0.mHotspotController).removeCallback(this);
        }

        @Override // com.android.systemui.statusbar.policy.HotspotController.Callback
        public final void onHotspotChanged(int i, boolean z) {
            updateItem();
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public void setToggleState(boolean z) {
            this.this$0.onDetailToggle(QSTileEx.mapToUiState(z));
        }

        public final void updateItem() {
            OplusHotspotTile oplusHotspotTile = this.this$0;
            HotspotController hotspotController = oplusHotspotTile.mHotspotController;
            if (this.mItems == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            SoftApConfiguration softApConfiguration = oplusHotspotTile.mWifiManager.getSoftApConfiguration();
            OplusQSDetailItems.Item item = new OplusQSDetailItems.Item();
            item.line1 = BidiFormatter.getInstance().unicodeWrap(softApConfiguration.getSsid());
            item.line2 = oplusHotspotTile.mContext.getString(R.string.qs_detail_hotspot_ap_ssid);
            item.viewType = 6;
            arrayList.add(item);
            if (!((KeyguardStateControllerImpl) oplusHotspotTile.mKeyguard).mShowing || oplusHotspotTile.mUpdateMonitor.canSkipBouncer(oplusHotspotTile.mSelectedUserInteractor.getSelectedUserId())) {
                OplusQSDetailItems.Item item2 = new OplusQSDetailItems.Item();
                item2.line1 = BidiFormatter.getInstance().unicodeWrap(softApConfiguration.getPassphrase());
                item2.line2 = oplusHotspotTile.mContext.getString(R.string.qs_detail_hotspot_ap_password);
                item2.viewType = 6;
                arrayList.add(item2);
            }
            OplusQSDetailItems.Item item3 = new OplusQSDetailItems.Item();
            item3.line1 = oplusHotspotTile.mContext.getResources().getQuantityString(R.plurals.qs_detail_hotspot_ap_device, hotspotController.getNumConnectedDevices(), String.format(Locale.getDefault(), "%d", Integer.valueOf(hotspotController.getNumConnectedDevices())));
            item3.viewType = 6;
            arrayList.add(item3);
            this.mItems.setListItems(0, arrayList, false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class HotspotAndDataSaverCallbacks implements HotspotController.Callback, DataSaverController.Listener {
        public Info mInfo;
        public /* synthetic */ OplusHotspotTile this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes4.dex */
        public final class Info {
            public boolean isDataSaverEnabled;
            public boolean isHotspotEnabled;
            public int numConnectedDevices;

            public final String toString() {
                StringBuilder sb = new StringBuilder("CallbackInfo[isHotspotEnabled=");
                sb.append(this.isHotspotEnabled);
                sb.append(",numConnectedDevices=");
                sb.append(this.numConnectedDevices);
                sb.append(",isDataSaverEnabled=");
                return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.isDataSaverEnabled, ']');
            }
        }

        @Override // com.android.systemui.statusbar.policy.DataSaverController.Listener
        public final void onDataSaverChanged(boolean z) {
            this.mInfo.isDataSaverEnabled = z;
            this.this$0.refreshState(null);
        }

        @Override // com.android.systemui.statusbar.policy.HotspotController.Callback
        public final void onHotspotAvailabilityChanged(boolean z) {
            OplusHotspotTile oplusHotspotTile = this.this$0;
            if (z) {
                return;
            }
            LogUtil.i(LogUtil.TAG_QS, oplusHotspotTile.TAG, "Tile removed. Hotspot no longer available");
            oplusHotspotTile.mHost.removeTile(oplusHotspotTile.getTileSpec());
        }

        @Override // com.android.systemui.statusbar.policy.HotspotController.Callback
        public final void onHotspotChanged(int i, boolean z) {
            Info info = this.mInfo;
            info.isHotspotEnabled = z;
            info.numConnectedDevices = i;
            OplusHotspotTile oplusHotspotTile = this.this$0;
            oplusHotspotTile.mDetailInteractor.updateSwitchState(z);
            oplusHotspotTile.onFwStateChanged(QSTileEx.mapToUiState(z));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HotspotSignalCallback implements SignalCallback {
        public /* synthetic */ OplusHotspotTile this$0;

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setCallIndicator(IconState iconState, int i) {
            super.setCallIndicator(iconState, i);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setEthernetIndicators(IconState iconState) {
            super.setEthernetIndicators(iconState);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public void setHasAnySimReady(boolean z) {
            OplusHotspotTile oplusHotspotTile = this.this$0;
            QsOperatorUtils qsOperatorUtils = QsOperatorUtils.INSTANCE;
            if (!CustomizeFeatureOption.sIsShowSprintHotSpotDia) {
                int i = oplusHotspotTile.mDefaultDataPhoneId;
                if ((!CustomizeFeatureOption.checkSlotIdValid(i) ? -1 : CustomizeFeatureOption.sTetheringEntitlement[i]) == -1) {
                    return;
                }
            }
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("setHasAnySimReady / simReady:", LogUtil.TAG_QS, oplusHotspotTile.TAG, z);
            }
            oplusHotspotTile.mNoSimError = !z;
            if (z) {
                oplusHotspotTile.refreshState(null);
            } else {
                oplusHotspotTile.mHotspotController.getClass();
            }
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setIsAirplaneMode(IconState iconState) {
            super.setIsAirplaneMode(iconState);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setMobileDataEnabled(boolean z) {
            super.setMobileDataEnabled(z);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setMobileDataIndicators(MobileDataIndicators mobileDataIndicators) {
            super.setMobileDataIndicators(mobileDataIndicators);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setSubs(List list) {
            super.setSubs(list);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setWifiIndicators(WifiIndicators wifiIndicators) {
            super.setWifiIndicators(wifiIndicators);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class VzAuthResult implements QsOperatorUtils.MhsAuthResultCallback {
        public /* synthetic */ OplusHotspotTile this$0;

        @Override // com.oplus.systemui.qs.utils.QsOperatorUtils.MhsAuthResultCallback
        public final void onAuthResult(boolean z) {
            OplusHotspotTile oplusHotspotTile = this.this$0;
            String str = oplusHotspotTile.TAG;
            StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("onAuthResult success=", ",isEnabled:", z);
            sbM.append(!((QSTile.BooleanState) oplusHotspotTile.mState).value);
            sbM.append(",subid:");
            sbM.append(oplusHotspotTile.mDefaultDataSubscriptionId);
            sbM.append(",phoneid: ");
            EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(oplusHotspotTile.mDefaultDataPhoneId, LogUtil.TAG_QS, str, sbM);
            if (!z) {
                oplusHotspotTile.closeHotspot();
                return;
            }
            boolean z2 = ((QSTile.BooleanState) oplusHotspotTile.mState).value;
            boolean z3 = !z2;
            oplusHotspotTile.refreshState(!z2 ? QSTileImpl.ARG_SHOW_TRANSIENT_ENABLING : null);
            Settings.Global.putInt(oplusHotspotTile.mContext.getContentResolver(), "wifi_ap_state", z3 ? 1 : 0);
            oplusHotspotTile.mHotspotController.setHotspotEnabled(z3);
        }
    }

    public OplusHotspotTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, HotspotController hotspotController, DataSaverController dataSaverController, KeyguardStateController keyguardStateController, KeyguardUpdateMonitor keyguardUpdateMonitor, NetworkController networkController, PanelInteractor panelInteractor, OplusQSDetailInteractor.Factory factory, SelectedUserInteractor selectedUserInteractor, SatellitePolicy satellitePolicy, AirplaneModeRepository airplaneModeRepository, CoroutineContext coroutineContext, UserManager userManager) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger, hotspotController, dataSaverController, userManager);
        OplusHotspotTile$$ExternalSyntheticLambda1 oplusHotspotTile$$ExternalSyntheticLambda1 = new OplusHotspotTile$$ExternalSyntheticLambda1();
        oplusHotspotTile$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mWifiApStateChanged = oplusHotspotTile$$ExternalSyntheticLambda1;
        HotspotSignalCallback hotspotSignalCallback = new HotspotSignalCallback();
        hotspotSignalCallback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSignalCallback = hotspotSignalCallback;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSatellitePolicyCallback = anonymousClass1;
        HotspotAndDataSaverCallbacks hotspotAndDataSaverCallbacks = new HotspotAndDataSaverCallbacks();
        hotspotAndDataSaverCallbacks.this$0 = this;
        hotspotAndDataSaverCallbacks.mInfo = new HotspotAndDataSaverCallbacks.Info();
        VarHandle.storeStoreFence();
        this.mCallbacks = hotspotAndDataSaverCallbacks;
        this.mNoSimError = false;
        VzAuthResult vzAuthResult = new VzAuthResult();
        vzAuthResult.this$0 = this;
        VarHandle.storeStoreFence();
        this.mVzAuthResult = vzAuthResult;
        this.mSelectedUserInteractor = selectedUserInteractor;
        this.mNetworkController = networkController;
        WifiApStateReceiver wifiApStateReceiver = WifiApStateReceiver.INSTANCE;
        wifiApStateReceiver.register(this.mContext, UserHandle.ALL, (Handler) null);
        wifiApStateReceiver.addListener(oplusHotspotTile$$ExternalSyntheticLambda1);
        HostSpotDetailAdapter hostSpotDetailAdapter = new HostSpotDetailAdapter();
        hostSpotDetailAdapter.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDetailAdapter = hostSpotDetailAdapter;
        this.mWifiManager = (WifiManager) this.mContext.getSystemService("wifi");
        this.mKeyguard = keyguardStateController;
        this.mUpdateMonitor = keyguardUpdateMonitor;
        this.mPanelInteractor = panelInteractor;
        this.mDetailInteractor = factory.create(hostSpotDetailAdapter);
        this.mOplusSatellitePolicy = satellitePolicy;
        this.mAirplaneModeRepository = airplaneModeRepository;
        this.mBgCoroutineContext = coroutineContext;
    }

    public final void closeHotspot() {
        Settings.Global.putInt(this.mContext.getContentResolver(), "wifi_ap_state", 0);
        this.mHotspotController.setHotspotEnabled(false);
        refreshState(null);
        this.mDetailInteractor.dismiss(true);
        PanelInteractor panelInteractor = this.mPanelInteractor;
        if (panelInteractor != null) {
            ((PanelInteractorImpl) panelInteractor).collapsePanels();
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        super.dump(printWriter, strArr);
        printWriter.print("    ");
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mIsLocalHotspotRunning："), this.mIsLocalHotspotRunning, printWriter, "mDefaultDataSubscriptionId："), this.mDefaultDataSubscriptionId, printWriter, "mDefaultDataPhoneId："), this.mDefaultDataPhoneId, printWriter, "isDataSaverEnabled： ");
        sbM.append(((DataSaverControllerImpl) this.mDataSaverController).mPolicyManager.getRestrictBackground());
        printWriter.println(sbM.toString());
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_hotspot_inactive);
    }

    @Override // com.android.systemui.qs.tiles.HotspotTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        Intent intent = new Intent("android.settings.OPLUS_WIFI_AP_SETTINGS");
        intent.addFlags(805339136);
        return intent;
    }

    @Override // com.android.systemui.qs.tiles.HotspotTile
    public final String getSecondaryLabel(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        if (z2) {
            return this.mContext.getString(R.string.quick_settings_hotspot_secondary_label_transient);
        }
        if (z3) {
            return this.mContext.getString(R.string.quick_settings_hotspot_secondary_label_data_saver_enabled);
        }
        if (i < 0 || !z) {
            return null;
        }
        return this.mContext.getResources().getQuantityString(R.plurals.qs_hotspot_secondary_label_platform_devices, i, Integer.valueOf(i));
    }

    @Override // com.android.systemui.qs.tiles.HotspotTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_HOTSPOT)) {
            return;
        }
        boolean z = ((QSTile.BooleanState) this.mState).value;
        boolean z2 = !z;
        TaskbarDelegate$1$$ExternalSyntheticOutline0.m("handleClick: enable=", LogUtil.TAG_QS, this.TAG, z2);
        if (handleUserOperationInternal$1(z2)) {
            refreshState(!z ? QSTileImpl.ARG_SHOW_TRANSIENT_ENABLING : null);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        HotspotControllerImpl hotspotControllerImpl = (HotspotControllerImpl) this.mHotspotController;
        hotspotControllerImpl.removeCallback(this.mDetailAdapter);
        HotspotAndDataSaverCallbacks hotspotAndDataSaverCallbacks = this.mCallbacks;
        hotspotControllerImpl.removeCallback(hotspotAndDataSaverCallbacks);
        ((DataSaverControllerImpl) this.mDataSaverController).removeCallback(hotspotAndDataSaverCallbacks);
        WifiApStateReceiver wifiApStateReceiver = WifiApStateReceiver.INSTANCE;
        wifiApStateReceiver.removeListener(this.mWifiApStateChanged);
        wifiApStateReceiver.unregister(this.mContext);
        this.mOplusSatellitePolicy.removeCallback((SatellitePolicy.IConnectionCallback) this.mSatellitePolicyCallback);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        HotspotControllerImpl hotspotControllerImpl = (HotspotControllerImpl) this.mHotspotController;
        HotspotAndDataSaverCallbacks hotspotAndDataSaverCallbacks = this.mCallbacks;
        hotspotControllerImpl.addCallback(hotspotAndDataSaverCallbacks);
        ((DataSaverControllerImpl) this.mDataSaverController).addCallback(hotspotAndDataSaverCallbacks);
        this.mOplusSatellitePolicy.addCallback((SatellitePolicy.IConnectionCallback) this.mSatellitePolicyCallback);
        Lifecycle lifecycle = getLifecycle();
        StateFlow stateFlowIsAirplaneMode = this.mAirplaneModeRepository.isAirplaneMode();
        OplusHotspotTile$$ExternalSyntheticLambda0 oplusHotspotTile$$ExternalSyntheticLambda0 = new OplusHotspotTile$$ExternalSyntheticLambda0();
        oplusHotspotTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        QSFlowExKt.alwaysCollectFlow(lifecycle, stateFlowIsAirplaneMode, this.mBgCoroutineContext, oplusHotspotTile$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSecondaryClick(Expandable expandable) {
        if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_HOTSPOT) || ((DataSaverControllerImpl) this.mDataSaverController).mPolicyManager.getRestrictBackground() || this.mIsLocalHotspotRunning) {
            return;
        }
        this.mDetailInteractor.show(expandable != null ? expandable.getView() : null);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        HotspotSignalCallback hotspotSignalCallback = this.mSignalCallback;
        NetworkController networkController = this.mNetworkController;
        if (z) {
            ((NetworkControllerImpl) networkController).addCallback(hotspotSignalCallback);
        } else {
            ((NetworkControllerImpl) networkController).removeCallback(hotspotSignalCallback);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    @Override // com.android.systemui.qs.tiles.HotspotTile, com.android.systemui.qs.tileimpl.QSTileImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleUpdateState(com.android.systemui.plugins.qs.QSTile.BooleanState r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.tiles.OplusHotspotTile.handleUpdateState(com.android.systemui.plugins.qs.QSTile$BooleanState, java.lang.Object):void");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean handleUserOperation(Object obj) {
        LogUtil.i(LogUtil.TAG_QS, this.TAG, "handleUserOperation: operation=" + obj);
        return handleUserOperationInternal$1(QSTileEx.UiState.ON.equals(obj));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleUserOperationInternal$1(boolean r9) {
        /*
            r8 = this;
            boolean r0 = r8.mIsLocalHotspotRunning
            java.lang.String r1 = "QuickSettings"
            r2 = 0
            if (r0 == 0) goto Lf
            java.lang.String r8 = r8.TAG
            java.lang.String r9 = "handleUserOperationInternal: local hotspot running, ignore"
            com.oplusos.systemui.common.util.LogUtil.i(r1, r8, r9)
            return r2
        Lf:
            if (r9 == 0) goto L25
            com.android.systemui.statusbar.policy.DataSaverController r0 = r8.mDataSaverController
            com.android.systemui.statusbar.policy.DataSaverControllerImpl r0 = (com.android.systemui.statusbar.policy.DataSaverControllerImpl) r0
            android.net.NetworkPolicyManager r0 = r0.mPolicyManager
            boolean r0 = r0.getRestrictBackground()
            if (r0 == 0) goto L25
            java.lang.String r8 = r8.TAG
            java.lang.String r9 = "handleUserOperationInternal: data save enabled, ignore"
            com.oplusos.systemui.common.util.LogUtil.i(r1, r8, r9)
            return r2
        L25:
            com.android.systemui.statusbar.policy.HotspotController r0 = r8.mHotspotController
            r3 = 1
            if (r9 == 0) goto La9
            com.android.systemui.plugins.qs.QSTile$State r4 = r8.mState
            com.android.systemui.plugins.qs.QSTile$BooleanState r4 = (com.android.systemui.plugins.qs.QSTile.BooleanState) r4
            int r4 = r4.state
            if (r4 == 0) goto L9e
            r4 = r0
            com.android.systemui.statusbar.policy.HotspotControllerImpl r4 = (com.android.systemui.statusbar.policy.HotspotControllerImpl) r4
            boolean r4 = r4.isHotspotEnabled()
            if (r4 != 0) goto L9e
            int r4 = android.telephony.SubscriptionManager.getDefaultDataSubscriptionId()
            r8.mDefaultDataSubscriptionId = r4
            int r4 = android.telephony.SubscriptionManager.getPhoneId(r4)
            r8.mDefaultDataPhoneId = r4
            com.oplus.systemui.qs.utils.QsOperatorUtils r5 = com.oplus.systemui.qs.utils.QsOperatorUtils.INSTANCE
            boolean r5 = com.oplusos.systemui.common.feature.CustomizeFeatureOption.sIsShowSprintHotSpotDia
            com.android.systemui.statusbar.policy.KeyguardStateController r6 = r8.mKeyguard
            if (r5 == 0) goto L62
            android.content.Context r4 = r8.mContext
            boolean r5 = r8.mNoSimError
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r6 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r6
            boolean r6 = r6.mShowing
            boolean r4 = com.oplus.systemui.qs.utils.QsOperatorUtils.isSprintHotspotUnAuth(r4, r5, r2, r6)
            if (r4 == 0) goto L9e
            r8.closeHotspot()
        L60:
            r4 = r3
            goto L9f
        L62:
            boolean r5 = com.oplusos.systemui.common.feature.CustomizeFeatureOption.checkSlotIdValid(r4)
            r7 = -1
            if (r5 != 0) goto L6b
            r4 = r7
            goto L6f
        L6b:
            int[] r5 = com.oplusos.systemui.common.feature.CustomizeFeatureOption.sTetheringEntitlement
            r4 = r5[r4]
        L6f:
            if (r4 == r7) goto L7f
            android.content.Context r4 = r8.mContext
            int r5 = r8.mDefaultDataPhoneId
            boolean r4 = com.oplus.systemui.qs.utils.QsOperatorUtils.isATTHotspotUnAuth(r4, r2, r5)
            if (r4 == 0) goto L9e
            r8.closeHotspot()
            goto L60
        L7f:
            int r4 = r8.mDefaultDataPhoneId
            boolean r5 = com.oplusos.systemui.common.feature.CustomizeFeatureOption.checkSlotIdValid(r4)
            if (r5 != 0) goto L89
            r4 = r2
            goto L8d
        L89:
            boolean[] r5 = com.oplusos.systemui.common.feature.CustomizeFeatureOption.sVZWTethering
            boolean r4 = r5[r4]
        L8d:
            if (r4 == 0) goto L9e
            android.content.Context r4 = r8.mContext
            int r5 = r8.mDefaultDataSubscriptionId
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r6 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r6
            boolean r6 = r6.mShowing
            com.oplus.systemui.qs.tiles.OplusHotspotTile$VzAuthResult r7 = r8.mVzAuthResult
            boolean r4 = com.oplus.systemui.qs.utils.QsOperatorUtils.isVZWHotspotUnAuth(r4, r7, r5, r2, r6)
            goto L9f
        L9e:
            r4 = r2
        L9f:
            if (r4 == 0) goto La9
            java.lang.String r8 = r8.TAG
            java.lang.String r9 = "handleUserOperationInternal: operator un auth, ignore"
            com.oplusos.systemui.common.util.LogUtil.i(r1, r8, r9)
            return r2
        La9:
            android.content.Context r8 = r8.mContext
            android.content.ContentResolver r8 = r8.getContentResolver()
            java.lang.String r1 = "wifi_ap_state"
            android.provider.Settings.Global.putInt(r8, r1, r9)
            r0.setHotspotEnabled(r9)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.tiles.OplusHotspotTile.handleUserOperationInternal$1(boolean):boolean");
    }

    @Override // com.android.systemui.qs.tiles.HotspotTile, com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTabletWifi()) {
            return false;
        }
        boolean zIsHotspotSupported = ((HotspotControllerImpl) this.mHotspotController).isHotspotSupported();
        if (!zIsHotspotSupported) {
            LogUtil.i(LogUtil.TAG_QS, this.TAG, "HotspotSupported is false");
        }
        return zIsHotspotSupported;
    }

    @Override // com.android.systemui.qs.tiles.HotspotTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.lottiePrefix = "qs_hotspot_lottie";
        booleanState.lottieSupport = 17;
        booleanState.toggleable = true;
        booleanState.colorfulConfig = QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_GREEN_COLOR;
        return booleanState;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final void preloadForSecondaryClick(Expandable expandable) {
        this.mDetailInteractor.prepareDetailView();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final void releasePreloadedForSecondaryClick(Expandable expandable) {
        this.mDetailInteractor.releaseDetailView();
    }
}
