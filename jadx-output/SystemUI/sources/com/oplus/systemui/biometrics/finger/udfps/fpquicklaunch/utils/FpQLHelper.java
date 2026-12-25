package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Process;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.OseeSdk;
import com.oplus.base.ocrscanner.oseesdk.utils.Constants;
import com.oplus.content.OplusIntent;
import com.oplus.icon.OplusUxIconManager;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.FpQLMoldelWriter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLAdapterItem;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.util.ShortcutsUtils;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.keyguard.fpquicklaunch.setting.quickfunction.QuickFunctionManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FpQLHelper";
    private static volatile FpQLHelper sInstance;
    private volatile List<ItemInfo> appBlackList;
    private ArrayList<ItemInfo> mChangedPreviewAppList;
    private Context mContext;
    public int mDensity;
    private final LauncherApps mLauncherApps;
    private final PackageManager mPm;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final FpQLHelper getInstance(Context context) {
            if (FpQLHelper.sInstance == null) {
                synchronized (Reflection.getOrCreateKotlinClass(FpQLHelper.class)) {
                    if (FpQLHelper.sInstance == null) {
                        FpQLHelper.sInstance = new FpQLHelper(context.getApplicationContext());
                    }
                }
            }
            FpQLHelper fpQLHelper = FpQLHelper.sInstance;
            fpQLHelper.getClass();
            return fpQLHelper;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FpQLHelper(android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper.<init>(android.content.Context):void");
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private final Drawable getDefaultDrawable() {
        return getUxIconDrawable(this.mContext.getPackageName(), R.drawable.kgd_ql_app_default_icon, false);
    }

    public final List<Integer> findItemIndexFromList(List<? extends ItemInfo> list, List<FpQLAdapterItem> list2) {
        List<FpQLAdapterItem> list3;
        List<? extends ItemInfo> list4 = list;
        if (list4 == null || list4.isEmpty() || (list3 = list2) == null || list3.isEmpty()) {
            return null;
        }
        List<? extends ItemInfo> list5 = list;
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (Object obj : list5) {
            linkedHashMap.put(((ItemInfo) obj).getItemKey(), obj);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<FpQLAdapterItem> it = list2.iterator();
        int i = 0;
        while (it.hasNext()) {
            ItemInfo itemInfo = it.next().getItemInfo();
            if (linkedHashMap.get(itemInfo != null ? itemInfo.getItemKey() : null) != null) {
                arrayList.add(Integer.valueOf(i));
            }
            i++;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "FpQLHelper-->".concat("findItemIndexFromList itemInfoList " + list + ",indexList:" + arrayList));
        }
        return arrayList;
    }

    public final Drawable geItemInfoIcon(ItemInfo itemInfo) {
        Drawable icon = null;
        if (itemInfo.getPackageName() == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FpQLHelper-->loadDrawable pkg is null ");
            }
            return null;
        }
        try {
            UserHandle userHandle = new UserHandle(itemInfo.getUserId());
            LauncherApps launcherApps = this.mLauncherApps;
            List<LauncherActivityInfo> activityList = launcherApps != null ? launcherApps.getActivityList(itemInfo.getPackageName(), userHandle) : null;
            if (activityList != null && activityList.size() > 0) {
                for (LauncherActivityInfo launcherActivityInfo : activityList) {
                    if (TextUtils.equals(launcherActivityInfo.getComponentName().getClassName(), itemInfo.getClassName())) {
                        icon = launcherActivityInfo.getIcon(this.mDensity);
                    }
                }
                if (icon == null) {
                    return getAppIcon(itemInfo.getPackageName());
                }
            }
            return icon;
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("getItemInfoByPkg, Exception = ", TAG, e);
            return icon;
        }
    }

    public final List<LauncherActivityInfo> getActivityList(String str, UserHandle userHandle) {
        try {
            LauncherApps launcherApps = this.mLauncherApps;
            if (launcherApps != null) {
                return launcherApps.getActivityList(str, userHandle);
            }
            return null;
        } catch (Exception e) {
            Log.e(TAG, "getActivityList: " + e.getMessage());
            return null;
        }
    }

    public final Drawable getAppIcon(String str) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        if (Intrinsics.areEqual(str, "com.coloros.ocrscanner") && isOSeeBaseSupportButFullUninstalled()) {
            str = Constants.OSEE_BASE_PACKAGE_NAME;
        }
        if (str != null) {
            try {
                applicationInfo = this.mPm.getApplicationInfo(str, 4194432);
            } catch (PackageManager.NameNotFoundException e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("getAppIcon error : ", e.getMessage(), "FpQLHelper-->", "SystemUi--Keyguard");
                }
            }
        } else {
            applicationInfo = null;
        }
        if (applicationInfo != null) {
            return this.mPm.getApplicationIcon(applicationInfo);
        }
        return null;
    }

    public final String getAppLabel(String str) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        if (str != null) {
            try {
                applicationInfo = this.mPm.getApplicationInfo(str, 4194432);
            } catch (PackageManager.NameNotFoundException e) {
                if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid("Keyguard")) {
                    return "";
                }
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("getAppLabel error : ", e.getMessage(), "FpQLHelper-->", "SystemUi--Keyguard");
                return "";
            }
        } else {
            applicationInfo = null;
        }
        if (applicationInfo != null) {
            return this.mPm.getApplicationLabel(applicationInfo).toString();
        }
        return null;
    }

    public final ArrayList<ItemInfo> getChangedPreviewAppList() {
        return this.mChangedPreviewAppList;
    }

    public final String getCurrentUsingAppInfos() {
        List listSplit$default;
        ArrayList<ItemInfo> allItemFromProvider = new FpQLMoldelWriter(this.mContext).getAllItemFromProvider();
        StringBuilder sb = new StringBuilder("");
        int size = allItemFromProvider.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            ItemInfo itemInfo = allItemFromProvider.get(i2);
            i2++;
            int i3 = i + 1;
            String str = null;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            ItemInfo itemInfo2 = itemInfo;
            sb.append(itemInfo2.getPreviewPosition() + "/");
            String packageName = itemInfo2.getPackageName();
            sb.append((packageName != null ? SeparateQSStatisicUtil.getPackageNameHash(packageName) : null) + "/");
            String className = itemInfo2.getClassName();
            if (className != null && (listSplit$default = StringsKt__StringsKt.split$default(className, new String[]{"."}, 0, 6)) != null) {
                str = (String) CollectionsKt___CollectionsKt.lastOrNull(listSplit$default);
            }
            sb.append(str + "/");
            sb.append(itemInfo2.getShortcutId());
            if (i < allItemFromProvider.size() - 1) {
                sb.append("|");
            }
            i = i3;
        }
        return sb.toString();
    }

    public final Drawable getIconByItemInfo(ItemInfo itemInfo) {
        Drawable drawableGeItemInfoIcon;
        String className;
        int viewType = itemInfo.getViewType();
        if (viewType == 1) {
            drawableGeItemInfoIcon = geItemInfoIcon(itemInfo);
        } else if (viewType != 2) {
            drawableGeItemInfoIcon = (viewType == 3 || viewType == 4) ? QuickFunctionManager.INSTANCE.getQuickFunctionIcon(this.mContext, itemInfo.getClassName()) : this.mContext.getDrawable(R.drawable.fp_ql_setting_empty);
        } else {
            String packageName = itemInfo.getPackageName();
            ComponentName componentName = null;
            if (packageName != null && (className = itemInfo.getClassName()) != null) {
                componentName = new ComponentName(packageName, className);
            }
            drawableGeItemInfoIcon = getShortcutIcon(componentName, itemInfo.getShortcutId());
        }
        return drawableGeItemInfoIcon == null ? this.mContext.getDrawable(R.drawable.fp_ql_setting_empty) : drawableGeItemInfoIcon;
    }

    public final Intent getIntentByPkgName(String str, String str2) {
        Intent intent = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            for (ResolveInfo resolveInfo : this.mPm.queryIntentActivities(new Intent("android.intent.action.MAIN", (Uri) null).addCategory("android.intent.category.LAUNCHER").setPackage(str), 786432)) {
                if (TextUtils.equals(str2, resolveInfo.activityInfo.name)) {
                    str.getClass();
                    Intent intentMakeMainActivity = Intent.makeMainActivity(new ComponentName(str, resolveInfo.activityInfo.name));
                    intentMakeMainActivity.addFlags(270532608);
                    OplusIntent.setOplusFlags(intentMakeMainActivity, 2048);
                    return intentMakeMainActivity;
                }
                if (intent == null && !TextUtils.isEmpty(resolveInfo.activityInfo.name)) {
                    str.getClass();
                    Intent intentMakeMainActivity2 = Intent.makeMainActivity(new ComponentName(str, resolveInfo.activityInfo.name));
                    intentMakeMainActivity2.addFlags(270532608);
                    OplusIntent.setOplusFlags(intentMakeMainActivity2, 2048);
                    intent = intentMakeMainActivity2;
                }
            }
            return intent;
        } catch (Exception e) {
            Log.d(TAG, "getIntent: " + e);
            return intent;
        }
    }

    public final Intent getIntentByQuickLaunchItem(int i, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return i == 3 ? QuickFunctionManager.INSTANCE.getQuickFunctionIntent(this.mContext, str2) : getIntentByPkgName(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo getItemInfoByPkg(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto L19
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r5 == 0) goto L18
            java.lang.String r5 = "Keyguard"
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r5)
            if (r5 == 0) goto L18
            java.lang.String r5 = "SystemUi--Keyguard"
            java.lang.String r6 = "FpQLHelper-->loadDrawable pkg is null "
            android.util.Log.d(r5, r6)
        L18:
            return r0
        L19:
            android.content.pm.LauncherApps r1 = r5.mLauncherApps     // Catch: java.lang.Exception -> L26
            if (r1 == 0) goto L29
            android.os.UserHandle r2 = android.os.Process.myUserHandle()     // Catch: java.lang.Exception -> L26
            java.util.List r1 = r1.getActivityList(r6, r2)     // Catch: java.lang.Exception -> L26
            goto L2a
        L26:
            r1 = move-exception
            r3 = r0
            goto L7c
        L29:
            r1 = r0
        L2a:
            r2 = 0
            if (r1 == 0) goto L3a
            int r3 = r1.size()     // Catch: java.lang.Exception -> L26
            if (r3 <= 0) goto L3a
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Exception -> L26
            android.content.pm.LauncherActivityInfo r1 = (android.content.pm.LauncherActivityInfo) r1     // Catch: java.lang.Exception -> L26
            goto L3b
        L3a:
            r1 = r0
        L3b:
            if (r1 == 0) goto L7a
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo r3 = new com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo     // Catch: java.lang.Exception -> L26
            r4 = 1
            r3.<init>(r4, r2)     // Catch: java.lang.Exception -> L26
            r3.setPackageName(r6)     // Catch: java.lang.Exception -> L78
            android.content.ComponentName r2 = r1.getComponentName()     // Catch: java.lang.Exception -> L78
            r3.setComponentName(r2)     // Catch: java.lang.Exception -> L78
            android.content.ComponentName r2 = r1.getComponentName()     // Catch: java.lang.Exception -> L78
            java.lang.String r2 = r2.getClassName()     // Catch: java.lang.Exception -> L78
            r3.setClassName(r2)     // Catch: java.lang.Exception -> L78
            android.os.UserHandle r2 = android.os.Process.myUserHandle()     // Catch: java.lang.Exception -> L78
            int r2 = r2.getIdentifier()     // Catch: java.lang.Exception -> L78
            r3.setUserId(r2)     // Catch: java.lang.Exception -> L78
            int r2 = r5.mDensity     // Catch: java.lang.Exception -> L78
            android.graphics.drawable.Drawable r2 = r1.getIcon(r2)     // Catch: java.lang.Exception -> L78
            r3.setAppIcon(r2)     // Catch: java.lang.Exception -> L78
            java.lang.CharSequence r1 = r1.getLabel()     // Catch: java.lang.Exception -> L78
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L78
            r3.setTitle(r1)     // Catch: java.lang.Exception -> L78
            goto L83
        L78:
            r1 = move-exception
            goto L7c
        L7a:
            r3 = r0
            goto L83
        L7c:
            java.lang.String r2 = "FpQLHelper"
            java.lang.String r4 = "getItemInfoByPkg, Exception = "
            com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m(r4, r2, r1)
        L83:
            if (r3 != 0) goto L99
            java.lang.String r1 = "com.snapchat.android"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L98
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickapp.SnapchatApp r6 = new com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickapp.SnapchatApp
            android.content.Context r5 = r5.mContext
            r6.<init>(r5)
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo r0 = r6.asItemInfo()
        L98:
            r3 = r0
        L99:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper.getItemInfoByPkg(java.lang.String):com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo");
    }

    public final String getItemInfoLabel(ItemInfo itemInfo) {
        if (itemInfo.getPackageName() == null) {
            if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid("Keyguard")) {
                return "";
            }
            Log.d("SystemUi--Keyguard", "FpQLHelper-->getItemInfoLabel pkg is null ");
            return "";
        }
        String string = null;
        try {
            if (OplusMultiAppManager.getInstance().isMultiAppUserId(itemInfo.getUserId())) {
                return OplusMultiAppManager.getInstance().getMultiAppAlias(itemInfo.getPackageName(), itemInfo.getUserId());
            }
            UserHandle userHandle = new UserHandle(itemInfo.getUserId());
            LauncherApps launcherApps = this.mLauncherApps;
            List<LauncherActivityInfo> activityList = launcherApps != null ? launcherApps.getActivityList(itemInfo.getPackageName(), userHandle) : null;
            if (activityList != null && activityList.size() > 0) {
                for (LauncherActivityInfo launcherActivityInfo : activityList) {
                    if (TextUtils.equals(launcherActivityInfo.getComponentName().getClassName(), itemInfo.getClassName())) {
                        string = launcherActivityInfo.getLabel().toString();
                    }
                }
                if (TextUtils.isEmpty(string)) {
                    return getAppLabel(itemInfo.getPackageName());
                }
            }
            return string;
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("getItemInfoByPkg, Exception = ", TAG, e);
            return null;
        }
    }

    public final String getLabelByItemInfo(ItemInfo itemInfo) {
        int viewType = itemInfo.getViewType();
        String quickFunctionLabel = viewType != 2 ? (viewType == 3 || viewType == 4) ? QuickFunctionManager.INSTANCE.getQuickFunctionLabel(this.mContext, itemInfo.getClassName()) : getItemInfoLabel(itemInfo) : getShortcutTitle(itemInfo);
        return quickFunctionLabel == null ? "" : quickFunctionLabel;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final int getMDensity() {
        return this.mDensity;
    }

    public final LauncherApps getMLauncherApps() {
        return this.mLauncherApps;
    }

    public final PackageManager getMPm() {
        return this.mPm;
    }

    public final Drawable getShortcutIcon(ComponentName componentName, String str) {
        LauncherApps launcherApps;
        Drawable shortcutIconDrawable;
        Drawable uxIconDrawable = null;
        if (componentName == null || TextUtils.isEmpty(componentName.getPackageName()) || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            str.getClass();
            arrayList.add(str);
            List listQuery = ShortcutsUtils.query(this.mLauncherApps, componentName.getPackageName(), componentName, arrayList, UserHandle.of(KeyguardUpdateMonitor.getCurrentUser()));
            if (listQuery != null && listQuery.size() > 0 && (launcherApps = this.mLauncherApps) != null && (shortcutIconDrawable = launcherApps.getShortcutIconDrawable((ShortcutInfo) listQuery.get(0), this.mDensity)) != null) {
                uxIconDrawable = getUxIconDrawable(shortcutIconDrawable, componentName.getPackageName(), false);
            }
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("getIconFromShortcut Exception :", TAG, e);
        }
        return uxIconDrawable == null ? getDefaultDrawable() : uxIconDrawable;
    }

    public final String getShortcutTitle(ItemInfo itemInfo) {
        String className;
        String packageName = itemInfo.getPackageName();
        String strValueOf = null;
        ComponentName componentName = (packageName == null || (className = itemInfo.getClassName()) == null) ? null : new ComponentName(packageName, className);
        String shortcutId = itemInfo.getShortcutId();
        if (componentName == null || TextUtils.isEmpty(componentName.getPackageName()) || TextUtils.isEmpty(shortcutId)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            shortcutId.getClass();
            arrayList.add(shortcutId);
            List listQuery = ShortcutsUtils.query(this.mLauncherApps, componentName.getPackageName(), componentName, arrayList, Process.myUserHandle());
            if (listQuery != null && listQuery.size() > 0) {
                strValueOf = String.valueOf(((ShortcutInfo) listQuery.get(0)).getLabel());
            }
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("getShortcutTitle Exception :", TAG, e);
        }
        return strValueOf == null ? getItemInfoLabel(itemInfo) : strValueOf;
    }

    public final Drawable getUxIconDrawable(String str, int i, boolean z) {
        Drawable drawable;
        if (TextUtils.isEmpty(str) || (drawable = this.mContext.getDrawable(i)) == null) {
            return null;
        }
        str.getClass();
        return getUxIconDrawable(drawable, str, z);
    }

    public final boolean gotoMarketInstallApp(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str));
            intent.addFlags(268435456);
            this.mContext.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            Log.e(TAG, "getItemInfoByPkg, Exception = " + e);
            return false;
        }
    }

    public final boolean isAppDisableForBlacklist(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        loadAppBlackList();
        List<ItemInfo> list = this.appBlackList;
        if (list != null) {
            for (ItemInfo itemInfo : list) {
                if (Intrinsics.areEqual(itemInfo.getPackageName(), str) && (TextUtils.isEmpty(itemInfo.getClassName()) || Intrinsics.areEqual(itemInfo.getClassName(), str2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isAppInstalled(String str, boolean z, int i) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (z) {
            return OplusMultiAppManager.getInstance().getMultiAppList(0, i).contains(str);
        }
        try {
            PackageManager packageManager = this.mPm;
            str.getClass();
            return packageManager.getPackageInfoAsUser(str, 0, OsBinderCacheUtils.getCurrentUserId()) != null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(TAG, "isAppInstalled", e);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isAppUnavailable(java.lang.String r9, java.lang.String r10, boolean r11, int r12) {
        /*
            r8 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 == 0) goto L8
            goto Le5
        L8:
            boolean r0 = r8.isAppDisableForBlacklist(r9, r10)
            java.lang.String r1 = ", className="
            r2 = 1
            java.lang.String r3 = "FpQLHelper-->"
            java.lang.String r4 = "SystemUi--Keyguard"
            java.lang.String r5 = "Keyguard"
            if (r0 == 0) goto L2d
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r8 == 0) goto Le4
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r5)
            if (r8 == 0) goto Le4
            java.lang.String r8 = "app disable for blacklist, pkg="
            java.lang.String r8 = com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(r8, r9, r1, r10, r3)
            android.util.Log.d(r4, r8)
            return r2
        L2d:
            java.lang.String r0 = "com.coloros.ocrscanner"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r6 == 0) goto L70
            com.oplusos.systemui.common.feature.FeatureOption r6 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r6.getClass()
            boolean r6 = com.oplusos.systemui.common.feature.FeatureOption.isExpRegion()
            if (r6 == 0) goto L4a
            android.content.Context r6 = r8.mContext
            int r6 = com.oplus.base.ocrscanner.oseesdk.OseeSdk.isScannerSupport(r6)
            r7 = 1001(0x3e9, float:1.403E-42)
            if (r6 <= r7) goto L5a
        L4a:
            boolean r6 = com.oplusos.systemui.common.feature.FeatureOption.isExpRegion()
            if (r6 != 0) goto L70
            android.content.Context r6 = r8.mContext
            int r6 = com.oplus.base.ocrscanner.oseesdk.OseeSdk.isScannerSupport(r6)
            r7 = 1000(0x3e8, float:1.401E-42)
            if (r6 > r7) goto L70
        L5a:
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r8 == 0) goto Le4
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r5)
            if (r8 == 0) goto Le4
            java.lang.String r8 = "app ocrscanner is not Support, pkg="
            java.lang.String r8 = com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(r8, r9, r1, r10, r3)
            android.util.Log.d(r4, r8)
            return r2
        L70:
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            java.lang.String r7 = ", isCloned="
            if (r6 != 0) goto L94
            boolean r6 = r8.isAppInstalled(r9, r11, r12)
            if (r6 != 0) goto L94
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r8 == 0) goto Le4
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r5)
            if (r8 == 0) goto Le4
            java.lang.String r8 = "app uninstall, pkg="
            java.lang.String r8 = com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0.m(r8, r9, r7, r11, r3)
            android.util.Log.d(r4, r8)
            return r2
        L94:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 != 0) goto Lbe
            android.content.Context r0 = r8.mContext
            boolean r0 = r8.isComponentDisabled(r0, r9, r10)
            if (r0 == 0) goto Lbe
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r8 == 0) goto Le4
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r5)
            if (r8 == 0) goto Le4
            java.lang.String r8 = "app is , pkg="
            java.lang.String r11 = "  is disable"
            java.lang.String r8 = androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0.m(r8, r9, r1, r10, r11)
            java.lang.String r8 = r3.concat(r8)
            android.util.Log.d(r4, r8)
            return r2
        Lbe:
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper$Companion r10 = com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper.Companion
            android.content.Context r8 = r8.mContext
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper r8 = r10.getInstance(r8)
            r9.getClass()
            boolean r8 = r8.isHidden(r9, r11, r12)
            if (r8 == 0) goto Le5
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r8 == 0) goto Le4
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r5)
            if (r8 == 0) goto Le4
            java.lang.String r8 = "app is hidden, pkg="
            java.lang.String r8 = com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0.m(r8, r9, r7, r11, r3)
            android.util.Log.d(r4, r8)
        Le4:
            return r2
        Le5:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper.isAppUnavailable(java.lang.String, java.lang.String, boolean, int):boolean");
    }

    public final boolean isComponentDisabled(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                PackageManager packageManager = context.getApplicationContext().getPackageManager();
                str.getClass();
                str2.getClass();
                int componentEnabledSetting = packageManager.getComponentEnabledSetting(new ComponentName(str, str2));
                if (componentEnabledSetting == 2 || componentEnabledSetting == 3 || componentEnabledSetting == 4) {
                    return true;
                }
            } catch (Exception e) {
                Log.e(TAG, "isAppDisabled", e);
            }
        }
        return false;
    }

    public final boolean isOSeeBaseSupportButFullUninstalled() {
        return OseeSdk.isScannerSupport(this.mContext) == 1002;
    }

    public final boolean isQuickFunctionIntentAvailable(ItemInfo itemInfo) {
        Intent intentByQuickLaunchItem;
        PackageManager packageManager;
        if (itemInfo.getViewType() != 3 || (intentByQuickLaunchItem = Companion.getInstance(this.mContext).getIntentByQuickLaunchItem(itemInfo.getViewType(), itemInfo.getPackageName(), itemInfo.getClassName())) == null) {
            return false;
        }
        if (Intrinsics.areEqual(itemInfo.getPackageName(), "com.coloros.ocrscanner") && OseeSdk.isScannerSupport(this.mContext) > 1000) {
            return true;
        }
        Context context = this.mContext;
        List<ResolveInfo> listQueryIntentActivities = (context == null || (packageManager = context.getPackageManager()) == null) ? null : packageManager.queryIntentActivities(intentByQuickLaunchItem, 0);
        return (listQueryIntentActivities != null ? listQueryIntentActivities.size() : 0) > 0;
    }

    public final boolean isShortcutUnavailable(ComponentName componentName, String str) {
        if (componentName != null && !TextUtils.isEmpty(componentName.getPackageName()) && !TextUtils.isEmpty(str)) {
            try {
                ArrayList arrayList = new ArrayList();
                str.getClass();
                arrayList.add(str);
                List listQuery = ShortcutsUtils.query(this.mLauncherApps, componentName.getPackageName(), componentName, arrayList, UserHandle.of(KeyguardUpdateMonitor.getCurrentUser()));
                if (listQuery != null) {
                    if (listQuery.size() > 0) {
                        return false;
                    }
                }
            } catch (Exception e) {
                PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("getIconFromShortcut Exception :", TAG, e);
            }
        }
        return true;
    }

    public final void loadAppBlackList() {
        if (this.appBlackList == null) {
            synchronized (RomUpdateUtils.INSTANCE.getLock()) {
                if (this.appBlackList == null) {
                    RomUpdateUtils.loadLocalXml(this.mContext);
                }
            }
        }
    }

    public final Drawable loadAppInfoDrawable(ItemInfo itemInfo) {
        LauncherActivityInfo launcherActivityInfo;
        if (itemInfo == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FpQLHelper-->loadDrawable itemInfo is null ");
            }
            return null;
        }
        String packageName = itemInfo.getPackageName();
        String className = itemInfo.getClassName();
        if (TextUtils.isEmpty(packageName)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FpQLHelper-->loadDrawable packageName is null ");
            }
            return null;
        }
        if (TextUtils.isEmpty(className)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FpQLHelper-->loadDrawable className is null ");
            }
            return null;
        }
        try {
            LauncherApps launcherApps = this.mLauncherApps;
            List<LauncherActivityInfo> activityList = launcherApps != null ? launcherApps.getActivityList(packageName, Process.myUserHandle()) : null;
            if (activityList != null && activityList.size() == 1) {
                launcherActivityInfo = activityList.get(0);
            } else {
                if (TextUtils.isEmpty(className)) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "FpQLHelper-->loadDrawable className is null ");
                    }
                    return null;
                }
                packageName.getClass();
                className.getClass();
                ComponentName componentName = new ComponentName(packageName, className);
                if (activityList != null) {
                    for (LauncherActivityInfo launcherActivityInfo2 : activityList) {
                        if (componentName.equals(launcherActivityInfo2.getComponentName())) {
                            launcherActivityInfo = launcherActivityInfo2;
                            break;
                        }
                    }
                    launcherActivityInfo = null;
                } else {
                    launcherActivityInfo = null;
                }
            }
            Drawable icon = launcherActivityInfo != null ? launcherActivityInfo.getIcon(this.mDensity) : null;
            if (icon != null) {
                return icon;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d(LogUtil.TAG + "Keyguard", TAG + LogUtil.SEPARATOR + "loadDrawable validActivityInfo is null, get from packageName");
            }
            return getAppIcon(itemInfo.getPackageName());
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("loadDrawable, Exception = ", TAG, e);
            return null;
        }
    }

    public final Drawable loadAppInfoDrawableByPkg(String str) {
        if (str == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FpQLHelper-->loadDrawable pkg is null ");
            }
            return null;
        }
        try {
            LauncherApps launcherApps = this.mLauncherApps;
            List<LauncherActivityInfo> activityList = launcherApps != null ? launcherApps.getActivityList(str, Process.myUserHandle()) : null;
            LauncherActivityInfo launcherActivityInfo = (activityList == null || activityList.size() <= 0) ? null : activityList.get(0);
            if (launcherActivityInfo != null) {
                return launcherActivityInfo.getIcon(this.mDensity);
            }
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("loadDrawable, Exception = ", TAG, e);
        }
        return null;
    }

    public final List<ShortcutInfo> queryForShortcutSettings(String str) {
        return ShortcutsUtils.query(this.mLauncherApps, str, null, null, Process.myUserHandle());
    }

    public final void setChangedPreviewAppList(ArrayList<ItemInfo> arrayList) {
        this.mChangedPreviewAppList = arrayList;
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    public final void setMDensity(int i) {
        this.mDensity = i;
    }

    public final Boolean updateAppBlackList(List<ItemInfo> list) {
        Boolean boolValueOf;
        synchronized (RomUpdateUtils.INSTANCE.getLock()) {
            try {
                if (this.appBlackList == null) {
                    this.appBlackList = new ArrayList();
                }
                if (list != null) {
                    List<ItemInfo> list2 = this.appBlackList;
                    list2.getClass();
                    list2.clear();
                    List<ItemInfo> list3 = this.appBlackList;
                    list3.getClass();
                    boolValueOf = Boolean.valueOf(list3.addAll(list));
                } else {
                    boolValueOf = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return boolValueOf;
    }

    public final Drawable getUxIconDrawable(Drawable drawable, String str, boolean z) {
        return OplusUxIconManager.getUxIconDrawable(this.mPm, str, drawable, z);
    }

    public final boolean isAppDisableForBlacklist(ItemInfo itemInfo) {
        if (itemInfo == null) {
            return false;
        }
        return isAppDisableForBlacklist(itemInfo.getPackageName(), itemInfo.getClassName());
    }

    public final int findItemIndexFromList(ItemInfo itemInfo, List<FpQLAdapterItem> list) {
        List<FpQLAdapterItem> list2;
        if (itemInfo != null && (list2 = list) != null && !list2.isEmpty()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FpQLHelper-->".concat("findItemIndexFromList itemInfo " + itemInfo));
            }
            Iterator<FpQLAdapterItem> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                ItemInfo itemInfo2 = it.next().getItemInfo();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "FpQLHelper-->".concat("findItemIndexFromList disItemInfo " + itemInfo2 + " i " + i));
                }
                if (Intrinsics.areEqual(itemInfo2, itemInfo)) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    public final boolean isAppUnavailable(String str, boolean z, int i) {
        return isAppUnavailable(str, null, z, i);
    }
}
