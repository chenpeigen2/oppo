package com.android.systemui.volume.dialog.ringer.ui.viewmodel;

import android.content.Context;
import android.media.AudioAttributes;
import android.os.VibrationEffect;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.notification.domain.interactor.NotificationsSoundPolicyInteractor;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.settingslib.volume.shared.model.RingerMode;
import com.android.systemui.R;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.systemui.volume.Events;
import com.android.systemui.volume.dialog.domain.interactor.ExpandedAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor;
import com.android.systemui.volume.dialog.ringer.domain.VolumeDialogRingerInteractor;
import com.android.systemui.volume.dialog.ringer.shared.model.VolumeDialogRingerModel;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerDrawerState;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerViewModelState;
import com.android.systemui.volume.dialog.shared.VolumeDialogLogger;
import com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogRingerDrawerViewModel {
    private final Context applicationContext;
    private final CoroutineDispatcher backgroundDispatcher;
    private final CoroutineScope coroutineScope;
    private final MutableStateFlow drawerState;
    private final ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor;
    public long lastClickTime;
    public int level;
    public int levelMax;
    private final StateFlow orientation;
    private final VolumeDialogRingerInteractor ringerInteractor;
    private final StateFlow ringerViewModel;
    public final AudioAttributes sonificiationVibrationAttributes;
    private final SystemClock systemClock;
    private final UiEventLogger uiEventLogger;
    private final VibratorHelper vibrator;
    private final VolumeDialogVisibilityInteractor visibilityInteractor;
    private final VolumeDialogLogger volumeDialogLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = VolumeDialogRingerDrawerViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((RingerViewModelState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            RingerViewModelState ringerViewModelState = (RingerViewModelState) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (ringerViewModelState instanceof RingerViewModelState.Available) {
                VolumeDialogLogger volumeDialogLogger = VolumeDialogRingerDrawerViewModel.this.volumeDialogLogger;
                List<RingerButtonViewModel> availableButtons = ((RingerViewModelState.Available) ringerViewModelState).getUiModel().getAvailableButtons();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(availableButtons, 10));
                Iterator<T> it = availableButtons.iterator();
                while (it.hasNext()) {
                    arrayList.add(RingerMode.m5399boximpl(((RingerButtonViewModel) it.next()).m6908getRingerModeEBv56Hg()));
                }
                volumeDialogLogger.onRingerDrawerAvailable(arrayList);
            } else {
                if (!(ringerViewModelState instanceof RingerViewModelState.Unavailable)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                VolumeDialogRingerDrawerViewModel.this.volumeDialogLogger.onRingerDrawerUnavailable();
            }
            return Unit.INSTANCE;
        }
    }

    public VolumeDialogRingerDrawerViewModel(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, NotificationsSoundPolicyInteractor notificationsSoundPolicyInteractor, VolumeDialogRingerInteractor volumeDialogRingerInteractor, VibratorHelper vibratorHelper, VolumeDialogLogger volumeDialogLogger, VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor, ConfigurationController configurationController, UiEventLogger uiEventLogger, SystemClock systemClock, ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor) {
        this.applicationContext = context;
        this.coroutineScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.ringerInteractor = volumeDialogRingerInteractor;
        this.vibrator = vibratorHelper;
        this.volumeDialogLogger = volumeDialogLogger;
        this.visibilityInteractor = volumeDialogVisibilityInteractor;
        this.uiEventLogger = uiEventLogger;
        this.systemClock = systemClock;
        this.expandedAudioTileDetailsFeatureInteractor = expandedAudioTileDetailsFeatureInteractor;
        expandedAudioTileDetailsFeatureInteractor.getClass();
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(RingerDrawerState.Initial.Companion);
        this.drawerState = MutableStateFlow;
        Flow onConfigChanged = ConfigurationControllerExtKt.getOnConfigChanged(configurationController);
        VolumeDialogRingerDrawerViewModel$special$$inlined$map$1 volumeDialogRingerDrawerViewModel$special$$inlined$map$1 = new VolumeDialogRingerDrawerViewModel$special$$inlined$map$1();
        volumeDialogRingerDrawerViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = onConfigChanged;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(volumeDialogRingerDrawerViewModel$special$$inlined$map$1, coroutineScope, companion.getEagerly(), Integer.valueOf(context.getResources().getConfiguration().orientation));
        this.orientation = stateFlowStateIn;
        AudioStream.m5395constructorimpl(2);
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(FlowKt.flowOn(FlowKt.combine(notificationsSoundPolicyInteractor.m5375isZenMutedtLTdkI8(2), volumeDialogRingerInteractor.getRingerModel(), MutableStateFlow, stateFlowStateIn, new VolumeDialogRingerDrawerViewModel$ringerViewModel$1(this, null)), coroutineDispatcher), coroutineScope, companion.getEagerly(), RingerViewModelState.Unavailable.INSTANCE);
        this.ringerViewModel = stateFlowStateIn2;
        this.level = -1;
        this.levelMax = -1;
        this.sonificiationVibrationAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(13).build();
        FlowKt.launchIn(FlowKt.onEach(stateFlowStateIn2, new AnonymousClass1(null)), coroutineScope);
    }

    public static final RingerViewModelState access$toViewModel(VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel, VolumeDialogRingerModel volumeDialogRingerModel, RingerDrawerState ringerDrawerState, boolean z, int i) {
        volumeDialogRingerDrawerViewModel.getClass();
        int iIndexOf = volumeDialogRingerModel.getAvailableModes().indexOf(RingerMode.m5399boximpl(volumeDialogRingerModel.m6906getCurrentRingerModeEBv56Hg()));
        if (iIndexOf == -1) {
            volumeDialogRingerDrawerViewModel.volumeDialogLogger.m6916onCurrentRingerModeIsUnsupportedyMlYaZY(volumeDialogRingerModel.m6906getCurrentRingerModeEBv56Hg());
        }
        if (iIndexOf == -1 || volumeDialogRingerModel.isSingleVolume) {
            return RingerViewModelState.Unavailable.INSTANCE;
        }
        RingerButtonViewModel ringerButtonViewModelM6914toButtonViewModelL0tBgz0 = m6914toButtonViewModelL0tBgz0(volumeDialogRingerModel, volumeDialogRingerModel.m6906getCurrentRingerModeEBv56Hg(), z, true);
        if (ringerButtonViewModelM6914toButtonViewModelL0tBgz0 == null) {
            return RingerViewModelState.Unavailable.INSTANCE;
        }
        List<RingerMode> availableModes = volumeDialogRingerModel.getAvailableModes();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = availableModes.iterator();
        while (it.hasNext()) {
            RingerButtonViewModel ringerButtonViewModelM6914toButtonViewModelL0tBgz02 = m6914toButtonViewModelL0tBgz0(volumeDialogRingerModel, ((RingerMode) it.next()).value, z, false);
            if (ringerButtonViewModelM6914toButtonViewModelL0tBgz02 != null) {
                arrayList.add(ringerButtonViewModelM6914toButtonViewModelL0tBgz02);
            }
        }
        return new RingerViewModelState.Available(new RingerViewModel(arrayList, iIndexOf, ringerButtonViewModelM6914toButtonViewModelL0tBgz0, ringerDrawerState), i);
    }

    /* renamed from: toButtonViewModel-L0tBgz0, reason: not valid java name */
    public static RingerButtonViewModel m6914toButtonViewModelL0tBgz0(VolumeDialogRingerModel volumeDialogRingerModel, int i, boolean z, boolean z2) {
        int i2 = R.string.volume_ringer_hint_mute;
        int i3 = R.drawable.ic_notifications_off;
        int i4 = R.string.volume_ringer_hint_unmute;
        if (i == 0) {
            if (z2) {
                i2 = R.string.volume_ringer_status_silent;
            }
            return new RingerButtonViewModel(R.drawable.ic_notifications_off, i2, R.string.volume_ringer_hint_unmute, i);
        }
        if (i == 1) {
            return new RingerButtonViewModel(R.drawable.ic_mobile_vibrate, z2 ? R.string.volume_ringer_status_vibrate : R.string.volume_ringer_hint_vibrate, R.string.volume_ringer_hint_vibrate, i);
        }
        if (i != 2) {
            return null;
        }
        boolean z3 = volumeDialogRingerModel.isMuted;
        int i5 = R.string.volume_ringer_status_normal;
        if (z3 && !z) {
            if (!z2) {
                i3 = R.drawable.ic_notifications_active;
            }
            if (!z2) {
                i5 = R.string.volume_ringer_hint_unmute;
            }
            return new RingerButtonViewModel(i3, i5, R.string.volume_ringer_hint_unmute, i);
        }
        List<RingerMode> availableModes = volumeDialogRingerModel.getAvailableModes();
        RingerMode.m5400constructorimpl(1);
        if (availableModes.contains(RingerMode.m5399boximpl(1))) {
            if (z2) {
                i4 = R.string.volume_ringer_status_normal;
            }
            return new RingerButtonViewModel(R.drawable.ic_notifications_active, i4, R.string.volume_ringer_hint_vibrate, i);
        }
        if (z2) {
            i4 = R.string.volume_ringer_status_normal;
        }
        return new RingerButtonViewModel(R.drawable.ic_notifications_active, i4, R.string.volume_ringer_hint_mute, i);
    }

    public final StateFlow getRingerViewModel() {
        return this.ringerViewModel;
    }

    public final boolean getShowBlur() {
        return false;
    }

    /* renamed from: onRingerButtonClicked-28s9KyU, reason: not valid java name */
    public final void m6915onRingerButtonClicked28s9KyU(int i, boolean z) {
        Object open;
        VibrationEffect vibrationEffect;
        ((SystemClockImpl) this.systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastClickTime < 400) {
            return;
        }
        this.lastClickTime = jCurrentTimeMillis;
        if ((this.drawerState.getValue() instanceof RingerDrawerState.Open) && !z) {
            Events.writeEvent(18, Integer.valueOf(i));
            this.volumeDialogLogger.m6917onRingerModeChangedyMlYaZY(i);
            VolumeDialogUiEvent volumeDialogUiEvent = null;
            if (i == 0) {
                vibrationEffect = VibrationEffect.get(0);
            } else if (i == 1 || i != 2) {
                vibrationEffect = VibrationEffect.get(1);
            } else {
                this.ringerInteractor.scheduleTouchFeedback();
                vibrationEffect = null;
            }
            if (vibrationEffect != null) {
                this.vibrator.vibrate(vibrationEffect, this.sonificiationVibrationAttributes);
            }
            BuildersKt.launch$default(this.coroutineScope, null, null, new VolumeDialogRingerDrawerViewModel$maybeShowToast$1(this, i, null), 3);
            this.ringerInteractor.m6904setRingerModeyMlYaZY(i);
            if (i == 0) {
                volumeDialogUiEvent = VolumeDialogUiEvent.RINGER_MODE_SILENT;
            } else if (i == 1) {
                volumeDialogUiEvent = VolumeDialogUiEvent.RINGER_MODE_VIBRATE;
            } else if (i == 2) {
                volumeDialogUiEvent = VolumeDialogUiEvent.RINGER_MODE_NORMAL;
            }
            if (volumeDialogUiEvent != null) {
                this.uiEventLogger.log(volumeDialogUiEvent);
            }
        }
        this.visibilityInteractor.resetDismissTimeout();
        MutableStateFlow mutableStateFlow = this.drawerState;
        RingerDrawerState ringerDrawerState = (RingerDrawerState) mutableStateFlow.getValue();
        if (ringerDrawerState instanceof RingerDrawerState.Initial) {
            open = new RingerDrawerState.Open(i);
        } else if (ringerDrawerState instanceof RingerDrawerState.Open) {
            open = new RingerDrawerState.Closed(i, ((RingerDrawerState.Open) this.drawerState.getValue()).m6913getModeEBv56Hg());
        } else {
            if (!(ringerDrawerState instanceof RingerDrawerState.Closed)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            open = new RingerDrawerState.Open(i);
        }
        mutableStateFlow.setValue(open);
    }
}
