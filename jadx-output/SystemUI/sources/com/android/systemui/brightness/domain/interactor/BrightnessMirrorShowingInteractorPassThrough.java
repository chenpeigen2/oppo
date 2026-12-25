package com.android.systemui.brightness.domain.interactor;

import com.android.systemui.brightness.data.repository.BrightnessMirrorShowingRepository;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BrightnessMirrorShowingInteractorPassThrough implements BrightnessMirrorShowingInteractor {
    private final BrightnessMirrorShowingRepository brightnessMirrorShowingRepository;
    private final StateFlow isShowing;

    public BrightnessMirrorShowingInteractorPassThrough(BrightnessMirrorShowingRepository brightnessMirrorShowingRepository) {
        this.brightnessMirrorShowingRepository = brightnessMirrorShowingRepository;
        this.isShowing = brightnessMirrorShowingRepository.isShowing();
    }

    @Override // com.android.systemui.brightness.domain.interactor.BrightnessMirrorShowingInteractor
    public StateFlow isShowing() {
        return this.isShowing;
    }

    @Override // com.android.systemui.brightness.domain.interactor.BrightnessMirrorShowingInteractor
    public void setMirrorShowing(boolean z) {
        this.brightnessMirrorShowingRepository.setMirrorShowing(z);
    }
}
