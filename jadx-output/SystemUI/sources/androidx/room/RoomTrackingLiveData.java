package androidx.room;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.lifecycle.LiveData;
import androidx.room.InvalidationTracker;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class RoomTrackingLiveData extends LiveData {
    private final InvalidationLiveDataContainer container;
    private final RoomDatabase database;
    public final boolean inTransaction;
    private final CoroutineContext launchContext;
    private final InvalidationTracker.Observer observer;
    private final AtomicBoolean invalid = new AtomicBoolean(true);
    private final AtomicBoolean computing = new AtomicBoolean(false);
    private final AtomicBoolean registeredObserver = new AtomicBoolean(false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.room.RoomTrackingLiveData$onActive$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RoomTrackingLiveData.this.new AnonymousClass1(continuation);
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
                RoomTrackingLiveData roomTrackingLiveData = RoomTrackingLiveData.this;
                this.label = 1;
                if (RoomTrackingLiveData.access$refresh(roomTrackingLiveData, this) == coroutine_suspended) {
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

    public RoomTrackingLiveData(RoomDatabase roomDatabase, InvalidationLiveDataContainer invalidationLiveDataContainer, boolean z, final String[] strArr) {
        this.database = roomDatabase;
        this.container = invalidationLiveDataContainer;
        this.inTransaction = z;
        this.observer = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.RoomTrackingLiveData$observer$1
            @Override // androidx.room.InvalidationTracker.Observer
            public final void onInvalidated(Set set) {
                ArchTaskExecutor archTaskExecutor = ArchTaskExecutor.getInstance();
                RoomTrackingLiveData$observer$1$$ExternalSyntheticLambda0 roomTrackingLiveData$observer$1$$ExternalSyntheticLambda0 = new RoomTrackingLiveData$observer$1$$ExternalSyntheticLambda0();
                roomTrackingLiveData$observer$1$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                if (archTaskExecutor.mDelegate.isMainThread()) {
                    roomTrackingLiveData$observer$1$$ExternalSyntheticLambda0.run();
                } else {
                    archTaskExecutor.postToMainThread(roomTrackingLiveData$observer$1$$ExternalSyntheticLambda0);
                }
            }
        };
        this.launchContext = roomDatabase.inCompatibilityMode() ? z ? roomDatabase.getTransactionContext$room_runtime() : roomDatabase.getQueryContext() : EmptyCoroutineContext.INSTANCE;
    }

    public static final void access$invalidated(RoomTrackingLiveData roomTrackingLiveData) {
        boolean z = roomTrackingLiveData.mActiveCount > 0;
        if (roomTrackingLiveData.invalid.compareAndSet(false, true) && z) {
            BuildersKt.launch$default(roomTrackingLiveData.database.getCoroutineScope(), roomTrackingLiveData.launchContext, null, new RoomTrackingLiveData$invalidated$1(roomTrackingLiveData, null), 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065 A[Catch: all -> 0x0033, Exception -> 0x0035, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0035, blocks: (B:12:0x002c, B:28:0x0065), top: B:46:0x002c, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007d A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002c, B:26:0x005d, B:28:0x0065, B:35:0x007d, B:32:0x0073, B:33:0x007a), top: B:45:0x0026, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005b -> B:26:0x005d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x008c -> B:40:0x008d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$refresh(androidx.room.RoomTrackingLiveData r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r8.getClass()
            boolean r0 = r9 instanceof androidx.room.RoomTrackingLiveData$refresh$1
            if (r0 == 0) goto L16
            r0 = r9
            androidx.room.RoomTrackingLiveData$refresh$1 r0 = (androidx.room.RoomTrackingLiveData$refresh$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.room.RoomTrackingLiveData$refresh$1 r0 = new androidx.room.RoomTrackingLiveData$refresh$1
            r0.<init>(r8, r9)
        L1b:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 != r5) goto L37
            int r2 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            r7 = r2
            r2 = r9
            r9 = r7
            goto L5d
        L33:
            r9 = move-exception
            goto L86
        L35:
            r9 = move-exception
            goto L73
        L37:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r3
        L3d:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.concurrent.atomic.AtomicBoolean r9 = r8.registeredObserver
            boolean r9 = r9.compareAndSet(r4, r5)
            if (r9 == 0) goto L53
            androidx.room.RoomDatabase r9 = r8.database
            androidx.room.InvalidationTracker r9 = r9.getInvalidationTracker()
            androidx.room.InvalidationTracker$Observer r2 = r8.observer
            r9.addWeakObserver(r2)
        L53:
            java.util.concurrent.atomic.AtomicBoolean r9 = r8.computing
            boolean r9 = r9.compareAndSet(r4, r5)
            if (r9 == 0) goto L8c
            r2 = r3
            r9 = r4
        L5d:
            java.util.concurrent.atomic.AtomicBoolean r6 = r8.invalid     // Catch: java.lang.Throwable -> L33
            boolean r6 = r6.compareAndSet(r5, r4)     // Catch: java.lang.Throwable -> L33
            if (r6 == 0) goto L7b
            r0.I$0 = r5     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            r0.label = r5     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            java.lang.Object r9 = r8.compute(r0)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            if (r9 != r1) goto L70
            return r1
        L70:
            r2 = r9
            r9 = r5
            goto L5d
        L73:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L33
            java.lang.String r1 = "Exception while computing database live data."
            r0.<init>(r1, r9)     // Catch: java.lang.Throwable -> L33
            throw r0     // Catch: java.lang.Throwable -> L33
        L7b:
            if (r9 == 0) goto L80
            r8.postValue(r2)     // Catch: java.lang.Throwable -> L33
        L80:
            java.util.concurrent.atomic.AtomicBoolean r2 = r8.computing
            r2.set(r4)
            goto L8d
        L86:
            java.util.concurrent.atomic.AtomicBoolean r8 = r8.computing
            r8.set(r4)
            throw r9
        L8c:
            r9 = r4
        L8d:
            if (r9 == 0) goto L97
            java.util.concurrent.atomic.AtomicBoolean r9 = r8.invalid
            boolean r9 = r9.get()
            if (r9 != 0) goto L53
        L97:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomTrackingLiveData.access$refresh(androidx.room.RoomTrackingLiveData, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public abstract Object compute(Continuation continuation);

    public final RoomDatabase getDatabase() {
        return this.database;
    }

    public final boolean getInTransaction() {
        return this.inTransaction;
    }

    @Override // androidx.lifecycle.LiveData
    public final void onActive() {
        this.container.onActive(this);
        BuildersKt.launch$default(this.database.getCoroutineScope(), this.launchContext, null, new AnonymousClass1(null), 2);
    }

    @Override // androidx.lifecycle.LiveData
    public final void onInactive() {
        this.container.onInactive(this);
    }
}
