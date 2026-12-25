package com.android.systemui.complication;

import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComplicationCollectionViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ComplicationCollectionViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ComplicationCollectionViewModel complicationCollectionViewModel = this.f$0;
        Stream stream = ((Collection) obj).stream();
        ComplicationCollectionViewModel$$ExternalSyntheticLambda1 complicationCollectionViewModel$$ExternalSyntheticLambda1 = new ComplicationCollectionViewModel$$ExternalSyntheticLambda1();
        complicationCollectionViewModel$$ExternalSyntheticLambda1.f$0 = complicationCollectionViewModel;
        VarHandle.storeStoreFence();
        return (Collection) stream.map(complicationCollectionViewModel$$ExternalSyntheticLambda1).collect(Collectors.toSet());
    }
}
