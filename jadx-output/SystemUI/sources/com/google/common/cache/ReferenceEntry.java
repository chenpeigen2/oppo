package com.google.common.cache;

import com.google.common.cache.LocalCache;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface ReferenceEntry {
    long getAccessTime();

    int getHash();

    Object getKey();

    ReferenceEntry getNext();

    ReferenceEntry getNextInAccessQueue();

    ReferenceEntry getNextInWriteQueue();

    ReferenceEntry getPreviousInAccessQueue();

    ReferenceEntry getPreviousInWriteQueue();

    LocalCache.ValueReference getValueReference();

    long getWriteTime();

    void setAccessTime(long j);

    void setNextInAccessQueue(ReferenceEntry referenceEntry);

    void setNextInWriteQueue(ReferenceEntry referenceEntry);

    void setPreviousInAccessQueue(ReferenceEntry referenceEntry);

    void setPreviousInWriteQueue(ReferenceEntry referenceEntry);

    void setValueReference(LocalCache.ValueReference valueReference);

    void setWriteTime(long j);
}
