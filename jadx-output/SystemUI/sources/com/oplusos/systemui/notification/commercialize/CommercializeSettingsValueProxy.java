package com.oplusos.systemui.notification.commercialize;

import android.content.Context;
import android.net.Uri;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class CommercializeSettingsValueProxy extends AbsSettingsValueProxy {
    public static final Companion Companion = new Companion();
    public static final String KEY_UNIMPORTANT_EXEMPTION = "unimportant_exemption";
    public static final String KEY_UNIMPORTANT_NOTIFICAITON = "unimportant_notification";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public final String getBlackListString(Context context) {
            return MultiUserContentHelper.Companion.getGlobalStringValue(context, CommercializeSettingsValueProxy.KEY_UNIMPORTANT_NOTIFICAITON);
        }

        public final String getUnimportantExemptionString(Context context) {
            if (context != null) {
                return MultiUserContentHelper.Companion.getGlobalStringValue(context, CommercializeSettingsValueProxy.KEY_UNIMPORTANT_EXEMPTION);
            }
            return null;
        }

        public final void putUnimportantExemptionString(Context context, String str) {
            MultiUserContentHelper.Companion.setGlobalStringValue(context, CommercializeSettingsValueProxy.KEY_UNIMPORTANT_EXEMPTION, str);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class NotificationBlackListAppObserver extends AbstractObserver {
        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public String getKey() {
            return CommercializeSettingsValueProxy.KEY_UNIMPORTANT_NOTIFICAITON;
        }

        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public Function<String, Uri> getUri() {
            return AbstractObserver.Companion.toGlobalUri();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class UnimportantExemptionObserver extends AbstractObserver {
        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public String getKey() {
            return CommercializeSettingsValueProxy.KEY_UNIMPORTANT_EXEMPTION;
        }

        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public Function<String, Uri> getUri() {
            return AbstractObserver.Companion.toGlobalUri();
        }
    }
}
