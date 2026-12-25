package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.qs.panels.domain.interactor.InFirstPageInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InFirstPageViewModel {
    private final InFirstPageInteractor inFirstPage$receiver;

    public InFirstPageViewModel(InFirstPageInteractor inFirstPageInteractor) {
        this.inFirstPage$receiver = inFirstPageInteractor;
    }

    public final boolean getInFirstPage() {
        return this.inFirstPage$receiver.getInFirstPage();
    }

    public final void setInFirstPage(boolean z) {
        this.inFirstPage$receiver.setInFirstPage(z);
    }
}
