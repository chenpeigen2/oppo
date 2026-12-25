package com.android.systemui.util.settings.repository;

import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.settings.SettingsProxyExt;
import com.android.systemui.util.settings.UserSettingsProxy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class UserAwareSettingsRepository {
    private final CoroutineDispatcher backgroundDispatcher;
    private final CoroutineContext bgContext;
    private final UserRepository userRepository;
    private final UserSettingsProxy userSettings;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.repository.UserAwareSettingsRepository$getInt$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $defaultValue;
        final /* synthetic */ String $name;
        int label;
        final /* synthetic */ UserAwareSettingsRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, UserAwareSettingsRepository userAwareSettingsRepository, String str, Continuation continuation) {
            super(2, continuation);
            this.this$0 = userAwareSettingsRepository;
            this.$name = str;
            this.$defaultValue = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$defaultValue, this.this$0, this.$name, continuation);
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
                return Boxing.boxInt(this.this$0.userSettings.getIntForUser(this.$name, this.$defaultValue, this.this$0.userRepository.getSelectedUserInfo().id));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.repository.UserAwareSettingsRepository$getString$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17542 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17542(String str, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserAwareSettingsRepository.this.new C17542(this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17542) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return UserAwareSettingsRepository.this.userSettings.getStringForUser(this.$name, UserAwareSettingsRepository.this.userRepository.getSelectedUserInfo().id);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.repository.UserAwareSettingsRepository$setBoolean$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17552 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ boolean $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17552(String str, Continuation continuation, boolean z) {
            super(2, continuation);
            this.$name = str;
            this.$value = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserAwareSettingsRepository.this.new C17552(this.$name, continuation, this.$value);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17552) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(UserAwareSettingsRepository.this.userSettings.putBoolForUser(this.$name, this.$value, UserAwareSettingsRepository.this.userRepository.getSelectedUserInfo().id));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.repository.UserAwareSettingsRepository$setInt$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17562 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ int $value;
        int label;
        final /* synthetic */ UserAwareSettingsRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17562(int i, UserAwareSettingsRepository userAwareSettingsRepository, String str, Continuation continuation) {
            super(2, continuation);
            this.this$0 = userAwareSettingsRepository;
            this.$name = str;
            this.$value = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C17562(this.$value, this.this$0, this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17562) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.this$0.userSettings.putIntForUser(this.$name, this.$value, this.this$0.userRepository.getSelectedUserInfo().id));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.repository.UserAwareSettingsRepository$setString$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17572 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17572(String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$value = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserAwareSettingsRepository.this.new C17572(this.$name, this.$value, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17572) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(UserAwareSettingsRepository.this.userSettings.putStringForUser(this.$name, this.$value, UserAwareSettingsRepository.this.userRepository.getSelectedUserInfo().id));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public UserAwareSettingsRepository(UserSettingsProxy userSettingsProxy, UserRepository userRepository, CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext) {
        this.userSettings = userSettingsProxy;
        this.userRepository = userRepository;
        this.backgroundDispatcher = coroutineDispatcher;
        this.bgContext = coroutineContext;
    }

    public static final /* synthetic */ UserSettingsProxy access$getUserSettings$p(UserAwareSettingsRepository userAwareSettingsRepository) {
        return userAwareSettingsRepository.userSettings;
    }

    public static final UserAwareSettingsRepository$settingObserver$$inlined$map$1 access$settingObserver(UserAwareSettingsRepository userAwareSettingsRepository, String str, int i, Function0 function0) {
        Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(userAwareSettingsRepository.userSettings, i, str), new UserAwareSettingsRepository$settingObserver$1(2, null));
        UserAwareSettingsRepository$settingObserver$$inlined$map$1 userAwareSettingsRepository$settingObserver$$inlined$map$1 = new UserAwareSettingsRepository$settingObserver$$inlined$map$1();
        userAwareSettingsRepository$settingObserver$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        userAwareSettingsRepository$settingObserver$$inlined$map$1.$settingsReader$inlined = function0;
        VarHandle.storeStoreFence();
        return userAwareSettingsRepository$settingObserver$$inlined$map$1;
    }

    public final Flow boolSetting(String str, boolean z) {
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.transformLatest(this.userRepository.selectedUserInfo(), new UserAwareSettingsRepository$boolSetting$$inlined$flatMapLatest$1(this, str, null, z))), this.backgroundDispatcher);
    }

    public final Object getInt(String str, int i, Continuation continuation) {
        return BuildersKt.withContext(this.bgContext, new AnonymousClass2(i, this, str, null), continuation);
    }

    public final Object getString(String str, Continuation continuation) {
        return BuildersKt.withContext(this.bgContext, new C17542(str, null), continuation);
    }

    public final Flow intSetting(String str, int i) {
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.transformLatest(this.userRepository.selectedUserInfo(), new UserAwareSettingsRepository$intSetting$$inlined$flatMapLatest$1(i, this, str, null))), this.backgroundDispatcher);
    }

    public final Object setBoolean(String str, boolean z, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.bgContext, new C17552(str, null, z), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object setInt(String str, int i, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.bgContext, new C17562(i, this, str, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object setString(String str, String str2, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.bgContext, new C17572(str, str2, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Flow stringSetting(String str, String str2) {
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.transformLatest(this.userRepository.selectedUserInfo(), new UserAwareSettingsRepository$stringSetting$$inlined$flatMapLatest$1(this, str, str2, null))), this.backgroundDispatcher);
    }
}
