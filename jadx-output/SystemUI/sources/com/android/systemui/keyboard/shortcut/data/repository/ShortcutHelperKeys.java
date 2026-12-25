package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.Context;
import com.android.internal.accessibility.util.ShortcutUtils;
import com.android.systemui.R;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.onehanded.OneHandedConstant;
import com.oplus.transition.OplusAnimationController;
import com.oplus.zoom.common.zoomparameter.SmallScreenZoomParameter;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutHelperKeys {
    public static final ShortcutHelperKeys INSTANCE = new ShortcutHelperKeys();
    private static final Map<Integer, Integer> keyIcons = MapsKt__MapsKt.mapOf(TuplesKt.to(4, Integer.valueOf(R.drawable.ic_arrow_back_2)), TuplesKt.to(3, Integer.valueOf(R.drawable.ic_radio_button_unchecked)), TuplesKt.to(312, Integer.valueOf(R.drawable.ic_check_box_outline_blank)));
    private static final Map<Integer, Integer> keyLabelResIds = MapsKt__MapsKt.mapOf(TuplesKt.to(4, Integer.valueOf(R.string.group_system_go_back)), TuplesKt.to(3, Integer.valueOf(R.string.group_system_access_home_screen)), TuplesKt.to(312, Integer.valueOf(R.string.group_system_overview_open_apps)), TuplesKt.to(318, Integer.valueOf(R.string.group_system_full_screenshot)));
    private static final Map<Integer, Function1> modifierLabels;
    private static final Map<Integer, Function1> specialKeyLabels;

    static {
        final int i = 4;
        final int i2 = 3;
        final int i3 = 0;
        Pair pair = TuplesKt.to(Integer.valueOf(OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i3) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i4 = 2;
        Pair pair2 = TuplesKt.to(4096, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i4) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i5 = 14;
        Pair pair3 = TuplesKt.to(2, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i5) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i6 = 1;
        final int i7 = 26;
        Pair pair4 = TuplesKt.to(1, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i7) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i8 = 8;
        Pair pair5 = TuplesKt.to(4, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i8) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i9 = 20;
        Pair pair6 = TuplesKt.to(8, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i9) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i10 = 26;
        final int i11 = 8;
        modifierLabels = MapsKt__MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6);
        Pair pair7 = TuplesKt.to(3, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i2) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        Pair pair8 = TuplesKt.to(4, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i5) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        Pair pair9 = TuplesKt.to(312, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i10) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i12 = 27;
        Pair pair10 = TuplesKt.to(19, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i12) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i13 = 11;
        Pair pair11 = TuplesKt.to(20, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i13) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i14 = 22;
        Pair pair12 = TuplesKt.to(21, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i14) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        Pair pair13 = TuplesKt.to(22, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i3) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        Pair pair14 = TuplesKt.to(23, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i5) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i15 = 25;
        Pair pair15 = TuplesKt.to(56, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i15) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        Pair pair16 = TuplesKt.to(61, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i3) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i16 = 17;
        Pair pair17 = TuplesKt.to(62, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i16) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i17 = 28;
        Pair pair18 = TuplesKt.to(66, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i17) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i18 = 29;
        Pair pair19 = TuplesKt.to(67, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i18) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        Pair pair20 = TuplesKt.to(37, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i6) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        Pair pair21 = TuplesKt.to(85, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i2) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        Pair pair22 = TuplesKt.to(86, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i19 = 5;
        Pair pair23 = TuplesKt.to(87, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i19) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i20 = 6;
        Pair pair24 = TuplesKt.to(88, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i20) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i21 = 7;
        Pair pair25 = TuplesKt.to(89, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i21) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        Pair pair26 = TuplesKt.to(90, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i11) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i22 = 9;
        Pair pair27 = TuplesKt.to(92, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i22) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i23 = 10;
        Pair pair28 = TuplesKt.to(93, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i23) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i24 = 12;
        Pair pair29 = TuplesKt.to(96, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i24) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i25 = 13;
        Pair pair30 = TuplesKt.to(97, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i25) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i26 = 15;
        Pair pair31 = TuplesKt.to(98, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i26) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i27 = 16;
        Pair pair32 = TuplesKt.to(99, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i27) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i28 = 17;
        Pair pair33 = TuplesKt.to(100, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i28) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i29 = 18;
        Pair pair34 = TuplesKt.to(101, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i29) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i30 = 19;
        Pair pair35 = TuplesKt.to(102, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i30) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        Pair pair36 = TuplesKt.to(103, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i9) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i31 = 21;
        Pair pair37 = TuplesKt.to(104, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i31) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i32 = 23;
        Pair pair38 = TuplesKt.to(105, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i32) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i33 = 24;
        Pair pair39 = TuplesKt.to(108, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i33) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i34 = 25;
        Pair pair40 = TuplesKt.to(Integer.valueOf(AFConstants.ACTION_DEVICE_STATE_CHANGED), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i34) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i35 = 27;
        Pair pair41 = TuplesKt.to(Integer.valueOf(OneHandedConstant.ARROW_BITMAP_WIDTH), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i35) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i36 = 28;
        Pair pair42 = TuplesKt.to(Integer.valueOf(AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i36) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i37 = 29;
        Pair pair43 = TuplesKt.to(Integer.valueOf(AFConstants.ACTION_DEVICE_ERROR), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i37) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i38 = 1;
        Pair pair44 = TuplesKt.to(120, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i38) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i39 = 2;
        Pair pair45 = TuplesKt.to(Integer.valueOf(AFConstants.ACTION_DEVICE_RECONNECT), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i39) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i40 = 3;
        Pair pair46 = TuplesKt.to(116, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i40) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i41 = 4;
        Pair pair47 = TuplesKt.to(Integer.valueOf(AFConstants.ACTION_DEVICE_INTERNAL_CONNECT), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i41) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i42 = 5;
        Pair pair48 = TuplesKt.to(Integer.valueOf(AFConstants.ACTION_DEVICE_HANDLE_RECONNECT_INTENT), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i42) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i43 = 6;
        Pair pair49 = TuplesKt.to(124, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i43) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i44 = 7;
        Pair pair50 = TuplesKt.to(131, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i44) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i45 = 9;
        Pair pair51 = TuplesKt.to(132, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i45) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i46 = 10;
        Pair pair52 = TuplesKt.to(133, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i46) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i47 = 11;
        Pair pair53 = TuplesKt.to(134, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i47) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i48 = 12;
        Pair pair54 = TuplesKt.to(135, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i48) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i49 = 13;
        Pair pair55 = TuplesKt.to(136, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i49) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i50 = 15;
        Pair pair56 = TuplesKt.to(137, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i50) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i51 = 16;
        Pair pair57 = TuplesKt.to(138, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i51) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i52 = 17;
        Pair pair58 = TuplesKt.to(139, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i52) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i53 = 18;
        Pair pair59 = TuplesKt.to(Integer.valueOf(ThemeUtilsKt.OPACITY_55), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i53) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i54 = 19;
        Pair pair60 = TuplesKt.to(141, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i54) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i55 = 21;
        Pair pair61 = TuplesKt.to(142, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i55) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i56 = 22;
        Pair pair62 = TuplesKt.to(143, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i56) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i57 = 23;
        Pair pair63 = TuplesKt.to(69, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i57) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i58 = 24;
        Pair pair64 = TuplesKt.to(68, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i58) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i59 = 26;
        Pair pair65 = TuplesKt.to(70, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i59) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i60 = 27;
        Pair pair66 = TuplesKt.to(Integer.valueOf(SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i60) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i61 = 28;
        Pair pair67 = TuplesKt.to(145, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i61) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i62 = 29;
        Pair pair68 = TuplesKt.to(146, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i62) {
                    case 0:
                        return context.getString(R.string.keyboard_key_dpad_right);
                    case 1:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "SysRq";
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Break";
                    case 3:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Scroll Lock";
                    case 4:
                        return context.getString(R.string.keyboard_key_move_home);
                    case 5:
                        return context.getString(R.string.keyboard_key_move_end);
                    case 6:
                        return context.getString(R.string.keyboard_key_insert);
                    case 7:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "F1";
                    case 8:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "Sym";
                    case 9:
                        ShortcutHelperKeys shortcutHelperKeys6 = ShortcutHelperKeys.INSTANCE;
                        return "F2";
                    case 10:
                        ShortcutHelperKeys shortcutHelperKeys7 = ShortcutHelperKeys.INSTANCE;
                        return "F3";
                    case 11:
                        ShortcutHelperKeys shortcutHelperKeys8 = ShortcutHelperKeys.INSTANCE;
                        return "F4";
                    case 12:
                        ShortcutHelperKeys shortcutHelperKeys9 = ShortcutHelperKeys.INSTANCE;
                        return "F5";
                    case 13:
                        ShortcutHelperKeys shortcutHelperKeys10 = ShortcutHelperKeys.INSTANCE;
                        return "F6";
                    case 14:
                        return context.getString(R.string.keyboard_key_dpad_center);
                    case 15:
                        ShortcutHelperKeys shortcutHelperKeys11 = ShortcutHelperKeys.INSTANCE;
                        return "F7";
                    case 16:
                        ShortcutHelperKeys shortcutHelperKeys12 = ShortcutHelperKeys.INSTANCE;
                        return "F8";
                    case 17:
                        ShortcutHelperKeys shortcutHelperKeys13 = ShortcutHelperKeys.INSTANCE;
                        return "F9";
                    case 18:
                        ShortcutHelperKeys shortcutHelperKeys14 = ShortcutHelperKeys.INSTANCE;
                        return "F10";
                    case 19:
                        ShortcutHelperKeys shortcutHelperKeys15 = ShortcutHelperKeys.INSTANCE;
                        return "F11";
                    case 20:
                        ShortcutHelperKeys shortcutHelperKeys16 = ShortcutHelperKeys.INSTANCE;
                        return "Fn";
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys17 = ShortcutHelperKeys.INSTANCE;
                        return "F12";
                    case 22:
                        return context.getString(R.string.keyboard_key_num_lock);
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys18 = ShortcutHelperKeys.INSTANCE;
                        return "-";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys19 = ShortcutHelperKeys.INSTANCE;
                        return "`";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys20 = ShortcutHelperKeys.INSTANCE;
                        return ".";
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys21 = ShortcutHelperKeys.INSTANCE;
                        return "=";
                    case 27:
                        return context.getString(R.string.keyboard_key_numpad_template, "0");
                    case 28:
                        return context.getString(R.string.keyboard_key_numpad_template, "1");
                    default:
                        return context.getString(R.string.keyboard_key_numpad_template, "2");
                }
            }
        });
        final int i63 = 1;
        Pair pair69 = TuplesKt.to(147, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i63) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i64 = 2;
        Pair pair70 = TuplesKt.to(148, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i64) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i65 = 4;
        Pair pair71 = TuplesKt.to(149, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i65) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i66 = 5;
        Pair pair72 = TuplesKt.to(150, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i66) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i67 = 6;
        Pair pair73 = TuplesKt.to(151, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i67) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i68 = 7;
        Pair pair74 = TuplesKt.to(152, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i68) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i69 = 8;
        Pair pair75 = TuplesKt.to(Integer.valueOf(ThemeUtilsKt.OPACITY_60), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i69) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i70 = 9;
        Pair pair76 = TuplesKt.to(154, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i70) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i71 = 10;
        Pair pair77 = TuplesKt.to(155, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i71) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i72 = 11;
        Pair pair78 = TuplesKt.to(156, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i72) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i73 = 12;
        Pair pair79 = TuplesKt.to(157, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i73) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i74 = 13;
        Pair pair80 = TuplesKt.to(158, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i74) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i75 = 15;
        Pair pair81 = TuplesKt.to(159, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i75) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i76 = 16;
        Pair pair82 = TuplesKt.to(160, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i76) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i77 = 18;
        Pair pair83 = TuplesKt.to(161, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i77) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i78 = 19;
        Pair pair84 = TuplesKt.to(162, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i78) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i79 = 20;
        Pair pair85 = TuplesKt.to(163, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i79) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i80 = 21;
        Pair pair86 = TuplesKt.to(Integer.valueOf(FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_LINE_HORIZONTAL), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i80) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i81 = 22;
        Pair pair87 = TuplesKt.to(212, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i81) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i82 = 23;
        Pair pair88 = TuplesKt.to(213, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i82) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i83 = 24;
        Pair pair89 = TuplesKt.to(214, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i83) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i84 = 25;
        Pair pair90 = TuplesKt.to(215, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i84) {
                    case 0:
                        return context.getString(R.string.keyboard_key_tab);
                    case 1:
                        return context.getString(R.string.keyboard_key_numpad_template, "3");
                    case 2:
                        return context.getString(R.string.keyboard_key_numpad_template, "4");
                    case 3:
                        return context.getString(R.string.keyboard_key_home);
                    case 4:
                        return context.getString(R.string.keyboard_key_numpad_template, "5");
                    case 5:
                        return context.getString(R.string.keyboard_key_numpad_template, "6");
                    case 6:
                        return context.getString(R.string.keyboard_key_numpad_template, "7");
                    case 7:
                        return context.getString(R.string.keyboard_key_numpad_template, "8");
                    case 8:
                        return context.getString(R.string.keyboard_key_numpad_template, "9");
                    case 9:
                        return context.getString(R.string.keyboard_key_numpad_template, "/");
                    case 10:
                        return context.getString(R.string.keyboard_key_numpad_template, "*");
                    case 11:
                        return context.getString(R.string.keyboard_key_numpad_template, "-");
                    case 12:
                        return context.getString(R.string.keyboard_key_numpad_template, "+");
                    case 13:
                        return context.getString(R.string.keyboard_key_numpad_template, ".");
                    case 14:
                        return context.getString(R.string.keyboard_key_back);
                    case 15:
                        return context.getString(R.string.keyboard_key_numpad_template, ",");
                    case 16:
                        return context.getString(R.string.keyboard_key_numpad_template, context.getString(R.string.keyboard_key_enter));
                    case 17:
                        return context.getString(R.string.keyboard_key_space);
                    case 18:
                        return context.getString(R.string.keyboard_key_numpad_template, "=");
                    case 19:
                        return context.getString(R.string.keyboard_key_numpad_template, "(");
                    case 20:
                        return context.getString(R.string.keyboard_key_numpad_template, ")");
                    case 21:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "半角/全角";
                    case 22:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "英数";
                    case 23:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "無変換";
                    case 24:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "変換";
                    case 25:
                        ShortcutHelperKeys shortcutHelperKeys5 = ShortcutHelperKeys.INSTANCE;
                        return "かな";
                    case 26:
                        return context.getString(R.string.accessibility_recent);
                    case 27:
                        return context.getString(R.string.keyboard_key_dpad_up);
                    case 28:
                        return context.getString(R.string.keyboard_key_enter);
                    default:
                        return context.getString(R.string.keyboard_key_backspace);
                }
            }
        });
        final int i85 = 14;
        Pair pair91 = TuplesKt.to(57, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i85) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        Pair pair92 = TuplesKt.to(58, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i85) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i86 = 2;
        Pair pair93 = TuplesKt.to(Integer.valueOf(AFConstants.ACTION_DEVICE_CONNECTION_FAILED), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i86) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        Pair pair94 = TuplesKt.to(Integer.valueOf(AFConstants.ACTION_DEVICE_ATTACHED), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i86) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        });
        final int i87 = 26;
        specialKeyLabels = MapsKt__MapsKt.mapOf(pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, pair24, pair25, pair26, pair27, pair28, pair29, pair30, pair31, pair32, pair33, pair34, pair35, pair36, pair37, pair38, pair39, pair40, pair41, pair42, pair43, pair44, pair45, pair46, pair47, pair48, pair49, pair50, pair51, pair52, pair53, pair54, pair55, pair56, pair57, pair58, pair59, pair60, pair61, pair62, pair63, pair64, pair65, pair66, pair67, pair68, pair69, pair70, pair71, pair72, pair73, pair74, pair75, pair76, pair77, pair78, pair79, pair80, pair81, pair82, pair83, pair84, pair85, pair86, pair87, pair88, pair89, pair90, pair91, pair92, pair93, pair94, TuplesKt.to(59, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i87) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        }), TuplesKt.to(60, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context = (Context) obj;
                switch (i87) {
                    case 0:
                        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
                        return "Meta";
                    case 1:
                        return ShortcutUtils.getLabelFromKeyCode(context, 37);
                    case 2:
                        ShortcutHelperKeys shortcutHelperKeys2 = ShortcutHelperKeys.INSTANCE;
                        return "Ctrl";
                    case 3:
                        return context.getString(R.string.keyboard_key_media_play_pause);
                    case 4:
                        return context.getString(R.string.keyboard_key_media_stop);
                    case 5:
                        return context.getString(R.string.keyboard_key_media_next);
                    case 6:
                        return context.getString(R.string.keyboard_key_media_previous);
                    case 7:
                        return context.getString(R.string.keyboard_key_media_rewind);
                    case 8:
                        return context.getString(R.string.keyboard_key_media_fast_forward);
                    case 9:
                        return context.getString(R.string.keyboard_key_page_up);
                    case 10:
                        return context.getString(R.string.keyboard_key_page_down);
                    case 11:
                        return context.getString(R.string.keyboard_key_dpad_down);
                    case 12:
                        return context.getString(R.string.keyboard_key_button_template, "A");
                    case 13:
                        return context.getString(R.string.keyboard_key_button_template, "B");
                    case 14:
                        ShortcutHelperKeys shortcutHelperKeys3 = ShortcutHelperKeys.INSTANCE;
                        return "Alt";
                    case 15:
                        return context.getString(R.string.keyboard_key_button_template, "C");
                    case 16:
                        return context.getString(R.string.keyboard_key_button_template, "X");
                    case 17:
                        return context.getString(R.string.keyboard_key_button_template, "Y");
                    case 18:
                        return context.getString(R.string.keyboard_key_button_template, "Z");
                    case 19:
                        return context.getString(R.string.keyboard_key_button_template, "L1");
                    case 20:
                        return context.getString(R.string.keyboard_key_button_template, "R1");
                    case 21:
                        return context.getString(R.string.keyboard_key_button_template, "L2");
                    case 22:
                        return context.getString(R.string.keyboard_key_dpad_left);
                    case 23:
                        return context.getString(R.string.keyboard_key_button_template, "R2");
                    case 24:
                        return context.getString(R.string.keyboard_key_button_template, "Start");
                    case 25:
                        return context.getString(R.string.keyboard_key_button_template, "Select");
                    case 26:
                        ShortcutHelperKeys shortcutHelperKeys4 = ShortcutHelperKeys.INSTANCE;
                        return "Shift";
                    case 27:
                        return context.getString(R.string.keyboard_key_button_template, "Mode");
                    case 28:
                        return context.getString(R.string.keyboard_key_forward_del);
                    default:
                        return context.getString(R.string.keyboard_key_esc);
                }
            }
        }));
    }

    public final Map<Integer, Integer> getKeyIcons() {
        return keyIcons;
    }

    public final Map<Integer, Integer> getKeyLabelResIds() {
        return keyLabelResIds;
    }

    public final int getMetaModifierIconResId() {
        return R.drawable.ic_ksh_key_meta;
    }

    public final Map<Integer, Function1> getModifierLabels() {
        return modifierLabels;
    }

    public final Map<Integer, Function1> getSpecialKeyLabels() {
        return specialKeyLabels;
    }
}
