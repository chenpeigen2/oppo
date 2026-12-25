package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.repository.InFirstPageRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InFirstPageInteractor {
    private final InFirstPageRepository inFirstPage$receiver;

    public InFirstPageInteractor(InFirstPageRepository inFirstPageRepository) {
        this.inFirstPage$receiver = inFirstPageRepository;
    }

    public final boolean getInFirstPage() {
        return this.inFirstPage$receiver.getInFirstPage();
    }

    public final void setInFirstPage(boolean z) {
        this.inFirstPage$receiver.setInFirstPage(z);
    }
}
