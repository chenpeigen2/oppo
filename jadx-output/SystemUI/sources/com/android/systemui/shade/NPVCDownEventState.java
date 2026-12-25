package com.android.systemui.shade;

import com.android.systemui.common.buffer.RingBuffer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NPVCDownEventState {
    public static final Companion Companion = new Companion();
    public static final List<String> TABLE_HEADERS = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"Timestamp", "X", "Y", "QSTouchAboveFalsingThreshold", "Dozing", "Collapsed", "CanCollapseOnQQS", "ListenForHeadsUp", "AllowExpandForSmallExpansion", "TouchSlopExceededBeforeDown", "LastEventSynthesized"});
    private final Lazy asStringList$delegate;
    public long timeStamp = 0;
    public float x = 0.0f;
    public float y = 0.0f;
    public boolean qsTouchAboveFalsingThreshold = false;
    public boolean dozing = false;
    public boolean collapsed = false;
    public boolean canCollapseOnQQS = false;
    public boolean listenForHeadsUp = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Buffer {
        private final RingBuffer buffer = new RingBuffer(50, new NPVCDownEventState$Buffer$$ExternalSyntheticLambda0());

        public final void insert(long j, float f, float f2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            NPVCDownEventState nPVCDownEventState = (NPVCDownEventState) this.buffer.advance();
            nPVCDownEventState.timeStamp = j;
            nPVCDownEventState.x = f;
            nPVCDownEventState.y = f2;
            nPVCDownEventState.qsTouchAboveFalsingThreshold = z;
            nPVCDownEventState.dozing = z2;
            nPVCDownEventState.collapsed = z3;
            nPVCDownEventState.canCollapseOnQQS = z4;
            nPVCDownEventState.listenForHeadsUp = z5;
        }

        public final List<List<String>> toList() {
            RingBuffer ringBuffer = this.buffer;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ringBuffer, 10));
            Iterator it = ringBuffer.iterator();
            while (it.hasNext()) {
                arrayList.add(((NPVCDownEventState) it.next()).getAsStringList());
            }
            return arrayList;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public NPVCDownEventState() {
        NPVCDownEventState$$ExternalSyntheticLambda0 nPVCDownEventState$$ExternalSyntheticLambda0 = new NPVCDownEventState$$ExternalSyntheticLambda0();
        nPVCDownEventState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.asStringList$delegate = LazyKt__LazyJVMKt.lazy(nPVCDownEventState$$ExternalSyntheticLambda0);
    }

    public final List<String> getAsStringList() {
        return (List) this.asStringList$delegate.getValue();
    }
}
