package com.oplus.systemui.notification.notificationcenter.antivoyeur;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SmartAntiVoyeurAppListManager {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final SmartAntiVoyeurAppListManager create(Context context, AntiVoyeurConfig antiVoyeurConfig) {
            return new SmartAntiVoyeurAppListManagerImpl(context, antiVoyeurConfig);
        }
    }

    void notifyPkgRemoved(String str, boolean z);
}
