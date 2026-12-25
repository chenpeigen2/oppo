package com.android.systemui.volume.panel.component.volume.ui.viewmodel;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.volume.domain.interactor.AudioModeInteractor;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaDeviceSessionInteractor;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor;
import com.android.systemui.volume.panel.component.volume.domain.interactor.AudioSlidersInteractor;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioSharingStreamSliderViewModel;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel;
import com.android.systemui.volume.panel.component.volume.ui.viewmodel.SlidersExpandableViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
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
public final class AudioVolumeComponentViewModel {
    private final AudioSharingStreamSliderViewModel.Factory audioSharingStreamSliderViewModelFactory;
    private final CastVolumeSliderViewModel.Factory castVolumeSliderViewModelFactory;
    private final Flow isActive;
    private final MutableStateFlow mutableIsExpanded = StateFlowKt.MutableStateFlow(null);
    private final Flow portraitExpandable;
    private final CoroutineScope scope;
    private final StateFlow sliderViewModels;
    private final AudioStreamSliderViewModel.Factory streamSliderViewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.volume.ui.viewmodel.AudioVolumeComponentViewModel$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = AudioVolumeComponentViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            AudioVolumeComponentViewModel.this.mutableIsExpanded.setValue(Boxing.boxBoolean(!z));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.volume.ui.viewmodel.AudioVolumeComponentViewModel$onExpandedChanged$1, reason: invalid class name and case insensitive filesystem */
    final class C17751 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isExpanded;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17751(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$isExpanded = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioVolumeComponentViewModel.this.new C17751(this.$isExpanded, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17751) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            AudioVolumeComponentViewModel.this.mutableIsExpanded.setValue(Boxing.boxBoolean(this.$isExpanded));
            return Unit.INSTANCE;
        }
    }

    public AudioVolumeComponentViewModel(CoroutineScope coroutineScope, MediaOutputInteractor mediaOutputInteractor, MediaDeviceSessionInteractor mediaDeviceSessionInteractor, AudioStreamSliderViewModel.Factory factory, CastVolumeSliderViewModel.Factory factory2, AudioSharingStreamSliderViewModel.Factory factory3, AudioModeInteractor audioModeInteractor, AudioSlidersInteractor audioSlidersInteractor) {
        this.scope = coroutineScope;
        this.streamSliderViewModelFactory = factory;
        this.castVolumeSliderViewModelFactory = factory2;
        this.audioSharingStreamSliderViewModelFactory = factory3;
        Flow flowCombine = FlowKt.combine(audioModeInteractor.isOngoingCall(), FlowKt.transformLatest(com.android.systemui.volume.panel.shared.model.ResultKt.filterData(mediaOutputInteractor.getDefaultActiveMediaSession()), new AudioVolumeComponentViewModel$special$$inlined$flatMapLatest$1(null, mediaDeviceSessionInteractor)), new AudioVolumeComponentViewModel$isActive$2(3, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowCombine, coroutineScope, companion.getEagerly(), null);
        this.isActive = stateFlowStateIn;
        this.portraitExpandable = FlowKt.stateIn(FlowKt.transformLatest(FlowKt.filterNotNull(stateFlowStateIn), new AudioVolumeComponentViewModel$special$$inlined$flatMapLatest$2(this, null)), coroutineScope, companion.getEagerly(), SlidersExpandableViewModel.Unavailable.INSTANCE);
        this.sliderViewModels = FlowKt.stateIn(FlowKt.transformLatest(audioSlidersInteractor.getVolumePanelSliders(), new AudioVolumeComponentViewModel$sliderViewModels$1(this, null)), coroutineScope, companion.getEagerly(), CollectionsKt__CollectionsKt.emptyList());
        FlowKt.launchIn(FlowKt.onEach(FlowKt.filterNotNull(stateFlowStateIn), new AnonymousClass1(null)), coroutineScope);
    }

    public final StateFlow getSliderViewModels() {
        return this.sliderViewModels;
    }

    public final Flow isExpandable(boolean z) {
        return z ? this.portraitExpandable : FlowKt.flowOf(SlidersExpandableViewModel.Fixed.INSTANCE);
    }

    public final void onExpandedChanged(boolean z) {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C17751(z, null), 7);
    }
}
