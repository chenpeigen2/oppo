package com.oplus.shield.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import io.grpc.Status$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class PackageUtils {
    public static String getValueFromManifest(Context context, String str, String str2) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(str, 128).metaData;
            return (bundle == null || !bundle.containsKey(str2)) ? "" : bundle.getString(str2);
        } catch (PackageManager.NameNotFoundException e) {
            PLog.e("Unable to fetch metadata from teh manifest " + e.getMessage());
            Status$$ExternalSyntheticBUOutline0.m("Unable to fetch metadata from teh manifest", e);
            return null;
        }
    }
}
