package com.oplus.keyguard.security;

import android.content.Context;
import com.android.internal.widget.LockPatternUtils;
import com.oplus.keyguard.security.OplusLockPatternChecker;
import com.oplusos.keyguard.statistic.UnlockTimeStat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusLockPatternChecker$oplusCheckCredential$task$1$doInBackground$callback$1 implements LockPatternUtils.CheckCredentialProgressCallback {
    public /* synthetic */ OplusLockPatternChecker.OplusOnCheckCallback $checkCallback;
    public /* synthetic */ Context $context;

    public final void onEarlyMatched() {
        if (UnlockTimeStat.Companion.getInstance(this.$context) != null) {
            UnlockTimeStat.recordAuthenticatedTime(0);
        }
        this.$checkCallback.onEarlyMatched();
    }
}
