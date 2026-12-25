package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditScreenKt$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ EditScreenKt$EditScreen$selectionHandler$1 f$3;
    public /* synthetic */ Function3 f$4;
    public /* synthetic */ Function1 f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EditScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$2 editScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$2;
        List list = this.f$0;
        Function1 function1 = this.f$1;
        Function0 function0 = this.f$2;
        EditScreenKt$EditScreen$selectionHandler$1 editScreenKt$EditScreen$selectionHandler$1 = this.f$3;
        Function3 function3 = this.f$4;
        Function1 function12 = this.f$5;
        LazyListScope lazyListScope = (LazyListScope) obj;
        EditScreenKt$$ExternalSyntheticLambda12 editScreenKt$$ExternalSyntheticLambda12 = new EditScreenKt$$ExternalSyntheticLambda12();
        editScreenKt$$ExternalSyntheticLambda12.f$0 = list;
        editScreenKt$$ExternalSyntheticLambda12.f$1 = function0;
        VarHandle.storeStoreFence();
        LazyListScope.item$default(lazyListScope, "Selected header", ComposableLambdaKt.composableLambdaInstance(999828466, true, editScreenKt$$ExternalSyntheticLambda12), 2);
        int size = list.size();
        if (function1 != null) {
            editScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$2 = new EditScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$2();
            editScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$2.$key = function1;
            editScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$2.$items = list;
            VarHandle.storeStoreFence();
        } else {
            editScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$2 = null;
        }
        EditScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$3 editScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$3 = new EditScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$3();
        editScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$3.$items = list;
        VarHandle.storeStoreFence();
        EditScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$4 editScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$4 = new EditScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$4();
        editScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$4.$items = list;
        editScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$4.$selectionHandler$inlined = editScreenKt$EditScreen$selectionHandler$1;
        editScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$4.$icon$inlined = function3;
        editScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$4.$text$inlined = function12;
        VarHandle.storeStoreFence();
        lazyListScope.items(size, editScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$2, editScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$3, ComposableLambdaKt.composableLambdaInstance(802480018, true, editScreenKt$SelectedItems$lambda$15$lambda$14$$inlined$items$default$4));
        return Unit.INSTANCE;
    }
}
