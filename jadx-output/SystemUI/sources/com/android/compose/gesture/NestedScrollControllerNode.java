package com.android.compose.gesture;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NestedScrollControllerNode extends DelegatingNode implements NestedScrollConnection {
    public long availableOnPreScroll = Offset.Companion.m2843getZeroF1C5BW0();
    private NestedScrollableBound bounds;
    public boolean childrenConsumedAnyScroll;
    private List<NestedScrollControlState> states;

    public NestedScrollControllerNode(List<NestedScrollControlState> list, NestedScrollableBound nestedScrollableBound) {
        this.states = list;
        this.bounds = nestedScrollableBound;
        delegate(NestedScrollNodeKt.nestedScrollModifierNode(this, null));
    }

    public final boolean hasConsumedScrollInBounds(float f) {
        if (f < 0.0f) {
            NestedScrollableBound nestedScrollableBound = this.bounds;
            return nestedScrollableBound == NestedScrollableBound.Any || nestedScrollableBound == NestedScrollableBound.BottomOrRight;
        }
        if (f <= 0.0f) {
            return false;
        }
        NestedScrollableBound nestedScrollableBound2 = this.bounds;
        return nestedScrollableBound2 == NestedScrollableBound.Any || nestedScrollableBound2 == NestedScrollableBound.TopOrLeft;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        releaseAllOuterScroll();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    public Object mo314onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        this.childrenConsumedAnyScroll = false;
        releaseAllOuterScroll();
        return super.mo314onPostFlingRZ2iAVY(j, j2, continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public final long mo315onPostScrollDzOQY0M(int i, long j, long j2) {
        long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(this.availableOnPreScroll, j2);
        if (hasConsumedScrollInBounds(Float.intBitsToFloat((int) (jM2834minusMKHz9U >> 32))) || hasConsumedScrollInBounds(Float.intBitsToFloat((int) (jM2834minusMKHz9U & 4294967295L)))) {
            this.childrenConsumedAnyScroll = true;
        }
        if (this.childrenConsumedAnyScroll) {
            List<NestedScrollControlState> list = this.states;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                list.get(i2).holdOuterScroll$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore(this);
            }
        } else {
            releaseAllOuterScroll();
        }
        return Offset.Companion.m2843getZeroF1C5BW0();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    public /* bridge */ /* synthetic */ Object mo316onPreFlingQWom1Mo(long j, Continuation continuation) {
        return super.mo316onPreFlingQWom1Mo(j, continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public final long mo605onPreScrollOzD1aCk(int i, long j) {
        this.availableOnPreScroll = j;
        return Offset.Companion.m2843getZeroF1C5BW0();
    }

    public final void releaseAllOuterScroll() {
        List<NestedScrollControlState> list = this.states;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i).releaseOuterScroll$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore(this);
        }
    }

    public final void update(List<NestedScrollControlState> list, NestedScrollableBound nestedScrollableBound) {
        if (!Intrinsics.areEqual(list, this.states)) {
            boolean zIsHolding$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore = ((NestedScrollControlState) CollectionsKt___CollectionsKt.first((List) this.states)).isHolding$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore(this);
            releaseAllOuterScroll();
            this.states = list;
            if (zIsHolding$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    list.get(i).holdOuterScroll$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore(this);
                }
            }
        }
        this.bounds = nestedScrollableBound;
    }
}
