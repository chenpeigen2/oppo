package com.android.systemui.volume.panel.component.volume.ui.viewmodel;

import com.android.systemui.volume.panel.component.volume.domain.model.SliderType;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class AudioVolumeComponentViewModel$sliderViewModels$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ AudioVolumeComponentViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.volume.ui.viewmodel.AudioVolumeComponentViewModel$sliderViewModels$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ FlowCollector $$this$transformLatest;
        final /* synthetic */ List<SliderType> $sliderTypes;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ AudioVolumeComponentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List list, FlowCollector flowCollector, AudioVolumeComponentViewModel audioVolumeComponentViewModel, Continuation continuation) {
            super(2, continuation);
            this.$sliderTypes = list;
            this.$$this$transformLatest = flowCollector;
            this.this$0 = audioVolumeComponentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$sliderTypes, this.$$this$transformLatest, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SliderViewModel sliderViewModelCreate;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<SliderType> list = this.$sliderTypes;
                AudioVolumeComponentViewModel audioVolumeComponentViewModel = this.this$0;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (SliderType sliderType : list) {
                    if (sliderType instanceof SliderType.Stream) {
                        sliderViewModelCreate = audioVolumeComponentViewModel.streamSliderViewModelFactory.create(new AudioStreamSliderViewModel.FactoryAudioStreamWrapper(((SliderType.Stream) sliderType).m6949getStream2ffMKO0()), coroutineScope);
                    } else if (sliderType instanceof SliderType.MediaDeviceCast) {
                        sliderViewModelCreate = audioVolumeComponentViewModel.castVolumeSliderViewModelFactory.create(((SliderType.MediaDeviceCast) sliderType).getSession(), coroutineScope);
                    } else {
                        if (!(sliderType instanceof SliderType.AudioSharingStream)) {
                            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                            return null;
                        }
                        sliderViewModelCreate = audioVolumeComponentViewModel.audioSharingStreamSliderViewModelFactory.create(coroutineScope);
                    }
                    arrayList.add(sliderViewModelCreate);
                }
                FlowCollector flowCollector = this.$$this$transformLatest;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.label = 1;
                if (flowCollector.emit(arrayList, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioVolumeComponentViewModel$sliderViewModels$1(AudioVolumeComponentViewModel audioVolumeComponentViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = audioVolumeComponentViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AudioVolumeComponentViewModel$sliderViewModels$1 audioVolumeComponentViewModel$sliderViewModels$1 = new AudioVolumeComponentViewModel$sliderViewModels$1(this.this$0, (Continuation) obj3);
        audioVolumeComponentViewModel$sliderViewModels$1.L$0 = (FlowCollector) obj;
        audioVolumeComponentViewModel$sliderViewModels$1.L$1 = (List) obj2;
        return audioVolumeComponentViewModel$sliderViewModels$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        List list = (List) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(list, flowCollector, this.this$0, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(list);
            this.label = 1;
            if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
