package com.android.systemui.telephony.ui.activity;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.UserHandle;
import android.telecom.TelecomManager;
import android.util.Log;
import com.android.internal.app.AlertActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SwitchToManagedProfileForCallActivity extends AlertActivity implements DialogInterface.OnClickListener {
    private static final String APP_STORE_DIALER_QUERY = "market://search?q=dialer";
    public static final Companion Companion = new Companion();
    private static final String TAG = "SwitchToManagedProfileForCallActivity";
    public int managedProfileUserId = -10000;
    public Uri phoneNumber;
    public Intent positiveActionIntent;
    private final TelecomManager telecomManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    public SwitchToManagedProfileForCallActivity(TelecomManager telecomManager) {
        this.telecomManager = telecomManager;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (i == -1) {
            try {
                Context applicationContext = getApplicationContext();
                Intent intent = this.positiveActionIntent;
                if (intent == null) {
                    intent = null;
                }
                applicationContext.startActivityAsUser(intent, ActivityOptions.makeOpenCrossProfileAppsAnimation().toBundle(), UserHandle.of(this.managedProfileUserId));
            } catch (Exception e) {
                Log.e(TAG, "Failed to launch activity", e);
            }
        }
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r3) {
        /*
            r2 = this;
            android.view.Window r0 = r2.getWindow()
            r1 = 524288(0x80000, float:7.34684E-40)
            r0.addSystemFlags(r1)
            super.onCreate(r3)
            android.content.Intent r3 = r2.getIntent()
            android.net.Uri r3 = r3.getData()
            if (r3 != 0) goto L18
            android.net.Uri r3 = android.net.Uri.EMPTY
        L18:
            r2.phoneNumber = r3
            android.content.Intent r3 = r2.getIntent()
            java.lang.String r0 = "android.telecom.extra.MANAGED_PROFILE_USER_ID"
            r1 = -10000(0xffffffffffffd8f0, float:NaN)
            int r3 = com.android.settingslib.oplus.IntentUtils.getIntExtra(r1, r0, r3)
            r2.managedProfileUserId = r3
            com.android.internal.app.AlertController$AlertParams r3 = r2.mAlertParams
            r0 = 2131952549(0x7f1303a5, float:1.9541544E38)
            java.lang.String r0 = r2.getString(r0)
            r3.mTitle = r0
            r0 = 2131952548(0x7f1303a4, float:1.9541542E38)
            java.lang.String r0 = r2.getString(r0)
            r3.mMessage = r0
            r0 = 2131952547(0x7f1303a3, float:1.954154E38)
            java.lang.String r0 = r2.getString(r0)
            r3.mNegativeButtonText = r0
            r3.mPositiveButtonListener = r2
            r3.mNegativeButtonListener = r2
            android.telecom.TelecomManager r3 = r2.telecomManager
            r0 = 0
            if (r3 == 0) goto L59
            int r1 = r2.managedProfileUserId
            android.os.UserHandle r1 = android.os.UserHandle.of(r1)
            java.lang.String r3 = r3.getDefaultDialerPackage(r1)
            goto L5a
        L59:
            r3 = r0
        L5a:
            if (r3 == 0) goto L76
            android.content.Intent r3 = new android.content.Intent
            android.net.Uri r1 = r2.phoneNumber
            if (r1 != 0) goto L63
            goto L64
        L63:
            r0 = r1
        L64:
            java.lang.String r1 = "android.intent.action.CALL"
            r3.<init>(r1, r0)
            r0 = 2131952546(0x7f1303a2, float:1.9541538E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r0)
            if (r3 != 0) goto L8e
        L76:
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r0 = "market://search?q=dialer"
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r1 = "android.intent.action.VIEW"
            r3.<init>(r1, r0)
            r0 = 2131953610(0x7f1307ca, float:1.9543696E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r0)
        L8e:
            java.lang.Object r0 = r3.component1()
            android.content.Intent r0 = (android.content.Intent) r0
            java.lang.Object r3 = r3.component2()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r2.positiveActionIntent = r0
            com.android.internal.app.AlertController$AlertParams r0 = r2.mAlertParams
            java.lang.String r3 = r2.getString(r3)
            r0.mPositiveButtonText = r3
            r2.setupAlert()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.telephony.ui.activity.SwitchToManagedProfileForCallActivity.onCreate(android.os.Bundle):void");
    }
}
