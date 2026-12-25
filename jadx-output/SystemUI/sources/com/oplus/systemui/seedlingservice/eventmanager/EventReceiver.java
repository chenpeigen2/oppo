package com.oplus.systemui.seedlingservice.eventmanager;

import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EventReceiver {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "EventReceiver";

    public final void onLocaleChanged() {
        EventDispatch.INSTANCE.onLocaleChanged();
    }

    public final void onReceive(Bundle bundle) {
        Event bundle2 = EventParse.INSTANCE.parseBundle(bundle);
        if (bundle2 != null) {
            EventDispatch.INSTANCE.dispatch(bundle2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
