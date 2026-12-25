package com.android.systemui.communal.domain.interactor;

import android.app.ActivityManager;
import com.android.systemui.shared.system.TaskStackChangeListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WidgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1 implements TaskStackChangeListener {
    public /* synthetic */ CancellableContinuationImpl $cont;

    @Override // com.android.systemui.shared.system.TaskStackChangeListener
    public final void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        CancellableContinuationImpl cancellableContinuationImpl = this.$cont;
        if (cancellableContinuationImpl.isCompleted()) {
            return;
        }
        cancellableContinuationImpl.resume(Unit.INSTANCE, (Function1) null);
    }
}
