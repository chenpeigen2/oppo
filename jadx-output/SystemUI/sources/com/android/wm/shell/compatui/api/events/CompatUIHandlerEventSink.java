package com.android.wm.shell.compatui.api.events;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import com.android.wm.shell.compatui.api.CompatUIInfo;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes7.dex */
public final class CompatUIHandlerEventSink {
    private final Optional<CompatUIHandler> compatUIHandler;
    private final ShellExecutor mainExecutor;

    public CompatUIHandlerEventSink(Optional<CompatUIHandler> optional, @ShellMainThread ShellExecutor shellExecutor) {
        this.compatUIHandler = optional;
        this.mainExecutor = shellExecutor;
    }

    public final void sendEventToCompatUIHandler(final CompatUIInfo compatUIInfo) {
        if (this.compatUIHandler.isPresent()) {
            this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.compatui.api.events.CompatUIHandlerEventSink.sendEventToCompatUIHandler.1
                @Override // java.lang.Runnable
                public final void run() {
                    ((CompatUIHandler) CompatUIHandlerEventSink.this.compatUIHandler.get()).onCompatInfoChanged(compatUIInfo);
                }
            });
        }
    }
}
