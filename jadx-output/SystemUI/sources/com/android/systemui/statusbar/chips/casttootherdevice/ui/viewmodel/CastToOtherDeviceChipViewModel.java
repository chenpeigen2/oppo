package com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel;

import android.content.Context;
import com.android.internal.logging.InstanceId;
import com.android.systemui.R;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.chips.StatusBarChipLogTags;
import com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor;
import com.android.systemui.statusbar.chips.casttootherdevice.ui.view.EndCastScreenToOtherDeviceDialogDelegate;
import com.android.systemui.statusbar.chips.casttootherdevice.ui.view.EndGenericCastToOtherDeviceDialogDelegate;
import com.android.systemui.statusbar.chips.mediaprojection.domain.interactor.MediaProjectionChipInteractor;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel;
import com.android.systemui.statusbar.chips.mediaprojection.ui.view.EndMediaProjectionDialogHelper;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CastToOtherDeviceChipViewModel implements OngoingActivityChipViewModel, OplusOngoingActivityChipViewModel {
    public static final String KEY = "CastToOtherDevice";
    private final StateFlow chip;
    private final ChipCardModelFactory chipCardModelFactory;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final EndMediaProjectionDialogHelper endMediaProjectionDialogHelper;
    private final ChipTransitionHelper hideChipDuringDialogTransitionHelper;
    private final InstanceId instanceId;
    private final StateFlow internalChip;
    private final LogBuffer logger;
    private final MediaProjectionChipInteractor mediaProjectionChipInteractor;
    private final MediaRouterChipInteractor mediaRouterChipInteractor;
    private final OplusChipBackgroundAnimator oplusChipBackgroundAnimator;
    private final OplusEndMediaProjectionDialogHelper oplusEndMediaProjectionDialogHelper;
    private final StateFlow projectionChip;
    private final StateFlow routerChip;
    private final CoroutineScope scope;
    private final SystemClock systemClock;
    private final StatusBarChipsUiEventLogger uiEventLogger;
    public static final Companion Companion = new Companion();
    private static final DialogCuj DIALOG_CUJ = new DialogCuj(AFConstants.ACTION_DEVICE_ERROR, "Cast to other device");
    private static final DialogCuj DIALOG_CUJ_AUDIO_ONLY = new DialogCuj(AFConstants.ACTION_DEVICE_ERROR, "Cast to other device audio only");
    private static final String TAG = StatusBarChipLogTags.INSTANCE.pad("CastToOtherVM");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getCAST_TO_OTHER_DEVICE_ICON() {
            Companion companion = CastToOtherDeviceChipViewModel.Companion;
            return R.drawable.ic_cast_connected;
        }
    }

    /* renamed from: $r8$lambda$fta-icTsuIOWqaGA39oTZiLrRU8, reason: not valid java name */
    public static EndCastScreenToOtherDeviceDialogDelegate m6712$r8$lambda$ftaicTsuIOWqaGA39oTZiLrRU8(CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel, ProjectionChipModel.Projecting projecting, Context context) {
        return new EndCastScreenToOtherDeviceDialogDelegate(castToOtherDeviceChipViewModel.endMediaProjectionDialogHelper, castToOtherDeviceChipViewModel.oplusEndMediaProjectionDialogHelper, context, new CastToOtherDeviceChipViewModel$createCastScreenToOtherDeviceDialogDelegate$1(1, castToOtherDeviceChipViewModel, CastToOtherDeviceChipViewModel.class, "stopProjectingFromDialog", "stopProjectingFromDialog(Ljava/lang/String;)V", 0), projecting);
    }

    /* renamed from: $r8$lambda$uEkxA0L08G-ezfspPxRqRK2pwDs, reason: not valid java name */
    public static EndGenericCastToOtherDeviceDialogDelegate m6713$r8$lambda$uEkxA0L08GezfspPxRqRK2pwDs(CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel, String str, String str2, Context context) {
        return new EndGenericCastToOtherDeviceDialogDelegate(castToOtherDeviceChipViewModel.endMediaProjectionDialogHelper, castToOtherDeviceChipViewModel.oplusEndMediaProjectionDialogHelper, str, context, str2, new CastToOtherDeviceChipViewModel$createGenericCastToOtherDeviceDialogDelegate$1(1, castToOtherDeviceChipViewModel, CastToOtherDeviceChipViewModel.class, "stopMediaRouterCastingFromDialog", "stopMediaRouterCastingFromDialog(Ljava/lang/String;)V", 0));
    }

    public CastToOtherDeviceChipViewModel(ChipCardModelFactory chipCardModelFactory, OplusChipBackgroundAnimator oplusChipBackgroundAnimator, OplusEndMediaProjectionDialogHelper oplusEndMediaProjectionDialogHelper, CoroutineScope coroutineScope, MediaProjectionChipInteractor mediaProjectionChipInteractor, MediaRouterChipInteractor mediaRouterChipInteractor, SystemClock systemClock, DialogTransitionAnimator dialogTransitionAnimator, EndMediaProjectionDialogHelper endMediaProjectionDialogHelper, LogBuffer logBuffer, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger) {
        this.chipCardModelFactory = chipCardModelFactory;
        this.oplusChipBackgroundAnimator = oplusChipBackgroundAnimator;
        this.oplusEndMediaProjectionDialogHelper = oplusEndMediaProjectionDialogHelper;
        this.scope = coroutineScope;
        this.mediaProjectionChipInteractor = mediaProjectionChipInteractor;
        this.mediaRouterChipInteractor = mediaRouterChipInteractor;
        this.systemClock = systemClock;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.endMediaProjectionDialogHelper = endMediaProjectionDialogHelper;
        this.logger = logBuffer;
        this.uiEventLogger = statusBarChipsUiEventLogger;
        this.instanceId = statusBarChipsUiEventLogger.createNewInstanceId();
        StateFlow projection = mediaProjectionChipInteractor.getProjection();
        CastToOtherDeviceChipViewModel$special$$inlined$map$1 castToOtherDeviceChipViewModel$special$$inlined$map$1 = new CastToOtherDeviceChipViewModel$special$$inlined$map$1(0);
        castToOtherDeviceChipViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = projection;
        castToOtherDeviceChipViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(castToOtherDeviceChipViewModel$special$$inlined$map$1, coroutineScope, companion.getLazily(), new OngoingActivityChipModel.Inactive(3));
        this.projectionChip = stateFlowStateIn;
        StateFlow mediaRouterCastingState = mediaRouterChipInteractor.getMediaRouterCastingState();
        CastToOtherDeviceChipViewModel$special$$inlined$map$1 castToOtherDeviceChipViewModel$special$$inlined$map$12 = new CastToOtherDeviceChipViewModel$special$$inlined$map$1(1);
        castToOtherDeviceChipViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = mediaRouterCastingState;
        castToOtherDeviceChipViewModel$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(castToOtherDeviceChipViewModel$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new OngoingActivityChipModel.Inactive(3));
        this.routerChip = stateFlowStateIn2;
        StateFlow stateFlowStateIn3 = FlowKt.stateIn(FlowKt.combine(stateFlowStateIn, stateFlowStateIn2, new CastToOtherDeviceChipViewModel$internalChip$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new OngoingActivityChipModel.Inactive(3));
        this.internalChip = stateFlowStateIn3;
        ChipTransitionHelper chipTransitionHelper = new ChipTransitionHelper(coroutineScope);
        this.hideChipDuringDialogTransitionHelper = chipTransitionHelper;
        this.chip = chipTransitionHelper.createChipFlow(stateFlowStateIn3);
    }

    public static final OngoingActivityChipModel.Active access$createCastScreenToOtherDeviceChip(CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel, ProjectionChipModel.Projecting projecting) {
        OngoingActivityChipModel.ChipIcon.SingleColorIcon singleColorIcon = new OngoingActivityChipModel.ChipIcon.SingleColorIcon(new Icon.Resource(R.drawable.ic_cast_connected, new ContentDescription.Resource(R.string.cast_screen_to_other_device_chip_accessibility_label)));
        ((SystemClockImpl) castToOtherDeviceChipViewModel.systemClock).getClass();
        OngoingActivityChipModel.Content.Timer timer = new OngoingActivityChipModel.Content.Timer(new Chronometer.Running(new EventTime.ElapsedRealtime(android.os.SystemClock.elapsedRealtime()), false), castToOtherDeviceChipViewModel.systemClock);
        ColorsModel.CastingColor castingColor = ColorsModel.CastingColor.INSTANCE;
        OplusOngoingActivityChipViewModel.Companion companion = OplusOngoingActivityChipViewModel.Companion;
        CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda0 castToOtherDeviceChipViewModel$$ExternalSyntheticLambda0 = new CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda0();
        castToOtherDeviceChipViewModel$$ExternalSyntheticLambda0.f$0 = castToOtherDeviceChipViewModel;
        castToOtherDeviceChipViewModel$$ExternalSyntheticLambda0.f$1 = projecting;
        VarHandle.storeStoreFence();
        OngoingActivityChipModel.Active active = new OngoingActivityChipModel.Active(KEY, null, false, null, true, singleColorIcon, timer, castingColor, new OngoingActivityChipModel.ClickBehavior.ExpandAction(companion.createOplusDialogLaunchOnClickCallback(castToOtherDeviceChipViewModel$$ExternalSyntheticLambda0, castToOtherDeviceChipViewModel.oplusChipBackgroundAnimator, DIALOG_CUJ, KEY, castToOtherDeviceChipViewModel.instanceId, castToOtherDeviceChipViewModel.uiEventLogger, castToOtherDeviceChipViewModel.logger, TAG)), null, false, castToOtherDeviceChipViewModel.instanceId, 7692);
        active.setChipCardModel(castToOtherDeviceChipViewModel.chipCardModelFactory.endCastScreenToOtherDevice(projecting, new CastToOtherDeviceChipViewModel$createCastScreenToOtherDeviceChip$2$1(1, castToOtherDeviceChipViewModel, CastToOtherDeviceChipViewModel.class, "stopProjectingFromDialog", "stopProjectingFromDialog(Ljava/lang/String;)V", 0)));
        return active;
    }

    public static final OngoingActivityChipModel.Active access$createIconOnlyCastChip(CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel, String str, String str2) {
        OngoingActivityChipModel.ChipIcon.SingleColorIcon singleColorIcon = new OngoingActivityChipModel.ChipIcon.SingleColorIcon(new Icon.Resource(R.drawable.ic_cast_connected, new ContentDescription.Resource(R.string.accessibility_casting)));
        OngoingActivityChipModel.Content.IconOnly iconOnly = OngoingActivityChipModel.Content.IconOnly.INSTANCE;
        ColorsModel.CastingColor castingColor = ColorsModel.CastingColor.INSTANCE;
        OplusOngoingActivityChipViewModel.Companion companion = OplusOngoingActivityChipViewModel.Companion;
        CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda1 castToOtherDeviceChipViewModel$$ExternalSyntheticLambda1 = new CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda1();
        castToOtherDeviceChipViewModel$$ExternalSyntheticLambda1.f$0 = castToOtherDeviceChipViewModel;
        castToOtherDeviceChipViewModel$$ExternalSyntheticLambda1.f$1 = str;
        castToOtherDeviceChipViewModel$$ExternalSyntheticLambda1.f$2 = str2;
        VarHandle.storeStoreFence();
        OngoingActivityChipModel.Active active = new OngoingActivityChipModel.Active(KEY, null, false, null, true, singleColorIcon, iconOnly, castingColor, new OngoingActivityChipModel.ClickBehavior.ExpandAction(companion.createOplusDialogLaunchOnClickCallback(castToOtherDeviceChipViewModel$$ExternalSyntheticLambda1, castToOtherDeviceChipViewModel.oplusChipBackgroundAnimator, DIALOG_CUJ_AUDIO_ONLY, KEY, castToOtherDeviceChipViewModel.instanceId, castToOtherDeviceChipViewModel.uiEventLogger, castToOtherDeviceChipViewModel.logger, TAG)), null, false, castToOtherDeviceChipViewModel.instanceId, 7692);
        active.setChipCardModel(castToOtherDeviceChipViewModel.chipCardModelFactory.endGenericCastToOtherDevice(str, str2, new CastToOtherDeviceChipViewModel$createIconOnlyCastChip$2$1(1, castToOtherDeviceChipViewModel, CastToOtherDeviceChipViewModel.class, "stopMediaRouterCastingFromDialog", "stopMediaRouterCastingFromDialog(Ljava/lang/String;)V", 0)));
        return active;
    }

    public static final void access$stopMediaRouterCastingFromDialog(CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel, String str) {
        LogBuffer logBuffer = castToOtherDeviceChipViewModel.logger;
        String str2 = TAG;
        LogLevel logLevel = LogLevel.INFO;
        CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda2 castToOtherDeviceChipViewModel$$ExternalSyntheticLambda2 = new CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda2(0);
        castToOtherDeviceChipViewModel$$ExternalSyntheticLambda2.f$0 = str;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            logBuffer.commit(logBuffer.obtain(str2, logLevel, castToOtherDeviceChipViewModel$$ExternalSyntheticLambda2, null));
        }
        castToOtherDeviceChipViewModel.hideChipDuringDialogTransitionHelper.onActivityStoppedFromDialog();
        castToOtherDeviceChipViewModel.mediaRouterChipInteractor.stopCasting(str);
    }

    public static final void access$stopProjectingFromDialog(CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel, String str) {
        LogBuffer logBuffer = castToOtherDeviceChipViewModel.logger;
        String str2 = TAG;
        LogLevel logLevel = LogLevel.INFO;
        CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda2 castToOtherDeviceChipViewModel$$ExternalSyntheticLambda2 = new CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda2(1);
        castToOtherDeviceChipViewModel$$ExternalSyntheticLambda2.f$0 = str;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            logBuffer.commit(logBuffer.obtain(str2, logLevel, castToOtherDeviceChipViewModel$$ExternalSyntheticLambda2, null));
        }
        castToOtherDeviceChipViewModel.hideChipDuringDialogTransitionHelper.onActivityStoppedFromDialog();
        if (str == null || str.length() == 0) {
            castToOtherDeviceChipViewModel.mediaProjectionChipInteractor.stopProjecting();
        } else {
            castToOtherDeviceChipViewModel.mediaProjectionChipInteractor.stopProjectingByPackage(str);
        }
    }

    @Override // com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipViewModel
    public StateFlow getChip() {
        return this.chip;
    }
}
