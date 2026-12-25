package com.android.systemui.notifications.intelligence.rules.ui.composable;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditScreenKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ Function1 f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1 = this.f$0;
        List list = this.f$1;
        Function1 function12 = this.f$2;
        EditScreenKt$EditScreen$lambda$2$lambda$1$$inlined$sortedBy$1 editScreenKt$EditScreen$lambda$2$lambda$1$$inlined$sortedBy$1 = new EditScreenKt$EditScreen$lambda$2$lambda$1$$inlined$sortedBy$1(1);
        editScreenKt$EditScreen$lambda$2$lambda$1$$inlined$sortedBy$1.$sortKey$inlined = function12;
        VarHandle.storeStoreFence();
        function1.invoke(CollectionsKt___CollectionsKt.sortedWith(list, editScreenKt$EditScreen$lambda$2$lambda$1$$inlined$sortedBy$1));
        return Unit.INSTANCE;
    }
}
