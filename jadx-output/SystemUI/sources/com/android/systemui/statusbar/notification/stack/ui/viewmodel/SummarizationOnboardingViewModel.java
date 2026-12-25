package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SummarizationOnboardingViewModel {
    private final SummarizationOnboardingInteractor interactor;

    public SummarizationOnboardingViewModel(SummarizationOnboardingInteractor summarizationOnboardingInteractor) {
        this.interactor = summarizationOnboardingInteractor;
    }

    public final void dismissAffordance() {
        this.interactor.markOnboardingDismissed();
    }

    public final Flow getShowAffordance() {
        return this.interactor.getOnboardingNeeded();
    }
}
