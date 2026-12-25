package com.oplus.systemui.keyguard.presentation.controller;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SynergyUnLockUtils {
    public static final SynergyUnLockUtils INSTANCE = new SynergyUnLockUtils();
    private static final String SYNC_UNLOCK_STATUS = "SyncUnLockStatus";
    private static final String SYNERGY_PROVIDER_URL = "content://com.oplus.linker.synergy.provider.lock_screen";
    private static final String TAG = "SynergyUnLockUtils";
    private static final String UNLOCK_RESULT = "unlock_result";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.presentation.controller.SynergyUnLockUtils$notifyUnLockScreenStateToOp$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ boolean $isSuccess;

        @Override // java.lang.Runnable
        public final void run() {
            Object objM10817constructorimpl;
            boolean z = this.$isSuccess;
            Context context = this.$context;
            try {
                Bundle bundle = new Bundle();
                bundle.putBoolean(SynergyUnLockUtils.UNLOCK_RESULT, z);
                objM10817constructorimpl = Result.m10817constructorimpl(context.getContentResolver().call(Uri.parse("content://com.oplus.linker.synergy.provider.lock_screen"), SynergyUnLockUtils.SYNC_UNLOCK_STATUS, (String) null, bundle));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("notifyUnLockScreenStateToOp: call error: ", thM10818exceptionOrNullimpl.getMessage(), SynergyUnLockUtils.TAG);
            }
        }
    }

    public static final void notifyUnLockScreenStateToOp(Context context, boolean z) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$isSuccess = z;
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }
}
