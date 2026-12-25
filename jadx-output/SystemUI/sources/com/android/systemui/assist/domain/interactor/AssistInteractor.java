package com.android.systemui.assist.domain.interactor;

import com.android.systemui.assist.data.repository.AssistRepository;
import kotlinx.coroutines.flow.SharedFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AssistInteractor {
    private final SharedFlow latestInvocationType;
    private final AssistRepository repository;

    public AssistInteractor(AssistRepository assistRepository) {
        this.repository = assistRepository;
        this.latestInvocationType = assistRepository.getLatestInvocationType();
    }

    public final SharedFlow getLatestInvocationType() {
        return this.latestInvocationType;
    }

    public final void onAssistantStarted(int i) {
        this.repository.setLatestInvocationType(i);
    }
}
