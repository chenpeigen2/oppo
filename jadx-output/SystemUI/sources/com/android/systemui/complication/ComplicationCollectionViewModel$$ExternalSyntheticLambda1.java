package com.android.systemui.complication;

import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComplicationCollectionViewModel$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ ComplicationCollectionViewModel f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Complication complication = (Complication) obj;
        ComplicationViewModelTransformer complicationViewModelTransformer = this.f$0.mTransformer;
        if (!complicationViewModelTransformer.mComplicationIdMapping.containsKey(complication)) {
            complicationViewModelTransformer.mComplicationIdMapping.put(complication, complicationViewModelTransformer.mComplicationIdFactory.getNextId());
        }
        ComplicationId complicationId = (ComplicationId) complicationViewModelTransformer.mComplicationIdMapping.get(complication);
        return (ComplicationViewModel) complicationViewModelTransformer.mViewModelComponentFactory.create(complication, complicationId).getViewModelProvider().get(complicationId.toString(), ComplicationViewModel.class);
    }
}
