package com.android.systemui.complication.dagger;

import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.android.systemui.complication.Complication;
import com.android.systemui.complication.ComplicationCollectionViewModel;
import com.android.systemui.complication.ComplicationLayoutEngine;
import com.android.systemui.touch.TouchInsetManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ComplicationModule {
    static ComplicationCollectionViewModel providesComplicationCollectionViewModel(ViewModelStore viewModelStore, ComplicationCollectionViewModel complicationCollectionViewModel) {
        ComplicationModule$$ExternalSyntheticLambda0 complicationModule$$ExternalSyntheticLambda0 = new ComplicationModule$$ExternalSyntheticLambda0();
        complicationModule$$ExternalSyntheticLambda0.f$0 = complicationCollectionViewModel;
        VarHandle.storeStoreFence();
        return (ComplicationCollectionViewModel) new ViewModelProvider(viewModelStore, new DaggerViewModelProviderFactory(complicationModule$$ExternalSyntheticLambda0)).get(ComplicationCollectionViewModel.class);
    }

    static TouchInsetManager.TouchInsetSession providesTouchInsetSession(TouchInsetManager touchInsetManager) {
        return touchInsetManager.createSession();
    }

    static Complication.VisibilityController providesVisibilityController(ComplicationLayoutEngine complicationLayoutEngine) {
        return complicationLayoutEngine;
    }
}
