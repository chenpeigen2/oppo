package com.android.systemui.statusbar.chips.ui.viewmodel;

import com.android.internal.logging.InstanceId;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.statusbar.notification.domain.model.TopPinnedState;
import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface OngoingActivityChipViewModel {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final Function1 createDialogLaunchOnClickCallback(Function1 function1, DialogTransitionAnimator dialogTransitionAnimator, DialogCuj dialogCuj, String str, InstanceId instanceId, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger, LogBuffer logBuffer, String str2) {
            OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda2 ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda2 = new OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda2();
            ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda2.f$0 = logBuffer;
            ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda2.f$1 = str2;
            ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda2.f$2 = statusBarChipsUiEventLogger;
            ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda2.f$3 = str;
            ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda2.f$4 = instanceId;
            ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda2.f$5 = dialogCuj;
            ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda2.f$6 = function1;
            ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda2.f$7 = dialogTransitionAnimator;
            VarHandle.storeStoreFence();
            return ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda2;
        }

        public final OngoingActivityChipModel.ClickBehavior createNotificationToggleClickBehavior(CoroutineScope coroutineScope, StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor, Logger logger, String str, boolean z) {
            OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4 ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4 = new OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4();
            ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4.f$0 = logger;
            ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4.f$1 = coroutineScope;
            ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4.f$2 = str;
            ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4.f$3 = statusBarNotificationChipsInteractor;
            VarHandle.storeStoreFence();
            if (z) {
                OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0 ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0 = new OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0(0);
                ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$0 = ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4;
                VarHandle.storeStoreFence();
                return new OngoingActivityChipModel.ClickBehavior.HideHeadsUpNotification(ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0);
            }
            OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0 ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda02 = new OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0(1);
            ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda02.f$0 = ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4;
            VarHandle.storeStoreFence();
            return new OngoingActivityChipModel.ClickBehavior.ShowHeadsUpNotification(ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda02);
        }

        public final boolean isShowingHeadsUpFromChipTap(TopPinnedState topPinnedState, String str) {
            if (!(topPinnedState instanceof TopPinnedState.Pinned)) {
                return false;
            }
            TopPinnedState.Pinned pinned = (TopPinnedState.Pinned) topPinnedState;
            return pinned.getStatus() == PinnedStatus.PinnedByUser && Intrinsics.areEqual(pinned.getKey(), str);
        }
    }

    StateFlow getChip();
}
