package com.android.systemui.keyboard.shortcut.data.source;

import android.app.role.RoleManager;
import android.content.res.Resources;
import android.hardware.input.InputManager;
import android.hardware.input.KeyGlyphMap;
import android.view.KeyboardShortcutGroup;
import com.android.systemui.R;
import com.android.systemui.keyboard.shortcut.data.model.KeyboardShortcutInfoBuilder;
import com.android.systemui.keyboard.shortcut.data.model.KeyboardShortcutInfoKt;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SystemShortcutsSource implements KeyboardShortcutGroupsSource {
    private final InputManager inputManager;
    private final Resources resources;
    private final RoleManager roleManager;

    public SystemShortcutsSource(Resources resources, InputManager inputManager, RoleManager roleManager) {
        this.resources = resources;
        this.inputManager = inputManager;
        this.roleManager = roleManager;
    }

    @Override // com.android.systemui.keyboard.shortcut.data.source.KeyboardShortcutGroupsSource
    public Object shortcutGroups(int i, Continuation continuation) throws Resources.NotFoundException {
        List listEmptyList;
        final int i2 = 2;
        KeyboardShortcutGroup[] keyboardShortcutGroupArr = new KeyboardShortcutGroup[2];
        String string = this.resources.getString(R.string.shortcut_helper_category_system_controls);
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        final int i3 = 11;
        listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_access_all_apps_search), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i3) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i4 = 15;
        listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_access_home_screen), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i4) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i5 = 16;
        listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_overview_open_apps), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i5) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i6 = 1;
        listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_cycle_forward), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i6) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_cycle_back), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i2) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i7 = 3;
        listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_go_back), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i7) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i8 = 4;
        listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_go_back), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i8) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i9 = 5;
        listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_full_screenshot), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i9) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i10 = 6;
        listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_partial_screenshot), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i10) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i11 = 7;
        listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_access_system_app_shortcuts), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i11) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i12 = 12;
        listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_access_notification_shade), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i12) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i13 = 13;
        listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_access_quick_settings_panel), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i13) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i14 = 14;
        listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_lock_screen), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i14) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        KeyGlyphMap keyGlyphMap = this.inputManager.getKeyGlyphMap(i);
        final int i15 = 0;
        if (keyGlyphMap != null) {
            ArrayList arrayList = new ArrayList();
            for (int i16 : keyGlyphMap.getFunctionRowKeys()) {
                Integer num = ShortcutHelperKeys.INSTANCE.getKeyLabelResIds().get(Integer.valueOf(i16));
                if (num != null) {
                    String string2 = this.resources.getString(num.intValue());
                    SystemShortcutsSource$$ExternalSyntheticLambda18 systemShortcutsSource$$ExternalSyntheticLambda18 = new SystemShortcutsSource$$ExternalSyntheticLambda18();
                    systemShortcutsSource$$ExternalSyntheticLambda18.f$0 = i16;
                    VarHandle.storeStoreFence();
                    arrayList.add(KeyboardShortcutInfoKt.shortcutInfo(string2, systemShortcutsSource$$ExternalSyntheticLambda18));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry : keyGlyphMap.getHardwareShortcuts().entrySet()) {
                KeyGlyphMap.KeyCombination keyCombination = (KeyGlyphMap.KeyCombination) entry.getKey();
                Integer num2 = ShortcutHelperKeys.INSTANCE.getKeyLabelResIds().get((Integer) entry.getValue());
                if (num2 != null) {
                    String string3 = this.resources.getString(num2.intValue());
                    SystemShortcutsSource$$ExternalSyntheticLambda17 systemShortcutsSource$$ExternalSyntheticLambda17 = new SystemShortcutsSource$$ExternalSyntheticLambda17();
                    systemShortcutsSource$$ExternalSyntheticLambda17.f$0 = keyCombination;
                    VarHandle.storeStoreFence();
                    arrayList2.add(KeyboardShortcutInfoKt.shortcutInfo(string3, systemShortcutsSource$$ExternalSyntheticLambda17));
                }
            }
            listEmptyList = CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        keyboardShortcutGroupArr[0] = new KeyboardShortcutGroup(string, CollectionsKt___CollectionsKt.plus((Collection) listBuild, (Iterable) listEmptyList));
        String string4 = this.resources.getString(R.string.shortcut_helper_category_system_apps);
        List listCreateListBuilder2 = CollectionsKt__CollectionsJVMKt.createListBuilder();
        listCreateListBuilder2.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_access_system_settings), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i15) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i17 = 8;
        listCreateListBuilder2.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_access_google_assistant), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i17) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i18 = 9;
        listCreateListBuilder2.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_access_contextual_search), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i18) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 37;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = 2;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = 3;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 21;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                    case 7:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 76;
                        break;
                    case 8:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 62;
                        break;
                    case 9:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 29;
                        break;
                    case 10:
                        keyboardShortcutInfoBuilder.modifiers = 69632;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 11:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 0;
                        break;
                    case 12:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 42;
                        break;
                    case 13:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 45;
                        break;
                    case 14:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 40;
                        break;
                    case 15:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 36;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                        keyboardShortcutInfoBuilder.keyCode = 61;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        if (this.roleManager.isRoleAvailable("android.app.role.NOTES")) {
            final int i19 = 10;
            listCreateListBuilder2.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_system_quick_memo), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                    switch (i19) {
                        case 0:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 37;
                            break;
                        case 1:
                            keyboardShortcutInfoBuilder.modifiers = 2;
                            keyboardShortcutInfoBuilder.keyCode = 61;
                            break;
                        case 2:
                            keyboardShortcutInfoBuilder.modifiers = 3;
                            keyboardShortcutInfoBuilder.keyCode = 61;
                            break;
                        case 3:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = AFConstants.ACTION_DEVICE_ERROR;
                            break;
                        case 4:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 21;
                            break;
                        case 5:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 47;
                            break;
                        case 6:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 47;
                            break;
                        case 7:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 76;
                            break;
                        case 8:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 62;
                            break;
                        case 9:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 29;
                            break;
                        case 10:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 42;
                            break;
                        case 11:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 0;
                            break;
                        case 12:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 42;
                            break;
                        case 13:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 45;
                            break;
                        case 14:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 40;
                            break;
                        case 15:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 36;
                            break;
                        default:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 61;
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }));
        }
        keyboardShortcutGroupArr[1] = new KeyboardShortcutGroup(string4, CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder2));
        return CollectionsKt__CollectionsKt.listOf((Object[]) keyboardShortcutGroupArr);
    }
}
