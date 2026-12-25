package com.android.systemui.qs.tiles.dialog;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.android.settingslib.satellite.SatelliteDialogUtils;
import com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy;
import com.android.wifitrackerlib.WifiEntry;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda8 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InternetDialogDelegateLegacy f$0;

    public /* synthetic */ InternetDialogDelegateLegacy$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
        switch (i) {
            case 0:
                WifiEntry wifiEntry = internetDialogDelegateLegacy.mConnectedWifiEntry;
                if (wifiEntry != null) {
                    internetDialogDelegateLegacy.mInternetDetailsContentController.launchWifiDetailsSetting(view, wifiEntry.getKey());
                    break;
                }
                break;
            case 1:
                InternetDetailsContentController internetDetailsContentController = internetDialogDelegateLegacy.mInternetDetailsContentController;
                Intent configuratorQrCodeGeneratorIntentOrNull = internetDetailsContentController.getConfiguratorQrCodeGeneratorIntentOrNull(internetDialogDelegateLegacy.mConnectedWifiEntry);
                if (configuratorQrCodeGeneratorIntentOrNull != null) {
                    internetDetailsContentController.startActivity(configuratorQrCodeGeneratorIntentOrNull, view);
                    internetDialogDelegateLegacy.mUiEventLogger.log(InternetDialogDelegateLegacy.InternetDialogEvent.SHARE_WIFI_QS_BUTTON_CLICKED);
                    break;
                }
                break;
            case 2:
                boolean zIsChecked = internetDialogDelegateLegacy.mWiFiToggle.isChecked();
                Job job = internetDialogDelegateLegacy.mClickJob;
                if (job == null || job.isCompleted()) {
                    Context context = internetDialogDelegateLegacy.mDialog.getContext();
                    CoroutineScope coroutineScope = internetDialogDelegateLegacy.mCoroutineScope;
                    InternetDialogDelegateLegacy$$ExternalSyntheticLambda15 internetDialogDelegateLegacy$$ExternalSyntheticLambda15 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda15();
                    internetDialogDelegateLegacy$$ExternalSyntheticLambda15.f$0 = internetDialogDelegateLegacy;
                    internetDialogDelegateLegacy$$ExternalSyntheticLambda15.f$1 = zIsChecked;
                    VarHandle.storeStoreFence();
                    internetDialogDelegateLegacy.mClickJob = SatelliteDialogUtils.mayStartSatelliteWarningDialog(context, coroutineScope, 0, internetDialogDelegateLegacy$$ExternalSyntheticLambda15);
                    break;
                }
                break;
            case 3:
                internetDialogDelegateLegacy.mInternetDetailsContentController.mConnectivityManager.setAirplaneMode(false);
                break;
            case 4:
                internetDialogDelegateLegacy.mInternetDetailsContentController.launchMobileNetworkSettings(view);
                break;
            default:
                InternetDetailsContentController internetDetailsContentController2 = internetDialogDelegateLegacy.mInternetDetailsContentController;
                internetDetailsContentController2.startActivity(internetDetailsContentController2.getSettingsIntent(), view);
                break;
        }
    }
}
