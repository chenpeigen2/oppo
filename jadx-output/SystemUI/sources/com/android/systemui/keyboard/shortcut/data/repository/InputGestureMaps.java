package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InputGestureMaps {
    private final Context context;
    private final Map<Integer, Integer> gestureToInternalKeyboardShortcutGroupLabelResIdMap;
    private final Map<Integer, Integer> gestureToInternalKeyboardShortcutInfoLabelResIdMap;
    private final Map<Integer, ShortcutCategoryType> gestureToShortcutCategoryTypeMap;

    public InputGestureMaps(Context context) {
        this.context = context;
        ShortcutCategoryType.System system = ShortcutCategoryType.System.INSTANCE;
        Pair pair = TuplesKt.to(1, system);
        Pair pair2 = TuplesKt.to(2, system);
        Pair pair3 = TuplesKt.to(3, system);
        Pair pair4 = TuplesKt.to(10, system);
        Pair pair5 = TuplesKt.to(83, system);
        Pair pair6 = TuplesKt.to(12, system);
        Pair pair7 = TuplesKt.to(8, system);
        Pair pair8 = TuplesKt.to(79, system);
        Pair pair9 = TuplesKt.to(32, system);
        Pair pair10 = TuplesKt.to(7, system);
        Pair pair11 = TuplesKt.to(5, system);
        Pair pair12 = TuplesKt.to(6, system);
        Pair pair13 = TuplesKt.to(21, system);
        Pair pair14 = TuplesKt.to(85, system);
        Pair pair15 = TuplesKt.to(33, system);
        Pair pair16 = TuplesKt.to(90, system);
        ShortcutCategoryType.MultiTasking multiTasking = ShortcutCategoryType.MultiTasking.INSTANCE;
        Pair pair17 = TuplesKt.to(54, multiTasking);
        Pair pair18 = TuplesKt.to(27, multiTasking);
        Pair pair19 = TuplesKt.to(28, multiTasking);
        Pair pair20 = TuplesKt.to(53, multiTasking);
        Pair pair21 = TuplesKt.to(29, multiTasking);
        Pair pair22 = TuplesKt.to(30, multiTasking);
        Pair pair23 = TuplesKt.to(68, multiTasking);
        Pair pair24 = TuplesKt.to(69, multiTasking);
        Pair pair25 = TuplesKt.to(70, multiTasking);
        Pair pair26 = TuplesKt.to(71, multiTasking);
        Pair pair27 = TuplesKt.to(62, multiTasking);
        Pair pair28 = TuplesKt.to(52, multiTasking);
        Pair pair29 = TuplesKt.to(81, multiTasking);
        Pair pair30 = TuplesKt.to(51, ShortcutCategoryType.AppCategories.INSTANCE);
        ShortcutCategoryType.Accessibility accessibility = ShortcutCategoryType.Accessibility.INSTANCE;
        this.gestureToShortcutCategoryTypeMap = MapsKt__MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, pair24, pair25, pair26, pair27, pair28, pair29, pair30, TuplesKt.to(65, accessibility), TuplesKt.to(67, accessibility), TuplesKt.to(64, accessibility), TuplesKt.to(66, accessibility), TuplesKt.to(76, accessibility), TuplesKt.to(63, accessibility), TuplesKt.to(72, accessibility), TuplesKt.to(73, accessibility));
        Integer numValueOf = Integer.valueOf(R.string.shortcut_helper_category_system_controls);
        Pair pair31 = TuplesKt.to(1, numValueOf);
        Pair pair32 = TuplesKt.to(2, numValueOf);
        Pair pair33 = TuplesKt.to(3, numValueOf);
        Pair pair34 = TuplesKt.to(10, numValueOf);
        Pair pair35 = TuplesKt.to(83, numValueOf);
        Pair pair36 = TuplesKt.to(12, numValueOf);
        Pair pair37 = TuplesKt.to(8, numValueOf);
        Pair pair38 = TuplesKt.to(79, numValueOf);
        Pair pair39 = TuplesKt.to(32, numValueOf);
        Pair pair40 = TuplesKt.to(21, numValueOf);
        Integer numValueOf2 = Integer.valueOf(R.string.shortcut_helper_category_system_apps);
        Pair pair41 = TuplesKt.to(7, numValueOf2);
        Pair pair42 = TuplesKt.to(5, numValueOf2);
        Pair pair43 = TuplesKt.to(6, numValueOf2);
        Pair pair44 = TuplesKt.to(85, numValueOf2);
        Pair pair45 = TuplesKt.to(33, numValueOf2);
        Pair pair46 = TuplesKt.to(90, numValueOf2);
        Integer numValueOf3 = Integer.valueOf(R.string.shortcutHelper_category_split_screen);
        Pair pair47 = TuplesKt.to(27, numValueOf3);
        Pair pair48 = TuplesKt.to(28, numValueOf3);
        Pair pair49 = TuplesKt.to(53, numValueOf3);
        Pair pair50 = TuplesKt.to(29, numValueOf3);
        Pair pair51 = TuplesKt.to(30, numValueOf3);
        Pair pair52 = TuplesKt.to(68, numValueOf3);
        Pair pair53 = TuplesKt.to(69, numValueOf3);
        Pair pair54 = TuplesKt.to(70, numValueOf3);
        Pair pair55 = TuplesKt.to(71, numValueOf3);
        Pair pair56 = TuplesKt.to(62, numValueOf3);
        Pair pair57 = TuplesKt.to(52, numValueOf3);
        Pair pair58 = TuplesKt.to(81, numValueOf3);
        Pair pair59 = TuplesKt.to(51, Integer.valueOf(R.string.keyboard_shortcut_group_applications));
        Integer numValueOf4 = Integer.valueOf(R.string.shortcutHelper_category_accessibility);
        this.gestureToInternalKeyboardShortcutGroupLabelResIdMap = MapsKt__MapsKt.mapOf(pair31, pair32, pair33, pair34, pair35, pair36, pair37, pair38, pair39, pair40, pair41, pair42, pair43, pair44, pair45, pair46, pair47, pair48, pair49, pair50, pair51, pair52, pair53, pair54, pair55, pair56, pair57, pair58, pair59, TuplesKt.to(65, numValueOf4), TuplesKt.to(67, numValueOf4), TuplesKt.to(64, numValueOf4), TuplesKt.to(66, numValueOf4), TuplesKt.to(76, numValueOf4), TuplesKt.to(63, numValueOf4), TuplesKt.to(72, numValueOf4), TuplesKt.to(73, numValueOf4));
        this.gestureToInternalKeyboardShortcutInfoLabelResIdMap = MapsKt__MapsKt.mapOf(TuplesKt.to(1, Integer.valueOf(R.string.group_system_access_home_screen)), TuplesKt.to(2, Integer.valueOf(R.string.group_system_overview_open_apps)), TuplesKt.to(3, Integer.valueOf(R.string.group_system_go_back)), TuplesKt.to(10, Integer.valueOf(R.string.group_system_full_screenshot)), TuplesKt.to(83, Integer.valueOf(R.string.group_system_partial_screenshot)), TuplesKt.to(12, Integer.valueOf(R.string.group_system_access_system_app_shortcuts)), TuplesKt.to(8, Integer.valueOf(R.string.group_system_access_notification_shade)), TuplesKt.to(79, Integer.valueOf(R.string.group_system_access_quick_settings_panel)), TuplesKt.to(32, Integer.valueOf(R.string.group_system_lock_screen)), TuplesKt.to(21, Integer.valueOf(R.string.group_system_access_all_apps_search)), TuplesKt.to(7, Integer.valueOf(R.string.group_system_access_system_settings)), TuplesKt.to(5, Integer.valueOf(R.string.group_system_access_google_assistant)), TuplesKt.to(6, Integer.valueOf(R.string.group_system_access_google_assistant)), TuplesKt.to(85, Integer.valueOf(R.string.group_system_access_contextual_search)), TuplesKt.to(33, Integer.valueOf(R.string.group_system_quick_memo)), TuplesKt.to(90, Integer.valueOf(R.string.group_system_access_contextual_cursor)), TuplesKt.to(54, Integer.valueOf(R.string.group_system_cycle_forward)), TuplesKt.to(27, Integer.valueOf(R.string.system_multitasking_lhs)), TuplesKt.to(28, Integer.valueOf(R.string.system_multitasking_rhs)), TuplesKt.to(53, Integer.valueOf(R.string.system_multitasking_full_screen)), TuplesKt.to(68, Integer.valueOf(R.string.system_desktop_mode_snap_left_window)), TuplesKt.to(69, Integer.valueOf(R.string.system_desktop_mode_snap_right_window)), TuplesKt.to(70, Integer.valueOf(R.string.system_desktop_mode_minimize_window)), TuplesKt.to(71, Integer.valueOf(R.string.system_desktop_mode_toggle_maximize_window)), TuplesKt.to(62, Integer.valueOf(R.string.system_multitasking_move_to_next_display)), TuplesKt.to(52, Integer.valueOf(R.string.system_multitasking_desktop_view)), TuplesKt.to(81, Integer.valueOf(R.string.system_desktop_mode_close_window)), TuplesKt.to(65, Integer.valueOf(R.string.group_accessibility_toggle_bounce_keys)), TuplesKt.to(67, Integer.valueOf(R.string.group_accessibility_toggle_mouse_keys)), TuplesKt.to(64, Integer.valueOf(R.string.group_accessibility_toggle_sticky_keys)), TuplesKt.to(66, Integer.valueOf(R.string.group_accessibility_toggle_slow_keys)), TuplesKt.to(76, Integer.valueOf(R.string.group_accessibility_toggle_voice_access)), TuplesKt.to(63, Integer.valueOf(R.string.group_accessibility_toggle_talkback)), TuplesKt.to(72, Integer.valueOf(R.string.group_accessibility_toggle_magnification)), TuplesKt.to(73, Integer.valueOf(R.string.group_accessibility_activate_select_to_speak)));
    }

    public final Map<Integer, Integer> getGestureToInternalKeyboardShortcutGroupLabelResIdMap() {
        return this.gestureToInternalKeyboardShortcutGroupLabelResIdMap;
    }

    public final Map<Integer, Integer> getGestureToInternalKeyboardShortcutInfoLabelResIdMap() {
        return this.gestureToInternalKeyboardShortcutInfoLabelResIdMap;
    }

    public final Map<Integer, ShortcutCategoryType> getGestureToShortcutCategoryTypeMap() {
        return this.gestureToShortcutCategoryTypeMap;
    }

    public final Map<String, Integer> getShortcutLabelToKeyGestureTypeMap() {
        Set<Map.Entry<Integer, Integer>> setEntrySet = this.gestureToInternalKeyboardShortcutInfoLabelResIdMap.entrySet();
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(this.context.getString(((Number) entry.getValue()).intValue()), Integer.valueOf(((Number) entry.getKey()).intValue()));
        }
        return linkedHashMap;
    }
}
