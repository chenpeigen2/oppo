package com.android.wm.shell.bubbles.util;

import android.util.ArrayMap;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Consumer;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ReferenceCounter<T> {
    final Map<T, Integer> mReferences = new ArrayMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$hasReferences$0(Integer num) {
        return num.intValue() != 0;
    }

    public void clear() {
        this.mReferences.clear();
    }

    @SafeVarargs
    public final void decrement(T... tArr) {
        for (T t : tArr) {
            if (t != null) {
                if (!this.mReferences.containsKey(t)) {
                    Path$$ExternalSyntheticBUOutline0.m(OpaqueKey$$ExternalSyntheticOutline0.m(t, "Decrement non-existing item="));
                    return;
                } else {
                    if (this.mReferences.get(t).intValue() == 0) {
                        Path$$ExternalSyntheticBUOutline0.m(OpaqueKey$$ExternalSyntheticOutline0.m(t, "Decrement zero reference item="));
                        return;
                    }
                    this.mReferences.put(t, Integer.valueOf(r3.get(t).intValue() - 1));
                }
            }
        }
    }

    public void forEach(Consumer<T> consumer) {
        Iterator<T> it = this.mReferences.keySet().iterator();
        while (it.hasNext()) {
            consumer.accept(it.next());
        }
    }

    public boolean hasReferences() {
        return this.mReferences.values().stream().anyMatch(new ReferenceCounter$$ExternalSyntheticLambda0());
    }

    @SafeVarargs
    public final void increment(T... tArr) {
        for (T t : tArr) {
            if (t != null) {
                boolean zContainsKey = this.mReferences.containsKey(t);
                Map<T, Integer> map = this.mReferences;
                if (zContainsKey) {
                    map.put(t, Integer.valueOf(map.get(t).intValue() + 1));
                } else {
                    map.put(t, 1);
                }
            }
        }
    }

    public boolean isTracked(T t) {
        return this.mReferences.containsKey(t);
    }
}
