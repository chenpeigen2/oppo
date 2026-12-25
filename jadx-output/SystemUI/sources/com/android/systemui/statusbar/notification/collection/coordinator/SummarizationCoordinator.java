package com.android.systemui.statusbar.notification.collection.coordinator;

import android.content.Context;
import com.android.systemui.statusbar.notification.OnboardingAffordanceManager;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.data.model.SummarizationIconViewModel;
import com.android.systemui.statusbar.notification.domain.interactor.SummarizationInteractor;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SummarizationCoordinator implements Coordinator {
    private final Context context;
    private final SummarizationDecorator decorator;
    private final SummarizationInteractor interactor;
    private final OnboardingAffordanceManager onboardingAffordanceManager;
    private final CoroutineScope scope;
    private final SummarizationIconViewModel viewModel;

    public SummarizationCoordinator(Context context, CoroutineScope coroutineScope, OnboardingAffordanceManager onboardingAffordanceManager, SummarizationDecorator summarizationDecorator, SummarizationInteractor summarizationInteractor, SummarizationIconViewModel summarizationIconViewModel) {
        this.context = context;
        this.scope = coroutineScope;
        this.onboardingAffordanceManager = onboardingAffordanceManager;
        this.decorator = summarizationDecorator;
        this.interactor = summarizationInteractor;
        this.viewModel = summarizationIconViewModel;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        SummarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 summarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 = new SummarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1("summarization onboarding");
        notifPipeline.addPreRenderInvalidator(summarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1);
        BuildersKt.launch$default(this.scope, null, null, new SummarizationCoordinator$bindOnboardingAffordanceInvalidator$1(this, summarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1, null), 3);
    }
}
