package kotlin.sequences;

import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DropTakeSequence extends Sequence {
    Sequence drop(int i);

    @Override // kotlin.sequences.Sequence
    /* synthetic */ Iterator iterator();

    Sequence take(int i);
}
