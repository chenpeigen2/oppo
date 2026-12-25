package com.android.systemui.inputdevice.tutorial.domain.interactor;

import com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TutorialSchedulerInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TutorialSchedulerInteractor f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TutorialSchedulerInteractor tutorialSchedulerInteractor = this.f$0;
        TutorialSchedulerInteractor.Companion companion = TutorialSchedulerInteractor.Companion;
        TutorialSchedulerInteractor.TutorialCommand tutorialCommand = new TutorialSchedulerInteractor.TutorialCommand();
        tutorialCommand.this$0 = tutorialSchedulerInteractor;
        VarHandle.storeStoreFence();
        return tutorialCommand;
    }
}
