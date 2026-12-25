package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditScreenWithSearchKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ SelectionHandler f$3;
    public /* synthetic */ Function3 f$4;
    public /* synthetic */ Function1 f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EditScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$2 editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$2;
        List list = this.f$0;
        Function1 function1 = this.f$1;
        List list2 = this.f$2;
        SelectionHandler selectionHandler = this.f$3;
        Function3 function3 = this.f$4;
        Function1 function12 = this.f$5;
        LazyListScope lazyListScope = (LazyListScope) obj;
        LazyListScope.item$default(lazyListScope, "Search results", ComposableSingletons$EditScreenWithSearchKt.INSTANCE.getLambda$690891353$vendor__oplus__packages__apps__systemui__pods__notifications__intelligence__rules__ui__android_common__com_android_systemui_notifications_intelligence_rules_ui_main(), 2);
        int size = list.size();
        if (function1 != null) {
            editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$2 = new EditScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$2();
            editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$2.$key = function1;
            editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$2.$items = list;
            VarHandle.storeStoreFence();
        } else {
            editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$2 = null;
        }
        EditScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$3 editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$3 = new EditScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$3();
        editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$3.$items = list;
        VarHandle.storeStoreFence();
        EditScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$4 editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$4 = new EditScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$4();
        editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$4.$items = list;
        editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$4.$currentSelection$inlined = list2;
        editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$4.$selectionHandler$inlined = selectionHandler;
        editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$4.$icon$inlined = function3;
        editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$4.$text$inlined = function12;
        VarHandle.storeStoreFence();
        lazyListScope.items(size, editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$2, editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$3, ComposableLambdaKt.composableLambdaInstance(802480018, true, editScreenWithSearchKt$SearchResults$lambda$12$lambda$11$$inlined$items$default$4));
        return Unit.INSTANCE;
    }
}
