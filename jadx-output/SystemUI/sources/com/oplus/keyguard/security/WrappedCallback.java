package com.oplus.keyguard.security;

import android.os.Handler;
import com.android.internal.widget.ICheckCredentialProgressCallback;
import com.android.internal.widget.LockPatternUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class WrappedCallback extends ICheckCredentialProgressCallback.Stub {
    public static final Companion Companion = new Companion();
    private static final String TAG = "WrappedCallback";
    private Handler handler;
    private LockPatternUtils.CheckCredentialProgressCallback mCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.WrappedCallback$onCredentialVerified$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ WrappedCallback this$0;

        @Override // java.lang.Runnable
        public final void run() {
            LockPatternUtils.CheckCredentialProgressCallback checkCredentialProgressCallback = this.this$0.mCallback;
            if (checkCredentialProgressCallback != null) {
                checkCredentialProgressCallback.onEarlyMatched();
            }
            this.this$0.mCallback = null;
        }
    }

    public WrappedCallback(Handler handler, LockPatternUtils.CheckCredentialProgressCallback checkCredentialProgressCallback) {
        this.handler = handler;
        this.mCallback = checkCredentialProgressCallback;
    }

    public void onCredentialVerified() {
        Handler handler = this.handler;
        if (handler == null) {
            KgdLogUtil.e(TAG, "Handler is null during callback");
            return;
        }
        handler.getClass();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
        this.handler = null;
    }
}
