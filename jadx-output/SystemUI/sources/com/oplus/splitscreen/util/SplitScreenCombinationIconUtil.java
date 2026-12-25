package com.oplus.splitscreen.util;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.PersistableBundle;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.splitscreen.OplusSplitScreenManager;
import com.oplus.splitscreen.util.StackDividerStatisticUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class SplitScreenCombinationIconUtil {
    public final Context mContext;

    public SplitScreenCombinationIconUtil(Context context) {
        this.mContext = context;
    }

    public static String getPackageName(Context context, ActivityManager.RunningTaskInfo runningTaskInfo) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            LogUtil.debugW(" getPackageName; Some parameters are null, return!");
            return null;
        }
        String packageName = runningTaskInfo.topActivityInfo.packageName;
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
        if ((launchIntentForPackage == null && FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS.equals(runningTaskInfo.baseActivity.getPackageName())) || "com.android.permissioncontroller".equals(packageName)) {
            packageName = runningTaskInfo.baseActivity.getPackageName();
        }
        return OplusSplitScreenManager.getInstance().getSplitScreenState(launchIntentForPackage) != 1001 ? runningTaskInfo.baseActivity.getPackageName() : packageName;
    }

    public final boolean addSplitScreenCombination(int i, int i2, String str, String str2) throws IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmap;
        Drawable drawableLoadIcon;
        Drawable drawableLoadIcon2;
        String applicationName = getApplicationName(i, str);
        String applicationName2 = getApplicationName(i2, str2);
        try {
            Class<?> cls = Class.forName("com.oplus.util.PairTaskIconBuilder");
            Object objNewInstance = cls.getConstructor(Context.class).newInstance(this.mContext);
            Method method = cls.getMethod("makeIcon", Drawable.class, String.class, Drawable.class, String.class);
            try {
                PackageManager packageManager = this.mContext.getPackageManager();
                drawableLoadIcon = packageManager.getApplicationInfo(str, 0).loadIcon(packageManager);
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                drawableLoadIcon = null;
            }
            try {
                PackageManager packageManager2 = this.mContext.getPackageManager();
                drawableLoadIcon2 = packageManager2.getApplicationInfo(str2, 0).loadIcon(packageManager2);
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
                drawableLoadIcon2 = null;
            }
            bitmap = (Bitmap) method.invoke(objNewInstance, drawableLoadIcon, str, drawableLoadIcon2, str2);
        } catch (Exception e3) {
            LogUtil.debugE("SplitScreenCombinationIconUtil", "An exception occurred at make split screen combination icon.");
            e3.printStackTrace();
            bitmap = null;
        }
        Intent launchIntentForPackage = this.mContext.getPackageManager().getLaunchIntentForPackage(str);
        Intent launchIntentForPackage2 = this.mContext.getPackageManager().getLaunchIntentForPackage(str2);
        if (applicationName == null || applicationName2 == null || bitmap == null || launchIntentForPackage == null || launchIntentForPackage2 == null) {
            LogUtil.debugW(" addSplitScreenCombination; Some parameters are null, return!");
            return false;
        }
        String strM = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(applicationName, "|", applicationName2);
        String strM2 = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str, "|", str2);
        Icon iconCreateWithBitmap = Icon.createWithBitmap(bitmap);
        ShortcutInfo.Builder builder = new ShortcutInfo.Builder(this.mContext, strM2);
        builder.setIcon(iconCreateWithBitmap);
        builder.setShortLabel(strM);
        builder.setIntents(new Intent[]{launchIntentForPackage, launchIntentForPackage2});
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putBoolean("SKIP_CONFIRM", true);
        persistableBundle.putBoolean("isSplitScreenCombination", true);
        persistableBundle.putString("pkgName1", str);
        persistableBundle.putString("pkgName2", str2);
        persistableBundle.putInt("userId1", i);
        persistableBundle.putInt("userId2", i2);
        builder.setExtras(persistableBundle);
        return ((ShortcutManager) this.mContext.getSystemService("shortcut")).requestPinShortcut(builder.build(), null);
    }

    public final String getApplicationName(int i, String str) {
        try {
            OplusMultiAppManager oplusMultiAppManager = OplusMultiAppManager.getInstance();
            return (oplusMultiAppManager == null || !oplusMultiAppManager.isMultiAppUserId(i)) ? this.mContext.getPackageManager().getApplicationLabel(this.mContext.getPackageManager().getApplicationInfo(str, 0)).toString() : oplusMultiAppManager.getMultiAppAlias(str, i);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void addSplitScreenCombination(ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2, int i) {
        if (i == 1) {
            runningTaskInfo2 = runningTaskInfo;
            runningTaskInfo = runningTaskInfo2;
        }
        try {
            String packageName = getPackageName(this.mContext, runningTaskInfo);
            String packageName2 = getPackageName(this.mContext, runningTaskInfo2);
            StackDividerStatisticUtils.SplitScreenMenuOperationInfo splitScreenMenuOperationInfo = StackDividerStatisticUtils.getSplitScreenMenuOperationInfo();
            splitScreenMenuOperationInfo.mSaveSplitCombination = 1;
            splitScreenMenuOperationInfo.mPrimaryPkg = packageName;
            splitScreenMenuOperationInfo.mSecondaryPkg = packageName2;
            int i2 = runningTaskInfo.userId;
            int i3 = runningTaskInfo2.userId;
            if (packageName != null && packageName.equals(packageName2) && i2 == i3) {
                LogUtil.debugW(" can't add same app as split pair");
            } else {
                addSplitScreenCombination(i2, i3, packageName, packageName2);
            }
        } catch (Exception e) {
            LogUtil.debugE("SplitScreenCombinationIconUtil", " addSplitScreenCombination exception!");
            e.printStackTrace();
        }
    }
}
