package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageManager;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.util.SparseArray;
import android.view.KeyboardShortcutGroup;
import android.view.KeyboardShortcutInfo;
import com.android.systemui.R;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.helper.OplusFlexibleMultiWindowReflectHelper;
import com.oplus.systemui.navigationbar.utils.OplusNavBarUtils;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMacKeyboardShortcutsDataSource extends OplusBaseKeyboardShortcutsDataSource {
    @Override // com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusBaseKeyboardShortcutsDataSource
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
        list.add(new KeyboardShortcutInfo(applicationLabel, iconCreateWithResource, OplusKeyboardShortcutsDataSourceConstants.INSTANCE.getKEY_CODE_AI(), 0));
        OplusNavBarUtils.getPackageIconBlock("com.heytap.speechassist");
    }

    @Override // com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusBaseKeyboardShortcutsDataSource
    public void addBrowserShortcuts(Context context, int i, List<KeyboardShortcutInfo> list) {
        Intent roleLaunchIntent = getRoleLaunchIntent(context);
        Icon iconForIntentCategory = roleLaunchIntent != null ? getIconForIntentCategory(roleLaunchIntent, context, i) : null;
        if (iconForIntentCategory != null) {
            list.add(new KeyboardShortcutInfo(context.getString(R.string.keyboard_shortcut_group_applications_browser), iconForIntentCategory, 30, 2));
            OplusNavBarUtils.getPackageIconBlock(iconForIntentCategory.getResPackage());
        }
    }

    @Override // com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusBaseKeyboardShortcutsDataSource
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
        list.add(new KeyboardShortcutInfo(applicationLabel, iconCreateWithResource, 31, 2));
        OplusNavBarUtils.getPackageIconBlock(OplusKeyboardShortcutsDataSourceConstants.CALCULATOR_PACKAGE_NAME);
    }

    @Override // com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusBaseKeyboardShortcutsDataSource
    public void addEmailShortcuts(Context context, int i, List<KeyboardShortcutInfo> list) {
        Icon iconForIntentCategory = getIconForIntentCategory(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.APP_EMAIL"), context, i);
        if (iconForIntentCategory != null) {
            list.add(new KeyboardShortcutInfo(context.getString(R.string.keyboard_shortcut_group_applications_email), iconForIntentCategory, 33, 2));
            OplusNavBarUtils.getPackageIconBlock(iconForIntentCategory.getResPackage());
        }
    }

    @Override // com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusBaseKeyboardShortcutsDataSource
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
        list.add(new KeyboardShortcutInfo(applicationLabel, iconCreateWithResource, 34, 2));
        OplusNavBarUtils.getPackageIconBlock(OplusKeyboardShortcutsDataSourceConstants.FILE_MANAGER_PACKAGE_NAME);
    }

    @Override // com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusBaseKeyboardShortcutsDataSource
    public void addGlobalSearchShortcuts(Context context, int i, IPackageManager iPackageManager, List<KeyboardShortcutInfo> list) {
    }

    @Override // com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusBaseKeyboardShortcutsDataSource, src.com.oplus.systemui.keyboardshortcuts.dialog.source.OplusKeyboardShortcutsDataSource
    public void buildSpecialCharactersAndModifiers(Context context, SparseArray<Drawable> sparseArray, SparseArray<Drawable> sparseArray2, SparseArray<String> sparseArray3, SparseArray<String> sparseArray4) {
        super.buildSpecialCharactersAndModifiers(context, sparseArray, sparseArray2, sparseArray3, sparseArray4);
        sparseArray3.put(8192, "Ctrl");
        sparseArray3.put(4096, "Cmd");
        sparseArray3.put(2, "Option");
        sparseArray4.put(OplusKeyboardShortcutsDataSourceConstants.INSTANCE.getKEY_CODE_AI(), "AI");
    }

    @Override // com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusBaseKeyboardShortcutsDataSource, src.com.oplus.systemui.keyboardshortcuts.dialog.source.OplusKeyboardShortcutsDataSource
    public List<KeyboardShortcutGroup> getShortcutGroups(Context context, List<KeyboardShortcutGroup> list, List<KeyboardShortcutGroup> list2, IPackageManager iPackageManager) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.addAll(list2);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isSupportKeyboardAIFunction() && FeatureOption.isSupportBreenoMemos()) {
            arrayList.add(getAIFunctionShortcuts(context, iPackageManager));
        }
        KeyboardShortcutGroup keyboardShortcutGroup = new KeyboardShortcutGroup((CharSequence) context.getString(R.string.keyboard_shortcut_item_multitasking), true);
        OplusFlexibleMultiWindowReflectHelper oplusFlexibleMultiWindowReflectHelper = OplusFlexibleMultiWindowReflectHelper.INSTANCE;
        if (oplusFlexibleMultiWindowReflectHelper.isSplitScreenEnabled(context)) {
            addShortcutItem(keyboardShortcutGroup, context.getString(R.string.keyboard_shortcut_item_switch_to_split_screen), 21, 8200);
        }
        if (oplusFlexibleMultiWindowReflectHelper.isZoomWindowEnabled(context)) {
            addShortcutItem(keyboardShortcutGroup, context.getString(R.string.keyboard_shortcut_item_switch_to_full_screen), 34, 12288);
            addShortcutItem(keyboardShortcutGroup, context.getString(R.string.keyboard_shortcut_item_switch_to_minimize), 41, 4096);
            addShortcutItem(keyboardShortcutGroup, context.getString(R.string.keyboard_shortcut_item_switch_to_floating_window), 34, 12288);
        }
        addShortcutItem(keyboardShortcutGroup, context.getString(R.string.keyboard_shortcut_item_close), 51, 4096);
        arrayList.add(keyboardShortcutGroup);
        KeyboardShortcutGroup keyboardShortcutGroup2 = new KeyboardShortcutGroup((CharSequence) context.getString(R.string.keyboard_shortcut_item_system), true);
        addShortcutItem(keyboardShortcutGroup2, context.getString(R.string.oplus_navigation_gesture_guide_swipe_side_title_desktop), 36, 8);
        addShortcutItem(keyboardShortcutGroup2, context.getString(R.string.keyboard_shortcut_item_task_switching), 61, 4096);
        addShortcutItem(keyboardShortcutGroup2, context.getString(R.string.keyboard_shortcut_item_reverse_task_switching), 61, 4097);
        addShortcutItem(keyboardShortcutGroup2, context.getString(R.string.oplus_navigation_gesture_guide_swipe_side_title_back), 67, 4096);
        addShortcutItem(keyboardShortcutGroup2, context.getString(R.string.keyboard_shortcut_item_unlock), 62, 0);
        addShortcutItem(keyboardShortcutGroup2, context.getString(R.string.keyboard_shortcut_item_show_key_guard), 76, 2);
        addShortcutItem(keyboardShortcutGroup2, context.getString(R.string.keyboard_shortcut_item_notification_center), 42, 8);
        addShortcutItem(keyboardShortcutGroup2, context.getString(R.string.keyboard_shortcut_item_control_center), 31, 8);
        arrayList.add(keyboardShortcutGroup2);
        KeyboardShortcutGroup keyboardShortcutGroup3 = new KeyboardShortcutGroup((CharSequence) context.getString(R.string.keyboard_shortcut_item_quick_function), true);
        addShortcutItem(keyboardShortcutGroup3, context.getString(R.string.keyboard_shortcut_item_screen_recording), 12, 4097);
        addShortcutItem(keyboardShortcutGroup3, context.getString(R.string.kgd_layout_lock_screen), 45, 12288);
        addShortcutItem(keyboardShortcutGroup3, context.getString(R.string.keyboard_shortcut_item_screen_shot), 10, 4097);
        addShortcutItem(keyboardShortcutGroup3, context.getString(R.string.keyboard_shortcut_item_area_screenshots), 11, 4097);
        addShortcutItem(keyboardShortcutGroup3, context.getString(R.string.keyboard_shortcut_item_settings), 37, 2);
        if (!FeatureOption.isExpRegion()) {
            addShortcutItem(keyboardShortcutGroup3, context.getString(R.string.keyboard_shortcut_item_global_search), 47, 2);
        }
        addShortcutItem(keyboardShortcutGroup3, context.getString(R.string.keyboard_shortcut_item_open_drawer), 0, 2);
        arrayList.add(keyboardShortcutGroup3);
        KeyboardShortcutGroup defaultApplicationShortcuts = getDefaultApplicationShortcuts(context, iPackageManager);
        if (defaultApplicationShortcuts != null) {
            arrayList.add(new KeyboardShortcutGroup(context.getString(R.string.keyboard_shortcut_item_open_app), defaultApplicationShortcuts.getItems(), defaultApplicationShortcuts.isSystemGroup()));
        }
        return arrayList;
    }
}
