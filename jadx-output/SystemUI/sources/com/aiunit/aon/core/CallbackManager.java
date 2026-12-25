package com.aiunit.aon.core;

import com.aiunit.aon.utils.common.CVLog;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CallbackManager {
    public final List mCallbackList = new LinkedList();

    public final synchronized void addCallback(Object obj) {
        try {
            LinkedList linkedList = new LinkedList();
            boolean z = true;
            for (WeakReference weakReference : this.mCallbackList) {
                Object obj2 = weakReference.get();
                if (weakReference.get() == null) {
                    linkedList.add(weakReference);
                } else if (obj2 == obj) {
                    z = false;
                }
            }
            if (!linkedList.isEmpty()) {
                this.mCallbackList.removeAll(linkedList);
            }
            if (z) {
                this.mCallbackList.add(new WeakReference(obj));
            } else {
                CVLog.i("CallbackManager", "exist this callback, not add:" + obj);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void clear() {
        this.mCallbackList.clear();
    }

    public synchronized List<Object> getList() {
        LinkedList linkedList;
        try {
            LinkedList linkedList2 = new LinkedList();
            linkedList = new LinkedList();
            for (WeakReference weakReference : this.mCallbackList) {
                Object obj = weakReference.get();
                if (weakReference.get() == null) {
                    linkedList2.add(weakReference);
                } else {
                    linkedList.add(obj);
                }
            }
            if (!linkedList2.isEmpty()) {
                this.mCallbackList.removeAll(linkedList2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return linkedList;
    }

    public final synchronized boolean isNotEmpty() {
        synchronized (this) {
        }
        return !getList().isEmpty();
        return !getList().isEmpty();
    }

    public final synchronized boolean removeCallback(Object obj) {
        boolean z;
        try {
            LinkedList linkedList = new LinkedList();
            z = false;
            for (WeakReference weakReference : this.mCallbackList) {
                Object obj2 = weakReference.get();
                if (weakReference.get() == null) {
                    linkedList.add(weakReference);
                } else if (obj == obj2) {
                    linkedList.add(weakReference);
                    z = true;
                }
            }
            if (!linkedList.isEmpty()) {
                this.mCallbackList.removeAll(linkedList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }
}
