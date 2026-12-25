package androidx.compose.runtime.composer.gapbuffer;

import androidx.compose.runtime.tooling.CompositionGroup;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SlotTableGroup implements CompositionGroup, Iterable, KMappedMarker {
    public final int group;
    private final SlotTable table;
    public final int version;

    public SlotTableGroup(SlotTable slotTable, int i, int i2) {
        this.table = slotTable;
        this.group = i;
        this.version = i2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SlotTableGroup)) {
            return false;
        }
        SlotTableGroup slotTableGroup = (SlotTableGroup) obj;
        return slotTableGroup.group == this.group && slotTableGroup.version == this.version && Intrinsics.areEqual(slotTableGroup.table, this.table);
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup, androidx.compose.runtime.tooling.CompositionData
    public CompositionGroup find(Object obj) {
        int iAnchorIndex;
        int i;
        if (obj instanceof GapAnchor) {
            GapAnchor gapAnchor = (GapAnchor) obj;
            if (this.table.ownsAnchor(gapAnchor) && (iAnchorIndex = this.table.anchorIndex(gapAnchor)) >= (i = this.group)) {
                if (iAnchorIndex - i < SlotTableKt.access$groupSize(this.group, this.table.getGroups())) {
                    return new SlotTableGroup(this.table, iAnchorIndex, this.version);
                }
            }
            return null;
        }
        if (obj instanceof SourceInformationSlotTableGroupIdentity) {
            SourceInformationSlotTableGroupIdentity sourceInformationSlotTableGroupIdentity = (SourceInformationSlotTableGroupIdentity) obj;
            CompositionGroup compositionGroupFind = find(sourceInformationSlotTableGroupIdentity.getParentIdentity());
            if (compositionGroupFind != null) {
                return (CompositionGroup) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt___CollectionsKt.drop(compositionGroupFind.getCompositionGroups(), sourceInformationSlotTableGroupIdentity.getIndex()));
            }
        }
        return null;
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup, androidx.compose.runtime.tooling.CompositionData
    public Iterable<CompositionGroup> getCompositionGroups() {
        return this;
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public Iterable<Object> getData() {
        GapGroupSourceInformation gapGroupSourceInformationSourceInformationOf = this.table.sourceInformationOf(this.group);
        return gapGroupSourceInformationSourceInformationOf != null ? new SourceInformationGroupDataIterator(this.table, this.group, gapGroupSourceInformationSourceInformationOf) : new DataIterator(this.table, this.group);
    }

    public final int getGroup() {
        return this.group;
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public int getGroupSize() {
        return SlotTableKt.access$groupSize(this.group, this.table.getGroups());
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public Object getIdentity() {
        if (this.table.getVersion$runtime() != this.version) {
            SlotTableKt.throwConcurrentModificationException();
        }
        SlotReader slotReaderOpenReader = this.table.openReader();
        try {
            return slotReaderOpenReader.anchor(this.group);
        } finally {
            slotReaderOpenReader.close();
        }
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public Object getKey() {
        int i = this.table.getGroups()[(this.group * 5) + 1] & 536870912;
        SlotTable slotTable = this.table;
        if (i == 0) {
            return Integer.valueOf(slotTable.getGroups()[this.group * 5]);
        }
        Object obj = slotTable.m2639getSlots()[SlotTableKt.access$objectKeyIndex(this.group, this.table.getGroups())];
        obj.getClass();
        return obj;
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public Object getNode() {
        if ((this.table.getGroups()[(this.group * 5) + 1] & 1073741824) != 0) {
            return this.table.m2639getSlots()[this.table.getGroups()[(this.group * 5) + 4]];
        }
        return null;
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public int getSlotsSize() {
        int groupSize = getGroupSize() + this.group;
        int groupsSize = this.table.getGroupsSize();
        SlotTable slotTable = this.table;
        return (groupSize < groupsSize ? slotTable.getGroups()[(groupSize * 5) + 4] : slotTable.getSlotsSize()) - this.table.getGroups()[(this.group * 5) + 4];
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public String getSourceInfo() {
        GapGroupSourceInformation gapGroupSourceInformationSourceInformationOf = this.table.sourceInformationOf(this.group);
        if (gapGroupSourceInformationSourceInformationOf != null) {
            return gapGroupSourceInformationSourceInformationOf.getSourceInformation();
        }
        return null;
    }

    public final SlotTable getTable() {
        return this.table;
    }

    public final int getVersion() {
        return this.version;
    }

    public final int hashCode() {
        return (this.table.hashCode() * 31) + this.group;
    }

    @Override // java.lang.Iterable
    public Iterator<CompositionGroup> iterator() {
        if (this.table.getVersion$runtime() != this.version) {
            SlotTableKt.throwConcurrentModificationException();
        }
        GapGroupSourceInformation gapGroupSourceInformationSourceInformationOf = this.table.sourceInformationOf(this.group);
        if (gapGroupSourceInformationSourceInformationOf == null) {
            SlotTable slotTable = this.table;
            int i = this.group;
            return new GroupIterator(slotTable, i + 1, SlotTableKt.access$groupSize(this.group, slotTable.getGroups()) + i);
        }
        SlotTable slotTable2 = this.table;
        int i2 = this.group;
        AnchoredGroupPath anchoredGroupPath = new AnchoredGroupPath();
        anchoredGroupPath.group = i2;
        VarHandle.storeStoreFence();
        return new SourceInformationGroupIterator(slotTable2, i2, gapGroupSourceInformationSourceInformationOf, anchoredGroupPath);
    }
}
