package com.android.systemui.display.data.repository;

import android.view.Display;
import com.android.app.displaylib.DisplaysWithDecorationsRepository;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DisplayRepository extends com.android.app.displaylib.DisplayRepository, DisplaysWithDecorationsRepository {
    @Override // com.android.app.displaylib.DisplayRepository
    /* bridge */ /* synthetic */ default Display getCachedDisplay(int i) {
        return super.getCachedDisplay(i);
    }

    @Override // com.android.app.displaylib.DisplayRepository
    /* synthetic */ StateFlow getDefaultDisplayOff();

    @Override // com.android.app.displaylib.DisplayRepository
    /* synthetic */ StateFlow getDefaultDisplayType();

    @Override // com.android.app.displaylib.DisplayRepository
    /* synthetic */ Display getDisplay(int i);

    @Override // com.android.app.displaylib.DisplayRepository
    /* synthetic */ Flow getDisplayAdditionEvent();

    @Override // com.android.app.displaylib.DisplayRepository
    /* synthetic */ Flow getDisplayChangeEvent();

    @Override // com.android.app.displaylib.DisplayRepository
    /* synthetic */ StateFlow getDisplayIds();

    @Override // com.android.app.displaylib.DisplaysWithDecorationsRepository
    /* synthetic */ StateFlow getDisplayIdsWithSystemDecorations();

    @Override // com.android.app.displaylib.DisplayRepository
    /* synthetic */ Flow getDisplayRemovalEvent();

    @Override // com.android.app.displaylib.DisplayRepository
    /* synthetic */ StateFlow getDisplays();

    @Override // com.android.app.displaylib.DisplayRepository
    /* synthetic */ Flow getPendingDisplay();

    @Override // com.android.app.displaylib.DisplayRepository
    /* synthetic */ StateFlow isMirroringEnabled();
}
