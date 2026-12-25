package com.android.app.displaylib;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplaysWithDecorationsRepositoryCompat {
    private final CoroutineScope bgApplicationScope;
    private Job collectorJob;
    private final DisplaysWithDecorationsRepository displayRepository;
    private final Mutex mutex = MutexKt.Mutex(false);
    private final ConcurrentHashMap<DisplayDecorationListener, CoroutineDispatcher> displayDecorationListenersWithDispatcher = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat$registerDisplayDecorationListener$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineDispatcher $dispatcher;
        final /* synthetic */ Ref$ObjectRef<Set<Integer>> $initialDisplayIdsForListener;
        final /* synthetic */ DisplayDecorationListener $listener;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$ObjectRef ref$ObjectRef, DisplayDecorationListener displayDecorationListener, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
            super(2, continuation);
            this.$initialDisplayIdsForListener = ref$ObjectRef;
            this.$listener = displayDecorationListener;
            this.$dispatcher = coroutineDispatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DisplaysWithDecorationsRepositoryCompat.this.new AnonymousClass1(this.$initialDisplayIdsForListener, this.$listener, this.$dispatcher, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x00a3  */
        /* JADX WARN: Type inference failed for: r13v6, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 220
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat$unregisterDisplayDecorationListener$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    final class C11391 extends SuspendLambda implements Function2 {
        final /* synthetic */ DisplayDecorationListener $listener;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11391(DisplayDecorationListener displayDecorationListener, Continuation continuation) {
            super(2, continuation);
            this.$listener = displayDecorationListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DisplaysWithDecorationsRepositoryCompat.this.new C11391(this.$listener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DisplaysWithDecorationsRepositoryCompat displaysWithDecorationsRepositoryCompat;
            Mutex mutex;
            DisplayDecorationListener displayDecorationListener;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = DisplaysWithDecorationsRepositoryCompat.this.mutex;
                displaysWithDecorationsRepositoryCompat = DisplaysWithDecorationsRepositoryCompat.this;
                DisplayDecorationListener displayDecorationListener2 = this.$listener;
                this.L$0 = mutex2;
                this.L$1 = displaysWithDecorationsRepositoryCompat;
                this.L$2 = displayDecorationListener2;
                this.I$0 = 0;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                displayDecorationListener = displayDecorationListener2;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                displayDecorationListener = (DisplayDecorationListener) this.L$2;
                displaysWithDecorationsRepositoryCompat = (DisplaysWithDecorationsRepositoryCompat) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                displaysWithDecorationsRepositoryCompat.displayDecorationListenersWithDispatcher.remove(displayDecorationListener);
                if (displaysWithDecorationsRepositoryCompat.displayDecorationListenersWithDispatcher.isEmpty()) {
                    Job job = displaysWithDecorationsRepositoryCompat.collectorJob;
                    if (job != null) {
                        Job.Key key = Job.Key;
                        job.cancel(null);
                    }
                    displaysWithDecorationsRepositoryCompat.collectorJob = null;
                }
                mutex.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    public DisplaysWithDecorationsRepositoryCompat(CoroutineScope coroutineScope, DisplaysWithDecorationsRepository displaysWithDecorationsRepository) {
        this.bgApplicationScope = coroutineScope;
        this.displayRepository = displaysWithDecorationsRepository;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void access$startCollectingIfNeeded(DisplaysWithDecorationsRepositoryCompat displaysWithDecorationsRepositoryCompat, Set set) {
        Job job = displaysWithDecorationsRepositoryCompat.collectorJob;
        if (job == null || !job.isActive()) {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = set;
            displaysWithDecorationsRepositoryCompat.collectorJob = BuildersKt.launch$default(displaysWithDecorationsRepositoryCompat.bgApplicationScope, null, null, new DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1(displaysWithDecorationsRepositoryCompat, ref$ObjectRef, null), 3);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.Set] */
    public final void registerDisplayDecorationListener(DisplayDecorationListener displayDecorationListener, CoroutineDispatcher coroutineDispatcher) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = SetsKt__SetsKt.emptySet();
        BuildersKt.launch$default(this.bgApplicationScope, null, null, new AnonymousClass1(ref$ObjectRef, displayDecorationListener, coroutineDispatcher, null), 3);
    }

    public final void unregisterDisplayDecorationListener(DisplayDecorationListener displayDecorationListener) {
        BuildersKt.launch$default(this.bgApplicationScope, null, null, new C11391(displayDecorationListener, null), 3);
    }
}
