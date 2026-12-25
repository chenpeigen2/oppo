package com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel;

import android.content.Context;
import com.android.internal.logging.InstanceId;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.chips.StatusBarChipLogTags;
import com.android.systemui.statusbar.chips.mediaprojection.domain.interactor.MediaProjectionChipInteractor;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.MediaProjectionStopDialogModel;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel;
import com.android.systemui.statusbar.chips.mediaprojection.ui.view.EndMediaProjectionDialogHelper;
import com.android.systemui.statusbar.chips.sharetoapp.ui.view.EndGenericShareToAppDialogDelegate;
import com.android.systemui.statusbar.chips.sharetoapp.ui.view.EndShareScreenToAppDialogDelegate;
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
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShareToAppChipViewModel implements OngoingActivityChipViewModel, CoreStartable, OplusOngoingActivityChipViewModel {
    public static final String KEY = "ShareToApp";
    private final MutableStateFlow _stopDialogToShow;
    private final StateFlow chip;
    private final ChipCardModelFactory chipCardModelFactory;
    private final ChipTransitionHelper chipTransitionHelper;
    private final Context context;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final EndMediaProjectionDialogHelper endMediaProjectionDialogHelper;
    private final InstanceId instanceId;
    private final StateFlow internalChip;
    private final LogBuffer logger;
    private final MediaProjectionChipInteractor mediaProjectionChipInteractor;
    private final OplusChipBackgroundAnimator oplusChipBackgroundAnimator;
    private final OplusEndMediaProjectionDialogHelper oplusEndMediaProjectionDialogHelper;
    private final CoroutineScope scope;
    private final StateFlow stopDialogDueToCallEndedState;
    private final StateFlow stopDialogToShow;
    private final SystemClock systemClock;
    private final StatusBarChipsUiEventLogger uiEventLogger;
    public static final Companion Companion = new Companion();
    private static final DialogCuj DIALOG_CUJ = new DialogCuj(AFConstants.ACTION_DEVICE_ERROR, "Share to app");
    private static final DialogCuj DIALOG_CUJ_AUDIO_ONLY = new DialogCuj(AFConstants.ACTION_DEVICE_ERROR, "Share to app audio only");
    private static final String TAG = StatusBarChipLogTags.INSTANCE.pad("ShareToAppVM");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getSHARE_TO_APP_ICON() {
            Companion companion = ShareToAppChipViewModel.Companion;
            return R.drawable.ic_present_to_all;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel$createGenericShareToAppDialogDelegate$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ShareToAppChipViewModel.access$stopProjectingFromDialog((ShareToAppChipViewModel) this.receiver, (String) obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel$createShareScreenToAppDialogDelegate$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final /* synthetic */ class C16261 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ShareToAppChipViewModel.access$stopProjectingFromDialog((ShareToAppChipViewModel) this.receiver, (String) obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel$start$1, reason: invalid class name and case insensitive filesystem */
    final class C16271 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C04451 implements FlowCollector {
            public /* synthetic */ ShareToAppChipViewModel this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.this$0._stopDialogToShow.setValue((MediaProjectionStopDialogModel) obj);
                return Unit.INSTANCE;
            }
        }

        public C16271(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShareToAppChipViewModel.this.new C16271(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16271) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlow = ShareToAppChipViewModel.this.stopDialogDueToCallEndedState;
                ShareToAppChipViewModel shareToAppChipViewModel = ShareToAppChipViewModel.this;
                C04451 c04451 = new C04451();
                c04451.this$0 = shareToAppChipViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlow.collect(c04451, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    public ShareToAppChipViewModel(ChipCardModelFactory chipCardModelFactory, OplusChipBackgroundAnimator oplusChipBackgroundAnimator, OplusEndMediaProjectionDialogHelper oplusEndMediaProjectionDialogHelper, CoroutineScope coroutineScope, Context context, MediaProjectionChipInteractor mediaProjectionChipInteractor, SystemClock systemClock, EndMediaProjectionDialogHelper endMediaProjectionDialogHelper, DialogTransitionAnimator dialogTransitionAnimator, LogBuffer logBuffer, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger) {
        this.chipCardModelFactory = chipCardModelFactory;
        this.oplusChipBackgroundAnimator = oplusChipBackgroundAnimator;
        this.oplusEndMediaProjectionDialogHelper = oplusEndMediaProjectionDialogHelper;
        this.scope = coroutineScope;
        this.context = context;
        this.mediaProjectionChipInteractor = mediaProjectionChipInteractor;
        this.systemClock = systemClock;
        this.endMediaProjectionDialogHelper = endMediaProjectionDialogHelper;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.logger = logBuffer;
        this.uiEventLogger = statusBarChipsUiEventLogger;
        this.instanceId = statusBarChipsUiEventLogger.createNewInstanceId();
        MediaProjectionStopDialogModel.Hidden hidden = MediaProjectionStopDialogModel.Hidden.INSTANCE;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(hidden);
        this._stopDialogToShow = MutableStateFlow;
        StateFlow stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.stopDialogToShow = stateFlowAsStateFlow;
        Flow flowSample = com.android.systemui.util.kotlin.FlowKt.sample(mediaProjectionChipInteractor.getProjectionStartedDuringCallAndActivePostCallEvent(), mediaProjectionChipInteractor.getProjection(), new ShareToAppChipViewModel$stopDialogDueToCallEndedState$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        int i = 3;
        this.stopDialogDueToCallEndedState = FlowKt.stateIn(flowSample, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), hidden);
        StateFlow projection = mediaProjectionChipInteractor.getProjection();
        ShareToAppChipViewModel$special$$inlined$map$1 shareToAppChipViewModel$special$$inlined$map$1 = new ShareToAppChipViewModel$special$$inlined$map$1();
        shareToAppChipViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = projection;
        shareToAppChipViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn = FlowKt.stateIn(shareToAppChipViewModel$special$$inlined$map$1, coroutineScope, companion.getLazily(), new OngoingActivityChipModel.Inactive(i));
        this.internalChip = stateFlowStateIn;
        ChipTransitionHelper chipTransitionHelper = new ChipTransitionHelper(coroutineScope);
        this.chipTransitionHelper = chipTransitionHelper;
        this.chip = context.getResources().getBoolean(R.bool.config_largeScreenPrivacyIndicator) ? FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(new OngoingActivityChipModel.Inactive(i))) : FlowKt.stateIn(FlowKt.combine(chipTransitionHelper.createChipFlow(stateFlowStateIn), stateFlowAsStateFlow, new ShareToAppChipViewModel$chip$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new OngoingActivityChipModel.Inactive(i));
    }

    public static final MediaProjectionStopDialogModel.Shown access$createGenericShareScreenToAppStopDialog(ShareToAppChipViewModel shareToAppChipViewModel, ProjectionChipModel.Projecting projecting) {
        return new MediaProjectionStopDialogModel.Shown(shareToAppChipViewModel.createGenericShareToAppDialogDelegate(shareToAppChipViewModel.context, projecting), new ShareToAppChipViewModel$createGenericShareScreenToAppStopDialog$1(0, shareToAppChipViewModel, ShareToAppChipViewModel.class, "onStopDialogDismissed", "onStopDialogDismissed()V", 0));
    }

    public static final OngoingActivityChipModel.Active access$createIconOnlyShareToAppChip(ShareToAppChipViewModel shareToAppChipViewModel, ProjectionChipModel.Projecting projecting) {
        OngoingActivityChipModel.ChipIcon.SingleColorIcon singleColorIcon = new OngoingActivityChipModel.ChipIcon.SingleColorIcon(new Icon.Resource(R.drawable.ic_present_to_all, new ContentDescription.Resource(R.string.share_to_app_chip_accessibility_label_generic)));
        OngoingActivityChipModel.Content.IconOnly iconOnly = OngoingActivityChipModel.Content.IconOnly.INSTANCE;
        ColorsModel.SharingColor sharingColor = ColorsModel.SharingColor.INSTANCE;
        OplusOngoingActivityChipViewModel.Companion companion = OplusOngoingActivityChipViewModel.Companion;
        ShareToAppChipViewModel$$ExternalSyntheticLambda2 shareToAppChipViewModel$$ExternalSyntheticLambda2 = new ShareToAppChipViewModel$$ExternalSyntheticLambda2(0);
        shareToAppChipViewModel$$ExternalSyntheticLambda2.f$0 = shareToAppChipViewModel;
        shareToAppChipViewModel$$ExternalSyntheticLambda2.f$1 = projecting;
        VarHandle.storeStoreFence();
        OngoingActivityChipModel.Active active = new OngoingActivityChipModel.Active(KEY, null, false, null, true, singleColorIcon, iconOnly, sharingColor, new OngoingActivityChipModel.ClickBehavior.ExpandAction(companion.createOplusDialogLaunchOnClickCallback(shareToAppChipViewModel$$ExternalSyntheticLambda2, shareToAppChipViewModel.oplusChipBackgroundAnimator, DIALOG_CUJ_AUDIO_ONLY, KEY, shareToAppChipViewModel.instanceId, shareToAppChipViewModel.uiEventLogger, shareToAppChipViewModel.logger, TAG)), null, false, shareToAppChipViewModel.instanceId, 7692);
        active.setChipCardModel(shareToAppChipViewModel.chipCardModelFactory.endGenericShareToApp(projecting, new ShareToAppChipViewModel$createIconOnlyShareToAppChip$2$1(1, shareToAppChipViewModel, ShareToAppChipViewModel.class, "stopProjectingFromDialog", "stopProjectingFromDialog(Ljava/lang/String;)V", 0)));
        return active;
    }

    public static final OngoingActivityChipModel.Active access$createShareScreenToAppChip(ShareToAppChipViewModel shareToAppChipViewModel, ProjectionChipModel.Projecting projecting) {
        OngoingActivityChipModel.ChipIcon.SingleColorIcon singleColorIcon = new OngoingActivityChipModel.ChipIcon.SingleColorIcon(new Icon.Resource(R.drawable.ic_present_to_all, new ContentDescription.Resource(R.string.share_to_app_chip_accessibility_label)));
        ((SystemClockImpl) shareToAppChipViewModel.systemClock).getClass();
        OngoingActivityChipModel.Content.Timer timer = new OngoingActivityChipModel.Content.Timer(new Chronometer.Running(new EventTime.ElapsedRealtime(android.os.SystemClock.elapsedRealtime()), false), shareToAppChipViewModel.systemClock);
        ColorsModel.SharingColor sharingColor = ColorsModel.SharingColor.INSTANCE;
        OplusOngoingActivityChipViewModel.Companion companion = OplusOngoingActivityChipViewModel.Companion;
        ShareToAppChipViewModel$$ExternalSyntheticLambda2 shareToAppChipViewModel$$ExternalSyntheticLambda2 = new ShareToAppChipViewModel$$ExternalSyntheticLambda2(1);
        shareToAppChipViewModel$$ExternalSyntheticLambda2.f$0 = shareToAppChipViewModel;
        shareToAppChipViewModel$$ExternalSyntheticLambda2.f$1 = projecting;
        VarHandle.storeStoreFence();
        String str = KEY;
        String str2 = null;
        boolean z = false;
        boolean z2 = true;
        OngoingActivityChipModel.TransitionManager transitionManager = null;
        OngoingActivityChipModel.Active active = new OngoingActivityChipModel.Active(str, str2, z, projecting.getProjectionState().getHostPackage(), z2, singleColorIcon, timer, sharingColor, new OngoingActivityChipModel.ClickBehavior.ExpandAction(companion.createOplusDialogLaunchOnClickCallback(shareToAppChipViewModel$$ExternalSyntheticLambda2, shareToAppChipViewModel.oplusChipBackgroundAnimator, DIALOG_CUJ, KEY, shareToAppChipViewModel.instanceId, shareToAppChipViewModel.uiEventLogger, shareToAppChipViewModel.logger, TAG)), transitionManager, false, shareToAppChipViewModel.instanceId, 7684);
        active.setChipCardModel(shareToAppChipViewModel.chipCardModelFactory.endShareScreenToApp(projecting, new ShareToAppChipViewModel$createShareScreenToAppChip$2$1(1, shareToAppChipViewModel, ShareToAppChipViewModel.class, "stopProjectingFromDialog", "stopProjectingFromDialog(Ljava/lang/String;)V", 0)));
        return active;
    }

    public static final MediaProjectionStopDialogModel.Shown access$createShareScreenToAppStopDialog(ShareToAppChipViewModel shareToAppChipViewModel, ProjectionChipModel.Projecting projecting) {
        return new MediaProjectionStopDialogModel.Shown(shareToAppChipViewModel.createShareScreenToAppDialogDelegate(shareToAppChipViewModel.context, projecting), new ShareToAppChipViewModel$createShareScreenToAppStopDialog$1(0, shareToAppChipViewModel, ShareToAppChipViewModel.class, "onStopDialogDismissed", "onStopDialogDismissed()V", 0));
    }

    public static final void access$onStopDialogDismissed(ShareToAppChipViewModel shareToAppChipViewModel) {
        LogBuffer logBuffer = shareToAppChipViewModel.logger;
        String str = TAG;
        LogLevel logLevel = LogLevel.INFO;
        ShareToAppChipViewModel$$ExternalSyntheticLambda0 shareToAppChipViewModel$$ExternalSyntheticLambda0 = new ShareToAppChipViewModel$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            logBuffer.commit(logBuffer.obtain(str, logLevel, shareToAppChipViewModel$$ExternalSyntheticLambda0, null));
        }
        shareToAppChipViewModel._stopDialogToShow.setValue(MediaProjectionStopDialogModel.Hidden.INSTANCE);
    }

    public static final void access$stopProjectingFromDialog(ShareToAppChipViewModel shareToAppChipViewModel, String str) {
        LogBuffer logBuffer = shareToAppChipViewModel.logger;
        String str2 = TAG;
        LogLevel logLevel = LogLevel.INFO;
        ShareToAppChipViewModel$$ExternalSyntheticLambda0 shareToAppChipViewModel$$ExternalSyntheticLambda0 = new ShareToAppChipViewModel$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            logBuffer.commit(logBuffer.obtain(str2, logLevel, shareToAppChipViewModel$$ExternalSyntheticLambda0, null));
        }
        shareToAppChipViewModel.chipTransitionHelper.onActivityStoppedFromDialog();
        if (str == null || str.length() == 0) {
            shareToAppChipViewModel.mediaProjectionChipInteractor.stopProjecting();
        } else {
            shareToAppChipViewModel.mediaProjectionChipInteractor.stopProjectingByPackage(str);
        }
    }

    public final EndGenericShareToAppDialogDelegate createGenericShareToAppDialogDelegate(Context context, ProjectionChipModel.Projecting projecting) {
        return new EndGenericShareToAppDialogDelegate(this.endMediaProjectionDialogHelper, this.oplusEndMediaProjectionDialogHelper, context, new AnonymousClass1(1, this, ShareToAppChipViewModel.class, "stopProjectingFromDialog", "stopProjectingFromDialog(Ljava/lang/String;)V", 0), projecting);
    }

    public final EndShareScreenToAppDialogDelegate createShareScreenToAppDialogDelegate(Context context, ProjectionChipModel.Projecting projecting) {
        return new EndShareScreenToAppDialogDelegate(this.endMediaProjectionDialogHelper, this.oplusEndMediaProjectionDialogHelper, context, new C16261(1, this, ShareToAppChipViewModel.class, "stopProjectingFromDialog", "stopProjectingFromDialog(Ljava/lang/String;)V", 0), projecting);
    }

    @Override // com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipViewModel
    public StateFlow getChip() {
        return this.chip;
    }

    public final StateFlow getStopDialogToShow() {
        return this.stopDialogToShow;
    }

    public final void onRecordingStoppedFromDialog() {
        this.chipTransitionHelper.onActivityStoppedFromDialog();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.scope, null, null, new C16271(null), 3);
    }
}
