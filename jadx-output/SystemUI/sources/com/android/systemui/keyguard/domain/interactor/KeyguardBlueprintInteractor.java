package com.android.systemui.keyguard.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardBlueprintRepository;
import com.android.systemui.keyguard.shared.model.KeyguardBlueprint;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.keyguard.ui.view.layout.sections.SmartspaceSection;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardBlueprintInteractor implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardBlueprintInteractor";
    private final CoroutineScope applicationScope;
    private final StateFlow blueprint;
    private final Flow blueprintId;
    private final ConfigurationInteractor configurationInteractor;
    private final FingerprintPropertyInteractor fingerprintPropertyInteractor;
    private final KeyguardBlueprintRepository keyguardBlueprintRepository;
    private final MutableSharedFlow refreshTransition;
    private final SmartspaceSection smartspaceSection;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor$start$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C02101 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ KeyguardBlueprintInteractor this$0;

            public /* synthetic */ C02101(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        this.this$0.transitionToBlueprint((String) obj);
                        break;
                    default:
                        ((Boolean) obj).getClass();
                        this.this$0.refreshBlueprint(IntraBlueprintTransition.Type.NoTransition);
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardBlueprintInteractor.this.new AnonymousClass1(continuation);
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
                Flow blueprintId = KeyguardBlueprintInteractor.this.getBlueprintId();
                KeyguardBlueprintInteractor keyguardBlueprintInteractor = KeyguardBlueprintInteractor.this;
                C02101 c02101 = new C02101(0);
                c02101.this$0 = keyguardBlueprintInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (blueprintId.collect(c02101, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor$start$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardBlueprintInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow propertiesInitialized = KeyguardBlueprintInteractor.this.fingerprintPropertyInteractor.getPropertiesInitialized();
                KeyguardBlueprintInteractor keyguardBlueprintInteractor = KeyguardBlueprintInteractor.this;
                AnonymousClass1.C02101 c02101 = new AnonymousClass1.C02101(i2);
                c02101.this$0 = keyguardBlueprintInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                KeyguardBlueprintInteractor$start$2$invokeSuspend$$inlined$filter$1$2 keyguardBlueprintInteractor$start$2$invokeSuspend$$inlined$filter$1$2 = new KeyguardBlueprintInteractor$start$2$invokeSuspend$$inlined$filter$1$2();
                keyguardBlueprintInteractor$start$2$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = c02101;
                VarHandle.storeStoreFence();
                Object objCollect = propertiesInitialized.collect(keyguardBlueprintInteractor$start$2$invokeSuspend$$inlined$filter$1$2, this);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor$start$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor$start$3$1, reason: invalid class name */
        /* loaded from: classes2.dex */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ IntraBlueprintTransition.Config $refreshConfig;
            public /* synthetic */ KeyguardBlueprintInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.this$0.refreshBlueprint(this.$refreshConfig);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardBlueprintInteractor.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IntraBlueprintTransition.Config config = new IntraBlueprintTransition.Config(IntraBlueprintTransition.Type.NoTransition, CollectionsKt__CollectionsJVMKt.listOf(KeyguardBlueprintInteractor.this.smartspaceSection), 6);
                Flow onAnyConfigurationChange = KeyguardBlueprintInteractor.this.configurationInteractor.getOnAnyConfigurationChange();
                KeyguardBlueprintInteractor keyguardBlueprintInteractor = KeyguardBlueprintInteractor.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = keyguardBlueprintInteractor;
                anonymousClass1.$refreshConfig = config;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(config);
                this.label = 1;
                if (onAnyConfigurationChange.collect(anonymousClass1, this) == coroutine_suspended) {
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

    public KeyguardBlueprintInteractor(KeyguardBlueprintRepository keyguardBlueprintRepository, CoroutineScope coroutineScope, ShadeModeInteractor shadeModeInteractor, ConfigurationInteractor configurationInteractor, FingerprintPropertyInteractor fingerprintPropertyInteractor, SmartspaceSection smartspaceSection) {
        this.keyguardBlueprintRepository = keyguardBlueprintRepository;
        this.applicationScope = coroutineScope;
        this.configurationInteractor = configurationInteractor;
        this.fingerprintPropertyInteractor = fingerprintPropertyInteractor;
        this.smartspaceSection = smartspaceSection;
        this.blueprint = keyguardBlueprintRepository.getBlueprint();
        this.refreshTransition = keyguardBlueprintRepository.getRefreshTransition();
        StateFlow shadeMode = shadeModeInteractor.getShadeMode();
        KeyguardBlueprintInteractor$special$$inlined$map$1 keyguardBlueprintInteractor$special$$inlined$map$1 = new KeyguardBlueprintInteractor$special$$inlined$map$1();
        keyguardBlueprintInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = shadeMode;
        VarHandle.storeStoreFence();
        this.blueprintId = keyguardBlueprintInteractor$special$$inlined$map$1;
    }

    public final StateFlow getBlueprint() {
        return this.blueprint;
    }

    public final Flow getBlueprintId() {
        return this.blueprintId;
    }

    public final KeyguardBlueprint getCurrentBlueprint() {
        return (KeyguardBlueprint) this.keyguardBlueprintRepository.getBlueprint().getValue();
    }

    public final MutableSharedFlow getRefreshTransition() {
        return this.refreshTransition;
    }

    public final void refreshBlueprint(IntraBlueprintTransition.Type type) {
        refreshBlueprint(new IntraBlueprintTransition.Config(type, null, 14));
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(null), 7);
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass2(null), 7);
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass3(null), 7);
    }

    public final boolean transitionOrRefreshBlueprint(String str) {
        if (!Intrinsics.areEqual(str, ((KeyguardBlueprint) this.blueprint.getValue()).getId())) {
            return this.keyguardBlueprintRepository.applyBlueprint(str);
        }
        refreshBlueprint(IntraBlueprintTransition.Type.NoTransition);
        return true;
    }

    public final boolean transitionToBlueprint(String str) {
        return this.keyguardBlueprintRepository.applyBlueprint(str);
    }

    public final void refreshBlueprint(IntraBlueprintTransition.Config config) {
        this.keyguardBlueprintRepository.refreshBlueprint(config);
    }
}
