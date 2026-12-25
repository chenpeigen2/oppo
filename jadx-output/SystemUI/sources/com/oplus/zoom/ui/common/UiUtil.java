package com.oplus.zoom.ui.common;

import android.app.OplusActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import android.os.UserHandle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import com.oplus.app.OplusAppInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class UiUtil {
    public static Drawable getAppDrawable(Context context, String str, int i) {
        PackageManager packageManager = context.getPackageManager();
        try {
            UiLogUtils.d("getApplicationInfo by userId = " + i);
            return packageManager.getApplicationIcon(packageManager.getApplicationInfoAsUser(str, 512, i));
        } catch (PackageManager.NameNotFoundException e) {
            UiLogUtils.w(FileProvider$$ExternalSyntheticOutline0.m("ApplicationInfo cannot be found for pkg:", str), e.getMessage());
            return null;
        }
    }

    public static ResolveInfo getResolveInfo(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            UiLogUtils.d("getResolveInfo failed, packageName is null");
            return null;
        }
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.setPackage(str);
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.addFlags(268435456);
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities != null && listQueryIntentActivities.size() > 0) {
            return listQueryIntentActivities.get(0);
        }
        UiLogUtils.d(" getResolveInfo failed, packageName = " + str);
        return null;
    }

    public static boolean isPackageShowOnFront(OplusActivityManager oplusActivityManager, String str, int i) {
        ApplicationInfo applicationInfo;
        int userId;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        List arrayList = new ArrayList();
        try {
            arrayList = oplusActivityManager.getAllTopAppInfos();
        } catch (RemoteException e) {
            e.printStackTrace();
            UiLogUtils.e(" getAllTopAppInfos failed.. ", e);
        }
        if (arrayList == null || arrayList.size() == 0) {
            UiLogUtils.w(" getAllTopAppInfos failed, appInfos is null");
            return false;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            OplusAppInfo oplusAppInfo = (OplusAppInfo) arrayList.get(i2);
            if (oplusAppInfo != null && (applicationInfo = oplusAppInfo.appInfo) != null) {
                String str2 = applicationInfo.packageName;
                try {
                    userId = UserHandle.getUserId(applicationInfo.uid);
                } catch (Exception e2) {
                    UiLogUtils.e("getUserId failed : UnSupportedApiVersionException", e2);
                    userId = i;
                }
                if (str.equalsIgnoreCase(str2) && userId == i) {
                    return true;
                }
            }
        }
        return false;
    }
}
