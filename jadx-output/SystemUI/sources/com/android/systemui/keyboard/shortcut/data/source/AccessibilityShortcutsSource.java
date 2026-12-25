package com.android.systemui.keyboard.shortcut.data.source;

import android.content.res.Resources;
import android.view.KeyboardShortcutGroup;
import androidx.car.app.model.Action;
import com.android.systemui.R;
import com.android.systemui.keyboard.shortcut.data.model.KeyboardShortcutInfoBuilder;
import com.android.systemui.keyboard.shortcut.data.model.KeyboardShortcutInfoKt;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AccessibilityShortcutsSource implements KeyboardShortcutGroupsSource {
    private final Resources resources;

    public AccessibilityShortcutsSource(Resources resources) {
        this.resources = resources;
    }

    @Override // com.android.systemui.keyboard.shortcut.data.source.KeyboardShortcutGroupsSource
    public Object shortcutGroups(int i, Continuation continuation) throws Resources.NotFoundException {
        String string = this.resources.getString(R.string.shortcutHelper_category_accessibility);
        ArrayList arrayList = new ArrayList();
        final int i2 = 0;
        arrayList.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_accessibility_toggle_bounce_keys), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.AccessibilityShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i2) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 10;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 11;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 12;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 13;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 50;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 48;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 41;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i3 = 1;
        arrayList.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_accessibility_toggle_mouse_keys), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.AccessibilityShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i3) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 10;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 11;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 12;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 13;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 50;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 48;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 41;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i4 = 2;
        arrayList.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_accessibility_toggle_sticky_keys), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.AccessibilityShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i4) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 10;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 11;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 12;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 13;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 50;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 48;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 41;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i5 = 3;
        arrayList.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_accessibility_toggle_slow_keys), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.AccessibilityShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i5) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 10;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 11;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 12;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 13;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 50;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 48;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 41;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i6 = 4;
        arrayList.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_accessibility_toggle_voice_access), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.AccessibilityShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i6) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 10;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 11;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 12;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 13;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 50;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 48;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 41;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i7 = 5;
        arrayList.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_accessibility_toggle_talkback), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.AccessibilityShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i7) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 10;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 11;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 12;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 13;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 50;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 48;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 41;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i8 = 6;
        arrayList.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_accessibility_toggle_magnification), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.AccessibilityShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i8) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 10;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 11;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 12;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 13;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 50;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 48;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 41;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        final int i9 = 7;
        arrayList.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.group_accessibility_activate_select_to_speak), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.AccessibilityShortcutsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                switch (i9) {
                    case 0:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 10;
                        break;
                    case 1:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 11;
                        break;
                    case 2:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 12;
                        break;
                    case 3:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 13;
                        break;
                    case 4:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 50;
                        break;
                    case 5:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 48;
                        break;
                    case 6:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 41;
                        break;
                    default:
                        keyboardShortcutInfoBuilder.modifiers = Action.TYPE_APP_ICON;
                        keyboardShortcutInfoBuilder.keyCode = 47;
                        break;
                }
                return Unit.INSTANCE;
            }
        }));
        return CollectionsKt__CollectionsJVMKt.listOf(new KeyboardShortcutGroup(string, arrayList));
    }
}
