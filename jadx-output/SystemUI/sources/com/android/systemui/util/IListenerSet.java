package com.android.systemui.util;

import java.util.Set;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IListenerSet extends Set, KMappedMarker {
    boolean addIfAbsent(Object obj);

    @Override // com.android.systemui.util.IListenerSet, java.util.Set
    boolean remove(Object obj);
}
