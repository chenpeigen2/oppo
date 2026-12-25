package com.android.systemui.user.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RefreshUsersScheduler {
    public static final Companion Companion = new Companion();
    private final CoroutineScope applicationScope;
    public boolean isPaused;
    private final CoroutineDispatcher mainDispatcher;
    private final UserRepository repository;
    private Job scheduledUnpauseJob;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.RefreshUsersScheduler$pause$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.user.domain.interactor.RefreshUsersScheduler$pause$1$1, reason: invalid class name and collision with other inner class name */
        final class C05891 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ RefreshUsersScheduler this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05891(RefreshUsersScheduler refreshUsersScheduler, Continuation continuation) {
                super(2, continuation);
                this.this$0 = refreshUsersScheduler;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05891(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05891) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(3000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.unpauseAndRefresh();
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RefreshUsersScheduler.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            RefreshUsersScheduler refreshUsersScheduler = RefreshUsersScheduler.this;
            refreshUsersScheduler.isPaused = true;
            Job job = refreshUsersScheduler.scheduledUnpauseJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            RefreshUsersScheduler refreshUsersScheduler2 = RefreshUsersScheduler.this;
            refreshUsersScheduler2.scheduledUnpauseJob = CoroutineTracingKt.launchTraced$default(refreshUsersScheduler2.applicationScope, null, null, null, new C05891(RefreshUsersScheduler.this, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.RefreshUsersScheduler$refreshIfNotPaused$1, reason: invalid class name and case insensitive filesystem */
    final class C17071 extends SuspendLambda implements Function2 {
        int label;

        public C17071(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RefreshUsersScheduler.this.new C17071(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17071) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            RefreshUsersScheduler refreshUsersScheduler = RefreshUsersScheduler.this;
            if (refreshUsersScheduler.isPaused) {
                return Unit.INSTANCE;
            }
            ((UserRepositoryImpl) refreshUsersScheduler.repository).refreshUsers();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.domain.interactor.RefreshUsersScheduler$unpauseAndRefresh$1, reason: invalid class name and case insensitive filesystem */
    final class C17081 extends SuspendLambda implements Function2 {
        int label;

        public C17081(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RefreshUsersScheduler.this.new C17081(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17081) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            RefreshUsersScheduler refreshUsersScheduler = RefreshUsersScheduler.this;
            refreshUsersScheduler.isPaused = false;
            refreshUsersScheduler.refreshIfNotPaused();
            return Unit.INSTANCE;
        }
    }

    public RefreshUsersScheduler(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, UserRepository userRepository) {
        this.applicationScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.repository = userRepository;
    }

    public final void pause() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.mainDispatcher, null, new AnonymousClass1(null), 5);
    }

    public final void refreshIfNotPaused() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.mainDispatcher, null, new C17071(null), 5);
    }

    public final void unpauseAndRefresh() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.mainDispatcher, null, new C17081(null), 5);
    }
}
