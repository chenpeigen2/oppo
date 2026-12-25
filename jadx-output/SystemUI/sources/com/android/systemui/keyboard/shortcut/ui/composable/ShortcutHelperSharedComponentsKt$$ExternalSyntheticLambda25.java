package com.android.systemui.keyboard.shortcut.ui.composable;

import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda25 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Shortcut f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object next;
        Object obj = null;
        switch (this.$r8$classId) {
            case 0:
                Function1 function1 = this.f$0;
                Shortcut shortcut = this.f$1;
                String label = shortcut.getLabel();
                Iterator<T> it = shortcut.getCommands().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next2 = it.next();
                        if (!((ShortcutCommand) next2).isCustom) {
                            obj = next2;
                        }
                    }
                }
                function1.invoke(new ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Add(label, ShortcutCategoryType.System.INSTANCE, "", (ShortcutCommand) obj, shortcut.getPkgName(), shortcut.getClassName()));
                break;
            default:
                Function1 function12 = this.f$0;
                Shortcut shortcut2 = this.f$1;
                String label2 = shortcut2.getLabel();
                Iterator<T> it2 = shortcut2.getCommands().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (!((ShortcutCommand) next).isCustom) {
                        }
                    } else {
                        next = null;
                    }
                }
                ShortcutCommand shortcutCommand = (ShortcutCommand) next;
                Iterator<T> it3 = shortcut2.getCommands().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object next3 = it3.next();
                        if (((ShortcutCommand) next3).isCustom) {
                            obj = next3;
                        }
                    }
                }
                function12.invoke(new ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Delete(label2, ShortcutCategoryType.System.INSTANCE, "", shortcutCommand, (ShortcutCommand) obj, shortcut2.getPkgName(), shortcut2.getClassName()));
                break;
        }
        return Unit.INSTANCE;
    }
}
