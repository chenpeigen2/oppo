package com.oplus.systemui.keyguard.view;

import android.net.Uri;
import android.os.Bundle;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PcPresentation$notifyLockScreenType$1 implements Runnable {
    public /* synthetic */ Bundle $bundle;
    public /* synthetic */ PcPresentation this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Object objM10817constructorimpl;
        PcPresentation pcPresentation = this.this$0;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(pcPresentation.presentContext.getContentResolver().call(Uri.parse(PcPresentation.LOCK_SCREEN_URL), PcPresentation.LOCK_SCREEN_METHOD, (String) null, this.$bundle));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("notifyLockScreenState: call error: ", thM10818exceptionOrNullimpl.getMessage(), PcPresentation.TAG);
        }
    }
}
