package com.android.systemui.communal.data.repository;

import android.content.SharedPreferences;
import com.android.systemui.communal.data.repository.SetupState;
import com.android.systemui.domain.interactor.SharedPreferencesInteractor;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.time.Instant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ContextualSetupRepositoryImpl implements ContextualSetupRepository {
    public static final String CONTEXTUAL_SETUP_PREFS = "contextual_setup_prefs";
    public static final Companion Companion = new Companion();
    private final CoroutineDispatcher backgroundDispatcher;
    private final Mutex failureCountMutex = MutexKt.Mutex(false);
    private final SharedPreferencesInteractor sharedPreferencesInteractor;
    private final SystemClock systemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.ContextualSetupRepositoryImpl$incrementFailureCount$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $id;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ContextualSetupRepositoryImpl.this.new AnonymousClass2(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            ContextualSetupRepositoryImpl contextualSetupRepositoryImpl;
            String str;
            int i;
            Throwable th;
            Mutex mutex2;
            String str2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutex = ContextualSetupRepositoryImpl.this.failureCountMutex;
                    contextualSetupRepositoryImpl = ContextualSetupRepositoryImpl.this;
                    str = this.$id;
                    this.L$0 = mutex;
                    this.L$1 = contextualSetupRepositoryImpl;
                    this.L$2 = str;
                    this.I$0 = 0;
                    this.label = 1;
                    if (mutex.lock(null, this) != coroutine_suspended) {
                        i = 0;
                    }
                    return coroutine_suspended;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str2 = (String) this.L$1;
                    mutex2 = (Mutex) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        SharedPreferences sharedPreferences = (SharedPreferences) obj;
                        int i3 = sharedPreferences.getInt(str2, 0) + 1;
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putInt(str2, i3);
                        editorEdit.apply();
                        Integer numBoxInt = Boxing.boxInt(i3);
                        mutex2.unlock(null);
                        return numBoxInt;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                i = this.I$0;
                str = (String) this.L$2;
                contextualSetupRepositoryImpl = (ContextualSetupRepositoryImpl) this.L$1;
                Mutex mutex3 = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
                contextualSetupRepositoryImpl.getClass();
                String str3 = "failure_count_" + str;
                this.L$0 = mutex;
                this.L$1 = str3;
                this.L$2 = null;
                this.I$0 = i;
                this.I$1 = 0;
                this.label = 2;
                Object objAccess$getPrefs = ContextualSetupRepositoryImpl.access$getPrefs(contextualSetupRepositoryImpl, this);
                if (objAccess$getPrefs != coroutine_suspended) {
                    Mutex mutex4 = mutex;
                    obj = objAccess$getPrefs;
                    mutex2 = mutex4;
                    str2 = str3;
                    SharedPreferences sharedPreferences2 = (SharedPreferences) obj;
                    int i32 = sharedPreferences2.getInt(str2, 0) + 1;
                    SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                    editorEdit2.putInt(str2, i32);
                    editorEdit2.apply();
                    Integer numBoxInt2 = Boxing.boxInt(i32);
                    mutex2.unlock(null);
                    return numBoxInt2;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                Mutex mutex5 = mutex;
                th = th3;
                mutex2 = mutex5;
                mutex2.unlock(null);
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.ContextualSetupRepositoryImpl$updateState$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12682 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $id;
        final /* synthetic */ SetupState $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12682(String str, SetupState setupState, Continuation continuation) {
            super(2, continuation);
            this.$id = str;
            this.$state = setupState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ContextualSetupRepositoryImpl.this.new C12682(this.$id, this.$state, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12682) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ContextualSetupRepositoryImpl contextualSetupRepositoryImpl = ContextualSetupRepositoryImpl.this;
                this.label = 1;
                obj = ContextualSetupRepositoryImpl.access$getPrefs(contextualSetupRepositoryImpl, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            ContextualSetupRepositoryImpl contextualSetupRepositoryImpl2 = ContextualSetupRepositoryImpl.this;
            String str = this.$id;
            SetupState setupState = this.$state;
            SharedPreferences.Editor editorEdit = ((SharedPreferences) obj).edit();
            contextualSetupRepositoryImpl2.getClass();
            String str2 = "state_" + str;
            String storageValue = setupState.toStorageValue();
            if (storageValue != null) {
                editorEdit.putString(str2, storageValue);
            } else {
                editorEdit.remove(str2);
            }
            editorEdit.apply();
            return Unit.INSTANCE;
        }
    }

    public ContextualSetupRepositoryImpl(SharedPreferencesInteractor sharedPreferencesInteractor, CoroutineDispatcher coroutineDispatcher, SystemClock systemClock) {
        this.sharedPreferencesInteractor = sharedPreferencesInteractor;
        this.backgroundDispatcher = coroutineDispatcher;
        this.systemClock = systemClock;
    }

    public static final Object access$getPrefs(ContextualSetupRepositoryImpl contextualSetupRepositoryImpl, SuspendLambda suspendLambda) {
        return FlowKt.first(contextualSetupRepositoryImpl.sharedPreferencesInteractor.sharedPreferences(CONTEXTUAL_SETUP_PREFS, 0), suspendLambda);
    }

    @Override // com.android.systemui.communal.data.repository.ContextualSetupRepository
    public Object complete(String str, Continuation continuation) {
        Object objUpdateState = updateState(str, SetupState.Completed.INSTANCE, continuation);
        return objUpdateState == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateState : Unit.INSTANCE;
    }

    @Override // com.android.systemui.communal.data.repository.ContextualSetupRepository
    public Object dismiss(String str, Continuation continuation) {
        Object objUpdateState = updateState(str, SetupState.Dismissed.INSTANCE, continuation);
        return objUpdateState == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateState : Unit.INSTANCE;
    }

    @Override // com.android.systemui.communal.data.repository.ContextualSetupRepository
    public Object incrementFailureCount(String str, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(str, null), continuation);
    }

    @Override // com.android.systemui.communal.data.repository.ContextualSetupRepository
    public Object reset(String str, Continuation continuation) {
        Object objUpdateState = updateState(str, SetupState.NotStarted.INSTANCE, continuation);
        return objUpdateState == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateState : Unit.INSTANCE;
    }

    @Override // com.android.systemui.communal.data.repository.ContextualSetupRepository
    public Flow setupState(String str) {
        return FlowKt.flowOn(FlowKt.transformLatest(this.sharedPreferencesInteractor.sharedPreferences(CONTEXTUAL_SETUP_PREFS, 0), new ContextualSetupRepositoryImpl$setupState$$inlined$flatMapLatest$1(this, str, null)), this.backgroundDispatcher);
    }

    @Override // com.android.systemui.communal.data.repository.ContextualSetupRepository
    /* renamed from: snooze-8Mi8wO0 */
    public Object mo5580snooze8Mi8wO0(String str, long j, Continuation continuation) {
        ((SystemClockImpl) this.systemClock).getClass();
        Instant instantPlusMillis = Instant.ofEpochMilli(System.currentTimeMillis()).plusMillis(Duration.m11083getInWholeMillisecondsimpl(j));
        instantPlusMillis.getClass();
        Object objUpdateState = updateState(str, new SetupState.Snoozed(instantPlusMillis), continuation);
        return objUpdateState == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateState : Unit.INSTANCE;
    }

    public final Object updateState(String str, SetupState setupState, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C12682(str, setupState, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
