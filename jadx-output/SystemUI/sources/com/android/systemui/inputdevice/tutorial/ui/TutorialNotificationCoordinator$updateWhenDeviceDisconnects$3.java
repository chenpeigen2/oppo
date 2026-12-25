package com.android.systemui.inputdevice.tutorial.ui;

import com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TutorialNotificationCoordinator$updateWhenDeviceDisconnects$3 implements FlowCollector {
    public /* synthetic */ TutorialNotificationCoordinator this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        TutorialSchedulerInteractor.TutorialType tutorialType = (TutorialSchedulerInteractor.TutorialType) obj;
        TutorialSchedulerInteractor.TutorialType tutorialType2 = TutorialSchedulerInteractor.TutorialType.NONE;
        TutorialNotificationCoordinator tutorialNotificationCoordinator = this.this$0;
        if (tutorialType == tutorialType2) {
            tutorialNotificationCoordinator.notificationManager.cancelAsUser(TutorialSchedulerInteractor.TAG, 5566, tutorialNotificationCoordinator.userTracker.getUserHandle());
        } else {
            TutorialNotificationCoordinator.access$showNotification(tutorialNotificationCoordinator, tutorialType);
        }
        return Unit.INSTANCE;
    }
}
