package com.android.systemui.lowlight.data.repository;

import android.content.res.Resources;
import com.android.systemui.lowlight.shared.model.LowLightDisplayBehavior;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LowLightSettingsRepositoryImpl implements LowLightSettingsRepository {
    public static final Companion Companion = new Companion();
    private static final LowLightDisplayBehavior DEFAULT_LOW_LIGHT_BEHAVIOR = LowLightDisplayBehavior.LOW_LIGHT_DREAM;
    private final Lazy allowLowLightBehaviorWhenLocked$delegate;
    private final CoroutineDispatcher bgDispatcher;
    private final Lazy lowLightDisplayBehaviorDefault$delegate;
    private final Lazy lowLightDisplayBehaviorEnabledDefault$delegate;
    private final Resources resources;
    private final SecureSettingsRepository secureSettingsRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lowlight.data.repository.LowLightSettingsRepositoryImpl$getLowLightDisplayBehavior$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = LowLightSettingsRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (!z) {
                return FlowKt.flowOf(LowLightDisplayBehavior.NONE);
            }
            Flow flowIntSetting = LowLightSettingsRepositoryImpl.this.secureSettingsRepository.intSetting("low_light_display_behavior", LowLightSettingsRepositoryImpl.this.getLowLightDisplayBehaviorDefault());
            LowLightSettingsRepositoryImpl lowLightSettingsRepositoryImpl = LowLightSettingsRepositoryImpl.this;
            LowLightSettingsRepositoryImpl$getLowLightDisplayBehavior$1$invokeSuspend$$inlined$map$1 lowLightSettingsRepositoryImpl$getLowLightDisplayBehavior$1$invokeSuspend$$inlined$map$1 = new LowLightSettingsRepositoryImpl$getLowLightDisplayBehavior$1$invokeSuspend$$inlined$map$1();
            lowLightSettingsRepositoryImpl$getLowLightDisplayBehavior$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowIntSetting;
            lowLightSettingsRepositoryImpl$getLowLightDisplayBehavior$1$invokeSuspend$$inlined$map$1.this$0 = lowLightSettingsRepositoryImpl;
            VarHandle.storeStoreFence();
            return lowLightSettingsRepositoryImpl$getLowLightDisplayBehavior$1$invokeSuspend$$inlined$map$1;
        }
    }

    public LowLightSettingsRepositoryImpl(CoroutineDispatcher coroutineDispatcher, SecureSettingsRepository secureSettingsRepository, Resources resources) {
        this.bgDispatcher = coroutineDispatcher;
        this.secureSettingsRepository = secureSettingsRepository;
        this.resources = resources;
        LowLightSettingsRepositoryImpl$$ExternalSyntheticLambda0 lowLightSettingsRepositoryImpl$$ExternalSyntheticLambda0 = new LowLightSettingsRepositoryImpl$$ExternalSyntheticLambda0(0);
        lowLightSettingsRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.lowLightDisplayBehaviorEnabledDefault$delegate = LazyKt__LazyJVMKt.lazy(lowLightSettingsRepositoryImpl$$ExternalSyntheticLambda0);
        LowLightSettingsRepositoryImpl$$ExternalSyntheticLambda0 lowLightSettingsRepositoryImpl$$ExternalSyntheticLambda02 = new LowLightSettingsRepositoryImpl$$ExternalSyntheticLambda0(1);
        lowLightSettingsRepositoryImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.lowLightDisplayBehaviorDefault$delegate = LazyKt__LazyJVMKt.lazy(lowLightSettingsRepositoryImpl$$ExternalSyntheticLambda02);
        LowLightSettingsRepositoryImpl$$ExternalSyntheticLambda0 lowLightSettingsRepositoryImpl$$ExternalSyntheticLambda03 = new LowLightSettingsRepositoryImpl$$ExternalSyntheticLambda0(2);
        lowLightSettingsRepositoryImpl$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.allowLowLightBehaviorWhenLocked$delegate = LazyKt__LazyJVMKt.lazy(lowLightSettingsRepositoryImpl$$ExternalSyntheticLambda03);
    }

    public static final LowLightDisplayBehavior access$toLowLightDisplayBehavior(LowLightSettingsRepositoryImpl lowLightSettingsRepositoryImpl, int i) {
        lowLightSettingsRepositoryImpl.getClass();
        return i != 2 ? i != 3 ? DEFAULT_LOW_LIGHT_BEHAVIOR : LowLightDisplayBehavior.NO_DREAM : LowLightDisplayBehavior.LOW_LIGHT_DREAM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getLowLightDisplayBehaviorDefault() {
        return ((Number) this.lowLightDisplayBehaviorDefault$delegate.getValue()).intValue();
    }

    private final boolean getLowLightDisplayBehaviorEnabledDefault() {
        return ((Boolean) this.lowLightDisplayBehaviorEnabledDefault$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.lowlight.data.repository.LowLightSettingsRepository
    public boolean getAllowLowLightBehaviorWhenLocked() {
        return ((Boolean) this.allowLowLightBehaviorWhenLocked$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.lowlight.data.repository.LowLightSettingsRepository
    public Flow getLowLightDisplayBehavior() {
        return FlowKt.flowOn(LatestConflatedKt.flatMapLatestConflated(getLowLightDisplayBehaviorEnabled(), new AnonymousClass1(null)), this.bgDispatcher);
    }

    @Override // com.android.systemui.lowlight.data.repository.LowLightSettingsRepository
    public Flow getLowLightDisplayBehaviorEnabled() {
        return FlowKt.flowOn(this.secureSettingsRepository.boolSetting("low_light_display_behavior_enabled", getLowLightDisplayBehaviorEnabledDefault()), this.bgDispatcher);
    }

    @Override // com.android.systemui.lowlight.data.repository.LowLightSettingsRepository
    public Object setLowLightDisplayBehavior(LowLightDisplayBehavior lowLightDisplayBehavior, Continuation continuation) {
        SecureSettingsRepository secureSettingsRepository = this.secureSettingsRepository;
        int iOrdinal = lowLightDisplayBehavior.ordinal();
        Object obj = secureSettingsRepository.setInt("low_light_display_behavior", iOrdinal != 1 ? iOrdinal != 2 ? getLowLightDisplayBehaviorDefault() : 3 : 2, continuation);
        return obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? obj : Unit.INSTANCE;
    }

    @Override // com.android.systemui.lowlight.data.repository.LowLightSettingsRepository
    public Object setLowLightDisplayBehaviorEnabled(boolean z, Continuation continuation) {
        Object obj = this.secureSettingsRepository.setBoolean("low_light_display_behavior_enabled", z, continuation);
        return obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? obj : Unit.INSTANCE;
    }
}
