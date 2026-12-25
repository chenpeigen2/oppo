package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutTargetsListKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Function4 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = this.f$0;
        Function4 function4 = this.f$1;
        ShortcutTargetsListKt$$ExternalSyntheticLambda6 shortcutTargetsListKt$$ExternalSyntheticLambda6 = new ShortcutTargetsListKt$$ExternalSyntheticLambda6();
        int size = list.size();
        ShortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$1 shortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$1 = new ShortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$1();
        shortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$1.$key = shortcutTargetsListKt$$ExternalSyntheticLambda6;
        shortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$1.$items = list;
        VarHandle.storeStoreFence();
        ShortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$2 shortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$2 = new ShortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$2();
        shortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$2.$items = list;
        VarHandle.storeStoreFence();
        ShortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$3 shortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$3 = new ShortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$3();
        shortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$3.$items = list;
        shortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$3.$itemContent$inlined = function4;
        VarHandle.storeStoreFence();
        ((LazyListScope) obj).items(size, shortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$1, shortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$2, ComposableLambdaKt.composableLambdaInstance(2039820996, true, shortcutTargetsListKt$ShortcutTargetsList$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$3));
        return Unit.INSTANCE;
    }
}
