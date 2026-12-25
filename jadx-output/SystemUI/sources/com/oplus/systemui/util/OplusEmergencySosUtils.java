package com.oplus.systemui.util;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.telecom.TelecomManager;
import com.android.systemui.R;
import com.oplusos.systemui.common.feature.FeatureOption;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusEmergencySosUtils {
    private static final String PERSONAL_SAFETY_FEATURE_NAME = "com.google.android.feature.PERSONAL_SAFETY";

    public static final Intent createEmergencyDialerIntent(Context context, String str) {
        FeatureOption.INSTANCE.getClass();
        int i = 1;
        if (!FeatureOption.isExpRegion()) {
            if (Intrinsics.areEqual(str, "from_power_page")) {
                String string = context.getString(R.string.sos_package);
                Intent intent = new Intent("oplus.intent.action.LAUNCH_SOS_HELPER");
                intent.setPackage(string);
                intent.putExtra("start_type", str);
                return intent;
            }
            Intent intentCreateLaunchEmergencyDialerIntent = ((TelecomManager) context.getSystemService("telecom")).createLaunchEmergencyDialerIntent(null);
            intentCreateLaunchEmergencyDialerIntent.setFlags(343932928);
            if (Intrinsics.areEqual(str, "from_power_page")) {
                i = 2;
            } else if (!Intrinsics.areEqual(str, "from_key_guard")) {
                i = 0;
            }
            intentCreateLaunchEmergencyDialerIntent.putExtra("com.android.phone.EmergencyDialer.extra.ENTRY_TYPE", i);
            return intentCreateLaunchEmergencyDialerIntent;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.hasSystemFeature(PERSONAL_SAFETY_FEATURE_NAME)) {
            try {
                if (packageManager.getPackageInfo(context.getString(R.string.config_preferredEmergencySosPackage), 0) != null) {
                    Intent intentCreateLaunchEmergencyDialerIntent2 = ((TelecomManager) context.getSystemService("telecom")).createLaunchEmergencyDialerIntent(null);
                    intentCreateLaunchEmergencyDialerIntent2.setFlags(343932928);
                    if (Intrinsics.areEqual(str, "from_power_page")) {
                        i = 2;
                    } else if (!Intrinsics.areEqual(str, "from_key_guard")) {
                        i = 0;
                    }
                    intentCreateLaunchEmergencyDialerIntent2.putExtra("com.android.phone.EmergencyDialer.extra.ENTRY_TYPE", i);
                    return intentCreateLaunchEmergencyDialerIntent2;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string2 = context.getString(R.string.sos_package);
        Intent intent2 = new Intent("oplus.intent.action.LAUNCH_SOS_HELPER");
        intent2.setPackage(string2);
        intent2.putExtra("start_type", str);
        return intent2;
    }
}
