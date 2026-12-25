package com.android.systemui.inputmethod.ui.viewmodel;

import com.android.systemui.inputmethod.domain.interactor.ImeSwitcherMenuInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ImeSwitcherMenuBinderViewModel {
    private final ImeSwitcherMenuInteractor interactor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DisplayChangeListener {
        void onChanged(int i, Integer num, Integer num2);
    }

    public static Unit $r8$lambda$D_h4SppZ8jpSdba3OZ45Q75GhwM(ImeSwitcherMenuBinderViewModel imeSwitcherMenuBinderViewModel, ImeSwitcherMenuBinderViewModel$registerDisplayChangeListener$modelListener$1 imeSwitcherMenuBinderViewModel$registerDisplayChangeListener$modelListener$1) {
        imeSwitcherMenuBinderViewModel.interactor.unregisterModelChangeListener(imeSwitcherMenuBinderViewModel$registerDisplayChangeListener$modelListener$1);
        return Unit.INSTANCE;
    }

    public ImeSwitcherMenuBinderViewModel(ImeSwitcherMenuInteractor imeSwitcherMenuInteractor) {
        this.interactor = imeSwitcherMenuInteractor;
    }

    public final Function0 registerDisplayChangeListener(DisplayChangeListener displayChangeListener) {
        ImeSwitcherMenuBinderViewModel$registerDisplayChangeListener$modelListener$1 imeSwitcherMenuBinderViewModel$registerDisplayChangeListener$modelListener$1 = new ImeSwitcherMenuBinderViewModel$registerDisplayChangeListener$modelListener$1();
        imeSwitcherMenuBinderViewModel$registerDisplayChangeListener$modelListener$1.$listener = displayChangeListener;
        VarHandle.storeStoreFence();
        this.interactor.registerModelChangeListener(imeSwitcherMenuBinderViewModel$registerDisplayChangeListener$modelListener$1);
        ImeSwitcherMenuBinderViewModel$$ExternalSyntheticLambda0 imeSwitcherMenuBinderViewModel$$ExternalSyntheticLambda0 = new ImeSwitcherMenuBinderViewModel$$ExternalSyntheticLambda0();
        imeSwitcherMenuBinderViewModel$$ExternalSyntheticLambda0.f$0 = this;
        imeSwitcherMenuBinderViewModel$$ExternalSyntheticLambda0.f$1 = imeSwitcherMenuBinderViewModel$registerDisplayChangeListener$modelListener$1;
        VarHandle.storeStoreFence();
        return imeSwitcherMenuBinderViewModel$$ExternalSyntheticLambda0;
    }
}
