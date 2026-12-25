package com.android.systemui.unfold;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FoldStateChange {
    public final int current;
    public final long dtMillis;
    public final int previous;

    public FoldStateChange(int i, int i2, long j) {
        this.previous = i;
        this.current = i2;
        this.dtMillis = j;
    }

    public final FoldStateChange copy(int i, int i2, long j) {
        return new FoldStateChange(i, i2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FoldStateChange)) {
            return false;
        }
        FoldStateChange foldStateChange = (FoldStateChange) obj;
        return this.previous == foldStateChange.previous && this.current == foldStateChange.current && this.dtMillis == foldStateChange.dtMillis;
    }

    public final int getCurrent() {
        return this.current;
    }

    public final long getDtMillis() {
        return this.dtMillis;
    }

    public final int getPrevious() {
        return this.previous;
    }

    public final int hashCode() {
        return Long.hashCode(this.dtMillis) + MonoSpline$$ExternalSyntheticOutline0.m(this.current, Integer.hashCode(this.previous) * 31, 31);
    }

    public String toString() {
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.dtMillis, ")", FloatList$$ExternalSyntheticOutline0.m("FoldStateChange(previous=", this.previous, this.current, ", current=", ", dtMillis="));
    }
}
