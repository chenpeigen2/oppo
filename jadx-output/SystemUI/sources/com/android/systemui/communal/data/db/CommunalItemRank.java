package com.android.systemui.communal.data.db;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalItemRank {
    public final int rank;
    public final long uid;

    public CommunalItemRank(int i, long j) {
        this.uid = j;
        this.rank = i;
    }

    public final CommunalItemRank copy(long j, int i) {
        return new CommunalItemRank(i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommunalItemRank)) {
            return false;
        }
        CommunalItemRank communalItemRank = (CommunalItemRank) obj;
        return this.uid == communalItemRank.uid && this.rank == communalItemRank.rank;
    }

    public final int getRank() {
        return this.rank;
    }

    public final long getUid() {
        return this.uid;
    }

    public final int hashCode() {
        return Integer.hashCode(this.rank) + (Long.hashCode(this.uid) * 31);
    }

    public String toString() {
        return "CommunalItemRank(uid=" + this.uid + ", rank=" + this.rank + ")";
    }
}
