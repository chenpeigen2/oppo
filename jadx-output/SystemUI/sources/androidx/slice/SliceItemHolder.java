package androidx.slice;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.versionedparcelable.VersionedParcelable;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class SliceItemHolder implements VersionedParcelable {
    public Bundle mBundle;
    public int mInt;
    public long mLong;
    public Parcelable mParcelable;
    public SliceItemPool mPool;
    public String mStr;
    public VersionedParcelable mVersionedParcelable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SliceItemPool {
        public ArrayList mCached;

        public SliceItemHolder get() {
            if (this.mCached.size() > 0) {
                return (SliceItemHolder) this.mCached.remove(r4.size() - 1);
            }
            SliceItemHolder sliceItemHolder = new SliceItemHolder();
            sliceItemHolder.mVersionedParcelable = null;
            sliceItemHolder.mParcelable = null;
            sliceItemHolder.mStr = null;
            sliceItemHolder.mInt = 0;
            sliceItemHolder.mLong = 0L;
            sliceItemHolder.mBundle = null;
            sliceItemHolder.mPool = this;
            return sliceItemHolder;
        }
    }
}
