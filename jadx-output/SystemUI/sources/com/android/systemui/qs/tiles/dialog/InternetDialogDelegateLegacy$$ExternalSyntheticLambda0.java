package com.android.systemui.qs.tiles.dialog;

import android.net.wifi.WifiManager;
import androidx.lifecycle.MutableLiveData;
import com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy;
import com.android.systemui.statusbar.policy.LocationControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ InternetDialogDelegateLegacy f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        WifiManager wifiManager;
        InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
        boolean z = this.f$1;
        MutableLiveData mutableLiveData = internetDialogDelegateLegacy.mDataInternetContent;
        InternetDetailsContentController internetDetailsContentController = internetDialogDelegateLegacy.mInternetDetailsContentController;
        InternetDialogDelegateLegacy.InternetContent internetContent = new InternetDialogDelegateLegacy.InternetContent();
        internetContent.mShouldUpdateMobileNetwork = z;
        internetContent.mInternetDialogTitleString = internetDialogDelegateLegacy.getDialogTitleText();
        internetContent.mInternetDialogSubTitle = internetDialogDelegateLegacy.getSubtitleText();
        if (z) {
            internetContent.mActiveNetworkIsCellular = internetDetailsContentController.activeNetworkIsCellular();
            internetContent.mIsCarrierNetworkActive = internetDetailsContentController.isCarrierNetworkActive();
        }
        internetContent.mIsAirplaneModeEnabled = internetDetailsContentController.isAirplaneModeEnabled();
        internetContent.mHasEthernet = internetDetailsContentController.mHasEthernet;
        internetContent.mIsWifiEnabled = internetDetailsContentController.isWifiEnabled();
        boolean z2 = false;
        internetContent.mHasActiveSubIdOnDds = (internetDetailsContentController.isAirplaneModeEnabled() || internetDetailsContentController.mTelephonyManager == null) ? false : internetDetailsContentController.mHasActiveSubIdOnDds;
        internetContent.mIsDeviceLocked = internetDetailsContentController.isDeviceLocked();
        if (((LocationControllerImpl) internetDetailsContentController.mLocationController).isLocationEnabled() && (wifiManager = internetDetailsContentController.mWifiManager) != null && wifiManager.isScanAlwaysAvailable()) {
            z2 = true;
        }
        internetContent.mIsWifiScanEnabled = z2;
        internetContent.mActiveAutoSwitchNonDdsSubId = internetDetailsContentController.getActiveAutoSwitchNonDdsSubId();
        internetContent.mActiveDataSubId = internetDetailsContentController.getActiveDataSubId();
        internetContent.mCurrentSatelliteState = internetDetailsContentController.getCurrentSatelliteState();
        internetContent.mDefaultSubSignalStrengthIcon = internetDetailsContentController.getSignalStrengthDrawable$1(internetDialogDelegateLegacy.mDefaultDataSubId);
        mutableLiveData.postValue(internetContent);
    }
}
