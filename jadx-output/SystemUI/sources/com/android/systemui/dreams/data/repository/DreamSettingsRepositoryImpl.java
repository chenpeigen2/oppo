package com.android.systemui.dreams.data.repository;

import android.content.res.Resources;
import com.android.systemui.dreams.shared.model.WhenToDream;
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
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DreamSettingsRepositoryImpl implements DreamSettingsRepository {
    private final CoroutineDispatcher bgDispatcher;
    private final Lazy dreamsActivatedOnDockByDefault$delegate;
    private final Lazy dreamsActivatedOnPosturedByDefault$delegate;
    private final Lazy dreamsActivatedOnSleepByDefault$delegate;
    private final Lazy dreamsEnabledByDefault$delegate;
    private final Resources resources;
    private final SecureSettingsRepository secureSettingsRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.data.repository.DreamSettingsRepositoryImpl$getWhenToDreamSetting$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4, (Continuation) obj4);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            anonymousClass1.Z$2 = zBooleanValue3;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return z ? WhenToDream.WHILE_CHARGING : z2 ? WhenToDream.WHILE_DOCKED : z3 ? WhenToDream.WHILE_POSTURED : WhenToDream.NEVER;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.data.repository.DreamSettingsRepositoryImpl$getWhenToDreamState$1, reason: invalid class name and case insensitive filesystem */
    final class C13221 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public C13221(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13221 c13221 = DreamSettingsRepositoryImpl.this.new C13221(continuation);
            c13221.Z$0 = ((Boolean) obj).booleanValue();
            return c13221;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((C13221) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return z ? DreamSettingsRepositoryImpl.this.getWhenToDreamSetting() : FlowKt.flowOf(WhenToDream.NEVER);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public DreamSettingsRepositoryImpl(CoroutineDispatcher coroutineDispatcher, Resources resources, SecureSettingsRepository secureSettingsRepository) {
        this.bgDispatcher = coroutineDispatcher;
        this.resources = resources;
        this.secureSettingsRepository = secureSettingsRepository;
        DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0 dreamSettingsRepositoryImpl$$ExternalSyntheticLambda0 = new DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0(0);
        dreamSettingsRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.dreamsEnabledByDefault$delegate = LazyKt__LazyJVMKt.lazy(dreamSettingsRepositoryImpl$$ExternalSyntheticLambda0);
        DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0 dreamSettingsRepositoryImpl$$ExternalSyntheticLambda02 = new DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0(1);
        dreamSettingsRepositoryImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.dreamsActivatedOnSleepByDefault$delegate = LazyKt__LazyJVMKt.lazy(dreamSettingsRepositoryImpl$$ExternalSyntheticLambda02);
        DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0 dreamSettingsRepositoryImpl$$ExternalSyntheticLambda03 = new DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0(2);
        dreamSettingsRepositoryImpl$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.dreamsActivatedOnDockByDefault$delegate = LazyKt__LazyJVMKt.lazy(dreamSettingsRepositoryImpl$$ExternalSyntheticLambda03);
        DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0 dreamSettingsRepositoryImpl$$ExternalSyntheticLambda04 = new DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0(3);
        dreamSettingsRepositoryImpl$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.dreamsActivatedOnPosturedByDefault$delegate = LazyKt__LazyJVMKt.lazy(dreamSettingsRepositoryImpl$$ExternalSyntheticLambda04);
    }

    private final boolean getDreamsActivatedOnDockByDefault() {
        return ((Boolean) this.dreamsActivatedOnDockByDefault$delegate.getValue()).booleanValue();
    }

    private final boolean getDreamsActivatedOnPosturedByDefault() {
        return ((Boolean) this.dreamsActivatedOnPosturedByDefault$delegate.getValue()).booleanValue();
    }

    private final boolean getDreamsActivatedOnSleepByDefault() {
        return ((Boolean) this.dreamsActivatedOnSleepByDefault$delegate.getValue()).booleanValue();
    }

    private final boolean getDreamsEnabledByDefault() {
        return ((Boolean) this.dreamsEnabledByDefault$delegate.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow getWhenToDreamSetting() {
        return FlowKt.flowOn(FlowKt.combine(this.secureSettingsRepository.boolSetting("screensaver_activate_on_sleep", getDreamsActivatedOnSleepByDefault()), this.secureSettingsRepository.boolSetting("screensaver_activate_on_dock", getDreamsActivatedOnDockByDefault()), this.secureSettingsRepository.boolSetting("screensaver_activate_on_postured", getDreamsActivatedOnPosturedByDefault()), new AnonymousClass1(4, null)), this.bgDispatcher);
    }

    @Override // com.android.systemui.dreams.data.repository.DreamSettingsRepository
    public Flow getDreamsEnabled() {
        return FlowKt.flowOn(this.secureSettingsRepository.boolSetting("screensaver_enabled", getDreamsEnabledByDefault()), this.bgDispatcher);
    }

    @Override // com.android.systemui.dreams.data.repository.DreamSettingsRepository
    public Flow getWhenToDreamState() {
        return FlowKt.flowOn(LatestConflatedKt.flatMapLatestConflated(getDreamsEnabled(), new C13221(null)), this.bgDispatcher);
    }
}
