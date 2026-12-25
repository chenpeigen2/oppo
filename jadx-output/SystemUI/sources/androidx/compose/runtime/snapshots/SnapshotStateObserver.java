package androidx.compose.runtime.snapshots;

import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMapKt;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DerivedState;
import androidx.compose.runtime.DerivedStateObserver;
import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.collection.ScopeMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SnapshotStateObserver {
    private final Function2 applyObserver;
    private ObserverHandle applyUnsubscribe;
    private ObservedScopeMap currentMap;
    public long currentMapThreadId;
    public boolean isPaused;
    private final MutableVector observedScopeMaps;
    private final Object observedScopeMapsLock;
    private final Function1 onChangedExecutor;
    private final AtomicReference<Object> pendingChanges = new AtomicReference<>(null);
    private final Function1 readObserver;
    public boolean sendingNotifications;

    /* renamed from: $r8$lambda$-caHJam8OLm9JPREN6fCMFoV83Y, reason: not valid java name */
    public static Unit m2707$r8$lambda$caHJam8OLm9JPREN6fCMFoV83Y(SnapshotStateObserver snapshotStateObserver) {
        do {
            synchronized (snapshotStateObserver.observedScopeMapsLock) {
                try {
                    if (!snapshotStateObserver.sendingNotifications) {
                        snapshotStateObserver.sendingNotifications = true;
                        try {
                            MutableVector mutableVector = snapshotStateObserver.observedScopeMaps;
                            Object[] objArr = mutableVector.content;
                            int size = mutableVector.getSize();
                            for (int i = 0; i < size; i++) {
                                ((ObservedScopeMap) objArr[i]).notifyInvalidatedScopes();
                            }
                            snapshotStateObserver.sendingNotifications = false;
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (snapshotStateObserver.drainChanges());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Unit $r8$lambda$O21urw2Cx4LPNsPHLB96kXfU0Q8(SnapshotStateObserver snapshotStateObserver, Set set) {
        Object obj;
        List listPlus;
        do {
            obj = snapshotStateObserver.pendingChanges.get();
            if (obj == null) {
                listPlus = set;
            } else if (obj instanceof Set) {
                listPlus = CollectionsKt__CollectionsKt.listOf((Object[]) new Set[]{obj, set});
            } else {
                if (!(obj instanceof List)) {
                    ComposerKt.composeRuntimeError("Unexpected notification");
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
                listPlus = CollectionsKt___CollectionsKt.plus((Collection) obj, (Iterable) CollectionsKt__CollectionsJVMKt.listOf(set));
            }
        } while (!snapshotStateObserver.pendingChanges.compareAndSet(obj, listPlus));
        if (snapshotStateObserver.drainChanges()) {
            Function1 function1 = snapshotStateObserver.onChangedExecutor;
            SnapshotStateObserver$$ExternalSyntheticLambda2 snapshotStateObserver$$ExternalSyntheticLambda2 = new SnapshotStateObserver$$ExternalSyntheticLambda2();
            snapshotStateObserver$$ExternalSyntheticLambda2.f$0 = snapshotStateObserver;
            VarHandle.storeStoreFence();
            function1.invoke(snapshotStateObserver$$ExternalSyntheticLambda2);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$kCGi67DOgnNRMvABLpKM_Jm22ow(SnapshotStateObserver snapshotStateObserver, Object obj) {
        if (!snapshotStateObserver.isPaused) {
            synchronized (snapshotStateObserver.observedScopeMapsLock) {
                ObservedScopeMap observedScopeMap = snapshotStateObserver.currentMap;
                observedScopeMap.getClass();
                observedScopeMap.recordRead(obj);
            }
        }
        return Unit.INSTANCE;
    }

    public SnapshotStateObserver(Function1 function1) {
        this.onChangedExecutor = function1;
        SnapshotStateObserver$$ExternalSyntheticLambda0 snapshotStateObserver$$ExternalSyntheticLambda0 = new SnapshotStateObserver$$ExternalSyntheticLambda0();
        snapshotStateObserver$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.applyObserver = snapshotStateObserver$$ExternalSyntheticLambda0;
        SnapshotStateObserver$$ExternalSyntheticLambda1 snapshotStateObserver$$ExternalSyntheticLambda1 = new SnapshotStateObserver$$ExternalSyntheticLambda1();
        snapshotStateObserver$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.readObserver = snapshotStateObserver$$ExternalSyntheticLambda1;
        this.observedScopeMaps = new MutableVector(new ObservedScopeMap[16], 0);
        this.observedScopeMapsLock = new Object();
        this.currentMapThreadId = -1L;
    }

    public final void clear(Object obj) {
        synchronized (this.observedScopeMapsLock) {
            try {
                MutableVector mutableVector = this.observedScopeMaps;
                int size = mutableVector.getSize();
                int i = 0;
                int i2 = 0;
                while (true) {
                    Object[] objArr = mutableVector.content;
                    if (i < size) {
                        ObservedScopeMap observedScopeMap = (ObservedScopeMap) objArr[i];
                        observedScopeMap.clearScopeObservations(obj);
                        if (!observedScopeMap.hasScopeObservations()) {
                            i2++;
                        } else if (i2 > 0) {
                            Object[] objArr2 = mutableVector.content;
                            objArr2[i - i2] = objArr2[i];
                        }
                        i++;
                    } else {
                        int i3 = size - i2;
                        ArraysKt___ArraysJvmKt.fill(objArr, (Object) null, i3, size);
                        mutableVector.setSize(i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void clearIf(Function1 function1) {
        synchronized (this.observedScopeMapsLock) {
            try {
                MutableVector mutableVector = this.observedScopeMaps;
                int size = mutableVector.getSize();
                int i = 0;
                int i2 = 0;
                while (true) {
                    Object[] objArr = mutableVector.content;
                    if (i < size) {
                        ObservedScopeMap observedScopeMap = (ObservedScopeMap) objArr[i];
                        observedScopeMap.removeScopeIf(function1);
                        if (!observedScopeMap.hasScopeObservations()) {
                            i2++;
                        } else if (i2 > 0) {
                            Object[] objArr2 = mutableVector.content;
                            objArr2[i - i2] = objArr2[i];
                        }
                        i++;
                    } else {
                        int i3 = size - i2;
                        ArraysKt___ArraysJvmKt.fill(objArr, (Object) null, i3, size);
                        mutableVector.setSize(i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean drainChanges() {
        boolean z;
        Set<? extends Object> set;
        synchronized (this.observedScopeMapsLock) {
            z = this.sendingNotifications;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            Object obj = this.pendingChanges.get();
            Set<? extends Object> set2 = null;
            objSubList = null;
            Object objSubList = null;
            if (obj != null) {
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        ComposerKt.composeRuntimeError("Unexpected notification");
                        Regex$$ExternalSyntheticBUOutline0.m$1();
                        return false;
                    }
                    List list = (List) obj;
                    Set<? extends Object> set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    set = set3;
                }
                if (this.pendingChanges.compareAndSet(obj, objSubList)) {
                    set2 = set;
                } else {
                    continue;
                }
            }
            if (set2 == null) {
                return z2;
            }
            synchronized (this.observedScopeMapsLock) {
                MutableVector mutableVector = this.observedScopeMaps;
                Object[] objArr = mutableVector.content;
                int size = mutableVector.getSize();
                for (int i = 0; i < size; i++) {
                    z2 = ((ObservedScopeMap) objArr[i]).recordInvalidation(set2) || z2;
                }
            }
        }
    }

    public final void notifyChanges(Set<? extends Object> set, Snapshot snapshot) {
        this.applyObserver.invoke(set, snapshot);
    }

    public final <T> void observeReads(T t, Function1 function1, Function0 function0) {
        Object obj;
        ObservedScopeMap observedScopeMap;
        boolean z;
        ObservedScopeMap observedScopeMap2;
        long j;
        Snapshot transparentObserverMutableSnapshot;
        long jCurrentThreadId = Thread_jvmKt.currentThreadId();
        synchronized (this.observedScopeMapsLock) {
            MutableVector mutableVector = this.observedScopeMaps;
            Object[] objArr = mutableVector.content;
            int size = mutableVector.getSize();
            int i = 0;
            while (true) {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = objArr[i];
                if (((ObservedScopeMap) obj).getOnChanged() == function1) {
                    break;
                } else {
                    i++;
                }
            }
            observedScopeMap = (ObservedScopeMap) obj;
            if (observedScopeMap == null) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(1, function1);
                observedScopeMap = new ObservedScopeMap(function1);
                this.observedScopeMaps.add(observedScopeMap);
            }
            z = this.isPaused;
            observedScopeMap2 = this.currentMap;
            j = this.currentMapThreadId;
        }
        if (j != -1 && j != jCurrentThreadId) {
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
            sbM.append(jCurrentThreadId);
            sbM.append(", name=");
            sbM.append(Thread_jvmKt.currentThreadName());
            sbM.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            PreconditionsKt.throwIllegalArgumentException(sbM.toString());
        }
        try {
            synchronized (this.observedScopeMapsLock) {
                this.isPaused = false;
                this.currentMap = observedScopeMap;
                this.currentMapThreadId = jCurrentThreadId;
            }
            Function1 function12 = this.readObserver;
            Object obj2 = observedScopeMap.currentScope;
            MutableObjectIntMap mutableObjectIntMap = observedScopeMap.currentScopeReads;
            int i2 = observedScopeMap.currentToken;
            observedScopeMap.currentScope = t;
            observedScopeMap.currentScopeReads = (MutableObjectIntMap) observedScopeMap.scopeToValues.get(t);
            if (observedScopeMap.currentToken == -1) {
                observedScopeMap.currentToken = Long.hashCode(SnapshotKt.currentSnapshot().getSnapshotId());
            }
            DerivedStateObserver derivedStateObserver = observedScopeMap.getDerivedStateObserver();
            MutableVector mutableVectorDerivedStateObservers = SnapshotStateKt.derivedStateObservers();
            try {
                mutableVectorDerivedStateObservers.add(derivedStateObserver);
                if (function12 == null) {
                    function0.invoke();
                } else {
                    Snapshot snapshot = (Snapshot) SnapshotKt.threadSnapshot.get();
                    if ((snapshot instanceof TransparentObserverMutableSnapshot) && ((TransparentObserverMutableSnapshot) snapshot).getThreadId$runtime() == Thread_jvmKt.currentThreadId()) {
                        Function1 readObserver = ((TransparentObserverMutableSnapshot) snapshot).getReadObserver();
                        Function1 writeObserver$runtime = ((TransparentObserverMutableSnapshot) snapshot).getWriteObserver$runtime();
                        try {
                            ((TransparentObserverMutableSnapshot) snapshot).setReadObserver$runtime(SnapshotKt.mergedReadObserver(function12, readObserver, true));
                            ((TransparentObserverMutableSnapshot) snapshot).setWriteObserver$runtime(SnapshotKt.mergedWriteObserver(null, writeObserver$runtime));
                            function0.invoke();
                            ((TransparentObserverMutableSnapshot) snapshot).setReadObserver$runtime(readObserver);
                            ((TransparentObserverMutableSnapshot) snapshot).setWriteObserver$runtime(writeObserver$runtime);
                        } catch (Throwable th) {
                            ((TransparentObserverMutableSnapshot) snapshot).setReadObserver$runtime(readObserver);
                            ((TransparentObserverMutableSnapshot) snapshot).setWriteObserver$runtime(writeObserver$runtime);
                            throw th;
                        }
                    } else {
                        if (snapshot == null || (snapshot instanceof MutableSnapshot)) {
                            transparentObserverMutableSnapshot = new TransparentObserverMutableSnapshot(snapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshot : null, function12, null, true, false);
                        } else {
                            transparentObserverMutableSnapshot = snapshot.takeNestedSnapshot(function12);
                        }
                        try {
                            Snapshot snapshotMakeCurrent = transparentObserverMutableSnapshot.makeCurrent();
                            try {
                                function0.invoke();
                            } finally {
                                transparentObserverMutableSnapshot.restoreCurrent(snapshotMakeCurrent);
                            }
                        } finally {
                            transparentObserverMutableSnapshot.dispose();
                        }
                    }
                }
                mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.getSize() - 1);
                Object obj3 = observedScopeMap.currentScope;
                obj3.getClass();
                ObservedScopeMap.access$clearObsoleteStateReads(observedScopeMap, obj3);
                observedScopeMap.currentScope = obj2;
                observedScopeMap.currentScopeReads = mutableObjectIntMap;
                observedScopeMap.currentToken = i2;
                synchronized (this.observedScopeMapsLock) {
                    this.currentMap = observedScopeMap2;
                    this.isPaused = z;
                    this.currentMapThreadId = j;
                }
            } finally {
                mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.getSize() - 1);
            }
        } catch (Throwable th2) {
            synchronized (this.observedScopeMapsLock) {
                this.currentMap = observedScopeMap2;
                this.isPaused = z;
                this.currentMapThreadId = j;
                throw th2;
            }
        }
    }

    public final void start() {
        this.applyUnsubscribe = Snapshot.Companion.registerApplyObserver(this.applyObserver);
    }

    public final void stop() {
        ObserverHandle observerHandle = this.applyUnsubscribe;
        if (observerHandle != null) {
            observerHandle.dispose();
        }
    }

    @Deprecated
    public final void withNoObservations(Function0 function0) {
        boolean z = this.isPaused;
        this.isPaused = true;
        try {
            function0.invoke();
        } finally {
            this.isPaused = z;
        }
    }

    public final void clear() {
        synchronized (this.observedScopeMapsLock) {
            MutableVector mutableVector = this.observedScopeMaps;
            Object[] objArr = mutableVector.content;
            int size = mutableVector.getSize();
            for (int i = 0; i < size; i++) {
                ((ObservedScopeMap) objArr[i]).clear();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class ObservedScopeMap {
        private Object currentScope;
        private MutableObjectIntMap currentScopeReads;
        private final MutableScatterMap dependencyToDerivedStates;
        public int deriveStateScopeCount;
        private final DerivedStateObserver derivedStateObserver;
        private final Function1 onChanged;
        public boolean readingDerivedStates;
        private final HashMap<DerivedState, Object> recordedDerivedStateValues;
        public int currentToken = -1;
        private final MutableScatterMap valueToScopes = ScopeMap.m2620constructorimpl(ScatterMapKt.mutableScatterMapOf());
        private final MutableScatterMap scopeToValues = new MutableScatterMap();
        private final MutableScatterSet invalidated = new MutableScatterSet();
        private final MutableVector statesToReread = new MutableVector(new DerivedState[16], 0);

        public ObservedScopeMap(Function1 function1) {
            this.onChanged = function1;
            SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1 snapshotStateObserver$ObservedScopeMap$derivedStateObserver$1 = new SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1();
            snapshotStateObserver$ObservedScopeMap$derivedStateObserver$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.derivedStateObserver = snapshotStateObserver$ObservedScopeMap$derivedStateObserver$1;
            this.dependencyToDerivedStates = ScopeMap.m2620constructorimpl(ScatterMapKt.mutableScatterMapOf());
            this.recordedDerivedStateValues = new HashMap<>();
        }

        public static final void access$clearObsoleteStateReads(ObservedScopeMap observedScopeMap, Object obj) {
            int i = observedScopeMap.currentToken;
            MutableObjectIntMap mutableObjectIntMap = observedScopeMap.currentScopeReads;
            if (mutableObjectIntMap == null) {
                return;
            }
            long[] jArr = mutableObjectIntMap.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            Object obj2 = mutableObjectIntMap.keys[i5];
                            boolean z = mutableObjectIntMap.values[i5] != i;
                            if (z) {
                                observedScopeMap.removeObservation(obj, obj2);
                            }
                            if (z) {
                                mutableObjectIntMap.removeValueAt(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        return;
                    }
                }
                if (i2 == length) {
                    return;
                } else {
                    i2++;
                }
            }
        }

        public final void clear() {
            this.valueToScopes.clear();
            this.scopeToValues.clear();
            this.dependencyToDerivedStates.clear();
            this.recordedDerivedStateValues.clear();
        }

        public final void clearScopeObservations(Object obj) {
            MutableObjectIntMap mutableObjectIntMap = (MutableObjectIntMap) this.scopeToValues.remove(obj);
            if (mutableObjectIntMap == null) {
                return;
            }
            Object[] objArr = mutableObjectIntMap.keys;
            int[] iArr = mutableObjectIntMap.values;
            long[] jArr = mutableObjectIntMap.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj2 = objArr[i4];
                            int i5 = iArr[i4];
                            removeObservation(obj, obj2);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return;
                    }
                }
                if (i == length) {
                    return;
                } else {
                    i++;
                }
            }
        }

        public final DerivedStateObserver getDerivedStateObserver() {
            return this.derivedStateObserver;
        }

        public final Function1 getOnChanged() {
            return this.onChanged;
        }

        public final boolean getReadingDerivedStates() {
            return this.readingDerivedStates;
        }

        public final boolean hasScopeObservations() {
            return this.scopeToValues.isNotEmpty();
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void notifyInvalidatedScopes() {
            /*
                r15 = this;
                androidx.collection.MutableScatterSet r0 = r15.invalidated
                kotlin.jvm.functions.Function1 r15 = r15.onChanged
                java.lang.Object[] r1 = r0.elements
                long[] r2 = r0.metadata
                int r3 = r2.length
                int r3 = r3 + (-2)
                if (r3 < 0) goto L47
                r4 = 0
                r5 = r4
            Lf:
                r6 = r2[r5]
                long r8 = ~r6
                r10 = 7
                long r8 = r8 << r10
                long r8 = r8 & r6
                r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r8 = r8 & r10
                int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                if (r8 == 0) goto L42
                int r8 = r5 - r3
                int r8 = ~r8
                int r8 = r8 >>> 31
                r9 = 8
                int r8 = 8 - r8
                r10 = r4
            L29:
                if (r10 >= r8) goto L40
                r11 = 255(0xff, double:1.26E-321)
                long r11 = r11 & r6
                r13 = 128(0x80, double:6.3E-322)
                int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                if (r11 >= 0) goto L3c
                int r11 = r5 << 3
                int r11 = r11 + r10
                r11 = r1[r11]
                r15.invoke(r11)
            L3c:
                long r6 = r6 >> r9
                int r10 = r10 + 1
                goto L29
            L40:
                if (r8 != r9) goto L47
            L42:
                if (r5 == r3) goto L47
                int r5 = r5 + 1
                goto Lf
            L47:
                r0.clear()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap.notifyInvalidatedScopes():void");
        }

        public final void observe(Object obj, Function1 function1, Function0 function0) {
            Snapshot transparentObserverMutableSnapshot;
            Object obj2 = this.currentScope;
            MutableObjectIntMap mutableObjectIntMap = this.currentScopeReads;
            int i = this.currentToken;
            this.currentScope = obj;
            this.currentScopeReads = (MutableObjectIntMap) this.scopeToValues.get(obj);
            if (this.currentToken == -1) {
                this.currentToken = Long.hashCode(SnapshotKt.currentSnapshot().getSnapshotId());
            }
            DerivedStateObserver derivedStateObserver = getDerivedStateObserver();
            MutableVector mutableVectorDerivedStateObservers = SnapshotStateKt.derivedStateObservers();
            try {
                mutableVectorDerivedStateObservers.add(derivedStateObserver);
                if (function1 == null) {
                    function0.invoke();
                } else {
                    Snapshot snapshot = (Snapshot) SnapshotKt.threadSnapshot.get();
                    if ((snapshot instanceof TransparentObserverMutableSnapshot) && ((TransparentObserverMutableSnapshot) snapshot).getThreadId$runtime() == Thread_jvmKt.currentThreadId()) {
                        Function1 readObserver = ((TransparentObserverMutableSnapshot) snapshot).getReadObserver();
                        Function1 writeObserver$runtime = ((TransparentObserverMutableSnapshot) snapshot).getWriteObserver$runtime();
                        try {
                            ((TransparentObserverMutableSnapshot) snapshot).setReadObserver$runtime(SnapshotKt.mergedReadObserver(function1, readObserver, true));
                            ((TransparentObserverMutableSnapshot) snapshot).setWriteObserver$runtime(SnapshotKt.mergedWriteObserver(null, writeObserver$runtime));
                            function0.invoke();
                            ((TransparentObserverMutableSnapshot) snapshot).setReadObserver$runtime(readObserver);
                            ((TransparentObserverMutableSnapshot) snapshot).setWriteObserver$runtime(writeObserver$runtime);
                        } catch (Throwable th) {
                            ((TransparentObserverMutableSnapshot) snapshot).setReadObserver$runtime(readObserver);
                            ((TransparentObserverMutableSnapshot) snapshot).setWriteObserver$runtime(writeObserver$runtime);
                            throw th;
                        }
                    } else {
                        if (snapshot == null || (snapshot instanceof MutableSnapshot)) {
                            transparentObserverMutableSnapshot = new TransparentObserverMutableSnapshot(snapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshot : null, function1, null, true, false);
                        } else {
                            transparentObserverMutableSnapshot = snapshot.takeNestedSnapshot(function1);
                        }
                        try {
                            Snapshot snapshotMakeCurrent = transparentObserverMutableSnapshot.makeCurrent();
                            try {
                                function0.invoke();
                                transparentObserverMutableSnapshot.restoreCurrent(snapshotMakeCurrent);
                                transparentObserverMutableSnapshot.dispose();
                            } catch (Throwable th2) {
                                transparentObserverMutableSnapshot.restoreCurrent(snapshotMakeCurrent);
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            transparentObserverMutableSnapshot.dispose();
                            throw th3;
                        }
                    }
                }
                mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.getSize() - 1);
                Object obj3 = this.currentScope;
                obj3.getClass();
                access$clearObsoleteStateReads(this, obj3);
                this.currentScope = obj2;
                this.currentScopeReads = mutableObjectIntMap;
                this.currentToken = i;
            } catch (Throwable th4) {
                mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.getSize() - 1);
                throw th4;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x0223 A[PHI: r20
  0x0223: PHI (r20v38 boolean) = (r20v37 boolean), (r20v39 boolean) binds: [B:91:0x01fb, B:99:0x0221] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:129:0x02a6 A[PHI: r20
  0x02a6: PHI (r20v31 boolean) = (r20v30 boolean), (r20v32 boolean) binds: [B:120:0x027d, B:128:0x02a4] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:243:0x04fa A[Catch: all -> 0x03a2, LOOP:18: B:230:0x04c1->B:243:0x04fa, LOOP_END, TryCatch #0 {all -> 0x03a2, blocks: (B:158:0x0349, B:160:0x034f, B:162:0x0353, B:165:0x0362, B:167:0x036f, B:169:0x037b, B:171:0x0381, B:173:0x0399, B:177:0x03a6, B:179:0x03b8, B:181:0x03be, B:183:0x03c2, B:186:0x03d3, B:188:0x03e3, B:190:0x03f0, B:192:0x03f6, B:195:0x0409, B:202:0x0420, B:209:0x044b, B:204:0x0429, B:205:0x0432, B:216:0x0474, B:218:0x0484, B:220:0x0494, B:221:0x0498, B:223:0x04a8, B:225:0x04ae, B:227:0x04b2, B:230:0x04c1, B:232:0x04cd, B:234:0x04db, B:236:0x04e1, B:237:0x04ea, B:243:0x04fa, B:245:0x04ff, B:246:0x0505), top: B:289:0x0349 }] */
        /* JADX WARN: Removed duplicated region for block: B:248:0x050c  */
        /* JADX WARN: Removed duplicated region for block: B:335:0x04fd A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0141 A[PHI: r20
  0x0141: PHI (r20v48 boolean) = (r20v47 boolean), (r20v49 boolean) binds: [B:52:0x0116, B:61:0x013f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:64:0x014c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean recordInvalidation(java.util.Set<? extends java.lang.Object> r42) {
            /*
                Method dump skipped, instructions count: 1458
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap.recordInvalidation(java.util.Set):boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void recordRead(java.lang.Object r21, int r22, java.lang.Object r23, androidx.collection.MutableObjectIntMap r24) {
            /*
                r20 = this;
                r0 = r20
                r1 = r21
                r2 = r22
                r3 = r24
                int r4 = r0.deriveStateScopeCount
                if (r4 <= 0) goto Le
                goto Laa
            Le:
                int r4 = r3.findInsertIndex(r1)
                if (r4 >= 0) goto L17
                int r4 = ~r4
                r6 = -1
                goto L1b
            L17:
                int[] r6 = r3.values
                r6 = r6[r4]
            L1b:
                java.lang.Object[] r7 = r3.keys
                r7[r4] = r1
                int[] r3 = r3.values
                r3[r4] = r2
                boolean r3 = r1 instanceof androidx.compose.runtime.DerivedState
                r4 = 2
                if (r3 == 0) goto L96
                if (r6 == r2) goto L96
                r2 = r1
                androidx.compose.runtime.DerivedState r2 = (androidx.compose.runtime.DerivedState) r2
                androidx.compose.runtime.DerivedState$Record r2 = r2.getCurrentRecord()
                java.util.HashMap<androidx.compose.runtime.DerivedState, java.lang.Object> r3 = r0.recordedDerivedStateValues
                androidx.compose.runtime.DerivedSnapshotState$ResultRecord r2 = (androidx.compose.runtime.DerivedSnapshotState.ResultRecord) r2
                java.lang.Object r7 = r2.getCurrentValue()
                r3.put(r1, r7)
                androidx.collection.ObjectIntMap r2 = r2.getDependencies()
                androidx.collection.MutableScatterMap r3 = r0.dependencyToDerivedStates
                androidx.compose.runtime.collection.ScopeMap.m2630removeScopeimpl(r3, r1)
                java.lang.Object[] r7 = r2.keys
                long[] r2 = r2.metadata
                int r8 = r2.length
                int r8 = r8 - r4
                if (r8 < 0) goto L96
                r10 = 0
            L4e:
                r11 = r2[r10]
                long r13 = ~r11
                r15 = 7
                long r13 = r13 << r15
                long r13 = r13 & r11
                r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r13 = r13 & r15
                int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                if (r13 == 0) goto L91
                int r13 = r10 - r8
                int r13 = ~r13
                int r13 = r13 >>> 31
                r14 = 8
                int r13 = 8 - r13
                r15 = 0
            L68:
                if (r15 >= r13) goto L8f
                r16 = 255(0xff, double:1.26E-321)
                long r16 = r11 & r16
                r18 = 128(0x80, double:6.3E-322)
                int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
                if (r16 >= 0) goto L8b
                int r16 = r10 << 3
                int r16 = r16 + r15
                r16 = r7[r16]
                r9 = r16
                androidx.compose.runtime.snapshots.StateObject r9 = (androidx.compose.runtime.snapshots.StateObject) r9
                boolean r5 = r9 instanceof androidx.compose.runtime.snapshots.StateObjectImpl
                if (r5 == 0) goto L88
                r5 = r9
                androidx.compose.runtime.snapshots.StateObjectImpl r5 = (androidx.compose.runtime.snapshots.StateObjectImpl) r5
                r5.m2709recordReadInh_f27i8$runtime(r4)
            L88:
                androidx.compose.runtime.collection.ScopeMap.m2616addimpl(r3, r9, r1)
            L8b:
                long r11 = r11 >> r14
                int r15 = r15 + 1
                goto L68
            L8f:
                if (r13 != r14) goto L96
            L91:
                if (r10 == r8) goto L96
                int r10 = r10 + 1
                goto L4e
            L96:
                r2 = -1
                if (r6 != r2) goto Laa
                boolean r2 = r1 instanceof androidx.compose.runtime.snapshots.StateObjectImpl
                if (r2 == 0) goto La3
                r2 = r1
                androidx.compose.runtime.snapshots.StateObjectImpl r2 = (androidx.compose.runtime.snapshots.StateObjectImpl) r2
                r2.m2709recordReadInh_f27i8$runtime(r4)
            La3:
                androidx.collection.MutableScatterMap r0 = r0.valueToScopes
                r2 = r23
                androidx.compose.runtime.collection.ScopeMap.m2616addimpl(r0, r1, r2)
            Laa:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap.recordRead(java.lang.Object, int, java.lang.Object, androidx.collection.MutableObjectIntMap):void");
        }

        public final void removeObservation(Object obj, Object obj2) {
            ScopeMap.m2628removeimpl(this.valueToScopes, obj2, obj);
            if (!(obj2 instanceof DerivedState) || ScopeMap.m2622containsimpl(this.valueToScopes, obj2)) {
                return;
            }
            ScopeMap.m2630removeScopeimpl(this.dependencyToDerivedStates, obj2);
            this.recordedDerivedStateValues.remove(obj2);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void removeScopeIf(kotlin.jvm.functions.Function1 r34) {
            /*
                Method dump skipped, instructions count: 225
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap.removeScopeIf(kotlin.jvm.functions.Function1):void");
        }

        public final void rereadDerivedState(DerivedState derivedState) {
            MutableScatterMap mutableScatterMap = this.scopeToValues;
            int iHashCode = Long.hashCode(SnapshotKt.currentSnapshot().getSnapshotId());
            Object obj = this.valueToScopes.get(derivedState);
            if (obj == null) {
                return;
            }
            if (!(obj instanceof MutableScatterSet)) {
                MutableObjectIntMap mutableObjectIntMap = (MutableObjectIntMap) mutableScatterMap.get(obj);
                if (mutableObjectIntMap == null) {
                    mutableObjectIntMap = new MutableObjectIntMap();
                    mutableScatterMap.set(obj, mutableObjectIntMap);
                }
                recordRead(derivedState, iHashCode, obj, mutableObjectIntMap);
                return;
            }
            MutableScatterSet mutableScatterSet = (MutableScatterSet) obj;
            Object[] objArr = mutableScatterSet.elements;
            long[] jArr = mutableScatterSet.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj2 = objArr[(i << 3) + i3];
                            MutableObjectIntMap mutableObjectIntMap2 = (MutableObjectIntMap) mutableScatterMap.get(obj2);
                            if (mutableObjectIntMap2 == null) {
                                mutableObjectIntMap2 = new MutableObjectIntMap();
                                mutableScatterMap.set(obj2, mutableObjectIntMap2);
                            }
                            recordRead(derivedState, iHashCode, obj2, mutableObjectIntMap2);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return;
                    }
                }
                if (i == length) {
                    return;
                } else {
                    i++;
                }
            }
        }

        public final void setReadingDerivedStates(boolean z) {
            this.readingDerivedStates = z;
        }

        public final void recordRead(Object obj) {
            Object obj2 = this.currentScope;
            obj2.getClass();
            int i = this.currentToken;
            MutableObjectIntMap mutableObjectIntMap = this.currentScopeReads;
            if (mutableObjectIntMap == null) {
                mutableObjectIntMap = new MutableObjectIntMap();
                this.currentScopeReads = mutableObjectIntMap;
                this.scopeToValues.set(obj2, mutableObjectIntMap);
            }
            recordRead(obj, i, obj2, mutableObjectIntMap);
        }
    }
}
