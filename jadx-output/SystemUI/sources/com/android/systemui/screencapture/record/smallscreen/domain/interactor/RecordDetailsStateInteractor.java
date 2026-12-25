package com.android.systemui.screencapture.record.smallscreen.domain.interactor;

import com.android.systemui.screencapture.record.smallscreen.data.repository.RecordDetailsStateRepository;
import com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsPopupType;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordDetailsStateInteractor {
    private final RecordDetailsStateRepository repository;

    public RecordDetailsStateInteractor(RecordDetailsStateRepository recordDetailsStateRepository) {
        this.repository = recordDetailsStateRepository;
    }

    public final RecordDetailsPopupType getType() {
        return this.repository.getType();
    }

    public final void setType(RecordDetailsPopupType recordDetailsPopupType) {
        this.repository.setType(recordDetailsPopupType);
    }
}
