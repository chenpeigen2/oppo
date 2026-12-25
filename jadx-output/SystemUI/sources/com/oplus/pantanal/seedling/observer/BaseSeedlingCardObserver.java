package com.oplus.pantanal.seedling.observer;

import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class BaseSeedlingCardObserver implements ISeedlingCardObserver {
    private final List<ISeedlingCardObserver> mObserverList = new ArrayList();

    public final void addObserver(ISeedlingCardObserver iSeedlingCardObserver) {
        this.mObserverList.add(iSeedlingCardObserver);
    }

    public final List<ISeedlingCardObserver> getObserverList() {
        return this.mObserverList;
    }

    public final void removeObserver(ISeedlingCardObserver iSeedlingCardObserver) {
        this.mObserverList.remove(iSeedlingCardObserver);
    }
}
