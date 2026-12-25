package androidx.core.util;

import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class Pools$SimplePool implements Pools$Pool {
    private final Object[] pool;
    public int poolSize;

    public Pools$SimplePool(int i) {
        if (i > 0) {
            this.pool = new Object[i];
        } else {
            Path$$ExternalSyntheticBUOutline0.m("The max pool size must be > 0");
            throw null;
        }
    }

    @Override // androidx.core.util.Pools$Pool
    public Object acquire() {
        int i = this.poolSize;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.pool;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.poolSize = i - 1;
        return obj;
    }

    @Override // androidx.core.util.Pools$Pool
    public boolean release(Object obj) {
        boolean z;
        int i = this.poolSize;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                z = false;
                break;
            }
            if (this.pool[i2] == obj) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            Path$$ExternalSyntheticBUOutline0.m$1("Already in the pool!");
            return false;
        }
        int i3 = this.poolSize;
        Object[] objArr = this.pool;
        if (i3 >= objArr.length) {
            return false;
        }
        objArr[i3] = obj;
        this.poolSize = i3 + 1;
        return true;
    }
}
