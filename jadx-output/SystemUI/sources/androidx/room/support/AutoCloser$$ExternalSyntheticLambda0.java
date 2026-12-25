package androidx.room.support;

import android.os.SystemClock;
import androidx.room.support.AutoCloser;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AutoCloser$$ExternalSyntheticLambda0 implements AutoCloser.Watch {
    @Override // androidx.room.support.AutoCloser.Watch
    public final long getMillis() {
        return SystemClock.uptimeMillis();
    }
}
