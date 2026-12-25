package com.google.common.cache;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import com.google.common.base.Ascii;
import com.google.common.base.Equivalence;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.base.Ticker;
import com.google.common.cache.LocalCache;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CacheBuilder {
    public static final Supplier NULL_STATS_COUNTER = Suppliers.ofInstance(new AnonymousClass1());
    public static final AnonymousClass3 NULL_TICKER = new AnonymousClass3();
    public int concurrencyLevel;
    public long expireAfterAccessNanos;
    public long expireAfterWriteNanos;
    public Equivalence keyEquivalence;
    public LocalCache.Strength keyStrength;
    public long maximumSize;
    public long maximumWeight;
    public RemovalListener removalListener;
    public Supplier statsCounterSupplier;
    public boolean strictParsing;
    public Ticker ticker;
    public Equivalence valueEquivalence;
    public LocalCache.Strength valueStrength;
    public Weigher weigher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.common.cache.CacheBuilder$1, reason: invalid class name */
    public final class AnonymousClass1 implements AbstractCache$StatsCounter {
        @Override // com.google.common.cache.AbstractCache$StatsCounter
        public final void recordEviction() {
        }

        @Override // com.google.common.cache.AbstractCache$StatsCounter
        public final void recordHits() {
        }

        @Override // com.google.common.cache.AbstractCache$StatsCounter
        public final void recordLoadException(long j) {
        }

        @Override // com.google.common.cache.AbstractCache$StatsCounter
        public final void recordLoadSuccess(long j) {
        }

        @Override // com.google.common.cache.AbstractCache$StatsCounter
        public final void recordMisses() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.common.cache.CacheBuilder$3, reason: invalid class name */
    public final class AnonymousClass3 extends Ticker {
        @Override // com.google.common.base.Ticker
        public final long read() {
            return 0L;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class LoggerHolder {
        public static final Logger logger = Logger.getLogger(CacheBuilder.class.getName());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class NullListener implements RemovalListener {
        public static final /* synthetic */ NullListener[] $VALUES;
        public static final NullListener INSTANCE;

        static {
            NullListener nullListener = new NullListener("INSTANCE", 0);
            INSTANCE = nullListener;
            $VALUES = new NullListener[]{nullListener};
        }

        public static NullListener valueOf(String str) {
            return (NullListener) Enum.valueOf(NullListener.class, str);
        }

        public static NullListener[] values() {
            return (NullListener[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class OneWeigher implements Weigher {
        public static final /* synthetic */ OneWeigher[] $VALUES;
        public static final OneWeigher INSTANCE;

        static {
            OneWeigher oneWeigher = new OneWeigher("INSTANCE", 0);
            INSTANCE = oneWeigher;
            $VALUES = new OneWeigher[]{oneWeigher};
        }

        public static OneWeigher valueOf(String str) {
            return (OneWeigher) Enum.valueOf(OneWeigher.class, str);
        }

        public static OneWeigher[] values() {
            return (OneWeigher[]) $VALUES.clone();
        }
    }

    public static CacheBuilder newBuilder() {
        CacheBuilder cacheBuilder = new CacheBuilder();
        cacheBuilder.strictParsing = true;
        cacheBuilder.concurrencyLevel = -1;
        cacheBuilder.maximumSize = -1L;
        cacheBuilder.maximumWeight = -1L;
        cacheBuilder.expireAfterWriteNanos = -1L;
        cacheBuilder.expireAfterAccessNanos = -1L;
        cacheBuilder.statsCounterSupplier = NULL_STATS_COUNTER;
        return cacheBuilder;
    }

    public final LoadingCache build(CacheLoader cacheLoader) {
        checkWeightWithWeigher();
        cacheLoader.getClass();
        return new LocalCache.LocalLoadingCache(new LocalCache(this, cacheLoader));
    }

    public final void checkWeightWithWeigher() {
        if (this.weigher == null) {
            Preconditions.checkState(this.maximumWeight == -1, "maximumWeight requires weigher");
            return;
        }
        boolean z = this.strictParsing;
        long j = this.maximumWeight;
        if (z) {
            Preconditions.checkState(j != -1, "weigher requires maximumWeight");
        } else if (j == -1) {
            LoggerHolder.logger.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    public int getConcurrencyLevel() {
        int i = this.concurrencyLevel;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    public long getExpireAfterAccessNanos() {
        long j = this.expireAfterAccessNanos;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    public long getExpireAfterWriteNanos() {
        long j = this.expireAfterWriteNanos;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    public int getInitialCapacity() {
        return 16;
    }

    public Equivalence getKeyEquivalence() {
        return (Equivalence) MoreObjects.firstNonNull(this.keyEquivalence, getKeyStrength().defaultEquivalence());
    }

    public LocalCache.Strength getKeyStrength() {
        return (LocalCache.Strength) MoreObjects.firstNonNull(this.keyStrength, LocalCache.Strength.STRONG);
    }

    public long getMaximumWeight() {
        if (this.expireAfterWriteNanos == 0 || this.expireAfterAccessNanos == 0) {
            return 0L;
        }
        return this.weigher == null ? this.maximumSize : this.maximumWeight;
    }

    public long getRefreshNanos() {
        return 0L;
    }

    public <K1, V1> RemovalListener getRemovalListener() {
        return (RemovalListener) MoreObjects.firstNonNull(this.removalListener, NullListener.INSTANCE);
    }

    public Supplier getStatsCounterSupplier() {
        return this.statsCounterSupplier;
    }

    public Equivalence getValueEquivalence() {
        return (Equivalence) MoreObjects.firstNonNull(this.valueEquivalence, getValueStrength().defaultEquivalence());
    }

    public LocalCache.Strength getValueStrength() {
        return (LocalCache.Strength) MoreObjects.firstNonNull(this.valueStrength, LocalCache.Strength.STRONG);
    }

    public <K1, V1> Weigher getWeigher() {
        return (Weigher) MoreObjects.firstNonNull(this.weigher, OneWeigher.INSTANCE);
    }

    public CacheBuilder setKeyStrength(LocalCache.Strength strength) {
        LocalCache.Strength strength2 = this.keyStrength;
        Preconditions.checkState(strength2, strength2 == null, "Key strength was already set to %s");
        strength.getClass();
        this.keyStrength = strength;
        return this;
    }

    public CacheBuilder setValueStrength(LocalCache.Strength strength) {
        LocalCache.Strength strength2 = this.valueStrength;
        Preconditions.checkState(strength2, strength2 == null, "Value strength was already set to %s");
        strength.getClass();
        this.valueStrength = strength;
        return this;
    }

    public final String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        int i = this.concurrencyLevel;
        if (i != -1) {
            stringHelper.add(i, "concurrencyLevel");
        }
        long j = this.maximumSize;
        if (j != -1) {
            stringHelper.add(j, "maximumSize");
        }
        long j2 = this.maximumWeight;
        if (j2 != -1) {
            stringHelper.add(j2, "maximumWeight");
        }
        if (this.expireAfterWriteNanos != -1) {
            stringHelper.add(MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.expireAfterWriteNanos, "ns", new StringBuilder()), "expireAfterWrite");
        }
        if (this.expireAfterAccessNanos != -1) {
            stringHelper.add(MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.expireAfterAccessNanos, "ns", new StringBuilder()), "expireAfterAccess");
        }
        LocalCache.Strength strength = this.keyStrength;
        if (strength != null) {
            stringHelper.add(Ascii.toLowerCase(strength.toString()), "keyStrength");
        }
        LocalCache.Strength strength2 = this.valueStrength;
        if (strength2 != null) {
            stringHelper.add(Ascii.toLowerCase(strength2.toString()), "valueStrength");
        }
        if (this.keyEquivalence != null) {
            MoreObjects.ToStringHelper.ValueHolder valueHolder = new MoreObjects.ToStringHelper.ValueHolder();
            stringHelper.holderTail.next = valueHolder;
            stringHelper.holderTail = valueHolder;
            valueHolder.value = "keyEquivalence";
        }
        if (this.valueEquivalence != null) {
            MoreObjects.ToStringHelper.ValueHolder valueHolder2 = new MoreObjects.ToStringHelper.ValueHolder();
            stringHelper.holderTail.next = valueHolder2;
            stringHelper.holderTail = valueHolder2;
            valueHolder2.value = "valueEquivalence";
        }
        if (this.removalListener != null) {
            MoreObjects.ToStringHelper.ValueHolder valueHolder3 = new MoreObjects.ToStringHelper.ValueHolder();
            stringHelper.holderTail.next = valueHolder3;
            stringHelper.holderTail = valueHolder3;
            valueHolder3.value = "removalListener";
        }
        return stringHelper.toString();
    }

    public final CacheBuilder weakValues() {
        return setValueStrength(LocalCache.Strength.WEAK);
    }
}
