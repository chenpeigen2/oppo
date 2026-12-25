package com.android.systemui.statusbar.phone.domain.interactor;

import com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractor;
import dagger.Lazy;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ShadeDarkIconInteractorImpl implements ShadeDarkIconInteractor {
    private final Flow isShadeAreaDark;

    public ShadeDarkIconInteractorImpl(DarkIconInteractor darkIconInteractor, Lazy lazy) {
        this.isShadeAreaDark = FlowKt.transformLatest(((ShadeDisplaysInteractor) lazy.get()).getDisplayId(), new ShadeDarkIconInteractorImpl$special$$inlined$flatMapLatest$1(null, darkIconInteractor));
    }

    @Override // com.android.systemui.statusbar.phone.domain.interactor.ShadeDarkIconInteractor
    public Flow isShadeAreaDark() {
        return this.isShadeAreaDark;
    }
}
