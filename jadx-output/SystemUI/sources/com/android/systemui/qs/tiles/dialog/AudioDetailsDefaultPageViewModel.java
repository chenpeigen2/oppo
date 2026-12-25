package com.android.systemui.qs.tiles.dialog;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.qs.tiles.dialog.AudioDetailsViewModel;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogStateInteractor;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel;
import com.android.systemui.volume.panel.component.volume.domain.model.SliderType;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel;
import com.android.systemui.volume.panel.ui.composable.ComponentsFactory;
import com.android.systemui.volume.panel.ui.viewmodel.ComponentState;
import com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AudioDetailsDefaultPageViewModel extends HydratedActivatable implements AudioDetailsViewModel.ContentViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final MutableStateFlow _a11yVolumeSliderViewModel;
    private final StateFlow a11yVolumeSliderViewModel;
    private final AudioStreamSliderViewModel.Factory audioStreamSliderViewModelFactory;
    private final ReadOnlyProperty footerComponents$delegate;
    private final State volumeComponentsFactory$delegate;
    private final VolumeDialogStateInteractor volumeDialogStateInteractor;
    private final State volumePanelState$delegate;
    private final MutableState volumePanelViewModel$delegate;
    private final VolumePanelViewModel.Factory volumePanelViewModelFactory;
    private AudioStreamSliderViewModel volumeSliderViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        AudioDetailsDefaultPageViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.dialog.AudioDetailsDefaultPageViewModel$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AudioDetailsDefaultPageViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.dialog.AudioDetailsDefaultPageViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.tiles.dialog.AudioDetailsDefaultPageViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AudioDetailsDefaultPageViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AudioDetailsDefaultPageViewModel audioDetailsDefaultPageViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = audioDetailsDefaultPageViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                if (this.this$0.getVolumePanelViewModel() == null) {
                    AudioDetailsDefaultPageViewModel audioDetailsDefaultPageViewModel = this.this$0;
                    audioDetailsDefaultPageViewModel.setVolumePanelViewModel(audioDetailsDefaultPageViewModel.volumePanelViewModelFactory.create(coroutineScope));
                    AudioDetailsDefaultPageViewModel audioDetailsDefaultPageViewModel2 = this.this$0;
                    AudioStreamSliderViewModel.Factory factory = audioDetailsDefaultPageViewModel2.audioStreamSliderViewModelFactory;
                    AudioStream.m5395constructorimpl(3);
                    audioDetailsDefaultPageViewModel2.setVolumeSliderViewModel(factory.create(new AudioStreamSliderViewModel.FactoryAudioStreamWrapper(new SliderType.Stream(3).m6949getStream2ffMKO0()), coroutineScope));
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.tiles.dialog.AudioDetailsDefaultPageViewModel$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ CoroutineScope $$this$coroutineScope;
            final /* synthetic */ Ref$ObjectRef<Job> $job;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AudioDetailsDefaultPageViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.qs.tiles.dialog.AudioDetailsDefaultPageViewModel$onActivated$2$3$1, reason: invalid class name */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                private /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ AudioDetailsDefaultPageViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(AudioDetailsDefaultPageViewModel audioDetailsDefaultPageViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = audioDetailsDefaultPageViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = this.this$0._a11yVolumeSliderViewModel;
                    AudioStreamSliderViewModel.Factory factory = this.this$0.audioStreamSliderViewModelFactory;
                    AudioStream.m5395constructorimpl(10);
                    mutableStateFlow.setValue(factory.create(new AudioStreamSliderViewModel.FactoryAudioStreamWrapper(10), coroutineScope));
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope, AudioDetailsDefaultPageViewModel audioDetailsDefaultPageViewModel, Continuation continuation) {
                super(2, continuation);
                this.$job = ref$ObjectRef;
                this.$$this$coroutineScope = coroutineScope;
                this.this$0 = audioDetailsDefaultPageViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$job, this.$$this$coroutineScope, this.this$0, continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((VolumeDialogStateModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference failed for: r3v7, types: [T, kotlinx.coroutines.Job] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                VolumeDialogStateModel volumeDialogStateModel = (VolumeDialogStateModel) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                Job job = this.$job.element;
                if (job != null) {
                    Job.Key key = Job.Key;
                    job.cancel(null);
                }
                if (volumeDialogStateModel.getShouldShowA11ySlider()) {
                    this.$job.element = BuildersKt.launch$default(this.$$this$coroutineScope, null, null, new AnonymousClass1(this.this$0, null), 3);
                } else {
                    this.this$0._a11yVolumeSliderViewModel.setValue(null);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = AudioDetailsDefaultPageViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(AudioDetailsDefaultPageViewModel.this, null), 3);
            return FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChangedBy(AudioDetailsDefaultPageViewModel.this.volumeDialogStateInteractor.getVolumeDialogState(), new AudioDetailsDefaultPageViewModel$onActivated$2$$ExternalSyntheticLambda0()), new AnonymousClass3(new Ref$ObjectRef(), coroutineScope, AudioDetailsDefaultPageViewModel.this, null)), coroutineScope);
        }
    }

    /* renamed from: $r8$lambda$7nntEA7nzWuxQ_P9bW-xbddFzQ8, reason: not valid java name */
    public static ComponentsFactory m6526$r8$lambda$7nntEA7nzWuxQ_P9bWxbddFzQ8(AudioDetailsDefaultPageViewModel audioDetailsDefaultPageViewModel) {
        VolumePanelViewModel volumePanelViewModel = audioDetailsDefaultPageViewModel.getVolumePanelViewModel();
        if (volumePanelViewModel != null) {
            return volumePanelViewModel.getComponentsFactory();
        }
        return null;
    }

    public static StateFlow $r8$lambda$os38v51WgYNUmZb1wwF7jLNOaaU(AudioDetailsDefaultPageViewModel audioDetailsDefaultPageViewModel) {
        VolumePanelViewModel volumePanelViewModel = audioDetailsDefaultPageViewModel.getVolumePanelViewModel();
        if (volumePanelViewModel != null) {
            return volumePanelViewModel.getVolumePanelState();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AudioDetailsDefaultPageViewModel.class, "footerComponents", "getFooterComponents()Ljava/util/List;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public AudioDetailsDefaultPageViewModel(VolumePanelViewModel.Factory factory, AudioStreamSliderViewModel.Factory factory2, VolumeDialogStateInteractor volumeDialogStateInteractor) {
        super(3, null, false);
        this.volumePanelViewModelFactory = factory;
        this.audioStreamSliderViewModelFactory = factory2;
        this.volumeDialogStateInteractor = volumeDialogStateInteractor;
        this.volumePanelViewModel$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        AudioDetailsDefaultPageViewModel$$ExternalSyntheticLambda0 audioDetailsDefaultPageViewModel$$ExternalSyntheticLambda0 = new AudioDetailsDefaultPageViewModel$$ExternalSyntheticLambda0(0);
        audioDetailsDefaultPageViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowTransformLatest = FlowKt.transformLatest(SnapshotStateKt.snapshotFlow(audioDetailsDefaultPageViewModel$$ExternalSyntheticLambda0), new AudioDetailsDefaultPageViewModel$special$$inlined$flatMapLatest$1(3, null));
        AudioDetailsDefaultPageViewModel$special$$inlined$map$1 audioDetailsDefaultPageViewModel$special$$inlined$map$1 = new AudioDetailsDefaultPageViewModel$special$$inlined$map$1();
        audioDetailsDefaultPageViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransformLatest;
        VarHandle.storeStoreFence();
        this.footerComponents$delegate = hydratedStateOf(audioDetailsDefaultPageViewModel$special$$inlined$map$1, (AudioDetailsDefaultPageViewModel$special$$inlined$map$1) null).provideDelegate(this, $$delegatedProperties[0]);
        AudioDetailsDefaultPageViewModel$$ExternalSyntheticLambda0 audioDetailsDefaultPageViewModel$$ExternalSyntheticLambda02 = new AudioDetailsDefaultPageViewModel$$ExternalSyntheticLambda0(1);
        audioDetailsDefaultPageViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.volumeComponentsFactory$delegate = SnapshotStateKt.derivedStateOf(audioDetailsDefaultPageViewModel$$ExternalSyntheticLambda02);
        AudioDetailsDefaultPageViewModel$$ExternalSyntheticLambda0 audioDetailsDefaultPageViewModel$$ExternalSyntheticLambda03 = new AudioDetailsDefaultPageViewModel$$ExternalSyntheticLambda0(2);
        audioDetailsDefaultPageViewModel$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.volumePanelState$delegate = SnapshotStateKt.derivedStateOf(audioDetailsDefaultPageViewModel$$ExternalSyntheticLambda03);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._a11yVolumeSliderViewModel = MutableStateFlow;
        this.a11yVolumeSliderViewModel = FlowKt.asStateFlow(MutableStateFlow);
    }

    public static /* synthetic */ void getFooterComponents$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VolumePanelViewModel getVolumePanelViewModel() {
        return (VolumePanelViewModel) this.volumePanelViewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVolumePanelViewModel(VolumePanelViewModel volumePanelViewModel) {
        this.volumePanelViewModel$delegate.setValue(volumePanelViewModel);
    }

    public final StateFlow getA11yVolumeSliderViewModel() {
        return this.a11yVolumeSliderViewModel;
    }

    public final List<ComponentState> getFooterComponents() {
        return (List) this.footerComponents$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ComponentsFactory getVolumeComponentsFactory() {
        return (ComponentsFactory) this.volumeComponentsFactory$delegate.getValue();
    }

    public final StateFlow getVolumePanelState() {
        return (StateFlow) this.volumePanelState$delegate.getValue();
    }

    public final AudioStreamSliderViewModel getVolumeSliderViewModel() {
        return this.volumeSliderViewModel;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (kotlinx.coroutines.DelayKt.awaitCancellation(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.qs.tiles.dialog.AudioDetailsDefaultPageViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.qs.tiles.dialog.AudioDetailsDefaultPageViewModel$onActivated$1 r0 = (com.android.systemui.qs.tiles.dialog.AudioDetailsDefaultPageViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.tiles.dialog.AudioDetailsDefaultPageViewModel$onActivated$1 r0 = new com.android.systemui.qs.tiles.dialog.AudioDetailsDefaultPageViewModel$onActivated$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 == r4) goto L2f
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L2f:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L51
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L48
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.qs.tiles.dialog.AudioDetailsDefaultPageViewModel$onActivated$2 r7 = new com.android.systemui.qs.tiles.dialog.AudioDetailsDefaultPageViewModel$onActivated$2
            r7.<init>(r3)
            r0.label = r5
            java.lang.Object r6 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r7, r0)
            if (r6 != r1) goto L48
            goto L50
        L48:
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            if (r6 != r1) goto L51
        L50:
            return r1
        L51:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.dialog.AudioDetailsDefaultPageViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setVolumeSliderViewModel(AudioStreamSliderViewModel audioStreamSliderViewModel) {
        this.volumeSliderViewModel = audioStreamSliderViewModel;
    }
}
