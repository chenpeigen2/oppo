package com.android.systemui.shade.data.repository;

import android.safetycenter.SafetyCenterManager;
import com.android.systemui.privacy.PrivacyConfig;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyChipRepositoryImpl implements PrivacyChipRepository {
    private final CoroutineDispatcher backgroundDispatcher;
    private final StateFlow isLocationIndicationEnabled;
    private final StateFlow isMicCameraIndicationEnabled;
    private final PrivacyConfig privacyConfig;
    private final PrivacyItemController privacyItemController;
    private final StateFlow privacyItems;
    private final SafetyCenterManager safetyCenterManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.data.repository.PrivacyChipRepositoryImpl$isLocationIndicationEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = PrivacyChipRepositoryImpl.this.new AnonymousClass1(continuation);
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
                PrivacyChipRepositoryImpl$isLocationIndicationEnabled$1$callback$1 privacyChipRepositoryImpl$isLocationIndicationEnabled$1$callback$1 = new PrivacyChipRepositoryImpl$isLocationIndicationEnabled$1$callback$1();
                privacyChipRepositoryImpl$isLocationIndicationEnabled$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                PrivacyChipRepositoryImpl.this.privacyConfig.addCallback(privacyChipRepositoryImpl$isLocationIndicationEnabled$1$callback$1);
                PrivacyChipRepositoryImpl privacyChipRepositoryImpl = PrivacyChipRepositoryImpl.this;
                PrivacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0 privacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0 = new PrivacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0(i2);
                privacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0.f$0 = privacyChipRepositoryImpl;
                privacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0.f$1 = privacyChipRepositoryImpl$isLocationIndicationEnabled$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(privacyChipRepositoryImpl$isLocationIndicationEnabled$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, privacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.shade.data.repository.PrivacyChipRepositoryImpl$isMicCameraIndicationEnabled$1, reason: invalid class name and case insensitive filesystem */
    final class C15921 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C15921(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C15921 c15921 = PrivacyChipRepositoryImpl.this.new C15921(continuation);
            c15921.L$0 = obj;
            return c15921;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15921) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PrivacyChipRepositoryImpl$isMicCameraIndicationEnabled$1$callback$1 privacyChipRepositoryImpl$isMicCameraIndicationEnabled$1$callback$1 = new PrivacyChipRepositoryImpl$isMicCameraIndicationEnabled$1$callback$1();
                privacyChipRepositoryImpl$isMicCameraIndicationEnabled$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                PrivacyChipRepositoryImpl.this.privacyConfig.addCallback(privacyChipRepositoryImpl$isMicCameraIndicationEnabled$1$callback$1);
                PrivacyChipRepositoryImpl privacyChipRepositoryImpl = PrivacyChipRepositoryImpl.this;
                PrivacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0 privacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0 = new PrivacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0(2);
                privacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0.f$0 = privacyChipRepositoryImpl;
                privacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0.f$1 = privacyChipRepositoryImpl$isMicCameraIndicationEnabled$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(privacyChipRepositoryImpl$isMicCameraIndicationEnabled$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, privacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.shade.data.repository.PrivacyChipRepositoryImpl$isSafetyCenterEnabled$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PrivacyChipRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(PrivacyChipRepositoryImpl.this.safetyCenterManager.isSafetyCenterEnabled());
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public PrivacyChipRepositoryImpl(CoroutineScope coroutineScope, PrivacyConfig privacyConfig, PrivacyItemController privacyItemController, CoroutineDispatcher coroutineDispatcher, SafetyCenterManager safetyCenterManager) {
        this.privacyConfig = privacyConfig;
        this.privacyItemController = privacyItemController;
        this.backgroundDispatcher = coroutineDispatcher;
        this.safetyCenterManager = safetyCenterManager;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new PrivacyChipRepositoryImpl$privacyItems$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.privacyItems = FlowKt.stateIn(flowConflatedCallbackFlow, coroutineScope, companion.getEagerly(), CollectionsKt__CollectionsKt.emptyList());
        this.isMicCameraIndicationEnabled = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new C15921(null)), coroutineScope, companion.getEagerly(), Boolean.valueOf(privacyItemController.getMicCameraAvailable()));
        this.isLocationIndicationEnabled = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), coroutineScope, companion.getEagerly(), Boolean.valueOf(privacyItemController.getLocationAvailable()));
    }

    @Override // com.android.systemui.shade.data.repository.PrivacyChipRepository
    public StateFlow getPrivacyItems() {
        return this.privacyItems;
    }

    @Override // com.android.systemui.shade.data.repository.PrivacyChipRepository
    public StateFlow isLocationIndicationEnabled() {
        return this.isLocationIndicationEnabled;
    }

    @Override // com.android.systemui.shade.data.repository.PrivacyChipRepository
    public StateFlow isMicCameraIndicationEnabled() {
        return this.isMicCameraIndicationEnabled;
    }

    @Override // com.android.systemui.shade.data.repository.PrivacyChipRepository
    public Object isSafetyCenterEnabled(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(null), continuation);
    }
}
