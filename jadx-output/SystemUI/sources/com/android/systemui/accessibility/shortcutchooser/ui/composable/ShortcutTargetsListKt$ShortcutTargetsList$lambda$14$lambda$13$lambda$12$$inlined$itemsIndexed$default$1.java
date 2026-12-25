package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$1 implements Function1 {
    public /* synthetic */ List $items;
    public /* synthetic */ ShortcutTargetsListKt$$ExternalSyntheticLambda6 $key;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        return this.$key.invoke(Integer.valueOf(iIntValue), this.$items.get(iIntValue));
    }
}
