package kotlinx.coroutines;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class JobImpl extends JobSupport implements CompletableJob {
    public final boolean handlesException;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JobImpl(Job job) {
        JobSupport job2;
        super(true);
        boolean z = true;
        initParentJob(job);
        ChildHandle parentHandle$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host = getParentHandle$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
        ChildHandleNode childHandleNode = parentHandle$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host instanceof ChildHandleNode ? (ChildHandleNode) parentHandle$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host : null;
        if (childHandleNode == null || (job2 = childHandleNode.getJob()) == null) {
            z = false;
            break;
        }
        while (!job2.getHandlesException$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()) {
            ChildHandle parentHandle$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 = job2.getParentHandle$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host();
            ChildHandleNode childHandleNode2 = parentHandle$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 instanceof ChildHandleNode ? (ChildHandleNode) parentHandle$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host2 : null;
            if (childHandleNode2 == null || (job2 = childHandleNode2.getJob()) == null) {
                z = false;
                break;
            }
        }
        this.handlesException = z;
    }

    @Override // kotlinx.coroutines.CompletableJob
    public boolean completeExceptionally(Throwable th) {
        return makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(new CompletedExceptionally(th, false));
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean getHandlesException$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        return this.handlesException;
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean getOnCancelComplete$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        return true;
    }
}
