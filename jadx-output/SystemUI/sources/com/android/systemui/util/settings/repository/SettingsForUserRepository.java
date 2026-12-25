package com.android.systemui.util.settings.repository;

import com.android.systemui.util.settings.SettingsProxyExt;
import com.android.systemui.util.settings.UserSettingsProxy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class SettingsForUserRepository {
    private final CoroutineContext backgroundContext;
    private final CoroutineDispatcher backgroundDispatcher;
    private final UserSettingsProxy userSettings;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.repository.SettingsForUserRepository$getBoolForUser$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $defaultValue;
        final /* synthetic */ String $name;
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, boolean z, int i, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$defaultValue = z;
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsForUserRepository.this.new AnonymousClass2(this.$name, this.$defaultValue, this.$userId, continuation);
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
                return Boxing.boxBoolean(SettingsForUserRepository.this.userSettings.getBoolForUser(this.$name, this.$defaultValue, this.$userId));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.repository.SettingsForUserRepository$getIntForUser$2, reason: invalid class name and case insensitive filesystem */
    final class C17492 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $defaultValue;
        final /* synthetic */ String $name;
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17492(String str, int i, int i2, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$defaultValue = i;
            this.$userId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsForUserRepository.this.new C17492(this.$name, this.$defaultValue, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17492) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxInt(SettingsForUserRepository.this.userSettings.getIntForUser(this.$name, this.$defaultValue, this.$userId));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.repository.SettingsForUserRepository$getStringForUser$2, reason: invalid class name and case insensitive filesystem */
    final class C17502 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17502(String str, int i, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsForUserRepository.this.new C17502(this.$name, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17502) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return SettingsForUserRepository.this.userSettings.getStringForUser(this.$name, this.$userId);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.repository.SettingsForUserRepository$setBoolForUser$2, reason: invalid class name and case insensitive filesystem */
    final class C17512 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ int $userId;
        final /* synthetic */ boolean $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17512(String str, boolean z, int i, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$value = z;
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsForUserRepository.this.new C17512(this.$name, this.$value, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17512) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(SettingsForUserRepository.this.userSettings.putBoolForUser(this.$name, this.$value, this.$userId));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.repository.SettingsForUserRepository$setIntForUser$2, reason: invalid class name and case insensitive filesystem */
    final class C17522 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ int $userId;
        final /* synthetic */ int $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17522(String str, int i, int i2, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$value = i;
            this.$userId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsForUserRepository.this.new C17522(this.$name, this.$value, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17522) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(SettingsForUserRepository.this.userSettings.putIntForUser(this.$name, this.$value, this.$userId));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.repository.SettingsForUserRepository$setStringForUser$2, reason: invalid class name and case insensitive filesystem */
    final class C17532 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ int $userId;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17532(String str, String str2, int i, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$value = str2;
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsForUserRepository.this.new C17532(this.$name, this.$value, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17532) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(SettingsForUserRepository.this.userSettings.putStringForUser(this.$name, this.$value, this.$userId));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.repository.SettingsForUserRepository$settingObserver$1, reason: invalid class name */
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

    public SettingsForUserRepository(UserSettingsProxy userSettingsProxy, CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext) {
        this.userSettings = userSettingsProxy;
        this.backgroundDispatcher = coroutineDispatcher;
        this.backgroundContext = coroutineContext;
    }

    public final Flow boolSettingForUser(int i, String str, boolean z) {
        SettingsForUserRepository$$ExternalSyntheticLambda1 settingsForUserRepository$$ExternalSyntheticLambda1 = new SettingsForUserRepository$$ExternalSyntheticLambda1();
        settingsForUserRepository$$ExternalSyntheticLambda1.f$0 = this;
        settingsForUserRepository$$ExternalSyntheticLambda1.f$1 = str;
        settingsForUserRepository$$ExternalSyntheticLambda1.f$2 = z;
        settingsForUserRepository$$ExternalSyntheticLambda1.f$3 = i;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(settingObserver(str, i, settingsForUserRepository$$ExternalSyntheticLambda1)), this.backgroundDispatcher);
    }

    public final Object getBoolForUser(int i, String str, boolean z, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundContext, new AnonymousClass2(str, z, i, null), continuation);
    }

    public final Object getIntForUser(int i, String str, int i2, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundContext, new C17492(str, i2, i, null), continuation);
    }

    public final Object getStringForUser(int i, String str, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundContext, new C17502(str, i, null), continuation);
    }

    public final Flow intSettingForUser(int i, String str, int i2) {
        SettingsForUserRepository$$ExternalSyntheticLambda2 settingsForUserRepository$$ExternalSyntheticLambda2 = new SettingsForUserRepository$$ExternalSyntheticLambda2();
        settingsForUserRepository$$ExternalSyntheticLambda2.f$0 = this;
        settingsForUserRepository$$ExternalSyntheticLambda2.f$1 = str;
        settingsForUserRepository$$ExternalSyntheticLambda2.f$2 = i2;
        settingsForUserRepository$$ExternalSyntheticLambda2.f$3 = i;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(settingObserver(str, i, settingsForUserRepository$$ExternalSyntheticLambda2)), this.backgroundDispatcher);
    }

    public final Object setBoolForUser(int i, String str, boolean z, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundContext, new C17512(str, z, i, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object setIntForUser(int i, String str, int i2, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundContext, new C17522(str, i2, i, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object setStringForUser(int i, String str, String str2, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundContext, new C17532(str, str2, i, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final <T> Flow settingObserver(String str, int i, Function0 function0) {
        Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(this.userSettings, i, str), new AnonymousClass1(2, null));
        SettingsForUserRepository$settingObserver$$inlined$map$1 settingsForUserRepository$settingObserver$$inlined$map$1 = new SettingsForUserRepository$settingObserver$$inlined$map$1();
        settingsForUserRepository$settingObserver$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        settingsForUserRepository$settingObserver$$inlined$map$1.$settingsReader$inlined = function0;
        VarHandle.storeStoreFence();
        return settingsForUserRepository$settingObserver$$inlined$map$1;
    }

    public final Flow stringSettingForUser(int i, String str, String str2) {
        SettingsForUserRepository$$ExternalSyntheticLambda0 settingsForUserRepository$$ExternalSyntheticLambda0 = new SettingsForUserRepository$$ExternalSyntheticLambda0();
        settingsForUserRepository$$ExternalSyntheticLambda0.f$0 = this;
        settingsForUserRepository$$ExternalSyntheticLambda0.f$1 = str;
        settingsForUserRepository$$ExternalSyntheticLambda0.f$2 = str2;
        settingsForUserRepository$$ExternalSyntheticLambda0.f$3 = i;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(settingObserver(str, i, settingsForUserRepository$$ExternalSyntheticLambda0)), this.backgroundDispatcher);
    }
}
