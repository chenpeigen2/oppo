package com.oplus.systemui.keyguard.customize.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CustomizeFeatureProvider {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CustomizeFeatureProvider";
    private Context mContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final void init(Context context) {
        PackageManager packageManager;
        Log.d(TAG, "CustomizeFeatureProvider init start");
        this.mContext = context;
        ((context == null || (packageManager = context.getPackageManager()) == null) ? null : Boolean.valueOf(packageManager.hasSystemFeature(context.getString(R.string.feature_show_google_emergencydialer)))).getClass();
        Log.d(TAG, "CustomizeFeatureProvider init end");
    }
}
