package com.oplus.base.ocrscanner.oseesdk.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.android.settingslib.metadata.UtilsKt$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.oplus.transition.OplusAnimationController;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ApplicationUtil {
    public static final ApplicationUtil INSTANCE = new ApplicationUtil();
    private static final String TAG = "EnableAppUtil";

    private ApplicationUtil() {
    }

    public static final boolean getMetaDataBoolean(Context context, String str, String str2, boolean z) {
        Object objM10817constructorimpl;
        Bundle bundle;
        try {
            bundle = context.getPackageManager().getApplicationInfo(str, 128).metaData;
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (bundle != null && bundle.containsKey(str2)) {
            return bundle.getBoolean(str2, z);
        }
        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogHelper.e$default(LogHelper.INSTANCE, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("getMetaDataBoolean error: ", thM10818exceptionOrNullimpl), null, 4, null);
        }
        return z;
    }

    public static /* synthetic */ boolean getMetaDataBoolean$default(Context context, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return getMetaDataBoolean(context, str, str2, z);
    }

    public static final int getMetaDataInt(Context context, String str, String str2, int i) {
        Bundle bundle;
        try {
            bundle = context.getPackageManager().getApplicationInfo(str, 128).metaData;
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM != null) {
                LogHelper.e$default(LogHelper.INSTANCE, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("getMetaDataInt error: ", thM), null, 4, null);
            }
        }
        return (bundle != null && bundle.containsKey(str2)) ? bundle.getInt(str2, i) : i;
    }

    public static /* synthetic */ int getMetaDataInt$default(Context context, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = -1;
        }
        return getMetaDataInt(context, str, str2, i);
    }

    public static final boolean hasAction(Context context, String str, String str2) {
        boolean z = !context.getPackageManager().queryIntentActivities(UtilsKt$$ExternalSyntheticOutline0.m(str2, str), OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS).isEmpty();
        LogHelper.d$default(LogHelper.INSTANCE, TAG, str + " hasAction : " + z, null, 4, null);
        return z;
    }

    public static final boolean hasMetaData(Context context, String str, String str2) {
        boolean z = false;
        try {
            z = context.getPackageManager().getApplicationInfo(str, 128).metaData.getBoolean(str2);
            LogHelper.d$default(LogHelper.INSTANCE, TAG, "hasMetaData hasMeta : " + z, null, 4, null);
            return z;
        } catch (PackageManager.NameNotFoundException e) {
            LogHelper.e$default(LogHelper.INSTANCE, TAG, "hasMetaData error : " + e, null, 4, null);
            return z;
        }
    }

    public static final boolean hasMetaDataInt(Context context, String str, String str2, int i) {
        try {
            z = context.getPackageManager().getApplicationInfo(str, 128).metaData.getInt(str2) >= i;
            LogHelper.d$default(LogHelper.INSTANCE, TAG, "hasMetaData hasMeta : " + z + " , version : " + i, null, 4, null);
            return z;
        } catch (PackageManager.NameNotFoundException e) {
            LogHelper.e$default(LogHelper.INSTANCE, TAG, "int hasMetaData error : " + e, null, 4, null);
            return z;
        }
    }
}
