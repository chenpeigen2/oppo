package com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop;

import android.content.Context;
import android.net.Uri;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotificationTopSettingsValueProxy extends AbsSettingsValueProxy {
    public static final Companion Companion = new Companion();
    public static final String KEY_TOP_NOTIFICATION = "top_notification";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String getNotificationTopString(Context context, int i) {
            return AbsSettingsValueProxy.Companion.getSecureStringValue(context, NotificationTopSettingsValueProxy.KEY_TOP_NOTIFICATION, i);
        }

        public final void putNotificationTopString(Context context, String str, int i) {
            AbsSettingsValueProxy.Companion.setSecureStringValue(context, NotificationTopSettingsValueProxy.KEY_TOP_NOTIFICATION, str, i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class NotificationTopListObserver extends AbstractObserver {
        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public String getKey() {
            return NotificationTopSettingsValueProxy.KEY_TOP_NOTIFICATION;
        }

        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public Function<String, Uri> getUri() {
            return AbstractObserver.Companion.toSecureUri();
        }
    }
}
