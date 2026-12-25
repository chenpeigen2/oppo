package com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel;

import android.content.Context;
import com.android.internal.logging.InstanceId;
import com.android.systemui.R;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.screenrecord.data.model.ScreenRecordModel;
import com.android.systemui.statusbar.chips.StatusBarChipLogTags;
import com.android.systemui.statusbar.chips.mediaprojection.ui.view.EndMediaProjectionDialogHelper;
import com.android.systemui.statusbar.chips.screenrecord.domain.interactor.ScreenRecordChipInteractor;
import com.android.systemui.statusbar.chips.screenrecord.domain.model.ScreenRecordChipModel;
import com.android.systemui.statusbar.chips.screenrecord.ui.view.EndScreenRecordingDialogDelegate;
import com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel;
import com.android.systemui.statusbar.chips.ui.OplusChipBackgroundAnimator;
import com.android.systemui.statusbar.chips.ui.model.Chronometer;
import com.android.systemui.statusbar.chips.ui.model.ColorsModel;
import com.android.systemui.statusbar.chips.ui.model.EventTime;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.chips.ui.view.OplusEndMediaProjectionDialogHelper;
import com.android.systemui.statusbar.chips.ui.viewmodel.ChipTransitionHelper;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipViewModel;
import com.android.systemui.statusbar.chips.ui.viewmodel.OplusOngoingActivityChipViewModel;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.statusbar.seedling.ChipCardModelFactory;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenRecordChipViewModel implements OngoingActivityChipViewModel, OplusOngoingActivityChipViewModel {
    public static final String KEY = "ScreenRecord";
    private final ActivityStarter activityStarter;
    private final StateFlow chip;
    private final OplusChipBackgroundAnimator chipBackgroundAnimator;
    private final ChipCardModelFactory chipCardModelFactory;
    private final ChipTransitionHelper chipTransitionHelper;
    private final StateFlow chipWithConsistentTimer;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final EndMediaProjectionDialogHelper endMediaProjectionDialogHelper;
    private final InstanceId instanceId;
    private final ScreenRecordChipInteractor interactor;
    private final LogBuffer logger;
    private final OplusEndMediaProjectionDialogHelper oplusEndMediaProjectionDialogHelper;
    private final CoroutineScope scope;
    private final ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor;
    private final ScreenCaptureUiInteractor screenCaptureUiInteractor;
    private final ShareToAppChipViewModel shareToAppChipViewModel;
    private final StateFlow simpleChip;
    private final SystemClock systemClock;
    private final StatusBarChipsUiEventLogger uiEventLogger;
    public static final Companion Companion = new Companion();
    private static final DialogCuj DIALOG_CUJ = new DialogCuj(AFConstants.ACTION_DEVICE_ERROR, "Screen record");
    private static final String TAG = StatusBarChipLogTags.INSTANCE.pad("ScreenRecordVM");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getICON() {
            Companion companion = ScreenRecordChipViewModel.Companion;
            return R.drawable.ic_screenrecord;
        }
    }

    public static EndScreenRecordingDialogDelegate $r8$lambda$Yk89rTDYmJkIvaUBz_bIveAnaak(ScreenRecordChipViewModel screenRecordChipViewModel, ScreenRecordChipModel.Recording recording, Context context) {
        return new EndScreenRecordingDialogDelegate(screenRecordChipViewModel.endMediaProjectionDialogHelper, screenRecordChipViewModel.oplusEndMediaProjectionDialogHelper, context, new ScreenRecordChipViewModel$createDelegate$1(1, screenRecordChipViewModel, ScreenRecordChipViewModel.class, "stopRecordingFromDialog", "stopRecordingFromDialog(Ljava/lang/String;)V", 0), recording.getRecordedTask());
    }

    /* renamed from: $r8$lambda$a4dsVq-mFx4k-cw93mrE2bqTlg4, reason: not valid java name */
    public static Unit m6715$r8$lambda$a4dsVqmFx4kcw93mrE2bqTlg4(ScreenRecordChipViewModel screenRecordChipViewModel) {
        ActivityStarter activityStarter = screenRecordChipViewModel.activityStarter;
        ScreenRecordChipViewModel$showScreenRecordingToolbar$1 screenRecordChipViewModel$showScreenRecordingToolbar$1 = new ScreenRecordChipViewModel$showScreenRecordingToolbar$1();
        screenRecordChipViewModel$showScreenRecordingToolbar$1.this$0 = screenRecordChipViewModel;
        VarHandle.storeStoreFence();
        activityStarter.executeRunnableDismissingKeyguard(screenRecordChipViewModel$showScreenRecordingToolbar$1, null, true, true, false);
        return Unit.INSTANCE;
    }

    public ScreenRecordChipViewModel(ChipCardModelFactory chipCardModelFactory, OplusChipBackgroundAnimator oplusChipBackgroundAnimator, OplusEndMediaProjectionDialogHelper oplusEndMediaProjectionDialogHelper, CoroutineScope coroutineScope, ScreenRecordChipInteractor screenRecordChipInteractor, ShareToAppChipViewModel shareToAppChipViewModel, SystemClock systemClock, EndMediaProjectionDialogHelper endMediaProjectionDialogHelper, DialogTransitionAnimator dialogTransitionAnimator, LogBuffer logBuffer, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger, ScreenCaptureUiInteractor screenCaptureUiInteractor, ActivityStarter activityStarter, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor) {
        this.chipCardModelFactory = chipCardModelFactory;
        this.chipBackgroundAnimator = oplusChipBackgroundAnimator;
        this.oplusEndMediaProjectionDialogHelper = oplusEndMediaProjectionDialogHelper;
        this.scope = coroutineScope;
        this.interactor = screenRecordChipInteractor;
        this.shareToAppChipViewModel = shareToAppChipViewModel;
        this.systemClock = systemClock;
        this.endMediaProjectionDialogHelper = endMediaProjectionDialogHelper;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.logger = logBuffer;
        this.uiEventLogger = statusBarChipsUiEventLogger;
        this.screenCaptureUiInteractor = screenCaptureUiInteractor;
        this.activityStarter = activityStarter;
        this.screenCaptureRecordFeaturesInteractor = screenCaptureRecordFeaturesInteractor;
        this.instanceId = statusBarChipsUiEventLogger.createNewInstanceId();
        StateFlow screenRecordState = screenRecordChipInteractor.getScreenRecordState();
        ScreenRecordChipViewModel$special$$inlined$map$1 screenRecordChipViewModel$special$$inlined$map$1 = new ScreenRecordChipViewModel$special$$inlined$map$1();
        screenRecordChipViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = screenRecordState;
        screenRecordChipViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(screenRecordChipViewModel$special$$inlined$map$1, coroutineScope, companion.getLazily(), new OngoingActivityChipModel.Inactive(3));
        this.simpleChip = stateFlowStateIn;
        Flow flowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise(stateFlowStateIn, new OngoingActivityChipModel.Inactive(3));
        ScreenRecordChipViewModel$special$$inlined$map$2 screenRecordChipViewModel$special$$inlined$map$2 = new ScreenRecordChipViewModel$special$$inlined$map$2();
        screenRecordChipViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = flowPairwise;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(screenRecordChipViewModel$special$$inlined$map$2, coroutineScope, companion.getLazily(), new OngoingActivityChipModel.Inactive(3));
        this.chipWithConsistentTimer = stateFlowStateIn2;
        ChipTransitionHelper chipTransitionHelper = new ChipTransitionHelper(coroutineScope);
        this.chipTransitionHelper = chipTransitionHelper;
        this.chip = chipTransitionHelper.createChipFlow(stateFlowStateIn2);
    }

    public static final void access$stopRecordingFromDialog(ScreenRecordChipViewModel screenRecordChipViewModel) {
        LogBuffer logBuffer = screenRecordChipViewModel.logger;
        String str = TAG;
        LogLevel logLevel = LogLevel.INFO;
        ScreenRecordChipViewModel$$ExternalSyntheticLambda2 screenRecordChipViewModel$$ExternalSyntheticLambda2 = new ScreenRecordChipViewModel$$ExternalSyntheticLambda2();
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            logBuffer.commit(logBuffer.obtain(str, logLevel, screenRecordChipViewModel$$ExternalSyntheticLambda2, null));
        }
        screenRecordChipViewModel.chipTransitionHelper.onActivityStoppedFromDialog();
        screenRecordChipViewModel.shareToAppChipViewModel.onRecordingStoppedFromDialog();
        screenRecordChipViewModel.interactor.stopRecording();
    }

    public static final OngoingActivityChipModel.Active access$toOngoingActivityChipModel(ScreenRecordChipViewModel screenRecordChipViewModel, ScreenRecordChipModel.Recording recording) {
        Function1 function1CreateOplusDialogLaunchOnClickCallback;
        OngoingActivityChipModel.ChipIcon.SingleColorIcon singleColorIcon = new OngoingActivityChipModel.ChipIcon.SingleColorIcon(new Icon.Resource(R.drawable.ic_screenrecord, new ContentDescription.Resource(R.string.screenrecord_ongoing_screen_only)));
        ((SystemClockImpl) screenRecordChipViewModel.systemClock).getClass();
        OngoingActivityChipModel.Content.Timer timer = new OngoingActivityChipModel.Content.Timer(new Chronometer.Running(new EventTime.ElapsedRealtime(android.os.SystemClock.elapsedRealtime()), false), screenRecordChipViewModel.systemClock);
        ColorsModel.RecordingColor recordingColor = ColorsModel.RecordingColor.INSTANCE;
        if (screenRecordChipViewModel.screenCaptureRecordFeaturesInteractor.getShouldShowNewRecordingToolbar()) {
            ScreenRecordChipViewModel$$ExternalSyntheticLambda0 screenRecordChipViewModel$$ExternalSyntheticLambda0 = new ScreenRecordChipViewModel$$ExternalSyntheticLambda0();
            screenRecordChipViewModel$$ExternalSyntheticLambda0.f$0 = screenRecordChipViewModel;
            VarHandle.storeStoreFence();
            function1CreateOplusDialogLaunchOnClickCallback = screenRecordChipViewModel$$ExternalSyntheticLambda0;
        } else {
            OplusOngoingActivityChipViewModel.Companion companion = OplusOngoingActivityChipViewModel.Companion;
            ScreenRecordChipViewModel$$ExternalSyntheticLambda1 screenRecordChipViewModel$$ExternalSyntheticLambda1 = new ScreenRecordChipViewModel$$ExternalSyntheticLambda1();
            screenRecordChipViewModel$$ExternalSyntheticLambda1.f$0 = screenRecordChipViewModel;
            screenRecordChipViewModel$$ExternalSyntheticLambda1.f$1 = recording;
            VarHandle.storeStoreFence();
            function1CreateOplusDialogLaunchOnClickCallback = companion.createOplusDialogLaunchOnClickCallback(screenRecordChipViewModel$$ExternalSyntheticLambda1, screenRecordChipViewModel.chipBackgroundAnimator, DIALOG_CUJ, KEY, screenRecordChipViewModel.instanceId, screenRecordChipViewModel.uiEventLogger, screenRecordChipViewModel.logger, TAG);
        }
        OngoingActivityChipModel.Active active = new OngoingActivityChipModel.Active(KEY, null, false, null, true, singleColorIcon, timer, recordingColor, new OngoingActivityChipModel.ClickBehavior.ExpandAction(function1CreateOplusDialogLaunchOnClickCallback), null, false, screenRecordChipViewModel.instanceId, 7692);
        active.setChipCardModel(screenRecordChipViewModel.chipCardModelFactory.endScreenRecording(recording, new ScreenRecordChipViewModel$toOngoingActivityChipModel$3$1(1, screenRecordChipViewModel, ScreenRecordChipViewModel.class, "stopRecordingFromDialog", "stopRecordingFromDialog(Ljava/lang/String;)V", 0)));
        return active;
    }

    @Override // com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipViewModel
    public StateFlow getChip() {
        return this.chip;
    }

    public static final OngoingActivityChipModel.Active access$toOngoingActivityChipModel(ScreenRecordChipViewModel screenRecordChipViewModel, ScreenRecordChipModel.Starting starting) {
        ScreenRecordModel.Starting.Companion companion = ScreenRecordModel.Starting.Companion;
        long millisUntilStarted = starting.getMillisUntilStarted();
        companion.getClass();
        return new OngoingActivityChipModel.Active(KEY, null, false, null, true, null, new OngoingActivityChipModel.Content.Countdown(Math.floorDiv(millisUntilStarted + 500, 1000)), ColorsModel.RecordingColor.INSTANCE, OngoingActivityChipModel.ClickBehavior.None.INSTANCE, null, false, screenRecordChipViewModel.instanceId, 7692);
    }
}
