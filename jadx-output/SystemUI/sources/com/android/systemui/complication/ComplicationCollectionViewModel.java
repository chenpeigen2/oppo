package com.android.systemui.complication;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ComplicationCollectionViewModel extends ViewModel {
    public final LiveData mComplications;
    public final ComplicationViewModelTransformer mTransformer;

    public ComplicationCollectionViewModel(ComplicationCollectionLiveData complicationCollectionLiveData, ComplicationViewModelTransformer complicationViewModelTransformer) {
        ComplicationCollectionViewModel$$ExternalSyntheticLambda0 complicationCollectionViewModel$$ExternalSyntheticLambda0 = new ComplicationCollectionViewModel$$ExternalSyntheticLambda0();
        complicationCollectionViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mComplications = Transformations.map(complicationCollectionLiveData, complicationCollectionViewModel$$ExternalSyntheticLambda0);
        this.mTransformer = complicationViewModelTransformer;
    }

    public LiveData getComplications() {
        return this.mComplications;
    }
}
