package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.PrefetchHandleProvider;
import androidx.compose.runtime.ShouldPauseCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PrefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda1 implements ShouldPauseCallback {
    public /* synthetic */ PrefetchHandleProvider.HandleAndRequestImpl f$0;
    public /* synthetic */ Averages f$1;

    @Override // androidx.compose.runtime.ShouldPauseCallback
    public final boolean shouldPause() {
        PrefetchHandleProvider.HandleAndRequestImpl handleAndRequestImpl = this.f$0;
        Averages averages = this.f$1;
        if (!handleAndRequestImpl.pauseRequested) {
            handleAndRequestImpl.updateElapsedAndAvailableTime();
            averages.resumeTimeNanos = Averages.calculateAverageTime(handleAndRequestImpl.elapsedTimeNanos, averages.resumeTimeNanos);
            handleAndRequestImpl.pauseRequested = !handleAndRequestImpl.shouldExecute(handleAndRequestImpl.availableTimeNanos, averages.getPauseTimeNanos() + averages.getResumeTimeNanos());
        }
        return handleAndRequestImpl.pauseRequested;
    }
}
