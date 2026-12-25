package androidx.compose.runtime.composer.gapbuffer;

import androidx.collection.IntSetKt;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.collection.MutableObjectList;
import androidx.collection.internal.RuntimeHelpersKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.GapComposerKt;
import androidx.compose.runtime.IntStack;
import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.RememberObserverHolder;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SlotWriter {
    public static final Companion Companion = new Companion();
    private ArrayList<GapAnchor> anchors;
    private MutableIntObjectMap calledByMap;
    public boolean closed;
    public int currentGroup;
    public int currentGroupEnd;
    public int currentSlot;
    public int currentSlotEnd;
    private MutableIntObjectMap deferredSlotWrites;
    public int groupGapLen;
    public int groupGapStart;
    private int[] groups;
    public int insertCount;
    public int nodeCount;
    private MutableIntList pendingRecalculateMarks;
    private Object[] slots;
    public int slotsGapLen;
    public int slotsGapOwner;
    public int slotsGapStart;
    private HashMap<GapAnchor, GapGroupSourceInformation> sourceInformationMap;
    private final SlotTable table;
    private final IntStack startStack = new IntStack();
    private final IntStack endStack = new IntStack();
    private final IntStack nodeCountStack = new IntStack();
    public int parent = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static List moveGroup(SlotWriter slotWriter, int i, SlotWriter slotWriter2, boolean z, boolean z2, boolean z3) {
            boolean zRemoveGroups;
            List listEmptyList;
            int i2;
            int i3;
            int iGroupSize = slotWriter.groupSize(i);
            int i4 = i + iGroupSize;
            int iDataIndex = slotWriter.dataIndex(i);
            int iDataIndex2 = slotWriter.dataIndex(i4);
            int i5 = iDataIndex2 - iDataIndex;
            boolean zAccess$containsAnyGroupMarks = SlotWriter.access$containsAnyGroupMarks(slotWriter, i);
            slotWriter2.insertGroups(iGroupSize);
            slotWriter2.insertSlots(i5, slotWriter2.getCurrentGroup());
            if (slotWriter.groupGapStart < i4) {
                slotWriter.moveGroupGapTo(i4);
            }
            if (slotWriter.slotsGapStart < iDataIndex2) {
                slotWriter.moveSlotGapTo(iDataIndex2, i4);
            }
            int[] iArr = slotWriter2.groups;
            int currentGroup = slotWriter2.getCurrentGroup();
            int i6 = currentGroup * 5;
            ArraysKt___ArraysJvmKt.copyInto(slotWriter.groups, iArr, i6, i * 5, i4 * 5);
            Object[] objArr = slotWriter2.slots;
            int i7 = slotWriter2.currentSlot;
            System.arraycopy(slotWriter.slots, iDataIndex, objArr, i7, i5);
            int parent = slotWriter2.getParent();
            iArr[i6 + 2] = parent;
            int i8 = currentGroup - i;
            int i9 = currentGroup + iGroupSize;
            int iDataIndex3 = i7 - slotWriter2.dataIndex(currentGroup, iArr);
            int i10 = slotWriter2.slotsGapOwner;
            int i11 = slotWriter2.slotsGapLen;
            int length = objArr.length;
            int i12 = i10;
            int i13 = currentGroup;
            while (true) {
                if (i13 >= i9) {
                    break;
                }
                if (i13 != currentGroup) {
                    int i14 = (i13 * 5) + 2;
                    iArr[i14] = iArr[i14] + i8;
                }
                int[] iArr2 = iArr;
                int iDataIndex4 = slotWriter2.dataIndex(i13, iArr) + iDataIndex3;
                if (i12 < i13) {
                    i2 = currentGroup;
                    i3 = 0;
                } else {
                    i2 = currentGroup;
                    i3 = slotWriter2.slotsGapStart;
                }
                iArr2[(i13 * 5) + 4] = SlotWriter.dataIndexToDataAnchor(iDataIndex4, i3, i11, length);
                if (i13 == i12) {
                    i12++;
                }
                i13++;
                currentGroup = i2;
                iArr = iArr2;
            }
            int[] iArr3 = iArr;
            slotWriter2.slotsGapOwner = i12;
            int iAccess$locationOf = SlotTableKt.access$locationOf(slotWriter.anchors, i, slotWriter.getSize$runtime());
            int iAccess$locationOf2 = SlotTableKt.access$locationOf(slotWriter.anchors, i4, slotWriter.getSize$runtime());
            if (iAccess$locationOf < iAccess$locationOf2) {
                ArrayList arrayList = slotWriter.anchors;
                ArrayList arrayList2 = new ArrayList(iAccess$locationOf2 - iAccess$locationOf);
                for (int i15 = iAccess$locationOf; i15 < iAccess$locationOf2; i15++) {
                    GapAnchor gapAnchor = (GapAnchor) arrayList.get(i15);
                    gapAnchor.setLocation$runtime(gapAnchor.getLocation$runtime() + i8);
                    arrayList2.add(gapAnchor);
                }
                slotWriter2.anchors.addAll(SlotTableKt.access$locationOf(slotWriter2.anchors, slotWriter2.getCurrentGroup(), slotWriter2.getSize$runtime()), arrayList2);
                arrayList.subList(iAccess$locationOf, iAccess$locationOf2).clear();
                listEmptyList = arrayList2;
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            List list = listEmptyList;
            if (!list.isEmpty()) {
                HashMap map = slotWriter.sourceInformationMap;
                HashMap map2 = slotWriter2.sourceInformationMap;
                if (map != null && map2 != null) {
                    int size = list.size();
                    for (int i16 = 0; i16 < size; i16++) {
                        GapAnchor gapAnchor2 = (GapAnchor) listEmptyList.get(i16);
                        GapGroupSourceInformation gapGroupSourceInformation = (GapGroupSourceInformation) map.get(gapAnchor2);
                        if (gapGroupSourceInformation != null) {
                            map.remove(gapAnchor2);
                            map2.put(gapAnchor2, gapGroupSourceInformation);
                        }
                    }
                }
            }
            int parent2 = slotWriter2.getParent();
            GapGroupSourceInformation gapGroupSourceInformationSourceInformationOf$runtime = slotWriter2.sourceInformationOf$runtime(parent);
            if (gapGroupSourceInformationSourceInformationOf$runtime != null) {
                int iAccess$groupSize = parent2 + 1;
                int currentGroup2 = slotWriter2.getCurrentGroup();
                int i17 = -1;
                while (iAccess$groupSize < currentGroup2) {
                    i17 = iAccess$groupSize;
                    iAccess$groupSize = SlotTableKt.access$groupSize(iAccess$groupSize, slotWriter2.groups) + iAccess$groupSize;
                }
                gapGroupSourceInformationSourceInformationOf$runtime.addGroupAfter(slotWriter2, i17, currentGroup2);
            }
            int iParent = slotWriter.parent(i);
            if (z3) {
                if (z) {
                    zRemoveGroups = iParent >= 0;
                    if (zRemoveGroups) {
                        slotWriter.startGroup();
                        slotWriter.advanceBy(iParent - slotWriter.getCurrentGroup());
                        slotWriter.startGroup();
                    }
                    slotWriter.advanceBy(i - slotWriter.getCurrentGroup());
                    boolean zRemoveGroup = slotWriter.removeGroup();
                    if (zRemoveGroups) {
                        slotWriter.skipToGroupEnd();
                        slotWriter.endGroup();
                        slotWriter.skipToGroupEnd();
                        slotWriter.endGroup();
                    }
                    zRemoveGroups = zRemoveGroup;
                } else {
                    zRemoveGroups = slotWriter.removeGroups(i, iGroupSize);
                    slotWriter.removeSlots(iDataIndex, i5, i - 1);
                }
            }
            if (zRemoveGroups) {
                ComposerKt.composeImmediateRuntimeError("Unexpectedly removed anchors");
            }
            int i18 = slotWriter2.nodeCount;
            int i19 = iArr3[i6 + 1];
            slotWriter2.nodeCount = i18 + ((1073741824 & i19) == 0 ? i19 & 67108863 : 1);
            if (z2) {
                slotWriter2.currentGroup = i9;
                slotWriter2.currentSlot = i7 + i5;
            }
            if (zAccess$containsAnyGroupMarks) {
                slotWriter2.updateContainsMark(parent);
            }
            return listEmptyList;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.runtime.composer.gapbuffer.SlotWriter$groupSlots$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements Iterator, KMappedMarker {
        public /* synthetic */ int $end;
        public int current;
        public /* synthetic */ SlotWriter this$0;

        public final int getCurrent() {
            return this.current;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.current < this.$end;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!hasNext()) {
                return null;
            }
            Object[] objArr = this.this$0.slots;
            SlotWriter slotWriter = this.this$0;
            int i = this.current;
            this.current = i + 1;
            return objArr[slotWriter.dataIndexToDataAddress(i)];
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setCurrent(int i) {
            this.current = i;
        }
    }

    public SlotWriter(SlotTable slotTable) {
        this.table = slotTable;
        this.groups = slotTable.getGroups();
        this.slots = slotTable.m2639getSlots();
        this.anchors = slotTable.getAnchors$runtime();
        this.sourceInformationMap = slotTable.getSourceInformationMap$runtime();
        this.calledByMap = slotTable.getCalledByMap$runtime();
        this.groupGapStart = slotTable.getGroupsSize();
        this.groupGapLen = (this.groups.length / 5) - slotTable.getGroupsSize();
        this.slotsGapStart = slotTable.getSlotsSize();
        this.slotsGapLen = this.slots.length - slotTable.getSlotsSize();
        this.slotsGapOwner = slotTable.getGroupsSize();
        this.currentGroupEnd = slotTable.getGroupsSize();
    }

    public static final boolean access$containsAnyGroupMarks(SlotWriter slotWriter, int i) {
        if (i >= 0) {
            return (slotWriter.groups[(slotWriter.groupIndexToAddress(i) * 5) + 1] & 201326592) != 0;
        }
        slotWriter.getClass();
        return false;
    }

    public static int dataIndexToDataAnchor(int i, int i2, int i3, int i4) {
        return i > i2 ? -(((i4 - i3) - i) + 1) : i;
    }

    private final int getCapacity() {
        return this.groups.length / 5;
    }

    private final int getCurrentGroupSlotIndex() {
        return groupSlotIndex(this.parent);
    }

    public static void markGroup$default(SlotWriter slotWriter) {
        int i = slotWriter.parent;
        int iGroupIndexToAddress = slotWriter.groupIndexToAddress(i);
        int[] iArr = slotWriter.groups;
        int i2 = (iGroupIndexToAddress * 5) + 1;
        int i3 = iArr[i2];
        if ((i3 & 134217728) != 0) {
            return;
        }
        int i4 = (i3 & (-134217729)) | 134217728;
        iArr[i2] = i4;
        if ((67108864 & i4) != 0) {
            return;
        }
        slotWriter.updateContainsMark(slotWriter.parent(i, iArr));
    }

    public final void advanceBy(int i) {
        boolean z = false;
        if (!(i >= 0)) {
            ComposerKt.composeImmediateRuntimeError("Cannot seek backwards");
        }
        if (!(this.insertCount <= 0)) {
            PreconditionsKt.throwIllegalStateException("Cannot call seek() while inserting");
        }
        if (i == 0) {
            return;
        }
        int i2 = this.currentGroup + i;
        if (i2 >= this.parent && i2 <= this.currentGroupEnd) {
            z = true;
        }
        if (!z) {
            ComposerKt.composeImmediateRuntimeError("Cannot seek outside the current group (" + this.parent + '-' + this.currentGroupEnd + ')');
        }
        this.currentGroup = i2;
        int iDataIndex = dataIndex(groupIndexToAddress(i2), this.groups);
        this.currentSlot = iDataIndex;
        this.currentSlotEnd = iDataIndex;
    }

    public final GapAnchor anchor(int i) {
        ArrayList<GapAnchor> arrayList = this.anchors;
        int iSearch = SlotTableKt.search(arrayList, i, getSize$runtime());
        if (iSearch >= 0) {
            return arrayList.get(iSearch);
        }
        if (i > this.groupGapStart) {
            i = -(getSize$runtime() - i);
        }
        GapAnchor gapAnchor = new GapAnchor(i);
        arrayList.add(-(iSearch + 1), gapAnchor);
        return gapAnchor;
    }

    public final int anchorIndex(GapAnchor gapAnchor) {
        int location$runtime = gapAnchor.getLocation$runtime();
        return location$runtime < 0 ? getSize$runtime() + location$runtime : location$runtime;
    }

    public final void appendSlot(GapAnchor gapAnchor, Object obj) {
        if (!(this.insertCount == 0)) {
            ComposerKt.composeImmediateRuntimeError("Can only append a slot if not current inserting");
        }
        int i = this.currentSlot;
        int i2 = this.currentSlotEnd;
        int iAnchorIndex = anchorIndex(gapAnchor);
        int iDataIndex = dataIndex(groupIndexToAddress(iAnchorIndex + 1), this.groups);
        this.currentSlot = iDataIndex;
        this.currentSlotEnd = iDataIndex;
        insertSlots(1, iAnchorIndex);
        if (i >= iDataIndex) {
            i++;
            i2++;
        }
        this.slots[iDataIndex] = obj;
        this.currentSlot = i;
        this.currentSlotEnd = i2;
    }

    public final int auxIndex(int i, int[] iArr) {
        return Integer.bitCount(iArr[(i * 5) + 1] >> 29) + dataIndex(i, iArr);
    }

    public final void bashCurrentGroup() {
        this.groups[this.currentGroup * 5] = -3;
    }

    public final void beginInsert() {
        int i = this.insertCount;
        this.insertCount = i + 1;
        if (i == 0) {
            this.endStack.push((getCapacity() - this.groupGapLen) - this.currentGroupEnd);
        }
    }

    public final Object clear(int i) {
        int iDataIndexToDataAddress = dataIndexToDataAddress(i);
        Object[] objArr = this.slots;
        Object obj = objArr[iDataIndexToDataAddress];
        objArr[iDataIndexToDataAddress] = Composer.Companion.getEmpty();
        return obj;
    }

    public final void close(boolean z) {
        this.closed = true;
        if (z && this.startStack.tos == 0) {
            moveGroupGapTo(getSize$runtime());
            moveSlotGapTo(this.slots.length - this.slotsGapLen, this.groupGapStart);
            int i = this.slotsGapStart;
            ArraysKt___ArraysJvmKt.fill(this.slots, (Object) null, i, this.slotsGapLen + i);
            recalculateMarks();
        }
        this.table.close$runtime(this, this.groups, this.groupGapStart, this.slots, this.slotsGapStart, this.anchors, this.sourceInformationMap, this.calledByMap);
    }

    public final int dataIndex(int i, int[] iArr) {
        if (i >= getCapacity()) {
            return this.slots.length - this.slotsGapLen;
        }
        int i2 = iArr[(i * 5) + 4];
        return i2 < 0 ? (this.slots.length - this.slotsGapLen) + i2 + 1 : i2;
    }

    public final int dataIndexToDataAddress(int i) {
        return (this.slotsGapLen * (i < this.slotsGapStart ? 0 : 1)) + i;
    }

    public final void endGroup() {
        MutableObjectList mutableObjectList;
        boolean z = this.insertCount > 0;
        int i = this.currentGroup;
        int i2 = this.currentGroupEnd;
        int i3 = this.parent;
        int iGroupIndexToAddress = groupIndexToAddress(i3);
        int i4 = this.nodeCount;
        int i5 = i - i3;
        int i6 = iGroupIndexToAddress * 5;
        int i7 = i6 + 1;
        boolean z2 = (this.groups[i7] & 1073741824) != 0;
        if (z) {
            MutableIntObjectMap mutableIntObjectMap = this.deferredSlotWrites;
            if (mutableIntObjectMap != null && (mutableObjectList = (MutableObjectList) mutableIntObjectMap.get(i3)) != null) {
                Object[] objArr = mutableObjectList.content;
                int i8 = mutableObjectList._size;
                for (int i9 = 0; i9 < i8; i9++) {
                    Object obj = objArr[i9];
                    skip();
                    set(obj);
                }
            }
            int[] iArr = this.groups;
            iArr[i6 + 3] = i5;
            SlotTableKt.access$updateNodeCount(iGroupIndexToAddress, i4, iArr);
            int iPop = this.nodeCountStack.pop();
            if (z2) {
                i4 = 1;
            }
            this.nodeCount = iPop + i4;
            int iParent = parent(i3, this.groups);
            this.parent = iParent;
            int size$runtime = iParent < 0 ? getSize$runtime() : groupIndexToAddress(iParent + 1);
            int iDataIndex = size$runtime >= 0 ? dataIndex(size$runtime, this.groups) : 0;
            this.currentSlot = iDataIndex;
            this.currentSlotEnd = iDataIndex;
            return;
        }
        if (i != i2) {
            ComposerKt.composeImmediateRuntimeError("Expected to be at the end of a group");
        }
        int iAccess$groupSize = SlotTableKt.access$groupSize(iGroupIndexToAddress, this.groups);
        int[] iArr2 = this.groups;
        int i10 = iArr2[i7] & 67108863;
        iArr2[i6 + 3] = i5;
        SlotTableKt.access$updateNodeCount(iGroupIndexToAddress, i4, iArr2);
        int iPop2 = this.startStack.pop();
        this.currentGroupEnd = (getCapacity() - this.groupGapLen) - this.endStack.pop();
        this.parent = iPop2;
        int iParent2 = parent(i3, this.groups);
        int iPop3 = this.nodeCountStack.pop();
        this.nodeCount = iPop3;
        if (iParent2 == iPop2) {
            this.nodeCount = iPop3 + (z2 ? 0 : i4 - i10);
            return;
        }
        int i11 = i5 - iAccess$groupSize;
        int i12 = z2 ? 0 : i4 - i10;
        if (i11 != 0 || i12 != 0) {
            while (iParent2 != 0 && iParent2 != iPop2 && (i12 != 0 || i11 != 0)) {
                int iGroupIndexToAddress2 = groupIndexToAddress(iParent2);
                if (i11 != 0) {
                    this.groups[(iGroupIndexToAddress2 * 5) + 3] = SlotTableKt.access$groupSize(iGroupIndexToAddress2, this.groups) + i11;
                }
                if (i12 != 0) {
                    int[] iArr3 = this.groups;
                    SlotTableKt.access$updateNodeCount(iGroupIndexToAddress2, (iArr3[(iGroupIndexToAddress2 * 5) + 1] & 67108863) + i12, iArr3);
                }
                int[] iArr4 = this.groups;
                if ((iArr4[(iGroupIndexToAddress2 * 5) + 1] & 1073741824) != 0) {
                    i12 = 0;
                }
                iParent2 = parent(iParent2, iArr4);
            }
        }
        this.nodeCount += i12;
    }

    public final void endInsert() {
        if (this.insertCount <= 0) {
            PreconditionsKt.throwIllegalStateException("Unbalanced begin/end insert");
        }
        int i = this.insertCount - 1;
        this.insertCount = i;
        if (i == 0) {
            if (this.nodeCountStack.tos != this.startStack.tos) {
                ComposerKt.composeImmediateRuntimeError("startGroup/endGroup mismatch while inserting");
            }
            this.currentGroupEnd = (getCapacity() - this.groupGapLen) - this.endStack.pop();
        }
    }

    public final void ensureStarted(int i) {
        boolean z = false;
        if (!(this.insertCount <= 0)) {
            ComposerKt.composeImmediateRuntimeError("Cannot call ensureStarted() while inserting");
        }
        int i2 = this.parent;
        if (i2 != i) {
            if (i >= i2 && i < this.currentGroupEnd) {
                z = true;
            }
            if (!z) {
                ComposerKt.composeImmediateRuntimeError("Started group at " + i + " must be a subgroup of the group at " + i2);
            }
            int i3 = this.currentGroup;
            int i4 = this.currentSlot;
            int i5 = this.currentSlotEnd;
            this.currentGroup = i;
            startGroup();
            this.currentGroup = i3;
            this.currentSlot = i4;
            this.currentSlotEnd = i5;
        }
    }

    public final void fixParentAnchorsFor(int i, int i2, int i3) {
        if (i >= this.groupGapStart) {
            i = -((getSize$runtime() - i) + 2);
        }
        while (i3 < i2) {
            this.groups[(groupIndexToAddress(i3) * 5) + 2] = i;
            int iAccess$groupSize = SlotTableKt.access$groupSize(groupIndexToAddress(i3), this.groups) + i3;
            fixParentAnchorsFor(i3, iAccess$groupSize, i3 + 1);
            i3 = iAccess$groupSize;
        }
    }

    public final void forAllData(int i, Function2 function2) {
        int iDataIndex = dataIndex(groupIndexToAddress(groupSize(getCurrentGroup()) + getCurrentGroup()), this.groups);
        for (int iDataIndex2 = dataIndex(groupIndexToAddress(i), this.groups); iDataIndex2 < iDataIndex; iDataIndex2++) {
            function2.invoke(Integer.valueOf(iDataIndex2), this.slots[dataIndexToDataAddress(iDataIndex2)]);
        }
    }

    public final void forAllDataInRememberOrder(int i, Function2 function2) {
        int i2;
        int i3;
        int i4;
        int afterGroupIndex;
        Function2 function22 = function2;
        int iParent = parent(i, this.groups);
        int size$runtime = getSize$runtime();
        int iGroupSize = groupSize(i) + i;
        MutableIntSet mutableIntSetMutableIntSetOf = null;
        int i5 = i;
        MutableIntList mutableIntList = null;
        while (i5 < iGroupSize) {
            int iDataIndex = dataIndex(i5);
            int i6 = i5 + 1;
            int iDataIndex2 = dataIndex(i6);
            while (iDataIndex < iDataIndex2) {
                Object obj = this.slots[dataIndexToDataAddress(iDataIndex)];
                if (!(obj instanceof RememberObserverHolder) || (afterGroupIndex = GapComposerKt.asGapRememberObserverHolder((RememberObserverHolder) obj).getAfterGroupIndex()) < 0) {
                    i3 = iParent;
                    i4 = iGroupSize;
                    function22.invoke(Integer.valueOf(iDataIndex), obj);
                } else {
                    int iGroupSize2 = groupSize(i5) + i5;
                    int iAccess$groupSize = i6;
                    int i7 = 0;
                    while (iAccess$groupSize < iGroupSize2 && i7 < afterGroupIndex) {
                        int i8 = iParent;
                        int iGroupIndexToAddress = groupIndexToAddress(iAccess$groupSize);
                        int i9 = iGroupSize;
                        iAccess$groupSize += SlotTableKt.access$groupSize(iGroupIndexToAddress, this.groups);
                        if (iAccess$groupSize < iGroupSize2 && (this.groups[(iGroupIndexToAddress * 5) + 1] & 536870912) == 0) {
                            i7++;
                        }
                        iParent = i8;
                        iGroupSize = i9;
                    }
                    i3 = iParent;
                    i4 = iGroupSize;
                    if (mutableIntSetMutableIntSetOf == null) {
                        mutableIntSetMutableIntSetOf = IntSetKt.mutableIntSetOf();
                    }
                    if (mutableIntList == null) {
                        mutableIntList = new MutableIntList();
                    }
                    mutableIntSetMutableIntSetOf.add(iAccess$groupSize);
                    mutableIntList.add(iAccess$groupSize);
                    mutableIntList.add(iDataIndex);
                }
                iDataIndex++;
                iParent = i3;
                iGroupSize = i4;
            }
            int i10 = iParent;
            int i11 = iGroupSize;
            iParent = i6 < size$runtime ? parent(i6, this.groups) : -1;
            if (iParent != i5) {
                int iParent2 = i10;
                while (true) {
                    if (mutableIntList != null && mutableIntSetMutableIntSetOf != null && mutableIntSetMutableIntSetOf.remove(i5)) {
                        int i12 = mutableIntList._size;
                        int i13 = i12 / 2;
                        int i14 = 0;
                        int i15 = 0;
                        while (i14 < i13) {
                            int i16 = i14 * 2;
                            int i17 = mutableIntList.get(i16);
                            if (i17 == i5) {
                                int i18 = mutableIntList.get(i16 + 1);
                                function22.invoke(Integer.valueOf(i18), this.slots[dataIndexToDataAddress(i18)]);
                            } else if (i16 != i15) {
                                int i19 = i15 + 1;
                                mutableIntList.set(i15, i17);
                                i15 += 2;
                                mutableIntList.set(i19, mutableIntList.get(i16 + 1));
                            } else {
                                i15 += 2;
                            }
                            i14++;
                            function22 = function2;
                        }
                        if (i15 != i12) {
                            if (i15 < 0 || i15 > (i2 = mutableIntList._size) || i12 < 0 || i12 > i2) {
                                RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
                            }
                            if (i12 < i15) {
                                RuntimeHelpersKt.throwIllegalArgumentException("The end index must be < start index");
                            }
                            if (i12 != i15) {
                                int i20 = mutableIntList._size;
                                if (i12 < i20) {
                                    int[] iArr = mutableIntList.content;
                                    ArraysKt___ArraysJvmKt.copyInto(iArr, iArr, i15, i12, i20);
                                }
                                mutableIntList._size -= i12 - i15;
                            }
                        }
                    }
                    if (i5 == i || iParent2 == iParent) {
                        break;
                    }
                    i5 = iParent2;
                    iParent2 = parent(iParent2, this.groups);
                    function22 = function2;
                }
            }
            function22 = function2;
            i5 = i6;
            iGroupSize = i11;
        }
    }

    public final void forEachTailSlot(int i, int i2, Function2 function2) {
        int iSlotsStartIndex$runtime = slotsStartIndex$runtime(i);
        int iSlotsEndIndex$runtime = slotsEndIndex$runtime(i);
        for (int iMax = Math.max(iSlotsStartIndex$runtime, iSlotsEndIndex$runtime - i2); iMax < iSlotsEndIndex$runtime; iMax++) {
            function2.invoke(Integer.valueOf(iMax), this.slots[dataIndexToDataAddress(iMax)]);
        }
    }

    public final boolean getClosed() {
        return this.closed;
    }

    public final boolean getCollectingCalledInformation() {
        return this.calledByMap != null;
    }

    public final boolean getCollectingSourceInformation() {
        return this.sourceInformationMap != null;
    }

    public final int getCurrentGroup() {
        return this.currentGroup;
    }

    public final int getCurrentGroupEnd() {
        return this.currentGroupEnd;
    }

    public final int getParent() {
        return this.parent;
    }

    public final int getSize$runtime() {
        return getCapacity() - this.groupGapLen;
    }

    public final int getSlotsSize() {
        return this.slots.length - this.slotsGapLen;
    }

    public final SlotTable getTable$runtime() {
        return this.table;
    }

    public final Object groupAux(int i) {
        int iGroupIndexToAddress = groupIndexToAddress(i);
        int[] iArr = this.groups;
        return (iArr[(iGroupIndexToAddress * 5) + 1] & 268435456) != 0 ? this.slots[auxIndex(iGroupIndexToAddress, iArr)] : Composer.Companion.getEmpty();
    }

    public final int groupIndexToAddress(int i) {
        return (this.groupGapLen * (i < this.groupGapStart ? 0 : 1)) + i;
    }

    public final int groupKey(int i) {
        return this.groups[groupIndexToAddress(i) * 5];
    }

    public final Object groupObjectKey(int i) {
        int iGroupIndexToAddress = groupIndexToAddress(i);
        int[] iArr = this.groups;
        if ((iArr[(iGroupIndexToAddress * 5) + 1] & 536870912) != 0) {
            return this.slots[SlotTableKt.access$objectKeyIndex(iGroupIndexToAddress, iArr)];
        }
        return null;
    }

    public final int groupSize(int i) {
        return SlotTableKt.access$groupSize(groupIndexToAddress(i), this.groups);
    }

    public final int groupSlotIndex(int i) {
        MutableObjectList mutableObjectList;
        int iSlotsStartIndex$runtime = this.currentSlot - slotsStartIndex$runtime(i);
        MutableIntObjectMap mutableIntObjectMap = this.deferredSlotWrites;
        return iSlotsStartIndex$runtime + ((mutableIntObjectMap == null || (mutableObjectList = (MutableObjectList) mutableIntObjectMap.get(i)) == null) ? 0 : mutableObjectList.getSize());
    }

    public final Iterator<Object> groupSlots() {
        int iDataIndex = dataIndex(groupIndexToAddress(this.currentGroup), this.groups);
        int[] iArr = this.groups;
        int i = this.currentGroup;
        int iDataIndex2 = dataIndex(groupIndexToAddress(groupSize(i) + i), iArr);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$end = iDataIndex2;
        anonymousClass1.this$0 = this;
        anonymousClass1.current = iDataIndex;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final GapGroupSourceInformation groupSourceInformationFor(int i, String str) {
        HashMap<GapAnchor, GapGroupSourceInformation> map = this.sourceInformationMap;
        if (map == null) {
            return null;
        }
        GapAnchor gapAnchorAnchor = anchor(i);
        GapGroupSourceInformation gapGroupSourceInformation = map.get(gapAnchorAnchor);
        if (gapGroupSourceInformation == null) {
            gapGroupSourceInformation = new GapGroupSourceInformation(0, str, 0);
            if (str == null) {
                int iAccess$groupSize = i + 1;
                int i2 = this.currentGroup;
                while (iAccess$groupSize < i2) {
                    gapGroupSourceInformation.reportGroup(this, iAccess$groupSize);
                    iAccess$groupSize += SlotTableKt.access$groupSize(iAccess$groupSize, this.groups);
                }
            }
            map.put(gapAnchorAnchor, gapGroupSourceInformation);
        }
        return gapGroupSourceInformation;
    }

    public final boolean hasObjectKey(int i) {
        return (this.groups[(groupIndexToAddress(i) * 5) + 1] & 536870912) != 0;
    }

    public final boolean inGroup(GapAnchor gapAnchor, GapAnchor gapAnchor2) {
        int iAnchorIndex = anchorIndex(gapAnchor);
        int iAccess$groupSize = SlotTableKt.access$groupSize(iAnchorIndex, this.groups) + iAnchorIndex;
        int location$runtime = gapAnchor2.getLocation$runtime();
        return iAnchorIndex <= location$runtime && location$runtime < iAccess$groupSize;
    }

    public final boolean indexInGroup(int i, int i2) {
        int capacity;
        int iGroupSize;
        if (i2 == this.parent) {
            capacity = this.currentGroupEnd;
        } else {
            if (i2 > this.startStack.peekOr(0)) {
                iGroupSize = groupSize(i2);
            } else {
                IntStack intStack = this.startStack;
                int[] iArr = intStack.slots;
                int iMin = Math.min(iArr.length, intStack.tos);
                int i3 = 0;
                while (true) {
                    if (i3 >= iMin) {
                        i3 = -1;
                        break;
                    }
                    if (iArr[i3] == i2) {
                        break;
                    }
                    i3++;
                }
                if (i3 < 0) {
                    iGroupSize = groupSize(i2);
                } else {
                    capacity = (getCapacity() - this.groupGapLen) - this.endStack.slots[i3];
                }
            }
            capacity = iGroupSize + i2;
        }
        return i > i2 && i < capacity;
    }

    public final void insertAux(Object obj) {
        if (!(this.insertCount >= 0)) {
            ComposerKt.composeImmediateRuntimeError("Cannot insert auxiliary data when not inserting");
        }
        int i = this.parent;
        int iGroupIndexToAddress = groupIndexToAddress(i);
        int i2 = (iGroupIndexToAddress * 5) + 1;
        if ((this.groups[i2] & 268435456) != 0) {
            ComposerKt.composeImmediateRuntimeError("Group already has auxiliary data");
        }
        insertSlots(1, i);
        int iAuxIndex = auxIndex(iGroupIndexToAddress, this.groups);
        int iDataIndexToDataAddress = dataIndexToDataAddress(iAuxIndex);
        int i3 = this.currentSlot;
        if (i3 > iAuxIndex) {
            int i4 = i3 - iAuxIndex;
            if (!(i4 < 3)) {
                PreconditionsKt.throwIllegalStateException("Moving more than two slot not supported");
            }
            if (i4 > 1) {
                Object[] objArr = this.slots;
                objArr[iDataIndexToDataAddress + 2] = objArr[iDataIndexToDataAddress + 1];
            }
            Object[] objArr2 = this.slots;
            objArr2[iDataIndexToDataAddress + 1] = objArr2[iDataIndexToDataAddress];
        }
        int[] iArr = this.groups;
        iArr[i2] = iArr[i2] | 268435456;
        this.slots[iDataIndexToDataAddress] = obj;
        this.currentSlot++;
    }

    public final void insertGroups(int i) {
        if (i > 0) {
            int i2 = this.currentGroup;
            moveGroupGapTo(i2);
            int i3 = this.groupGapStart;
            int i4 = this.groupGapLen;
            int[] iArr = this.groups;
            int length = iArr.length / 5;
            int i5 = length - i4;
            if (i4 < i) {
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                int[] iArr2 = new int[iMax * 5];
                int i6 = iMax - i5;
                ArraysKt___ArraysJvmKt.copyInto(iArr, iArr2, 0, 0, i3 * 5);
                ArraysKt___ArraysJvmKt.copyInto(iArr, iArr2, (i3 + i6) * 5, (i4 + i3) * 5, length * 5);
                this.groups = iArr2;
                i4 = i6;
            }
            int i7 = this.currentGroupEnd;
            if (i7 >= i3) {
                this.currentGroupEnd = i7 + i;
            }
            int i8 = i3 + i;
            this.groupGapStart = i8;
            this.groupGapLen = i4 - i;
            int iDataIndexToDataAnchor = dataIndexToDataAnchor(i5 > 0 ? dataIndex(i2 + i) : 0, this.slotsGapOwner >= i3 ? this.slotsGapStart : 0, this.slotsGapLen, this.slots.length);
            for (int i9 = i3; i9 < i8; i9++) {
                this.groups[(i9 * 5) + 4] = iDataIndexToDataAnchor;
            }
            int i10 = this.slotsGapOwner;
            if (i10 >= i3) {
                this.slotsGapOwner = i10 + i;
            }
        }
    }

    public final void insertSlots(int i, int i2) {
        if (i > 0) {
            moveSlotGapTo(this.currentSlot, i2);
            int i3 = this.slotsGapStart;
            int i4 = this.slotsGapLen;
            if (i4 < i) {
                Object[] objArr = this.slots;
                int length = objArr.length;
                int i5 = length - i4;
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i6 = 0; i6 < iMax; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = iMax - i5;
                int i8 = i4 + i3;
                System.arraycopy(objArr, 0, objArr2, 0, i3);
                System.arraycopy(objArr, i8, objArr2, i3 + i7, length - i8);
                this.slots = objArr2;
                i4 = i7;
            }
            int i9 = this.currentSlotEnd;
            if (i9 >= i3) {
                this.currentSlotEnd = i9 + i;
            }
            this.slotsGapStart = i3 + i;
            this.slotsGapLen = i4 - i;
        }
    }

    public final boolean isNode() {
        int i = this.currentGroup;
        return i < this.currentGroupEnd && (this.groups[(groupIndexToAddress(i) * 5) + 1] & 1073741824) != 0;
    }

    public final boolean isValid(int i) {
        return groupIndexToAddress(i) * 5 < this.groups.length;
    }

    public final List<GapAnchor> moveFrom(SlotTable slotTable, int i, boolean z) {
        if (this.insertCount <= 0) {
            ComposerKt.composeImmediateRuntimeError("Check failed");
        }
        if (i != 0 || this.currentGroup != 0 || this.table.getGroupsSize() != 0 || SlotTableKt.access$groupSize(i, slotTable.getGroups()) != slotTable.getGroupsSize()) {
            SlotWriter slotWriterOpenWriter = slotTable.openWriter();
            try {
                Companion.getClass();
                List<GapAnchor> listMoveGroup = Companion.moveGroup(slotWriterOpenWriter, i, this, true, true, z);
                slotWriterOpenWriter.close(true);
                return listMoveGroup;
            } catch (Throwable th) {
                slotWriterOpenWriter.close(false);
                throw th;
            }
        }
        int[] iArr = this.groups;
        Object[] objArr = this.slots;
        ArrayList<GapAnchor> arrayList = this.anchors;
        HashMap<GapAnchor, GapGroupSourceInformation> map = this.sourceInformationMap;
        MutableIntObjectMap mutableIntObjectMap = this.calledByMap;
        int[] groups = slotTable.getGroups();
        int groupsSize = slotTable.getGroupsSize();
        Object[] objArrM2639getSlots = slotTable.m2639getSlots();
        int slotsSize = slotTable.getSlotsSize();
        HashMap<GapAnchor, GapGroupSourceInformation> sourceInformationMap$runtime = slotTable.getSourceInformationMap$runtime();
        MutableIntObjectMap calledByMap$runtime = slotTable.getCalledByMap$runtime();
        this.groups = groups;
        this.slots = objArrM2639getSlots;
        this.anchors = slotTable.getAnchors$runtime();
        this.groupGapStart = groupsSize;
        this.groupGapLen = (groups.length / 5) - groupsSize;
        this.slotsGapStart = slotsSize;
        this.slotsGapLen = objArrM2639getSlots.length - slotsSize;
        this.slotsGapOwner = groupsSize;
        this.sourceInformationMap = sourceInformationMap$runtime;
        this.calledByMap = calledByMap$runtime;
        slotTable.setTo$runtime(iArr, 0, objArr, 0, arrayList, map, mutableIntObjectMap);
        return this.anchors;
    }

    public final void moveGroup(int i) {
        int[] iArr;
        GapAnchor gapAnchor;
        int iAnchorIndex;
        if (this.insertCount != 0) {
            ComposerKt.composeImmediateRuntimeError("Cannot move a group while inserting");
        }
        if (i < 0) {
            ComposerKt.composeImmediateRuntimeError("Parameter offset is out of bounds");
        }
        if (i == 0) {
            return;
        }
        int i2 = this.currentGroup;
        int i3 = this.parent;
        int i4 = this.currentGroupEnd;
        int i5 = i;
        int iAccess$groupSize = i2;
        while (true) {
            iArr = this.groups;
            if (i5 <= 0) {
                break;
            }
            iAccess$groupSize += SlotTableKt.access$groupSize(groupIndexToAddress(iAccess$groupSize), iArr);
            if (iAccess$groupSize > i4) {
                ComposerKt.composeImmediateRuntimeError("Parameter offset is out of bounds");
            }
            i5--;
        }
        int iAccess$groupSize2 = SlotTableKt.access$groupSize(groupIndexToAddress(iAccess$groupSize), iArr);
        int iDataIndex = dataIndex(groupIndexToAddress(this.currentGroup), this.groups);
        int iDataIndex2 = dataIndex(groupIndexToAddress(iAccess$groupSize), this.groups);
        int i6 = iAccess$groupSize + iAccess$groupSize2;
        int iDataIndex3 = dataIndex(groupIndexToAddress(i6), this.groups);
        int i7 = iDataIndex3 - iDataIndex2;
        insertSlots(i7, Math.max(this.currentGroup - 1, 0));
        insertGroups(iAccess$groupSize2);
        int[] iArr2 = this.groups;
        int iGroupIndexToAddress = groupIndexToAddress(i6) * 5;
        ArraysKt___ArraysJvmKt.copyInto(iArr2, iArr2, groupIndexToAddress(i2) * 5, iGroupIndexToAddress, (iAccess$groupSize2 * 5) + iGroupIndexToAddress);
        if (i7 > 0) {
            Object[] objArr = this.slots;
            int iDataIndexToDataAddress = dataIndexToDataAddress(iDataIndex2 + i7);
            System.arraycopy(objArr, iDataIndexToDataAddress, objArr, iDataIndex, dataIndexToDataAddress(iDataIndex3 + i7) - iDataIndexToDataAddress);
        }
        int i8 = iDataIndex2 + i7;
        int i9 = i8 - iDataIndex;
        int i10 = this.slotsGapStart;
        int i11 = this.slotsGapLen;
        int length = this.slots.length;
        int i12 = this.slotsGapOwner;
        int i13 = i2 + iAccess$groupSize2;
        int i14 = i2;
        while (i14 < i13) {
            int iGroupIndexToAddress2 = groupIndexToAddress(i14);
            int i15 = i9;
            int iDataIndex4 = dataIndex(iGroupIndexToAddress2, iArr2) - i15;
            int i16 = i10;
            if (i12 < iGroupIndexToAddress2) {
                i10 = 0;
            }
            int[] iArr3 = iArr2;
            iArr3[(iGroupIndexToAddress2 * 5) + 4] = dataIndexToDataAnchor(dataIndexToDataAnchor(iDataIndex4, i10, i11, length), this.slotsGapStart, this.slotsGapLen, this.slots.length);
            i14++;
            i10 = i16;
            i9 = i15;
            iArr2 = iArr3;
        }
        int i17 = i6 + iAccess$groupSize2;
        int size$runtime = getSize$runtime();
        int iAccess$locationOf = SlotTableKt.access$locationOf(this.anchors, i6, size$runtime);
        ArrayList arrayList = new ArrayList();
        if (iAccess$locationOf >= 0) {
            while (iAccess$locationOf < this.anchors.size() && (iAnchorIndex = anchorIndex((gapAnchor = this.anchors.get(iAccess$locationOf)))) >= i6 && iAnchorIndex < i17) {
                arrayList.add(gapAnchor);
                this.anchors.remove(iAccess$locationOf);
            }
        }
        int i18 = i2 - i6;
        int size = arrayList.size();
        for (int i19 = 0; i19 < size; i19++) {
            GapAnchor gapAnchor2 = (GapAnchor) arrayList.get(i19);
            int iAnchorIndex2 = anchorIndex(gapAnchor2) + i18;
            if (iAnchorIndex2 >= this.groupGapStart) {
                gapAnchor2.setLocation$runtime(-(size$runtime - iAnchorIndex2));
            } else {
                gapAnchor2.setLocation$runtime(iAnchorIndex2);
            }
            this.anchors.add(SlotTableKt.access$locationOf(this.anchors, iAnchorIndex2, size$runtime), gapAnchor2);
        }
        if (removeGroups(i6, iAccess$groupSize2)) {
            ComposerKt.composeImmediateRuntimeError("Unexpectedly removed anchors");
        }
        fixParentAnchorsFor(i3, this.currentGroupEnd, i2);
        if (i7 > 0) {
            removeSlots(i8, i7, i6 - 1);
        }
    }

    public final void moveGroupGapTo(int i) {
        GapAnchor gapAnchor;
        int location$runtime;
        GapAnchor gapAnchor2;
        int location$runtime2;
        int i2;
        int i3 = this.groupGapLen;
        int i4 = this.groupGapStart;
        if (i4 != i) {
            if (!this.anchors.isEmpty()) {
                int capacity = getCapacity() - this.groupGapLen;
                ArrayList<GapAnchor> arrayList = this.anchors;
                if (i4 < i) {
                    for (int iAccess$locationOf = SlotTableKt.access$locationOf(arrayList, i4, capacity); iAccess$locationOf < this.anchors.size() && (location$runtime2 = (gapAnchor2 = this.anchors.get(iAccess$locationOf)).getLocation$runtime()) < 0 && (i2 = location$runtime2 + capacity) < i; iAccess$locationOf++) {
                        gapAnchor2.setLocation$runtime(i2);
                    }
                } else {
                    for (int iAccess$locationOf2 = SlotTableKt.access$locationOf(arrayList, i, capacity); iAccess$locationOf2 < this.anchors.size() && (location$runtime = (gapAnchor = this.anchors.get(iAccess$locationOf2)).getLocation$runtime()) >= 0; iAccess$locationOf2++) {
                        gapAnchor.setLocation$runtime(-(capacity - location$runtime));
                    }
                }
            }
            if (i3 > 0) {
                int[] iArr = this.groups;
                int i5 = i * 5;
                int i6 = i3 * 5;
                int i7 = i4 * 5;
                if (i < i4) {
                    ArraysKt___ArraysJvmKt.copyInto(iArr, iArr, i6 + i5, i5, i7);
                } else {
                    ArraysKt___ArraysJvmKt.copyInto(iArr, iArr, i7, i7 + i6, i5 + i6);
                }
            }
            if (i < i4) {
                i4 = i + i3;
            }
            int capacity2 = getCapacity();
            if (i4 >= capacity2) {
                ComposerKt.composeImmediateRuntimeError("Check failed");
            }
            while (i4 < capacity2) {
                int i8 = (i4 * 5) + 2;
                int i9 = this.groups[i8];
                int size$runtime = i9 > -2 ? i9 : (getSize$runtime() + i9) - (-2);
                if (size$runtime >= i) {
                    size$runtime = -((getSize$runtime() - size$runtime) - (-2));
                }
                if (size$runtime != i9) {
                    this.groups[i8] = size$runtime;
                }
                i4++;
                if (i4 == i) {
                    i4 += i3;
                }
            }
        }
        this.groupGapStart = i;
    }

    public final List<GapAnchor> moveIntoGroupFrom(int i, SlotTable slotTable, int i2) {
        if (this.insertCount > 0 || groupSize(this.currentGroup + i) != 1) {
            ComposerKt.composeImmediateRuntimeError("Check failed");
        }
        int i3 = this.currentGroup;
        int i4 = this.currentSlot;
        int i5 = this.currentSlotEnd;
        advanceBy(i);
        startGroup();
        beginInsert();
        SlotWriter slotWriterOpenWriter = slotTable.openWriter();
        try {
            Companion.getClass();
            List<GapAnchor> listMoveGroup = Companion.moveGroup(slotWriterOpenWriter, i2, this, false, true, true);
            slotWriterOpenWriter.close(true);
            endInsert();
            endGroup();
            this.currentGroup = i3;
            this.currentSlot = i4;
            this.currentSlotEnd = i5;
            return listMoveGroup;
        } catch (Throwable th) {
            slotWriterOpenWriter.close(false);
            throw th;
        }
    }

    public final void moveSlotGapTo(int i, int i2) {
        int i3 = this.slotsGapLen;
        int i4 = this.slotsGapStart;
        int i5 = this.slotsGapOwner;
        if (i4 != i) {
            Object[] objArr = this.slots;
            if (i < i4) {
                System.arraycopy(objArr, i, objArr, i + i3, i4 - i);
            } else {
                int i6 = i4 + i3;
                System.arraycopy(objArr, i6, objArr, i4, (i + i3) - i6);
            }
        }
        int iMin = Math.min(i2 + 1, getSize$runtime());
        if (i5 != iMin) {
            int length = this.slots.length - i3;
            if (iMin < i5) {
                int iGroupIndexToAddress = groupIndexToAddress(iMin);
                int iGroupIndexToAddress2 = groupIndexToAddress(i5);
                int i7 = this.groupGapStart;
                while (iGroupIndexToAddress < iGroupIndexToAddress2) {
                    int i8 = (iGroupIndexToAddress * 5) + 4;
                    int i9 = this.groups[i8];
                    if (!(i9 >= 0)) {
                        ComposerKt.composeImmediateRuntimeError("Unexpected anchor value, expected a positive anchor");
                    }
                    this.groups[i8] = -((length - i9) + 1);
                    iGroupIndexToAddress++;
                    if (iGroupIndexToAddress == i7) {
                        iGroupIndexToAddress += this.groupGapLen;
                    }
                }
            } else {
                int iGroupIndexToAddress3 = groupIndexToAddress(i5);
                int iGroupIndexToAddress4 = groupIndexToAddress(iMin);
                while (iGroupIndexToAddress3 < iGroupIndexToAddress4) {
                    int i10 = (iGroupIndexToAddress3 * 5) + 4;
                    int i11 = this.groups[i10];
                    if (!(i11 < 0)) {
                        ComposerKt.composeImmediateRuntimeError("Unexpected anchor value, expected a negative anchor");
                    }
                    this.groups[i10] = i11 + length + 1;
                    iGroupIndexToAddress3++;
                    if (iGroupIndexToAddress3 == this.groupGapStart) {
                        iGroupIndexToAddress3 += this.groupGapLen;
                    }
                }
            }
            this.slotsGapOwner = iMin;
        }
        this.slotsGapStart = i;
    }

    public final List<GapAnchor> moveTo(GapAnchor gapAnchor, int i, SlotWriter slotWriter) {
        if (slotWriter.insertCount <= 0) {
            ComposerKt.composeImmediateRuntimeError("Check failed");
        }
        if (this.insertCount != 0) {
            ComposerKt.composeImmediateRuntimeError("Check failed");
        }
        if (!gapAnchor.getValid()) {
            ComposerKt.composeImmediateRuntimeError("Check failed");
        }
        int iAnchorIndex = anchorIndex(gapAnchor) + i;
        int i2 = this.currentGroup;
        if (i2 > iAnchorIndex || iAnchorIndex >= this.currentGroupEnd) {
            ComposerKt.composeImmediateRuntimeError("Check failed");
        }
        int iParent = parent(iAnchorIndex, this.groups);
        int iGroupSize = groupSize(iAnchorIndex);
        int iNodeCount = isNode(iAnchorIndex) ? 1 : nodeCount(iAnchorIndex);
        Companion.getClass();
        List<GapAnchor> listMoveGroup = Companion.moveGroup(this, iAnchorIndex, slotWriter, false, false, true);
        updateContainsMark(iParent);
        boolean z = iNodeCount > 0;
        while (iParent >= i2) {
            int iGroupIndexToAddress = groupIndexToAddress(iParent);
            int[] iArr = this.groups;
            int i3 = iGroupIndexToAddress * 5;
            iArr[i3 + 3] = SlotTableKt.access$groupSize(iGroupIndexToAddress, iArr) - iGroupSize;
            if (z) {
                int[] iArr2 = this.groups;
                int i4 = iArr2[i3 + 1];
                if ((1073741824 & i4) != 0) {
                    z = false;
                } else {
                    SlotTableKt.access$updateNodeCount(iGroupIndexToAddress, (i4 & 67108863) - iNodeCount, iArr2);
                }
            }
            iParent = parent(iParent, this.groups);
        }
        if (z) {
            if (this.nodeCount < iNodeCount) {
                ComposerKt.composeImmediateRuntimeError("Check failed");
            }
            this.nodeCount -= iNodeCount;
        }
        return listMoveGroup;
    }

    public final Object node(int i) {
        int iGroupIndexToAddress = groupIndexToAddress(i);
        int[] iArr = this.groups;
        if ((iArr[(iGroupIndexToAddress * 5) + 1] & 1073741824) != 0) {
            return this.slots[dataIndexToDataAddress(dataIndex(iGroupIndexToAddress, iArr))];
        }
        return null;
    }

    public final int nodeCount(int i) {
        return this.groups[(groupIndexToAddress(i) * 5) + 1] & 67108863;
    }

    public final int parent(int i, int[] iArr) {
        int i2 = iArr[(groupIndexToAddress(i) * 5) + 2];
        return i2 > -2 ? i2 : (getSize$runtime() + i2) - (-2);
    }

    public final void recalculateMarks() {
        int i;
        MutableIntList mutableIntList = this.pendingRecalculateMarks;
        if (mutableIntList != null) {
            while (mutableIntList._size != 0) {
                int iM2638takeMaximpl = PrioritySet.m2638takeMaximpl(mutableIntList);
                int iGroupIndexToAddress = groupIndexToAddress(iM2638takeMaximpl);
                int iGroupSize = iM2638takeMaximpl + 1;
                int iGroupSize2 = groupSize(iM2638takeMaximpl) + iM2638takeMaximpl;
                while (true) {
                    if (iGroupSize >= iGroupSize2) {
                        i = 0;
                        break;
                    } else {
                        if ((this.groups[(groupIndexToAddress(iGroupSize) * 5) + 1] & 201326592) != 0) {
                            i = 1;
                            break;
                        }
                        iGroupSize += groupSize(iGroupSize);
                    }
                }
                int[] iArr = this.groups;
                int i2 = (iGroupIndexToAddress * 5) + 1;
                int i3 = iArr[i2];
                if (((67108864 & i3) != 0 ? 1 : 0) != i) {
                    iArr[i2] = (i << 26) | ((-67108865) & i3);
                    int iParent = parent(iM2638takeMaximpl, iArr);
                    if (iParent >= 0) {
                        PrioritySet.m2636addimpl(mutableIntList, iParent);
                    }
                }
            }
        }
    }

    public final void recordGroupSourceInformation(String str) {
        if (this.insertCount > 0) {
            groupSourceInformationFor(this.parent, str);
        }
    }

    public final void recordGrouplessCallSourceInformationEnd() {
        GapGroupSourceInformation gapGroupSourceInformationGroupSourceInformationFor;
        if (this.insertCount <= 0 || (gapGroupSourceInformationGroupSourceInformationFor = groupSourceInformationFor(this.parent, null)) == null) {
            return;
        }
        int currentGroupSlotIndex = getCurrentGroupSlotIndex();
        GapGroupSourceInformation gapGroupSourceInformationOpenInformation = gapGroupSourceInformationGroupSourceInformationFor.openInformation();
        gapGroupSourceInformationOpenInformation.setClosed(true);
        gapGroupSourceInformationOpenInformation.setDataEndOffset(currentGroupSlotIndex);
    }

    public final void recordGrouplessCallSourceInformationStart(int i, String str) {
        if (this.insertCount > 0) {
            MutableIntObjectMap mutableIntObjectMap = this.calledByMap;
            if (mutableIntObjectMap != null) {
                int iGroupKey = groupKey(this.parent);
                MutableIntSet mutableIntSet = (MutableIntSet) mutableIntObjectMap.get(i);
                if (mutableIntSet == null) {
                    mutableIntSet = new MutableIntSet();
                    mutableIntObjectMap.set(i, mutableIntSet);
                }
                mutableIntSet.add(iGroupKey);
            }
            GapGroupSourceInformation gapGroupSourceInformationGroupSourceInformationFor = groupSourceInformationFor(this.parent, null);
            if (gapGroupSourceInformationGroupSourceInformationFor != null) {
                gapGroupSourceInformationGroupSourceInformationFor.startGrouplessCall(i, str, getCurrentGroupSlotIndex());
            }
        }
    }

    public final boolean removeGroup() {
        GapAnchor gapAnchorTryAnchor$runtime;
        if (!(this.insertCount == 0)) {
            ComposerKt.composeImmediateRuntimeError("Cannot remove group while inserting");
        }
        int i = this.currentGroup;
        int i2 = this.currentSlot;
        int iDataIndex = dataIndex(groupIndexToAddress(i), this.groups);
        int iSkipGroup = skipGroup();
        GapGroupSourceInformation gapGroupSourceInformationSourceInformationOf$runtime = sourceInformationOf$runtime(this.parent);
        if (gapGroupSourceInformationSourceInformationOf$runtime != null && (gapAnchorTryAnchor$runtime = tryAnchor$runtime(i)) != null) {
            gapGroupSourceInformationSourceInformationOf$runtime.removeAnchor(gapAnchorTryAnchor$runtime);
        }
        MutableIntList mutableIntList = this.pendingRecalculateMarks;
        if (mutableIntList != null) {
            while (true) {
                int i3 = mutableIntList._size;
                if (i3 != 0) {
                    if (i3 == 0) {
                        RuntimeHelpersKt.throwNoSuchElementException("IntList is empty.");
                    }
                    if (mutableIntList.content[0] < i) {
                        break;
                    }
                    PrioritySet.m2638takeMaximpl(mutableIntList);
                } else {
                    break;
                }
            }
        }
        boolean zRemoveGroups = removeGroups(i, this.currentGroup - i);
        removeSlots(iDataIndex, this.currentSlot - iDataIndex, i - 1);
        this.currentGroup = i;
        this.currentSlot = i2;
        this.nodeCount -= iSkipGroup;
        return zRemoveGroups;
    }

    public final boolean removeGroups(int i, int i2) {
        if (i2 > 0) {
            ArrayList<GapAnchor> arrayList = this.anchors;
            moveGroupGapTo(i);
            if (!arrayList.isEmpty()) {
                HashMap<GapAnchor, GapGroupSourceInformation> map = this.sourceInformationMap;
                int i3 = i + i2;
                int iAccess$locationOf = SlotTableKt.access$locationOf(this.anchors, i3, getCapacity() - this.groupGapLen);
                if (iAccess$locationOf >= this.anchors.size()) {
                    iAccess$locationOf--;
                }
                int i4 = iAccess$locationOf + 1;
                int i5 = 0;
                while (iAccess$locationOf >= 0) {
                    GapAnchor gapAnchor = this.anchors.get(iAccess$locationOf);
                    int iAnchorIndex = anchorIndex(gapAnchor);
                    if (iAnchorIndex < i) {
                        break;
                    }
                    if (iAnchorIndex < i3) {
                        gapAnchor.setLocation$runtime(Integer.MIN_VALUE);
                        if (map != null) {
                            map.remove(gapAnchor);
                        }
                        if (i5 == 0) {
                            i5 = iAccess$locationOf + 1;
                        }
                        i4 = iAccess$locationOf;
                    }
                    iAccess$locationOf--;
                }
                z = i4 < i5;
                if (z) {
                    this.anchors.subList(i4, i5).clear();
                }
            }
            this.groupGapStart = i;
            this.groupGapLen += i2;
            int i6 = this.slotsGapOwner;
            if (i6 > i) {
                this.slotsGapOwner = Math.max(i, i6 - i2);
            }
            int i7 = this.currentGroupEnd;
            if (i7 >= this.groupGapStart) {
                this.currentGroupEnd = i7 - i2;
            }
            int i8 = this.parent;
            if (i8 >= 0 && (this.groups[(groupIndexToAddress(i8) * 5) + 1] & 67108864) != 0) {
                updateContainsMark(i8);
            }
        }
        return z;
    }

    public final void removeSlots(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.slotsGapLen;
            int i5 = i + i2;
            moveSlotGapTo(i5, i3);
            this.slotsGapStart = i;
            this.slotsGapLen = i4 + i2;
            ArraysKt___ArraysJvmKt.fill(this.slots, (Object) null, i, i5);
            int i6 = this.currentSlotEnd;
            if (i6 >= i) {
                this.currentSlotEnd = i6 - i2;
            }
        }
    }

    public final void reset() {
        if (this.insertCount != 0) {
            ComposerKt.composeImmediateRuntimeError("Cannot reset when inserting");
        }
        recalculateMarks();
        this.currentGroup = 0;
        this.currentGroupEnd = getCapacity() - this.groupGapLen;
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
        this.nodeCount = 0;
    }

    public final void seek(GapAnchor gapAnchor) {
        advanceBy(gapAnchor.toIndexFor(this) - this.currentGroup);
    }

    public final Object set(int i, int i2, Object obj) {
        int iSlotIndex = slotIndex(groupIndexToAddress(i), this.groups);
        int iDataIndex = dataIndex(groupIndexToAddress(i + 1), this.groups);
        int i3 = iSlotIndex + i2;
        if (i3 < iSlotIndex || i3 >= iDataIndex) {
            ComposerKt.composeImmediateRuntimeError("Write to an invalid slot index " + i2 + " for group " + i);
        }
        int iDataIndexToDataAddress = dataIndexToDataAddress(i3);
        Object[] objArr = this.slots;
        Object obj2 = objArr[iDataIndexToDataAddress];
        objArr[iDataIndexToDataAddress] = obj;
        return obj2;
    }

    public final Object skip() {
        if (this.insertCount > 0) {
            insertSlots(1, this.parent);
        }
        Object[] objArr = this.slots;
        int i = this.currentSlot;
        this.currentSlot = i + 1;
        return objArr[dataIndexToDataAddress(i)];
    }

    public final int skipGroup() {
        int iGroupIndexToAddress = groupIndexToAddress(this.currentGroup);
        int iAccess$groupSize = SlotTableKt.access$groupSize(iGroupIndexToAddress, this.groups) + this.currentGroup;
        this.currentGroup = iAccess$groupSize;
        this.currentSlot = dataIndex(groupIndexToAddress(iAccess$groupSize), this.groups);
        int i = this.groups[(iGroupIndexToAddress * 5) + 1];
        if ((1073741824 & i) != 0) {
            return 1;
        }
        return i & 67108863;
    }

    public final void skipToGroupEnd() {
        int i = this.currentGroupEnd;
        this.currentGroup = i;
        this.currentSlot = dataIndex(groupIndexToAddress(i), this.groups);
    }

    public final Object slot(int i, int i2) {
        int iSlotIndex = slotIndex(groupIndexToAddress(i), this.groups);
        int iDataIndex = dataIndex(groupIndexToAddress(i + 1), this.groups);
        int i3 = i2 + iSlotIndex;
        if (iSlotIndex > i3 || i3 >= iDataIndex) {
            return Composer.Companion.getEmpty();
        }
        return this.slots[dataIndexToDataAddress(i3)];
    }

    public final int slotIndex(int i, int[] iArr) {
        if (i >= getCapacity()) {
            return this.slots.length - this.slotsGapLen;
        }
        int iAccess$slotAnchor = SlotTableKt.access$slotAnchor(i, iArr);
        return iAccess$slotAnchor < 0 ? (this.slots.length - this.slotsGapLen) + iAccess$slotAnchor + 1 : iAccess$slotAnchor;
    }

    public final int slotsEndAllIndex$runtime(int i) {
        return dataIndex(groupIndexToAddress(groupSize(i) + i), this.groups);
    }

    public final int slotsEndIndex$runtime(int i) {
        return dataIndex(groupIndexToAddress(i + 1), this.groups);
    }

    public final int slotsStartIndex$runtime(int i) {
        return slotIndex(groupIndexToAddress(i), this.groups);
    }

    public final GapGroupSourceInformation sourceInformationOf$runtime(int i) {
        GapAnchor gapAnchorTryAnchor$runtime;
        HashMap<GapAnchor, GapGroupSourceInformation> map = this.sourceInformationMap;
        if (map == null || (gapAnchorTryAnchor$runtime = tryAnchor$runtime(i)) == null) {
            return null;
        }
        return map.get(gapAnchorTryAnchor$runtime);
    }

    public final void startData(int i, Object obj) {
        startGroup(i, Composer.Companion.getEmpty(), obj, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void startGroup(int i, Object obj, Object obj2, boolean z) {
        int i2;
        GapGroupSourceInformation gapGroupSourceInformationSourceInformationOf$runtime;
        int i3 = this.parent;
        Object[] objArr = this.insertCount > 0;
        this.nodeCountStack.push(this.nodeCount);
        if (objArr == true) {
            int i4 = this.currentGroup;
            int iDataIndex = dataIndex(groupIndexToAddress(i4), this.groups);
            insertGroups(1);
            this.currentSlot = iDataIndex;
            this.currentSlotEnd = iDataIndex;
            int iGroupIndexToAddress = groupIndexToAddress(i4);
            Composer.Companion companion = Composer.Companion;
            int i5 = obj != companion.getEmpty() ? 1 : 0;
            int i6 = (z || obj2 == companion.getEmpty()) ? 0 : 1;
            int iDataIndexToDataAnchor = dataIndexToDataAnchor(iDataIndex, this.slotsGapStart, this.slotsGapLen, this.slots.length);
            if (iDataIndexToDataAnchor >= 0 && this.slotsGapOwner < i4) {
                iDataIndexToDataAnchor = -(((this.slots.length - this.slotsGapLen) - iDataIndexToDataAnchor) + 1);
            }
            int[] iArr = this.groups;
            int i7 = this.parent;
            int i8 = iGroupIndexToAddress * 5;
            iArr[i8] = i;
            iArr[i8 + 1] = ((z ? 1 : 0) << 30) | (i5 << 29) | (i6 << 28);
            iArr[i8 + 2] = i7;
            iArr[i8 + 3] = 0;
            iArr[i8 + 4] = iDataIndexToDataAnchor;
            int i9 = (z ? 1 : 0) + i5 + i6;
            if (i9 > 0) {
                insertSlots(i9, i4);
                Object[] objArr2 = this.slots;
                int i10 = this.currentSlot;
                if (z) {
                    objArr2[i10] = obj2;
                    i10++;
                }
                if (i5 != 0) {
                    objArr2[i10] = obj;
                    i10++;
                }
                if (i6 != 0) {
                    objArr2[i10] = obj2;
                    i10++;
                }
                this.currentSlot = i10;
            }
            this.nodeCount = 0;
            i2 = i4 + 1;
            this.parent = i4;
            this.currentGroup = i2;
            if (i3 >= 0 && (gapGroupSourceInformationSourceInformationOf$runtime = sourceInformationOf$runtime(i3)) != null) {
                gapGroupSourceInformationSourceInformationOf$runtime.reportGroup(this, i4);
            }
        } else {
            this.startStack.push(i3);
            this.endStack.push((getCapacity() - this.groupGapLen) - this.currentGroupEnd);
            int i11 = this.currentGroup;
            int iGroupIndexToAddress2 = groupIndexToAddress(i11);
            if (!Intrinsics.areEqual(obj2, Composer.Companion.getEmpty())) {
                if (z) {
                    updateNode(obj2);
                } else {
                    updateAux(obj2);
                }
            }
            this.currentSlot = slotIndex(iGroupIndexToAddress2, this.groups);
            this.currentSlotEnd = dataIndex(groupIndexToAddress(this.currentGroup + 1), this.groups);
            int[] iArr2 = this.groups;
            int i12 = iGroupIndexToAddress2 * 5;
            this.nodeCount = iArr2[i12 + 1] & 67108863;
            this.parent = i11;
            this.currentGroup = i11 + 1;
            i2 = i11 + iArr2[i12 + 3];
        }
        this.currentGroupEnd = i2;
    }

    public final void startNode(int i, Object obj) {
        startGroup(i, obj, Composer.Companion.getEmpty(), true);
    }

    public final String toDebugString() {
        StringBuilder sb = new StringBuilder();
        sb.append(toString());
        sb.append('\n');
        sb.append("  parent:    " + this.parent);
        sb.append('\n');
        sb.append("  current:   " + this.currentGroup);
        sb.append('\n');
        sb.append("  group gap: " + this.groupGapStart + '-' + (this.groupGapStart + this.groupGapLen) + '(' + this.groupGapLen + ')');
        sb.append('\n');
        sb.append("  slots gap: " + this.slotsGapStart + '-' + (this.slotsGapStart + this.slotsGapLen) + '(' + this.slotsGapLen + ')');
        sb.append('\n');
        StringBuilder sb2 = new StringBuilder("  gap owner: ");
        sb2.append(this.slotsGapOwner);
        sb.append(sb2.toString());
        sb.append('\n');
        int size$runtime = getSize$runtime();
        int i = 0;
        while (i < size$runtime) {
            int iGroupIndexToAddress = groupIndexToAddress(i);
            sb.append("Group(");
            if (i < 10) {
                sb.append(' ');
            }
            if (i < 100) {
                sb.append(' ');
            }
            if (i < 1000) {
                sb.append(' ');
            }
            sb.append(i);
            if (iGroupIndexToAddress != i) {
                sb.append("(");
                sb.append(iGroupIndexToAddress);
                sb.append(")");
            }
            sb.append('#');
            sb.append(SlotTableKt.access$groupSize(iGroupIndexToAddress, this.groups));
            sb.append('^');
            int i2 = iGroupIndexToAddress * 5;
            int i3 = i2 + 2;
            int size$runtime2 = this.groups[i3];
            if (size$runtime2 <= -2) {
                size$runtime2 = getSize$runtime() + size$runtime2 + 2;
            }
            sb.append(size$runtime2);
            sb.append(": key=");
            sb.append(this.groups[i2]);
            sb.append(", nodes=");
            int i4 = i2 + 1;
            sb.append(this.groups[i4] & 67108863);
            sb.append(", dataAnchor=");
            sb.append(this.groups[i2 + 4]);
            sb.append(", parentAnchor=");
            sb.append(this.groups[i3]);
            int[] iArr = this.groups;
            if ((iArr[i4] & 1073741824) != 0) {
                sb.append(", node=".concat(SlotTableKt.access$summarize(String.valueOf(this.slots[dataIndexToDataAddress(dataIndex(iGroupIndexToAddress, iArr))]))));
            }
            int iSlotIndex = slotIndex(iGroupIndexToAddress, this.groups);
            i++;
            int iDataIndex = dataIndex(groupIndexToAddress(i), this.groups);
            if (iDataIndex > iSlotIndex) {
                sb.append(", [");
                for (int i5 = iSlotIndex; i5 < iDataIndex; i5++) {
                    if (i5 != iSlotIndex) {
                        sb.append(", ");
                    }
                    sb.append(SlotTableKt.access$summarize(String.valueOf(this.slots[dataIndexToDataAddress(i5)])));
                }
                sb.append(']');
            }
            sb.append(")\n");
        }
        return sb.toString();
    }

    public String toString() {
        return "SlotWriter(current = " + this.currentGroup + " end=" + this.currentGroupEnd + " size = " + getSize$runtime() + " gap=" + this.groupGapStart + '-' + (this.groupGapStart + this.groupGapLen) + ')';
    }

    public final void traverseGroupAndChildren(int i, Function1 function1, Function1 function12) {
        int iParent = parent(i, this.groups);
        int size$runtime = getSize$runtime();
        int iGroupSize = groupSize(i) + i;
        int i2 = i;
        while (i2 < iGroupSize) {
            function1.invoke(Integer.valueOf(i2));
            int i3 = i2 + 1;
            int iParent2 = i3 < size$runtime ? parent(i3, this.groups) : -1;
            if (iParent2 != i2) {
                while (true) {
                    function12.invoke(Integer.valueOf(i2));
                    if (i2 == i || iParent == iParent2) {
                        break;
                    }
                    i2 = iParent;
                    iParent = parent(iParent, this.groups);
                }
            }
            i2 = i3;
            iParent = iParent2;
        }
    }

    public final void trimTailSlots(int i) {
        if (!(i > 0)) {
            ComposerKt.composeImmediateRuntimeError("Check failed");
        }
        int i2 = this.parent;
        int iSlotIndex = slotIndex(groupIndexToAddress(i2), this.groups);
        int iDataIndex = dataIndex(groupIndexToAddress(i2 + 1), this.groups) - i;
        if (!(iDataIndex >= iSlotIndex)) {
            ComposerKt.composeImmediateRuntimeError("Check failed");
        }
        removeSlots(iDataIndex, i, i2);
        int i3 = this.currentSlot;
        if (i3 >= iSlotIndex) {
            this.currentSlot = i3 - i;
        }
    }

    public final GapAnchor tryAnchor$runtime(int i) {
        ArrayList<GapAnchor> arrayList;
        int iSearch;
        if (i < 0 || i >= getSize$runtime() || (iSearch = SlotTableKt.search((arrayList = this.anchors), i, getSize$runtime())) < 0) {
            return null;
        }
        return arrayList.get(iSearch);
    }

    public final Object update(Object obj) {
        if (this.insertCount <= 0 || this.currentSlot == this.slotsGapStart) {
            Object objSkip = skip();
            set(obj);
            return objSkip;
        }
        MutableIntObjectMap mutableIntObjectMap = this.deferredSlotWrites;
        if (mutableIntObjectMap == null) {
            mutableIntObjectMap = new MutableIntObjectMap((Object) null);
        }
        this.deferredSlotWrites = mutableIntObjectMap;
        int i = this.parent;
        Object mutableObjectList = mutableIntObjectMap.get(i);
        if (mutableObjectList == null) {
            mutableObjectList = new MutableObjectList();
            mutableIntObjectMap.set(i, mutableObjectList);
        }
        ((MutableObjectList) mutableObjectList).add(obj);
        return Composer.Companion.getEmpty();
    }

    public final void updateAux(Object obj) {
        int iGroupIndexToAddress = groupIndexToAddress(this.currentGroup);
        if (!((this.groups[(iGroupIndexToAddress * 5) + 1] & 268435456) != 0)) {
            ComposerKt.composeImmediateRuntimeError("Updating the data of a group that was not created with a data slot");
        }
        this.slots[dataIndexToDataAddress(auxIndex(iGroupIndexToAddress, this.groups))] = obj;
    }

    public final void updateContainsMark(int i) {
        if (i >= 0) {
            MutableIntList mutableIntListM2637constructorimpl = this.pendingRecalculateMarks;
            if (mutableIntListM2637constructorimpl == null) {
                mutableIntListM2637constructorimpl = PrioritySet.m2637constructorimpl(new MutableIntList());
                this.pendingRecalculateMarks = mutableIntListM2637constructorimpl;
            }
            PrioritySet.m2636addimpl(mutableIntListM2637constructorimpl, i);
        }
    }

    public final void updateNode(GapAnchor gapAnchor, Object obj) {
        updateNodeOfGroup(gapAnchor.toIndexFor(this), obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateNodeOfGroup(int r5, java.lang.Object r6) {
        /*
            r4 = this;
            int r0 = r4.groupIndexToAddress(r5)
            int[] r1 = r4.groups
            int r2 = r1.length
            if (r0 >= r2) goto L15
            int r2 = r0 * 5
            r3 = 1
            int r2 = r2 + r3
            r1 = r1[r2]
            r2 = 1073741824(0x40000000, float:2.0)
            r1 = r1 & r2
            if (r1 == 0) goto L15
            goto L16
        L15:
            r3 = 0
        L16:
            if (r3 != 0) goto L2e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Updating the node of a group at "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = " that was not created with as a node group"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r5)
        L2e:
            java.lang.Object[] r5 = r4.slots
            int[] r1 = r4.groups
            int r0 = r4.dataIndex(r0, r1)
            int r4 = r4.dataIndexToDataAddress(r0)
            r5[r4] = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.composer.gapbuffer.SlotWriter.updateNodeOfGroup(int, java.lang.Object):void");
    }

    public final void updateParentNode(Object obj) {
        updateNodeOfGroup(this.parent, obj);
    }

    public final void updateToTableMaps() {
        this.sourceInformationMap = this.table.getSourceInformationMap$runtime();
        this.calledByMap = this.table.getCalledByMap$runtime();
    }

    public final void updateNode(Object obj) {
        updateNodeOfGroup(this.currentGroup, obj);
    }

    public final void startData(int i, Object obj, Object obj2) {
        startGroup(i, obj, obj2, false);
    }

    public final void startNode(int i, Object obj, Object obj2) {
        startGroup(i, obj, obj2, true);
    }

    public final int parent(GapAnchor gapAnchor) {
        if (!gapAnchor.getValid()) {
            return -1;
        }
        return parent(anchorIndex(gapAnchor), this.groups);
    }

    public final int parent(int i) {
        return parent(i, this.groups);
    }

    public final boolean isNode(int i) {
        return (this.groups[(groupIndexToAddress(i) * 5) + 1] & 1073741824) != 0;
    }

    public final int dataIndex(int i) {
        return dataIndex(groupIndexToAddress(i), this.groups);
    }

    public final Object node(GapAnchor gapAnchor) {
        return node(gapAnchor.toIndexFor(this));
    }

    public final Object slot(GapAnchor gapAnchor, int i) {
        return slot(anchorIndex(gapAnchor), i);
    }

    public final Object set(int i, Object obj) {
        return set(getCurrentGroup(), i, obj);
    }

    public final void set(Object obj) {
        if (!(this.currentSlot <= this.currentSlotEnd)) {
            ComposerKt.composeImmediateRuntimeError("Writing to an invalid slot");
        }
        this.slots[dataIndexToDataAddress(this.currentSlot - 1)] = obj;
    }

    public final void ensureStarted(GapAnchor gapAnchor) {
        ensureStarted(gapAnchor.toIndexFor(this));
    }

    public final void startGroup(int i, Object obj) {
        startGroup(i, obj, Composer.Companion.getEmpty(), false);
    }

    public final void startGroup() {
        if (!(this.insertCount == 0)) {
            ComposerKt.composeImmediateRuntimeError("Key must be supplied when inserting");
        }
        Composer.Companion companion = Composer.Companion;
        startGroup(0, companion.getEmpty(), companion.getEmpty(), false);
    }
}
