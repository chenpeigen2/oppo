package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import android.media.session.MediaController;
import com.android.settingslib.volume.data.repository.MediaControllerRepository;
import com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaControllerChangeModel;
import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaDeviceSessionInteractor {
    private final CoroutineContext backgroundCoroutineContext;
    private final MediaControllerInteractor mediaControllerInteractor;
    private final MediaControllerRepository mediaControllerRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaDeviceSessionInteractor$playbackInfo$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.L$0 = (FlowCollector) obj;
            anonymousClass1.L$1 = (MediaController) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            MediaController mediaController = (MediaController) this.L$1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaControllerChangeModel.AudioInfoChanged audioInfoChanged = new MediaControllerChangeModel.AudioInfoChanged(mediaController.getPlaybackInfo());
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(mediaController);
                this.label = 1;
                if (flowCollector.emit(audioInfoChanged, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaDeviceSessionInteractor$playbackState$1, reason: invalid class name and case insensitive filesystem */
    final class C17701 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C17701 c17701 = new C17701(3, (Continuation) obj3);
            c17701.L$0 = (FlowCollector) obj;
            c17701.L$1 = (MediaController) obj2;
            return c17701.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            MediaController mediaController = (MediaController) this.L$1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaControllerChangeModel.PlaybackStateChanged playbackStateChanged = new MediaControllerChangeModel.PlaybackStateChanged(mediaController.getPlaybackState());
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(mediaController);
                this.label = 1;
                if (flowCollector.emit(playbackStateChanged, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaDeviceSessionInteractor$setSessionVolume$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ MediaDeviceSession $mediaDeviceSession;
        final /* synthetic */ int $volume;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MediaDeviceSession mediaDeviceSession, int i, Continuation continuation) {
            super(2, continuation);
            this.$mediaDeviceSession = mediaDeviceSession;
            this.$volume = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaDeviceSessionInteractor.this.new AnonymousClass2(this.$mediaDeviceSession, this.$volume, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            MediaDeviceSessionInteractor mediaDeviceSessionInteractor = MediaDeviceSessionInteractor.this;
            MediaController mediaControllerAccess$findControllerForSession = MediaDeviceSessionInteractor.access$findControllerForSession(mediaDeviceSessionInteractor, (Collection) mediaDeviceSessionInteractor.mediaControllerRepository.getActiveSessions().getValue(), this.$mediaDeviceSession);
            boolean z = false;
            if (mediaControllerAccess$findControllerForSession != null) {
                mediaControllerAccess$findControllerForSession.setVolumeTo(this.$volume, 0);
                z = true;
            }
            return Boxing.boxBoolean(z);
        }
    }

    public MediaDeviceSessionInteractor(CoroutineContext coroutineContext, MediaControllerInteractor mediaControllerInteractor, MediaControllerRepository mediaControllerRepository) {
        this.backgroundCoroutineContext = coroutineContext;
        this.mediaControllerInteractor = mediaControllerInteractor;
        this.mediaControllerRepository = mediaControllerRepository;
    }

    public static final MediaController access$findControllerForSession(MediaDeviceSessionInteractor mediaDeviceSessionInteractor, Collection collection, MediaDeviceSession mediaDeviceSession) {
        Object next;
        mediaDeviceSessionInteractor.getClass();
        Iterator it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((MediaController) next).getSessionToken(), mediaDeviceSession.getSessionToken())) {
                break;
            }
        }
        return (MediaController) next;
    }

    public final Flow playbackInfo(MediaDeviceSession mediaDeviceSession) {
        Flow flowFilterIsInstance = FlowKt.filterIsInstance(FlowKt.flowOn(FlowKt.transformLatest(this.mediaControllerRepository.getActiveSessions(), new MediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1(null, this, mediaDeviceSession, new AnonymousClass1(3, null))), this.backgroundCoroutineContext), Reflection.getOrCreateKotlinClass(MediaControllerChangeModel.AudioInfoChanged.class));
        MediaDeviceSessionInteractor$playbackInfo$$inlined$map$1 mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1 = new MediaDeviceSessionInteractor$playbackInfo$$inlined$map$1(0);
        mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1.$this_unsafeTransform$inlined = flowFilterIsInstance;
        VarHandle.storeStoreFence();
        return mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1;
    }

    public final Flow playbackState(MediaDeviceSession mediaDeviceSession) {
        Flow flowFilterIsInstance = FlowKt.filterIsInstance(FlowKt.flowOn(FlowKt.transformLatest(this.mediaControllerRepository.getActiveSessions(), new MediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1(null, this, mediaDeviceSession, new C17701(3, null))), this.backgroundCoroutineContext), Reflection.getOrCreateKotlinClass(MediaControllerChangeModel.PlaybackStateChanged.class));
        MediaDeviceSessionInteractor$playbackInfo$$inlined$map$1 mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1 = new MediaDeviceSessionInteractor$playbackInfo$$inlined$map$1(1);
        mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1.$this_unsafeTransform$inlined = flowFilterIsInstance;
        VarHandle.storeStoreFence();
        return mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1;
    }

    public final Object setSessionVolume(MediaDeviceSession mediaDeviceSession, int i, Continuation continuation) {
        return !mediaDeviceSession.getCanAdjustVolume() ? Boxing.boxBoolean(false) : BuildersKt.withContext(this.backgroundCoroutineContext, new AnonymousClass2(mediaDeviceSession, i, null), continuation);
    }
}
