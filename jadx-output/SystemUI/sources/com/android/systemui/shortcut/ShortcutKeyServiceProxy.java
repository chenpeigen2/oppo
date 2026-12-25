package com.android.systemui.shortcut;

import android.os.Handler;
import android.os.Message;
import com.android.internal.policy.IShortcutService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ShortcutKeyServiceProxy extends IShortcutService.Stub {
    private static final int MSG_SHORTCUT_RECEIVED = 1;
    private Callbacks mCallbacks;
    private final Object mLock = new Object();
    private final Handler mHandler = new H();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callbacks {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class H extends Handler {
        public H() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            Callbacks callbacks = ShortcutKeyServiceProxy.this.mCallbacks;
            long jLongValue = ((Long) message.obj).longValue();
            ShortcutKeyDispatcher shortcutKeyDispatcher = (ShortcutKeyDispatcher) callbacks;
            int i = shortcutKeyDispatcher.mContext.getResources().getConfiguration().orientation;
            if ((jLongValue == 281474976710727L || jLongValue == 281474976710728L) && i == 2) {
                shortcutKeyDispatcher.mSplitScreenOptional.ifPresent(new ShortcutKeyDispatcher$$ExternalSyntheticLambda0());
            }
        }
    }

    public ShortcutKeyServiceProxy(Callbacks callbacks) {
        this.mCallbacks = callbacks;
    }

    public void notifyShortcutKeyPressed(long j) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(1, Long.valueOf(j)).sendToTarget();
        }
    }
}
