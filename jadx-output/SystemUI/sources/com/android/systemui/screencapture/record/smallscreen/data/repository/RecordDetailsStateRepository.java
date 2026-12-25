package com.android.systemui.screencapture.record.smallscreen.data.repository;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsPopupType;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordDetailsStateRepository {
    private final MutableState type$delegate = SnapshotStateKt.mutableStateOf(RecordDetailsPopupType.Settings, SnapshotStateKt.structuralEqualityPolicy());

    public final RecordDetailsPopupType getType() {
        return (RecordDetailsPopupType) this.type$delegate.getValue();
    }

    public final void setType(RecordDetailsPopupType recordDetailsPopupType) {
        this.type$delegate.setValue(recordDetailsPopupType);
    }
}
