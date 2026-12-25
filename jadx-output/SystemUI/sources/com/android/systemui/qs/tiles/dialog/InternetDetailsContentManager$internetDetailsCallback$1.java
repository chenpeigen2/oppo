package com.android.systemui.qs.tiles.dialog;

import android.os.Handler;
import android.util.Log;
import android.widget.LinearLayout;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import com.android.wifitrackerlib.WifiEntry;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetDetailsContentManager$internetDetailsCallback$1 implements InternetDetailsContentController.InternetDialogCallback {
    public /* synthetic */ InternetDetailsContentManager this$0;

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void dismissDialog() {
        if (InternetDetailsContentManager.DEBUG) {
            Log.d("InternetDetailsContent", "dismissDialog");
        }
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onAccessPointsChanged(List list, WifiEntry wifiEntry, boolean z) {
        InternetDetailsContentManager internetDetailsContentManager = this.this$0;
        LinearLayout linearLayout = internetDetailsContentManager.mobileNetworkLayout;
        if (linearLayout == null) {
            linearLayout = null;
        }
        boolean z2 = linearLayout.getVisibility() == 0 && internetDetailsContentManager.internetDetailsContentController.isAirplaneModeEnabled();
        Handler handler = internetDetailsContentManager.handler;
        InternetDetailsContentManager$internetDetailsCallback$1$onAccessPointsChanged$1 internetDetailsContentManager$internetDetailsCallback$1$onAccessPointsChanged$1 = new InternetDetailsContentManager$internetDetailsCallback$1$onAccessPointsChanged$1();
        internetDetailsContentManager$internetDetailsCallback$1$onAccessPointsChanged$1.this$0 = internetDetailsContentManager;
        internetDetailsContentManager$internetDetailsCallback$1$onAccessPointsChanged$1.$connectedEntry = wifiEntry;
        internetDetailsContentManager$internetDetailsCallback$1$onAccessPointsChanged$1.$wifiEntries = list;
        internetDetailsContentManager$internetDetailsCallback$1$onAccessPointsChanged$1.$ifHasMoreWifiEntries = z;
        internetDetailsContentManager$internetDetailsCallback$1$onAccessPointsChanged$1.$shouldUpdateCarrierNetwork = z2;
        VarHandle.storeStoreFence();
        handler.post(internetDetailsContentManager$internetDetailsCallback$1$onAccessPointsChanged$1);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onCapabilitiesChanged() {
        this.this$0.updateContent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onCarrierNetworkChange() {
        this.this$0.updateContent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onDataConnectionStateChanged() {
        this.this$0.updateContent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onDisplayInfoChanged$1() {
        this.this$0.updateContent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onLost() {
        this.this$0.updateContent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onRefreshCarrierInfo() {
        this.this$0.updateContent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSatelliteModemStateChanged() {
        this.this$0.updateContent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onServiceStateChanged() {
        this.this$0.updateContent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSignalStrengthsChanged() {
        this.this$0.updateContent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSimStateChanged() {
        this.this$0.updateContent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSubscriptionsChanged(int i) {
        InternetDetailsContentManager internetDetailsContentManager = this.this$0;
        internetDetailsContentManager.defaultDataSubId = i;
        internetDetailsContentManager.updateContent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onUserMobileDataStateChanged() {
        this.this$0.updateContent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onWifiScan(boolean z) {
        this.this$0.setProgressBarAnimating(z);
    }
}
