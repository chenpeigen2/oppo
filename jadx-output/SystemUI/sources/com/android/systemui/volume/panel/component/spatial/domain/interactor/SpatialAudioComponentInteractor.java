package com.android.systemui.volume.panel.component.spatial.domain.interactor;

import android.media.AudioDeviceAttributes;
import com.android.settingslib.media.domain.interactor.SpatializerInteractor;
import com.android.settingslib.volume.data.repository.AudioRepository;
import com.android.systemui.volume.domain.interactor.AudioOutputInteractor;
import com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel;
import com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SpatialAudioComponentInteractor {
    private final AudioRepository audioRepository;
    private final CoroutineContext backgroundCoroutineContext;
    private final MutableSharedFlow changes;
    private final CoroutineScope coroutineScope;
    private final StateFlow currentAudioDeviceAttributes;
    private final StateFlow isAvailable;
    private final StateFlow isEnabled;
    private final SpatializerInteractor spatializerInteractor;
    private static final Companion Companion = new Companion();
    private static final AudioDeviceAttributes builtinSpeaker = new AudioDeviceAttributes(2, 2, "");
    private static final Set<Integer> audioProfiles = SetsKt__SetsKt.setOf((Object[]) new Integer[]{2, 22, 21});

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Set<Integer> getAudioProfiles() {
            return SpatialAudioComponentInteractor.audioProfiles;
        }

        public final AudioDeviceAttributes getBuiltinSpeaker() {
            return SpatialAudioComponentInteractor.builtinSpeaker;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$isAvailable$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Unit unit = Unit.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(unit, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$isAvailable$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = SpatialAudioComponentInteractor.this.new AnonymousClass2((Continuation) obj3);
            anonymousClass2.L$0 = (AudioDeviceAttributes) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
        
            if (r6 == r1) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = r5.L$0
                android.media.AudioDeviceAttributes r0 = (android.media.AudioDeviceAttributes) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r5.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L21
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r6)
                goto L57
            L16:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L3a
            L21:
                kotlin.ResultKt.throwOnFailure(r6)
                if (r0 != 0) goto L29
                com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel$Unavailable r5 = com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel.Unavailable.INSTANCE
                return r5
            L29:
                com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor r6 = com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.this
                com.android.settingslib.media.domain.interactor.SpatializerInteractor r6 = com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.access$getSpatializerInteractor$p(r6)
                r5.L$0 = r0
                r5.label = r4
                java.lang.Object r6 = r6.isSpatialAudioAvailable(r0, r5)
                if (r6 != r1) goto L3a
                goto L56
            L3a:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 == 0) goto L65
                com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor r6 = com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.this
                com.android.settingslib.media.domain.interactor.SpatializerInteractor r6 = com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.access$getSpatializerInteractor$p(r6)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r5.L$0 = r2
                r5.label = r3
                java.lang.Object r6 = r6.isHeadTrackingAvailable(r0, r5)
                if (r6 != r1) goto L57
            L56:
                return r1
            L57:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r5 = r6.booleanValue()
                if (r5 == 0) goto L62
                com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel$HeadTracking r5 = com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel.HeadTracking.INSTANCE
                return r5
            L62:
                com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel$SpatialAudio$Companion r5 = com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel.SpatialAudio.Companion
                return r5
            L65:
                com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel$Unavailable r5 = com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel.Unavailable.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$isEnabled$1, reason: invalid class name and case insensitive filesystem */
    final class C17711 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C17711 c17711 = new C17711(2, continuation);
            c17711.L$0 = obj;
            return c17711;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17711) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Unit unit = Unit.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(unit, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$isEnabled$2, reason: invalid class name and case insensitive filesystem */
    final class C17722 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C17722(Continuation continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            C17722 c17722 = SpatialAudioComponentInteractor.this.new C17722((Continuation) obj4);
            c17722.L$0 = (AudioDeviceAttributes) obj2;
            c17722.L$1 = (SpatialAudioAvailabilityModel) obj3;
            return c17722.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
        
            if (r7 == r2) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                android.media.AudioDeviceAttributes r0 = (android.media.AudioDeviceAttributes) r0
                java.lang.Object r1 = r6.L$1
                com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel r1 = (com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel) r1
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r6.label
                r4 = 2
                r5 = 1
                if (r3 == 0) goto L25
                if (r3 == r5) goto L21
                if (r3 != r4) goto L1a
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6e
            L1a:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L21:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4b
            L25:
                kotlin.ResultKt.throwOnFailure(r7)
                boolean r7 = r1 instanceof com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel.Unavailable
                if (r7 == 0) goto L2f
                com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel$Disabled r6 = com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel.Disabled.INSTANCE
                return r6
            L2f:
                if (r0 != 0) goto L34
                com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel$Disabled r6 = com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel.Disabled.INSTANCE
                return r6
            L34:
                com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor r7 = com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.this
                com.android.settingslib.media.domain.interactor.SpatializerInteractor r7 = com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.access$getSpatializerInteractor$p(r7)
                r6.L$0 = r0
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r6.L$1 = r3
                r6.label = r5
                java.lang.Object r7 = r7.isSpatialAudioEnabled(r0, r6)
                if (r7 != r2) goto L4b
                goto L6d
            L4b:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L7c
                com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor r7 = com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.this
                com.android.settingslib.media.domain.interactor.SpatializerInteractor r7 = com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.access$getSpatializerInteractor$p(r7)
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r3
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r6.L$1 = r1
                r6.label = r4
                java.lang.Object r7 = r7.isHeadTrackingEnabled(r0, r6)
                if (r7 != r2) goto L6e
            L6d:
                return r2
            L6e:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r6 = r7.booleanValue()
                if (r6 == 0) goto L79
                com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel$HeadTrackingEnabled r6 = com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel.HeadTrackingEnabled.INSTANCE
                return r6
            L79:
                com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel$SpatialAudioEnabled$Companion r6 = com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel.SpatialAudioEnabled.Companion
                return r6
            L7c:
                com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel$Disabled r6 = com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel.Disabled.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.C17722.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$setEnabled$1, reason: invalid class name and case insensitive filesystem */
    final class C17731 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C17731(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SpatialAudioComponentInteractor.this.setEnabled(null, this);
        }
    }

    public SpatialAudioComponentInteractor(AudioOutputInteractor audioOutputInteractor, SpatializerInteractor spatializerInteractor, AudioRepository audioRepository, CoroutineContext coroutineContext, CoroutineScope coroutineScope) {
        this.spatializerInteractor = spatializerInteractor;
        this.audioRepository = audioRepository;
        this.backgroundCoroutineContext = coroutineContext;
        this.coroutineScope = coroutineScope;
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this.changes = mutableSharedFlowMutableSharedFlow$default;
        StateFlow currentAudioDevice = audioOutputInteractor.getCurrentAudioDevice();
        SpatialAudioComponentInteractor$special$$inlined$map$1 spatialAudioComponentInteractor$special$$inlined$map$1 = new SpatialAudioComponentInteractor$special$$inlined$map$1();
        spatialAudioComponentInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = currentAudioDevice;
        spatialAudioComponentInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(spatialAudioComponentInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), builtinSpeaker);
        this.currentAudioDeviceAttributes = stateFlowStateIn;
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(FlowKt.combine(stateFlowStateIn, FlowKt.onStart(mutableSharedFlowMutableSharedFlow$default, new AnonymousClass1(2, null)), new AnonymousClass2(null)), coroutineScope, companion.getEagerly(), SpatialAudioAvailabilityModel.Unavailable.INSTANCE);
        this.isAvailable = stateFlowStateIn2;
        this.isEnabled = FlowKt.stateIn(FlowKt.combine(FlowKt.onStart(mutableSharedFlowMutableSharedFlow$default, new C17711(2, null)), stateFlowStateIn, stateFlowStateIn2, new C17722(null)), coroutineScope, companion.getEagerly(), SpatialAudioEnabledModel.Unknown.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$getAudioDeviceAttributes(com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor r10, com.android.systemui.volume.domain.model.AudioOutputDevice r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.access$getAudioDeviceAttributes(com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor, com.android.systemui.volume.domain.model.AudioOutputDevice, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final StateFlow isAvailable() {
        return this.isAvailable;
    }

    public final StateFlow isEnabled() {
        return this.isEnabled;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a9, code lost:
    
        if (r7.emit(r9, r0) != r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setEnabled(com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.C17731
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$setEnabled$1 r0 = (com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.C17731) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$setEnabled$1 r0 = new com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$setEnabled$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L57
            if (r2 == r5) goto L4b
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L38
            java.lang.Object r7 = r0.L$1
            android.media.AudioDeviceAttributes r7 = (android.media.AudioDeviceAttributes) r7
            java.lang.Object r7 = r0.L$0
            com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel r7 = (com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lac
        L38:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L3f:
            java.lang.Object r8 = r0.L$1
            android.media.AudioDeviceAttributes r8 = (android.media.AudioDeviceAttributes) r8
            java.lang.Object r2 = r0.L$0
            com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel r2 = (com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L93
        L4b:
            java.lang.Object r8 = r0.L$1
            android.media.AudioDeviceAttributes r8 = (android.media.AudioDeviceAttributes) r8
            java.lang.Object r2 = r0.L$0
            com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel r2 = (com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7a
        L57:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.flow.StateFlow r9 = r7.currentAudioDeviceAttributes
            java.lang.Object r9 = r9.getValue()
            android.media.AudioDeviceAttributes r9 = (android.media.AudioDeviceAttributes) r9
            if (r9 != 0) goto L67
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L67:
            com.android.settingslib.media.domain.interactor.SpatializerInteractor r2 = r7.spatializerInteractor
            boolean r6 = r8 instanceof com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel.SpatialAudioEnabled
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r5
            java.lang.Object r2 = r2.setSpatialAudioEnabled(r9, r6, r0)
            if (r2 != r1) goto L78
            goto Lab
        L78:
            r2 = r8
            r8 = r9
        L7a:
            com.android.settingslib.media.domain.interactor.SpatializerInteractor r9 = r7.spatializerInteractor
            boolean r5 = r2 instanceof com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel.HeadTrackingEnabled
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r9 = r9.setHeadTrackingEnabled(r8, r5, r0)
            if (r9 != r1) goto L93
            goto Lab
        L93:
            kotlinx.coroutines.flow.MutableSharedFlow r7 = r7.changes
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$0 = r2
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r8
            r0.label = r3
            java.lang.Object r7 = r7.emit(r9, r0)
            if (r7 != r1) goto Lac
        Lab:
            return r1
        Lac:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.setEnabled(com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
