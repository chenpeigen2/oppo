package com.oplus.systemui.qs.tiles;

import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.text.TextUtils;
import com.android.settingslib.wifi.AccessPoint;
import com.android.systemui.R;
import com.android.systemui.qs.OplusAccessPointControllerEx;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.systemui.qs.base.dialog.OplusQSDetailItems;
import com.oplus.systemui.qs.tiles.OplusWifiTile;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusWifiTile.ColorWifiDetailAdapter f$0;

    public /* synthetic */ OplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        String str;
        NetworkInfo networkInfo;
        NetworkCapabilities networkCapabilities;
        int i3 = this.$r8$classId;
        boolean z = true;
        OplusWifiTile.ColorWifiDetailAdapter colorWifiDetailAdapter = this.f$0;
        switch (i3) {
            case 0:
                OplusWifiTile oplusWifiTile = colorWifiDetailAdapter.this$0;
                if (!oplusWifiTile.mSignalCallback.mInfo.enabled) {
                    NetworkRequest networkRequest = OplusWifiTile.REQUEST;
                    boolean zIsNightMode = OplusDarkModeUtil.isNightMode(oplusWifiTile.mContext);
                    int i4 = R.drawable.oplus_qs_wifi_detail_dark;
                    int i5 = zIsNightMode ? R.drawable.oplus_qs_wifi_detail_dark : R.drawable.oplus_qs_wifi_detail_light;
                    if (!oplusWifiTile.mDetailInteractor.isDarkTheme()) {
                        i4 = i5;
                    }
                    colorWifiDetailAdapter.mItems.setEmptyState(i4, R.string.wifi_is_off);
                    colorWifiDetailAdapter.mItems.setListItems(0, Collections.EMPTY_LIST, true);
                    break;
                } else {
                    colorWifiDetailAdapter.mItems.setEmptyState(R.drawable.status_bar_qs_detail_wifi_empty, R.string.quick_settings_wifi_detail_empty_text);
                    break;
                }
            case 1:
                OplusWifiTile oplusWifiTile2 = colorWifiDetailAdapter.this$0;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                colorWifiDetailAdapter.mIsScanning = true;
                if (colorWifiDetailAdapter.mAPs != null) {
                    NetworkRequest networkRequest2 = OplusWifiTile.REQUEST;
                    OplusQuickSettingsEx quickSettingsEx = oplusWifiTile2.getQuickSettingsEx();
                    OplusAccessPointControllerEx oplusAccessPointControllerEx = oplusWifiTile2.mOplusWifiControllerExt;
                    AccessPoint[] accessPointArr = colorWifiDetailAdapter.mAPs;
                    int length = accessPointArr.length;
                    int i6 = 0;
                    i2 = 0;
                    while (i6 < length) {
                        AccessPoint accessPoint = accessPointArr[i6];
                        oplusAccessPointControllerEx.updateAccessPointState(accessPoint);
                        boolean zIs24GHzWifi = oplusAccessPointControllerEx.is24GHzWifi(accessPoint);
                        boolean zIs5GHzWifi = oplusAccessPointControllerEx.is5GHzWifi(accessPoint);
                        boolean zIs6GHzWifi = oplusAccessPointControllerEx.is6GHzWifi(accessPoint);
                        OplusQSDetailItems.Item item = new OplusQSDetailItems.Item();
                        item.tag = accessPoint;
                        OplusQuickSettingsEx oplusQuickSettingsEx = quickSettingsEx;
                        item.iconResId = oplusAccessPointControllerEx.getIcon(accessPoint);
                        item.tint = z;
                        item.line1 = accessPoint.getTitle();
                        if (accessPoint.isActive() && colorWifiDetailAdapter.isItemConnected(accessPoint)) {
                            colorWifiDetailAdapter.mCacheConnectedSSID = TextUtils.emptyIfNull(accessPoint.getSsid().toString());
                            if (oplusQuickSettingsEx != null && oplusQuickSettingsEx.getQsNetworkControllerEx().isWifiDouble()) {
                                item.line2 = oplusWifiTile2.mContext.getString(R.string.dual_wifi_connect_status_summery);
                            } else if (oplusQuickSettingsEx == null || !oplusQuickSettingsEx.getQsNetworkControllerEx().getIsWifiToData()) {
                                item.line2 = accessPoint.getSummary();
                            } else {
                                item.line2 = oplusWifiTile2.mContext.getString(R.string.qs_wifi_to_data_summary);
                            }
                            str = null;
                        } else {
                            str = null;
                            item.line2 = null;
                        }
                        if (oplusQuickSettingsEx != null) {
                            if (!oplusQuickSettingsEx.getQsNetworkControllerEx().isWlanBandLabelOff()) {
                                if (zIs6GHzWifi) {
                                    str = zIs5GHzWifi ? zIs24GHzWifi ? "2.4/5/6GHz" : "5/6GHz" : zIs24GHzWifi ? "2.4/6GHz" : "6GHz";
                                } else if (zIs24GHzWifi && zIs5GHzWifi) {
                                    str = "2.4/5GHz";
                                } else if (zIs5GHzWifi) {
                                    str = "5GHz";
                                }
                            }
                            item.frequency = str;
                        }
                        boolean z2 = accessPoint.isSaved() && item.line2 == null;
                        item.isSaved = z2;
                        if (item.line2 != null) {
                            item.activeLabel = true;
                        }
                        if (z2) {
                            item.line2 = "";
                        }
                        AccessPoint[] accessPointArr2 = colorWifiDetailAdapter.mAPs;
                        if (accessPointArr2.length > 0 && accessPoint == accessPointArr2[0] && accessPoint.isSaved() && (networkInfo = accessPoint.getNetworkInfo()) != null && (networkInfo.getDetailedState() == NetworkInfo.DetailedState.CONNECTING || networkInfo.getDetailedState() == NetworkInfo.DetailedState.AUTHENTICATING || networkInfo.getDetailedState() == NetworkInfo.DetailedState.OBTAINING_IPADDR)) {
                            item.line2 = oplusWifiTile2.mContext.getString(R.string.quick_settings_connecting);
                        }
                        if (item.isSaved || item.activeLabel) {
                            item.viewType = 7;
                            i2++;
                            arrayList2.add(item);
                        } else {
                            arrayList.add(item);
                        }
                        i6++;
                        quickSettingsEx = oplusQuickSettingsEx;
                        z = true;
                    }
                    i = 0;
                } else {
                    i = 0;
                    i2 = 0;
                }
                arrayList.addAll(i, arrayList2);
                String str2 = (String) arrayList.stream().map(new OplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda3()).collect(Collectors.joining(OplusKeyguardSimInputViewController.LINE_BREAKS));
                if (LogUtil.getNormalDebug()) {
                    NetworkRequest networkRequest3 = OplusWifiTile.REQUEST;
                    FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("updateItems:\n", str2, LogUtil.TAG_QS, oplusWifiTile2.TAG);
                }
                colorWifiDetailAdapter.mIsScanning = false;
                colorWifiDetailAdapter.mItemCount = arrayList.size();
                if (arrayList.size() != 0) {
                    colorWifiDetailAdapter.mItems.fireScanStateChanged(false);
                    colorWifiDetailAdapter.mItems.setListItems(i2, arrayList, true);
                    break;
                } else {
                    NetworkRequest networkRequest4 = OplusWifiTile.REQUEST;
                    QSTileImpl.H h = oplusWifiTile2.mHandler;
                    OplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda4 oplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda4 = new OplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda4();
                    oplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda4.f$0 = colorWifiDetailAdapter;
                    oplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda4.f$1 = arrayList;
                    oplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda4.f$2 = i2;
                    VarHandle.storeStoreFence();
                    h.postDelayed(oplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda4, 1000L);
                    break;
                }
                break;
            default:
                OplusWifiTile oplusWifiTile3 = colorWifiDetailAdapter.this$0;
                Network currentNetwork = oplusWifiTile3.mWifiManager.getCurrentNetwork();
                colorWifiDetailAdapter.mCurrentNetwork = currentNetwork;
                if (currentNetwork != null && (networkCapabilities = oplusWifiTile3.mConnectivityManager.getNetworkCapabilities(currentNetwork)) != null && networkCapabilities.hasCapability(17)) {
                    PanelInteractor panelInteractor = oplusWifiTile3.mPanelInteractor;
                    if (panelInteractor != null) {
                        ((PanelInteractorImpl) panelInteractor).collapsePanels();
                    }
                    oplusWifiTile3.mDetailInteractor.dismiss(true);
                    oplusWifiTile3.mConnectivityManager.startCaptivePortalApp(colorWifiDetailAdapter.mCurrentNetwork);
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_QS, oplusWifiTile3.TAG, "onDetailItemClick startCaptivePortalApp!");
                        break;
                    }
                }
                break;
        }
    }
}
