package com.google.common.cache;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepositoryImpl;
import com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepositoryImpl$connectionCache$1;
import com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection;
import com.google.common.base.Equivalence;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.base.Strings;
import com.google.common.base.Ticker;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.primitives.Ints;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.google.common.util.concurrent.Uninterruptibles;
import com.oplus.transition.OplusAnimationController;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.invoke.VarHandle;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LocalCache extends AbstractMap implements ConcurrentMap {
    public final int concurrencyLevel;
    public final CacheLoader defaultLoader;
    public final EntryFactory entryFactory;
    public KeySet entrySet;
    public final long expireAfterAccessNanos;
    public final long expireAfterWriteNanos;
    public final Equivalence keyEquivalence;
    public KeySet keySet;
    public final Strength keyStrength;
    public final long maxWeight;
    public final long refreshNanos;
    public final RemovalListener removalListener;
    public final Queue removalNotificationQueue;
    public final int segmentMask;
    public final int segmentShift;
    public final Segment[] segments;
    public final Ticker ticker;
    public final Equivalence valueEquivalence;
    public final Strength valueStrength;
    public Values values;
    public final Weigher weigher;
    public static final Logger logger = Logger.getLogger(LocalCache.class.getName());
    public static final AnonymousClass1 UNSET = new AnonymousClass1();
    public static final AnonymousClass2 DISCARDING_QUEUE = new AbstractQueue() { // from class: com.google.common.cache.LocalCache.2
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            return ImmutableSet.of().iterator();
        }

        @Override // java.util.Queue
        public final boolean offer(Object obj) {
            return true;
        }

        @Override // java.util.Queue
        public final Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public final Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return 0;
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.common.cache.LocalCache$1, reason: invalid class name */
    public final class AnonymousClass1 implements ValueReference {
        @Override // com.google.common.cache.LocalCache.ValueReference
        public final ValueReference copyFor(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public Object get() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ReferenceEntry getEntry() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int getWeight() {
            return 0;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean isActive() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean isLoading() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final void notifyNewValue(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final Object waitForValue() {
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class AbstractReferenceEntry implements ReferenceEntry {
        @Override // com.google.common.cache.ReferenceEntry
        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public int getHash() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public Object getKey() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNext() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ValueReference getValueReference() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setAccessTime(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setNextInAccessQueue(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setNextInWriteQueue(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setPreviousInAccessQueue(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setPreviousInWriteQueue(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setValueReference(ValueReference valueReference) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setWriteTime(long j) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    abstract class EntryFactory {
        public static final /* synthetic */ EntryFactory[] $VALUES;
        public static final AnonymousClass1 STRONG = null;
        public static final AnonymousClass2 STRONG_ACCESS = null;
        public static final AnonymousClass4 STRONG_ACCESS_WRITE = null;
        public static final AnonymousClass3 STRONG_WRITE = null;
        public static final AnonymousClass5 WEAK = null;
        public static final AnonymousClass6 WEAK_ACCESS = null;
        public static final AnonymousClass8 WEAK_ACCESS_WRITE = null;
        public static final AnonymousClass7 WEAK_WRITE = null;
        public static final EntryFactory[] factories;

        /* JADX INFO: Fake field, exist only in values array */
        EntryFactory EF0;

        static {
            EntryFactory entryFactory = new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.1
                @Override // com.google.common.cache.LocalCache.EntryFactory
                public final ReferenceEntry newEntry(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                    return new StrongEntry(obj, i, referenceEntry);
                }
            };
            EntryFactory entryFactory2 = new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.2
                @Override // com.google.common.cache.LocalCache.EntryFactory
                public final ReferenceEntry copyEntry(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                    ReferenceEntry referenceEntryCopyEntry = super.copyEntry(segment, referenceEntry, referenceEntry2, obj);
                    EntryFactory.copyAccessEntry(referenceEntry, referenceEntryCopyEntry);
                    return referenceEntryCopyEntry;
                }

                @Override // com.google.common.cache.LocalCache.EntryFactory
                public final ReferenceEntry newEntry(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                    StrongAccessEntry strongAccessEntry = new StrongAccessEntry(obj, i, referenceEntry);
                    strongAccessEntry.accessTime = Long.MAX_VALUE;
                    Logger logger = LocalCache.logger;
                    NullEntry nullEntry = NullEntry.INSTANCE;
                    strongAccessEntry.nextAccess = nullEntry;
                    strongAccessEntry.previousAccess = nullEntry;
                    return strongAccessEntry;
                }
            };
            EntryFactory entryFactory3 = new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.3
                @Override // com.google.common.cache.LocalCache.EntryFactory
                public final ReferenceEntry copyEntry(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                    ReferenceEntry referenceEntryCopyEntry = super.copyEntry(segment, referenceEntry, referenceEntry2, obj);
                    EntryFactory.copyWriteEntry(referenceEntry, referenceEntryCopyEntry);
                    return referenceEntryCopyEntry;
                }

                @Override // com.google.common.cache.LocalCache.EntryFactory
                public final ReferenceEntry newEntry(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                    StrongWriteEntry strongWriteEntry = new StrongWriteEntry(obj, i, referenceEntry);
                    strongWriteEntry.writeTime = Long.MAX_VALUE;
                    Logger logger = LocalCache.logger;
                    NullEntry nullEntry = NullEntry.INSTANCE;
                    strongWriteEntry.nextWrite = nullEntry;
                    strongWriteEntry.previousWrite = nullEntry;
                    return strongWriteEntry;
                }
            };
            EntryFactory entryFactory4 = new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.4
                @Override // com.google.common.cache.LocalCache.EntryFactory
                public final ReferenceEntry copyEntry(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                    ReferenceEntry referenceEntryCopyEntry = super.copyEntry(segment, referenceEntry, referenceEntry2, obj);
                    EntryFactory.copyAccessEntry(referenceEntry, referenceEntryCopyEntry);
                    EntryFactory.copyWriteEntry(referenceEntry, referenceEntryCopyEntry);
                    return referenceEntryCopyEntry;
                }

                @Override // com.google.common.cache.LocalCache.EntryFactory
                public final ReferenceEntry newEntry(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                    StrongAccessWriteEntry strongAccessWriteEntry = new StrongAccessWriteEntry(obj, i, referenceEntry);
                    strongAccessWriteEntry.accessTime = Long.MAX_VALUE;
                    Logger logger = LocalCache.logger;
                    NullEntry nullEntry = NullEntry.INSTANCE;
                    strongAccessWriteEntry.nextAccess = nullEntry;
                    strongAccessWriteEntry.previousAccess = nullEntry;
                    strongAccessWriteEntry.writeTime = Long.MAX_VALUE;
                    strongAccessWriteEntry.nextWrite = nullEntry;
                    strongAccessWriteEntry.previousWrite = nullEntry;
                    return strongAccessWriteEntry;
                }
            };
            EntryFactory entryFactory5 = new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.5
                @Override // com.google.common.cache.LocalCache.EntryFactory
                public final ReferenceEntry newEntry(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                    return new WeakEntry(segment.keyReferenceQueue, obj, i, referenceEntry);
                }
            };
            EntryFactory entryFactory6 = new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.6
                @Override // com.google.common.cache.LocalCache.EntryFactory
                public final ReferenceEntry copyEntry(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                    ReferenceEntry referenceEntryCopyEntry = super.copyEntry(segment, referenceEntry, referenceEntry2, obj);
                    EntryFactory.copyAccessEntry(referenceEntry, referenceEntryCopyEntry);
                    return referenceEntryCopyEntry;
                }

                @Override // com.google.common.cache.LocalCache.EntryFactory
                public final ReferenceEntry newEntry(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                    WeakAccessEntry weakAccessEntry = new WeakAccessEntry(segment.keyReferenceQueue, obj, i, referenceEntry);
                    weakAccessEntry.accessTime = Long.MAX_VALUE;
                    Logger logger = LocalCache.logger;
                    NullEntry nullEntry = NullEntry.INSTANCE;
                    weakAccessEntry.nextAccess = nullEntry;
                    weakAccessEntry.previousAccess = nullEntry;
                    return weakAccessEntry;
                }
            };
            EntryFactory entryFactory7 = new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.7
                @Override // com.google.common.cache.LocalCache.EntryFactory
                public final ReferenceEntry copyEntry(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                    ReferenceEntry referenceEntryCopyEntry = super.copyEntry(segment, referenceEntry, referenceEntry2, obj);
                    EntryFactory.copyWriteEntry(referenceEntry, referenceEntryCopyEntry);
                    return referenceEntryCopyEntry;
                }

                @Override // com.google.common.cache.LocalCache.EntryFactory
                public final ReferenceEntry newEntry(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                    WeakWriteEntry weakWriteEntry = new WeakWriteEntry(segment.keyReferenceQueue, obj, i, referenceEntry);
                    weakWriteEntry.writeTime = Long.MAX_VALUE;
                    Logger logger = LocalCache.logger;
                    NullEntry nullEntry = NullEntry.INSTANCE;
                    weakWriteEntry.nextWrite = nullEntry;
                    weakWriteEntry.previousWrite = nullEntry;
                    return weakWriteEntry;
                }
            };
            EntryFactory entryFactory8 = new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.8
                @Override // com.google.common.cache.LocalCache.EntryFactory
                public final ReferenceEntry copyEntry(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                    ReferenceEntry referenceEntryCopyEntry = super.copyEntry(segment, referenceEntry, referenceEntry2, obj);
                    EntryFactory.copyAccessEntry(referenceEntry, referenceEntryCopyEntry);
                    EntryFactory.copyWriteEntry(referenceEntry, referenceEntryCopyEntry);
                    return referenceEntryCopyEntry;
                }

                @Override // com.google.common.cache.LocalCache.EntryFactory
                public final ReferenceEntry newEntry(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                    WeakAccessWriteEntry weakAccessWriteEntry = new WeakAccessWriteEntry(segment.keyReferenceQueue, obj, i, referenceEntry);
                    weakAccessWriteEntry.accessTime = Long.MAX_VALUE;
                    Logger logger = LocalCache.logger;
                    NullEntry nullEntry = NullEntry.INSTANCE;
                    weakAccessWriteEntry.nextAccess = nullEntry;
                    weakAccessWriteEntry.previousAccess = nullEntry;
                    weakAccessWriteEntry.writeTime = Long.MAX_VALUE;
                    weakAccessWriteEntry.nextWrite = nullEntry;
                    weakAccessWriteEntry.previousWrite = nullEntry;
                    return weakAccessWriteEntry;
                }
            };
            $VALUES = new EntryFactory[]{entryFactory, entryFactory2, entryFactory3, entryFactory4, entryFactory5, entryFactory6, entryFactory7, entryFactory8};
            factories = new EntryFactory[]{entryFactory, entryFactory2, entryFactory3, entryFactory4, entryFactory5, entryFactory6, entryFactory7, entryFactory8};
        }

        public static void copyAccessEntry(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            referenceEntry2.setAccessTime(referenceEntry.getAccessTime());
            ReferenceEntry previousInAccessQueue = referenceEntry.getPreviousInAccessQueue();
            Logger logger = LocalCache.logger;
            previousInAccessQueue.setNextInAccessQueue(referenceEntry2);
            referenceEntry2.setPreviousInAccessQueue(previousInAccessQueue);
            ReferenceEntry nextInAccessQueue = referenceEntry.getNextInAccessQueue();
            referenceEntry2.setNextInAccessQueue(nextInAccessQueue);
            nextInAccessQueue.setPreviousInAccessQueue(referenceEntry2);
            NullEntry nullEntry = NullEntry.INSTANCE;
            referenceEntry.setNextInAccessQueue(nullEntry);
            referenceEntry.setPreviousInAccessQueue(nullEntry);
        }

        public static void copyWriteEntry(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            referenceEntry2.setWriteTime(referenceEntry.getWriteTime());
            ReferenceEntry previousInWriteQueue = referenceEntry.getPreviousInWriteQueue();
            Logger logger = LocalCache.logger;
            previousInWriteQueue.setNextInWriteQueue(referenceEntry2);
            referenceEntry2.setPreviousInWriteQueue(previousInWriteQueue);
            ReferenceEntry nextInWriteQueue = referenceEntry.getNextInWriteQueue();
            referenceEntry2.setNextInWriteQueue(nextInWriteQueue);
            nextInWriteQueue.setPreviousInWriteQueue(referenceEntry2);
            NullEntry nullEntry = NullEntry.INSTANCE;
            referenceEntry.setNextInWriteQueue(nullEntry);
            referenceEntry.setPreviousInWriteQueue(nullEntry);
        }

        public static EntryFactory valueOf(String str) {
            return (EntryFactory) Enum.valueOf(EntryFactory.class, str);
        }

        public static EntryFactory[] values() {
            return (EntryFactory[]) $VALUES.clone();
        }

        public ReferenceEntry copyEntry(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
            return newEntry(segment, obj, referenceEntry.getHash(), referenceEntry2);
        }

        public abstract ReferenceEntry newEntry(Segment segment, Object obj, int i, ReferenceEntry referenceEntry);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class KeyIterator implements Iterator {
        public final /* synthetic */ int $r8$classId;
        public Segment currentSegment;
        public AtomicReferenceArray currentTable;
        public WriteThroughEntry lastReturned;
        public ReferenceEntry nextEntry;
        public WriteThroughEntry nextExternal;
        public int nextSegmentIndex;
        public int nextTableIndex = -1;
        public final /* synthetic */ LocalCache this$0;

        public KeyIterator(LocalCache localCache, int i) {
            this.$r8$classId = i;
            this.this$0 = localCache;
            this.nextSegmentIndex = localCache.segments.length - 1;
            advance();
        }

        public final void advance() {
            this.nextExternal = null;
            if (nextInChain() || nextInTable()) {
                return;
            }
            while (true) {
                int i = this.nextSegmentIndex;
                if (i < 0) {
                    return;
                }
                Segment[] segmentArr = this.this$0.segments;
                this.nextSegmentIndex = i - 1;
                Segment segment = segmentArr[i];
                this.currentSegment = segment;
                if (segment.count != 0) {
                    this.currentTable = this.currentSegment.table;
                    this.nextTableIndex = r0.length() - 1;
                    if (nextInTable()) {
                        return;
                    }
                }
            }
        }

        public final boolean advanceTo(ReferenceEntry referenceEntry) {
            Object obj;
            try {
                long j = this.this$0.ticker.read();
                Object key = referenceEntry.getKey();
                LocalCache localCache = this.this$0;
                Object obj2 = null;
                if (referenceEntry.getKey() != null && (obj = referenceEntry.getValueReference().get()) != null && !localCache.isExpired(referenceEntry, j)) {
                    obj2 = obj;
                }
                if (obj2 == null) {
                    this.currentSegment.postReadCleanup();
                    return false;
                }
                LocalCache localCache2 = this.this$0;
                WriteThroughEntry writeThroughEntry = new WriteThroughEntry();
                writeThroughEntry.this$0 = localCache2;
                writeThroughEntry.key = key;
                writeThroughEntry.value = obj2;
                VarHandle.storeStoreFence();
                this.nextExternal = writeThroughEntry;
                this.currentSegment.postReadCleanup();
                return true;
            } catch (Throwable th) {
                this.currentSegment.postReadCleanup();
                throw th;
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.nextExternal != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            switch (this.$r8$classId) {
                case 0:
                    return nextEntry().getKey();
                case 1:
                default:
                    return next$com$google$common$cache$LocalCache$HashIterator();
                case 2:
                    return nextEntry().getValue();
            }
        }

        public final Object next$com$google$common$cache$LocalCache$HashIterator() {
            return nextEntry();
        }

        public final WriteThroughEntry nextEntry() {
            WriteThroughEntry writeThroughEntry = this.nextExternal;
            if (writeThroughEntry == null) {
                Regex$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            this.lastReturned = writeThroughEntry;
            advance();
            return this.lastReturned;
        }

        public final boolean nextInChain() {
            ReferenceEntry referenceEntry = this.nextEntry;
            if (referenceEntry == null) {
                return false;
            }
            while (true) {
                this.nextEntry = referenceEntry.getNext();
                ReferenceEntry referenceEntry2 = this.nextEntry;
                if (referenceEntry2 == null) {
                    return false;
                }
                if (advanceTo(referenceEntry2)) {
                    return true;
                }
                referenceEntry = this.nextEntry;
            }
        }

        public final boolean nextInTable() {
            while (true) {
                int i = this.nextTableIndex;
                if (i < 0) {
                    return false;
                }
                AtomicReferenceArray atomicReferenceArray = this.currentTable;
                this.nextTableIndex = i - 1;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(i);
                this.nextEntry = referenceEntry;
                if (referenceEntry != null && (advanceTo(referenceEntry) || nextInChain())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            Preconditions.checkState(this.lastReturned != null);
            this.this$0.remove(this.lastReturned.getKey());
            this.lastReturned = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class KeySet extends AbstractSet {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ LocalCache this$0;
        public final /* synthetic */ LocalCache this$0$1;

        public KeySet(LocalCache localCache, int i) {
            this.$r8$classId = i;
            this.this$0 = localCache;
            this.this$0$1 = localCache;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            this.this$0$1.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            switch (this.$r8$classId) {
                case 0:
                    return this.this$0.containsKey(obj);
                default:
                    return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = this.this$0.get(key)) != null && this.this$0.valueEquivalence.equivalent(entry.getValue(), obj2);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return this.this$0$1.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            switch (this.$r8$classId) {
                case 0:
                    return new KeyIterator(this.this$0, 0);
                default:
                    return new KeyIterator(this.this$0, 1);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            switch (this.$r8$classId) {
                case 0:
                    if (this.this$0.remove(obj) == null) {
                        break;
                    }
                    break;
                default:
                    if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || !this.this$0.remove(key, entry.getValue())) {
                        break;
                    }
                    break;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.this$0$1.size();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class LoadingSerializationProxy<K, V> extends ManualSerializationProxy<K, V> implements LoadingCache, Serializable {
        private static final long serialVersionUID = 1;
        public transient LoadingCache autoDelegate;

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.autoDelegate = recreateCacheBuilder().build(this.loader);
        }

        private Object readResolve() {
            return this.autoDelegate;
        }

        @Override // com.google.common.base.Function
        public final Object apply(Object obj) {
            return ((LocalLoadingCache) this.autoDelegate).apply(obj);
        }

        @Override // com.google.common.cache.LoadingCache
        public final Object get(Object obj) {
            return ((LocalLoadingCache) this.autoDelegate).get(obj);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class LocalLoadingCache<K, V> extends LocalManualCache<K, V> implements LoadingCache {
        private static final long serialVersionUID = 1;

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use LoadingSerializationProxy");
        }

        @Override // com.google.common.base.Function
        public final Object apply(Object obj) {
            try {
                return get(obj);
            } catch (ExecutionException e) {
                throw new UncheckedExecutionException(e.getCause());
            }
        }

        @Override // com.google.common.cache.LoadingCache
        public final Object get(Object obj) {
            Object obj2;
            ReferenceEntry entry;
            LocalCache localCache = this.localCache;
            CacheLoader cacheLoader = localCache.defaultLoader;
            obj.getClass();
            int iHash = localCache.hash(obj);
            Segment segmentSegmentFor = localCache.segmentFor(iHash);
            segmentSegmentFor.getClass();
            cacheLoader.getClass();
            try {
                try {
                    if (segmentSegmentFor.count == 0 || (entry = segmentSegmentFor.getEntry(iHash, obj)) == null) {
                        obj2 = obj;
                    } else {
                        long j = segmentSegmentFor.map.ticker.read();
                        Object liveValue = segmentSegmentFor.getLiveValue(entry, j);
                        if (liveValue != null) {
                            segmentSegmentFor.recordRead(entry, j);
                            segmentSegmentFor.statsCounter.getClass();
                            Object objScheduleRefresh = segmentSegmentFor.scheduleRefresh(entry, obj, iHash, liveValue, j, cacheLoader);
                            segmentSegmentFor.postReadCleanup();
                            return objScheduleRefresh;
                        }
                        obj2 = obj;
                        ValueReference valueReference = entry.getValueReference();
                        if (valueReference.isLoading()) {
                            Object objWaitForLoadingValue = segmentSegmentFor.waitForLoadingValue(entry, obj2, valueReference);
                            segmentSegmentFor.postReadCleanup();
                            return objWaitForLoadingValue;
                        }
                    }
                    Object objLockedGetOrLoad = segmentSegmentFor.lockedGetOrLoad(obj2, iHash, cacheLoader);
                    segmentSegmentFor.postReadCleanup();
                    return objLockedGetOrLoad;
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (cause instanceof Error) {
                        throw new ExecutionError((Error) cause);
                    }
                    if (cause instanceof RuntimeException) {
                        throw new UncheckedExecutionException(cause);
                    }
                    throw e;
                }
            } catch (Throwable th) {
                segmentSegmentFor.postReadCleanup();
                throw th;
            }
        }

        @Override // com.google.common.cache.LocalCache.LocalManualCache
        public Object writeReplace() {
            return new LoadingSerializationProxy(this.localCache);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class LocalManualCache<K, V> implements Cache, Serializable {
        private static final long serialVersionUID = 1;
        final LocalCache localCache;

        public LocalManualCache(LocalCache localCache) {
            this.localCache = localCache;
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use ManualSerializationProxy");
        }

        public Object writeReplace() {
            return new ManualSerializationProxy(this.localCache);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class ManualSerializationProxy<K, V> extends ForwardingCache implements Serializable {
        private static final long serialVersionUID = 1;
        final int concurrencyLevel;
        public transient Cache delegate;
        final long expireAfterAccessNanos;
        final long expireAfterWriteNanos;
        final Equivalence keyEquivalence;
        final Strength keyStrength;
        final CacheLoader loader;
        final long maxWeight;
        final RemovalListener removalListener;
        final Ticker ticker;
        final Equivalence valueEquivalence;
        final Strength valueStrength;
        final Weigher weigher;

        public ManualSerializationProxy(LocalCache localCache) {
            Strength strength = localCache.keyStrength;
            Strength strength2 = localCache.valueStrength;
            Equivalence equivalence = localCache.keyEquivalence;
            Equivalence equivalence2 = localCache.valueEquivalence;
            long j = localCache.expireAfterWriteNanos;
            long j2 = localCache.expireAfterAccessNanos;
            long j3 = localCache.maxWeight;
            Weigher weigher = localCache.weigher;
            int i = localCache.concurrencyLevel;
            RemovalListener removalListener = localCache.removalListener;
            Ticker ticker = localCache.ticker;
            CacheLoader cacheLoader = localCache.defaultLoader;
            this.keyStrength = strength;
            this.valueStrength = strength2;
            this.keyEquivalence = equivalence;
            this.valueEquivalence = equivalence2;
            this.expireAfterWriteNanos = j;
            this.expireAfterAccessNanos = j2;
            this.maxWeight = j3;
            this.weigher = weigher;
            this.concurrencyLevel = i;
            this.removalListener = removalListener;
            this.ticker = (ticker == Ticker.SYSTEM_TICKER || ticker == CacheBuilder.NULL_TICKER) ? null : ticker;
            this.loader = cacheLoader;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            CacheBuilder cacheBuilderRecreateCacheBuilder = recreateCacheBuilder();
            cacheBuilderRecreateCacheBuilder.checkWeightWithWeigher();
            this.delegate = new LocalManualCache(new LocalCache(cacheBuilderRecreateCacheBuilder, null));
        }

        private Object readResolve() {
            return this.delegate;
        }

        @Override // com.google.common.collect.ForwardingObject
        public final Object delegate() {
            return this.delegate;
        }

        public final CacheBuilder recreateCacheBuilder() {
            CacheBuilder valueStrength = CacheBuilder.newBuilder().setKeyStrength(this.keyStrength).setValueStrength(this.valueStrength);
            Equivalence equivalence = this.keyEquivalence;
            Equivalence equivalence2 = valueStrength.keyEquivalence;
            Preconditions.checkState(equivalence2, equivalence2 == null, "key equivalence was already set to %s");
            equivalence.getClass();
            valueStrength.keyEquivalence = equivalence;
            Equivalence equivalence3 = this.valueEquivalence;
            Equivalence equivalence4 = valueStrength.valueEquivalence;
            Preconditions.checkState(equivalence4, equivalence4 == null, "value equivalence was already set to %s");
            equivalence3.getClass();
            valueStrength.valueEquivalence = equivalence3;
            int i = this.concurrencyLevel;
            int i2 = valueStrength.concurrencyLevel;
            if (!(i2 == -1)) {
                Path$$ExternalSyntheticBUOutline0.m$1(Strings.lenientFormat("concurrency level was already set to %s", Integer.valueOf(i2)));
                return null;
            }
            Preconditions.checkArgument(i > 0);
            valueStrength.concurrencyLevel = i;
            RemovalListener removalListener = this.removalListener;
            Preconditions.checkState(valueStrength.removalListener == null);
            removalListener.getClass();
            valueStrength.removalListener = removalListener;
            valueStrength.strictParsing = false;
            long j = this.expireAfterWriteNanos;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (j > 0) {
                long j2 = valueStrength.expireAfterWriteNanos;
                Preconditions.checkState("expireAfterWrite was already set to %s ns", j2, j2 == -1);
                if (!(j >= 0)) {
                    Path$$ExternalSyntheticBUOutline0.m(Strings.lenientFormat("duration cannot be negative: %s %s", Long.valueOf(j), timeUnit));
                    return null;
                }
                valueStrength.expireAfterWriteNanos = j;
            }
            long j3 = this.expireAfterAccessNanos;
            if (j3 > 0) {
                long j4 = valueStrength.expireAfterAccessNanos;
                Preconditions.checkState("expireAfterAccess was already set to %s ns", j4, j4 == -1);
                if (!(j3 >= 0)) {
                    Path$$ExternalSyntheticBUOutline0.m(Strings.lenientFormat("duration cannot be negative: %s %s", Long.valueOf(j3), timeUnit));
                    return null;
                }
                valueStrength.expireAfterAccessNanos = j3;
            }
            Weigher weigher = this.weigher;
            if (weigher != CacheBuilder.OneWeigher.INSTANCE) {
                Preconditions.checkState(valueStrength.weigher == null);
                if (valueStrength.strictParsing) {
                    long j5 = valueStrength.maximumSize;
                    Preconditions.checkState("weigher can not be combined with maximum size (%s provided)", j5, j5 == -1);
                }
                weigher.getClass();
                valueStrength.weigher = weigher;
                long j6 = this.maxWeight;
                if (j6 != -1) {
                    long j7 = valueStrength.maximumWeight;
                    Preconditions.checkState("maximum weight was already set to %s", j7, j7 == -1);
                    long j8 = valueStrength.maximumSize;
                    Preconditions.checkState("maximum size was already set to %s", j8, j8 == -1);
                    Preconditions.checkArgument(j6 >= 0, "maximum weight must not be negative");
                    valueStrength.maximumWeight = j6;
                }
            } else {
                long j9 = this.maxWeight;
                if (j9 != -1) {
                    long j10 = valueStrength.maximumSize;
                    Preconditions.checkState("maximum size was already set to %s", j10, j10 == -1);
                    long j11 = valueStrength.maximumWeight;
                    Preconditions.checkState("maximum weight was already set to %s", j11, j11 == -1);
                    Preconditions.checkState(valueStrength.weigher == null, "maximum size can not be combined with weigher");
                    Preconditions.checkArgument(j9 >= 0, "maximum size must not be negative");
                    valueStrength.maximumSize = j9;
                }
            }
            Ticker ticker = this.ticker;
            if (ticker != null) {
                Preconditions.checkState(valueStrength.ticker == null);
                valueStrength.ticker = ticker;
            }
            return valueStrength;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class NullEntry implements ReferenceEntry {
        public static final /* synthetic */ NullEntry[] $VALUES;
        public static final NullEntry INSTANCE;

        static {
            NullEntry nullEntry = new NullEntry("INSTANCE", 0);
            INSTANCE = nullEntry;
            $VALUES = new NullEntry[]{nullEntry};
        }

        public static NullEntry valueOf(String str) {
            return (NullEntry) Enum.valueOf(NullEntry.class, str);
        }

        public static NullEntry[] values() {
            return (NullEntry[]) $VALUES.clone();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public long getAccessTime() {
            return 0L;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public int getHash() {
            return 0;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNext() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNextInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNextInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry getPreviousInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry getPreviousInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ValueReference getValueReference() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public long getWriteTime() {
            return 0L;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setAccessTime(long j) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setNextInAccessQueue(ReferenceEntry referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setNextInWriteQueue(ReferenceEntry referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setPreviousInAccessQueue(ReferenceEntry referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setPreviousInWriteQueue(ReferenceEntry referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setValueReference(ValueReference valueReference) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setWriteTime(long j) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class Segment<K, V> extends ReentrantLock {
        public static final /* synthetic */ int $r8$clinit = 0;
        final Queue<ReferenceEntry> accessQueue;
        volatile int count;
        final ReferenceQueue<K> keyReferenceQueue;
        final LocalCache map;
        final long maxSegmentWeight;
        int modCount;
        final AtomicInteger readCount = new AtomicInteger();
        final Queue<ReferenceEntry> recencyQueue;
        final AbstractCache$StatsCounter statsCounter;
        volatile AtomicReferenceArray<ReferenceEntry> table;
        int threshold;
        long totalWeight;
        final ReferenceQueue<V> valueReferenceQueue;
        final Queue<ReferenceEntry> writeQueue;

        public Segment(LocalCache localCache, int i, long j, AbstractCache$StatsCounter abstractCache$StatsCounter) {
            this.map = localCache;
            this.maxSegmentWeight = j;
            abstractCache$StatsCounter.getClass();
            this.statsCounter = abstractCache$StatsCounter;
            AtomicReferenceArray<ReferenceEntry> atomicReferenceArray = new AtomicReferenceArray<>(i);
            int length = (atomicReferenceArray.length() * 3) / 4;
            this.threshold = length;
            if (localCache.weigher == CacheBuilder.OneWeigher.INSTANCE && length == j) {
                this.threshold = length + 1;
            }
            this.table = atomicReferenceArray;
            Strength strength = localCache.keyStrength;
            Strength.AnonymousClass1 anonymousClass1 = Strength.STRONG;
            this.keyReferenceQueue = strength != anonymousClass1 ? new ReferenceQueue<>() : null;
            this.valueReferenceQueue = localCache.valueStrength != anonymousClass1 ? new ReferenceQueue<>() : null;
            this.recencyQueue = (localCache.expiresAfterAccess() || localCache.evictsBySize()) ? new ConcurrentLinkedQueue<>() : LocalCache.DISCARDING_QUEUE;
            this.writeQueue = localCache.expiresAfterWrite() ? new WriteQueue(0) : LocalCache.DISCARDING_QUEUE;
            this.accessQueue = (localCache.expiresAfterAccess() || localCache.evictsBySize()) ? new WriteQueue(1) : LocalCache.DISCARDING_QUEUE;
        }

        public final ReferenceEntry copyEntry(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            Object key = referenceEntry.getKey();
            if (key == null) {
                return null;
            }
            ValueReference valueReference = referenceEntry.getValueReference();
            Object obj = valueReference.get();
            if (obj == null && valueReference.isActive()) {
                return null;
            }
            ReferenceEntry referenceEntryCopyEntry = this.map.entryFactory.copyEntry(this, referenceEntry, referenceEntry2, key);
            referenceEntryCopyEntry.setValueReference(valueReference.copyFor(this.valueReferenceQueue, obj, referenceEntryCopyEntry));
            return referenceEntryCopyEntry;
        }

        public final void drainRecencyQueue() {
            while (true) {
                ReferenceEntry referenceEntryPoll = this.recencyQueue.poll();
                if (referenceEntryPoll == null) {
                    return;
                }
                if (this.accessQueue.contains(referenceEntryPoll)) {
                    this.accessQueue.add(referenceEntryPoll);
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x003f, code lost:
        
            r1.modCount++;
            r2 = r1.removeValueFromChain(r3, r3, r3.getKey(), r3.getValueReference().get(), r3.getValueReference(), r7);
            r3 = r1.count - 1;
            r11.set(r12, r2);
            r1.count = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00fc, code lost:
        
            r1.runUnlockedCleanup();
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void drainReferenceQueues() throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 307
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.drainReferenceQueues():void");
        }

        public final void enqueueNotification(Object obj, Object obj2, int i, RemovalCause removalCause) {
            this.totalWeight -= i;
            if (removalCause.wasEvicted()) {
                this.statsCounter.getClass();
            }
            if (this.map.removalNotificationQueue != LocalCache.DISCARDING_QUEUE) {
                this.map.removalNotificationQueue.offer(new RemovalNotification(obj, obj2, removalCause));
            }
        }

        public final void evictEntries(ReferenceEntry referenceEntry) {
            if (this.map.evictsBySize()) {
                drainRecencyQueue();
                long weight = referenceEntry.getValueReference().getWeight();
                long j = this.maxSegmentWeight;
                RemovalCause removalCause = RemovalCause.SIZE;
                if (weight > j && !removeEntry(referenceEntry, referenceEntry.getHash(), removalCause)) {
                    throw new AssertionError();
                }
                while (this.totalWeight > this.maxSegmentWeight) {
                    ReferenceEntry nextEvictable = getNextEvictable();
                    if (!removeEntry(nextEvictable, nextEvictable.getHash(), removalCause)) {
                        throw new AssertionError();
                    }
                }
            }
        }

        public final void expand() {
            AtomicReferenceArray<ReferenceEntry> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.count;
            AtomicReferenceArray<ReferenceEntry> atomicReferenceArray2 = new AtomicReferenceArray<>(length << 1);
            this.threshold = (atomicReferenceArray2.length() * 3) / 4;
            int length2 = atomicReferenceArray2.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                ReferenceEntry next = atomicReferenceArray.get(i2);
                if (next != null) {
                    ReferenceEntry next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArray2.set(hash, next);
                    } else {
                        ReferenceEntry referenceEntry = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                referenceEntry = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArray2.set(hash, referenceEntry);
                        while (next != referenceEntry) {
                            int hash3 = next.getHash() & length2;
                            ReferenceEntry referenceEntryCopyEntry = copyEntry(next, atomicReferenceArray2.get(hash3));
                            if (referenceEntryCopyEntry != null) {
                                atomicReferenceArray2.set(hash3, referenceEntryCopyEntry);
                            } else {
                                removeCollectedEntry(next);
                                i--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.table = atomicReferenceArray2;
            this.count = i;
        }

        public final void expireEntries(long j) {
            ReferenceEntry referenceEntryPeek;
            RemovalCause removalCause;
            ReferenceEntry referenceEntryPeek2;
            drainRecencyQueue();
            do {
                referenceEntryPeek = this.writeQueue.peek();
                removalCause = RemovalCause.EXPIRED;
                if (referenceEntryPeek == null || !this.map.isExpired(referenceEntryPeek, j)) {
                    do {
                        referenceEntryPeek2 = this.accessQueue.peek();
                        if (referenceEntryPeek2 == null || !this.map.isExpired(referenceEntryPeek2, j)) {
                            return;
                        }
                    } while (removeEntry(referenceEntryPeek2, referenceEntryPeek2.getHash(), removalCause));
                    throw new AssertionError();
                }
            } while (removeEntry(referenceEntryPeek, referenceEntryPeek.getHash(), removalCause));
            throw new AssertionError();
        }

        public final Object getAndRecordStats(Object obj, int i, LoadingValueReference loadingValueReference, ListenableFuture listenableFuture) throws Throwable {
            Object uninterruptibly;
            try {
                uninterruptibly = Uninterruptibles.getUninterruptibly(listenableFuture);
            } catch (Throwable th) {
                th = th;
                uninterruptibly = null;
            }
            try {
                if (uninterruptibly == null) {
                    throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + obj + ".");
                }
                AbstractCache$StatsCounter abstractCache$StatsCounter = this.statsCounter;
                Stopwatch stopwatch = loadingValueReference.stopwatch;
                if (stopwatch.isRunning) {
                    System.nanoTime();
                    long j = stopwatch.startTick;
                }
                abstractCache$StatsCounter.getClass();
                storeLoadedValue(obj, i, loadingValueReference, uninterruptibly);
                return uninterruptibly;
            } catch (Throwable th2) {
                th = th2;
                if (uninterruptibly == null) {
                    AbstractCache$StatsCounter abstractCache$StatsCounter2 = this.statsCounter;
                    Stopwatch stopwatch2 = loadingValueReference.stopwatch;
                    if (stopwatch2.isRunning) {
                        System.nanoTime();
                        long j2 = stopwatch2.startTick;
                    }
                    abstractCache$StatsCounter2.getClass();
                    lock();
                    try {
                        AtomicReferenceArray<ReferenceEntry> atomicReferenceArray = this.table;
                        int length = (atomicReferenceArray.length() - 1) & i;
                        ReferenceEntry referenceEntry = atomicReferenceArray.get(length);
                        ReferenceEntry next = referenceEntry;
                        while (true) {
                            if (next == null) {
                                break;
                            }
                            Object key = next.getKey();
                            if (next.getHash() != i || key == null || !this.map.keyEquivalence.equivalent(obj, key)) {
                                next = next.getNext();
                            } else if (next.getValueReference() == loadingValueReference) {
                                if (loadingValueReference.oldValue.isActive()) {
                                    next.setValueReference(loadingValueReference.getOldValue());
                                } else {
                                    atomicReferenceArray.set(length, removeEntryFromChain(referenceEntry, next));
                                }
                            }
                        }
                        unlock();
                        runUnlockedCleanup();
                    } catch (Throwable th3) {
                        unlock();
                        runUnlockedCleanup();
                        throw th3;
                    }
                }
                throw th;
            }
        }

        public final ReferenceEntry getEntry(int i, Object obj) {
            for (ReferenceEntry next = this.table.get((r0.length() - 1) & i); next != null; next = next.getNext()) {
                if (next.getHash() == i) {
                    Object key = next.getKey();
                    if (key == null) {
                        tryDrainReferenceQueues();
                    } else if (this.map.keyEquivalence.equivalent(obj, key)) {
                        return next;
                    }
                }
            }
            return null;
        }

        public final Object getLiveValue(ReferenceEntry referenceEntry, long j) {
            if (referenceEntry.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            Object obj = referenceEntry.getValueReference().get();
            if (obj == null) {
                tryDrainReferenceQueues();
                return null;
            }
            if (!this.map.isExpired(referenceEntry, j)) {
                return obj;
            }
            if (!tryLock()) {
                return null;
            }
            try {
                expireEntries(j);
                return null;
            } finally {
                unlock();
            }
        }

        public ReferenceEntry getNextEvictable() {
            for (ReferenceEntry referenceEntry : this.accessQueue) {
                if (referenceEntry.getValueReference().getWeight() > 0) {
                    return referenceEntry;
                }
            }
            throw new AssertionError();
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0092, code lost:
        
            if (r6 == false) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0094, code lost:
        
            r11 = new com.google.common.cache.LocalCache.LoadingValueReference();
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0099, code lost:
        
            if (r10 != null) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x009b, code lost:
        
            r3 = r16.map.entryFactory;
            r17.getClass();
            r10 = r3.newEntry(r16, r17, r18, r9);
            r10.setValueReference(r11);
            r7.set(r8, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00ad, code lost:
        
            r10.setValueReference(r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00b0, code lost:
        
            unlock();
            runUnlockedCleanup();
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00b6, code lost:
        
            if (r6 == false) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00b8, code lost:
        
            monitor-enter(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00bb, code lost:
        
            r0 = getAndRecordStats(r17, r18, r11, r11.loadFuture(r17, r19));
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00c3, code lost:
        
            monitor-exit(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00c9, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00cd, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00ce, code lost:
        
            r16.statsCounter.recordMisses();
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00d3, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00d8, code lost:
        
            return waitForLoadingValue(r10, r17, r13);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object lockedGetOrLoad(java.lang.Object r17, int r18, com.google.common.cache.CacheLoader r19) {
            /*
                r16 = this;
                r1 = r16
                r0 = r17
                r2 = r18
                r1.lock()
                com.google.common.cache.LocalCache r3 = r1.map     // Catch: java.lang.Throwable -> L5c
                com.google.common.base.Ticker r3 = r3.ticker     // Catch: java.lang.Throwable -> L5c
                long r3 = r3.read()     // Catch: java.lang.Throwable -> L5c
                r1.runLockedCleanup(r3)     // Catch: java.lang.Throwable -> L5c
                int r5 = r1.count     // Catch: java.lang.Throwable -> L5c
                r6 = 1
                int r5 = r5 - r6
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry> r7 = r1.table     // Catch: java.lang.Throwable -> L5c
                int r8 = r7.length()     // Catch: java.lang.Throwable -> L5c
                int r8 = r8 - r6
                r8 = r8 & r2
                java.lang.Object r9 = r7.get(r8)     // Catch: java.lang.Throwable -> L5c
                com.google.common.cache.ReferenceEntry r9 = (com.google.common.cache.ReferenceEntry) r9     // Catch: java.lang.Throwable -> L5c
                r10 = r9
            L27:
                r11 = 0
                if (r10 == 0) goto L91
                java.lang.Object r12 = r10.getKey()     // Catch: java.lang.Throwable -> L5c
                int r13 = r10.getHash()     // Catch: java.lang.Throwable -> L5c
                if (r13 != r2) goto L8c
                if (r12 == 0) goto L8c
                com.google.common.cache.LocalCache r13 = r1.map     // Catch: java.lang.Throwable -> L5c
                com.google.common.base.Equivalence r13 = r13.keyEquivalence     // Catch: java.lang.Throwable -> L5c
                boolean r13 = r13.equivalent(r0, r12)     // Catch: java.lang.Throwable -> L5c
                if (r13 == 0) goto L8c
                com.google.common.cache.LocalCache$ValueReference r13 = r10.getValueReference()     // Catch: java.lang.Throwable -> L5c
                boolean r14 = r13.isLoading()     // Catch: java.lang.Throwable -> L5c
                if (r14 == 0) goto L4c
                r6 = 0
                goto L92
            L4c:
                java.lang.Object r14 = r13.get()     // Catch: java.lang.Throwable -> L5c
                if (r14 != 0) goto L5f
                int r3 = r13.getWeight()     // Catch: java.lang.Throwable -> L5c
                com.google.common.cache.RemovalCause r4 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L5c
                r1.enqueueNotification(r12, r14, r3, r4)     // Catch: java.lang.Throwable -> L5c
                goto L70
            L5c:
                r0 = move-exception
                goto Ld9
            L5f:
                com.google.common.cache.LocalCache r15 = r1.map     // Catch: java.lang.Throwable -> L5c
                boolean r15 = r15.isExpired(r10, r3)     // Catch: java.lang.Throwable -> L5c
                if (r15 == 0) goto L7d
                int r3 = r13.getWeight()     // Catch: java.lang.Throwable -> L5c
                com.google.common.cache.RemovalCause r4 = com.google.common.cache.RemovalCause.EXPIRED     // Catch: java.lang.Throwable -> L5c
                r1.enqueueNotification(r12, r14, r3, r4)     // Catch: java.lang.Throwable -> L5c
            L70:
                java.util.Queue<com.google.common.cache.ReferenceEntry> r3 = r1.writeQueue     // Catch: java.lang.Throwable -> L5c
                r3.remove(r10)     // Catch: java.lang.Throwable -> L5c
                java.util.Queue<com.google.common.cache.ReferenceEntry> r3 = r1.accessQueue     // Catch: java.lang.Throwable -> L5c
                r3.remove(r10)     // Catch: java.lang.Throwable -> L5c
                r1.count = r5     // Catch: java.lang.Throwable -> L5c
                goto L92
            L7d:
                r1.recordLockedRead(r10, r3)     // Catch: java.lang.Throwable -> L5c
                com.google.common.cache.AbstractCache$StatsCounter r0 = r1.statsCounter     // Catch: java.lang.Throwable -> L5c
                r0.recordHits()     // Catch: java.lang.Throwable -> L5c
                r1.unlock()
                r1.runUnlockedCleanup()
                return r14
            L8c:
                com.google.common.cache.ReferenceEntry r10 = r10.getNext()     // Catch: java.lang.Throwable -> L5c
                goto L27
            L91:
                r13 = r11
            L92:
                if (r6 == 0) goto Lb0
                com.google.common.cache.LocalCache$LoadingValueReference r11 = new com.google.common.cache.LocalCache$LoadingValueReference     // Catch: java.lang.Throwable -> L5c
                r11.<init>()     // Catch: java.lang.Throwable -> L5c
                if (r10 != 0) goto Lad
                com.google.common.cache.LocalCache r3 = r1.map     // Catch: java.lang.Throwable -> L5c
                com.google.common.cache.LocalCache$EntryFactory r3 = r3.entryFactory     // Catch: java.lang.Throwable -> L5c
                r0.getClass()     // Catch: java.lang.Throwable -> L5c
                com.google.common.cache.ReferenceEntry r10 = r3.newEntry(r1, r0, r2, r9)     // Catch: java.lang.Throwable -> L5c
                r10.setValueReference(r11)     // Catch: java.lang.Throwable -> L5c
                r7.set(r8, r10)     // Catch: java.lang.Throwable -> L5c
                goto Lb0
            Lad:
                r10.setValueReference(r11)     // Catch: java.lang.Throwable -> L5c
            Lb0:
                r1.unlock()
                r1.runUnlockedCleanup()
                if (r6 == 0) goto Ld4
                monitor-enter(r10)     // Catch: java.lang.Throwable -> Lcd
                r3 = r19
                com.google.common.util.concurrent.ListenableFuture r3 = r11.loadFuture(r0, r3)     // Catch: java.lang.Throwable -> Lca
                java.lang.Object r0 = r1.getAndRecordStats(r0, r2, r11, r3)     // Catch: java.lang.Throwable -> Lca
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lca
                com.google.common.cache.AbstractCache$StatsCounter r1 = r1.statsCounter
                r1.recordMisses()
                return r0
            Lca:
                r0 = move-exception
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lca
                throw r0     // Catch: java.lang.Throwable -> Lcd
            Lcd:
                r0 = move-exception
                com.google.common.cache.AbstractCache$StatsCounter r1 = r1.statsCounter
                r1.recordMisses()
                throw r0
            Ld4:
                java.lang.Object r0 = r1.waitForLoadingValue(r10, r0, r13)
                return r0
            Ld9:
                r1.unlock()
                r1.runUnlockedCleanup()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.lockedGetOrLoad(java.lang.Object, int, com.google.common.cache.CacheLoader):java.lang.Object");
        }

        public final void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                runLockedCleanup(this.map.ticker.read());
                runUnlockedCleanup();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
        
            unlock();
            runUnlockedCleanup();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x007d, code lost:
        
            return null;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object put(int r10, java.lang.Object r11, java.lang.Object r12, boolean r13) {
            /*
                r9 = this;
                r9.lock()
                com.google.common.cache.LocalCache r0 = r9.map     // Catch: java.lang.Throwable -> L1a
                com.google.common.base.Ticker r0 = r0.ticker     // Catch: java.lang.Throwable -> L1a
                long r0 = r0.read()     // Catch: java.lang.Throwable -> L1a
                r9.runLockedCleanup(r0)     // Catch: java.lang.Throwable -> L1a
                int r2 = r9.count     // Catch: java.lang.Throwable -> L1a
                int r2 = r2 + 1
                int r3 = r9.threshold     // Catch: java.lang.Throwable -> L1a
                if (r2 <= r3) goto L1d
                r9.expand()     // Catch: java.lang.Throwable -> L1a
                goto L1d
            L1a:
                r10 = move-exception
                goto Lc6
            L1d:
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry> r2 = r9.table     // Catch: java.lang.Throwable -> L1a
                int r3 = r2.length()     // Catch: java.lang.Throwable -> L1a
                int r3 = r3 + (-1)
                r3 = r3 & r10
                java.lang.Object r4 = r2.get(r3)     // Catch: java.lang.Throwable -> L1a
                com.google.common.cache.ReferenceEntry r4 = (com.google.common.cache.ReferenceEntry) r4     // Catch: java.lang.Throwable -> L1a
                r5 = r4
            L2d:
                r6 = 0
                if (r5 == 0) goto La5
                java.lang.Object r7 = r5.getKey()     // Catch: java.lang.Throwable -> L1a
                int r8 = r5.getHash()     // Catch: java.lang.Throwable -> L1a
                if (r8 != r10) goto La0
                if (r7 == 0) goto La0
                com.google.common.cache.LocalCache r8 = r9.map     // Catch: java.lang.Throwable -> L1a
                com.google.common.base.Equivalence r8 = r8.keyEquivalence     // Catch: java.lang.Throwable -> L1a
                boolean r7 = r8.equivalent(r11, r7)     // Catch: java.lang.Throwable -> L1a
                if (r7 == 0) goto La0
                com.google.common.cache.LocalCache$ValueReference r10 = r5.getValueReference()     // Catch: java.lang.Throwable -> L1a
                java.lang.Object r2 = r10.get()     // Catch: java.lang.Throwable -> L1a
                if (r2 != 0) goto L7e
                int r13 = r9.modCount     // Catch: java.lang.Throwable -> L1a
                int r13 = r13 + 1
                r9.modCount = r13     // Catch: java.lang.Throwable -> L1a
                boolean r13 = r10.isActive()     // Catch: java.lang.Throwable -> L1a
                if (r13 == 0) goto L6b
                int r10 = r10.getWeight()     // Catch: java.lang.Throwable -> L1a
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L1a
                r9.enqueueNotification(r11, r2, r10, r13)     // Catch: java.lang.Throwable -> L1a
                r9.setValue(r5, r12, r0)     // Catch: java.lang.Throwable -> L1a
                int r10 = r9.count     // Catch: java.lang.Throwable -> L1a
                goto L72
            L6b:
                r9.setValue(r5, r12, r0)     // Catch: java.lang.Throwable -> L1a
                int r10 = r9.count     // Catch: java.lang.Throwable -> L1a
                int r10 = r10 + 1
            L72:
                r9.count = r10     // Catch: java.lang.Throwable -> L1a
                r9.evictEntries(r5)     // Catch: java.lang.Throwable -> L1a
            L77:
                r9.unlock()
                r9.runUnlockedCleanup()
                return r6
            L7e:
                if (r13 == 0) goto L8a
                r9.recordLockedRead(r5, r0)     // Catch: java.lang.Throwable -> L1a
            L83:
                r9.unlock()
                r9.runUnlockedCleanup()
                return r2
            L8a:
                int r13 = r9.modCount     // Catch: java.lang.Throwable -> L1a
                int r13 = r13 + 1
                r9.modCount = r13     // Catch: java.lang.Throwable -> L1a
                int r10 = r10.getWeight()     // Catch: java.lang.Throwable -> L1a
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> L1a
                r9.enqueueNotification(r11, r2, r10, r13)     // Catch: java.lang.Throwable -> L1a
                r9.setValue(r5, r12, r0)     // Catch: java.lang.Throwable -> L1a
                r9.evictEntries(r5)     // Catch: java.lang.Throwable -> L1a
                goto L83
            La0:
                com.google.common.cache.ReferenceEntry r5 = r5.getNext()     // Catch: java.lang.Throwable -> L1a
                goto L2d
            La5:
                int r13 = r9.modCount     // Catch: java.lang.Throwable -> L1a
                int r13 = r13 + 1
                r9.modCount = r13     // Catch: java.lang.Throwable -> L1a
                com.google.common.cache.LocalCache r13 = r9.map     // Catch: java.lang.Throwable -> L1a
                com.google.common.cache.LocalCache$EntryFactory r13 = r13.entryFactory     // Catch: java.lang.Throwable -> L1a
                r11.getClass()     // Catch: java.lang.Throwable -> L1a
                com.google.common.cache.ReferenceEntry r10 = r13.newEntry(r9, r11, r10, r4)     // Catch: java.lang.Throwable -> L1a
                r9.setValue(r10, r12, r0)     // Catch: java.lang.Throwable -> L1a
                r2.set(r3, r10)     // Catch: java.lang.Throwable -> L1a
                int r11 = r9.count     // Catch: java.lang.Throwable -> L1a
                int r11 = r11 + 1
                r9.count = r11     // Catch: java.lang.Throwable -> L1a
                r9.evictEntries(r10)     // Catch: java.lang.Throwable -> L1a
                goto L77
            Lc6:
                r9.unlock()
                r9.runUnlockedCleanup()
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.put(int, java.lang.Object, java.lang.Object, boolean):java.lang.Object");
        }

        public final void recordLockedRead(ReferenceEntry referenceEntry, long j) {
            if (this.map.expiresAfterAccess()) {
                referenceEntry.setAccessTime(j);
            }
            this.accessQueue.add(referenceEntry);
        }

        public final void recordRead(ReferenceEntry referenceEntry, long j) {
            if (this.map.expiresAfterAccess()) {
                referenceEntry.setAccessTime(j);
            }
            this.recencyQueue.add(referenceEntry);
        }

        public final void removeCollectedEntry(ReferenceEntry referenceEntry) {
            Object key = referenceEntry.getKey();
            referenceEntry.getHash();
            enqueueNotification(key, referenceEntry.getValueReference().get(), referenceEntry.getValueReference().getWeight(), RemovalCause.COLLECTED);
            this.writeQueue.remove(referenceEntry);
            this.accessQueue.remove(referenceEntry);
        }

        public final boolean removeEntry(ReferenceEntry referenceEntry, int i, RemovalCause removalCause) {
            AtomicReferenceArray<ReferenceEntry> atomicReferenceArray = this.table;
            int length = i & (atomicReferenceArray.length() - 1);
            ReferenceEntry referenceEntry2 = atomicReferenceArray.get(length);
            for (ReferenceEntry next = referenceEntry2; next != null; next = next.getNext()) {
                if (next == referenceEntry) {
                    this.modCount++;
                    ReferenceEntry referenceEntryRemoveValueFromChain = removeValueFromChain(referenceEntry2, next, next.getKey(), next.getValueReference().get(), next.getValueReference(), removalCause);
                    int i2 = this.count - 1;
                    atomicReferenceArray.set(length, referenceEntryRemoveValueFromChain);
                    this.count = i2;
                    return true;
                }
            }
            return false;
        }

        public final ReferenceEntry removeEntryFromChain(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            int i = this.count;
            ReferenceEntry next = referenceEntry2.getNext();
            while (referenceEntry != referenceEntry2) {
                ReferenceEntry referenceEntryCopyEntry = copyEntry(referenceEntry, next);
                if (referenceEntryCopyEntry != null) {
                    next = referenceEntryCopyEntry;
                } else {
                    removeCollectedEntry(referenceEntry);
                    i--;
                }
                referenceEntry = referenceEntry.getNext();
            }
            this.count = i;
            return next;
        }

        public final ReferenceEntry removeValueFromChain(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj, Object obj2, ValueReference valueReference, RemovalCause removalCause) {
            enqueueNotification(obj, obj2, valueReference.getWeight(), removalCause);
            this.writeQueue.remove(referenceEntry2);
            this.accessQueue.remove(referenceEntry2);
            if (!valueReference.isLoading()) {
                return removeEntryFromChain(referenceEntry, referenceEntry2);
            }
            valueReference.notifyNewValue(null);
            return referenceEntry;
        }

        public final void runLockedCleanup(long j) {
            if (tryLock()) {
                try {
                    drainReferenceQueues();
                    expireEntries(j);
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public final void runUnlockedCleanup() {
            if (isHeldByCurrentThread()) {
                return;
            }
            LocalCache localCache = this.map;
            while (((RemovalNotification) localCache.removalNotificationQueue.poll()) != null) {
                try {
                    localCache.removalListener.getClass();
                } catch (Throwable th) {
                    LocalCache.logger.log(Level.WARNING, "Exception thrown by removal listener", th);
                }
            }
        }

        public final Object scheduleRefresh(ReferenceEntry referenceEntry, Object obj, int i, Object obj2, long j, CacheLoader cacheLoader) {
            Object uninterruptibly;
            LoadingValueReference loadingValueReference;
            if (this.map.refreshNanos > 0 && j - referenceEntry.getWriteTime() > this.map.refreshNanos && !referenceEntry.getValueReference().isLoading()) {
                lock();
                try {
                    long j2 = this.map.ticker.read();
                    runLockedCleanup(j2);
                    AtomicReferenceArray<ReferenceEntry> atomicReferenceArray = this.table;
                    int length = (atomicReferenceArray.length() - 1) & i;
                    ReferenceEntry referenceEntry2 = atomicReferenceArray.get(length);
                    ReferenceEntry next = referenceEntry2;
                    while (true) {
                        uninterruptibly = null;
                        if (next == null) {
                            this.modCount++;
                            loadingValueReference = new LoadingValueReference();
                            EntryFactory entryFactory = this.map.entryFactory;
                            obj.getClass();
                            ReferenceEntry referenceEntryNewEntry = entryFactory.newEntry(this, obj, i, referenceEntry2);
                            referenceEntryNewEntry.setValueReference(loadingValueReference);
                            atomicReferenceArray.set(length, referenceEntryNewEntry);
                            break;
                        }
                        Object key = next.getKey();
                        if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                            ValueReference valueReference = next.getValueReference();
                            if (!valueReference.isLoading() && j2 - next.getWriteTime() >= this.map.refreshNanos) {
                                this.modCount++;
                                loadingValueReference = new LoadingValueReference(valueReference);
                                next.setValueReference(loadingValueReference);
                            }
                            unlock();
                            runUnlockedCleanup();
                            loadingValueReference = null;
                        } else {
                            next = next.getNext();
                        }
                    }
                    if (loadingValueReference != null) {
                        ListenableFuture listenableFutureLoadFuture = loadingValueReference.loadFuture(obj, cacheLoader);
                        LocalCache$Segment$$ExternalSyntheticLambda0 localCache$Segment$$ExternalSyntheticLambda0 = new LocalCache$Segment$$ExternalSyntheticLambda0();
                        localCache$Segment$$ExternalSyntheticLambda0.f$0 = this;
                        localCache$Segment$$ExternalSyntheticLambda0.f$1 = obj;
                        localCache$Segment$$ExternalSyntheticLambda0.f$2 = i;
                        localCache$Segment$$ExternalSyntheticLambda0.f$3 = loadingValueReference;
                        localCache$Segment$$ExternalSyntheticLambda0.f$4 = listenableFutureLoadFuture;
                        VarHandle.storeStoreFence();
                        listenableFutureLoadFuture.addListener(MoreExecutors.directExecutor(), localCache$Segment$$ExternalSyntheticLambda0);
                        if (listenableFutureLoadFuture.isDone()) {
                            try {
                                uninterruptibly = Uninterruptibles.getUninterruptibly(listenableFutureLoadFuture);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                    if (uninterruptibly != null) {
                        return uninterruptibly;
                    }
                } finally {
                    unlock();
                    runUnlockedCleanup();
                }
            }
            return obj2;
        }

        public final void setValue(ReferenceEntry referenceEntry, Object obj, long j) {
            ValueReference valueReference = referenceEntry.getValueReference();
            this.map.weigher.getClass();
            referenceEntry.setValueReference(this.map.valueStrength.referenceValue(this, referenceEntry, obj));
            drainRecencyQueue();
            this.totalWeight++;
            if (this.map.expiresAfterAccess()) {
                referenceEntry.setAccessTime(j);
            }
            LocalCache localCache = this.map;
            if (localCache.expiresAfterWrite() || localCache.refreshNanos > 0) {
                referenceEntry.setWriteTime(j);
            }
            this.accessQueue.add(referenceEntry);
            this.writeQueue.add(referenceEntry);
            valueReference.notifyNewValue(obj);
        }

        public final void storeLoadedValue(Object obj, int i, LoadingValueReference loadingValueReference, Object obj2) {
            RemovalCause removalCause = RemovalCause.REPLACED;
            lock();
            try {
                long j = this.map.ticker.read();
                runLockedCleanup(j);
                int i2 = this.count + 1;
                if (i2 > this.threshold) {
                    expand();
                    i2 = this.count + 1;
                }
                AtomicReferenceArray<ReferenceEntry> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                ReferenceEntry referenceEntry = atomicReferenceArray.get(length);
                ReferenceEntry next = referenceEntry;
                while (true) {
                    if (next == null) {
                        this.modCount++;
                        EntryFactory entryFactory = this.map.entryFactory;
                        obj.getClass();
                        ReferenceEntry referenceEntryNewEntry = entryFactory.newEntry(this, obj, i, referenceEntry);
                        setValue(referenceEntryNewEntry, obj2, j);
                        atomicReferenceArray.set(length, referenceEntryNewEntry);
                        this.count = i2;
                        evictEntries(referenceEntryNewEntry);
                        break;
                    }
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        ValueReference valueReference = next.getValueReference();
                        Object obj3 = valueReference.get();
                        if (loadingValueReference == valueReference || (obj3 == null && valueReference != LocalCache.UNSET)) {
                            this.modCount++;
                            if (loadingValueReference.oldValue.isActive()) {
                                if (obj3 == null) {
                                    removalCause = RemovalCause.COLLECTED;
                                }
                                enqueueNotification(obj, obj3, loadingValueReference.getWeight(), removalCause);
                                i2--;
                            }
                            setValue(next, obj2, j);
                            this.count = i2;
                            evictEntries(next);
                        } else {
                            enqueueNotification(obj, obj2, 0, removalCause);
                        }
                    } else {
                        next = next.getNext();
                    }
                }
                unlock();
                runUnlockedCleanup();
            } catch (Throwable th) {
                unlock();
                runUnlockedCleanup();
                throw th;
            }
        }

        public final void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    drainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }

        public final Object waitForLoadingValue(ReferenceEntry referenceEntry, Object obj, ValueReference valueReference) {
            if (!valueReference.isLoading()) {
                throw new AssertionError();
            }
            Preconditions.checkState(obj, !Thread.holdsLock(referenceEntry), "Recursive load of: %s");
            try {
                Object objWaitForValue = valueReference.waitForValue();
                if (objWaitForValue != null) {
                    recordRead(referenceEntry, this.map.ticker.read());
                    return objWaitForValue;
                }
                throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + obj + ".");
            } finally {
                this.statsCounter.recordMisses();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class SoftValueReference extends SoftReference implements ValueReference {
        public final ReferenceEntry entry;

        public SoftValueReference(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            super(obj, referenceQueue);
            this.entry = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ValueReference copyFor(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return new SoftValueReference(referenceQueue, obj, referenceEntry);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ReferenceEntry getEntry() {
            return this.entry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int getWeight() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean isLoading() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final void notifyNewValue(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final Object waitForValue() {
            return get();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    abstract class Strength {
        public static final /* synthetic */ Strength[] $VALUES;
        public static final AnonymousClass2 SOFT = null;
        public static final AnonymousClass1 STRONG;
        public static final AnonymousClass3 WEAK;

        /* JADX WARN: Type inference failed for: r0v0, types: [com.google.common.cache.LocalCache$Strength, com.google.common.cache.LocalCache$Strength$1] */
        /* JADX WARN: Type inference failed for: r2v0, types: [com.google.common.cache.LocalCache$Strength, com.google.common.cache.LocalCache$Strength$3] */
        static {
            ?? r0 = new Strength() { // from class: com.google.common.cache.LocalCache.Strength.1
                @Override // com.google.common.cache.LocalCache.Strength
                public final Equivalence defaultEquivalence() {
                    return Equivalence.equals();
                }

                @Override // com.google.common.cache.LocalCache.Strength
                public final ValueReference referenceValue(Segment segment, ReferenceEntry referenceEntry, Object obj) {
                    return new StrongValueReference(obj);
                }
            };
            STRONG = r0;
            Strength strength = new Strength() { // from class: com.google.common.cache.LocalCache.Strength.2
                @Override // com.google.common.cache.LocalCache.Strength
                public final Equivalence defaultEquivalence() {
                    return Equivalence.identity();
                }

                @Override // com.google.common.cache.LocalCache.Strength
                public final ValueReference referenceValue(Segment segment, ReferenceEntry referenceEntry, Object obj) {
                    return new SoftValueReference(segment.valueReferenceQueue, obj, referenceEntry);
                }
            };
            ?? r2 = new Strength() { // from class: com.google.common.cache.LocalCache.Strength.3
                @Override // com.google.common.cache.LocalCache.Strength
                public final Equivalence defaultEquivalence() {
                    return Equivalence.identity();
                }

                @Override // com.google.common.cache.LocalCache.Strength
                public final ValueReference referenceValue(Segment segment, ReferenceEntry referenceEntry, Object obj) {
                    return new WeakValueReference(segment.valueReferenceQueue, obj, referenceEntry);
                }
            };
            WEAK = r2;
            $VALUES = new Strength[]{r0, strength, r2};
        }

        public static Strength valueOf(String str) {
            return (Strength) Enum.valueOf(Strength.class, str);
        }

        public static Strength[] values() {
            return (Strength[]) $VALUES.clone();
        }

        public abstract Equivalence defaultEquivalence();

        public abstract ValueReference referenceValue(Segment segment, ReferenceEntry referenceEntry, Object obj);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StrongAccessEntry extends StrongEntry {
        public volatile long accessTime;
        public ReferenceEntry nextAccess;
        public ReferenceEntry previousAccess;

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public long getAccessTime() {
            return this.accessTime;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNextInAccessQueue() {
            return this.nextAccess;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getPreviousInAccessQueue() {
            return this.previousAccess;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setAccessTime(long j) {
            this.accessTime = j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setNextInAccessQueue(ReferenceEntry referenceEntry) {
            this.nextAccess = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInAccessQueue(ReferenceEntry referenceEntry) {
            this.previousAccess = referenceEntry;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StrongAccessWriteEntry extends StrongEntry {
        public volatile long accessTime;
        public ReferenceEntry nextAccess;
        public ReferenceEntry nextWrite;
        public ReferenceEntry previousAccess;
        public ReferenceEntry previousWrite;
        public volatile long writeTime;

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public long getAccessTime() {
            return this.accessTime;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNextInAccessQueue() {
            return this.nextAccess;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNextInWriteQueue() {
            return this.nextWrite;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getPreviousInAccessQueue() {
            return this.previousAccess;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getPreviousInWriteQueue() {
            return this.previousWrite;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public long getWriteTime() {
            return this.writeTime;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setAccessTime(long j) {
            this.accessTime = j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setNextInAccessQueue(ReferenceEntry referenceEntry) {
            this.nextAccess = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setNextInWriteQueue(ReferenceEntry referenceEntry) {
            this.nextWrite = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInAccessQueue(ReferenceEntry referenceEntry) {
            this.previousAccess = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInWriteQueue(ReferenceEntry referenceEntry) {
            this.previousWrite = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setWriteTime(long j) {
            this.writeTime = j;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class StrongEntry extends AbstractReferenceEntry {
        public final int hash;
        public final Object key;
        public final ReferenceEntry next;
        public volatile ValueReference valueReference = LocalCache.UNSET;

        public StrongEntry(Object obj, int i, ReferenceEntry referenceEntry) {
            this.key = obj;
            this.hash = i;
            this.next = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public int getHash() {
            return this.hash;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public Object getKey() {
            return this.key;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNext() {
            return this.next;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ValueReference getValueReference() {
            return this.valueReference;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setValueReference(ValueReference valueReference) {
            this.valueReference = valueReference;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class StrongValueReference implements ValueReference {
        public final Object referent;

        public StrongValueReference(Object obj) {
            this.referent = obj;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final ValueReference copyFor(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public Object get() {
            return this.referent;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ReferenceEntry getEntry() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int getWeight() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean isLoading() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final void notifyNewValue(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final Object waitForValue() {
            return get();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StrongWriteEntry extends StrongEntry {
        public ReferenceEntry nextWrite;
        public ReferenceEntry previousWrite;
        public volatile long writeTime;

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNextInWriteQueue() {
            return this.nextWrite;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getPreviousInWriteQueue() {
            return this.previousWrite;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public long getWriteTime() {
            return this.writeTime;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setNextInWriteQueue(ReferenceEntry referenceEntry) {
            this.nextWrite = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInWriteQueue(ReferenceEntry referenceEntry) {
            this.previousWrite = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setWriteTime(long j) {
            this.writeTime = j;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ValueReference {
        ValueReference copyFor(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry);

        Object get();

        ReferenceEntry getEntry();

        int getWeight();

        boolean isActive();

        boolean isLoading();

        void notifyNewValue(Object obj);

        Object waitForValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Values extends AbstractCollection {
        public Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return LocalCache.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            return new KeyIterator(LocalCache.this, 2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return LocalCache.this.size();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WeakAccessEntry extends WeakEntry {
        public volatile long accessTime;
        public ReferenceEntry nextAccess;
        public ReferenceEntry previousAccess;

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public long getAccessTime() {
            return this.accessTime;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNextInAccessQueue() {
            return this.nextAccess;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getPreviousInAccessQueue() {
            return this.previousAccess;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setAccessTime(long j) {
            this.accessTime = j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setNextInAccessQueue(ReferenceEntry referenceEntry) {
            this.nextAccess = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInAccessQueue(ReferenceEntry referenceEntry) {
            this.previousAccess = referenceEntry;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WeakAccessWriteEntry extends WeakEntry {
        public volatile long accessTime;
        public ReferenceEntry nextAccess;
        public ReferenceEntry nextWrite;
        public ReferenceEntry previousAccess;
        public ReferenceEntry previousWrite;
        public volatile long writeTime;

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public long getAccessTime() {
            return this.accessTime;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNextInAccessQueue() {
            return this.nextAccess;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNextInWriteQueue() {
            return this.nextWrite;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getPreviousInAccessQueue() {
            return this.previousAccess;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getPreviousInWriteQueue() {
            return this.previousWrite;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public long getWriteTime() {
            return this.writeTime;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setAccessTime(long j) {
            this.accessTime = j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setNextInAccessQueue(ReferenceEntry referenceEntry) {
            this.nextAccess = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setNextInWriteQueue(ReferenceEntry referenceEntry) {
            this.nextWrite = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInAccessQueue(ReferenceEntry referenceEntry) {
            this.previousAccess = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInWriteQueue(ReferenceEntry referenceEntry) {
            this.previousWrite = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setWriteTime(long j) {
            this.writeTime = j;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class WeakEntry extends WeakReference implements ReferenceEntry {
        public final int hash;
        public final ReferenceEntry next;
        public volatile ValueReference valueReference;

        public WeakEntry(ReferenceQueue referenceQueue, Object obj, int i, ReferenceEntry referenceEntry) {
            super(obj, referenceQueue);
            this.valueReference = LocalCache.UNSET;
            this.hash = i;
            this.next = referenceEntry;
        }

        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public int getHash() {
            return this.hash;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public Object getKey() {
            return get();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNext() {
            return this.next;
        }

        public ReferenceEntry getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ValueReference getValueReference() {
            return this.valueReference;
        }

        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        public void setAccessTime(long j) {
            throw new UnsupportedOperationException();
        }

        public void setNextInAccessQueue(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        public void setNextInWriteQueue(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInAccessQueue(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInWriteQueue(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setValueReference(ValueReference valueReference) {
            this.valueReference = valueReference;
        }

        public void setWriteTime(long j) {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class WeakValueReference extends WeakReference implements ValueReference {
        public final ReferenceEntry entry;

        public WeakValueReference(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            super(obj, referenceQueue);
            this.entry = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ValueReference copyFor(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return new WeakValueReference(referenceQueue, obj, referenceEntry);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ReferenceEntry getEntry() {
            return this.entry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int getWeight() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean isLoading() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final void notifyNewValue(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final Object waitForValue() {
            return get();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WeakWriteEntry extends WeakEntry {
        public ReferenceEntry nextWrite;
        public ReferenceEntry previousWrite;
        public volatile long writeTime;

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getNextInWriteQueue() {
            return this.nextWrite;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry getPreviousInWriteQueue() {
            return this.previousWrite;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public long getWriteTime() {
            return this.writeTime;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setNextInWriteQueue(ReferenceEntry referenceEntry) {
            this.nextWrite = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInWriteQueue(ReferenceEntry referenceEntry) {
            this.previousWrite = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setWriteTime(long j) {
            this.writeTime = j;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WriteThroughEntry implements Map.Entry {
        public Object key;
        public /* synthetic */ LocalCache this$0;
        public Object value;

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (this.key.equals(entry.getKey()) && this.value.equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.value.hashCode() ^ this.key.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object objPut = this.this$0.put(this.key, obj);
            this.value = obj;
            return objPut;
        }

        public final String toString() {
            return getKey() + "=" + getValue();
        }
    }

    public LocalCache(CacheBuilder cacheBuilder, CacheLoader cacheLoader) {
        this.concurrencyLevel = Math.min(cacheBuilder.getConcurrencyLevel(), OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        Strength keyStrength = cacheBuilder.getKeyStrength();
        this.keyStrength = keyStrength;
        this.valueStrength = cacheBuilder.getValueStrength();
        this.keyEquivalence = cacheBuilder.getKeyEquivalence();
        this.valueEquivalence = cacheBuilder.getValueEquivalence();
        long maximumWeight = cacheBuilder.getMaximumWeight();
        this.maxWeight = maximumWeight;
        Weigher weigher = cacheBuilder.getWeigher();
        this.weigher = weigher;
        this.expireAfterAccessNanos = cacheBuilder.getExpireAfterAccessNanos();
        this.expireAfterWriteNanos = cacheBuilder.getExpireAfterWriteNanos();
        long refreshNanos = cacheBuilder.getRefreshNanos();
        this.refreshNanos = refreshNanos;
        RemovalListener removalListener = cacheBuilder.getRemovalListener();
        this.removalListener = removalListener;
        this.removalNotificationQueue = removalListener == CacheBuilder.NullListener.INSTANCE ? DISCARDING_QUEUE : new ConcurrentLinkedQueue();
        int i = 0;
        boolean z = expiresAfterWrite() || refreshNanos > 0 || expiresAfterAccess();
        Ticker ticker = cacheBuilder.ticker;
        this.ticker = ticker == null ? z ? Ticker.SYSTEM_TICKER : CacheBuilder.NULL_TICKER : ticker;
        this.entryFactory = EntryFactory.factories[(keyStrength == Strength.WEAK ? (char) 4 : (char) 0) | ((expiresAfterAccess() || evictsBySize() || expiresAfterAccess()) ? (char) 1 : (char) 0) | (expiresAfterWrite() || expiresAfterWrite() || (refreshNanos > 0L ? 1 : (refreshNanos == 0L ? 0 : -1)) > 0 ? 2 : 0)];
        this.defaultLoader = cacheLoader;
        int iMin = Math.min(cacheBuilder.getInitialCapacity(), 1073741824);
        if (evictsBySize() && weigher == CacheBuilder.OneWeigher.INSTANCE) {
            iMin = (int) Math.min(iMin, maximumWeight);
        }
        int i2 = 0;
        int i3 = 1;
        while (i3 < this.concurrencyLevel && (!evictsBySize() || i3 * 20 <= this.maxWeight)) {
            i2++;
            i3 <<= 1;
        }
        this.segmentShift = 32 - i2;
        this.segmentMask = i3 - 1;
        this.segments = new Segment[i3];
        int i4 = iMin / i3;
        int i5 = 1;
        while (i5 < (i4 * i3 < iMin ? i4 + 1 : i4)) {
            i5 <<= 1;
        }
        if (evictsBySize()) {
            long j = this.maxWeight;
            long j2 = i3;
            long j3 = (j / j2) + 1;
            long j4 = j % j2;
            while (true) {
                Segment[] segmentArr = this.segments;
                if (i >= segmentArr.length) {
                    return;
                }
                if (i == j4) {
                    j3--;
                }
                long j5 = j3;
                segmentArr[i] = new Segment(this, i5, j5, (AbstractCache$StatsCounter) cacheBuilder.getStatsCounterSupplier().get());
                i++;
                j3 = j5;
            }
        } else {
            while (true) {
                Segment[] segmentArr2 = this.segments;
                if (i >= segmentArr2.length) {
                    return;
                }
                segmentArr2[i] = new Segment(this, i5, -1L, (AbstractCache$StatsCounter) cacheBuilder.getStatsCounterSupplier().get());
                i++;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Strength.AnonymousClass1 anonymousClass1 = Strength.STRONG;
        for (Segment segment : this.segments) {
            if (segment.count != 0) {
                segment.lock();
                try {
                    segment.runLockedCleanup(segment.map.ticker.read());
                    AtomicReferenceArray<ReferenceEntry> atomicReferenceArray = segment.table;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        for (ReferenceEntry next = atomicReferenceArray.get(i); next != null; next = next.getNext()) {
                            if (next.getValueReference().isActive()) {
                                Object key = next.getKey();
                                Object obj = next.getValueReference().get();
                                RemovalCause removalCause = (key == null || obj == null) ? RemovalCause.COLLECTED : RemovalCause.EXPLICIT;
                                next.getHash();
                                segment.enqueueNotification(key, obj, next.getValueReference().getWeight(), removalCause);
                            }
                        }
                    }
                    for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                        atomicReferenceArray.set(i2, null);
                    }
                    if (segment.map.keyStrength != anonymousClass1) {
                        while (segment.keyReferenceQueue.poll() != null) {
                        }
                    }
                    if (segment.map.valueStrength != anonymousClass1) {
                        while (segment.valueReferenceQueue.poll() != null) {
                        }
                    }
                    segment.writeQueue.clear();
                    segment.accessQueue.clear();
                    segment.readCount.set(0);
                    segment.modCount++;
                    segment.count = 0;
                    segment.unlock();
                    segment.runUnlockedCleanup();
                } catch (Throwable th) {
                    segment.unlock();
                    segment.runUnlockedCleanup();
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0040 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044 A[Catch: all -> 0x0053, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0053, blocks: (B:6:0x000f, B:8:0x0013, B:24:0x0044, B:11:0x0023, B:13:0x002b, B:16:0x0034, B:19:0x003a, B:20:0x003d, B:15:0x0031), top: B:35:0x000f, inners: #1 }] */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean containsKey(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            int r1 = r5.hash(r6)
            com.google.common.cache.LocalCache$Segment r5 = r5.segmentFor(r1)
            r5.getClass()
            int r2 = r5.count     // Catch: java.lang.Throwable -> L53
            if (r2 == 0) goto L55
            com.google.common.cache.LocalCache r2 = r5.map     // Catch: java.lang.Throwable -> L53
            com.google.common.base.Ticker r2 = r2.ticker     // Catch: java.lang.Throwable -> L53
            long r2 = r2.read()     // Catch: java.lang.Throwable -> L53
            com.google.common.cache.ReferenceEntry r6 = r5.getEntry(r1, r6)     // Catch: java.lang.Throwable -> L53
            r1 = 0
            if (r6 != 0) goto L23
            goto L37
        L23:
            com.google.common.cache.LocalCache r4 = r5.map     // Catch: java.lang.Throwable -> L53
            boolean r4 = r4.isExpired(r6, r2)     // Catch: java.lang.Throwable -> L53
            if (r4 == 0) goto L3e
            boolean r6 = r5.tryLock()     // Catch: java.lang.Throwable -> L53
            if (r6 == 0) goto L37
            r5.expireEntries(r2)     // Catch: java.lang.Throwable -> L39
            r5.unlock()     // Catch: java.lang.Throwable -> L53
        L37:
            r6 = r1
            goto L3e
        L39:
            r6 = move-exception
            r5.unlock()     // Catch: java.lang.Throwable -> L53
            throw r6     // Catch: java.lang.Throwable -> L53
        L3e:
            if (r6 != 0) goto L44
            r5.postReadCleanup()
            return r0
        L44:
            com.google.common.cache.LocalCache$ValueReference r6 = r6.getValueReference()     // Catch: java.lang.Throwable -> L53
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L53
            if (r6 == 0) goto L4f
            r0 = 1
        L4f:
            r5.postReadCleanup()
            return r0
        L53:
            r6 = move-exception
            goto L59
        L55:
            r5.postReadCleanup()
            return r0
        L59:
            r5.postReadCleanup()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.containsKey(java.lang.Object):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        boolean z = false;
        if (obj == null) {
            return false;
        }
        long j = this.ticker.read();
        Segment[] segmentArr = this.segments;
        long j2 = -1;
        int i = 0;
        while (i < 3) {
            int length = segmentArr.length;
            long j3 = 0;
            for (?? r12 = z; r12 < length; r12++) {
                Segment segment = segmentArr[r12];
                int i2 = segment.count;
                AtomicReferenceArray<ReferenceEntry> atomicReferenceArray = segment.table;
                boolean z2 = z;
                for (?? r15 = z2; r15 < atomicReferenceArray.length(); r15++) {
                    ReferenceEntry next = atomicReferenceArray.get(r15);
                    while (next != null) {
                        Segment[] segmentArr2 = segmentArr;
                        Object liveValue = segment.getLiveValue(next, j);
                        ReferenceEntry referenceEntry = next;
                        if (liveValue != null && this.valueEquivalence.equivalent(obj, liveValue)) {
                            return true;
                        }
                        next = referenceEntry.getNext();
                        segmentArr = segmentArr2;
                    }
                }
                j3 += segment.modCount;
                z = z2;
            }
            boolean z3 = z;
            Segment[] segmentArr3 = segmentArr;
            if (j3 == j2) {
                return z3;
            }
            i++;
            j2 = j3;
            z = z3;
            segmentArr = segmentArr3;
        }
        return z;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        KeySet keySet = this.entrySet;
        if (keySet != null) {
            return keySet;
        }
        KeySet keySet2 = new KeySet(this, 1);
        this.entrySet = keySet2;
        return keySet2;
    }

    public final boolean evictsBySize() {
        return this.maxWeight >= 0;
    }

    public final boolean expiresAfterAccess() {
        return this.expireAfterAccessNanos > 0;
    }

    public final boolean expiresAfterWrite() {
        return this.expireAfterWriteNanos > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045 A[Catch: all -> 0x0062, TRY_ENTER, TryCatch #0 {all -> 0x0062, blocks: (B:6:0x000f, B:8:0x0013, B:25:0x0045, B:27:0x004f, B:32:0x0065, B:11:0x0022, B:13:0x002a, B:16:0x0033, B:19:0x0039, B:20:0x003d, B:15:0x0030), top: B:37:0x000f, inners: #1 }] */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(java.lang.Object r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 != 0) goto L4
            return r0
        L4:
            int r4 = r9.hash(r10)
            com.google.common.cache.LocalCache$Segment r1 = r9.segmentFor(r4)
            r1.getClass()
            int r9 = r1.count     // Catch: java.lang.Throwable -> L62
            if (r9 == 0) goto L68
            com.google.common.cache.LocalCache r9 = r1.map     // Catch: java.lang.Throwable -> L62
            com.google.common.base.Ticker r9 = r9.ticker     // Catch: java.lang.Throwable -> L62
            long r6 = r9.read()     // Catch: java.lang.Throwable -> L62
            com.google.common.cache.ReferenceEntry r9 = r1.getEntry(r4, r10)     // Catch: java.lang.Throwable -> L62
            if (r9 != 0) goto L22
            goto L36
        L22:
            com.google.common.cache.LocalCache r10 = r1.map     // Catch: java.lang.Throwable -> L62
            boolean r10 = r10.isExpired(r9, r6)     // Catch: java.lang.Throwable -> L62
            if (r10 == 0) goto L3e
            boolean r9 = r1.tryLock()     // Catch: java.lang.Throwable -> L62
            if (r9 == 0) goto L36
            r1.expireEntries(r6)     // Catch: java.lang.Throwable -> L38
            r1.unlock()     // Catch: java.lang.Throwable -> L62
        L36:
            r2 = r0
            goto L3f
        L38:
            r0 = move-exception
            r9 = r0
            r1.unlock()     // Catch: java.lang.Throwable -> L62
            throw r9     // Catch: java.lang.Throwable -> L62
        L3e:
            r2 = r9
        L3f:
            if (r2 != 0) goto L45
            r1.postReadCleanup()
            return r0
        L45:
            com.google.common.cache.LocalCache$ValueReference r9 = r2.getValueReference()     // Catch: java.lang.Throwable -> L62
            java.lang.Object r5 = r9.get()     // Catch: java.lang.Throwable -> L62
            if (r5 == 0) goto L65
            r1.recordRead(r2, r6)     // Catch: java.lang.Throwable -> L62
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Throwable -> L62
            com.google.common.cache.LocalCache r9 = r1.map     // Catch: java.lang.Throwable -> L62
            com.google.common.cache.CacheLoader r8 = r9.defaultLoader     // Catch: java.lang.Throwable -> L62
            java.lang.Object r9 = r1.scheduleRefresh(r2, r3, r4, r5, r6, r8)     // Catch: java.lang.Throwable -> L62
            r1.postReadCleanup()
            return r9
        L62:
            r0 = move-exception
            r9 = r0
            goto L6c
        L65:
            r1.tryDrainReferenceQueues()     // Catch: java.lang.Throwable -> L62
        L68:
            r1.postReadCleanup()
            return r0
        L6c:
            r1.postReadCleanup()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.get(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    public final int hash(Object obj) {
        int iDoHash;
        Equivalence equivalence = this.keyEquivalence;
        if (obj == null) {
            equivalence.getClass();
            iDoHash = 0;
        } else {
            iDoHash = equivalence.doHash(obj);
        }
        int i = iDoHash + ((iDoHash << 15) ^ (-12931));
        int i2 = i ^ (i >>> 10);
        int i3 = i2 + (i2 << 3);
        int i4 = i3 ^ (i3 >>> 6);
        int i5 = (i4 << 2) + (i4 << 14) + i4;
        return (i5 >>> 16) ^ i5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        Segment[] segmentArr = this.segments;
        long j = 0;
        for (Segment segment : segmentArr) {
            if (segment.count != 0) {
                return false;
            }
            j += r7.modCount;
        }
        if (j == 0) {
            return true;
        }
        for (Segment segment2 : segmentArr) {
            if (segment2.count != 0) {
                return false;
            }
            j -= r8.modCount;
        }
        return j == 0;
    }

    public final boolean isExpired(ReferenceEntry referenceEntry, long j) {
        referenceEntry.getClass();
        if (!expiresAfterAccess() || j - referenceEntry.getAccessTime() < this.expireAfterAccessNanos) {
            return expiresAfterWrite() && j - referenceEntry.getWriteTime() >= this.expireAfterWriteNanos;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        KeySet keySet = this.keySet;
        if (keySet != null) {
            return keySet;
        }
        KeySet keySet2 = new KeySet(this, 0);
        this.keySet = keySet2;
        return keySet2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iHash = hash(obj);
        return segmentFor(iHash).put(iHash, obj, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object putIfAbsent(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iHash = hash(obj);
        return segmentFor(iHash).put(iHash, obj, obj2, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        r7 = r4.getValueReference();
        r6 = r7.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
    
        if (r2.map.valueEquivalence.equivalent(r14, r6) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
    
        r8 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
    
        if (r6 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if (r7.isActive() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        r8 = com.google.common.cache.RemovalCause.COLLECTED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        r2.modCount++;
        r13 = r2.removeValueFromChain(r3, r4, r5, r6, r7, r8);
        r14 = r2.count - 1;
        r9.set(r11, r13);
        r2.count = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0078, code lost:
    
        if (r8 != r12) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        r0 = true;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean remove(java.lang.Object r13, java.lang.Object r14) {
        /*
            r12 = this;
            r0 = 0
            if (r13 == 0) goto L91
            if (r14 != 0) goto L7
            goto L91
        L7:
            int r1 = r12.hash(r13)
            com.google.common.cache.LocalCache$Segment r2 = r12.segmentFor(r1)
            com.google.common.cache.RemovalCause r12 = com.google.common.cache.RemovalCause.EXPLICIT
            r2.lock()
            com.google.common.cache.LocalCache r3 = r2.map     // Catch: java.lang.Throwable -> L82
            com.google.common.base.Ticker r3 = r3.ticker     // Catch: java.lang.Throwable -> L82
            long r3 = r3.read()     // Catch: java.lang.Throwable -> L82
            r2.runLockedCleanup(r3)     // Catch: java.lang.Throwable -> L82
            java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry> r9 = r2.table     // Catch: java.lang.Throwable -> L82
            int r3 = r9.length()     // Catch: java.lang.Throwable -> L82
            r10 = 1
            int r3 = r3 - r10
            r11 = r1 & r3
            java.lang.Object r3 = r9.get(r11)     // Catch: java.lang.Throwable -> L82
            com.google.common.cache.ReferenceEntry r3 = (com.google.common.cache.ReferenceEntry) r3     // Catch: java.lang.Throwable -> L82
            r4 = r3
        L30:
            if (r4 == 0) goto L7b
            java.lang.Object r5 = r4.getKey()     // Catch: java.lang.Throwable -> L82
            int r6 = r4.getHash()     // Catch: java.lang.Throwable -> L82
            if (r6 != r1) goto L85
            if (r5 == 0) goto L85
            com.google.common.cache.LocalCache r6 = r2.map     // Catch: java.lang.Throwable -> L82
            com.google.common.base.Equivalence r6 = r6.keyEquivalence     // Catch: java.lang.Throwable -> L82
            boolean r6 = r6.equivalent(r13, r5)     // Catch: java.lang.Throwable -> L82
            if (r6 == 0) goto L85
            com.google.common.cache.LocalCache$ValueReference r7 = r4.getValueReference()     // Catch: java.lang.Throwable -> L82
            java.lang.Object r6 = r7.get()     // Catch: java.lang.Throwable -> L82
            com.google.common.cache.LocalCache r13 = r2.map     // Catch: java.lang.Throwable -> L82
            com.google.common.base.Equivalence r13 = r13.valueEquivalence     // Catch: java.lang.Throwable -> L82
            boolean r13 = r13.equivalent(r14, r6)     // Catch: java.lang.Throwable -> L82
            if (r13 == 0) goto L5c
            r8 = r12
            goto L67
        L5c:
            if (r6 != 0) goto L7b
            boolean r13 = r7.isActive()     // Catch: java.lang.Throwable -> L82
            if (r13 == 0) goto L7b
            com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L82
            r8 = r13
        L67:
            int r13 = r2.modCount     // Catch: java.lang.Throwable -> L82
            int r13 = r13 + r10
            r2.modCount = r13     // Catch: java.lang.Throwable -> L82
            com.google.common.cache.ReferenceEntry r13 = r2.removeValueFromChain(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L82
            int r14 = r2.count     // Catch: java.lang.Throwable -> L82
            int r14 = r14 - r10
            r9.set(r11, r13)     // Catch: java.lang.Throwable -> L82
            r2.count = r14     // Catch: java.lang.Throwable -> L82
            if (r8 != r12) goto L7b
            r0 = r10
        L7b:
            r2.unlock()
            r2.runUnlockedCleanup()
            return r0
        L82:
            r0 = move-exception
            r12 = r0
            goto L8a
        L85:
            com.google.common.cache.ReferenceEntry r4 = r4.getNext()     // Catch: java.lang.Throwable -> L82
            goto L30
        L8a:
            r2.unlock()
            r2.runUnlockedCleanup()
            throw r12
        L91:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.remove(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj3.getClass();
        if (obj2 == null) {
            return false;
        }
        int iHash = hash(obj);
        Segment segmentSegmentFor = segmentFor(iHash);
        segmentSegmentFor.lock();
        try {
            long j = segmentSegmentFor.map.ticker.read();
            segmentSegmentFor.runLockedCleanup(j);
            AtomicReferenceArray<ReferenceEntry> atomicReferenceArray = segmentSegmentFor.table;
            int length = iHash & (atomicReferenceArray.length() - 1);
            ReferenceEntry referenceEntry = atomicReferenceArray.get(length);
            long j2 = j;
            ReferenceEntry next = referenceEntry;
            while (true) {
                if (next == null) {
                    break;
                }
                ReferenceEntry referenceEntry2 = referenceEntry;
                Object key = next.getKey();
                if (next.getHash() == iHash && key != null && segmentSegmentFor.map.keyEquivalence.equivalent(obj, key)) {
                    long j3 = j2;
                    ValueReference valueReference = next.getValueReference();
                    Object obj4 = valueReference.get();
                    if (obj4 == null) {
                        if (valueReference.isActive()) {
                            segmentSegmentFor.modCount++;
                            ReferenceEntry referenceEntryRemoveValueFromChain = segmentSegmentFor.removeValueFromChain(referenceEntry2, next, key, obj4, valueReference, RemovalCause.COLLECTED);
                            int i = segmentSegmentFor.count - 1;
                            atomicReferenceArray.set(length, referenceEntryRemoveValueFromChain);
                            segmentSegmentFor.count = i;
                        }
                    } else {
                        if (segmentSegmentFor.map.valueEquivalence.equivalent(obj2, obj4)) {
                            segmentSegmentFor.modCount++;
                            segmentSegmentFor.enqueueNotification(obj, obj4, valueReference.getWeight(), RemovalCause.REPLACED);
                            segmentSegmentFor.setValue(next, obj3, j3);
                            segmentSegmentFor.evictEntries(next);
                            return true;
                        }
                        segmentSegmentFor.recordLockedRead(next, j3);
                    }
                } else {
                    referenceEntry = referenceEntry2;
                    long j4 = j2;
                    next = next.getNext();
                    j2 = j4;
                }
            }
            return false;
        } finally {
            segmentSegmentFor.unlock();
            segmentSegmentFor.runUnlockedCleanup();
        }
    }

    public final Segment segmentFor(int i) {
        return this.segments[this.segmentMask & (i >>> this.segmentShift)];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long jMax = 0;
        for (int i = 0; i < this.segments.length; i++) {
            jMax += Math.max(0, r7[i].count);
        }
        return Ints.saturatedCast(jMax);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Values values = this.values;
        if (values != null) {
            return values;
        }
        Values values2 = new Values();
        this.values = values2;
        return values2;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WriteQueue extends AbstractQueue {
        public final /* synthetic */ int $r8$classId;
        public final AbstractReferenceEntry head;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.google.common.cache.LocalCache$WriteQueue$1, reason: invalid class name */
        public final class AnonymousClass1 extends AbstractReferenceEntry {
            public ReferenceEntry nextWrite;
            public ReferenceEntry previousWrite;

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public ReferenceEntry getNextInWriteQueue() {
                return this.nextWrite;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public ReferenceEntry getPreviousInWriteQueue() {
                return this.previousWrite;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public long getWriteTime() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public void setNextInWriteQueue(ReferenceEntry referenceEntry) {
                this.nextWrite = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public void setPreviousInWriteQueue(ReferenceEntry referenceEntry) {
                this.previousWrite = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public void setWriteTime(long j) {
            }
        }

        public WriteQueue(int i) {
            this.$r8$classId = i;
            switch (i) {
                case 1:
                    LocalCache$AccessQueue$1 localCache$AccessQueue$1 = new LocalCache$AccessQueue$1();
                    localCache$AccessQueue$1.nextAccess = localCache$AccessQueue$1;
                    localCache$AccessQueue$1.previousAccess = localCache$AccessQueue$1;
                    this.head = localCache$AccessQueue$1;
                    break;
                default:
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.nextWrite = anonymousClass1;
                    anonymousClass1.previousWrite = anonymousClass1;
                    this.head = anonymousClass1;
                    break;
            }
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            int i = this.$r8$classId;
            NullEntry nullEntry = NullEntry.INSTANCE;
            switch (i) {
                case 0:
                    ReferenceEntry nextInWriteQueue = ((AnonymousClass1) this.head).getNextInWriteQueue();
                    while (true) {
                        AnonymousClass1 anonymousClass1 = (AnonymousClass1) this.head;
                        if (nextInWriteQueue == anonymousClass1) {
                            anonymousClass1.setNextInWriteQueue(anonymousClass1);
                            ReferenceEntry referenceEntry = (AnonymousClass1) this.head;
                            referenceEntry.setPreviousInWriteQueue(referenceEntry);
                            break;
                        } else {
                            ReferenceEntry nextInWriteQueue2 = nextInWriteQueue.getNextInWriteQueue();
                            Logger logger = LocalCache.logger;
                            nextInWriteQueue.setNextInWriteQueue(nullEntry);
                            nextInWriteQueue.setPreviousInWriteQueue(nullEntry);
                            nextInWriteQueue = nextInWriteQueue2;
                        }
                    }
                default:
                    ReferenceEntry nextInAccessQueue = ((LocalCache$AccessQueue$1) this.head).getNextInAccessQueue();
                    while (true) {
                        LocalCache$AccessQueue$1 localCache$AccessQueue$1 = (LocalCache$AccessQueue$1) this.head;
                        if (nextInAccessQueue == localCache$AccessQueue$1) {
                            localCache$AccessQueue$1.setNextInAccessQueue(localCache$AccessQueue$1);
                            ReferenceEntry referenceEntry2 = (LocalCache$AccessQueue$1) this.head;
                            referenceEntry2.setPreviousInAccessQueue(referenceEntry2);
                            break;
                        } else {
                            ReferenceEntry nextInAccessQueue2 = nextInAccessQueue.getNextInAccessQueue();
                            Logger logger2 = LocalCache.logger;
                            nextInAccessQueue.setNextInAccessQueue(nullEntry);
                            nextInAccessQueue.setPreviousInAccessQueue(nullEntry);
                            nextInAccessQueue = nextInAccessQueue2;
                        }
                    }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            int i = this.$r8$classId;
            NullEntry nullEntry = NullEntry.INSTANCE;
            switch (i) {
                case 0:
                    if (((ReferenceEntry) obj).getNextInWriteQueue() != nullEntry) {
                        break;
                    }
                    break;
                default:
                    if (((ReferenceEntry) obj).getNextInAccessQueue() != nullEntry) {
                        break;
                    }
                    break;
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            switch (this.$r8$classId) {
                case 0:
                    if (((AnonymousClass1) this.head).getNextInWriteQueue() == ((AnonymousClass1) this.head)) {
                    }
                    break;
                default:
                    if (((LocalCache$AccessQueue$1) this.head).getNextInAccessQueue() == ((LocalCache$AccessQueue$1) this.head)) {
                    }
                    break;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            switch (this.$r8$classId) {
                case 0:
                    ReferenceEntry nextInWriteQueue = ((AnonymousClass1) this.head).getNextInWriteQueue();
                    if (nextInWriteQueue == ((AnonymousClass1) this.head)) {
                        nextInWriteQueue = null;
                    }
                    return new AnonymousClass2(this, nextInWriteQueue);
                default:
                    ReferenceEntry nextInAccessQueue = ((LocalCache$AccessQueue$1) this.head).getNextInAccessQueue();
                    if (nextInAccessQueue == ((LocalCache$AccessQueue$1) this.head)) {
                        nextInAccessQueue = null;
                    }
                    return new AnonymousClass2(this, nextInAccessQueue, (byte) 0);
            }
        }

        @Override // java.util.Queue
        public final boolean offer(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    ReferenceEntry referenceEntry = (ReferenceEntry) obj;
                    ReferenceEntry previousInWriteQueue = referenceEntry.getPreviousInWriteQueue();
                    ReferenceEntry nextInWriteQueue = referenceEntry.getNextInWriteQueue();
                    Logger logger = LocalCache.logger;
                    previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
                    nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
                    ReferenceEntry previousInWriteQueue2 = ((AnonymousClass1) this.head).getPreviousInWriteQueue();
                    previousInWriteQueue2.setNextInWriteQueue(referenceEntry);
                    referenceEntry.setPreviousInWriteQueue(previousInWriteQueue2);
                    AnonymousClass1 anonymousClass1 = (AnonymousClass1) this.head;
                    referenceEntry.setNextInWriteQueue(anonymousClass1);
                    anonymousClass1.setPreviousInWriteQueue(referenceEntry);
                    break;
                default:
                    ReferenceEntry referenceEntry2 = (ReferenceEntry) obj;
                    ReferenceEntry previousInAccessQueue = referenceEntry2.getPreviousInAccessQueue();
                    ReferenceEntry nextInAccessQueue = referenceEntry2.getNextInAccessQueue();
                    Logger logger2 = LocalCache.logger;
                    previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
                    nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
                    ReferenceEntry previousInAccessQueue2 = ((LocalCache$AccessQueue$1) this.head).getPreviousInAccessQueue();
                    previousInAccessQueue2.setNextInAccessQueue(referenceEntry2);
                    referenceEntry2.setPreviousInAccessQueue(previousInAccessQueue2);
                    LocalCache$AccessQueue$1 localCache$AccessQueue$1 = (LocalCache$AccessQueue$1) this.head;
                    referenceEntry2.setNextInAccessQueue(localCache$AccessQueue$1);
                    localCache$AccessQueue$1.setPreviousInAccessQueue(referenceEntry2);
                    break;
            }
            return true;
        }

        @Override // java.util.Queue
        public final Object peek() {
            switch (this.$r8$classId) {
                case 0:
                    ReferenceEntry nextInWriteQueue = ((AnonymousClass1) this.head).getNextInWriteQueue();
                    if (nextInWriteQueue == ((AnonymousClass1) this.head)) {
                        return null;
                    }
                    return nextInWriteQueue;
                default:
                    ReferenceEntry nextInAccessQueue = ((LocalCache$AccessQueue$1) this.head).getNextInAccessQueue();
                    if (nextInAccessQueue == ((LocalCache$AccessQueue$1) this.head)) {
                        return null;
                    }
                    return nextInAccessQueue;
            }
        }

        @Override // java.util.Queue
        public final Object poll() {
            switch (this.$r8$classId) {
                case 0:
                    ReferenceEntry nextInWriteQueue = ((AnonymousClass1) this.head).getNextInWriteQueue();
                    if (nextInWriteQueue == ((AnonymousClass1) this.head)) {
                        return null;
                    }
                    remove(nextInWriteQueue);
                    return nextInWriteQueue;
                default:
                    ReferenceEntry nextInAccessQueue = ((LocalCache$AccessQueue$1) this.head).getNextInAccessQueue();
                    if (nextInAccessQueue == ((LocalCache$AccessQueue$1) this.head)) {
                        return null;
                    }
                    remove(nextInAccessQueue);
                    return nextInAccessQueue;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean remove(Object obj) {
            int i = this.$r8$classId;
            NullEntry nullEntry = NullEntry.INSTANCE;
            switch (i) {
                case 0:
                    ReferenceEntry referenceEntry = (ReferenceEntry) obj;
                    ReferenceEntry previousInWriteQueue = referenceEntry.getPreviousInWriteQueue();
                    ReferenceEntry nextInWriteQueue = referenceEntry.getNextInWriteQueue();
                    Logger logger = LocalCache.logger;
                    previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
                    nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
                    referenceEntry.setNextInWriteQueue(nullEntry);
                    referenceEntry.setPreviousInWriteQueue(nullEntry);
                    if (nextInWriteQueue != nullEntry) {
                        break;
                    }
                    break;
                default:
                    ReferenceEntry referenceEntry2 = (ReferenceEntry) obj;
                    ReferenceEntry previousInAccessQueue = referenceEntry2.getPreviousInAccessQueue();
                    ReferenceEntry nextInAccessQueue = referenceEntry2.getNextInAccessQueue();
                    Logger logger2 = LocalCache.logger;
                    previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
                    nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
                    referenceEntry2.setNextInAccessQueue(nullEntry);
                    referenceEntry2.setPreviousInAccessQueue(nullEntry);
                    if (nextInAccessQueue != nullEntry) {
                        break;
                    }
                    break;
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            switch (this.$r8$classId) {
                case 0:
                    int i = 0;
                    for (ReferenceEntry nextInWriteQueue = ((AnonymousClass1) this.head).getNextInWriteQueue(); nextInWriteQueue != ((AnonymousClass1) this.head); nextInWriteQueue = nextInWriteQueue.getNextInWriteQueue()) {
                        i++;
                    }
                    return i;
                default:
                    int i2 = 0;
                    for (ReferenceEntry nextInAccessQueue = ((LocalCache$AccessQueue$1) this.head).getNextInAccessQueue(); nextInAccessQueue != ((LocalCache$AccessQueue$1) this.head); nextInAccessQueue = nextInAccessQueue.getNextInAccessQueue()) {
                        i2++;
                    }
                    return i2;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.google.common.cache.LocalCache$WriteQueue$2, reason: invalid class name */
        public final class AnonymousClass2 extends UnmodifiableIterator {
            public final /* synthetic */ int $r8$classId;
            public Object nextOrNull;
            public final /* synthetic */ Object this$0;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(WriteQueue writeQueue, ReferenceEntry referenceEntry) {
                this(referenceEntry);
                this.$r8$classId = 0;
                this.this$0 = writeQueue;
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.nextOrNull != null;
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x001c A[PHI: r2
  0x001c: PHI (r2v4 com.google.common.cache.ReferenceEntry) = (r2v3 com.google.common.cache.ReferenceEntry), (r2v7 com.google.common.cache.ReferenceEntry) binds: [B:11:0x002d, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // java.util.Iterator
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object next() {
                /*
                    r4 = this;
                    java.lang.Object r0 = r4.nextOrNull
                    r1 = 0
                    if (r0 == 0) goto L32
                    int r2 = r4.$r8$classId
                    switch(r2) {
                        case 0: goto L1e;
                        default: goto La;
                    }
                La:
                    r2 = r0
                    com.google.common.cache.ReferenceEntry r2 = (com.google.common.cache.ReferenceEntry) r2
                    com.google.common.cache.ReferenceEntry r2 = r2.getNextInAccessQueue()
                    java.lang.Object r3 = r4.this$0
                    com.google.common.cache.LocalCache$WriteQueue r3 = (com.google.common.cache.LocalCache.WriteQueue) r3
                    com.google.common.cache.LocalCache$AbstractReferenceEntry r3 = r3.head
                    com.google.common.cache.LocalCache$AccessQueue$1 r3 = (com.google.common.cache.LocalCache$AccessQueue$1) r3
                    if (r2 != r3) goto L1c
                    goto L2f
                L1c:
                    r1 = r2
                    goto L2f
                L1e:
                    r2 = r0
                    com.google.common.cache.ReferenceEntry r2 = (com.google.common.cache.ReferenceEntry) r2
                    com.google.common.cache.ReferenceEntry r2 = r2.getNextInWriteQueue()
                    java.lang.Object r3 = r4.this$0
                    com.google.common.cache.LocalCache$WriteQueue r3 = (com.google.common.cache.LocalCache.WriteQueue) r3
                    com.google.common.cache.LocalCache$AbstractReferenceEntry r3 = r3.head
                    com.google.common.cache.LocalCache$WriteQueue$1 r3 = (com.google.common.cache.LocalCache.WriteQueue.AnonymousClass1) r3
                    if (r2 != r3) goto L1c
                L2f:
                    r4.nextOrNull = r1
                    return r0
                L32:
                    kotlin.text.Regex$$ExternalSyntheticBUOutline0.m()
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.WriteQueue.AnonymousClass2.next():java.lang.Object");
            }

            public AnonymousClass2(ReferenceEntry referenceEntry) {
                this.nextOrNull = referenceEntry;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(WriteQueue writeQueue, ReferenceEntry referenceEntry, byte b) {
                this(referenceEntry);
                this.$r8$classId = 1;
                this.this$0 = writeQueue;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LoadingValueReference implements ValueReference {
        public final SettableFuture futureValue;
        public volatile ValueReference oldValue;
        public final Stopwatch stopwatch;

        public LoadingValueReference(ValueReference valueReference) {
            this.futureValue = new SettableFuture();
            Stopwatch stopwatch = new Stopwatch();
            stopwatch.ticker = Ticker.SYSTEM_TICKER;
            VarHandle.storeStoreFence();
            this.stopwatch = stopwatch;
            this.oldValue = valueReference;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final ValueReference copyFor(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public Object get() {
            return this.oldValue.get();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ReferenceEntry getEntry() {
            return null;
        }

        public ValueReference getOldValue() {
            return this.oldValue;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int getWeight() {
            return this.oldValue.getWeight();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean isActive() {
            return this.oldValue.isActive();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final boolean isLoading() {
            return true;
        }

        public final ListenableFuture loadFuture(Object obj, CacheLoader cacheLoader) {
            AbstractFuture.TrustedFuture immediateFailedFuture;
            try {
                this.stopwatch.start();
                if (this.oldValue.get() == null) {
                    DeviceSettingRepositoryImpl$connectionCache$1 deviceSettingRepositoryImpl$connectionCache$1 = (DeviceSettingRepositoryImpl$connectionCache$1) cacheLoader;
                    deviceSettingRepositoryImpl$connectionCache$1.getClass();
                    DeviceSettingRepositoryImpl deviceSettingRepositoryImpl = deviceSettingRepositoryImpl$connectionCache$1.this$0;
                    DeviceSettingServiceConnection deviceSettingServiceConnection = new DeviceSettingServiceConnection((CachedBluetoothDevice) obj, deviceSettingRepositoryImpl.context, deviceSettingRepositoryImpl.coroutineScope, deviceSettingRepositoryImpl.backgroundCoroutineContext);
                    return set(deviceSettingServiceConnection) ? this.futureValue : Futures.immediateFuture(deviceSettingServiceConnection);
                }
                cacheLoader.getClass();
                obj.getClass();
                DeviceSettingRepositoryImpl deviceSettingRepositoryImpl2 = ((DeviceSettingRepositoryImpl$connectionCache$1) cacheLoader).this$0;
                ImmediateFuture immediateFuture = Futures.immediateFuture(new DeviceSettingServiceConnection((CachedBluetoothDevice) obj, deviceSettingRepositoryImpl2.context, deviceSettingRepositoryImpl2.coroutineScope, deviceSettingRepositoryImpl2.backgroundCoroutineContext));
                LocalCache$LoadingValueReference$$ExternalSyntheticLambda0 localCache$LoadingValueReference$$ExternalSyntheticLambda0 = new LocalCache$LoadingValueReference$$ExternalSyntheticLambda0();
                localCache$LoadingValueReference$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                return Futures.transform(immediateFuture, localCache$LoadingValueReference$$ExternalSyntheticLambda0, MoreExecutors.directExecutor());
            } catch (Throwable th) {
                if (setException(th)) {
                    immediateFailedFuture = this.futureValue;
                } else {
                    immediateFailedFuture = new ImmediateFuture.ImmediateFailedFuture();
                    immediateFailedFuture.setException(th);
                }
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                return immediateFailedFuture;
            }
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final void notifyNewValue(Object obj) {
            if (obj != null) {
                set(obj);
            } else {
                this.oldValue = LocalCache.UNSET;
            }
        }

        public boolean set(Object obj) {
            return this.futureValue.set(obj);
        }

        public boolean setException(Throwable th) {
            return this.futureValue.setException(th);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public final Object waitForValue() {
            return Uninterruptibles.getUninterruptibly(this.futureValue);
        }

        public LoadingValueReference() {
            this(LocalCache.UNSET);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        r7 = r4.getValueReference();
        r6 = r7.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
    
        if (r6 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        r11 = com.google.common.cache.RemovalCause.EXPLICIT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
    
        r8 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (r7.isActive() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        r11 = com.google.common.cache.RemovalCause.COLLECTED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        r2.modCount++;
        r11 = r2.removeValueFromChain(r3, r4, r5, r6, r7, r8);
        r0 = r2.count - 1;
        r10.set(r9, r11);
        r2.count = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
    
        r2.unlock();
        r2.runUnlockedCleanup();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        return r6;
     */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object remove(java.lang.Object r11) {
        /*
            r10 = this;
            r0 = 0
            if (r11 != 0) goto L4
            return r0
        L4:
            int r1 = r10.hash(r11)
            com.google.common.cache.LocalCache$Segment r2 = r10.segmentFor(r1)
            r2.lock()
            com.google.common.cache.LocalCache r10 = r2.map     // Catch: java.lang.Throwable -> L51
            com.google.common.base.Ticker r10 = r10.ticker     // Catch: java.lang.Throwable -> L51
            long r3 = r10.read()     // Catch: java.lang.Throwable -> L51
            r2.runLockedCleanup(r3)     // Catch: java.lang.Throwable -> L51
            java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry> r10 = r2.table     // Catch: java.lang.Throwable -> L51
            int r3 = r10.length()     // Catch: java.lang.Throwable -> L51
            int r3 = r3 + (-1)
            r9 = r1 & r3
            java.lang.Object r3 = r10.get(r9)     // Catch: java.lang.Throwable -> L51
            com.google.common.cache.ReferenceEntry r3 = (com.google.common.cache.ReferenceEntry) r3     // Catch: java.lang.Throwable -> L51
            r4 = r3
        L2b:
            if (r4 == 0) goto L77
            java.lang.Object r5 = r4.getKey()     // Catch: java.lang.Throwable -> L51
            int r6 = r4.getHash()     // Catch: java.lang.Throwable -> L51
            if (r6 != r1) goto L7e
            if (r5 == 0) goto L7e
            com.google.common.cache.LocalCache r6 = r2.map     // Catch: java.lang.Throwable -> L51
            com.google.common.base.Equivalence r6 = r6.keyEquivalence     // Catch: java.lang.Throwable -> L51
            boolean r6 = r6.equivalent(r11, r5)     // Catch: java.lang.Throwable -> L51
            if (r6 == 0) goto L7e
            com.google.common.cache.LocalCache$ValueReference r7 = r4.getValueReference()     // Catch: java.lang.Throwable -> L51
            java.lang.Object r6 = r7.get()     // Catch: java.lang.Throwable -> L51
            if (r6 == 0) goto L54
            com.google.common.cache.RemovalCause r11 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L51
        L4f:
            r8 = r11
            goto L5d
        L51:
            r0 = move-exception
            r10 = r0
            goto L83
        L54:
            boolean r11 = r7.isActive()     // Catch: java.lang.Throwable -> L51
            if (r11 == 0) goto L77
            com.google.common.cache.RemovalCause r11 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L51
            goto L4f
        L5d:
            int r11 = r2.modCount     // Catch: java.lang.Throwable -> L51
            int r11 = r11 + 1
            r2.modCount = r11     // Catch: java.lang.Throwable -> L51
            com.google.common.cache.ReferenceEntry r11 = r2.removeValueFromChain(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L51
            int r0 = r2.count     // Catch: java.lang.Throwable -> L51
            int r0 = r0 + (-1)
            r10.set(r9, r11)     // Catch: java.lang.Throwable -> L51
            r2.count = r0     // Catch: java.lang.Throwable -> L51
            r2.unlock()
            r2.runUnlockedCleanup()
            return r6
        L77:
            r2.unlock()
            r2.runUnlockedCleanup()
            return r0
        L7e:
            com.google.common.cache.ReferenceEntry r4 = r4.getNext()     // Catch: java.lang.Throwable -> L51
            goto L2b
        L83:
            r2.unlock()
            r2.runUnlockedCleanup()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.remove(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0078, code lost:
    
        return null;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object replace(java.lang.Object r13, java.lang.Object r14) {
        /*
            r12 = this;
            r13.getClass()
            r14.getClass()
            int r0 = r12.hash(r13)
            com.google.common.cache.LocalCache$Segment r1 = r12.segmentFor(r0)
            r1.lock()
            com.google.common.cache.LocalCache r12 = r1.map     // Catch: java.lang.Throwable -> L6f
            com.google.common.base.Ticker r12 = r12.ticker     // Catch: java.lang.Throwable -> L6f
            long r2 = r12.read()     // Catch: java.lang.Throwable -> L6f
            r1.runLockedCleanup(r2)     // Catch: java.lang.Throwable -> L6f
            java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry> r12 = r1.table     // Catch: java.lang.Throwable -> L6f
            int r4 = r12.length()     // Catch: java.lang.Throwable -> L6f
            int r4 = r4 + (-1)
            r8 = r0 & r4
            java.lang.Object r4 = r12.get(r8)     // Catch: java.lang.Throwable -> L6f
            com.google.common.cache.ReferenceEntry r4 = (com.google.common.cache.ReferenceEntry) r4     // Catch: java.lang.Throwable -> L6f
            r5 = r2
            r3 = r4
        L2e:
            r9 = 0
            if (r3 == 0) goto L72
            r2 = r4
            java.lang.Object r4 = r3.getKey()     // Catch: java.lang.Throwable -> L6f
            int r7 = r3.getHash()     // Catch: java.lang.Throwable -> L6f
            if (r7 != r0) goto L95
            if (r4 == 0) goto L95
            com.google.common.cache.LocalCache r7 = r1.map     // Catch: java.lang.Throwable -> L6f
            com.google.common.base.Equivalence r7 = r7.keyEquivalence     // Catch: java.lang.Throwable -> L6f
            boolean r7 = r7.equivalent(r13, r4)     // Catch: java.lang.Throwable -> L6f
            if (r7 == 0) goto L95
            r10 = r5
            com.google.common.cache.LocalCache$ValueReference r6 = r3.getValueReference()     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r5 = r6.get()     // Catch: java.lang.Throwable -> L6f
            if (r5 != 0) goto L79
            boolean r13 = r6.isActive()     // Catch: java.lang.Throwable -> L6f
            if (r13 == 0) goto L72
            int r13 = r1.modCount     // Catch: java.lang.Throwable -> L6f
            int r13 = r13 + 1
            r1.modCount = r13     // Catch: java.lang.Throwable -> L6f
            com.google.common.cache.RemovalCause r7 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L6f
            com.google.common.cache.ReferenceEntry r13 = r1.removeValueFromChain(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L6f
            int r14 = r1.count     // Catch: java.lang.Throwable -> L6f
            int r14 = r14 + (-1)
            r12.set(r8, r13)     // Catch: java.lang.Throwable -> L6f
            r1.count = r14     // Catch: java.lang.Throwable -> L6f
            goto L72
        L6f:
            r0 = move-exception
            r12 = r0
            goto L9d
        L72:
            r1.unlock()
            r1.runUnlockedCleanup()
            return r9
        L79:
            int r12 = r1.modCount     // Catch: java.lang.Throwable -> L6f
            int r12 = r12 + 1
            r1.modCount = r12     // Catch: java.lang.Throwable -> L6f
            int r12 = r6.getWeight()     // Catch: java.lang.Throwable -> L6f
            com.google.common.cache.RemovalCause r0 = com.google.common.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> L6f
            r1.enqueueNotification(r13, r5, r12, r0)     // Catch: java.lang.Throwable -> L6f
            r1.setValue(r3, r14, r10)     // Catch: java.lang.Throwable -> L6f
            r1.evictEntries(r3)     // Catch: java.lang.Throwable -> L6f
            r1.unlock()
            r1.runUnlockedCleanup()
            return r5
        L95:
            r10 = r5
            com.google.common.cache.ReferenceEntry r3 = r3.getNext()     // Catch: java.lang.Throwable -> L6f
            r4 = r2
            r5 = r10
            goto L2e
        L9d:
            r1.unlock()
            r1.runUnlockedCleanup()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.replace(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
