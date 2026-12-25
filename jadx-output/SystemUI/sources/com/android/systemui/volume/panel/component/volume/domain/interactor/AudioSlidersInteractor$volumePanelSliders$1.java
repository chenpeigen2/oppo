package com.android.systemui.volume.panel.component.volume.domain.interactor;

import com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaDeviceSessions;
import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSessionKt;
import com.android.systemui.volume.panel.component.volume.domain.model.SliderType;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class AudioSlidersInteractor$volumePanelSliders$1 extends SuspendLambda implements Function6 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ AudioSlidersInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.volume.domain.interactor.AudioSlidersInteractor$volumePanelSliders$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ FlowCollector $$this$combineTransform;
        final /* synthetic */ MediaDeviceSessions $activeSessions;
        final /* synthetic */ Integer $audioSharingVolume;
        final /* synthetic */ MediaDeviceSession $defaultSession;
        final /* synthetic */ boolean $isOngoingCall;
        Object L$0;
        int label;
        final /* synthetic */ AudioSlidersInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FlowCollector flowCollector, boolean z, AudioSlidersInteractor audioSlidersInteractor, MediaDeviceSession mediaDeviceSession, MediaDeviceSessions mediaDeviceSessions, Integer num, Continuation continuation) {
            super(2, continuation);
            this.$$this$combineTransform = flowCollector;
            this.$isOngoingCall = z;
            this.this$0 = audioSlidersInteractor;
            this.$defaultSession = mediaDeviceSession;
            this.$activeSessions = mediaDeviceSessions;
            this.$audioSharingVolume = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$$this$combineTransform, this.$isOngoingCall, this.this$0, this.$defaultSession, this.$activeSessions, this.$audioSharingVolume, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z = this.$isOngoingCall;
                AudioSlidersInteractor audioSlidersInteractor = this.this$0;
                MediaDeviceSession mediaDeviceSession = this.$defaultSession;
                MediaDeviceSessions mediaDeviceSessions = this.$activeSessions;
                Integer num = this.$audioSharingVolume;
                List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                if (z) {
                    AudioSlidersInteractor.access$addStream(audioSlidersInteractor, listCreateListBuilder, 0);
                }
                if (mediaDeviceSession == null || !MediaDeviceSessionKt.isTheSameSession(mediaDeviceSession, mediaDeviceSessions.getRemote())) {
                    AudioSlidersInteractor.access$addStream(audioSlidersInteractor, listCreateListBuilder, 3);
                    if (num != null) {
                        listCreateListBuilder.add(SliderType.AudioSharingStream.INSTANCE);
                    }
                    MediaDeviceSession remote = mediaDeviceSessions.getRemote();
                    if (remote != null && remote.getCanAdjustVolume()) {
                        listCreateListBuilder.add(new SliderType.MediaDeviceCast(remote));
                    }
                } else {
                    MediaDeviceSession remote2 = mediaDeviceSessions.getRemote();
                    audioSlidersInteractor.getClass();
                    if (remote2 != null && remote2.getCanAdjustVolume()) {
                        listCreateListBuilder.add(new SliderType.MediaDeviceCast(remote2));
                    }
                    AudioSlidersInteractor.access$addStream(audioSlidersInteractor, listCreateListBuilder, 3);
                    if (num != null) {
                        listCreateListBuilder.add(SliderType.AudioSharingStream.INSTANCE);
                    }
                }
                if (!z) {
                    AudioSlidersInteractor.access$addStream(audioSlidersInteractor, listCreateListBuilder, 0);
                }
                AudioSlidersInteractor.access$addStream(audioSlidersInteractor, listCreateListBuilder, 2);
                AudioSlidersInteractor.access$addStream(audioSlidersInteractor, listCreateListBuilder, 5);
                AudioSlidersInteractor.access$addStream(audioSlidersInteractor, listCreateListBuilder, 4);
                List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
                FlowCollector flowCollector = this.$$this$combineTransform;
                this.L$0 = SpillingKt.nullOutSpilledVariable(listBuild);
                this.label = 1;
                if (flowCollector.emit(listBuild, this) == coroutine_suspended) {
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
    public AudioSlidersInteractor$volumePanelSliders$1(AudioSlidersInteractor audioSlidersInteractor, Continuation continuation) {
        super(6, continuation);
        this.this$0 = audioSlidersInteractor;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        AudioSlidersInteractor$volumePanelSliders$1 audioSlidersInteractor$volumePanelSliders$1 = new AudioSlidersInteractor$volumePanelSliders$1(this.this$0, (Continuation) obj6);
        audioSlidersInteractor$volumePanelSliders$1.L$0 = (FlowCollector) obj;
        audioSlidersInteractor$volumePanelSliders$1.L$1 = (MediaDeviceSessions) obj2;
        audioSlidersInteractor$volumePanelSliders$1.L$2 = (MediaDeviceSession) obj3;
        audioSlidersInteractor$volumePanelSliders$1.Z$0 = zBooleanValue;
        audioSlidersInteractor$volumePanelSliders$1.L$3 = (Integer) obj5;
        return audioSlidersInteractor$volumePanelSliders$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        MediaDeviceSessions mediaDeviceSessions = (MediaDeviceSessions) this.L$1;
        MediaDeviceSession mediaDeviceSession = (MediaDeviceSession) this.L$2;
        boolean z = this.Z$0;
        Integer num = (Integer) this.L$3;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(flowCollector, z, this.this$0, mediaDeviceSession, mediaDeviceSessions, num, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(mediaDeviceSessions);
            this.L$2 = SpillingKt.nullOutSpilledVariable(mediaDeviceSession);
            this.L$3 = SpillingKt.nullOutSpilledVariable(num);
            this.Z$0 = z;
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
