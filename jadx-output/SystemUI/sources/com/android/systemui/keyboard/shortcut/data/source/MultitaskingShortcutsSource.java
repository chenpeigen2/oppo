package com.android.systemui.keyboard.shortcut.data.source;

import android.content.Context;
import android.content.res.Resources;
import android.view.KeyboardShortcutGroup;
import com.android.systemui.R;
import com.android.systemui.keyboard.shortcut.data.model.KeyboardShortcutInfoBuilder;
import com.android.systemui.keyboard.shortcut.data.model.KeyboardShortcutInfoKt;
import com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyInstance;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.oplus.transition.OplusAnimationController;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MultitaskingShortcutsSource implements KeyboardShortcutGroupsSource {
    private final Context context;
    private final DesktopState desktopState;
    private final Resources resources;

    public MultitaskingShortcutsSource(Resources resources, Context context, DesktopState desktopState) {
        this.resources = resources;
        this.context = context;
        this.desktopState = desktopState;
    }

    @Override // com.android.systemui.keyboard.shortcut.data.source.KeyboardShortcutGroupsSource
    public Object shortcutGroups(int i, Continuation continuation) throws Resources.NotFoundException {
        String string = this.resources.getString(R.string.shortcutHelper_category_split_screen);
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        if (OplusKeyboardShortcutsDependencyInstance.INSTANCE.getOplusKeyboardShortcutsInstance().getKeyboardShortcutsEx().isSplitScreenEnabled(this.context)) {
            final int i2 = 0;
            listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.system_multitasking_rhs), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.MultitaskingShortcutsSource$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                    switch (i2) {
                        case 0:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 22;
                            break;
                        case 1:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 69;
                            break;
                        case 2:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 51;
                            break;
                        case 3:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 4:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        case 5:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 21;
                            break;
                        case 6:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 19;
                            break;
                        case 7:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 20;
                            break;
                        case 8:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 32;
                            break;
                        case 9:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 10:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        default:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 70;
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }));
            final int i3 = 5;
            listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.system_multitasking_lhs), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.MultitaskingShortcutsSource$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                    switch (i3) {
                        case 0:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 22;
                            break;
                        case 1:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 69;
                            break;
                        case 2:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 51;
                            break;
                        case 3:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 4:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        case 5:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 21;
                            break;
                        case 6:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 19;
                            break;
                        case 7:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 20;
                            break;
                        case 8:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 32;
                            break;
                        case 9:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 10:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        default:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 70;
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }));
            final int i4 = 6;
            listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.system_multitasking_full_screen), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.MultitaskingShortcutsSource$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                    switch (i4) {
                        case 0:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 22;
                            break;
                        case 1:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 69;
                            break;
                        case 2:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 51;
                            break;
                        case 3:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 4:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        case 5:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 21;
                            break;
                        case 6:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 19;
                            break;
                        case 7:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 20;
                            break;
                        case 8:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 32;
                            break;
                        case 9:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 10:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        default:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 70;
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }));
        }
        if (this.desktopState.canEnterDesktopMode()) {
            final int i5 = 7;
            listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.system_multitasking_desktop_view), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.MultitaskingShortcutsSource$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                    switch (i5) {
                        case 0:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 22;
                            break;
                        case 1:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 69;
                            break;
                        case 2:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 51;
                            break;
                        case 3:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 4:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        case 5:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 21;
                            break;
                        case 6:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 19;
                            break;
                        case 7:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 20;
                            break;
                        case 8:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 32;
                            break;
                        case 9:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 10:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        default:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 70;
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }));
            final int i6 = 8;
            listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.system_multitasking_move_to_next_display), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.MultitaskingShortcutsSource$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                    switch (i6) {
                        case 0:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 22;
                            break;
                        case 1:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 69;
                            break;
                        case 2:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 51;
                            break;
                        case 3:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 4:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        case 5:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 21;
                            break;
                        case 6:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 19;
                            break;
                        case 7:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 20;
                            break;
                        case 8:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 32;
                            break;
                        case 9:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 10:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        default:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 70;
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }));
            final int i7 = 9;
            listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.system_desktop_mode_snap_left_window), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.MultitaskingShortcutsSource$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                    switch (i7) {
                        case 0:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 22;
                            break;
                        case 1:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 69;
                            break;
                        case 2:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 51;
                            break;
                        case 3:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 4:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        case 5:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 21;
                            break;
                        case 6:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 19;
                            break;
                        case 7:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 20;
                            break;
                        case 8:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 32;
                            break;
                        case 9:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 10:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        default:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 70;
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }));
            final int i8 = 10;
            listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.system_desktop_mode_snap_right_window), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.MultitaskingShortcutsSource$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                    switch (i8) {
                        case 0:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 22;
                            break;
                        case 1:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 69;
                            break;
                        case 2:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 51;
                            break;
                        case 3:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 4:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        case 5:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 21;
                            break;
                        case 6:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 19;
                            break;
                        case 7:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 20;
                            break;
                        case 8:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 32;
                            break;
                        case 9:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 10:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        default:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 70;
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }));
            final int i9 = 11;
            listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.system_desktop_mode_toggle_maximize_window), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.MultitaskingShortcutsSource$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                    switch (i9) {
                        case 0:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 22;
                            break;
                        case 1:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 69;
                            break;
                        case 2:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 51;
                            break;
                        case 3:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 4:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        case 5:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 21;
                            break;
                        case 6:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 19;
                            break;
                        case 7:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 20;
                            break;
                        case 8:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 32;
                            break;
                        case 9:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 10:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        default:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 70;
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }));
            final int i10 = 1;
            listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.system_desktop_mode_minimize_window), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.MultitaskingShortcutsSource$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                    switch (i10) {
                        case 0:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 22;
                            break;
                        case 1:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 69;
                            break;
                        case 2:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 51;
                            break;
                        case 3:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 4:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        case 5:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 21;
                            break;
                        case 6:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 19;
                            break;
                        case 7:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 20;
                            break;
                        case 8:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 32;
                            break;
                        case 9:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 10:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        default:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 70;
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }));
            final int i11 = 2;
            listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.system_desktop_mode_close_window), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.MultitaskingShortcutsSource$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                    switch (i11) {
                        case 0:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 22;
                            break;
                        case 1:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 69;
                            break;
                        case 2:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 51;
                            break;
                        case 3:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 4:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        case 5:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 21;
                            break;
                        case 6:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 19;
                            break;
                        case 7:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 20;
                            break;
                        case 8:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 32;
                            break;
                        case 9:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 10:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        default:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 70;
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }));
            final int i12 = 3;
            listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.system_multiple_desktop_mode_switch_between_desks), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.MultitaskingShortcutsSource$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                    switch (i12) {
                        case 0:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 22;
                            break;
                        case 1:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 69;
                            break;
                        case 2:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 51;
                            break;
                        case 3:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 4:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        case 5:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 21;
                            break;
                        case 6:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 19;
                            break;
                        case 7:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 20;
                            break;
                        case 8:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 32;
                            break;
                        case 9:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 10:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        default:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 70;
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }));
            final int i13 = 4;
            listCreateListBuilder.add(KeyboardShortcutInfoKt.shortcutInfo(this.resources.getString(R.string.system_multiple_desktop_mode_switch_between_desks), new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.source.MultitaskingShortcutsSource$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
                    switch (i13) {
                        case 0:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 22;
                            break;
                        case 1:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 69;
                            break;
                        case 2:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 51;
                            break;
                        case 3:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 4:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        case 5:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 21;
                            break;
                        case 6:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 19;
                            break;
                        case 7:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 20;
                            break;
                        case 8:
                            keyboardShortcutInfoBuilder.modifiers = 69632;
                            keyboardShortcutInfoBuilder.keyCode = 32;
                            break;
                        case 9:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 71;
                            break;
                        case 10:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 72;
                            break;
                        default:
                            keyboardShortcutInfoBuilder.modifiers = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
                            keyboardShortcutInfoBuilder.keyCode = 70;
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }));
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new KeyboardShortcutGroup(string, CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder)));
    }
}
