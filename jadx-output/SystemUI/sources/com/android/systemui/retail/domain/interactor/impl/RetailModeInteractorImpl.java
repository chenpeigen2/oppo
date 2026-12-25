package com.android.systemui.retail.domain.interactor.impl;

import com.android.systemui.retail.data.repository.RetailModeRepository;
import com.android.systemui.retail.domain.interactor.RetailModeInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RetailModeInteractorImpl implements RetailModeInteractor {
    private final RetailModeRepository repository;

    public RetailModeInteractorImpl(RetailModeRepository retailModeRepository) {
        this.repository = retailModeRepository;
    }

    public final boolean isInRetailMode() {
        return this.repository.getInRetailMode();
    }
}
