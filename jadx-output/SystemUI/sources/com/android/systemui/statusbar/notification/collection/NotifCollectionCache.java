package com.android.systemui.statusbar.notification.collection;

import android.util.IndentingPrintWriter;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.Dumpable;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotifCollectionCache implements Dumpable {
    public static final Companion Companion = new Companion();
    public static final String TAG = "NotifCollectionCache";
    private final ConcurrentHashMap<String, CacheEntry> cache;
    private final AtomicInteger hits;
    private final AtomicInteger misses;
    public final long purgeTimeoutMillis;
    public final int retainCount;
    private final SystemClock systemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CacheEntry {
        private final String key;
        public long lastValidPurge;
        public int lives;
        public final Object value;

        public CacheEntry(String str, Object obj) {
            this.key = str;
            this.value = obj;
            this.lives = NotifCollectionCache.this.retainCount + 1;
            this.lastValidPurge = -NotifCollectionCache.this.purgeTimeoutMillis;
        }

        public final String getKey() {
            return this.key;
        }

        @VisibleForTesting
        public final int getLives() {
            return this.lives;
        }

        public final Object getValue() {
            return this.value;
        }

        public final void resetLives() {
            NotifCollectionCache notifCollectionCache = NotifCollectionCache.this;
            if (notifCollectionCache.retainCount == 0) {
                return;
            }
            synchronized (this.key) {
                this.lives = notifCollectionCache.retainCount + 1;
                this.lastValidPurge = -notifCollectionCache.purgeTimeoutMillis;
            }
            NotifCollectionCache.this.getCache().put(this.key, this);
        }

        public final void setLives(int i) {
            this.lives = i;
        }

        public String toString() {
            return this.key + " = " + this.value;
        }

        public final boolean tryPurge() {
            NotifCollectionCache notifCollectionCache = NotifCollectionCache.this;
            if (notifCollectionCache.retainCount == 0) {
                return true;
            }
            ((SystemClockImpl) notifCollectionCache.systemClock).getClass();
            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
            String str = this.key;
            NotifCollectionCache notifCollectionCache2 = NotifCollectionCache.this;
            synchronized (str) {
                if (jElapsedRealtime - this.lastValidPurge < notifCollectionCache2.purgeTimeoutMillis) {
                    return false;
                }
                this.lastValidPurge = jElapsedRealtime;
                int i = this.lives - 1;
                this.lives = i;
                return i <= 0;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public NotifCollectionCache(int i, long j, SystemClock systemClock) {
        this.retainCount = i;
        this.purgeTimeoutMillis = j;
        this.systemClock = systemClock;
        this.cache = new ConcurrentHashMap<>();
        this.misses = new AtomicInteger(0);
        this.hits = new AtomicInteger(0);
        if (i >= 0) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m("retainCount cannot be negative");
        throw null;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("NotifCollectionCache(retainCount = " + this.retainCount + ", purgeTimeoutMillis = " + this.purgeTimeoutMillis + ")");
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            List list = this.cache.values().stream().map(NotifCollectionCache$dump$1$1.INSTANCE).sorted().toList();
            indentingPrintWriterAsIndenting.append("entries present in cache").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(list.size());
            indentingPrintWriterAsIndenting.increaseIndent();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                indentingPrintWriterAsIndenting.println(it.next());
            }
            indentingPrintWriterAsIndenting.decreaseIndent();
            int i = this.misses.get();
            int i2 = this.hits.get();
            indentingPrintWriterAsIndenting.println("cache hit ratio = " + ((i2 / (i2 + i)) * 100.0f) + "% (" + i2 + " hits, " + i + " misses)");
        } catch (Throwable th) {
            throw th;
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }

    @VisibleForTesting
    public final ConcurrentHashMap<String, CacheEntry> getCache() {
        return this.cache;
    }

    @VisibleForTesting
    public final AtomicInteger getHits() {
        return this.hits;
    }

    @VisibleForTesting
    public final AtomicInteger getMisses() {
        return this.misses;
    }

    public final Object getOrFetch(String str, Function1 function1) {
        CacheEntry cacheEntry = this.cache.get(str);
        if (cacheEntry != null) {
            this.hits.incrementAndGet();
            cacheEntry.resetLives();
            return cacheEntry.getValue();
        }
        this.misses.incrementAndGet();
        Object objInvoke = function1.invoke(str);
        this.cache.put(str, new CacheEntry(str, objInvoke));
        return objInvoke;
    }

    public final void purge(Collection<String> collection) {
        NotifCollectionCache$$ExternalSyntheticLambda0 notifCollectionCache$$ExternalSyntheticLambda0 = new NotifCollectionCache$$ExternalSyntheticLambda0();
        notifCollectionCache$$ExternalSyntheticLambda0.f$0 = collection;
        VarHandle.storeStoreFence();
        purgeUnless(notifCollectionCache$$ExternalSyntheticLambda0);
    }

    public final void purgeUnless(Function1 function1) {
        for (Map.Entry<String, CacheEntry> entry : this.cache.entrySet()) {
            String key = entry.getKey();
            CacheEntry value = entry.getValue();
            if (((Boolean) function1.invoke(key)).booleanValue()) {
                value.resetLives();
            } else if (value.tryPurge()) {
                this.cache.remove(key);
            }
        }
    }

    public /* synthetic */ NotifCollectionCache(SystemClock systemClock) {
        this(1, 1000L, systemClock);
    }
}
