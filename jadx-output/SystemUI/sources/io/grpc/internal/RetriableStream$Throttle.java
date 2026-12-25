package io.grpc.internal;

import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RetriableStream$Throttle {
    public int maxTokens;
    public int tokenRatio;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RetriableStream$Throttle)) {
            return false;
        }
        RetriableStream$Throttle retriableStream$Throttle = (RetriableStream$Throttle) obj;
        return this.maxTokens == retriableStream$Throttle.maxTokens && this.tokenRatio == retriableStream$Throttle.tokenRatio;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.maxTokens), Integer.valueOf(this.tokenRatio)});
    }
}
