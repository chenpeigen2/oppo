package src.com.oplus.systemui.keyboardshortcuts.dialog.source;

import android.content.Context;
import android.content.pm.IPackageManager;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.KeyboardShortcutGroup;
import com.android.systemui.R;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusBaseKeyboardShortcutsDataSource;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.helper.OplusFlexibleMultiWindowReflectHelper;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusDefaultKeyboardShortcutsDataSource extends OplusBaseKeyboardShortcutsDataSource {
    @Override // com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusBaseKeyboardShortcutsDataSource, src.com.oplus.systemui.keyboardshortcuts.dialog.source.OplusKeyboardShortcutsDataSource
    public void buildSpecialCharactersAndModifiers(Context context, SparseArray<Drawable> sparseArray, SparseArray<Drawable> sparseArray2, SparseArray<String> sparseArray3, SparseArray<String> sparseArray4) {
        super.buildSpecialCharactersAndModifiers(context, sparseArray, sparseArray2, sparseArray3, sparseArray4);
    }

    @Override // com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusBaseKeyboardShortcutsDataSource, src.com.oplus.systemui.keyboardshortcuts.dialog.source.OplusKeyboardShortcutsDataSource
    public List<KeyboardShortcutGroup> getShortcutGroups(Context context, List<KeyboardShortcutGroup> list, List<KeyboardShortcutGroup> list2, IPackageManager iPackageManager) {
        ArrayList arrayList = new ArrayList();
        KeyboardShortcutGroup keyboardShortcutGroup = new KeyboardShortcutGroup((CharSequence) context.getString(R.string.keyboard_shortcut_item_system), true);
        addShortcutItem(keyboardShortcutGroup, context.getString(R.string.keyboard_shortcut_item_go_main_screen), 32, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        String string = context.getString(R.string.keyboard_shortcut_item_open_drawer);
        FeatureOption.INSTANCE.getClass();
        addShortcutItem(keyboardShortcutGroup, string, FeatureOption.isExpRegion() ? 0 : 45, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        addShortcutItem(keyboardShortcutGroup, context.getString(R.string.kgd_layout_lock_screen), 40, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        addShortcutItem(keyboardShortcutGroup, context.getString(FeatureOption.isExpRegion() ? R.string.keyboard_shortcut_item_switch_language_exp : R.string.keyboard_shortcut_item_switch_language), 62, FeatureOption.isExpRegion() ? 4096 : 1);
        addShortcutItem(keyboardShortcutGroup, context.getString(R.string.oplus_navigation_gesture_guide_swipe_side_title_back), 67, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        addShortcutItem(keyboardShortcutGroup, context.getString(R.string.keyboard_shortcut_item_recent_task), 61, 2);
        addShortcutItem(keyboardShortcutGroup, context.getString(R.string.keyboard_shortcut_item_open_multi_task), 61, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        addShortcutItem(keyboardShortcutGroup, context.getString(R.string.notification_center_personalized_settings_title), 42, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        addShortcutItem(keyboardShortcutGroup, context.getString(R.string.keyboard_shortcut_item_show_key_guard), 76, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        addShortcutItem(keyboardShortcutGroup, context.getString(R.string.keyboard_shortcut_item_screen_shot), 29, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        if (OplusFlexibleMultiWindowReflectHelper.INSTANCE.isSplitScreenEnabled(context)) {
            addShortcutItem(keyboardShortcutGroup, context.getString(R.string.keyboard_shortcut_item_enter_split), 21, 69632);
            addShortcutItem(keyboardShortcutGroup, context.getString(R.string.keyboard_shortcut_item_exit_split), 19, 69632);
        }
        arrayList.add(keyboardShortcutGroup);
        arrayList.addAll(list);
        arrayList.addAll(list2);
        KeyboardShortcutGroup defaultApplicationShortcuts = getDefaultApplicationShortcuts(context, iPackageManager);
        if (defaultApplicationShortcuts != null) {
            arrayList.add(defaultApplicationShortcuts);
        }
        return arrayList;
    }
}
