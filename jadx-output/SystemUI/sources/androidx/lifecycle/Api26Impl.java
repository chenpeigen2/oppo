package androidx.lifecycle;

import java.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Api26Impl {
    public static final Api26Impl INSTANCE = new Api26Impl();

    public final long toMillis(Duration duration) {
        return duration.toMillis();
    }
}
