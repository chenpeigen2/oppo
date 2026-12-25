package androidx.slice;

import androidx.versionedparcelable.VersionedParcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliceSpec implements VersionedParcelable {
    public int mRevision;
    public String mType;

    public SliceSpec(String str, int i) {
        this.mType = str;
        this.mRevision = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SliceSpec)) {
            return false;
        }
        SliceSpec sliceSpec = (SliceSpec) obj;
        return this.mType.equals(sliceSpec.mType) && this.mRevision == sliceSpec.mRevision;
    }

    public int getRevision() {
        return this.mRevision;
    }

    public String getType() {
        return this.mType;
    }

    public final int hashCode() {
        return this.mType.hashCode() + this.mRevision;
    }

    public final String toString() {
        return String.format("SliceSpec{%s,%d}", this.mType, Integer.valueOf(this.mRevision));
    }

    public SliceSpec() {
        this.mRevision = 1;
    }
}
