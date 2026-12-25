package androidx.compose.runtime.composer.gapbuffer;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.ObjectList;
import androidx.collection.ScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.GapComposerKt;
import androidx.compose.runtime.MovableContentState;
import androidx.compose.runtime.MovableContentStateReference;
import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SlotStorage;
import androidx.compose.runtime.collection.ExtensionsKt;
import androidx.compose.runtime.composer.RememberManager;
import androidx.compose.runtime.tooling.CompositionData;
import androidx.compose.runtime.tooling.CompositionGroup;
import com.android.systemui.recordissue.IssueRecordingState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SlotTable extends SlotStorage implements CompositionData, Iterable, KMappedMarker {
    private MutableIntObjectMap calledByMap;
    public int groupsSize;
    public int readers;
    public int slotsSize;
    private HashMap<GapAnchor, GapGroupSourceInformation> sourceInformationMap;
    public int version;
    public boolean writer;
    private int[] groups = new int[0];
    private Object[] slots = new Object[0];
    private final Object lock = new Object();
    private ArrayList<GapAnchor> anchors = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.runtime.composer.gapbuffer.SlotTable$getSlots$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements Iterable, KMappedMarker {
        public /* synthetic */ SlotTable this$0;

        @Override // java.lang.Iterable
        public final Iterator iterator() {
            return SequencesKt__SequenceBuilderKt.iterator(new SlotTable$getSlots$1$iterator$1(this.this$0, null));
        }
    }

    public static final void extractNestedStates$lambda$2$closeToGroupContaining(SlotWriter slotWriter, int i) {
        while (slotWriter.getParent() >= 0 && slotWriter.getCurrentGroupEnd() <= i) {
            slotWriter.skipToGroupEnd();
            slotWriter.endGroup();
        }
    }

    public static final void invalidateGroupsWithKey$lambda$2$scanGroup(SlotReader slotReader, MutableIntSet mutableIntSet, List list, Ref$BooleanRef ref$BooleanRef, SlotTable slotTable, List list2) {
        GapAnchor gapAnchorAsGapAnchor;
        RecomposeScopeImpl recomposeScopeImplFindEffectiveRecomposeScope;
        int groupKey = slotReader.getGroupKey();
        if (!mutableIntSet.contains(groupKey)) {
            slotReader.startGroup();
            while (!slotReader.getInEmpty() && slotReader.currentGroup != slotReader.currentEnd) {
                invalidateGroupsWithKey$lambda$2$scanGroup(slotReader, mutableIntSet, list, ref$BooleanRef, slotTable, list2);
            }
            slotReader.endGroup();
            return;
        }
        if (groupKey != -3) {
            list.add(slotReader.anchor(slotReader.currentGroup));
        }
        if (ref$BooleanRef.element) {
            RecomposeScopeImpl recomposeScopeImplFindEffectiveRecomposeScope2 = slotTable.findEffectiveRecomposeScope(slotReader.getCurrentGroup());
            if (recomposeScopeImplFindEffectiveRecomposeScope2 != null) {
                list2.add(recomposeScopeImplFindEffectiveRecomposeScope2);
                Anchor anchor = recomposeScopeImplFindEffectiveRecomposeScope2.getAnchor();
                if (anchor != null && (gapAnchorAsGapAnchor = GapAnchorKt.asGapAnchor(anchor)) != null && gapAnchorAsGapAnchor.getLocation$runtime() == slotReader.getCurrentGroup() && (recomposeScopeImplFindEffectiveRecomposeScope = slotTable.findEffectiveRecomposeScope(slotReader.getParent())) != null) {
                    list2.add(recomposeScopeImplFindEffectiveRecomposeScope);
                }
            } else {
                ref$BooleanRef.element = false;
                list2.clear();
            }
        }
        slotReader.skipGroup();
    }

    public static final int verifyWellFormed$validateGroup(Ref$IntRef ref$IntRef, SlotTable slotTable, int i, int i2) {
        int i3 = ref$IntRef.element;
        int i4 = i3 + 1;
        ref$IntRef.element = i4;
        int i5 = i3 * 5;
        int i6 = slotTable.groups[i5 + 2];
        if (i6 != i) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Invalid parent index detected at ", i3, i, ", expected parent index to be ", " found ");
            sbM.append(i6);
            PreconditionsKt.throwIllegalStateException(sbM.toString());
        }
        int iAccess$groupSize = SlotTableKt.access$groupSize(i3, slotTable.groups) + i3;
        if (iAccess$groupSize > slotTable.groupsSize) {
            PreconditionsKt.throwIllegalStateException("A group extends past the end of the table at " + i3);
        }
        if (iAccess$groupSize > i2) {
            PreconditionsKt.throwIllegalStateException("A group extends past its parent group at " + i3);
        }
        int[] iArr = slotTable.groups;
        int i7 = i5 + 4;
        int i8 = iArr[i7];
        int i9 = i3 >= slotTable.groupsSize - 1 ? slotTable.slotsSize : iArr[(i4 * 5) + 4];
        if (i9 > slotTable.slots.length) {
            PreconditionsKt.throwIllegalStateException("Slots for " + i3 + " extend past the end of the slot table");
        }
        if (i8 > i9) {
            PreconditionsKt.throwIllegalStateException("Invalid data anchor at " + i3);
        }
        if (SlotTableKt.access$slotAnchor(i3, slotTable.groups) > i9) {
            PreconditionsKt.throwIllegalStateException("Slots start out of range at " + i3);
        }
        int i10 = i5 + 1;
        int i11 = slotTable.groups[i10];
        int iVerifyWellFormed$validateGroup = 0;
        if (i9 - i8 < ((i11 & 1073741824) != 0 ? 1 : 0) + ((536870912 & i11) != 0 ? 1 : 0) + ((i11 & 268435456) != 0 ? 1 : 0)) {
            PreconditionsKt.throwIllegalStateException("Not enough slots added for group " + i3);
        }
        int[] iArr2 = slotTable.groups;
        boolean z = (iArr2[i10] & 1073741824) != 0;
        if (z && slotTable.slots[iArr2[i7]] == null) {
            PreconditionsKt.throwIllegalStateException("No node recorded for a node group at " + i3);
        }
        while (ref$IntRef.element < iAccess$groupSize) {
            iVerifyWellFormed$validateGroup += verifyWellFormed$validateGroup(ref$IntRef, slotTable, i3, iAccess$groupSize);
        }
        int[] iArr3 = slotTable.groups;
        int i12 = iArr3[i10] & 67108863;
        int i13 = iArr3[i5 + 3];
        if (i12 != iVerifyWellFormed$validateGroup) {
            StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("Incorrect node count detected at ", i3, i12, ", expected ", ", received ");
            sbM2.append(iVerifyWellFormed$validateGroup);
            PreconditionsKt.throwIllegalStateException(sbM2.toString());
        }
        int i14 = ref$IntRef.element - i3;
        if (i13 != i14) {
            StringBuilder sbM3 = FloatList$$ExternalSyntheticOutline0.m("Incorrect slot count detected at ", i3, i13, ", expected ", ", received ");
            sbM3.append(i14);
            PreconditionsKt.throwIllegalStateException(sbM3.toString());
        }
        int[] iArr4 = slotTable.groups;
        if ((iArr4[i10] & 201326592) != 0 && i3 > 0 && (iArr4[(i * 5) + 1] & 67108864) == 0) {
            PreconditionsKt.throwIllegalStateException("Expected group " + i + " to record it contains a mark because " + i3 + " does");
        }
        if (z) {
            return 1;
        }
        return iVerifyWellFormed$validateGroup;
    }

    public static final void verifyWellFormed$verifySourceGroup(SlotTable slotTable, GapGroupSourceInformation gapGroupSourceInformation) {
        ArrayList<Object> groups = gapGroupSourceInformation.getGroups();
        if (groups != null) {
            int size = groups.size();
            for (int i = 0; i < size; i++) {
                Object obj = groups.get(i);
                if (obj instanceof GapAnchor) {
                    GapAnchor gapAnchor = (GapAnchor) obj;
                    if (!gapAnchor.getValid()) {
                        PreconditionsKt.throwIllegalArgumentException("Source map contains invalid anchor");
                    }
                    if (!slotTable.ownsAnchor(gapAnchor)) {
                        PreconditionsKt.throwIllegalArgumentException("Source map anchor is not owned by the slot table");
                    }
                } else if (obj instanceof GapGroupSourceInformation) {
                    verifyWellFormed$verifySourceGroup(slotTable, (GapGroupSourceInformation) obj);
                }
            }
        }
    }

    public final GapAnchor anchor(int i) {
        if (this.writer) {
            ComposerKt.composeImmediateRuntimeError("use active SlotWriter to create an anchor location instead");
        }
        if (i < 0 || i >= this.groupsSize) {
            PreconditionsKt.throwIllegalArgumentException("Parameter index is out of range");
        }
        ArrayList<GapAnchor> arrayList = this.anchors;
        int iSearch = SlotTableKt.search(arrayList, i, this.groupsSize);
        if (iSearch >= 0) {
            return arrayList.get(iSearch);
        }
        GapAnchor gapAnchor = new GapAnchor(i);
        arrayList.add(-(iSearch + 1), gapAnchor);
        return gapAnchor;
    }

    public final int anchorIndex(GapAnchor gapAnchor) {
        if (this.writer) {
            ComposerKt.composeImmediateRuntimeError("Use active SlotWriter to determine anchor location instead");
        }
        if (!gapAnchor.getValid()) {
            PreconditionsKt.throwIllegalArgumentException("Anchor refers to a group that was removed");
        }
        return gapAnchor.getLocation$runtime();
    }

    @Override // androidx.compose.runtime.SlotStorage
    public void clear(RememberManager rememberManager) {
        SlotWriter slotWriterOpenWriter = openWriter();
        try {
            ComposerKt.removeCurrentGroup(slotWriterOpenWriter, rememberManager);
            slotWriterOpenWriter.close(true);
        } catch (Throwable th) {
            slotWriterOpenWriter.close(false);
            throw th;
        }
    }

    public final void close$runtime(SlotReader slotReader, HashMap<GapAnchor, GapGroupSourceInformation> map) {
        if (!(slotReader.getTable$runtime() == this && this.readers > 0)) {
            ComposerKt.composeImmediateRuntimeError("Unexpected reader close()");
        }
        this.readers--;
        if (map != null) {
            synchronized (this.lock) {
                try {
                    HashMap<GapAnchor, GapGroupSourceInformation> map2 = this.sourceInformationMap;
                    if (map2 != null) {
                        map2.putAll(map);
                    } else {
                        this.sourceInformationMap = map;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void collectCalledByInformation() {
        this.calledByMap = new MutableIntObjectMap((Object) null);
    }

    public final void collectSourceInformation() {
        this.sourceInformationMap = new HashMap<>();
    }

    public final boolean containsMark() {
        return this.groupsSize > 0 && (this.groups[1] & 67108864) != 0;
    }

    @Override // androidx.compose.runtime.SlotStorage
    public void deactivateAll(RememberManager rememberManager) {
        SlotWriter slotWriterOpenWriter = openWriter();
        try {
            GapComposerKt.deactivateCurrentGroup(slotWriterOpenWriter, rememberManager);
            slotWriterOpenWriter.close(true);
        } catch (Throwable th) {
            slotWriterOpenWriter.close(false);
            throw th;
        }
    }

    @Override // androidx.compose.runtime.SlotStorage
    public void disposeUnusedMovableContent(RememberManager rememberManager, MovableContentState movableContentState) {
        SlotWriter slotWriterOpenWriter = openWriter();
        try {
            ComposerKt.removeCurrentGroup(slotWriterOpenWriter, rememberManager);
            slotWriterOpenWriter.close(true);
        } catch (Throwable th) {
            slotWriterOpenWriter.close(false);
            throw th;
        }
    }

    public final int emitGroup(StringBuilder sb, int i, int i2) {
        String sourceInformation;
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(' ');
        }
        sb.append("Group(");
        sb.append(i);
        sb.append(")");
        GapGroupSourceInformation gapGroupSourceInformationSourceInformationOf = sourceInformationOf(i);
        if (gapGroupSourceInformationSourceInformationOf != null && (sourceInformation = gapGroupSourceInformationSourceInformationOf.getSourceInformation()) != null && (StringsKt__StringsJVMKt.startsWith(sourceInformation, "C(", false) || StringsKt__StringsJVMKt.startsWith(sourceInformation, "CC(", false))) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) sourceInformation, "(", 0, false, 6) + 1;
            int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) sourceInformation, ')', 0, false, 6);
            sb.append(" ");
            sb.append(sourceInformation.substring(iIndexOf$default, iIndexOf$default2));
            sb.append("()");
        }
        sb.append(" key=");
        int i4 = i * 5;
        sb.append(this.groups[i4]);
        int iAccess$groupSize = SlotTableKt.access$groupSize(i, this.groups);
        sb.append(", nodes=");
        int i5 = i4 + 1;
        sb.append(this.groups[i5] & 67108863);
        sb.append(", size=");
        sb.append(iAccess$groupSize);
        if ((this.groups[i5] & 134217728) != 0) {
            sb.append(", mark");
        }
        if ((this.groups[i5] & 67108864) != 0) {
            sb.append(", contains mark");
        }
        int i6 = this.groupsSize;
        int i7 = i >= i6 ? this.slotsSize : this.groups[i4 + 4];
        int iEmitGroup = i + 1;
        int i8 = iEmitGroup >= i6 ? this.slotsSize : this.groups[(iEmitGroup * 5) + 4];
        if (i7 < 0 || i7 > i8 || i8 > this.slotsSize) {
            sb.append(", *invalid data offsets " + i7 + '-' + i8 + '*');
        } else {
            int[] iArr = this.groups;
            if ((iArr[i5] & 536870912) != 0) {
                sb.append(" objectKey=".concat(SlotTableKt.access$summarize(String.valueOf(this.slots[SlotTableKt.access$objectKeyIndex(i, iArr)]))));
            }
            int[] iArr2 = this.groups;
            if ((iArr2[i5] & 1073741824) != 0) {
                sb.append(" node=".concat(SlotTableKt.access$summarize(String.valueOf(this.slots[iArr2[i4 + 4]]))));
            }
            int[] iArr3 = this.groups;
            int i9 = iArr3[i5];
            if ((268435456 & i9) != 0) {
                sb.append(" aux=".concat(SlotTableKt.access$summarize(String.valueOf(this.slots[i4 >= iArr3.length ? iArr3.length : iArr3[i4 + 4] + Integer.bitCount(i9 >> 29)]))));
            }
            int iAccess$slotAnchor = SlotTableKt.access$slotAnchor(i, this.groups);
            if (iAccess$slotAnchor < i8) {
                sb.append(", slots=[");
                sb.append(iAccess$slotAnchor);
                sb.append(IssueRecordingState.TAG_TITLE_DELIMITER);
                for (int i10 = iAccess$slotAnchor; i10 < i8; i10++) {
                    if (i10 != iAccess$slotAnchor) {
                        sb.append(", ");
                    }
                    sb.append(SlotTableKt.access$summarize(String.valueOf(this.slots[i10])));
                }
                sb.append("]");
            }
        }
        sb.append('\n');
        int i11 = i + iAccess$groupSize;
        while (iEmitGroup < i11) {
            iEmitGroup += emitGroup(sb, iEmitGroup, i2 + 1);
        }
        return iAccess$groupSize;
    }

    @Override // androidx.compose.runtime.SlotStorage
    public ScatterMap extractNestedStates(Applier applier, ObjectList objectList) {
        Object[] objArr = objectList.content;
        int i = objectList._size;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            if (ownsAnchor(GapAnchorKt.asGapAnchor(((MovableContentStateReference) objArr[i2]).getAnchor$runtime()))) {
                i2++;
            } else {
                MutableObjectList mutableObjectList = new MutableObjectList();
                Object[] objArr2 = objectList.content;
                int i3 = objectList._size;
                for (int i4 = 0; i4 < i3; i4++) {
                    Object obj = objArr2[i4];
                    if (ownsAnchor(GapAnchorKt.asGapAnchor(((MovableContentStateReference) obj).getAnchor$runtime()))) {
                        mutableObjectList.add(obj);
                    }
                }
                objectList = mutableObjectList;
            }
        }
        SlotTable$$ExternalSyntheticLambda0 slotTable$$ExternalSyntheticLambda0 = new SlotTable$$ExternalSyntheticLambda0();
        slotTable$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ObjectList objectListSortedBy = ExtensionsKt.sortedBy(objectList, slotTable$$ExternalSyntheticLambda0);
        if (objectListSortedBy.isEmpty()) {
            return ScatterMapKt.emptyScatterMap();
        }
        MutableScatterMap mutableScatterMapMutableScatterMapOf = ScatterMapKt.mutableScatterMapOf();
        SlotWriter slotWriterOpenWriter = openWriter();
        try {
            Object[] objArr3 = objectListSortedBy.content;
            int i5 = objectListSortedBy._size;
            for (int i6 = 0; i6 < i5; i6++) {
                MovableContentStateReference movableContentStateReference = (MovableContentStateReference) objArr3[i6];
                int iAnchorIndex = slotWriterOpenWriter.anchorIndex(GapAnchorKt.asGapAnchor(movableContentStateReference.getAnchor$runtime()));
                int iParent = slotWriterOpenWriter.parent(iAnchorIndex);
                extractNestedStates$lambda$2$closeToGroupContaining(slotWriterOpenWriter, iParent);
                extractNestedStates$lambda$2$closeToGroupContaining(slotWriterOpenWriter, iParent);
                while (slotWriterOpenWriter.getCurrentGroup() != iParent && slotWriterOpenWriter.currentGroup != slotWriterOpenWriter.currentGroupEnd) {
                    if (iParent < slotWriterOpenWriter.groupSize(slotWriterOpenWriter.getCurrentGroup()) + slotWriterOpenWriter.getCurrentGroup()) {
                        slotWriterOpenWriter.startGroup();
                    } else {
                        slotWriterOpenWriter.skipGroup();
                    }
                }
                if (slotWriterOpenWriter.getCurrentGroup() != iParent) {
                    ComposerKt.composeImmediateRuntimeError("Unexpected slot table structure");
                }
                slotWriterOpenWriter.startGroup();
                slotWriterOpenWriter.advanceBy(iAnchorIndex - slotWriterOpenWriter.getCurrentGroup());
                mutableScatterMapMutableScatterMapOf.set(movableContentStateReference, ComposerKt.extractMovableContentAtCurrent(movableContentStateReference.getComposition$runtime(), movableContentStateReference, slotWriterOpenWriter, applier));
            }
            extractNestedStates$lambda$2$closeToGroupContaining(slotWriterOpenWriter, Integer.MAX_VALUE);
            slotWriterOpenWriter.close(true);
            return mutableScatterMapMutableScatterMapOf;
        } catch (Throwable th) {
            slotWriterOpenWriter.close(false);
            throw th;
        }
    }

    @Override // androidx.compose.runtime.tooling.CompositionData
    public CompositionGroup find(Object obj) {
        return new SlotTableGroup(this, 0, getVersion$runtime()).find(obj);
    }

    public final RecomposeScopeImpl findEffectiveRecomposeScope(int i) {
        int i2 = i;
        while (i2 > 0) {
            Iterator<Object> it = new DataIterator(this, i2).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof RecomposeScopeImpl) {
                    RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) next;
                    if (recomposeScopeImpl.getUsed() && i2 != i) {
                        return recomposeScopeImpl;
                    }
                    recomposeScopeImpl.setForcedRecompose(true);
                }
            }
            i2 = this.groups[(i2 * 5) + 2];
        }
        return null;
    }

    public final ArrayList<GapAnchor> getAnchors$runtime() {
        return this.anchors;
    }

    public final MutableIntObjectMap getCalledByMap$runtime() {
        return this.calledByMap;
    }

    @Override // androidx.compose.runtime.tooling.CompositionData
    public Iterable<CompositionGroup> getCompositionGroups() {
        return this;
    }

    public final int[] getGroups() {
        return this.groups;
    }

    public final int getGroupsSize() {
        return this.groupsSize;
    }

    @Override // androidx.compose.runtime.SlotStorage
    public Iterable<Object> getSlots() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final int getSlotsSize() {
        return this.slotsSize;
    }

    public final HashMap<GapAnchor, GapGroupSourceInformation> getSourceInformationMap$runtime() {
        return this.sourceInformationMap;
    }

    public final int getVersion$runtime() {
        return this.version;
    }

    public final boolean getWriter$runtime() {
        return this.writer;
    }

    @Override // androidx.compose.runtime.SlotStorage
    public boolean groupContainsAnchor(int i, Anchor anchor) {
        if (this.writer) {
            ComposerKt.composeImmediateRuntimeError("Writer is active");
        }
        if (i < 0 || i >= this.groupsSize) {
            ComposerKt.composeImmediateRuntimeError("Invalid group index");
        }
        GapAnchor gapAnchorAsGapAnchor = GapAnchorKt.asGapAnchor(anchor);
        if (!ownsAnchor(gapAnchorAsGapAnchor)) {
            return false;
        }
        int iAccess$groupSize = SlotTableKt.access$groupSize(i, this.groups) + i;
        int location$runtime = gapAnchorAsGapAnchor.getLocation$runtime();
        return i <= location$runtime && location$runtime < iAccess$groupSize;
    }

    @Override // androidx.compose.runtime.SlotStorage
    public boolean inGroup(Anchor anchor, Anchor anchor2) {
        int location$runtime = GapAnchorKt.asGapAnchor(anchor).getLocation$runtime();
        int iAccess$groupSize = SlotTableKt.access$groupSize(location$runtime, this.groups) + location$runtime;
        int location$runtime2 = GapAnchorKt.asGapAnchor(anchor2).getLocation$runtime();
        return location$runtime <= location$runtime2 && location$runtime2 < iAccess$groupSize;
    }

    @Override // androidx.compose.runtime.SlotStorage
    public final void invalidateAll() {
        for (Object obj : this.slots) {
            RecomposeScope recomposeScope = obj instanceof RecomposeScope ? (RecomposeScope) obj : null;
            if (recomposeScope != null) {
                ((RecomposeScopeImpl) recomposeScope).invalidate();
            }
        }
    }

    @Override // androidx.compose.runtime.SlotStorage
    public List<RecomposeScopeImpl> invalidateGroupsWithKey(int i) {
        MutableIntSet mutableIntSet;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        MutableIntSet mutableIntSet2 = new MutableIntSet();
        mutableIntSet2.add(i);
        mutableIntSet2.add(-3);
        MutableIntObjectMap mutableIntObjectMap = this.calledByMap;
        if (mutableIntObjectMap != null && (mutableIntSet = (MutableIntSet) mutableIntObjectMap.get(i)) != null) {
            mutableIntSet2.addAll(mutableIntSet);
        }
        SlotReader slotReaderOpenReader = openReader();
        try {
            invalidateGroupsWithKey$lambda$2$scanGroup(slotReaderOpenReader, mutableIntSet2, arrayList, ref$BooleanRef, this, arrayList2);
            slotReaderOpenReader.close();
            SlotWriter slotWriterOpenWriter = openWriter();
            try {
                slotWriterOpenWriter.startGroup();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    GapAnchor gapAnchor = (GapAnchor) arrayList.get(i2);
                    if (gapAnchor.toIndexFor(slotWriterOpenWriter) >= slotWriterOpenWriter.getCurrentGroup()) {
                        slotWriterOpenWriter.seek(gapAnchor);
                        slotWriterOpenWriter.bashCurrentGroup();
                    }
                }
                slotWriterOpenWriter.skipToGroupEnd();
                slotWriterOpenWriter.endGroup();
                slotWriterOpenWriter.close(true);
                if (ref$BooleanRef.element) {
                    return arrayList2;
                }
                return null;
            } catch (Throwable th) {
                slotWriterOpenWriter.close(false);
                throw th;
            }
        } catch (Throwable th2) {
            slotReaderOpenReader.close();
            throw th2;
        }
    }

    @Override // java.lang.Iterable
    public Iterator<CompositionGroup> iterator() {
        return new GroupIterator(this, 0, this.groupsSize);
    }

    public final SlotReader openReader() {
        if (this.writer) {
            Path$$ExternalSyntheticBUOutline0.m$1("Cannot read while a writer is pending");
            return null;
        }
        this.readers++;
        return new SlotReader(this);
    }

    public final SlotWriter openWriter() {
        if (this.writer) {
            ComposerKt.composeImmediateRuntimeError("Cannot start a writer when another writer is pending");
        }
        if (this.readers > 0) {
            ComposerKt.composeImmediateRuntimeError("Cannot start a writer when a reader is pending");
        }
        this.writer = true;
        this.version++;
        return new SlotWriter(this);
    }

    public final boolean ownsAnchor(GapAnchor gapAnchor) {
        int iSearch;
        return gapAnchor.getValid() && (iSearch = SlotTableKt.search(this.anchors, gapAnchor.getLocation$runtime(), this.groupsSize)) >= 0 && Intrinsics.areEqual(this.anchors.get(iSearch), gapAnchor);
    }

    @Override // androidx.compose.runtime.SlotStorage
    public boolean ownsRecomposeScope(RecomposeScopeImpl recomposeScopeImpl) {
        Anchor anchor = recomposeScopeImpl.getAnchor();
        return anchor != null && ownsAnchor(GapAnchorKt.asGapAnchor(anchor));
    }

    public final <T> T read(Function1 function1) {
        SlotReader slotReaderOpenReader = openReader();
        try {
            return (T) function1.invoke(slotReaderOpenReader);
        } finally {
            slotReaderOpenReader.close();
        }
    }

    public final void setAnchors$runtime(ArrayList<GapAnchor> arrayList) {
        this.anchors = arrayList;
    }

    public final void setCalledByMap$runtime(MutableIntObjectMap mutableIntObjectMap) {
        this.calledByMap = mutableIntObjectMap;
    }

    public final void setSourceInformationMap$runtime(HashMap<GapAnchor, GapGroupSourceInformation> map) {
        this.sourceInformationMap = map;
    }

    public final void setTo$runtime(int[] iArr, int i, Object[] objArr, int i2, ArrayList<GapAnchor> arrayList, HashMap<GapAnchor, GapGroupSourceInformation> map, MutableIntObjectMap mutableIntObjectMap) {
        this.groups = iArr;
        this.groupsSize = i;
        this.slots = objArr;
        this.slotsSize = i2;
        this.anchors = arrayList;
        this.sourceInformationMap = map;
        this.calledByMap = mutableIntObjectMap;
    }

    public final void setVersion$runtime(int i) {
        this.version = i;
    }

    public final Object slot$runtime(int i, int i2) {
        int iAccess$slotAnchor = SlotTableKt.access$slotAnchor(i, this.groups);
        int i3 = i + 1;
        return (i2 < 0 || i2 >= (i3 < this.groupsSize ? this.groups[(i3 * 5) + 4] : this.slots.length) - iAccess$slotAnchor) ? Composer.Companion.getEmpty() : this.slots[iAccess$slotAnchor + i2];
    }

    public final List<Object> slotsOf$runtime(int i) {
        int[] iArr = this.groups;
        int i2 = iArr[(i * 5) + 4];
        int i3 = i + 1;
        return ArraysKt___ArraysKt.toList(this.slots).subList(i2, i3 < this.groupsSize ? iArr[(i3 * 5) + 4] : this.slots.length);
    }

    public final GapGroupSourceInformation sourceInformationOf(int i) {
        int i2;
        ArrayList<GapAnchor> arrayList;
        int iSearch;
        HashMap<GapAnchor, GapGroupSourceInformation> map = this.sourceInformationMap;
        if (map != null) {
            if (this.writer) {
                ComposerKt.composeImmediateRuntimeError("use active SlotWriter to crate an anchor for location instead");
            }
            GapAnchor gapAnchor = (i < 0 || i >= (i2 = this.groupsSize) || (iSearch = SlotTableKt.search((arrayList = this.anchors), i, i2)) < 0) ? null : arrayList.get(iSearch);
            if (gapAnchor != null) {
                return map.get(gapAnchor);
            }
        }
        return null;
    }

    @Override // androidx.compose.runtime.SlotStorage
    public String toDebugString() {
        if (this.writer) {
            return toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(toString());
        sb.append('\n');
        int i = this.groupsSize;
        if (i > 0) {
            int iEmitGroup = 0;
            while (iEmitGroup < i) {
                iEmitGroup += emitGroup(sb, iEmitGroup, 0);
            }
        } else {
            sb.append("<EMPTY>");
        }
        return sb.toString();
    }

    @Override // androidx.compose.runtime.SlotStorage
    public final void verifyWellFormed() {
        GapAnchor gapAnchorAsGapAnchor;
        int i;
        int i2;
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        int i3 = -1;
        if (this.groupsSize > 0) {
            while (true) {
                i = ref$IntRef.element;
                i2 = this.groupsSize;
                if (i >= i2) {
                    break;
                } else {
                    verifyWellFormed$validateGroup(ref$IntRef, this, -1, SlotTableKt.access$groupSize(i, this.groups) + i);
                }
            }
            if (!(i == i2)) {
                PreconditionsKt.throwIllegalStateException("Incomplete group at root " + ref$IntRef.element + " expected to be " + this.groupsSize);
            }
        }
        int length = this.slots.length;
        for (int i4 = this.slotsSize; i4 < length; i4++) {
            if (!(this.slots[i4] == null)) {
                PreconditionsKt.throwIllegalStateException("Non null value in the slot gap at index " + i4);
            }
        }
        ArrayList<GapAnchor> arrayList = this.anchors;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            int indexFor = arrayList.get(i5).toIndexFor(this);
            if (!(indexFor >= 0 && indexFor <= this.groupsSize)) {
                PreconditionsKt.throwIllegalArgumentException("Invalid anchor, location out of bound");
            }
            if (!(i3 < indexFor)) {
                PreconditionsKt.throwIllegalArgumentException("Anchor is out of order");
            }
            i5++;
            i3 = indexFor;
        }
        HashMap<GapAnchor, GapGroupSourceInformation> map = this.sourceInformationMap;
        if (map != null) {
            for (Map.Entry<GapAnchor, GapGroupSourceInformation> entry : map.entrySet()) {
                GapAnchor key = entry.getKey();
                GapGroupSourceInformation value = entry.getValue();
                if (!key.getValid()) {
                    PreconditionsKt.throwIllegalArgumentException("Source map contains invalid anchor");
                }
                if (!ownsAnchor(key)) {
                    PreconditionsKt.throwIllegalArgumentException("Source map anchor is not owned by the slot table");
                }
                verifyWellFormed$verifySourceGroup(this, value);
            }
        }
        Object[] objArr = this.slots;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : objArr) {
            RecomposeScopeImpl recomposeScopeImpl = obj instanceof RecomposeScopeImpl ? (RecomposeScopeImpl) obj : null;
            if (recomposeScopeImpl != null) {
                arrayList2.add(recomposeScopeImpl);
            }
        }
        int size2 = arrayList2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            RecomposeScopeImpl recomposeScopeImpl2 = (RecomposeScopeImpl) arrayList2.get(i6);
            Anchor anchor = recomposeScopeImpl2.getAnchor();
            if (anchor != null && (gapAnchorAsGapAnchor = GapAnchorKt.asGapAnchor(anchor)) != null && !slotsOf$runtime(gapAnchorAsGapAnchor.toIndexFor(this)).contains(recomposeScopeImpl2)) {
                PreconditionsKt.throwIllegalStateException("Misaligned anchor " + gapAnchorAsGapAnchor + " in scope " + recomposeScopeImpl2 + " encountered, scope found at " + ArraysKt___ArraysKt.indexOf((RecomposeScopeImpl[]) this.slots, recomposeScopeImpl2));
            }
        }
    }

    public final <T> T write(Function1 function1) {
        SlotWriter slotWriterOpenWriter = openWriter();
        try {
            T t = (T) function1.invoke(slotWriterOpenWriter);
            slotWriterOpenWriter.close(true);
            return t;
        } catch (Throwable th) {
            slotWriterOpenWriter.close(false);
            throw th;
        }
    }

    /* renamed from: getSlots, reason: collision with other method in class */
    public final Object[] m2639getSlots() {
        return this.slots;
    }

    public final void close$runtime(SlotWriter slotWriter, int[] iArr, int i, Object[] objArr, int i2, ArrayList<GapAnchor> arrayList, HashMap<GapAnchor, GapGroupSourceInformation> map, MutableIntObjectMap mutableIntObjectMap) {
        if (slotWriter.getTable$runtime() != this || !this.writer) {
            PreconditionsKt.throwIllegalArgumentException("Unexpected writer close()");
        }
        this.writer = false;
        setTo$runtime(iArr, i, objArr, i2, arrayList, map, mutableIntObjectMap);
    }
}
