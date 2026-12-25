package io.grpc;

import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class CallOptions {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Key {
        public final String debugString;

        public Key(String str) {
            this.debugString = str;
        }

        public Object getDefault() {
            return null;
        }

        public final String toString() {
            return this.debugString;
        }
    }

    public abstract Executor getExecutor();
}
