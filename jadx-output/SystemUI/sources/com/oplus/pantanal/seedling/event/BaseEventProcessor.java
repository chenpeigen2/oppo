package com.oplus.pantanal.seedling.event;

import android.content.Context;
import com.oplus.pantanal.seedling.bean.SeedlingCardEvent;
import com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class BaseEventProcessor implements ISeedlingEventProcessor {
    private final List<ISeedlingCardLifecycle> mLifecycleList = new ArrayList();

    public final List<ISeedlingCardLifecycle> getMLifecycleList() {
        return this.mLifecycleList;
    }

    @Override // com.oplus.pantanal.seedling.event.ISeedlingEventProcessor
    public abstract /* synthetic */ void handleEvent(Context context, SeedlingCardEvent seedlingCardEvent);

    public final void register(ISeedlingCardLifecycle iSeedlingCardLifecycle) {
        this.mLifecycleList.add(iSeedlingCardLifecycle);
    }

    public final void unregister(ISeedlingCardLifecycle iSeedlingCardLifecycle) {
        this.mLifecycleList.remove(iSeedlingCardLifecycle);
    }
}
