package com.android.systemui.kairos.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BuildScopeImpl$newChildBuildScope$$inlined$OneShot$1 implements Function2 {
    public /* synthetic */ CoroutineScope $newCoroutineScope$inlined;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        JobImpl jobImpl = (JobImpl) ((CompletableJob) JobKt.getJob(this.$newCoroutineScope$inlined.getCoroutineContext()));
        jobImpl.getClass();
        Unit unit = Unit.INSTANCE;
        jobImpl.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(unit);
        return unit;
    }
}
