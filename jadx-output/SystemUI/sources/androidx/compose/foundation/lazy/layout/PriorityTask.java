package androidx.compose.foundation.lazy.layout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PriorityTask {
    public static final Companion Companion = new Companion();
    public final int priority;
    private final PrefetchRequest request;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getHigh() {
            return 1;
        }

        public final int getLow() {
            return 0;
        }
    }

    public PriorityTask(int i, PrefetchRequest prefetchRequest) {
        this.priority = i;
        this.request = prefetchRequest;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final PrefetchRequest getRequest() {
        return this.request;
    }
}
