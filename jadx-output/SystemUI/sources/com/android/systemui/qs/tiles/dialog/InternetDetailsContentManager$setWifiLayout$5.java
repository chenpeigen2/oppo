package com.android.systemui.qs.tiles.dialog;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.CompoundButton;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDetailsContentManager$setWifiLayout$5 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InternetDetailsContentManager $tmp0;

    public /* synthetic */ InternetDetailsContentManager$setWifiLayout$5(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                InternetDetailsContentManager.access$onClickSeeMoreButton(this.$tmp0, view);
                break;
            case 1:
                InternetDetailsContentController internetDetailsContentController = this.$tmp0.internetDetailsContentController;
                Intent configuratorQrCodeGeneratorIntentOrNull = internetDetailsContentController.getConfiguratorQrCodeGeneratorIntentOrNull(this.$tmp0.getConnectedWifiEntry$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core());
                if (configuratorQrCodeGeneratorIntentOrNull != null) {
                    internetDetailsContentController.startActivity(configuratorQrCodeGeneratorIntentOrNull, view);
                    this.$tmp0.uiEventLogger.log(InternetDetailsContentManager.InternetDetailsEvent.SHARE_WIFI_QS_BUTTON_CLICKED);
                    break;
                }
                break;
            case 2:
                this.$tmp0.internetDetailsContentController.mConnectivityManager.setAirplaneMode(false);
                break;
            case 3:
                int activeAutoSwitchNonDdsSubId = this.$tmp0.internetDetailsContentController.getActiveAutoSwitchNonDdsSubId();
                if (activeAutoSwitchNonDdsSubId != -1) {
                    InternetDetailsContentManager.access$showTurnOffAutoDataSwitchDialog(this.$tmp0, activeAutoSwitchNonDdsSubId);
                }
                this.$tmp0.internetDetailsContentController.connectCarrierNetwork();
                break;
            case 4:
                CompoundButton compoundButton = this.$tmp0.mobileDataToggle;
                if (compoundButton == null) {
                    compoundButton = null;
                }
                boolean zIsChecked = compoundButton.isChecked();
                if (!zIsChecked && InternetDetailsContentManager.access$shouldShowMobileDialog(this.$tmp0)) {
                    CompoundButton compoundButton2 = this.$tmp0.mobileDataToggle;
                    (compoundButton2 != null ? compoundButton2 : null).setChecked(true);
                    InternetDetailsContentManager.access$showTurnOffMobileDialog(this.$tmp0);
                    break;
                } else if (this.$tmp0.internetDetailsContentController.mIsMobileDataEnabled != zIsChecked) {
                    InternetDetailsContentController internetDetailsContentController2 = this.$tmp0.internetDetailsContentController;
                    InternetDetailsContentManager internetDetailsContentManager = this.$tmp0;
                    Context context = internetDetailsContentManager.context;
                    internetDetailsContentController2.setMobileDataEnabled(context != null ? context : null, internetDetailsContentManager.defaultDataSubId, zIsChecked);
                    break;
                }
                break;
            case 5:
                this.$tmp0.internetDetailsContentController.launchMobileNetworkSettings(view);
                break;
            case 6:
                CompoundButton compoundButton3 = this.$tmp0.wifiToggle;
                if (compoundButton3 == null) {
                    compoundButton3 = null;
                }
                compoundButton3.toggle();
                CompoundButton compoundButton4 = this.$tmp0.wifiToggle;
                InternetDetailsContentManager.access$handleWifiToggleClicked(this.$tmp0, (compoundButton4 != null ? compoundButton4 : null).isChecked());
                break;
            case 7:
                InternetDetailsContentManager.access$onClickConnectedWifi(this.$tmp0, view);
                break;
            default:
                InternetDetailsContentController internetDetailsContentController3 = this.$tmp0.internetDetailsContentController;
                internetDetailsContentController3.getClass();
                Intent intent = new Intent("android.settings.WIFI_SCANNING_SETTINGS");
                intent.addFlags(268435456);
                internetDetailsContentController3.startActivity(intent, view);
                break;
        }
    }
}
