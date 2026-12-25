package com.android.systemui.complication;

import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.android.systemui.complication.dagger.DaggerViewModelProviderFactory;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ComplicationViewModelProvider extends ViewModelProvider {
    public static final /* synthetic */ int $r8$clinit = 0;

    public ComplicationViewModelProvider(ViewModelStore viewModelStore, ComplicationViewModel complicationViewModel) {
        ComplicationViewModelProvider$$ExternalSyntheticLambda0 complicationViewModelProvider$$ExternalSyntheticLambda0 = new ComplicationViewModelProvider$$ExternalSyntheticLambda0();
        complicationViewModelProvider$$ExternalSyntheticLambda0.f$0 = complicationViewModel;
        VarHandle.storeStoreFence();
        super(viewModelStore, new DaggerViewModelProviderFactory(complicationViewModelProvider$$ExternalSyntheticLambda0));
    }
}
