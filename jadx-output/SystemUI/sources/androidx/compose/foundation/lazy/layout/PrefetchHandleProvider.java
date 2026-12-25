package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.internal.InlineClassHelperKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.util.AndroidTrace_androidKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlin.time.LongSaturatedMathKt;
import kotlin.time.MonotonicTimeSource;
import kotlin.time.TimeSource;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PrefetchHandleProvider {
    private final PrefetchScheduler executor;
    public boolean isStateActive = true;
    private final LazyLayoutItemContentFactory itemContentFactory;
    public boolean shouldPauseBetweenPrecompositionAndPremeasure;
    private final SubcomposeLayoutState subcomposeLayoutState;

    public PrefetchHandleProvider(LazyLayoutItemContentFactory lazyLayoutItemContentFactory, SubcomposeLayoutState subcomposeLayoutState, PrefetchScheduler prefetchScheduler) {
        this.itemContentFactory = lazyLayoutItemContentFactory;
        this.subcomposeLayoutState = subcomposeLayoutState;
        this.executor = prefetchScheduler;
    }

    public static /* synthetic */ void getShouldPauseBetweenPrecompositionAndPremeasure$foundation$annotations() {
    }

    public final PrefetchRequest createNestedPrefetchRequest(int i, PrefetchMetrics prefetchMetrics) {
        PrefetchScheduler prefetchScheduler = this.executor;
        return new HandleAndRequestImpl(i, prefetchMetrics, prefetchScheduler instanceof PriorityPrefetchScheduler ? (PriorityPrefetchScheduler) prefetchScheduler : null, null);
    }

    /* renamed from: createNestedPrefetchRequest-VKLhPVY, reason: not valid java name */
    public final PrefetchRequest m600createNestedPrefetchRequestVKLhPVY(int i, long j, PrefetchMetrics prefetchMetrics) {
        PrefetchScheduler prefetchScheduler = this.executor;
        return new HandleAndRequestImpl(this, i, j, prefetchMetrics, prefetchScheduler instanceof PriorityPrefetchScheduler ? (PriorityPrefetchScheduler) prefetchScheduler : null, null);
    }

    public final void executeWithPriority(PrefetchScheduler prefetchScheduler, PrefetchRequest prefetchRequest, boolean z) {
        if (!(prefetchScheduler instanceof PriorityPrefetchScheduler)) {
            prefetchScheduler.schedulePrefetch(prefetchRequest);
        } else if (z) {
            ((PriorityPrefetchScheduler) prefetchScheduler).scheduleHighPriorityPrefetch(prefetchRequest);
        } else {
            ((PriorityPrefetchScheduler) prefetchScheduler).scheduleLowPriorityPrefetch(prefetchRequest);
        }
    }

    public final boolean getShouldPauseBetweenPrecompositionAndPremeasure$foundation() {
        return this.shouldPauseBetweenPrecompositionAndPremeasure;
    }

    public final LazyLayoutPrefetchState.PrefetchHandle schedulePrecomposition(int i, boolean z, PrefetchMetrics prefetchMetrics) {
        PrefetchScheduler prefetchScheduler = this.executor;
        HandleAndRequestImpl handleAndRequestImpl = new HandleAndRequestImpl(i, prefetchMetrics, prefetchScheduler instanceof PriorityPrefetchScheduler ? (PriorityPrefetchScheduler) prefetchScheduler : null, null);
        executeWithPriority(this.executor, handleAndRequestImpl, z);
        AndroidTrace_androidKt.traceValue("compose:lazy:schedule_prefetch:index", i);
        return handleAndRequestImpl;
    }

    /* renamed from: schedulePremeasure-m8Kt_7k, reason: not valid java name */
    public final LazyLayoutPrefetchState.PrefetchHandle m601schedulePremeasurem8Kt_7k(int i, long j, PrefetchMetrics prefetchMetrics, boolean z, Function1 function1) {
        PrefetchScheduler prefetchScheduler = this.executor;
        HandleAndRequestImpl handleAndRequestImpl = new HandleAndRequestImpl(this, i, j, prefetchMetrics, prefetchScheduler instanceof PriorityPrefetchScheduler ? (PriorityPrefetchScheduler) prefetchScheduler : null, function1);
        executeWithPriority(this.executor, handleAndRequestImpl, z);
        AndroidTrace_androidKt.traceValue("compose:lazy:schedule_prefetch:index", i);
        return handleAndRequestImpl;
    }

    public final void setShouldPauseBetweenPrecompositionAndPremeasure$foundation(boolean z) {
        this.shouldPauseBetweenPrecompositionAndPremeasure = z;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HandleAndRequestImpl implements LazyLayoutPrefetchState.PrefetchHandle, PrefetchRequest, LazyLayoutPrefetchState.PrefetchResultScope {
        public long availableTimeNanos;
        public long elapsedTimeNanos;
        public boolean hasResolvedNestedPrefetches;
        public final int index;
        public boolean isApplied;
        public boolean isCanceled;
        public boolean isMeasured;
        public boolean isUrgent;
        private Object keyUsedForComposition;
        private NestedPrefetchController nestedPrefetchController;
        private final Function1 onItemPremeasured;
        public boolean pauseRequested;
        private SubcomposeLayoutState.PausedPrecomposition pausedPrecomposition;
        private SubcomposeLayoutState.PrecomposedSlotHandle precomposeHandle;
        private final PrefetchMetrics prefetchMetrics;
        private Constraints premeasureConstraints;
        private final PriorityPrefetchScheduler priorityPrefetchScheduler;
        public long startTime;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class NestedPrefetchController {
            public boolean executedNestedPrefetch;
            public int requestIndex;
            private final List<PrefetchRequest>[] requestsByState;
            public int stateIndex;
            private final List<LazyLayoutPrefetchState> states;

            public NestedPrefetchController(List<LazyLayoutPrefetchState> list) {
                this.states = list;
                this.requestsByState = new List[list.size()];
                if (list.isEmpty()) {
                    InlineClassHelperKt.throwIllegalArgumentException("NestedPrefetchController shouldn't be created with no states");
                }
            }

            public final int collectIdealNestedPrefetchCount() {
                List<LazyLayoutPrefetchState> list = this.states;
                int size = list.size();
                int iMin = Integer.MAX_VALUE;
                for (int i = 0; i < size; i++) {
                    iMin = Math.min(iMin, list.get(i).getIdealNestedPrefetchCount$foundation());
                }
                if (iMin == Integer.MAX_VALUE) {
                    return 0;
                }
                return iMin;
            }

            public final int collectNestedPrefetchedItemsCount() {
                List<LazyLayoutPrefetchState> list = this.states;
                int size = list.size();
                int iMin = Integer.MAX_VALUE;
                for (int i = 0; i < size; i++) {
                    iMin = Math.min(iMin, list.get(i).getLastNumberOfNestedPrefetchItems$foundation());
                }
                if (iMin == Integer.MAX_VALUE) {
                    return 0;
                }
                return iMin;
            }

            public final boolean executeNestedPrefetches(PrefetchRequestScope prefetchRequestScope, int i, boolean z) {
                if (this.stateIndex >= this.states.size()) {
                    return false;
                }
                if (HandleAndRequestImpl.this.isCanceled) {
                    InlineClassHelperKt.throwIllegalStateException("Should not execute nested prefetch on canceled request");
                }
                Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                try {
                    List<LazyLayoutPrefetchState> list = this.states;
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        list.get(i2).setRealizedNestedPrefetchCount$foundation(i);
                    }
                    Trace.endSection();
                    Trace.beginSection("compose:lazy:prefetch:nested");
                    while (this.stateIndex < this.states.size()) {
                        try {
                            if (this.requestsByState[this.stateIndex] == null) {
                                if (((AndroidPrefetchScheduler.PrefetchRequestScopeImpl) prefetchRequestScope).availableTimeNanos() <= 0) {
                                    return true;
                                }
                                List<PrefetchRequest>[] listArr = this.requestsByState;
                                int i3 = this.stateIndex;
                                listArr[i3] = this.states.get(i3).collectNestedPrefetchRequests$foundation();
                            }
                            List<PrefetchRequest> list2 = this.requestsByState[this.stateIndex];
                            list2.getClass();
                            while (this.requestIndex < list2.size()) {
                                PrefetchRequest prefetchRequest = list2.get(this.requestIndex);
                                if (z) {
                                    HandleAndRequestImpl handleAndRequestImpl = prefetchRequest instanceof HandleAndRequestImpl ? (HandleAndRequestImpl) prefetchRequest : null;
                                    if (handleAndRequestImpl != null) {
                                        handleAndRequestImpl.isUrgent = true;
                                    }
                                }
                                this.executedNestedPrefetch = true;
                                if (prefetchRequest.execute(prefetchRequestScope)) {
                                    return true;
                                }
                                this.requestIndex++;
                            }
                            this.requestIndex = 0;
                            this.stateIndex++;
                        } finally {
                        }
                    }
                    return false;
                } finally {
                }
            }

            public final boolean getExecutedNestedPrefetch() {
                return this.executedNestedPrefetch;
            }

            public final void setExecutedNestedPrefetch(boolean z) {
                this.executedNestedPrefetch = z;
            }
        }

        public HandleAndRequestImpl(int i, PrefetchMetrics prefetchMetrics, PriorityPrefetchScheduler priorityPrefetchScheduler, Function1 function1) {
            this.index = i;
            this.prefetchMetrics = prefetchMetrics;
            this.priorityPrefetchScheduler = priorityPrefetchScheduler;
            this.onItemPremeasured = function1;
            TimeSource.Monotonic.INSTANCE.getClass();
            MonotonicTimeSource.INSTANCE.getClass();
            this.startTime = MonotonicTimeSource.read();
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle
        public final void cancel() {
            if (this.isCanceled) {
                return;
            }
            this.isCanceled = true;
            cleanUp();
        }

        public final void cleanUp() {
            SubcomposeLayoutState.PausedPrecomposition pausedPrecomposition = this.pausedPrecomposition;
            if (pausedPrecomposition != null) {
                pausedPrecomposition.cancel();
            }
            this.pausedPrecomposition = null;
            SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = this.precomposeHandle;
            if (precomposedSlotHandle != null) {
                precomposedSlotHandle.dispose();
            }
            this.precomposeHandle = null;
            this.nestedPrefetchController = null;
        }

        @Override // androidx.compose.foundation.lazy.layout.PrefetchRequest
        public boolean execute(PrefetchRequestScope prefetchRequestScope) {
            boolean zExecuteRequest;
            if (!PrefetchHandleProvider.this.isStateActive) {
                return false;
            }
            if (this.isUrgent) {
                Trace.beginSection("compose:lazy:prefetch:execute:urgent");
                try {
                    zExecuteRequest = executeRequest(prefetchRequestScope);
                } finally {
                    Trace.endSection();
                }
            } else {
                zExecuteRequest = executeRequest(prefetchRequestScope);
            }
            AndroidTrace_androidKt.traceValue("compose:lazy:prefetch:execute:item", -1L);
            return zExecuteRequest;
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x00f4  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x011f  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0124  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean executeRequest(androidx.compose.foundation.lazy.layout.PrefetchRequestScope r22) {
            /*
                Method dump skipped, instructions count: 475
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.PrefetchHandleProvider.HandleAndRequestImpl.executeRequest(androidx.compose.foundation.lazy.layout.PrefetchRequestScope):boolean");
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchResultScope
        public int getIndex() {
            return this.index;
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchResultScope
        public int getPlaceablesCount() {
            SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = this.precomposeHandle;
            if (precomposedSlotHandle != null) {
                return precomposedSlotHandle.getPlaceablesCount();
            }
            return 0;
        }

        /* renamed from: getSize-YEO4UFw, reason: not valid java name */
        public final long m602getSizeYEO4UFw(int i) {
            SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = this.precomposeHandle;
            return precomposedSlotHandle != null ? precomposedSlotHandle.mo3838getSizeYEO4UFw(i) : IntSize.Companion.m4577getZeroYbymL2g();
        }

        public final boolean isComposed() {
            SubcomposeLayoutState.PausedPrecomposition pausedPrecomposition;
            return this.isApplied || ((pausedPrecomposition = this.pausedPrecomposition) != null && pausedPrecomposition.isComplete());
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle
        public final void markAsUrgent() {
            this.isUrgent = true;
        }

        public final void performPausableComposition(Object obj, Object obj2, Averages averages) {
            SubcomposeLayoutState.PausedPrecomposition pausedPrecompositionCreatePausedPrecomposition = this.pausedPrecomposition;
            if (pausedPrecompositionCreatePausedPrecomposition == null) {
                PrefetchHandleProvider prefetchHandleProvider = PrefetchHandleProvider.this;
                pausedPrecompositionCreatePausedPrecomposition = prefetchHandleProvider.subcomposeLayoutState.createPausedPrecomposition(obj, prefetchHandleProvider.itemContentFactory.getContent(getIndex(), obj, obj2));
                this.pausedPrecomposition = pausedPrecompositionCreatePausedPrecomposition;
                this.keyUsedForComposition = obj;
            }
            this.pauseRequested = false;
            while (!pausedPrecompositionCreatePausedPrecomposition.isComplete() && !this.pauseRequested) {
                PrefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda1 prefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda1 = new PrefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda1();
                prefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda1.f$0 = this;
                prefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda1.f$1 = averages;
                VarHandle.storeStoreFence();
                pausedPrecompositionCreatePausedPrecomposition.resume(prefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda1);
            }
            updateElapsedAndAvailableTime();
            boolean z = this.pauseRequested;
            long j = this.elapsedTimeNanos;
            if (z) {
                averages.pauseTimeNanos = Averages.calculateAverageTime(j, averages.pauseTimeNanos);
            } else {
                averages.resumeTimeNanos = Averages.calculateAverageTime(j, averages.resumeTimeNanos);
            }
        }

        public final NestedPrefetchController resolveNestedPrefetchStates() {
            SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = this.precomposeHandle;
            if (precomposedSlotHandle == null) {
                throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("Should precompose before resolving nested prefetch states");
            }
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            PrefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0 prefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0 = new PrefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0();
            prefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0.f$0 = ref$ObjectRef;
            VarHandle.storeStoreFence();
            precomposedSlotHandle.traverseDescendants("androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", prefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0);
            List list = (List) ref$ObjectRef.element;
            if (list != null) {
                return new NestedPrefetchController(list);
            }
            return null;
        }

        public final boolean shouldExecute(long j, long j2) {
            if (this.isUrgent) {
                j2 = 0;
            }
            return j > j2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
            sb.append(getIndex());
            sb.append(", constraints = ");
            sb.append(this.premeasureConstraints);
            sb.append(", isComposed = ");
            sb.append(isComposed());
            sb.append(", isMeasured = ");
            sb.append(this.isMeasured);
            sb.append(", isCanceled = ");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(" }", sb, this.isCanceled);
        }

        public final void updateElapsedAndAvailableTime() {
            TimeSource.Monotonic.INSTANCE.getClass();
            MonotonicTimeSource monotonicTimeSource = MonotonicTimeSource.INSTANCE;
            monotonicTimeSource.getClass();
            long j = MonotonicTimeSource.read();
            long j2 = this.startTime;
            monotonicTimeSource.getClass();
            long jM11084getInWholeNanosecondsimpl = Duration.m11084getInWholeNanosecondsimpl(LongSaturatedMathKt.saturatingOriginsDiff(j, j2, DurationUnit.NANOSECONDS));
            this.elapsedTimeNanos = jM11084getInWholeNanosecondsimpl;
            long j3 = this.availableTimeNanos - jM11084getInWholeNanosecondsimpl;
            this.availableTimeNanos = j3;
            this.startTime = j;
            AndroidTrace_androidKt.traceValue("compose:lazy:prefetch:available_time_nanos", j3);
        }

        public HandleAndRequestImpl(PrefetchHandleProvider prefetchHandleProvider, int i, long j, PrefetchMetrics prefetchMetrics, PriorityPrefetchScheduler priorityPrefetchScheduler, Function1 function1) {
            this(i, prefetchMetrics, priorityPrefetchScheduler, function1);
            this.premeasureConstraints = Constraints.m4489boximpl(j);
        }
    }
}
