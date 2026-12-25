package com.android.systemui.display.data.repository;

import android.view.Display;
import com.android.app.displaylib.DisplaysWithDecorationsRepository;
import com.android.systemui.display.flags.WmCallbackForSysDecorFlag;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DisplayRepositoryImpl implements com.android.app.displaylib.DisplayRepository, DisplaysWithDecorationsRepository, DisplayRepository {
    public final /* synthetic */ DisplaysWithDecorationsRepository $$delegate_1;
    private final com.android.app.displaylib.DisplayRepository displayRepositoryFromLib;
    private final DisplaysWithDecorationsRepository displaysWithDecorationsRepositoryImpl;
    private final DisplaysWithDecorationsRepository displaysWithDecorationsRepositoryImplFromLib;

    public DisplayRepositoryImpl(com.android.app.displaylib.DisplayRepository displayRepository, DisplaysWithDecorationsRepository displaysWithDecorationsRepository, DisplaysWithDecorationsRepository displaysWithDecorationsRepository2) {
        this.$$delegate_1 = WmCallbackForSysDecorFlag.isEnabled() ? displaysWithDecorationsRepository2 : displaysWithDecorationsRepository;
        this.displayRepositoryFromLib = displayRepository;
        this.displaysWithDecorationsRepositoryImpl = displaysWithDecorationsRepository;
        this.displaysWithDecorationsRepositoryImplFromLib = displaysWithDecorationsRepository2;
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final boolean containsDisplay(int i) {
        return this.displayRepositoryFromLib.containsDisplay(i);
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public Display getCachedDisplay(int i) {
        return this.displayRepositoryFromLib.getCachedDisplay(i);
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public StateFlow getDefaultDisplayOff() {
        return this.displayRepositoryFromLib.getDefaultDisplayOff();
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public StateFlow getDefaultDisplayType() {
        return this.displayRepositoryFromLib.getDefaultDisplayType();
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public Display getDisplay(int i) {
        return this.displayRepositoryFromLib.getDisplay(i);
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public Flow getDisplayAdditionEvent() {
        return this.displayRepositoryFromLib.getDisplayAdditionEvent();
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public Flow getDisplayChangeEvent() {
        return this.displayRepositoryFromLib.getDisplayChangeEvent();
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public StateFlow getDisplayIds() {
        return this.displayRepositoryFromLib.getDisplayIds();
    }

    @Override // com.android.app.displaylib.DisplaysWithDecorationsRepository
    public StateFlow getDisplayIdsWithSystemDecorations() {
        return this.$$delegate_1.getDisplayIdsWithSystemDecorations();
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public Flow getDisplayRemovalEvent() {
        return this.displayRepositoryFromLib.getDisplayRemovalEvent();
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public StateFlow getDisplays() {
        return this.displayRepositoryFromLib.getDisplays();
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public Flow getPendingDisplay() {
        return this.displayRepositoryFromLib.getPendingDisplay();
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public StateFlow isMirroringEnabled() {
        return this.displayRepositoryFromLib.isMirroringEnabled();
    }
}
