package com.android.systemui.qs.tiles.impl.irecording.data.model;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IssueRecordingModel {
    public boolean isRecording;

    public final boolean equals(Object obj) {
        return (obj instanceof IssueRecordingModel) && this.isRecording == ((IssueRecordingModel) obj).isRecording;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isRecording);
    }

    public final String toString() {
        return OplusLockIconView$$ExternalSyntheticOutline0.m("IssueRecordingModel(isRecording=", ")", this.isRecording);
    }
}
