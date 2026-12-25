package com.android.systemui.util.wrapper;

import android.os.AsyncTask;
import com.android.internal.widget.LockPatternChecker;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LockPatternCheckerWrapper {
    public final AsyncTask<?, ?, ?> checkCredential(LockPatternUtils lockPatternUtils, LockscreenCredential lockscreenCredential, int i, LockPatternChecker.OnCheckCallback onCheckCallback) {
        return LockPatternChecker.checkCredential(lockPatternUtils, lockscreenCredential, i, onCheckCallback);
    }

    public final AsyncTask<?, ?, ?> verifyCredential(LockPatternUtils lockPatternUtils, LockscreenCredential lockscreenCredential, int i, int i2, LockPatternChecker.OnVerifyCallback onVerifyCallback) {
        return LockPatternChecker.verifyCredential(lockPatternUtils, lockscreenCredential, i, i2, onVerifyCallback);
    }

    public final AsyncTask<?, ?, ?> verifyTiedProfileChallenge(LockPatternUtils lockPatternUtils, LockscreenCredential lockscreenCredential, int i, int i2, LockPatternChecker.OnVerifyCallback onVerifyCallback) {
        return LockPatternChecker.verifyTiedProfileChallenge(lockPatternUtils, lockscreenCredential, i, i2, onVerifyCallback);
    }
}
