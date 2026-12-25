package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.composable.elements.UnfoldTranslations;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.unfold.domain.interactor.UnfoldTransitionInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenLowerRegionViewModel extends HydratedActivatable {
    private final UnfoldTranslations unfoldTranslations;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        LockscreenLowerRegionViewModel create();
    }

    public LockscreenLowerRegionViewModel(UnfoldTransitionInteractor unfoldTransitionInteractor) {
        super(3, null, false);
        LockscreenLowerRegionViewModel$unfoldTranslations$1 lockscreenLowerRegionViewModel$unfoldTranslations$1 = new LockscreenLowerRegionViewModel$unfoldTranslations$1();
        Flow flowUnfoldTranslationX = unfoldTransitionInteractor.unfoldTranslationX(true);
        Float fValueOf = Float.valueOf(0.0f);
        lockscreenLowerRegionViewModel$unfoldTranslations$1.start$delegate = hydratedStateOf(flowUnfoldTranslationX, "unfoldTranslations.start", fValueOf);
        lockscreenLowerRegionViewModel$unfoldTranslations$1.end$delegate = hydratedStateOf(unfoldTransitionInteractor.unfoldTranslationX(false), "unfoldTranslations.end", fValueOf);
        VarHandle.storeStoreFence();
        this.unfoldTranslations = lockscreenLowerRegionViewModel$unfoldTranslations$1;
    }

    public final UnfoldTranslations getUnfoldTranslations() {
        return this.unfoldTranslations;
    }
}
