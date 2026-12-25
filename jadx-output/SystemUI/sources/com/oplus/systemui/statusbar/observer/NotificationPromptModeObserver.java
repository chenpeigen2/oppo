package com.oplus.systemui.statusbar.observer;

import android.net.Uri;
import android.os.Handler;
import com.oplus.systemui.statusbar.proxy.StatusBarSettingsValueProxy;
import com.oplusos.systemui.common.observer.AbstractObserver;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotificationPromptModeObserver extends AbstractObserver {
    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Handler getHandler() {
        return new Handler();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return StatusBarSettingsValueProxy.KEY_NOTIFICATION_PROMPT_MODE;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSecureUri();
    }
}
