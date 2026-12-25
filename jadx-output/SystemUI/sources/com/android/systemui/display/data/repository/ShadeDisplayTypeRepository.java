package com.android.systemui.display.data.repository;

import com.android.systemui.display.data.repository.DisplayTypeRepositoryImpl;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeDisplayTypeRepository implements DisplayTypeRepository {
    private final DisplayTypeRepositoryImpl displayTypeRepository;

    public ShadeDisplayTypeRepository(ShadeDisplaysRepository shadeDisplaysRepository, DisplayTypeRepositoryImpl.Factory factory) {
        this.displayTypeRepository = factory.create(shadeDisplaysRepository.getPendingDisplayId());
    }

    @Override // com.android.systemui.display.data.repository.DisplayTypeRepository
    public StateFlow getDisplayType() {
        return this.displayTypeRepository.getDisplayType();
    }
}
