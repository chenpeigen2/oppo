package androidx.compose.runtime;

import androidx.compose.runtime.composer.gapbuffer.SlotTable;
import androidx.compose.runtime.composer.gapbuffer.SlotTableKt;
import androidx.compose.runtime.tooling.ComposeStackTraceBuilderKt;
import androidx.compose.runtime.tooling.CompositionData;
import androidx.compose.runtime.tooling.CompositionGroup;
import androidx.compose.runtime.tooling.CompositionInstance;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class GapCompositionDataImpl implements CompositionData, CompositionInstance {
    private final Composition composition;

    public GapCompositionDataImpl(Composition composition) {
        this.composition = composition;
    }

    private final SlotTable getSlotTable() {
        return SlotTableKt.asGapBufferSlotTable(((CompositionImpl) this.composition).getSlotStorage$runtime());
    }

    public boolean equals(Object obj) {
        return (obj instanceof GapCompositionDataImpl) && Intrinsics.areEqual(this.composition, ((GapCompositionDataImpl) obj).composition);
    }

    @Override // androidx.compose.runtime.tooling.CompositionData
    public CompositionGroup find(Object obj) {
        return getSlotTable().find(obj);
    }

    @Override // androidx.compose.runtime.tooling.CompositionInstance
    public CompositionGroup findContextGroup() {
        SlotTable slotTableAsGapBufferSlotTable;
        Integer numFindSubcompositionContextGroup;
        Composition composition = this.composition;
        CompositionImpl compositionImpl = composition instanceof CompositionImpl ? (CompositionImpl) composition : null;
        CompositionContext parent = compositionImpl != null ? compositionImpl.getParent() : null;
        Composition composition$runtime = parent != null ? parent.getComposition$runtime() : null;
        if (composition$runtime != null) {
            CompositionImpl compositionImpl2 = composition$runtime instanceof CompositionImpl ? (CompositionImpl) composition$runtime : null;
            SlotStorage slotStorage$runtime = compositionImpl2 != null ? compositionImpl2.getSlotStorage$runtime() : null;
            if (slotStorage$runtime != null && (slotTableAsGapBufferSlotTable = SlotTableKt.asGapBufferSlotTable(slotStorage$runtime)) != null) {
                Composition composition2 = this.composition;
                CompositionImpl compositionImpl3 = composition2 instanceof CompositionImpl ? (CompositionImpl) composition2 : null;
                CompositionContext parent2 = compositionImpl3 != null ? compositionImpl3.getParent() : null;
                if (parent2 != null && (numFindSubcompositionContextGroup = ComposeStackTraceBuilderKt.findSubcompositionContextGroup(slotTableAsGapBufferSlotTable, parent2)) != null) {
                    return SlotTableKt.compositionGroupOf(slotTableAsGapBufferSlotTable, numFindSubcompositionContextGroup.intValue());
                }
            }
        }
        return null;
    }

    public final Composition getComposition() {
        return this.composition;
    }

    @Override // androidx.compose.runtime.tooling.CompositionData
    public Iterable<CompositionGroup> getCompositionGroups() {
        return getSlotTable().getCompositionGroups();
    }

    @Override // androidx.compose.runtime.tooling.CompositionInstance
    public CompositionData getData() {
        return this;
    }

    @Override // androidx.compose.runtime.tooling.CompositionInstance
    public CompositionInstance getParent() {
        Composition composition = this.composition;
        CompositionImpl compositionImpl = composition instanceof CompositionImpl ? (CompositionImpl) composition : null;
        CompositionContext parent = compositionImpl != null ? compositionImpl.getParent() : null;
        Composition composition$runtime = parent != null ? parent.getComposition$runtime() : null;
        if (composition$runtime != null) {
            return new GapCompositionDataImpl(composition$runtime);
        }
        return null;
    }

    public final int hashCode() {
        return this.composition.hashCode() * 31;
    }
}
