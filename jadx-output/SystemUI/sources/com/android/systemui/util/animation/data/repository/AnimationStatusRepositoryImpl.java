package com.android.systemui.util.animation.data.repository;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import com.android.systemui.unfold.util.ScaleAwareTransitionProgressProvider;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.volume.observer.VolumeSettingsValueProxy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AnimationStatusRepositoryImpl implements AnimationStatusRepository {
    private final CoroutineDispatcher backgroundDispatcher;
    private final Handler backgroundHandler;
    private final ContentResolver resolver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.animation.data.repository.AnimationStatusRepositoryImpl$areAnimationsEnabled$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = AnimationStatusRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [android.database.ContentObserver, com.android.systemui.util.animation.data.repository.AnimationStatusRepositoryImpl$areAnimationsEnabled$1$observer$1, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zAreAnimationsEnabled = ScaleAwareTransitionProgressProvider.Companion.areAnimationsEnabled(AnimationStatusRepositoryImpl.this.resolver);
                producerScope.mo11133trySendJP2dKIU(Boxing.boxBoolean(zAreAnimationsEnabled));
                final Handler handler = AnimationStatusRepositoryImpl.this.backgroundHandler;
                final AnimationStatusRepositoryImpl animationStatusRepositoryImpl = AnimationStatusRepositoryImpl.this;
                ?? r4 = new ContentObserver(handler) { // from class: com.android.systemui.util.animation.data.repository.AnimationStatusRepositoryImpl$areAnimationsEnabled$1$observer$1
                    @Override // android.database.ContentObserver
                    public final void onChange(boolean z) {
                        producerScope.mo11133trySendJP2dKIU(Boolean.valueOf(ScaleAwareTransitionProgressProvider.Companion.areAnimationsEnabled(animationStatusRepositoryImpl.resolver)));
                    }
                };
                AnimationStatusRepositoryImpl.this.resolver.registerContentObserver(Settings.Global.getUriFor(VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE), false, r4);
                AnimationStatusRepositoryImpl animationStatusRepositoryImpl2 = AnimationStatusRepositoryImpl.this;
                AnimationStatusRepositoryImpl$areAnimationsEnabled$1$$ExternalSyntheticLambda0 animationStatusRepositoryImpl$areAnimationsEnabled$1$$ExternalSyntheticLambda0 = new AnimationStatusRepositoryImpl$areAnimationsEnabled$1$$ExternalSyntheticLambda0();
                animationStatusRepositoryImpl$areAnimationsEnabled$1$$ExternalSyntheticLambda0.f$0 = animationStatusRepositoryImpl2;
                animationStatusRepositoryImpl$areAnimationsEnabled$1$$ExternalSyntheticLambda0.f$1 = r4;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(r4);
                this.Z$0 = zAreAnimationsEnabled;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, animationStatusRepositoryImpl$areAnimationsEnabled$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public AnimationStatusRepositoryImpl(ContentResolver contentResolver, Handler handler, CoroutineDispatcher coroutineDispatcher) {
        this.resolver = contentResolver;
        this.backgroundHandler = handler;
        this.backgroundDispatcher = coroutineDispatcher;
    }

    @Override // com.android.systemui.util.animation.data.repository.AnimationStatusRepository
    public Flow areAnimationsEnabled() {
        return FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), this.backgroundDispatcher);
    }
}
