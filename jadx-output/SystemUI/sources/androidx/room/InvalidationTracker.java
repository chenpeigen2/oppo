package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LiveData;
import androidx.room.coroutines.RunBlockingUninterruptible_androidKt;
import androidx.room.support.AutoCloser;
import androidx.sqlite.SQLiteConnection;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class InvalidationTracker {
    public static final Companion Companion = new Companion();
    private AutoCloser autoCloser;
    private final RoomDatabase database;
    private final TriggerBasedInvalidationTracker implementation;
    private final InvalidationLiveDataContainer invalidationLiveDataContainer;
    private MultiInstanceInvalidationClient multiInstanceInvalidationClient;
    private Intent multiInstanceInvalidationIntent;
    private final Map<Observer, ObserverWrapper> observerMap;
    private final ReentrantLock observerMapLock;
    private final Function0 onRefreshCompleted;
    private final Function0 onRefreshScheduled;
    private final Map<String, String> shadowTablesMap;
    private final String[] tableNames;
    private final Object trackerLock;
    private final Map<String, Set<String>> viewTables;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.room.InvalidationTracker$addObserver$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return InvalidationTracker.this.new AnonymousClass1(continuation);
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
                TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = InvalidationTracker.this.implementation;
                this.label = 1;
                if (triggerBasedInvalidationTracker.syncTriggers$room_runtime(this) == coroutine_suspended) {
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
    /* renamed from: androidx.room.InvalidationTracker$removeObserver$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    final class C11281 extends SuspendLambda implements Function2 {
        int label;

        public C11281(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return InvalidationTracker.this.new C11281(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11281) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = InvalidationTracker.this.implementation;
                this.label = 1;
                if (triggerBasedInvalidationTracker.syncTriggers$room_runtime(this) == coroutine_suspended) {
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

    /* renamed from: $r8$lambda$S0GAeZVlYzHdkENrWO-BCuj8x5g, reason: not valid java name */
    public static Unit m4695$r8$lambda$S0GAeZVlYzHdkENrWOBCuj8x5g(InvalidationTracker invalidationTracker) {
        AutoCloser autoCloser = invalidationTracker.autoCloser;
        if (autoCloser != null) {
            autoCloser.decrementCountAndScheduleClose();
        }
        return Unit.INSTANCE;
    }

    public static boolean $r8$lambda$rV938R3HpEbbZMJ5mxkZVyQwHqY(InvalidationTracker invalidationTracker) {
        return !invalidationTracker.database.inCompatibilityMode() || invalidationTracker.database.isOpenInternal$room_runtime();
    }

    public static Unit $r8$lambda$z_vz9Tqx65AifWN0It6OfeI4bTk(InvalidationTracker invalidationTracker) {
        AutoCloser autoCloser = invalidationTracker.autoCloser;
        if (autoCloser != null) {
            autoCloser.incrementCountAndEnsureDbIsOpen();
        }
        return Unit.INSTANCE;
    }

    public InvalidationTracker(RoomDatabase roomDatabase, Map<String, String> map, Map<String, Set<String>> map2, String... strArr) {
        this.database = roomDatabase;
        this.shadowTablesMap = map;
        this.viewTables = map2;
        this.tableNames = strArr;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = new TriggerBasedInvalidationTracker(roomDatabase, map, map2, strArr, roomDatabase.getUseTempTrackingTable$room_runtime(), new InvalidationTracker$implementation$1(1, this, InvalidationTracker.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0));
        this.implementation = triggerBasedInvalidationTracker;
        this.observerMap = new LinkedHashMap();
        this.observerMapLock = new ReentrantLock();
        InvalidationTracker$$ExternalSyntheticLambda0 invalidationTracker$$ExternalSyntheticLambda0 = new InvalidationTracker$$ExternalSyntheticLambda0(0);
        invalidationTracker$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.onRefreshScheduled = invalidationTracker$$ExternalSyntheticLambda0;
        InvalidationTracker$$ExternalSyntheticLambda0 invalidationTracker$$ExternalSyntheticLambda02 = new InvalidationTracker$$ExternalSyntheticLambda0(1);
        invalidationTracker$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.onRefreshCompleted = invalidationTracker$$ExternalSyntheticLambda02;
        this.invalidationLiveDataContainer = new InvalidationLiveDataContainer(roomDatabase);
        this.trackerLock = new Object();
        InvalidationTracker$$ExternalSyntheticLambda0 invalidationTracker$$ExternalSyntheticLambda03 = new InvalidationTracker$$ExternalSyntheticLambda0(2);
        invalidationTracker$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        triggerBasedInvalidationTracker.setOnAllowRefresh$room_runtime(invalidationTracker$$ExternalSyntheticLambda03);
    }

    public static final void access$notifyInvalidatedObservers(InvalidationTracker invalidationTracker, Set set) {
        ReentrantLock reentrantLock = invalidationTracker.observerMapLock;
        reentrantLock.lock();
        try {
            List list = CollectionsKt___CollectionsKt.toList(invalidationTracker.observerMap.values());
            reentrantLock.unlock();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((ObserverWrapper) it.next()).notifyByTableIds$room_runtime(set);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final void access$onAutoCloseCallback(InvalidationTracker invalidationTracker) {
        synchronized (invalidationTracker.trackerLock) {
            try {
                MultiInstanceInvalidationClient multiInstanceInvalidationClient = invalidationTracker.multiInstanceInvalidationClient;
                if (multiInstanceInvalidationClient != null) {
                    List<Observer> allObservers = invalidationTracker.getAllObservers();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : allObservers) {
                        Observer observer = (Observer) obj;
                        observer.getClass();
                        if (!(observer instanceof MultiInstanceInvalidationClient$observer$1)) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        multiInstanceInvalidationClient.stop();
                    }
                }
                invalidationTracker.implementation.resetSync$room_runtime();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final List<Observer> getAllObservers() {
        ReentrantLock reentrantLock = this.observerMapLock;
        reentrantLock.lock();
        try {
            return CollectionsKt___CollectionsKt.toList(this.observerMap.keySet());
        } finally {
            reentrantLock.unlock();
        }
    }

    public void addObserver(Observer observer) {
        if (addObserverOnly(observer)) {
            RunBlockingUninterruptible_androidKt.runBlockingUninterruptible(new AnonymousClass1(null));
        }
    }

    public final boolean addObserverOnly(Observer observer) {
        Pair<String[], int[]> pairValidateTableNames$room_runtime = this.implementation.validateTableNames$room_runtime(observer.getTables$room_runtime());
        String[] strArr = (String[]) pairValidateTableNames$room_runtime.component1();
        int[] iArr = (int[]) pairValidateTableNames$room_runtime.component2();
        ObserverWrapper observerWrapper = new ObserverWrapper(observer, iArr, strArr);
        ReentrantLock reentrantLock = this.observerMapLock;
        reentrantLock.lock();
        try {
            boolean zContainsKey = this.observerMap.containsKey(observer);
            Map<Observer, ObserverWrapper> map = this.observerMap;
            ObserverWrapper observerWrapperPut = zContainsKey ? (ObserverWrapper) MapsKt__MapsKt.getValue(map, observer) : map.put(observer, observerWrapper);
            reentrantLock.unlock();
            return observerWrapperPut == null && this.implementation.onObserverAdded$room_runtime(iArr);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void addRemoteObserver$room_runtime(Observer observer) {
        observer.getClass();
        if (observer instanceof MultiInstanceInvalidationClient$observer$1) {
            addObserverOnly(observer);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("isRemote was false of observer argument");
        }
    }

    public void addWeakObserver(Observer observer) {
        addObserver(new WeakObserver(this, observer));
    }

    public final Flow createFlow(String[] strArr, boolean z) {
        Pair<String[], int[]> pairValidateTableNames$room_runtime = this.implementation.validateTableNames$room_runtime(strArr);
        String[] strArr2 = (String[]) pairValidateTableNames$room_runtime.component1();
        Flow flowCreateFlow$room_runtime = this.implementation.createFlow$room_runtime(strArr2, (int[]) pairValidateTableNames$room_runtime.component2(), z);
        MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.multiInstanceInvalidationClient;
        Flow flowCreateFlow = multiInstanceInvalidationClient != null ? multiInstanceInvalidationClient.createFlow(strArr2) : null;
        return flowCreateFlow != null ? FlowKt.merge(flowCreateFlow$room_runtime, flowCreateFlow) : flowCreateFlow$room_runtime;
    }

    public <T> LiveData createLiveData(String[] strArr, boolean z, Callable<T> callable) {
        this.implementation.validateTableNames$room_runtime(strArr);
        return this.invalidationLiveDataContainer.create(strArr, z, callable);
    }

    public final RoomDatabase getDatabase$room_runtime() {
        return this.database;
    }

    public final String[] getTableNames$room_runtime() {
        return this.tableNames;
    }

    public final void initMultiInstanceInvalidation$room_runtime(Context context, String str, Intent intent) {
        this.multiInstanceInvalidationIntent = intent;
        this.multiInstanceInvalidationClient = new MultiInstanceInvalidationClient(context, str, this);
    }

    public final void internalInit$room_runtime(SQLiteConnection sQLiteConnection) {
        this.implementation.configureConnection(sQLiteConnection);
        synchronized (this.trackerLock) {
            try {
                MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.multiInstanceInvalidationClient;
                if (multiInstanceInvalidationClient != null) {
                    Intent intent = this.multiInstanceInvalidationIntent;
                    if (intent == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    multiInstanceInvalidationClient.start(intent);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void notifyObserversByTableNames$room_runtime(Set<String> set) {
        ReentrantLock reentrantLock = this.observerMapLock;
        reentrantLock.lock();
        try {
            List<ObserverWrapper> list = CollectionsKt___CollectionsKt.toList(this.observerMap.values());
            reentrantLock.unlock();
            for (ObserverWrapper observerWrapper : list) {
                Observer observer$room_runtime = observerWrapper.getObserver$room_runtime();
                observer$room_runtime.getClass();
                if (!(observer$room_runtime instanceof MultiInstanceInvalidationClient$observer$1)) {
                    observerWrapper.notifyByTableNames$room_runtime(set);
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final Object refresh(String[] strArr, Continuation continuation) {
        return this.implementation.refreshInvalidation$room_runtime(strArr, this.onRefreshScheduled, this.onRefreshCompleted, continuation);
    }

    public final void refreshAsync() {
        this.implementation.refreshInvalidationAsync$room_runtime(this.onRefreshScheduled, this.onRefreshCompleted);
    }

    public final void refreshVersionsAsync() {
        this.implementation.refreshInvalidationAsync$room_runtime(this.onRefreshScheduled, this.onRefreshCompleted);
    }

    public void removeObserver(Observer observer) {
        ReentrantLock reentrantLock = this.observerMapLock;
        reentrantLock.lock();
        try {
            ObserverWrapper observerWrapperRemove = this.observerMap.remove(observer);
            if (observerWrapperRemove == null || !this.implementation.onObserverRemoved$room_runtime(observerWrapperRemove.getTableIds$room_runtime())) {
                return;
            }
            RunBlockingUninterruptible_androidKt.runBlockingUninterruptible(new C11281(null));
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void setAutoCloser$room_runtime(AutoCloser autoCloser) {
        this.autoCloser = autoCloser;
        autoCloser.setAutoCloseCallback(new InvalidationTracker$setAutoCloser$1(0, this, InvalidationTracker.class, "onAutoCloseCallback", "onAutoCloseCallback()V", 0));
    }

    public final void stop$room_runtime() {
        MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.multiInstanceInvalidationClient;
        if (multiInstanceInvalidationClient != null) {
            multiInstanceInvalidationClient.stop();
        }
    }

    public final Object sync$room_runtime(Continuation continuation) {
        Object objSyncTriggers$room_runtime = this.implementation.syncTriggers$room_runtime(continuation);
        return objSyncTriggers$room_runtime == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSyncTriggers$room_runtime : Unit.INSTANCE;
    }

    @Deprecated
    public <T> LiveData createLiveData(String[] strArr, Callable<T> callable) {
        return createLiveData(strArr, false, (Callable) callable);
    }

    public final <T> LiveData createLiveData(String[] strArr, boolean z, Function1 function1) {
        this.implementation.validateTableNames$room_runtime(strArr);
        return this.invalidationLiveDataContainer.create(strArr, z, function1);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public abstract class Observer {
        private final String[] tables;

        public Observer(String str, String... strArr) {
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.add(str);
            spreadBuilder.addSpread(strArr);
            this((String[]) spreadBuilder.list.toArray(new String[spreadBuilder.list.size()]));
        }

        public final String[] getTables$room_runtime() {
            return this.tables;
        }

        public abstract void onInvalidated(Set<String> set);

        public Observer(String[] strArr) {
            this.tables = strArr;
        }
    }

    public final Flow createFlow(String... strArr) {
        return createFlow(strArr, true);
    }

    @Deprecated
    public InvalidationTracker(RoomDatabase roomDatabase, String... strArr) {
        this(roomDatabase, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), (String[]) Arrays.copyOf(strArr, strArr.length));
    }
}
