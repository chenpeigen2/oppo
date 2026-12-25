package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.DemuxImpl;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyedEvents {
    private final DemuxImpl impl;

    public KeyedEvents(DemuxImpl demuxImpl) {
        this.impl = demuxImpl;
    }

    public final Events eventsForKey(Object obj) {
        return eventsForKey$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(obj, TaggingKt.toNameData(TaggingKt.nameTag("KeyedEvents.eventsForKey"), "KeyedEvents.eventsForKey"));
    }

    public final Events eventsForKey$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(Object obj, NameData nameData) {
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(this.impl.eventsForKey(obj))));
    }

    public final Events get(Object obj) {
        return eventsForKey(obj);
    }

    public final DemuxImpl getImpl$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.impl;
    }
}
