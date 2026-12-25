package com.android.systemui.util.reference;

import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WeakReferenceFactoryImpl implements WeakReferenceFactory {
    @Override // com.android.systemui.util.reference.WeakReferenceFactory
    public <T> WeakReference<T> create(T t) {
        return new WeakReference<>(t);
    }
}
