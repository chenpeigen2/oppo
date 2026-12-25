package com.oplus.systemui.qs;

import android.content.Context;
import android.content.DialogInterface;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.util.Log;
import androidx.appcompat.app.AlertDialog;
import com.android.ims.ImsManager;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Collection;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusLocationTileEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusLocationTileEx";
    private final Context mContext;
    private AlertDialog mDialog;
    private final KeyguardStateController mKeyguardController;
    private final LocationController mLocationController;
    private final SubscriptionManager mSubscriptionManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusLocationTileEx(Context context, LocationController locationController, KeyguardStateController keyguardStateController) {
        this.mContext = context;
        this.mLocationController = locationController;
        this.mKeyguardController = keyguardStateController;
        this.mSubscriptionManager = (SubscriptionManager) context.getSystemService(SubscriptionManager.class);
    }

    public final boolean shouldGPSTileShowVoWifiDialog() {
        SubscriptionManager subscriptionManager;
        List<SubscriptionInfo> activeSubscriptionInfoList;
        if (((LocationControllerImpl) this.mLocationController).isLocationEnabled() && (subscriptionManager = this.mSubscriptionManager) != null && (activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList()) != null) {
            List<SubscriptionInfo> list = activeSubscriptionInfoList;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (SubscriptionInfo subscriptionInfo : list) {
                    Companion companion = Companion;
                    subscriptionInfo.getClass();
                    Context context = this.mContext;
                    companion.getClass();
                    int simSlotIndex = subscriptionInfo.getSimSlotIndex();
                    if (!CustomizeFeatureOption.checkSlotIdValid(simSlotIndex) ? false : CustomizeFeatureOption.sIsSupportGPSTileShowVoWifiDialog[simSlotIndex]) {
                        ImsManager imsManager = ImsManager.getInstance(context, simSlotIndex);
                        if (imsManager.isWfcEnabledByPlatform() && imsManager.isWfcEnabledByUser()) {
                            if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_QS)) {
                                return true;
                            }
                            Log.d("SystemUi--QuickSettings", "OplusLocationTileEx-->should show dialog for VoWifi if want to disable GPS");
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void showDialog() {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.mContext, R.style.COUIAlertDialog_Center);
        cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.customize_qs_location_disable_ok, (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.setMessage(R.string.customize_qs_location_disable_message).setTitle(R.string.customize_qs_location_disable_tip).create();
        if (alertDialogCreate.getWindow() != null) {
            SystemUIDialog.setWindowOnTop(alertDialogCreate, ((KeyguardStateControllerImpl) this.mKeyguardController).mShowing);
        }
        this.mDialog = alertDialogCreate;
        alertDialogCreate.show();
    }
}
