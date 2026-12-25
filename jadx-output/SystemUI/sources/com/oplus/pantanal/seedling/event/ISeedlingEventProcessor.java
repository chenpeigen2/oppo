package com.oplus.pantanal.seedling.event;

import android.content.Context;
import com.oplus.pantanal.seedling.bean.SeedlingCardEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ISeedlingEventProcessor {
    void handleEvent(Context context, SeedlingCardEvent seedlingCardEvent);
}
