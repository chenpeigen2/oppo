package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class JobCancellationException extends CancellationException implements CopyableThrowable {
    private final transient Job _job;

    public JobCancellationException(String str, Throwable th, Job job) {
        super(str);
        this._job = job;
        if (th != null) {
            initCause(th);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof JobCancellationException)) {
            return false;
        }
        JobCancellationException jobCancellationException = (JobCancellationException) obj;
        return Intrinsics.areEqual(jobCancellationException.getMessage(), getMessage()) && Intrinsics.areEqual(jobCancellationException.getJob$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(), getJob$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) && Intrinsics.areEqual(jobCancellationException.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final Job getJob$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        Job job = this._job;
        return job == null ? NonCancellable.INSTANCE : job;
    }

    public final int hashCode() {
        String message = getMessage();
        message.getClass();
        int iHashCode = message.hashCode() * 31;
        Job job$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = getJob$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
        int iHashCode2 = (iHashCode + (job$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host != null ? job$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + getJob$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
    }

    @Override // kotlinx.coroutines.CopyableThrowable
    public JobCancellationException createCopy() {
        return null;
    }
}
