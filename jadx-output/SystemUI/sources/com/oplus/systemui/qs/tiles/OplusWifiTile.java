package com.oplus.systemui.qs.tiles;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.media3.common.Timeline$$ExternalSyntheticBUOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.wifi.AccessPoint;
import com.android.settingslib.wifi.WifiTracker;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.OplusAccessPointControllerEx;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.connectivity.OplusQSNetworkControllerEx;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.data.utils.QSFlowExKt;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tile.QSTileEx;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.connectivity.AccessPointController;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import com.android.systemui.statusbar.connectivity.IconState;
import com.android.systemui.statusbar.connectivity.MobileDataIndicators;
import com.android.systemui.statusbar.connectivity.NetworkController;
import com.android.systemui.statusbar.connectivity.NetworkControllerImpl;
import com.android.systemui.statusbar.connectivity.WifiIcons;
import com.android.systemui.statusbar.connectivity.WifiIndicators;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.qs.base.dialog.OplusQSDetailItems;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import com.oplus.systemui.qs.detail.adapter.QSTileInlineDetailAdapter;
import com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor;
import com.oplus.systemui.qs.observer.PhoneAntiTheftLocationObserver;
import com.oplus.systemui.qs.tiles.WifiTile;
import com.oplus.systemui.statusbar.phone.policy.SatellitePolicy;
import com.oplus.systemui.statusbar.pipeline.rus.OplusStatusBarRomUpdateManager;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.inline.SystemUIInlineViewHelper;
import com.oplusos.systemui.common.inline.SystemUIInlineViewHelper$configWifiDetailView$1;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusWifiTile extends WifiTile {
    public static final NetworkRequest REQUEST = new NetworkRequest.Builder().clearCapabilities().addTransportType(1).build();
    public final CoroutineContext mBgCoroutineContext;
    public final ConnectivityManager mConnectivityManager;
    public String mCurConnectedSSID;
    public final DetailAdapter mDetailAdapter;
    public final OplusQSDetailInteractor mDetailInteractor;
    public boolean mDetailListening;
    public boolean mIsCaptivePortal;
    public final KeyguardStateController mKeyguard;
    public final AnonymousClass2 mNetworkCallback;
    public final SatellitePolicy mOplusSatellitePolicy;
    public final OplusAccessPointControllerEx mOplusWifiControllerExt;
    public final PanelInteractor mPanelInteractor;
    public final AnonymousClass1 mSatellitePolicyCallback;
    public Network mTempNetWork;
    public final UserTracker mUserTracker;
    public boolean mWifi7HasLoad;
    public final WifiManager mWifiManager;
    public final WifiRepository mWifiRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.OplusWifiTile$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements SatellitePolicy.IConnectionCallback {
        public /* synthetic */ OplusWifiTile this$0;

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
    /* renamed from: com.oplus.systemui.qs.tiles.OplusWifiTile$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 extends ConnectivityManager.NetworkCallback {
        public AnonymousClass2() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            OplusWifiTile oplusWifiTile = OplusWifiTile.this;
            NetworkRequest networkRequest = OplusWifiTile.REQUEST;
            QSTileImpl.H h = oplusWifiTile.mHandler;
            OplusWifiTile$2$$ExternalSyntheticLambda0 oplusWifiTile$2$$ExternalSyntheticLambda0 = new OplusWifiTile$2$$ExternalSyntheticLambda0();
            oplusWifiTile$2$$ExternalSyntheticLambda0.f$0 = this;
            oplusWifiTile$2$$ExternalSyntheticLambda0.f$1 = network;
            oplusWifiTile$2$$ExternalSyntheticLambda0.f$2 = networkCapabilities;
            VarHandle.storeStoreFence();
            h.post(oplusWifiTile$2$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ColorWifiDetailAdapter implements DetailAdapter, AccessPointController.AccessPointCallback, OplusQSDetailItems.Callback {
        public AccessPoint[] mAPs;
        public String mCacheConnectedSSID;
        public Handler mCloseRefreshHandler;
        public Network mCurrentNetwork;
        public boolean mIsScanning;
        public int mItemCount;
        public OplusQSDetailItems mItems;
        public /* synthetic */ OplusWifiTile this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.tiles.OplusWifiTile$ColorWifiDetailAdapter$1, reason: invalid class name */
        public final class AnonymousClass1 implements Handler.Callback {
            public /* synthetic */ ColorWifiDetailAdapter this$1;

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                OplusQSDetailItems oplusQSDetailItems;
                if (message.what != 6 || (oplusQSDetailItems = this.this$1.mItems) == null) {
                    return false;
                }
                oplusQSDetailItems.setRefreshing(((Boolean) message.obj).booleanValue());
                return false;
            }
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
            OplusQSDetailItems oplusQSDetailItemsConvertOrInflate = OplusQSDetailItems.convertOrInflate(context, viewGroup, z);
            this.mItems = oplusQSDetailItemsConvertOrInflate;
            oplusQSDetailItemsConvertOrInflate.setTagSuffix("Wifi");
            OplusQSDetailItems oplusQSDetailItems = this.mItems;
            Integer numValueOf = Integer.valueOf(R.string.qs_detail_wifi_saved_tile);
            Integer numValueOf2 = Integer.valueOf(R.string.qs_detail_wifi_active_tile);
            Integer numValueOf3 = Integer.valueOf(R.string.qs_detail_refresh);
            oplusQSDetailItems.mActiveTitle = numValueOf;
            oplusQSDetailItems.mAvailableTitle = numValueOf2;
            oplusQSDetailItems.mAvailableRefreshTitle = numValueOf3;
            this.mItems.setCallback(this);
            this.mItems.setRefreshing(true);
            startRefreshWifi();
            return this.mItems;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public DetailAdapter.DetailHeightType getDetailHeightType() {
            return DetailAdapter.DetailHeightType.IMMUTABLE_ONE;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public int getMetricsCategory() {
            return 152;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Intent getSettingsIntent() {
            return WifiTile.WIFI_SETTINGS;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public String getTag() {
            return "wifi";
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public CharSequence getTitle() {
            OplusWifiTile oplusWifiTile = this.this$0;
            NetworkRequest networkRequest = OplusWifiTile.REQUEST;
            return oplusWifiTile.mContext.getString(R.string.quick_settings_wifi_label);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Boolean getToggleState() {
            OplusWifiTile oplusWifiTile = this.this$0;
            NetworkRequest networkRequest = OplusWifiTile.REQUEST;
            return Boolean.valueOf(((QSTile.BooleanState) oplusWifiTile.mState).value);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final boolean hasFooterDivider() {
            return true;
        }

        public final boolean isItemConnected(AccessPoint accessPoint) {
            OplusWifiTile oplusWifiTile = this.this$0;
            boolean z = false;
            try {
                NetworkInfo networkInfo = accessPoint.getNetworkInfo();
                if (networkInfo != null && networkInfo.isConnected()) {
                    z = true;
                }
                if (LogUtil.getNormalDebug()) {
                    NetworkRequest networkRequest = OplusWifiTile.REQUEST;
                    LogUtil.d(LogUtil.TAG_QS, oplusWifiTile.TAG, "isItemConnected: isResult = " + z);
                }
                return z;
            } catch (Exception unused) {
                NetworkRequest networkRequest2 = OplusWifiTile.REQUEST;
                LogUtil.e(LogUtil.TAG_QS, oplusWifiTile.TAG, "get ItemConnected failed");
                return z;
            }
        }

        @Override // com.android.systemui.statusbar.connectivity.AccessPointController.AccessPointCallback
        public final void onAccessPointsChanged(List list) {
            OplusWifiTile oplusWifiTile = this.this$0;
            List<AccessPoint> accessPoints = ((AccessPointControllerImpl) oplusWifiTile.mWifiController).getAccessPoints();
            if (accessPoints != null) {
                NetworkRequest networkRequest = OplusWifiTile.REQUEST;
                LogUtil.i(LogUtil.TAG_QS, oplusWifiTile.TAG, "AccessPoints :" + accessPoints.size());
                AccessPoint[] accessPointArr = (AccessPoint[]) accessPoints.toArray(new AccessPoint[accessPoints.size()]);
                this.mAPs = accessPointArr;
                if (accessPointArr != null) {
                    int i = 0;
                    for (AccessPoint accessPoint : accessPointArr) {
                        if (accessPoint.isReachable()) {
                            i++;
                        }
                    }
                    AccessPoint[] accessPointArr2 = this.mAPs;
                    if (i != accessPointArr2.length) {
                        this.mAPs = new AccessPoint[i];
                        int i2 = 0;
                        for (AccessPoint accessPoint2 : accessPointArr2) {
                            if (accessPoint2.isReachable()) {
                                this.mAPs[i2] = accessPoint2;
                                i2++;
                            }
                        }
                    }
                }
            }
            updateItems();
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.Callback
        public final void onDetailItemClick(OplusQSDetailItems.Item item) {
            Object obj;
            OplusWifiTile oplusWifiTile = this.this$0;
            if (item == null || (obj = item.tag) == null) {
                return;
            }
            AccessPoint accessPoint = (AccessPoint) obj;
            if (LogUtil.getNormalDebug()) {
                NetworkRequest networkRequest = OplusWifiTile.REQUEST;
                LogUtil.d(LogUtil.TAG_QS, oplusWifiTile.TAG, "onDetailItemClick: accessPoint = " + LogUtil.getLogSafeMessage(accessPoint.getTitle()));
            }
            if (accessPoint.isActive() || isItemConnected(accessPoint)) {
                if (accessPoint.isActive() && isItemConnected(accessPoint)) {
                    NetworkRequest networkRequest2 = OplusWifiTile.REQUEST;
                    QSTileImpl.H h = oplusWifiTile.mHandler;
                    OplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda0 oplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda0 = new OplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda0(2);
                    oplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    h.post(oplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda0);
                    return;
                }
                return;
            }
            AccessPointControllerImpl accessPointControllerImpl = (AccessPointControllerImpl) oplusWifiTile.mWifiController;
            WifiTracker wifiTracker = accessPointControllerImpl.mWifiTracker;
            AccessPointControllerImpl.AnonymousClass1 anonymousClass1 = accessPointControllerImpl.mConnectListener;
            if (!accessPoint.isSaved()) {
                int i = 0;
                if (!accessPoint.isOpenNetwork()) {
                    Intent intent = new Intent("android.settings.WIFI_SETTINGS");
                    intent.putExtra("wifi_start_connect_ssid", accessPoint.getSsid());
                    intent.addFlags(268435456);
                    Intent wifiConnectIntent = ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getAccessPointControllerEx().getWifiConnectIntent(accessPoint, intent);
                    ArrayList arrayList = accessPointControllerImpl.mCallbacks;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        ((AccessPointController.AccessPointCallback) obj2).onSettingsActivityTriggered(wifiConnectIntent);
                    }
                    PanelInteractor panelInteractor = oplusWifiTile.mPanelInteractor;
                    if (panelInteractor != null) {
                        ((PanelInteractorImpl) panelInteractor).collapsePanels();
                    }
                    oplusWifiTile.mDetailInteractor.dismiss(true);
                    return;
                }
                if (!accessPoint.isOpenNetwork()) {
                    Timeline$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                if (accessPoint.mConfig == null) {
                    WifiConfiguration wifiConfiguration = new WifiConfiguration();
                    accessPoint.mConfig = wifiConfiguration;
                    wifiConfiguration.SSID = Bundler$$ExternalSyntheticOutline0.m("\"", accessPoint.ssid, "\"");
                    int i2 = accessPoint.security;
                    WifiConfiguration wifiConfiguration2 = accessPoint.mConfig;
                    if (i2 == 0) {
                        wifiConfiguration2.allowedKeyManagement.set(0);
                    } else {
                        wifiConfiguration2.allowedKeyManagement.set(9);
                        accessPoint.mConfig.requirePmf = true;
                    }
                }
                wifiTracker.getManager().connect(accessPoint.getConfig(), anonymousClass1);
            } else if (!((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getAccessPointControllerEx().connect(accessPoint, anonymousClass1, wifiTracker)) {
                wifiTracker.getManager().connect(accessPoint.getConfig().networkId, anonymousClass1);
            }
            oplusWifiTile.mIsCaptivePortal = true;
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.Callback
        public final void onDetailItemDisconnect(OplusQSDetailItems.Item item) {
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final void onDismiss() {
            OplusWifiTile oplusWifiTile = this.this$0;
            NetworkRequest networkRequest = OplusWifiTile.REQUEST;
            LogUtil.i(LogUtil.TAG_QS, oplusWifiTile.TAG, "mQsDialog is onStop");
            oplusWifiTile.setDetailListening(false);
            oplusWifiTile.mConnectivityManager.unregisterNetworkCallback(oplusWifiTile.mNetworkCallback);
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.Callback
        public final void onRefresh$1() {
            startRefreshWifi();
        }

        @Override // com.android.systemui.statusbar.connectivity.AccessPointController.AccessPointCallback
        public final void onSettingsActivityTriggered(Intent intent) {
            OplusWifiTile oplusWifiTile = this.this$0;
            NetworkRequest networkRequest = OplusWifiTile.REQUEST;
            oplusWifiTile.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final void onShow() {
            this.mItems.fireScanStateChanged(true);
            updateItems();
            OplusWifiTile oplusWifiTile = this.this$0;
            oplusWifiTile.mConnectivityManager.registerNetworkCallback(OplusWifiTile.REQUEST, oplusWifiTile.mNetworkCallback);
        }

        @Override // com.android.systemui.statusbar.connectivity.AccessPointController.AccessPointCallback
        public final void onWifiScan(boolean z) {
        }

        public void setItemsVisible(boolean z) {
            OplusQSDetailItems oplusQSDetailItems = this.mItems;
            if (oplusQSDetailItems == null) {
                return;
            }
            oplusQSDetailItems.setItemsVisible(z);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public void setToggleState(boolean z) {
            OplusWifiTile oplusWifiTile = this.this$0;
            QSTileEx.UiState uiStateMapToUiState = QSTileEx.mapToUiState(z);
            NetworkRequest networkRequest = OplusWifiTile.REQUEST;
            oplusWifiTile.onDetailToggle(uiStateMapToUiState);
        }

        public final void startRefreshWifi() {
            OplusWifiTile oplusWifiTile = this.this$0;
            ((AccessPointControllerImpl) oplusWifiTile.mWifiController).scanForAccessPoints();
            Handler handler = this.mCloseRefreshHandler;
            handler.removeMessages(6);
            NetworkRequest networkRequest = OplusWifiTile.REQUEST;
            handler.sendMessageDelayed(oplusWifiTile.mHandler.obtainMessage(6, Boolean.FALSE), 3000L);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final boolean turnOnSwitchWhenAttach() {
            return true;
        }

        public final void updateItems() {
            OplusWifiTile oplusWifiTile = this.this$0;
            QSTileImpl.H h = oplusWifiTile.mHandler;
            if (this.mAPs == null) {
                return;
            }
            if (LogUtil.getNormalDebug()) {
                NetworkRequest networkRequest = OplusWifiTile.REQUEST;
                LogUtil.d(LogUtil.TAG_QS, oplusWifiTile.TAG, "updateItems start， mItems = " + this.mItems);
            }
            if (this.mItems == null || !oplusWifiTile.mDetailListening) {
                if (LogUtil.getNormalDebug()) {
                    NetworkRequest networkRequest2 = OplusWifiTile.REQUEST;
                    LogUtil.d(LogUtil.TAG_QS, oplusWifiTile.TAG, "updateItems end");
                    return;
                }
                return;
            }
            if (oplusWifiTile.mDetailInteractor.isShowing()) {
                OplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda0 oplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda0 = new OplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda0(0);
                oplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                h.postDelayed(oplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda0, 400L);
                if (!oplusWifiTile.mSignalCallback.mInfo.enabled) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_QS, oplusWifiTile.TAG, "updateItems end -> Wifi is off");
                    }
                } else {
                    NetworkRequest networkRequest3 = OplusWifiTile.REQUEST;
                    OplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda0 oplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda02 = new OplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda0(1);
                    oplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda02.f$0 = this;
                    VarHandle.storeStoreFence();
                    h.post(oplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda02);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class OplusWifiSignalCallback extends WifiTile.WifiSignalCallback {
        public /* synthetic */ OplusWifiTile this$0;

        @Override // com.oplus.systemui.qs.tiles.WifiTile.WifiSignalCallback, com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setCallIndicator(IconState iconState, int i) {
            super.setCallIndicator(iconState, i);
        }

        @Override // com.oplus.systemui.qs.tiles.WifiTile.WifiSignalCallback, com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setEthernetIndicators(IconState iconState) {
            super.setEthernetIndicators(iconState);
        }

        @Override // com.oplus.systemui.qs.tiles.WifiTile.WifiSignalCallback, com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setHasAnySimReady(boolean z) {
            super.setHasAnySimReady(z);
        }

        @Override // com.oplus.systemui.qs.tiles.WifiTile.WifiSignalCallback, com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setIsAirplaneMode(IconState iconState) {
            super.setIsAirplaneMode(iconState);
        }

        @Override // com.oplus.systemui.qs.tiles.WifiTile.WifiSignalCallback, com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setMobileDataEnabled(boolean z) {
            super.setMobileDataEnabled(z);
        }

        @Override // com.oplus.systemui.qs.tiles.WifiTile.WifiSignalCallback, com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setMobileDataIndicators(MobileDataIndicators mobileDataIndicators) {
            super.setMobileDataIndicators(mobileDataIndicators);
        }

        @Override // com.oplus.systemui.qs.tiles.WifiTile.WifiSignalCallback, com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setSubs(List list) {
            super.setSubs(list);
        }

        @Override // com.oplus.systemui.qs.tiles.WifiTile.WifiSignalCallback, com.android.systemui.statusbar.connectivity.SignalCallback
        public void setWifiIndicators(WifiIndicators wifiIndicators) {
            super.setWifiIndicators(wifiIndicators);
            OplusWifiTile oplusWifiTile = this.this$0;
            if (oplusWifiTile.mDetailInteractor.isShowing()) {
                DetailAdapter detailAdapter = oplusWifiTile.mDetailAdapter;
                if (detailAdapter instanceof ColorWifiDetailAdapter) {
                    ((ColorWifiDetailAdapter) detailAdapter).updateItems();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class WifiInlineDetailAdapter implements DetailAdapter {
        public QSTileInlineDetailAdapter mDelegate;
        public /* synthetic */ OplusWifiTile this$0;

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
            return this.mDelegate.createDetailView(context, viewGroup, z);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public DetailAdapter.DetailHeightType getDetailHeightType() {
            return DetailAdapter.DetailHeightType.IMMUTABLE_ONE;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Intent getSettingsIntent() {
            return WifiTile.WIFI_SETTINGS;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public String getTag() {
            return "wifi";
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public CharSequence getTitle() {
            OplusWifiTile oplusWifiTile = this.this$0;
            NetworkRequest networkRequest = OplusWifiTile.REQUEST;
            return oplusWifiTile.mContext.getString(R.string.quick_settings_wifi_label);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Boolean getToggleState() {
            OplusWifiTile oplusWifiTile = this.this$0;
            NetworkRequest networkRequest = OplusWifiTile.REQUEST;
            return Boolean.valueOf(((QSTile.BooleanState) oplusWifiTile.mState).value);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final boolean hasFooterDivider() {
            return true;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public void setToggleState(boolean z) {
            OplusWifiTile oplusWifiTile = this.this$0;
            QSTileEx.UiState uiStateMapToUiState = QSTileEx.mapToUiState(z);
            NetworkRequest networkRequest = OplusWifiTile.REQUEST;
            oplusWifiTile.onDetailToggle(uiStateMapToUiState);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final boolean turnOnSwitchWhenAttach() {
            return true;
        }
    }

    public OplusWifiTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, NetworkController networkController, AccessPointController accessPointController, WifiManager wifiManager, ConnectivityManager connectivityManager, PanelInteractor panelInteractor, SatellitePolicy satellitePolicy, KeyguardStateController keyguardStateController, UserTracker userTracker, OplusQSDetailInteractor.Factory factory, QSTileInlineDetailAdapter.Factory factory2, WifiRepository wifiRepository, CoroutineContext coroutineContext) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger, networkController, accessPointController);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSatellitePolicyCallback = anonymousClass1;
        this.mNetworkCallback = new AnonymousClass2();
        this.mWifi7HasLoad = false;
        this.mIsCaptivePortal = false;
        this.mCurConnectedSSID = "";
        this.mWifiManager = wifiManager;
        this.mConnectivityManager = connectivityManager;
        this.mOplusWifiControllerExt = ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getAccessPointControllerEx();
        if (SystemUIInlineViewHelper.isSupportWifiDetail(this.mContext)) {
            SystemUIInlineViewHelper.setComponentProvider("oplus.inlineui.category.QS_DETAIL_WIFI", SystemUIInlineViewHelper$configWifiDetailView$1.INSTANCE);
            SystemUIInlineViewHelper.setViewFactory$default("oplus.inlineui.category.QS_DETAIL_WIFI");
            QSTileInlineDetailAdapter qSTileInlineDetailAdapterCreate = factory2.create("wifi", WifiTile.WIFI_SETTINGS);
            WifiInlineDetailAdapter wifiInlineDetailAdapter = new WifiInlineDetailAdapter();
            wifiInlineDetailAdapter.this$0 = this;
            wifiInlineDetailAdapter.mDelegate = qSTileInlineDetailAdapterCreate;
            VarHandle.storeStoreFence();
            this.mDetailAdapter = wifiInlineDetailAdapter;
        } else {
            ColorWifiDetailAdapter colorWifiDetailAdapter = new ColorWifiDetailAdapter();
            colorWifiDetailAdapter.this$0 = this;
            Looper mainLooper = Looper.getMainLooper();
            ColorWifiDetailAdapter.AnonymousClass1 anonymousClass12 = new ColorWifiDetailAdapter.AnonymousClass1();
            anonymousClass12.this$1 = colorWifiDetailAdapter;
            VarHandle.storeStoreFence();
            colorWifiDetailAdapter.mCloseRefreshHandler = new Handler(mainLooper, anonymousClass12);
            colorWifiDetailAdapter.mCacheConnectedSSID = "";
            VarHandle.storeStoreFence();
            this.mDetailAdapter = colorWifiDetailAdapter;
        }
        this.mPanelInteractor = panelInteractor;
        this.mOplusSatellitePolicy = satellitePolicy;
        this.mKeyguard = keyguardStateController;
        this.mUserTracker = userTracker;
        this.mDetailInteractor = factory.create(this.mDetailAdapter);
        this.mWifiRepository = wifiRepository;
        this.mBgCoroutineContext = coroutineContext;
    }

    @Override // com.oplus.systemui.qs.tiles.WifiTile
    public final WifiTile.WifiSignalCallback createSignalCallback() {
        OplusWifiSignalCallback oplusWifiSignalCallback = new OplusWifiSignalCallback();
        oplusWifiSignalCallback.this$0 = this;
        ((WifiTile.WifiSignalCallback) oplusWifiSignalCallback).this$0 = this;
        oplusWifiSignalCallback.mInfo = new WifiTile.CallbackInfo();
        VarHandle.storeStoreFence();
        return oplusWifiSignalCallback;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        super.dump(printWriter, strArr);
        printWriter.print("    ");
        OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mDetailListening："), this.mDetailListening, printWriter);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_wifi_inactive);
    }

    @Override // com.oplus.systemui.qs.tiles.WifiTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_QS, this.TAG, new StringBuilder("handleClick: mState.value="), ((QSTile.BooleanState) this.mState).value);
        handleUserOperationInternal$4(!((QSTile.BooleanState) this.mState).value);
    }

    @Override // com.oplus.systemui.qs.tiles.WifiTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        this.mOplusSatellitePolicy.removeCallback((SatellitePolicy.IConnectionCallback) this.mSatellitePolicyCallback);
    }

    @Override // com.oplus.systemui.qs.tiles.WifiTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        super.handleInitialize();
        this.mOplusSatellitePolicy.addCallback((SatellitePolicy.IConnectionCallback) this.mSatellitePolicyCallback);
        Lifecycle lifecycle = getLifecycle();
        StateFlow stateFlowIsWifiEnabled = this.mWifiRepository.isWifiEnabled();
        OplusQSDetailInteractor oplusQSDetailInteractor = this.mDetailInteractor;
        Objects.requireNonNull(oplusQSDetailInteractor);
        OplusWifiTile$$ExternalSyntheticLambda2 oplusWifiTile$$ExternalSyntheticLambda2 = new OplusWifiTile$$ExternalSyntheticLambda2();
        oplusWifiTile$$ExternalSyntheticLambda2.f$0 = oplusQSDetailInteractor;
        VarHandle.storeStoreFence();
        QSFlowExKt.alwaysCollectFlow(lifecycle, stateFlowIsWifiEnabled, this.mBgCoroutineContext, oplusWifiTile$$ExternalSyntheticLambda2);
    }

    @Override // com.oplus.systemui.qs.tiles.WifiTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSecondaryClick(Expandable expandable) {
        if (!((AccessPointControllerImpl) this.mWifiController).canConfigWifi()) {
            this.mActivityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.WIFI_SETTINGS"), 0);
            return;
        }
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isShowPhoneAntiTheftLocation() && PhoneAntiTheftLocationObserver.Companion.getInstance().mIsPhoneAntiTheftLocation && OsBinderCacheUtils.getCurrentUserId() == 0) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguard;
            if (keyguardStateControllerImpl.mSecure && keyguardStateControllerImpl.mShowing) {
                ActivityStarter activityStarter = this.mActivityStarter;
                OplusWifiTile$$ExternalSyntheticLambda3 oplusWifiTile$$ExternalSyntheticLambda3 = new OplusWifiTile$$ExternalSyntheticLambda3(0);
                oplusWifiTile$$ExternalSyntheticLambda3.f$0 = this;
                oplusWifiTile$$ExternalSyntheticLambda3.f$1 = expandable;
                VarHandle.storeStoreFence();
                activityStarter.postQSRunnableDismissingKeyguard(oplusWifiTile$$ExternalSyntheticLambda3);
                return;
            }
        }
        showOplusQSDetailDialogProvider(expandable);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (z || !this.mDetailListening) {
            return;
        }
        setDetailListening(false);
    }

    @Override // com.oplus.systemui.qs.tiles.WifiTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        WifiTile.CallbackInfo callbackInfo = this.mSignalCallback.mInfo;
        boolean z = false;
        boolean z2 = !QSTileEx.UiState.OFF.equals(obj) && (QSTileEx.UiState.ON.equals(obj) || callbackInfo.enabled);
        if (LogUtil.getNormalDebug()) {
            String str = this.TAG;
            StringBuilder sb = new StringBuilder("handleUpdateState: arg: ");
            sb.append(obj);
            sb.append(", cb.enabled: ");
            LogUtil.d(LogUtil.TAG_QS, str, KeyguardLogger$$ExternalSyntheticOutline0.m(sb, callbackInfo.enabled, ", enabled: ", z2));
        }
        OplusQSNetworkControllerEx qsNetworkControllerEx = getQuickSettingsEx().getQsNetworkControllerEx();
        if (callbackInfo.enabled) {
            int i = callbackInfo.wifiSignalIconId;
            if (i <= 0) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_QS, this.TAG, "isWifiConnected wifiSignalIconId is less than 0");
                }
            } else if (callbackInfo.ssid != null || (i != 17303107 && i != WifiIcons.QS_WIFI_DISCONNECTED)) {
                if (qsNetworkControllerEx.getIsWifiToData()) {
                    FeatureOption.INSTANCE.getClass();
                    if (FeatureOption.isExpRegion()) {
                        OplusStatusBarRomUpdateManager companion = OplusStatusBarRomUpdateManager.Companion.getInstance(this.mContext);
                        boolean showWifiIndicatorWhenEnabled = companion != null ? companion.getShowWifiIndicatorWhenEnabled() : true;
                        if (CustomizeFeatureOption.sWlanIconAlwaysOn && showWifiIndicatorWhenEnabled) {
                            if (LogUtil.getNormalDebug()) {
                                LogUtil.d(LogUtil.TAG_QS, this.TAG, "isWifiConnected showWifiIndicatorWhenEnabled");
                            }
                        }
                    } else if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_QS, this.TAG, "isWifiConnected FeatureOption.INSTANCE.isExpRegion():false");
                    }
                } else if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_QS, this.TAG, "isWifiConnected ext.getIsWifiToData:false");
                }
                z = true;
            } else if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, this.TAG, "isWifiConnected cb.wifiSignalIconId than WifiIcons.QS_WIFI_NO_NETWORK equals:true");
            }
        } else if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, this.TAG, "isWifiConnected cb.enable:false");
        }
        NetworkController networkController = this.mController;
        if (z) {
            String str2 = callbackInfo.statusLabel;
            if (!TextUtils.isEmpty(str2) && ((NetworkControllerImpl) networkController).hasWifiInternet()) {
                str2 = "";
            }
            booleanState.secondaryLabel = str2;
        } else {
            booleanState.secondaryLabel = "";
        }
        booleanState.state = 2;
        booleanState.dualTarget = !this.mUserTracker.getUserInfo().isGuest();
        booleanState.value = z2;
        if (LogUtil.getNormalDebug()) {
            String str3 = this.TAG;
            StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("handleUpdateState: wifiConnected: ", ", cb.statusLabel: ", z);
            sbM.append(callbackInfo.statusLabel);
            sbM.append(", state.value: ");
            sbM.append(booleanState.value);
            sbM.append(" secondaryLabel: ");
            sbM.append((Object) booleanState.secondaryLabel);
            sbM.append(" cb.wifiSignalIconId:");
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(callbackInfo.wifiSignalIconId, LogUtil.TAG_QS, str3, sbM);
        }
        StringBuilder sb2 = new StringBuilder();
        Resources resources = this.mContext.getResources();
        this.mCurConnectedSSID = "";
        if (!booleanState.value) {
            booleanState.state = 1;
            booleanState.label = resources.getString(R.string.quick_settings_wifi_label);
            booleanState.labelDesc = "";
        } else if (z) {
            String passpointProviderFriendlyName = callbackInfo.ssid;
            if (passpointProviderFriendlyName == null) {
                NetworkControllerImpl networkControllerImpl = (NetworkControllerImpl) networkController;
                WifiInfo wifiInfo = networkControllerImpl.getDefaultNetworkCapabilities() != null ? (WifiInfo) networkControllerImpl.getDefaultNetworkCapabilities().getTransportInfo() : null;
                if (wifiInfo != null) {
                    passpointProviderFriendlyName = (wifiInfo.isPasspointAp() || wifiInfo.isOsuAp()) ? wifiInfo.getPasspointProviderFriendlyName() : wifiInfo.getSSID();
                }
            }
            String strRemoveDoubleQuotes = passpointProviderFriendlyName != null ? WifiTile.removeDoubleQuotes(passpointProviderFriendlyName) : "";
            this.mCurConnectedSSID = strRemoveDoubleQuotes;
            booleanState.label = TextUtils.isEmpty(strRemoveDoubleQuotes) ? resources.getString(R.string.quick_settings_wifi_label) : this.mCurConnectedSSID;
            if (((OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class)).enableSeparateNotificationAndQS()) {
                booleanState.labelDesc = this.mContext.getString(R.string.quick_settings_connected);
            } else {
                booleanState.labelDesc = "";
            }
        } else {
            booleanState.label = resources.getString(R.string.quick_settings_wifi_label);
            if (((OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class)).enableSeparateNotificationAndQS()) {
                booleanState.labelDesc = this.mContext.getString(R.string.oplus_qs_status_subtitle_open);
            } else {
                booleanState.labelDesc = "";
            }
        }
        if (booleanState.value) {
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_wifi_active);
        } else {
            booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_wifi_inactive);
        }
        sb2.append(this.mContext.getString(R.string.quick_settings_wifi_label));
        sb2.append(",");
        if (booleanState.value && z) {
            sb2.append(callbackInfo.wifiSignalContentDescription);
            sb2.append(",");
            sb2.append(WifiTile.removeDoubleQuotes(callbackInfo.ssid));
            if (!TextUtils.isEmpty(booleanState.secondaryLabel)) {
                sb2.append(",");
                sb2.append(booleanState.secondaryLabel);
            }
        }
        booleanState.contentDescription = sb2.toString();
        booleanState.dualLabelContentDescription = resources.getString(R.string.accessibility_quick_settings_open_settings, getTileLabel());
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean handleUserOperation(Object obj) {
        LogUtil.i(LogUtil.TAG_QS, this.TAG, "handleUserOperation: operation=" + obj);
        return handleUserOperationInternal$4(QSTileEx.UiState.ON.equals(obj));
    }

    public final boolean handleUserOperationInternal$4(boolean z) {
        if (!((AccessPointControllerImpl) this.mWifiController).canConfigWifi()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, this.TAG, "handleUserOperationInternal: mWifiController.canConfigWifi() = false, go to Settings");
            }
            this.mActivityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.WIFI_SETTINGS"), 0);
            return false;
        }
        ((QSTile.BooleanState) this.mState).copyTo(this.mStateBeforeClick);
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isShowPhoneAntiTheftLocation() && PhoneAntiTheftLocationObserver.Companion.getInstance().mIsPhoneAntiTheftLocation && OsBinderCacheUtils.getCurrentUserId() == 0) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguard;
            if (keyguardStateControllerImpl.mSecure && keyguardStateControllerImpl.mShowing && !z) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_QS, this.TAG, "handleUserOperationInternal: postQSRunnableDismissingKeyguard to setWifiEnable false");
                }
                ActivityStarter activityStarter = this.mActivityStarter;
                OplusWifiTile$$ExternalSyntheticLambda0 oplusWifiTile$$ExternalSyntheticLambda0 = new OplusWifiTile$$ExternalSyntheticLambda0(2);
                oplusWifiTile$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                activityStarter.postQSRunnableDismissingKeyguard(oplusWifiTile$$ExternalSyntheticLambda0);
                return false;
            }
        }
        this.mController.setWifiEnabled(z);
        return true;
    }

    @Override // com.oplus.systemui.qs.tiles.WifiTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.lottiePrefix = "qs_wifi_lottie";
        booleanState.lottieSupport = 17;
        booleanState.toggleable = true;
        booleanState.colorfulConfig = QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_BLUE_COLOR;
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

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public void setDetailListening(boolean z) {
        if (LogUtil.getNormalDebug()) {
            String str = this.TAG;
            StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("setDetailListening:", " dialog isShowing:", z);
            sbM.append(this.mDetailInteractor.isShowing());
            LogUtil.d(LogUtil.TAG_QS, str, sbM.toString());
        }
        int i = 3;
        QSTileImpl.H h = this.mHandler;
        AccessPointController accessPointController = this.mWifiController;
        DetailAdapter detailAdapter = this.mDetailAdapter;
        if (z) {
            OplusWifiTile$$ExternalSyntheticLambda0 oplusWifiTile$$ExternalSyntheticLambda0 = new OplusWifiTile$$ExternalSyntheticLambda0(0);
            oplusWifiTile$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            h.post(oplusWifiTile$$ExternalSyntheticLambda0);
            if (detailAdapter instanceof ColorWifiDetailAdapter) {
                ((AccessPointControllerImpl) accessPointController).addAccessPointCallback((ColorWifiDetailAdapter) detailAdapter);
                if (!this.mWifi7HasLoad) {
                    OplusWifiTile$$ExternalSyntheticLambda0 oplusWifiTile$$ExternalSyntheticLambda02 = new OplusWifiTile$$ExternalSyntheticLambda0(i);
                    oplusWifiTile$$ExternalSyntheticLambda02.f$0 = this;
                    VarHandle.storeStoreFence();
                    h.post(oplusWifiTile$$ExternalSyntheticLambda02);
                }
            }
        } else {
            OplusWifiTile$$ExternalSyntheticLambda0 oplusWifiTile$$ExternalSyntheticLambda03 = new OplusWifiTile$$ExternalSyntheticLambda0(1);
            oplusWifiTile$$ExternalSyntheticLambda03.f$0 = this;
            VarHandle.storeStoreFence();
            h.post(oplusWifiTile$$ExternalSyntheticLambda03);
            if (detailAdapter instanceof ColorWifiDetailAdapter) {
                ((AccessPointControllerImpl) accessPointController).removeAccessPointCallback((ColorWifiDetailAdapter) detailAdapter);
                if (!this.mWifi7HasLoad) {
                    OplusWifiTile$$ExternalSyntheticLambda0 oplusWifiTile$$ExternalSyntheticLambda04 = new OplusWifiTile$$ExternalSyntheticLambda0(i);
                    oplusWifiTile$$ExternalSyntheticLambda04.f$0 = this;
                    VarHandle.storeStoreFence();
                    h.post(oplusWifiTile$$ExternalSyntheticLambda04);
                }
            }
            this.mOplusWifiControllerExt.clear();
        }
        this.mDetailListening = z;
    }

    public final void showOplusQSDetailDialogProvider(Expandable expandable) {
        View view = expandable != null ? expandable.getView() : null;
        setDetailListening(true);
        DetailAdapter detailAdapter = this.mDetailAdapter;
        if (detailAdapter instanceof ColorWifiDetailAdapter) {
            ColorWifiDetailAdapter colorWifiDetailAdapter = (ColorWifiDetailAdapter) detailAdapter;
            OplusWifiTile oplusWifiTile = colorWifiDetailAdapter.this$0;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, oplusWifiTile.TAG, "checkAPsCacheAvailable -> mCacheID:" + ((Object) LogUtil.getLogSafeMessage(colorWifiDetailAdapter.mCacheConnectedSSID, 1, 1)) + " mCurID:" + ((Object) LogUtil.getLogSafeMessage(oplusWifiTile.mCurConnectedSSID, 1, 1)));
            }
            if (!TextUtils.equals(colorWifiDetailAdapter.mCacheConnectedSSID, oplusWifiTile.mCurConnectedSSID)) {
                colorWifiDetailAdapter.mAPs = null;
                colorWifiDetailAdapter.mCacheConnectedSSID = "";
            }
        }
        this.mDetailInteractor.show(view);
    }
}
