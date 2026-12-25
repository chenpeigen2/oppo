package com.android.systemui.communal.data.model;

import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalMediaModel implements Diffable {
    public static final Companion Companion = new Companion();
    private static final CommunalMediaModel INACTIVE = new CommunalMediaModel(0, false);
    public final long createdTimestampMillis;
    public final boolean hasAnyMedia;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final CommunalMediaModel getINACTIVE() {
            return CommunalMediaModel.INACTIVE;
        }
    }

    public CommunalMediaModel(long j, boolean z) {
        this.hasAnyMedia = z;
        this.createdTimestampMillis = j;
    }

    public final CommunalMediaModel copy(boolean z, long j) {
        return new CommunalMediaModel(j, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommunalMediaModel)) {
            return false;
        }
        CommunalMediaModel communalMediaModel = (CommunalMediaModel) obj;
        return this.hasAnyMedia == communalMediaModel.hasAnyMedia && this.createdTimestampMillis == communalMediaModel.createdTimestampMillis;
    }

    public final long getCreatedTimestampMillis() {
        return this.createdTimestampMillis;
    }

    public final boolean getHasAnyMedia() {
        return this.hasAnyMedia;
    }

    public final int hashCode() {
        return Long.hashCode(this.createdTimestampMillis) + (Boolean.hashCode(this.hasAnyMedia) * 31);
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logDiffs(CommunalMediaModel communalMediaModel, TableRowLogger tableRowLogger) {
        boolean z = communalMediaModel.hasAnyMedia;
        boolean z2 = this.hasAnyMedia;
        if (z2 != z) {
            tableRowLogger.logChange("isMediaActive", z2);
        }
        long j = communalMediaModel.createdTimestampMillis;
        long j2 = this.createdTimestampMillis;
        if (j2 != j) {
            tableRowLogger.logChange("mediaCreationTimestamp", String.valueOf(j2));
        }
    }

    @Override // com.android.systemui.log.table.Diffable
    public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
        super.logFull(tableRowLogger);
    }

    public String toString() {
        return "CommunalMediaModel(hasAnyMedia=" + this.hasAnyMedia + ", createdTimestampMillis=" + this.createdTimestampMillis + ")";
    }
}
