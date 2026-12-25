package com.android.systemui.biometrics.data.repository;

import android.hardware.biometrics.PromptInfo;
import android.util.Log;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptRepositoryImpl implements PromptRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PromptRepositoryImpl";
    private final MutableStateFlow _challenge;
    private final Flow _faceSettingAlwaysRequireConfirmation;
    private final Flow _faceSettings;
    private final Flow _isConfirmationRequired;
    private final MutableStateFlow _modalities;
    private final MutableStateFlow _opPackageName;
    private final MutableStateFlow _promptInfo;
    private final MutableStateFlow _promptKind;
    private final MutableStateFlow _requestId;
    private final MutableStateFlow _userId;
    private final AuthController authController;
    private final StateFlow challenge;
    private final FaceSettingsRepository faceSettings;
    private final Flow fallbackOptions;
    private final Flow isConfirmationRequired;
    private final Flow isShowing = FlowConflatedKt.conflatedCallbackFlow(new C12081(null));
    private final StateFlow modalities;
    private final StateFlow opPackageName;
    private final StateFlow promptInfo;
    private final StateFlow promptKind;
    private final StateFlow requestId;
    private final StateFlow userId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$isConfirmationRequired$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z2 || z);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$isShowing$1, reason: invalid class name and case insensitive filesystem */
    final class C12081 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C12081(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C12081 c12081 = PromptRepositoryImpl.this.new C12081(continuation);
            c12081.L$0 = obj;
            return c12081;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12081) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PromptRepositoryImpl$isShowing$1$callback$1 promptRepositoryImpl$isShowing$1$callback$1 = new PromptRepositoryImpl$isShowing$1$callback$1();
                promptRepositoryImpl$isShowing$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                PromptRepositoryImpl.this.authController.addCallback(promptRepositoryImpl$isShowing$1$callback$1);
                ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, Boxing.boxBoolean(PromptRepositoryImpl.this.authController.isShowing()), PromptRepositoryImpl.TAG, "update isShowing");
                PromptRepositoryImpl promptRepositoryImpl = PromptRepositoryImpl.this;
                PromptRepositoryImpl$isShowing$1$$ExternalSyntheticLambda0 promptRepositoryImpl$isShowing$1$$ExternalSyntheticLambda0 = new PromptRepositoryImpl$isShowing$1$$ExternalSyntheticLambda0();
                promptRepositoryImpl$isShowing$1$$ExternalSyntheticLambda0.f$0 = promptRepositoryImpl;
                promptRepositoryImpl$isShowing$1$$ExternalSyntheticLambda0.f$1 = promptRepositoryImpl$isShowing$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(promptRepositoryImpl$isShowing$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, promptRepositoryImpl$isShowing$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public PromptRepositoryImpl(FaceSettingsRepository faceSettingsRepository, AuthController authController) {
        this.faceSettings = faceSettingsRepository;
        this.authController = authController;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._promptInfo = MutableStateFlow;
        this.promptInfo = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(new BiometricModalities(null, null));
        this._modalities = MutableStateFlow2;
        this.modalities = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._challenge = MutableStateFlow3;
        this.challenge = FlowKt.asStateFlow(MutableStateFlow3);
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(null);
        this._userId = MutableStateFlow4;
        this.userId = FlowKt.asStateFlow(MutableStateFlow4);
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(null);
        this._requestId = MutableStateFlow5;
        this.requestId = FlowKt.asStateFlow(MutableStateFlow5);
        MutableStateFlow MutableStateFlow6 = StateFlowKt.MutableStateFlow(PromptKind.None.INSTANCE);
        this._promptKind = MutableStateFlow6;
        this.promptKind = FlowKt.asStateFlow(MutableStateFlow6);
        MutableStateFlow MutableStateFlow7 = StateFlowKt.MutableStateFlow(null);
        this._opPackageName = MutableStateFlow7;
        this.opPackageName = FlowKt.asStateFlow(MutableStateFlow7);
        StateFlow promptInfo = getPromptInfo();
        PromptRepositoryImpl$special$$inlined$map$1 promptRepositoryImpl$special$$inlined$map$1 = new PromptRepositoryImpl$special$$inlined$map$1(0);
        promptRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = promptInfo;
        VarHandle.storeStoreFence();
        this.fallbackOptions = promptRepositoryImpl$special$$inlined$map$1;
        PromptRepositoryImpl$special$$inlined$map$2 promptRepositoryImpl$special$$inlined$map$2 = new PromptRepositoryImpl$special$$inlined$map$2();
        promptRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = MutableStateFlow4;
        promptRepositoryImpl$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(promptRepositoryImpl$special$$inlined$map$2);
        this._faceSettings = flowDistinctUntilChanged;
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(FlowKt.transformLatest(flowDistinctUntilChanged, new PromptRepositoryImpl$special$$inlined$flatMapLatest$1(3, null)));
        this._faceSettingAlwaysRequireConfirmation = flowDistinctUntilChanged2;
        PromptRepositoryImpl$special$$inlined$map$1 promptRepositoryImpl$special$$inlined$map$12 = new PromptRepositoryImpl$special$$inlined$map$1(1);
        promptRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = MutableStateFlow;
        VarHandle.storeStoreFence();
        this._isConfirmationRequired = promptRepositoryImpl$special$$inlined$map$12;
        this.isConfirmationRequired = FlowKt.distinctUntilChanged(FlowKt.combine(promptRepositoryImpl$special$$inlined$map$12, flowDistinctUntilChanged2, new AnonymousClass1(3, null)));
    }

    @Override // com.android.systemui.biometrics.data.repository.PromptRepository
    public StateFlow getChallenge() {
        return this.challenge;
    }

    @Override // com.android.systemui.biometrics.data.repository.PromptRepository
    public Flow getFallbackOptions() {
        return this.fallbackOptions;
    }

    @Override // com.android.systemui.biometrics.data.repository.PromptRepository
    public StateFlow getModalities() {
        return this.modalities;
    }

    @Override // com.android.systemui.biometrics.data.repository.PromptRepository
    public StateFlow getOpPackageName() {
        return this.opPackageName;
    }

    @Override // com.android.systemui.biometrics.data.repository.PromptRepository
    public StateFlow getPromptInfo() {
        return this.promptInfo;
    }

    @Override // com.android.systemui.biometrics.data.repository.PromptRepository
    public StateFlow getPromptKind() {
        return this.promptKind;
    }

    @Override // com.android.systemui.biometrics.data.repository.PromptRepository
    public StateFlow getRequestId() {
        return this.requestId;
    }

    @Override // com.android.systemui.biometrics.data.repository.PromptRepository
    public StateFlow getUserId() {
        return this.userId;
    }

    @Override // com.android.systemui.biometrics.data.repository.PromptRepository
    public Flow isConfirmationRequired() {
        return this.isConfirmationRequired;
    }

    @Override // com.android.systemui.biometrics.data.repository.PromptRepository
    public Flow isShowing() {
        return this.isShowing;
    }

    @Override // com.android.systemui.biometrics.data.repository.PromptRepository
    public void setPrompt(PromptInfo promptInfo, int i, BiometricModalities biometricModalities, long j, Long l, PromptKind promptKind, String str) {
        this._promptKind.setValue(promptKind);
        this._userId.setValue(Integer.valueOf(i));
        this._modalities.setValue(biometricModalities);
        this._requestId.setValue(Long.valueOf(j));
        this._challenge.setValue(l);
        this._promptInfo.setValue(promptInfo);
        this._opPackageName.setValue(str);
    }

    public final void unsetPrompt(long j) {
        Long l = (Long) this._requestId.getValue();
        if (l == null || j != l.longValue()) {
            Log.w(TAG, "Ignoring unsetPrompt - requestId mismatch");
            return;
        }
        this._promptInfo.setValue(null);
        this._userId.setValue(null);
        this._modalities.setValue(new BiometricModalities(null, null));
        this._requestId.setValue(null);
        this._challenge.setValue(null);
        this._promptKind.setValue(PromptKind.None.INSTANCE);
        this._opPackageName.setValue(null);
    }
}
