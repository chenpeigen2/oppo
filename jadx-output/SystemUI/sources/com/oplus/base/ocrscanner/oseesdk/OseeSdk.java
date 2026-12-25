package com.oplus.base.ocrscanner.oseesdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.oplus.base.ocrscanner.oseesdk.utils.LogHelper;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OseeSdk {
    public static final OseeSdk INSTANCE = new OseeSdk();
    private static final String TAG = "OseeSdk_";

    private OseeSdk() {
    }

    public static final Pair<Intent, Integer> getAppIntent(Context context, Intent intent) {
        LogHelper.d$default(LogHelper.INSTANCE, TAG, "getAppIntent", null, 4, null);
        return OseeSdkHandler.getAppIntent(context, intent);
    }

    public static final boolean getMetaDataBoolean(Context context, String str) {
        LogHelper.INSTANCE.i(TAG, "metaDataName:" + str, "getMetaDataBoolean");
        return OseeSdkHandler.getMetaDataBoolean(context, str);
    }

    public static final int getMetaDataInt(Context context, String str) {
        LogHelper.INSTANCE.i(TAG, "metaDataName:" + str, "hasMetaData");
        return OseeSdkHandler.getMetaDataInt(context, str);
    }

    public static final boolean hasAction(Context context, String str) {
        LogHelper.INSTANCE.i(TAG, "action:" + str, "hasAction");
        return OseeSdkHandler.hasAction(context, str);
    }

    public static final boolean hasMetaData(Context context, String str) {
        LogHelper.INSTANCE.i(TAG, "metaDataName:" + str, "hasMetaData");
        return OseeSdkHandler.hasMetaData(context, str);
    }

    public static final int isScannerSupport(Context context) {
        LogHelper.i$default(LogHelper.INSTANCE, TAG, "isScannerSupport", null, 4, null);
        return OseeSdkHandler.isScannerSupport(context);
    }

    public static final void showInstallDialog(Activity activity) {
        LogHelper.d$default(LogHelper.INSTANCE, TAG, "showInstallDialog", null, 4, null);
        OseeSdkHandler.showInstallDialog(activity);
    }

    public static final int startScannerActivity(Context context, Intent intent, Bundle bundle) {
        LogHelper.INSTANCE.d(TAG, "intent:" + intent + ",extras:" + intent.getExtras() + ",bundle:" + bundle, "startScannerActivity");
        return OseeSdkHandler.startScannerActivity(context, intent, bundle);
    }

    public static /* synthetic */ int startScannerActivity$default(Context context, Intent intent, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return startScannerActivity(context, intent, bundle);
    }
}
