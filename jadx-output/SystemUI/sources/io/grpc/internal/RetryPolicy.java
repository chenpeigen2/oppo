package io.grpc.internal;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableSet;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RetryPolicy {
    public double backoffMultiplier;
    public long initialBackoffNanos;
    public int maxAttempts;
    public long maxBackoffNanos;
    public Long perAttemptRecvTimeoutNanos;
    public ImmutableSet retryableStatusCodes;

    public final boolean equals(Object obj) {
        if (!(obj instanceof RetryPolicy)) {
            return false;
        }
        RetryPolicy retryPolicy = (RetryPolicy) obj;
        return this.maxAttempts == retryPolicy.maxAttempts && this.initialBackoffNanos == retryPolicy.initialBackoffNanos && this.maxBackoffNanos == retryPolicy.maxBackoffNanos && Double.compare(this.backoffMultiplier, retryPolicy.backoffMultiplier) == 0 && Objects.equal(this.perAttemptRecvTimeoutNanos, retryPolicy.perAttemptRecvTimeoutNanos) && Objects.equal(this.retryableStatusCodes, retryPolicy.retryableStatusCodes);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.maxAttempts), Long.valueOf(this.initialBackoffNanos), Long.valueOf(this.maxBackoffNanos), Double.valueOf(this.backoffMultiplier), this.perAttemptRecvTimeoutNanos, this.retryableStatusCodes});
    }

    public final String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add(this.maxAttempts, "maxAttempts");
        stringHelper.add(this.initialBackoffNanos, "initialBackoffNanos");
        stringHelper.add(this.maxBackoffNanos, "maxBackoffNanos");
        stringHelper.addUnconditionalHolder(String.valueOf(this.backoffMultiplier), "backoffMultiplier");
        stringHelper.add(this.perAttemptRecvTimeoutNanos, "perAttemptRecvTimeoutNanos");
        stringHelper.add(this.retryableStatusCodes, "retryableStatusCodes");
        return stringHelper.toString();
    }
}
