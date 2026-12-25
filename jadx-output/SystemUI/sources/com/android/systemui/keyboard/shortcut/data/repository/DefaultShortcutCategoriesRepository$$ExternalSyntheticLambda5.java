package com.android.systemui.keyboard.shortcut.data.repository;

import com.android.systemui.keyboard.shortcut.data.model.InternalKeyboardShortcutGroup;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ DefaultShortcutCategoriesRepository f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String packageName;
        InternalKeyboardShortcutGroup internalKeyboardShortcutGroup = (InternalKeyboardShortcutGroup) CollectionsKt___CollectionsKt.firstOrNull((List) obj);
        if (internalKeyboardShortcutGroup == null || (packageName = internalKeyboardShortcutGroup.getPackageName()) == null) {
            return null;
        }
        return new ShortcutCategoryType.CurrentApp(packageName);
    }
}
