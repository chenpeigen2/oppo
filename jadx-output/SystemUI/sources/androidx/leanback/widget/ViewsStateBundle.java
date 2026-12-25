package androidx.leanback.widget;

import androidx.collection.LruCache;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ViewsStateBundle {
    public LruCache mChildStates;
    public int mLimitNumber;
    public int mSavePolicy;

    public final void applyPolicyChanges() {
        int i = this.mSavePolicy;
        if (i == 2) {
            if (this.mLimitNumber <= 0) {
                Path$$ExternalSyntheticBUOutline0.m$1();
                return;
            }
            LruCache lruCache = this.mChildStates;
            if (lruCache == null || lruCache.maxSize() != this.mLimitNumber) {
                this.mChildStates = new LruCache(this.mLimitNumber);
                return;
            }
            return;
        }
        if (i != 3 && i != 1) {
            this.mChildStates = null;
            return;
        }
        LruCache lruCache2 = this.mChildStates;
        if (lruCache2 == null || lruCache2.maxSize() != Integer.MAX_VALUE) {
            this.mChildStates = new LruCache(Integer.MAX_VALUE);
        }
    }

    public int getLimitNumber() {
        return this.mLimitNumber;
    }

    public int getSavePolicy() {
        return this.mSavePolicy;
    }

    public void setLimitNumber(int i) {
        this.mLimitNumber = i;
        applyPolicyChanges();
    }

    public void setSavePolicy(int i) {
        this.mSavePolicy = i;
        applyPolicyChanges();
    }
}
