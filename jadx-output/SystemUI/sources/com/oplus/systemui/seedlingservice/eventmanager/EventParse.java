package com.oplus.systemui.seedlingservice.eventmanager;

import android.os.Bundle;
import com.oplus.systemui.seedlingservice.utils.LogUtil;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EventParse {
    public static final EventParse INSTANCE = new EventParse();
    public static final String SEEDLING_EVENT = "seedling_event";
    private static final String TAG = "EventParse";

    private EventParse() {
    }

    public final Event parseBundle(Bundle bundle) {
        String string = bundle.getString("seedling_event");
        if (string != null && !StringsKt__StringsKt.isBlank(string)) {
            return new Event(string, bundle);
        }
        LogUtil.w(TAG, "event code is null or blank");
        return null;
    }
}
