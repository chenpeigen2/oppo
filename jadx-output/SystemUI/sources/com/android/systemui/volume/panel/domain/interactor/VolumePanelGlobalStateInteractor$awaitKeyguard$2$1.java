package com.android.systemui.volume.panel.domain.interactor;

import com.android.systemui.plugins.ActivityStarter;
import kotlin.Result;
import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.NotCompleted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumePanelGlobalStateInteractor$awaitKeyguard$2$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ CancellableContinuationImpl $continuation;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
        if (!(cancellableContinuationImpl.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() instanceof NotCompleted)) {
            return false;
        }
        cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
        return false;
    }
}
