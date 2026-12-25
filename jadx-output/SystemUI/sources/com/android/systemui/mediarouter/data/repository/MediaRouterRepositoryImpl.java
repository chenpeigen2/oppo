package com.android.systemui.mediarouter.data.repository;

import android.media.projection.StopReason;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.policy.CastController;
import com.android.systemui.statusbar.policy.CastControllerImpl;
import com.android.systemui.statusbar.policy.CastDevice;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaRouterRepositoryImpl implements MediaRouterRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaRouterRepo";
    private final CoroutineScope backgroundScope;
    private final CastController castController;
    private final StateFlow castDevices;
    private final StateFlow isOplusSystemCastTv;
    private final LogBuffer logger;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.mediarouter.data.repository.MediaRouterRepositoryImpl$isOplusSystemCastTv$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = MediaRouterRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaRouterRepositoryImpl mediaRouterRepositoryImpl = MediaRouterRepositoryImpl.this;
                MediaRouterRepositoryImpl$isOplusSystemCastTv$1$listener$1 mediaRouterRepositoryImpl$isOplusSystemCastTv$1$listener$1 = new MediaRouterRepositoryImpl$isOplusSystemCastTv$1$listener$1();
                mediaRouterRepositoryImpl$isOplusSystemCastTv$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
                mediaRouterRepositoryImpl$isOplusSystemCastTv$1$listener$1.this$0 = mediaRouterRepositoryImpl;
                VarHandle.storeStoreFence();
                ((CastControllerImpl) mediaRouterRepositoryImpl.castController).mSystemTvCastObserver.addListener(mediaRouterRepositoryImpl$isOplusSystemCastTv$1$listener$1);
                MediaRouterRepositoryImpl mediaRouterRepositoryImpl2 = MediaRouterRepositoryImpl.this;
                MediaRouterRepositoryImpl$castDevices$1$$ExternalSyntheticLambda0 mediaRouterRepositoryImpl$castDevices$1$$ExternalSyntheticLambda0 = new MediaRouterRepositoryImpl$castDevices$1$$ExternalSyntheticLambda0(i2);
                mediaRouterRepositoryImpl$castDevices$1$$ExternalSyntheticLambda0.f$0 = mediaRouterRepositoryImpl2;
                mediaRouterRepositoryImpl$castDevices$1$$ExternalSyntheticLambda0.f$1 = mediaRouterRepositoryImpl$isOplusSystemCastTv$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(mediaRouterRepositoryImpl$isOplusSystemCastTv$1$listener$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, mediaRouterRepositoryImpl$castDevices$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public MediaRouterRepositoryImpl(CoroutineScope coroutineScope, CoroutineScope coroutineScope2, CastController castController, LogBuffer logBuffer) {
        this.backgroundScope = coroutineScope;
        this.scope = coroutineScope2;
        this.castController = castController;
        this.logger = logBuffer;
        Flow flowOnEach = FlowKt.onEach(FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new MediaRouterRepositoryImpl$castDevices$1(this, null))), new MediaRouterRepositoryImpl$castDevices$2(this, null));
        MediaRouterRepositoryImpl$special$$inlined$map$1 mediaRouterRepositoryImpl$special$$inlined$map$1 = new MediaRouterRepositoryImpl$special$$inlined$map$1(0);
        mediaRouterRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnEach;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.castDevices = FlowKt.stateIn(mediaRouterRepositoryImpl$special$$inlined$map$1, coroutineScope2, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)));
        MediaRouterRepositoryImpl$special$$inlined$map$1 mediaRouterRepositoryImpl$special$$inlined$map$12 = new MediaRouterRepositoryImpl$special$$inlined$map$1(1);
        mediaRouterRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        this.isOplusSystemCastTv = FlowKt.stateIn(mediaRouterRepositoryImpl$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.FALSE);
    }

    @Override // com.android.systemui.mediarouter.data.repository.MediaRouterRepository
    public StateFlow getCastDevices() {
        return this.castDevices;
    }

    @Override // com.android.systemui.mediarouter.data.repository.MediaRouterRepository
    public StateFlow isOplusSystemCastTv() {
        return this.isOplusSystemCastTv;
    }

    @Override // com.android.systemui.mediarouter.data.repository.MediaRouterRepository
    public void stopCasting(CastDevice castDevice, String str, @StopReason int i) {
        ((CastControllerImpl) this.castController).stopCasting(castDevice, str, i);
    }
}
