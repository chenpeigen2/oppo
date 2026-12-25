package com.android.systemui.statusbar.chips.call.ui.viewmodel;

import android.R;
import android.content.Context;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.ComposableControllerFactory;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.chips.StatusBarChipLogTags;
import com.android.systemui.statusbar.chips.call.domain.interactor.CallChipInteractor;
import com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.chips.ui.viewmodel.ChipTransitionHelper;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipViewModel;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor;
import com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel;
import com.android.systemui.util.time.SystemClock;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CallChipViewModel implements OngoingActivityChipViewModel {
    public static final String KEY_PREFIX = "callChip-";
    private final ActivityStarter activityStarter;
    private final StateFlow chip;
    private final StateFlow chipLegacy;
    private final StateFlow chipWithReturnAnimation;
    private final Context context;
    private final ActivityTransitionAnimator.TransitionCookie cookie = new ActivityTransitionAnimator.TransitionCookie(String.valueOf(CallChipViewModel.class));
    private OngoingCallModel latestState;
    private ChipTransitionHelper.Companion.TransitionState latestTransitionState;
    private final LogBuffer logBuffer;
    private final Logger logger;
    private final StatusBarNotificationChipsInteractor notifChipsInteractor;
    private final CoroutineScope scope;
    private ComposableControllerFactory transitionControllerFactory;
    private final MutableStateFlow transitionState;
    private final StatusBarChipsUiEventLogger uiEventLogger;
    public static final Companion Companion = new Companion();
    private static final Icon.Resource phoneIcon = new Icon.Resource(R.drawable.ic_wifi_signal_4, new ContentDescription.Resource(com.android.systemui.R.string.ongoing_call_content_description));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$EGYuszXGOiPwuV-9Pfxa_R1v1HM, reason: not valid java name */
    public static Unit m6711$r8$lambda$EGYuszXGOiPwuV9Pfxa_R1v1HM(CallChipViewModel callChipViewModel, ChipTransitionHelper.Companion.TransitionState transitionState) {
        callChipViewModel.transitionState.setValue(transitionState);
        return Unit.INSTANCE;
    }

    public CallChipViewModel(Context context, CoroutineScope coroutineScope, CallChipInteractor callChipInteractor, StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor, HeadsUpNotificationInteractor headsUpNotificationInteractor, SystemClock systemClock, ActivityStarter activityStarter, LogBuffer logBuffer, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger) {
        this.context = context;
        this.scope = coroutineScope;
        this.notifChipsInteractor = statusBarNotificationChipsInteractor;
        this.activityStarter = activityStarter;
        this.logBuffer = logBuffer;
        this.uiEventLogger = statusBarChipsUiEventLogger;
        this.logger = new Logger(logBuffer, StatusBarChipLogTags.INSTANCE.pad("CallChipVM"));
        ChipTransitionHelper.Companion.TransitionState.NoTransition noTransition = ChipTransitionHelper.Companion.TransitionState.NoTransition.INSTANCE;
        this.transitionState = StateFlowKt.MutableStateFlow(noTransition);
        this.latestState = OngoingCallModel.NoCall.INSTANCE;
        this.latestTransitionState = noTransition;
        this.chipWithReturnAnimation = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(new OngoingActivityChipModel.Inactive(3)));
        StateFlow stateFlowStateIn = FlowKt.stateIn(FlowKt.combine(callChipInteractor.getOngoingCallState(), headsUpNotificationInteractor.getStatusBarHeadsUpState(), new CallChipViewModel$chipLegacy$1(this, systemClock, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), new OngoingActivityChipModel.Inactive(3));
        this.chipLegacy = stateFlowStateIn;
        this.chip = stateFlowStateIn;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active prepareChip$default(com.android.systemui.statusbar.chips.call.ui.viewmodel.CallChipViewModel r27, com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel.InCall r28, com.android.systemui.statusbar.notification.domain.model.TopPinnedState r29, com.android.systemui.util.time.SystemClock r30) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.call.ui.viewmodel.CallChipViewModel.prepareChip$default(com.android.systemui.statusbar.chips.call.ui.viewmodel.CallChipViewModel, com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel$InCall, com.android.systemui.statusbar.notification.domain.model.TopPinnedState, com.android.systemui.util.time.SystemClock):com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active");
    }

    @Override // com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipViewModel
    public StateFlow getChip() {
        return this.chip;
    }
}
