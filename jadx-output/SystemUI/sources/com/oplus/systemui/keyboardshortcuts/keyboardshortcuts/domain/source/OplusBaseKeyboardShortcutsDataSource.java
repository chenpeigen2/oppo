package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source;

import android.app.role.RoleManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageManager;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyboardShortcutGroup;
import android.view.KeyboardShortcutInfo;
import com.android.systemui.R;
import com.oplus.systemui.navigationbar.utils.OplusNavBarUtils;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.BrandUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import src.com.oplus.systemui.keyboardshortcuts.dialog.source.OplusKeyboardShortcutsDataSource;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusBaseKeyboardShortcutsDataSource implements OplusKeyboardShortcutsDataSource {
    public static final Companion Companion = new Companion();
    private static final String LANGUAGE_ZH = "zh";
    public final boolean isNotChineseWithAIFeaturesSupported;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OplusBaseKeyboardShortcutsDataSource() {
        /*
            r2 = this;
            r2.<init>()
            android.content.res.Resources r0 = android.content.res.Resources.getSystem()
            android.content.res.Configuration r0 = r0.getConfiguration()
            java.util.Locale r0 = r0.locale
            java.lang.String r0 = r0.getLanguage()
            java.lang.String r1 = "zh"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L2d
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isSupportKeyboardAIFunction()
            if (r0 == 0) goto L2d
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isSupportBreenoMemos()
            if (r0 == 0) goto L2d
            r0 = 1
            goto L2e
        L2d:
            r0 = 0
        L2e:
            r2.isNotChineseWithAIFeaturesSupported = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusBaseKeyboardShortcutsDataSource.<init>():void");
    }

    public void addBreenoShortcuts(Context context, int i, IPackageManager iPackageManager, List<KeyboardShortcutInfo> list) {
        int i2;
        CharSequence applicationLabel;
        ApplicationInfo applicationInfo = getApplicationInfo(iPackageManager, "com.heytap.speechassist", i);
        if (applicationInfo == null || (i2 = applicationInfo.icon) == 0) {
            return;
        }
        Icon iconCreateWithResource = Icon.createWithResource("com.heytap.speechassist", i2);
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null || (applicationLabel = packageManager.getApplicationLabel(applicationInfo)) == null) {
            applicationLabel = "";
        }
        list.add(new KeyboardShortcutInfo(applicationLabel, iconCreateWithResource, 0, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS));
        OplusNavBarUtils.getPackageIconBlock("com.heytap.speechassist");
    }

    public void addBrowserShortcuts(Context context, int i, List<KeyboardShortcutInfo> list) {
        Intent roleLaunchIntent = getRoleLaunchIntent(context);
        Icon iconForIntentCategory = roleLaunchIntent != null ? getIconForIntentCategory(roleLaunchIntent, context, i) : null;
        if (iconForIntentCategory != null) {
            list.add(new KeyboardShortcutInfo(context.getString(R.string.keyboard_shortcut_group_applications_browser), iconForIntentCategory, 30, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS));
            OplusNavBarUtils.getPackageIconBlock(iconForIntentCategory.getResPackage());
        }
    }

    public void addCalculatorShortcuts(Context context, int i, IPackageManager iPackageManager, List<KeyboardShortcutInfo> list) {
        int i2;
        CharSequence applicationLabel;
        ApplicationInfo applicationInfo = getApplicationInfo(iPackageManager, OplusKeyboardShortcutsDataSourceConstants.CALCULATOR_PACKAGE_NAME, i);
        if (applicationInfo == null || (i2 = applicationInfo.icon) == 0) {
            return;
        }
        Icon iconCreateWithResource = Icon.createWithResource(OplusKeyboardShortcutsDataSourceConstants.CALCULATOR_PACKAGE_NAME, i2);
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null || (applicationLabel = packageManager.getApplicationLabel(applicationInfo)) == null) {
            applicationLabel = "";
        }
        list.add(new KeyboardShortcutInfo(applicationLabel, iconCreateWithResource, 31, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS));
        OplusNavBarUtils.getPackageIconBlock(OplusKeyboardShortcutsDataSourceConstants.CALCULATOR_PACKAGE_NAME);
    }

    public void addEmailShortcuts(Context context, int i, List<KeyboardShortcutInfo> list) {
        Icon iconForIntentCategory = getIconForIntentCategory(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.APP_EMAIL"), context, i);
        if (iconForIntentCategory != null) {
            list.add(new KeyboardShortcutInfo(context.getString(R.string.keyboard_shortcut_group_applications_email), iconForIntentCategory, 33, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS));
            OplusNavBarUtils.getPackageIconBlock(iconForIntentCategory.getResPackage());
        }
    }

    public void addFileManagerShortcuts(Context context, int i, IPackageManager iPackageManager, List<KeyboardShortcutInfo> list) {
        int i2;
        CharSequence applicationLabel;
        ApplicationInfo applicationInfo = getApplicationInfo(iPackageManager, OplusKeyboardShortcutsDataSourceConstants.FILE_MANAGER_PACKAGE_NAME, i);
        if (applicationInfo == null || (i2 = applicationInfo.icon) == 0) {
            return;
        }
        Icon iconCreateWithResource = Icon.createWithResource(OplusKeyboardShortcutsDataSourceConstants.FILE_MANAGER_PACKAGE_NAME, i2);
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null || (applicationLabel = packageManager.getApplicationLabel(applicationInfo)) == null) {
            applicationLabel = "";
        }
        list.add(new KeyboardShortcutInfo(applicationLabel, iconCreateWithResource, 34, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS));
        OplusNavBarUtils.getPackageIconBlock(OplusKeyboardShortcutsDataSourceConstants.FILE_MANAGER_PACKAGE_NAME);
    }

    public void addGlobalSearchShortcuts(Context context, int i, IPackageManager iPackageManager, List<KeyboardShortcutInfo> list) {
        int i2;
        CharSequence applicationLabel;
        ApplicationInfo applicationInfo = getApplicationInfo(iPackageManager, "com.heytap.quicksearchbox", i);
        if (applicationInfo == null || (i2 = applicationInfo.icon) == 0) {
            return;
        }
        Icon iconCreateWithResource = Icon.createWithResource("com.heytap.quicksearchbox", i2);
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null || (applicationLabel = packageManager.getApplicationLabel(applicationInfo)) == null) {
            applicationLabel = "";
        }
        list.add(new KeyboardShortcutInfo(applicationLabel, iconCreateWithResource, 47, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS));
        OplusNavBarUtils.getPackageIconBlock("com.heytap.quicksearchbox");
    }

    public final void addShortcutItem(KeyboardShortcutGroup keyboardShortcutGroup, String str, int i, int i2) {
        keyboardShortcutGroup.addItem(new KeyboardShortcutInfo(str, i, i2));
    }

    @Override // src.com.oplus.systemui.keyboardshortcuts.dialog.source.OplusKeyboardShortcutsDataSource
    public void buildSpecialCharactersAndModifiers(Context context, SparseArray<Drawable> sparseArray, SparseArray<Drawable> sparseArray2, SparseArray<String> sparseArray3, SparseArray<String> sparseArray4) {
        Drawable drawable = context.getDrawable(R.drawable.oplus_ic_ksh_key_backspace);
        if (drawable != null) {
            sparseArray.put(67, drawable);
        }
        Drawable drawable2 = context.getDrawable(R.drawable.oplus_ic_ksh_key_space);
        if (drawable2 != null) {
            sparseArray.put(62, drawable2);
        }
        Drawable drawable3 = context.getDrawable(R.drawable.oplus_ic_ksh_key_meta);
        if (drawable3 != null) {
            sparseArray2.put(OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS, drawable3);
        }
        Drawable drawable4 = context.getDrawable(R.drawable.oplus_ic_ksh_win_key_left);
        if (drawable4 != null) {
            sparseArray.put(21, drawable4);
        }
        Drawable drawable5 = context.getDrawable(R.drawable.oplus_ic_ksh_win_key_up);
        if (drawable5 != null) {
            sparseArray.put(19, drawable5);
        }
        Drawable drawable6 = context.getDrawable(R.drawable.oplus_ic_ksh_win_key_down);
        if (drawable6 != null) {
            sparseArray.put(20, drawable6);
        }
        Drawable drawable7 = context.getDrawable(R.drawable.oplus_ic_ksh_win_key_plus);
        if (drawable7 != null) {
            sparseArray.put(157, drawable7);
        }
        Drawable drawable8 = context.getDrawable(R.drawable.oplus_icon_ksh_win_key_subtract);
        if (drawable8 != null) {
            sparseArray.put(156, drawable8);
        }
        if (!this.isNotChineseWithAIFeaturesSupported) {
            sparseArray3.put(134217728, context.getString(R.string.keyboard_shortcut_item_double_click));
            sparseArray3.put(Integer.MIN_VALUE, context.getString(R.string.keyboard_shortcut_item_long_press));
            return;
        }
        Drawable drawable9 = context.getDrawable(R.drawable.oplus_ic_ksh_doubletap_key);
        if (drawable9 != null) {
            sparseArray2.put(134217728, drawable9);
        }
        Drawable drawable10 = context.getDrawable(R.drawable.oplus_ic_ksh_longpress_key);
        if (drawable10 != null) {
            sparseArray2.put(Integer.MIN_VALUE, drawable10);
        }
    }

    public final KeyboardShortcutGroup getAIFunctionShortcuts(Context context, IPackageManager iPackageManager) {
        CharSequence applicationLabel;
        Integer numValueOf = Integer.valueOf(R.string.keyboard_shortcut_item_voice_memos);
        ArrayList arrayList = new ArrayList();
        ApplicationInfo applicationInfo = getApplicationInfo(iPackageManager, "com.heytap.speechassist", context.getUserId());
        FeatureOption.INSTANCE.getClass();
        boolean zIsExpRegion = FeatureOption.isExpRegion();
        BrandUtils.INSTANCE.getClass();
        boolean z = BrandUtils.isOneplus;
        if (!zIsExpRegion && applicationInfo != null) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationLabel = packageManager.getApplicationLabel(applicationInfo)) == null) {
                applicationLabel = "";
            }
            arrayList.add(new KeyboardShortcutInfo(applicationLabel, OplusKeyboardShortcutsDataSourceConstants.INSTANCE.getKEY_CODE_AI(), 0));
        }
        Pair pair = (zIsExpRegion && z) ? new Pair(Integer.valueOf(R.string.keyboard_shortcut_item_mind_space_oneplue), numValueOf) : zIsExpRegion ? new Pair(Integer.valueOf(R.string.keyboard_shortcut_item_mind_space_oppo), numValueOf) : new Pair(Integer.valueOf(R.string.keyboard_shortcut_item_mind_space_oppo_domestic), Integer.valueOf(R.string.keyboard_shortcut_item_voice_memos_domestic));
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        String string = context.getString(iIntValue);
        OplusKeyboardShortcutsDataSourceConstants oplusKeyboardShortcutsDataSourceConstants = OplusKeyboardShortcutsDataSourceConstants.INSTANCE;
        arrayList.add(new KeyboardShortcutInfo(string, oplusKeyboardShortcutsDataSourceConstants.getKEY_CODE_AI(), 134217728));
        arrayList.add(new KeyboardShortcutInfo(context.getString(iIntValue2), oplusKeyboardShortcutsDataSourceConstants.getKEY_CODE_AI(), Integer.MIN_VALUE));
        return new KeyboardShortcutGroup(context.getString(R.string.keyboard_shortcut_item_ai_function), arrayList, true);
    }

    public final ApplicationInfo getApplicationInfo(IPackageManager iPackageManager, String str, int i) {
        if (iPackageManager != null) {
            try {
                PackageInfo packageInfo = iPackageManager.getPackageInfo(str, 0L, i);
                if (packageInfo != null) {
                    return packageInfo.applicationInfo;
                }
            } catch (RemoteException e) {
                Log.e(OplusKeyboardShortcutsDataSourceConstants.TAG, "get " + str + " ApplicationInfo error", e);
            }
        }
        return null;
    }

    public final KeyboardShortcutGroup getDefaultApplicationShortcuts(Context context, IPackageManager iPackageManager) {
        int userId = context.getUserId();
        ArrayList arrayList = new ArrayList();
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isSupportKeyboardAIFunction()) {
            addBreenoShortcuts(context, userId, iPackageManager, arrayList);
        }
        addGlobalSearchShortcuts(context, userId, iPackageManager, arrayList);
        addBrowserShortcuts(context, userId, arrayList);
        addEmailShortcuts(context, userId, arrayList);
        addFileManagerShortcuts(context, userId, iPackageManager, arrayList);
        addCalculatorShortcuts(context, userId, iPackageManager, arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new KeyboardShortcutGroup(context.getString(R.string.keyboard_shortcut_group_applications), arrayList, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0063 A[PHI: r1
  0x0063: PHI (r1v7 android.content.pm.PackageInfo) = (r1v6 android.content.pm.PackageInfo), (r1v10 android.content.pm.PackageInfo) binds: [B:17:0x0037, B:26:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Icon getIconForIntentCategory(android.content.Intent r8, android.content.Context r9, int r10) {
        /*
            r7 = this;
            java.lang.String r7 = "PackageManagerService is dead"
            java.lang.String r0 = "OplusKeyboardShortcutsDataSource"
            android.content.pm.PackageManager r1 = r9.getPackageManager()
            r2 = 0
            android.content.pm.ResolveInfo r1 = r1.resolveActivity(r8, r2)
            r2 = 0
            if (r1 != 0) goto L12
            goto L78
        L12:
            android.content.pm.ActivityInfo r1 = r1.activityInfo
            java.lang.String r1 = r1.packageName
            android.content.pm.IPackageManager r3 = android.app.AppGlobals.getPackageManager()
            r4 = 0
            android.content.pm.PackageInfo r1 = r3.getPackageInfo(r1, r4, r10)     // Catch: android.os.RemoteException -> L21
            goto L26
        L21:
            r1 = move-exception
            android.util.Log.e(r0, r7, r1)
            r1 = r2
        L26:
            if (r1 != 0) goto L29
            goto L78
        L29:
            android.content.pm.ApplicationInfo r3 = r1.applicationInfo
            if (r3 == 0) goto L30
            java.lang.String r3 = r3.packageName
            goto L31
        L30:
            r3 = r2
        L31:
            java.lang.String r6 = "android"
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L63
            android.content.pm.PackageManager r9 = r9.getPackageManager()
            r1 = 459264(0x70200, float:6.43566E-40)
            java.util.List r8 = r9.queryIntentActivities(r8, r1)
            java.lang.Object r8 = kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull(r8)
            android.content.pm.ResolveInfo r8 = (android.content.pm.ResolveInfo) r8
            if (r8 != 0) goto L4d
            goto L78
        L4d:
            android.content.pm.ActivityInfo r8 = r8.activityInfo
            java.lang.String r8 = r8.packageName
            android.content.pm.IPackageManager r9 = android.app.AppGlobals.getPackageManager()
            android.content.pm.PackageInfo r7 = r9.getPackageInfo(r8, r4, r10)     // Catch: android.os.RemoteException -> L5b
            r1 = r7
            goto L60
        L5b:
            r8 = move-exception
            android.util.Log.e(r0, r7, r8)
            r1 = r2
        L60:
            if (r1 != 0) goto L63
            goto L78
        L63:
            android.content.pm.ApplicationInfo r7 = r1.applicationInfo
            if (r7 == 0) goto L78
            int r8 = r7.icon
            if (r8 == 0) goto L6c
            goto L6d
        L6c:
            r7 = r2
        L6d:
            if (r7 == 0) goto L78
            java.lang.String r8 = r7.packageName
            int r7 = r7.icon
            android.graphics.drawable.Icon r7 = android.graphics.drawable.Icon.createWithResource(r8, r7)
            return r7
        L78:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusBaseKeyboardShortcutsDataSource.getIconForIntentCategory(android.content.Intent, android.content.Context, int):android.graphics.drawable.Icon");
    }

    public final Intent getRoleLaunchIntent(Context context) {
        Intent launchIntentForPackage;
        RoleManager roleManager = (RoleManager) context.getSystemService(RoleManager.class);
        if (roleManager == null || !roleManager.isRoleAvailable(OplusKeyboardShortcutsDataSourceConstants.BROWSER_ROLE)) {
            return null;
        }
        PackageManager packageManager = context.getPackageManager();
        String defaultApplication = roleManager.getDefaultApplication(OplusKeyboardShortcutsDataSourceConstants.BROWSER_ROLE);
        if (defaultApplication == null || (launchIntentForPackage = packageManager.getLaunchIntentForPackage(defaultApplication)) == null) {
            return null;
        }
        launchIntentForPackage.putExtra(OplusKeyboardShortcutsDataSourceConstants.EXTRA_ROLE, OplusKeyboardShortcutsDataSourceConstants.BROWSER_ROLE);
        return launchIntentForPackage;
    }

    @Override // src.com.oplus.systemui.keyboardshortcuts.dialog.source.OplusKeyboardShortcutsDataSource
    public abstract /* synthetic */ List getShortcutGroups(Context context, List list, List list2, IPackageManager iPackageManager);
}
