package com.android.systemui.scene.data.model;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SceneStackKt$asIterable$$inlined$Iterable$1 implements Iterable, KMappedMarker {
    public /* synthetic */ SceneStack $this_asIterable$inlined;

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return SequencesKt__SequenceBuilderKt.iterator(new SceneStackKt$asIterable$1$1(this.$this_asIterable$inlined, null));
    }
}
