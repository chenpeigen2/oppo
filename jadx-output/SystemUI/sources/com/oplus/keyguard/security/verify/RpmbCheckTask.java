package com.oplus.keyguard.security.verify;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockscreenCredential;
import com.android.internal.widget.VerifyCredentialResponse;
import com.oplus.keyguard.security.OplusLockPatternChecker$rpmbCallback$1;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RpmbCheckTask implements Runnable {
    public final OplusLockPatternChecker$rpmbCallback$1 mCallback;
    public final LockscreenCredential mLockscreenCredential;
    public final int mRequestedQuality;
    public VerifyCredentialResponse mResponse;
    public final int mUserId;
    public final String mVerifyEntry;

    public RpmbCheckTask(String str, int i, LockscreenCredential lockscreenCredential, int i2, VerifyCredentialResponse verifyCredentialResponse, OplusLockPatternChecker$rpmbCallback$1 oplusLockPatternChecker$rpmbCallback$1) {
        this.mVerifyEntry = str;
        this.mRequestedQuality = i;
        this.mLockscreenCredential = lockscreenCredential;
        this.mUserId = i2;
        this.mResponse = verifyCredentialResponse;
        this.mCallback = oplusLockPatternChecker$rpmbCallback$1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        KgdLogUtil.i("RpmbCheckTask", "checkRpmbWhenInput(), ".concat(toString()));
        byte[] gatekeeperHAT = this.mResponse.getGatekeeperHAT();
        if (this.mCallback == null) {
            this.mResponse = null;
        }
        RpmbCheckTask$$ExternalSyntheticLambda0 rpmbCheckTask$$ExternalSyntheticLambda0 = new RpmbCheckTask$$ExternalSyntheticLambda0();
        rpmbCheckTask$$ExternalSyntheticLambda0.f$0 = this;
        rpmbCheckTask$$ExternalSyntheticLambda0.f$1 = gatekeeperHAT;
        VarHandle.storeStoreFence();
        RpmbChecker.checkPassword(gatekeeperHAT, false, rpmbCheckTask$$ExternalSyntheticLambda0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RpmbCheckTask{entry=");
        sb.append(this.mVerifyEntry.hashCode());
        sb.append(", uIndex=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.mUserId, "}", sb);
    }
}
