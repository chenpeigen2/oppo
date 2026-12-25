package com.oplus.keyguard;

import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.view.PcPresentation;
import com.oplusos.keyguard.utils.KgdLogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusLockIconViewControllerExImpl$notifyLockScreenStateToOp$1 implements Runnable {
    public /* synthetic */ int $type;
    public /* synthetic */ OplusLockIconViewControllerExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Object objM10817constructorimpl;
        OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl = this.this$0;
        int i = this.$type;
        try {
            int i2 = Settings.Secure.getInt(oplusLockIconViewControllerExImpl.context.getContentResolver(), "cast_lockscreen_version", 0);
            KgdLogUtil.i("OplusLockIconViewController", "notifyLockScreenStateToOp: lockScreenVersion: " + i2);
            if (i2 == 256 || i2 == 257) {
                Bundle bundle = new Bundle();
                bundle.putInt("lock_screen_type", i);
                oplusLockIconViewControllerExImpl.context.getContentResolver().call(Uri.parse(PcPresentation.LOCK_SCREEN_URL), "SyncPullLockStatus", (String) null, bundle);
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("notifyLockScreenStateToOp: call error: ", thM10818exceptionOrNullimpl.getMessage(), "OplusLockIconViewController");
        }
    }
}
