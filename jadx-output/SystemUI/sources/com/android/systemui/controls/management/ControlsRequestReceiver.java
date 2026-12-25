package com.android.systemui.controls.management;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Parcelable;
import android.os.UserHandle;
import android.service.controls.Control;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsRequestReceiver extends BroadcastReceiver {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ControlsRequestReceiver";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean isPackageInForeground(Context context, String str) throws PackageManager.NameNotFoundException {
            try {
                int packageUid = context.getPackageManager().getPackageUid(str, 0);
                ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
                if ((activityManager != null ? activityManager.getUidImportance(packageUid) : 1000) == 100) {
                    return true;
                }
                ChildHelper$$ExternalSyntheticOutline0.m(packageUid, "Uid ", " not in foreground", ControlsRequestReceiver.TAG);
                return false;
            } catch (PackageManager.NameNotFoundException unused) {
                ConstraintSet$$ExternalSyntheticOutline0.m("Package ", str, " not found", ControlsRequestReceiver.TAG);
                return false;
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context.getPackageManager().hasSystemFeature("android.software.controls")) {
            try {
                ComponentName componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.COMPONENT_NAME", ComponentName.class);
                if (componentName == null) {
                    Log.e(TAG, "Null target component");
                    return;
                }
                try {
                    Parcelable parcelable = (Control) intent.getParcelableExtra("android.service.controls.extra.CONTROL", Control.class);
                    if (parcelable == null) {
                        Log.e(TAG, "Null control");
                        return;
                    }
                    if (Companion.isPackageInForeground(context, componentName.getPackageName())) {
                        Intent intent2 = new Intent(context, (Class<?>) ControlsRequestDialog.class);
                        intent2.putExtra("android.intent.extra.COMPONENT_NAME", componentName);
                        intent2.putExtra("android.service.controls.extra.CONTROL", parcelable);
                        intent2.addFlags(268566528);
                        intent2.putExtra("android.intent.extra.USER_ID", context.getUserId());
                        context.startActivityAsUser(intent2, UserHandle.SYSTEM);
                    }
                } catch (Exception e) {
                    Log.e(TAG, "Malformed intent extra Control", e);
                }
            } catch (Exception e2) {
                Log.e(TAG, "Malformed intent extra ComponentName", e2);
            }
        }
    }
}
