package com.android.systemui.scene.session.ui.composable;

import androidx.compose.runtime.DisposableEffectResult;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SessionKt$sessionCoroutineScope$lambda$9$lambda$8$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ CompletableJob $job$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        CompletableJob completableJob = this.$job$inlined;
        Job.Key key = Job.Key;
        completableJob.cancel(null);
    }
}
