package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.ControlledComposition;
import androidx.compose.runtime.GapComposerKt;
import androidx.compose.runtime.MovableContentState;
import androidx.compose.runtime.MovableContentStateReference;
import androidx.compose.runtime.OffsetApplier;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeOwner;
import androidx.compose.runtime.RememberObserverHolder;
import androidx.compose.runtime.composer.RememberManager;
import androidx.compose.runtime.composer.gapbuffer.GapAnchor;
import androidx.compose.runtime.composer.gapbuffer.SlotTable;
import androidx.compose.runtime.composer.gapbuffer.SlotTableKt;
import androidx.compose.runtime.composer.gapbuffer.SlotWriter;
import androidx.compose.runtime.composer.gapbuffer.changelist.Operations;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.internal.RememberEventDispatcher;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class Operation {
    public final int ints;
    public final int objects;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AdvanceSlotsBy extends Operation {
        public static final AdvanceSlotsBy INSTANCE = new AdvanceSlotsBy(1, 0, 2);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            slotWriter.advanceBy(((Operations.OpIterator) operationArgContainer).getInt(0));
        }

        public final int getDistance() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public String intParamName(int i) {
            return i == 0 ? "distance" : super.intParamName(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppendValue extends Operation {
        public static final AppendValue INSTANCE = new AppendValue(0, 2, 1);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            GapAnchor gapAnchor = (GapAnchor) opIterator.m2679getObjectPtLUHM(0);
            Object objM2679getObjectPtLUHM = opIterator.m2679getObjectPtLUHM(1);
            if (objM2679getObjectPtLUHM instanceof RememberObserverHolder) {
                ((RememberEventDispatcher) rememberManager).remembering((RememberObserverHolder) objM2679getObjectPtLUHM);
            }
            slotWriter.appendSlot(gapAnchor, objM2679getObjectPtLUHM);
        }

        /* renamed from: getAnchor-w8_IdGo, reason: not valid java name */
        public final int m2641getAnchorw8_IdGo() {
            return 0;
        }

        /* renamed from: getValue-w8_IdGo, reason: not valid java name */
        public final int m2642getValuew8_IdGo() {
            return 1;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "anchor" : i == 1 ? "value" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class ApplyChangeList extends Operation {
        public static final ApplyChangeList INSTANCE = new ApplyChangeList(0, 2, 1);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            OperationKt$withCurrentStackTrace$1 operationKt$withCurrentStackTrace$1;
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            IntRef intRef = (IntRef) opIterator.m2679getObjectPtLUHM(1);
            int element = intRef != null ? intRef.getElement() : 0;
            ChangeList changeList = (ChangeList) opIterator.m2679getObjectPtLUHM(0);
            if (element > 0) {
                applier = new OffsetApplier(applier, element);
            }
            if (operationErrorContext != null) {
                operationKt$withCurrentStackTrace$1 = new OperationKt$withCurrentStackTrace$1();
                operationKt$withCurrentStackTrace$1.$parent = operationErrorContext;
                operationKt$withCurrentStackTrace$1.$slots = slotWriter;
                VarHandle.storeStoreFence();
            } else {
                operationKt$withCurrentStackTrace$1 = null;
            }
            changeList.executeAndFlushAllPendingChanges(applier, slotWriter, rememberManager, operationKt$withCurrentStackTrace$1);
        }

        /* renamed from: getChanges-w8_IdGo, reason: not valid java name */
        public final int m2643getChangesw8_IdGo() {
            return 0;
        }

        /* renamed from: getEffectiveNodeIndex-w8_IdGo, reason: not valid java name */
        public final int m2644getEffectiveNodeIndexw8_IdGo() {
            return 1;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "changes" : i == 1 ? "effectiveNodeIndex" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class CopyNodesToNewAnchorLocation extends Operation {
        public static final CopyNodesToNewAnchorLocation INSTANCE = new CopyNodesToNewAnchorLocation(0, 2, 1);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            int element = ((IntRef) opIterator.m2679getObjectPtLUHM(0)).getElement();
            List list = (List) opIterator.m2679getObjectPtLUHM(1);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object obj = list.get(i);
                int i2 = element + i;
                applier.insertBottomUp(i2, obj);
                applier.insertTopDown(i2, obj);
            }
        }

        /* renamed from: getEffectiveNodeIndex-w8_IdGo, reason: not valid java name */
        public final int m2645getEffectiveNodeIndexw8_IdGo() {
            return 0;
        }

        /* renamed from: getNodes-w8_IdGo, reason: not valid java name */
        public final int m2646getNodesw8_IdGo() {
            return 1;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "effectiveNodeIndex" : i == 1 ? "nodes" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class CopySlotTableToAnchorLocation extends Operation {
        public static final CopySlotTableToAnchorLocation INSTANCE = new CopySlotTableToAnchorLocation(0, 4, 1);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            MovableContentStateReference movableContentStateReference = (MovableContentStateReference) opIterator.m2679getObjectPtLUHM(2);
            MovableContentStateReference movableContentStateReference2 = (MovableContentStateReference) opIterator.m2679getObjectPtLUHM(3);
            CompositionContext compositionContext = (CompositionContext) opIterator.m2679getObjectPtLUHM(1);
            MovableContentState movableContentStateMovableContentStateResolve$runtime = (MovableContentState) opIterator.m2679getObjectPtLUHM(0);
            if (movableContentStateMovableContentStateResolve$runtime != null || (movableContentStateMovableContentStateResolve$runtime = compositionContext.movableContentStateResolve$runtime(movableContentStateReference)) != null) {
                RecomposeScopeImpl.Companion.adoptAnchoredScopes$runtime(slotWriter, slotWriter.moveIntoGroupFrom(1, SlotTableKt.asGapBufferSlotTable(movableContentStateMovableContentStateResolve$runtime.getSlotStorage$runtime()), 2), (RecomposeScopeOwner) movableContentStateReference2.getComposition$runtime());
            } else {
                ComposerKt.composeRuntimeError("Could not resolve state for movable content");
                Regex$$ExternalSyntheticBUOutline0.m$1();
            }
        }

        /* renamed from: getFrom-w8_IdGo, reason: not valid java name */
        public final int m2647getFromw8_IdGo() {
            return 2;
        }

        /* renamed from: getParentCompositionContext-w8_IdGo, reason: not valid java name */
        public final int m2648getParentCompositionContextw8_IdGo() {
            return 1;
        }

        /* renamed from: getResolvedState-w8_IdGo, reason: not valid java name */
        public final int m2649getResolvedStatew8_IdGo() {
            return 0;
        }

        /* renamed from: getTo-w8_IdGo, reason: not valid java name */
        public final int m2650getTow8_IdGo() {
            return 3;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "resolvedState" : i == 1 ? "resolvedCompositionContext" : i == 2 ? "from" : i == 3 ? "to" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class DeactivateCurrentGroup extends Operation {
        public static final DeactivateCurrentGroup INSTANCE;

        static {
            int i = 0;
            INSTANCE = new DeactivateCurrentGroup(i, i, 3);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            GapComposerKt.deactivateCurrentGroup(slotWriter, rememberManager);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class DetermineMovableContentNodeIndex extends Operation {
        public static final DetermineMovableContentNodeIndex INSTANCE = new DetermineMovableContentNodeIndex(0, 2, 1);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            IntRef intRef = (IntRef) opIterator.m2679getObjectPtLUHM(0);
            int iAnchorIndex = slotWriter.anchorIndex((GapAnchor) opIterator.m2679getObjectPtLUHM(1));
            if (slotWriter.getCurrentGroup() >= iAnchorIndex) {
                ComposerKt.composeImmediateRuntimeError("Check failed");
            }
            OperationKt.positionToParentOf(slotWriter, applier, iAnchorIndex);
            int currentGroup = slotWriter.getCurrentGroup();
            int parent = slotWriter.getParent();
            while (parent >= 0 && !slotWriter.isNode(parent)) {
                parent = slotWriter.parent(parent);
            }
            int iGroupSize = parent + 1;
            int iSkipGroup = 0;
            while (iGroupSize < currentGroup) {
                if (slotWriter.indexInGroup(currentGroup, iGroupSize)) {
                    if (slotWriter.isNode(iGroupSize)) {
                        iSkipGroup = 0;
                    }
                    iGroupSize++;
                } else {
                    iSkipGroup += slotWriter.isNode(iGroupSize) ? 1 : slotWriter.nodeCount(iGroupSize);
                    iGroupSize += slotWriter.groupSize(iGroupSize);
                }
            }
            while (slotWriter.getCurrentGroup() < iAnchorIndex) {
                if (slotWriter.indexInGroup(iAnchorIndex, slotWriter.currentGroup)) {
                    if (slotWriter.isNode()) {
                        applier.down(slotWriter.node(slotWriter.getCurrentGroup()));
                        iSkipGroup = 0;
                    }
                    slotWriter.startGroup();
                } else {
                    iSkipGroup += slotWriter.skipGroup();
                }
            }
            if (slotWriter.getCurrentGroup() != iAnchorIndex) {
                ComposerKt.composeImmediateRuntimeError("Check failed");
            }
            intRef.setElement(iSkipGroup);
        }

        /* renamed from: getAnchor-w8_IdGo, reason: not valid java name */
        public final int m2651getAnchorw8_IdGo() {
            return 1;
        }

        /* renamed from: getEffectiveNodeIndexOut-w8_IdGo, reason: not valid java name */
        public final int m2652getEffectiveNodeIndexOutw8_IdGo() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "effectiveNodeIndexOut" : i == 1 ? "anchor" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Downs extends Operation {
        public static final Downs INSTANCE;

        static {
            int i = 1;
            INSTANCE = new Downs(0, i, i);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            for (Object obj : (Object[]) ((Operations.OpIterator) operationArgContainer).m2679getObjectPtLUHM(0)) {
                applier.down(obj);
            }
        }

        /* renamed from: getNodes-w8_IdGo, reason: not valid java name */
        public final int m2653getNodesw8_IdGo() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "nodes" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EndCompositionScope extends Operation {
        public static final EndCompositionScope INSTANCE = new EndCompositionScope(0, 2, 1);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            ((Function1) opIterator.m2679getObjectPtLUHM(0)).invoke((Composition) opIterator.m2679getObjectPtLUHM(1));
        }

        /* renamed from: getAction-w8_IdGo, reason: not valid java name */
        public final int m2654getActionw8_IdGo() {
            return 0;
        }

        /* renamed from: getComposition-w8_IdGo, reason: not valid java name */
        public final int m2655getCompositionw8_IdGo() {
            return 1;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "anchor" : i == 1 ? "composition" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EndCurrentGroup extends Operation {
        public static final EndCurrentGroup INSTANCE;

        static {
            int i = 0;
            INSTANCE = new EndCurrentGroup(i, i, 3);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            slotWriter.endGroup();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class EndMovableContentPlacement extends Operation {
        public static final EndMovableContentPlacement INSTANCE;

        static {
            int i = 0;
            INSTANCE = new EndMovableContentPlacement(i, i, 3);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            OperationKt.positionToParentOf(slotWriter, applier, 0);
            slotWriter.endGroup();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class EndResumingScope extends Operation {
        public static final EndResumingScope INSTANCE;

        static {
            int i = 1;
            INSTANCE = new EndResumingScope(0, i, i);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            ((RememberEventDispatcher) rememberManager).endResumingScope((RecomposeScopeImpl) ((Operations.OpIterator) operationArgContainer).m2679getObjectPtLUHM(0));
        }

        /* renamed from: getScope-w8_IdGo, reason: not valid java name */
        public final int m2656getScopew8_IdGo() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "scope" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EnsureGroupStarted extends Operation {
        public static final EnsureGroupStarted INSTANCE;

        static {
            int i = 1;
            INSTANCE = new EnsureGroupStarted(0, i, i);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            slotWriter.ensureStarted((GapAnchor) ((Operations.OpIterator) operationArgContainer).m2679getObjectPtLUHM(0));
        }

        /* renamed from: getAnchor-w8_IdGo, reason: not valid java name */
        public final int m2657getAnchorw8_IdGo() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "anchor" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EnsureRootGroupStarted extends Operation {
        public static final EnsureRootGroupStarted INSTANCE;

        static {
            int i = 0;
            INSTANCE = new EnsureRootGroupStarted(i, i, 3);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            slotWriter.ensureStarted(0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InsertNodeFixup extends Operation {
        public static final InsertNodeFixup INSTANCE = new InsertNodeFixup(1, 2);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            Object objInvoke = ((Function0) opIterator.m2679getObjectPtLUHM(0)).invoke();
            GapAnchor gapAnchor = (GapAnchor) opIterator.m2679getObjectPtLUHM(1);
            int i = opIterator.getInt(0);
            slotWriter.updateNode(gapAnchor, objInvoke);
            applier.insertTopDown(i, objInvoke);
            applier.down(objInvoke);
        }

        /* renamed from: getFactory-w8_IdGo, reason: not valid java name */
        public final int m2658getFactoryw8_IdGo() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public GapAnchor getGroupAnchor(OperationArgContainer operationArgContainer, SlotWriter slotWriter) {
            return (GapAnchor) ((Operations.OpIterator) operationArgContainer).m2679getObjectPtLUHM(1);
        }

        /* renamed from: getGroupAnchor-w8_IdGo, reason: not valid java name */
        public final int m2659getGroupAnchorw8_IdGo() {
            return 1;
        }

        public final int getInsertIndex() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public String intParamName(int i) {
            return i == 0 ? "insertIndex" : super.intParamName(i);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "factory" : i == 1 ? "groupAnchor" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InsertSlots extends Operation {
        public static final InsertSlots INSTANCE = new InsertSlots(0, 2, 1);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            SlotTable slotTable = (SlotTable) opIterator.m2679getObjectPtLUHM(1);
            GapAnchor gapAnchor = (GapAnchor) opIterator.m2679getObjectPtLUHM(0);
            slotWriter.beginInsert();
            slotWriter.moveFrom(slotTable, gapAnchor.toIndexFor(slotTable), false);
            slotWriter.endInsert();
        }

        /* renamed from: getAnchor-w8_IdGo, reason: not valid java name */
        public final int m2660getAnchorw8_IdGo() {
            return 0;
        }

        /* renamed from: getFromSlotTable-w8_IdGo, reason: not valid java name */
        public final int m2661getFromSlotTablew8_IdGo() {
            return 1;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "anchor" : i == 1 ? "from" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InsertSlotsWithFixups extends Operation {
        public static final InsertSlotsWithFixups INSTANCE = new InsertSlotsWithFixups(0, 3, 1);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            OperationKt$withCurrentStackTrace$1 operationKt$withCurrentStackTrace$1;
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            SlotTable slotTable = (SlotTable) opIterator.m2679getObjectPtLUHM(1);
            GapAnchor gapAnchor = (GapAnchor) opIterator.m2679getObjectPtLUHM(0);
            FixupList fixupList = (FixupList) opIterator.m2679getObjectPtLUHM(2);
            SlotWriter slotWriterOpenWriter = slotTable.openWriter();
            if (operationErrorContext != null) {
                try {
                    operationKt$withCurrentStackTrace$1 = new OperationKt$withCurrentStackTrace$1();
                    operationKt$withCurrentStackTrace$1.$parent = operationErrorContext;
                    operationKt$withCurrentStackTrace$1.$slots = slotWriter;
                    VarHandle.storeStoreFence();
                } catch (Throwable th) {
                    slotWriterOpenWriter.close(false);
                    throw th;
                }
            } else {
                operationKt$withCurrentStackTrace$1 = null;
            }
            fixupList.executeAndFlushAllPendingFixups(applier, slotWriterOpenWriter, rememberManager, operationKt$withCurrentStackTrace$1);
            slotWriterOpenWriter.close(true);
            slotWriter.beginInsert();
            slotWriter.moveFrom(slotTable, gapAnchor.toIndexFor(slotTable), false);
            slotWriter.endInsert();
        }

        /* renamed from: getAnchor-w8_IdGo, reason: not valid java name */
        public final int m2662getAnchorw8_IdGo() {
            return 0;
        }

        /* renamed from: getFixups-w8_IdGo, reason: not valid java name */
        public final int m2663getFixupsw8_IdGo() {
            return 2;
        }

        /* renamed from: getFromSlotTable-w8_IdGo, reason: not valid java name */
        public final int m2664getFromSlotTablew8_IdGo() {
            return 1;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "anchor" : i == 1 ? "from" : i == 2 ? "fixups" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MoveCurrentGroup extends Operation {
        public static final MoveCurrentGroup INSTANCE = new MoveCurrentGroup(1, 0, 2);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            slotWriter.moveGroup(((Operations.OpIterator) operationArgContainer).getInt(0));
        }

        public final int getOffset() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public String intParamName(int i) {
            return i == 0 ? "offset" : super.intParamName(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class MoveNode extends Operation {
        public static final MoveNode INSTANCE = new MoveNode(3, 0, 2);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            applier.move(opIterator.getInt(0), opIterator.getInt(1), opIterator.getInt(2));
        }

        public final int getCount() {
            return 2;
        }

        public final int getFrom() {
            return 0;
        }

        public final int getTo() {
            return 1;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public String intParamName(int i) {
            return i == 0 ? "from" : i == 1 ? "to" : i == 2 ? "count" : super.intParamName(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PostInsertNodeFixup extends Operation {
        public static final PostInsertNodeFixup INSTANCE = new PostInsertNodeFixup(1, 1);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            GapAnchor gapAnchor = (GapAnchor) opIterator.m2679getObjectPtLUHM(0);
            int i = opIterator.getInt(0);
            applier.up();
            applier.insertBottomUp(i, slotWriter.node(gapAnchor));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public GapAnchor getGroupAnchor(OperationArgContainer operationArgContainer, SlotWriter slotWriter) {
            return (GapAnchor) ((Operations.OpIterator) operationArgContainer).m2679getObjectPtLUHM(0);
        }

        /* renamed from: getGroupAnchor-w8_IdGo, reason: not valid java name */
        public final int m2665getGroupAnchorw8_IdGo() {
            return 0;
        }

        public final int getInsertIndex() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public String intParamName(int i) {
            return i == 0 ? "insertIndex" : super.intParamName(i);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "groupAnchor" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class ReleaseMovableGroupAtCurrent extends Operation {
        public static final ReleaseMovableGroupAtCurrent INSTANCE = new ReleaseMovableGroupAtCurrent(0, 3, 1);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            ControlledComposition controlledComposition = (ControlledComposition) opIterator.m2679getObjectPtLUHM(0);
            MovableContentStateReference movableContentStateReference = (MovableContentStateReference) opIterator.m2679getObjectPtLUHM(2);
            ((CompositionContext) opIterator.m2679getObjectPtLUHM(1)).movableContentStateReleased$runtime(movableContentStateReference, ComposerKt.extractMovableContentAtCurrent(controlledComposition, movableContentStateReference, slotWriter, null), applier);
        }

        /* renamed from: getComposition-w8_IdGo, reason: not valid java name */
        public final int m2666getCompositionw8_IdGo() {
            return 0;
        }

        /* renamed from: getParentCompositionContext-w8_IdGo, reason: not valid java name */
        public final int m2667getParentCompositionContextw8_IdGo() {
            return 1;
        }

        /* renamed from: getReference-w8_IdGo, reason: not valid java name */
        public final int m2668getReferencew8_IdGo() {
            return 2;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "composition" : i == 1 ? "parentCompositionContext" : i == 2 ? "reference" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Remember extends Operation {
        public static final Remember INSTANCE;

        static {
            int i = 1;
            INSTANCE = new Remember(0, i, i);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            ((RememberEventDispatcher) rememberManager).remembering((RememberObserverHolder) ((Operations.OpIterator) operationArgContainer).m2679getObjectPtLUHM(0));
        }

        /* renamed from: getValue-w8_IdGo, reason: not valid java name */
        public final int m2669getValuew8_IdGo() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "value" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class RememberPausingScope extends Operation {
        public static final RememberPausingScope INSTANCE;

        static {
            int i = 1;
            INSTANCE = new RememberPausingScope(0, i, i);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            ((RememberEventDispatcher) rememberManager).rememberPausingScope((RecomposeScopeImpl) ((Operations.OpIterator) operationArgContainer).m2679getObjectPtLUHM(0));
        }

        /* renamed from: getScope-w8_IdGo, reason: not valid java name */
        public final int m2670getScopew8_IdGo() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "scope" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RemoveCurrentGroup extends Operation {
        public static final RemoveCurrentGroup INSTANCE;

        static {
            int i = 0;
            INSTANCE = new RemoveCurrentGroup(i, i, 3);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            ComposerKt.removeCurrentGroup(slotWriter, rememberManager);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RemoveNode extends Operation {
        public static final RemoveNode INSTANCE;

        static {
            int i = 2;
            INSTANCE = new RemoveNode(i, 0, i);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            applier.remove(opIterator.getInt(0), opIterator.getInt(1));
        }

        public final int getCount() {
            return 1;
        }

        public final int getRemoveIndex() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public String intParamName(int i) {
            return i == 0 ? "removeIndex" : i == 1 ? "count" : super.intParamName(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class ResetSlots extends Operation {
        public static final ResetSlots INSTANCE;

        static {
            int i = 0;
            INSTANCE = new ResetSlots(i, i, 3);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            slotWriter.reset();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SideEffect extends Operation {
        public static final SideEffect INSTANCE;

        static {
            int i = 1;
            INSTANCE = new SideEffect(0, i, i);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            ((RememberEventDispatcher) rememberManager).sideEffect((Function0) ((Operations.OpIterator) operationArgContainer).m2679getObjectPtLUHM(0));
        }

        /* renamed from: getEffect-w8_IdGo, reason: not valid java name */
        public final int m2671getEffectw8_IdGo() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "effect" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class SkipToEndOfCurrentGroup extends Operation {
        public static final SkipToEndOfCurrentGroup INSTANCE;

        static {
            int i = 0;
            INSTANCE = new SkipToEndOfCurrentGroup(i, i, 3);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            slotWriter.skipToGroupEnd();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class StartResumingScope extends Operation {
        public static final StartResumingScope INSTANCE;

        static {
            int i = 1;
            INSTANCE = new StartResumingScope(0, i, i);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            ((RememberEventDispatcher) rememberManager).startResumingScope((RecomposeScopeImpl) ((Operations.OpIterator) operationArgContainer).m2679getObjectPtLUHM(0));
        }

        /* renamed from: getScope-w8_IdGo, reason: not valid java name */
        public final int m2672getScopew8_IdGo() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "scope" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TrimParentValues extends Operation {
        public static final TrimParentValues INSTANCE = new TrimParentValues(1, 0, 2);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            int i = ((Operations.OpIterator) operationArgContainer).getInt(0);
            int parent = slotWriter.getParent();
            int iSlotsStartIndex$runtime = slotWriter.slotsStartIndex$runtime(parent);
            int iSlotsEndIndex$runtime = slotWriter.slotsEndIndex$runtime(parent);
            for (int iMax = Math.max(iSlotsStartIndex$runtime, iSlotsEndIndex$runtime - i); iMax < iSlotsEndIndex$runtime; iMax++) {
                Object obj = slotWriter.slots[slotWriter.dataIndexToDataAddress(iMax)];
                if (obj instanceof RememberObserverHolder) {
                    ((RememberEventDispatcher) rememberManager).forgetting((RememberObserverHolder) obj);
                } else if (obj instanceof RecomposeScopeImpl) {
                    ((RecomposeScopeImpl) obj).release();
                }
            }
            slotWriter.trimTailSlots(i);
        }

        public final int getCount() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public String intParamName(int i) {
            return i == 0 ? "count" : super.intParamName(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UpdateAnchoredValue extends Operation {
        public static final UpdateAnchoredValue INSTANCE = new UpdateAnchoredValue(1, 2);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            Object objM2679getObjectPtLUHM = opIterator.m2679getObjectPtLUHM(0);
            GapAnchor gapAnchor = (GapAnchor) opIterator.m2679getObjectPtLUHM(1);
            int i = opIterator.getInt(0);
            if (objM2679getObjectPtLUHM instanceof RememberObserverHolder) {
                ((RememberEventDispatcher) rememberManager).remembering((RememberObserverHolder) objM2679getObjectPtLUHM);
            }
            Object obj = slotWriter.set(slotWriter.anchorIndex(gapAnchor), i, objM2679getObjectPtLUHM);
            if (obj instanceof RememberObserverHolder) {
                ((RememberEventDispatcher) rememberManager).forgetting((RememberObserverHolder) obj);
            } else if (obj instanceof RecomposeScopeImpl) {
                ((RecomposeScopeImpl) obj).release();
            }
        }

        /* renamed from: getAnchor-w8_IdGo, reason: not valid java name */
        public final int m2673getAnchorw8_IdGo() {
            return 1;
        }

        public final int getGroupSlotIndex() {
            return 0;
        }

        /* renamed from: getValue-w8_IdGo, reason: not valid java name */
        public final int m2674getValuew8_IdGo() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public String intParamName(int i) {
            return i == 0 ? "groupSlotIndex" : super.intParamName(i);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "value" : i == 1 ? "anchor" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UpdateAuxData extends Operation {
        public static final UpdateAuxData INSTANCE;

        static {
            int i = 1;
            INSTANCE = new UpdateAuxData(0, i, i);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            slotWriter.updateAux(((Operations.OpIterator) operationArgContainer).m2679getObjectPtLUHM(0));
        }

        /* renamed from: getData-w8_IdGo, reason: not valid java name */
        public final int m2675getDataw8_IdGo() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "data" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UpdateNode extends Operation {
        public static final UpdateNode INSTANCE = new UpdateNode(0, 2, 1);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            applier.apply((Function2) opIterator.m2679getObjectPtLUHM(1), opIterator.m2679getObjectPtLUHM(0));
        }

        /* renamed from: getBlock-w8_IdGo, reason: not valid java name */
        public final int m2676getBlockw8_IdGo() {
            return 1;
        }

        /* renamed from: getValue-w8_IdGo, reason: not valid java name */
        public final int m2677getValuew8_IdGo() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "value" : i == 1 ? "block" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class UpdateValue extends Operation {
        public static final UpdateValue INSTANCE = new UpdateValue(1, 1);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            Operations.OpIterator opIterator = (Operations.OpIterator) operationArgContainer;
            Object objM2679getObjectPtLUHM = opIterator.m2679getObjectPtLUHM(0);
            int i = opIterator.getInt(0);
            if (objM2679getObjectPtLUHM instanceof RememberObserverHolder) {
                ((RememberEventDispatcher) rememberManager).remembering((RememberObserverHolder) objM2679getObjectPtLUHM);
            }
            Object obj = slotWriter.set(slotWriter.getCurrentGroup(), i, objM2679getObjectPtLUHM);
            if (obj instanceof RememberObserverHolder) {
                ((RememberEventDispatcher) rememberManager).forgetting((RememberObserverHolder) obj);
            } else if (obj instanceof RecomposeScopeImpl) {
                ((RecomposeScopeImpl) obj).release();
            }
        }

        public final int getGroupSlotIndex() {
            return 0;
        }

        /* renamed from: getValue-w8_IdGo, reason: not valid java name */
        public final int m2678getValuew8_IdGo() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public String intParamName(int i) {
            return i == 0 ? "groupSlotIndex" : super.intParamName(i);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        /* renamed from: objectParamName-PtL-UHM */
        public String mo2640objectParamNamePtLUHM(int i) {
            return i == 0 ? "value" : super.mo2640objectParamNamePtLUHM(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Ups extends Operation {
        public static final Ups INSTANCE = new Ups(1, 0, 2);

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            int i = ((Operations.OpIterator) operationArgContainer).getInt(0);
            for (int i2 = 0; i2 < i; i2++) {
                applier.up();
            }
        }

        public final int getCount() {
            return 0;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public String intParamName(int i) {
            return i == 0 ? "count" : super.intParamName(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class UseCurrentNode extends Operation {
        public static final UseCurrentNode INSTANCE;

        static {
            int i = 0;
            INSTANCE = new UseCurrentNode(i, i, 3);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.Operation
        public void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
            applier.reuse();
        }
    }

    public /* synthetic */ Operation(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public abstract void execute(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext);

    public final void executeWithComposeStackTrace(OperationArgContainer operationArgContainer, Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
        GapAnchor groupAnchor = getGroupAnchor(operationArgContainer, slotWriter);
        try {
            execute(operationArgContainer, applier, slotWriter, rememberManager, operationErrorContext);
        } finally {
        }
    }

    public GapAnchor getGroupAnchor(OperationArgContainer operationArgContainer, SlotWriter slotWriter) {
        return null;
    }

    public final int getInts() {
        return this.ints;
    }

    public final String getName() {
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        return simpleName == null ? "" : simpleName;
    }

    public final int getObjects() {
        return this.objects;
    }

    public String intParamName(int i) {
        return TransferableContent$Source$$ExternalSyntheticOutline0.m("IntParameter(", i, ')');
    }

    /* renamed from: objectParamName-PtL-UHM, reason: not valid java name */
    public String mo2640objectParamNamePtLUHM(int i) {
        return TransferableContent$Source$$ExternalSyntheticOutline0.m("ObjectParameter(", i, ')');
    }

    public String toString() {
        return getName();
    }

    public Operation(int i, int i2) {
        this.ints = i;
        this.objects = i2;
    }
}
