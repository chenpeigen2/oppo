package com.android.systemui.classifier;

import com.android.systemui.classifier.FalsingClassifier;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class HistoryTracker {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final double HISTORY_DECAY = Math.pow(10.0d, (Math.log10(0.1d) / 10000.0d) * 100.0d);
    public final SystemClock mSystemClock;
    public final DelayQueue mResults = new DelayQueue();
    public final Set mBeliefListeners = Collections.newSetFromMap(new ConcurrentHashMap());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CombinedResult implements Delayed {
        public long mExpiryMs;
        public double mScore;
        public /* synthetic */ HistoryTracker this$0;

        @Override // java.lang.Comparable
        public final int compareTo(Delayed delayed) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
        }

        @Override // java.util.concurrent.Delayed
        public final long getDelay(TimeUnit timeUnit) {
            long j = this.mExpiryMs;
            ((SystemClockImpl) this.this$0.mSystemClock).getClass();
            return timeUnit.convert(j - android.os.SystemClock.uptimeMillis(), TimeUnit.MILLISECONDS);
        }

        public double getScore() {
            return this.mScore;
        }
    }

    public HistoryTracker(SystemClock systemClock) {
        this.mSystemClock = systemClock;
    }

    public final void addResults(Collection collection, long j) {
        Iterator it = collection.iterator();
        double confidence = 0.0d;
        while (it.hasNext()) {
            FalsingClassifier.Result result = (FalsingClassifier.Result) it.next();
            confidence += (result.getConfidence() * (result.mFalsed ? 0.5d : -0.5d)) + 0.5d;
        }
        double size = confidence / collection.size();
        if (size == 1.0d) {
            size = 0.99999d;
        } else if (size == 0.0d) {
            size = 1.0E-5d;
        }
        while (this.mResults.poll() != null) {
        }
        DelayQueue delayQueue = this.mResults;
        CombinedResult combinedResult = new CombinedResult();
        combinedResult.this$0 = this;
        combinedResult.mExpiryMs = j + 10000;
        combinedResult.mScore = size;
        VarHandle.storeStoreFence();
        delayQueue.add((DelayQueue) combinedResult);
        Set set = this.mBeliefListeners;
        HistoryTracker$$ExternalSyntheticLambda5 historyTracker$$ExternalSyntheticLambda5 = new HistoryTracker$$ExternalSyntheticLambda5();
        historyTracker$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        set.forEach(historyTracker$$ExternalSyntheticLambda5);
    }

    public final double falseBelief() {
        while (this.mResults.poll() != null) {
        }
        if (this.mResults.isEmpty()) {
            return 0.5d;
        }
        ((SystemClockImpl) this.mSystemClock).getClass();
        long jUptimeMillis = android.os.SystemClock.uptimeMillis();
        Stream stream = this.mResults.stream();
        HistoryTracker$$ExternalSyntheticLambda3 historyTracker$$ExternalSyntheticLambda3 = new HistoryTracker$$ExternalSyntheticLambda3();
        historyTracker$$ExternalSyntheticLambda3.f$0 = jUptimeMillis;
        VarHandle.storeStoreFence();
        return ((Double) stream.map(historyTracker$$ExternalSyntheticLambda3).reduce(Double.valueOf(0.5d), new HistoryTracker$$ExternalSyntheticLambda1(1))).doubleValue();
    }

    public final double falseConfidence() {
        Double dValueOf = Double.valueOf(0.0d);
        while (this.mResults.poll() != null) {
        }
        if (this.mResults.isEmpty()) {
            return 0.0d;
        }
        double dDoubleValue = ((Double) this.mResults.stream().map(new HistoryTracker$$ExternalSyntheticLambda0()).reduce(dValueOf, new HistoryTracker$$ExternalSyntheticLambda1(0))).doubleValue() / this.mResults.size();
        Stream stream = this.mResults.stream();
        HistoryTracker$$ExternalSyntheticLambda2 historyTracker$$ExternalSyntheticLambda2 = new HistoryTracker$$ExternalSyntheticLambda2();
        historyTracker$$ExternalSyntheticLambda2.f$0 = dDoubleValue;
        VarHandle.storeStoreFence();
        return 1.0d - Math.sqrt(((Double) stream.map(historyTracker$$ExternalSyntheticLambda2).reduce(dValueOf, new HistoryTracker$$ExternalSyntheticLambda1(0))).doubleValue() / this.mResults.size());
    }
}
