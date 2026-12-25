package com.android.compose.lifecycle;

import androidx.compose.runtime.DisposableEffectResult;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LaunchedEffectWithLifecycleKt$launchEffect$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Job $job$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        Job job = this.$job$inlined;
        Job.Key key = Job.Key;
        job.cancel(null);
    }
}
