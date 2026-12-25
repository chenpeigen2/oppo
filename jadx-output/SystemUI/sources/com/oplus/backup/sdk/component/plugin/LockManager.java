package com.oplus.backup.sdk.component.plugin;

import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockManager {
    public static LockManager sInstance;
    public volatile HashMap mLockMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BooleanLock {
        public boolean mIsOK;
        public String mKey;
        public Object mResult;

        public String getKey() {
            return this.mKey;
        }

        public Object getResult() {
            return this.mResult;
        }

        public final int hashCode() {
            return this.mKey.hashCode();
        }

        public void setOK(boolean z) {
            this.mIsOK = z;
        }

        public void setResult(Object obj) {
            this.mResult = obj;
        }
    }

    public static LockManager getInstance() {
        if (sInstance == null) {
            synchronized (LockManager.class) {
                try {
                    if (sInstance == null) {
                        LockManager lockManager = new LockManager();
                        lockManager.mLockMap = new HashMap();
                        sInstance = lockManager;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public final BooleanLock applyLock(String... strArr) {
        BooleanLock booleanLock;
        synchronized (this.mLockMap) {
            try {
                StringBuilder sb = new StringBuilder();
                for (String str : strArr) {
                    sb.append(str);
                    sb.append("|");
                }
                String string = sb.toString();
                while (this.mLockMap.containsKey(string)) {
                    Log.w("LockManager", "applyLock the same lock is used, waitting for release. Lock: " + this.mLockMap.get(string));
                    try {
                        this.mLockMap.wait(1000L);
                    } catch (InterruptedException e) {
                        Log.e("LockManager", "applyLock, e =" + e.getMessage());
                    }
                }
                booleanLock = new BooleanLock();
                booleanLock.mIsOK = false;
                booleanLock.mResult = null;
                booleanLock.mKey = string;
                VarHandle.storeStoreFence();
                this.mLockMap.put(string, booleanLock);
            } catch (Throwable th) {
                throw th;
            }
        }
        return booleanLock;
    }

    public final BooleanLock getLock(String... strArr) {
        BooleanLock booleanLock;
        synchronized (this.mLockMap) {
            try {
                StringBuilder sb = new StringBuilder();
                for (String str : strArr) {
                    sb.append(str);
                    sb.append("|");
                }
                booleanLock = (BooleanLock) this.mLockMap.get(sb.toString());
            } catch (Throwable th) {
                throw th;
            }
        }
        return booleanLock;
    }

    public final Object waitResult(BooleanLock booleanLock) {
        synchronized (booleanLock) {
            while (!booleanLock.mIsOK) {
                try {
                    booleanLock.wait(100L);
                } catch (InterruptedException e) {
                    Log.e("LockManager", "waitResult, e =" + e.getMessage());
                }
            }
        }
        Object result = booleanLock.getResult();
        synchronized (this.mLockMap) {
            this.mLockMap.remove(booleanLock.getKey());
            this.mLockMap.notify();
            Log.i("LockManager", "waitResult over, release lock: " + booleanLock);
        }
        return result;
    }
}
