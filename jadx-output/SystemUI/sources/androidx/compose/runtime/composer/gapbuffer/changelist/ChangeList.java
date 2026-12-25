package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Changes;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.ControlledComposition;
import androidx.compose.runtime.MovableContentState;
import androidx.compose.runtime.MovableContentStateReference;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RememberObserverHolder;
import androidx.compose.runtime.SlotStorage;
import androidx.compose.runtime.composer.RememberManager;
import androidx.compose.runtime.composer.gapbuffer.GapAnchor;
import androidx.compose.runtime.composer.gapbuffer.SlotTable;
import androidx.compose.runtime.composer.gapbuffer.SlotTableKt;
import androidx.compose.runtime.composer.gapbuffer.SlotWriter;
import androidx.compose.runtime.composer.gapbuffer.changelist.Operation;
import androidx.compose.runtime.composer.gapbuffer.changelist.Operations;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.tooling.CompositionErrorContextImpl;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ChangeList extends Changes {
    private final Operations operations = new Operations();

    @Override // androidx.compose.runtime.Changes
    public final void clear() {
        this.operations.clear();
    }

    @Override // androidx.compose.runtime.Changes
    public void execute(SlotStorage slotStorage, Applier applier, RememberManager rememberManager, CompositionErrorContextImpl compositionErrorContextImpl) {
        SlotWriter slotWriterOpenWriter = SlotTableKt.asGapBufferSlotTable(slotStorage).openWriter();
        try {
            executeAndFlushAllPendingChanges(applier, slotWriterOpenWriter, rememberManager, compositionErrorContextImpl);
            slotWriterOpenWriter.close(true);
        } catch (Throwable th) {
            slotWriterOpenWriter.close(false);
            throw th;
        }
    }

    public final void executeAndFlushAllPendingChanges(Applier applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
        this.operations.executeAndFlushAllPendingOperations(applier, slotWriter, rememberManager, operationErrorContext);
    }

    public final int getSize() {
        return this.operations.getSize();
    }

    @Override // androidx.compose.runtime.Changes
    public final boolean isEmpty() {
        return this.operations.getSize() == 0;
    }

    public final void pushAdvanceSlotsBy(int i) {
        Operations operations = this.operations;
        Operation.AdvanceSlotsBy advanceSlotsBy = Operation.AdvanceSlotsBy.INSTANCE;
        operations.pushOp(advanceSlotsBy);
        Operations operationsM2680constructorimpl = Operations.WriteScope.m2680constructorimpl(operations);
        operationsM2680constructorimpl.intArgs[operationsM2680constructorimpl.intArgsSize - operationsM2680constructorimpl.opCodes[operationsM2680constructorimpl.opCodesSize - 1].getInts()] = i;
        operations.ensureAllArgumentsPushedFor(advanceSlotsBy);
    }

    public final void pushAppendValue(GapAnchor gapAnchor, Object obj) {
        Operations operations = this.operations;
        Operation.AppendValue appendValue = Operation.AppendValue.INSTANCE;
        operations.pushOp(appendValue);
        Operations.WriteScope.m2683setObjectsEsEZvaA(Operations.WriteScope.m2680constructorimpl(operations), 0, gapAnchor, 1, obj);
        operations.ensureAllArgumentsPushedFor(appendValue);
    }

    public final void pushCopyNodesToNewAnchorLocation(List<? extends Object> list, IntRef intRef) {
        if (list.isEmpty()) {
            return;
        }
        Operations operations = this.operations;
        Operation.CopyNodesToNewAnchorLocation copyNodesToNewAnchorLocation = Operation.CopyNodesToNewAnchorLocation.INSTANCE;
        operations.pushOp(copyNodesToNewAnchorLocation);
        Operations.WriteScope.m2683setObjectsEsEZvaA(Operations.WriteScope.m2680constructorimpl(operations), 1, list, 0, intRef);
        operations.ensureAllArgumentsPushedFor(copyNodesToNewAnchorLocation);
    }

    public final void pushCopySlotTableToAnchorLocation(MovableContentState movableContentState, CompositionContext compositionContext, MovableContentStateReference movableContentStateReference, MovableContentStateReference movableContentStateReference2) {
        Operations operations = this.operations;
        Operation.CopySlotTableToAnchorLocation copySlotTableToAnchorLocation = Operation.CopySlotTableToAnchorLocation.INSTANCE;
        operations.pushOp(copySlotTableToAnchorLocation);
        Operations operationsM2680constructorimpl = Operations.WriteScope.m2680constructorimpl(operations);
        int objects = operationsM2680constructorimpl.objectArgsSize - operationsM2680constructorimpl.opCodes[operationsM2680constructorimpl.opCodesSize - 1].getObjects();
        Object[] objArr = operationsM2680constructorimpl.objectArgs;
        objArr[objects] = movableContentState;
        objArr[objects + 1] = compositionContext;
        objArr[objects + 3] = movableContentStateReference2;
        objArr[objects + 2] = movableContentStateReference;
        operations.ensureAllArgumentsPushedFor(copySlotTableToAnchorLocation);
    }

    public final void pushDeactivateCurrentGroup() {
        this.operations.push(Operation.DeactivateCurrentGroup.INSTANCE);
    }

    public final void pushDetermineMovableContentNodeIndex(IntRef intRef, GapAnchor gapAnchor) {
        Operations operations = this.operations;
        Operation.DetermineMovableContentNodeIndex determineMovableContentNodeIndex = Operation.DetermineMovableContentNodeIndex.INSTANCE;
        operations.pushOp(determineMovableContentNodeIndex);
        Operations.WriteScope.m2683setObjectsEsEZvaA(Operations.WriteScope.m2680constructorimpl(operations), 0, intRef, 1, gapAnchor);
        operations.ensureAllArgumentsPushedFor(determineMovableContentNodeIndex);
    }

    public final void pushDowns(Object[] objArr) {
        if (objArr.length == 0) {
            return;
        }
        Operations operations = this.operations;
        Operation.Downs downs = Operation.Downs.INSTANCE;
        operations.pushOp(downs);
        Operations.WriteScope.m2682setObjectsGr0YRc(Operations.WriteScope.m2680constructorimpl(operations), 0, objArr);
        operations.ensureAllArgumentsPushedFor(downs);
    }

    public final void pushEndCompositionScope(Function1 function1, Composition composition) {
        Operations operations = this.operations;
        Operation.EndCompositionScope endCompositionScope = Operation.EndCompositionScope.INSTANCE;
        operations.pushOp(endCompositionScope);
        Operations.WriteScope.m2683setObjectsEsEZvaA(Operations.WriteScope.m2680constructorimpl(operations), 0, function1, 1, composition);
        operations.ensureAllArgumentsPushedFor(endCompositionScope);
    }

    public final void pushEndCurrentGroup() {
        this.operations.push(Operation.EndCurrentGroup.INSTANCE);
    }

    public final void pushEndMovableContentPlacement() {
        this.operations.push(Operation.EndMovableContentPlacement.INSTANCE);
    }

    public final void pushEndResumingScope(RecomposeScopeImpl recomposeScopeImpl) {
        Operations operations = this.operations;
        Operation.EndResumingScope endResumingScope = Operation.EndResumingScope.INSTANCE;
        operations.pushOp(endResumingScope);
        Operations.WriteScope.m2682setObjectsGr0YRc(Operations.WriteScope.m2680constructorimpl(operations), 0, recomposeScopeImpl);
        operations.ensureAllArgumentsPushedFor(endResumingScope);
    }

    public final void pushEnsureGroupStarted(GapAnchor gapAnchor) {
        Operations operations = this.operations;
        Operation.EnsureGroupStarted ensureGroupStarted = Operation.EnsureGroupStarted.INSTANCE;
        operations.pushOp(ensureGroupStarted);
        Operations.WriteScope.m2682setObjectsGr0YRc(Operations.WriteScope.m2680constructorimpl(operations), 0, gapAnchor);
        operations.ensureAllArgumentsPushedFor(ensureGroupStarted);
    }

    public final void pushEnsureRootStarted() {
        this.operations.push(Operation.EnsureRootGroupStarted.INSTANCE);
    }

    public final void pushExecuteOperationsIn(ChangeList changeList, IntRef intRef) {
        if (changeList.isEmpty()) {
            return;
        }
        Operations operations = this.operations;
        Operation.ApplyChangeList applyChangeList = Operation.ApplyChangeList.INSTANCE;
        operations.pushOp(applyChangeList);
        Operations.WriteScope.m2683setObjectsEsEZvaA(Operations.WriteScope.m2680constructorimpl(operations), 0, changeList, 1, intRef);
        operations.ensureAllArgumentsPushedFor(applyChangeList);
    }

    public final void pushInsertSlots(GapAnchor gapAnchor, SlotTable slotTable) {
        Operations operations = this.operations;
        Operation.InsertSlots insertSlots = Operation.InsertSlots.INSTANCE;
        operations.pushOp(insertSlots);
        Operations.WriteScope.m2683setObjectsEsEZvaA(Operations.WriteScope.m2680constructorimpl(operations), 0, gapAnchor, 1, slotTable);
        operations.ensureAllArgumentsPushedFor(insertSlots);
    }

    public final void pushMoveCurrentGroup(int i) {
        Operations operations = this.operations;
        Operation.MoveCurrentGroup moveCurrentGroup = Operation.MoveCurrentGroup.INSTANCE;
        operations.pushOp(moveCurrentGroup);
        Operations operationsM2680constructorimpl = Operations.WriteScope.m2680constructorimpl(operations);
        operationsM2680constructorimpl.intArgs[operationsM2680constructorimpl.intArgsSize - operationsM2680constructorimpl.opCodes[operationsM2680constructorimpl.opCodesSize - 1].getInts()] = i;
        operations.ensureAllArgumentsPushedFor(moveCurrentGroup);
    }

    public final void pushMoveNode(int i, int i2, int i3) {
        Operations operations = this.operations;
        Operation.MoveNode moveNode = Operation.MoveNode.INSTANCE;
        operations.pushOp(moveNode);
        Operations operationsM2680constructorimpl = Operations.WriteScope.m2680constructorimpl(operations);
        int ints = operationsM2680constructorimpl.intArgsSize - operationsM2680constructorimpl.opCodes[operationsM2680constructorimpl.opCodesSize - 1].getInts();
        int[] iArr = operationsM2680constructorimpl.intArgs;
        iArr[ints + 1] = i;
        iArr[ints] = i2;
        iArr[ints + 2] = i3;
        operations.ensureAllArgumentsPushedFor(moveNode);
    }

    public final void pushReleaseMovableGroupAtCurrent(ControlledComposition controlledComposition, CompositionContext compositionContext, MovableContentStateReference movableContentStateReference) {
        Operations operations = this.operations;
        Operation.ReleaseMovableGroupAtCurrent releaseMovableGroupAtCurrent = Operation.ReleaseMovableGroupAtCurrent.INSTANCE;
        operations.pushOp(releaseMovableGroupAtCurrent);
        Operations.WriteScope.m2684setObjectsJOGOPjs(Operations.WriteScope.m2680constructorimpl(operations), controlledComposition, compositionContext, movableContentStateReference);
        operations.ensureAllArgumentsPushedFor(releaseMovableGroupAtCurrent);
    }

    public final void pushRemember(RememberObserverHolder rememberObserverHolder) {
        Operations operations = this.operations;
        Operation.Remember remember = Operation.Remember.INSTANCE;
        operations.pushOp(remember);
        Operations.WriteScope.m2682setObjectsGr0YRc(Operations.WriteScope.m2680constructorimpl(operations), 0, rememberObserverHolder);
        operations.ensureAllArgumentsPushedFor(remember);
    }

    public final void pushRememberPausingScope(RecomposeScopeImpl recomposeScopeImpl) {
        Operations operations = this.operations;
        Operation.RememberPausingScope rememberPausingScope = Operation.RememberPausingScope.INSTANCE;
        operations.pushOp(rememberPausingScope);
        Operations.WriteScope.m2682setObjectsGr0YRc(Operations.WriteScope.m2680constructorimpl(operations), 0, recomposeScopeImpl);
        operations.ensureAllArgumentsPushedFor(rememberPausingScope);
    }

    public final void pushRemoveCurrentGroup() {
        this.operations.push(Operation.RemoveCurrentGroup.INSTANCE);
    }

    public final void pushRemoveNode(int i, int i2) {
        Operations operations = this.operations;
        Operation.RemoveNode removeNode = Operation.RemoveNode.INSTANCE;
        operations.pushOp(removeNode);
        Operations operationsM2680constructorimpl = Operations.WriteScope.m2680constructorimpl(operations);
        int ints = operationsM2680constructorimpl.intArgsSize - operationsM2680constructorimpl.opCodes[operationsM2680constructorimpl.opCodesSize - 1].getInts();
        int[] iArr = operationsM2680constructorimpl.intArgs;
        iArr[ints] = i;
        iArr[ints + 1] = i2;
        operations.ensureAllArgumentsPushedFor(removeNode);
    }

    public final void pushResetSlots() {
        this.operations.push(Operation.ResetSlots.INSTANCE);
    }

    public final void pushSideEffect(Function0 function0) {
        Operations operations = this.operations;
        Operation.SideEffect sideEffect = Operation.SideEffect.INSTANCE;
        operations.pushOp(sideEffect);
        Operations.WriteScope.m2682setObjectsGr0YRc(Operations.WriteScope.m2680constructorimpl(operations), 0, function0);
        operations.ensureAllArgumentsPushedFor(sideEffect);
    }

    public final void pushSkipToEndOfCurrentGroup() {
        this.operations.push(Operation.SkipToEndOfCurrentGroup.INSTANCE);
    }

    public final void pushStartResumingScope(RecomposeScopeImpl recomposeScopeImpl) {
        Operations operations = this.operations;
        Operation.StartResumingScope startResumingScope = Operation.StartResumingScope.INSTANCE;
        operations.pushOp(startResumingScope);
        Operations.WriteScope.m2682setObjectsGr0YRc(Operations.WriteScope.m2680constructorimpl(operations), 0, recomposeScopeImpl);
        operations.ensureAllArgumentsPushedFor(startResumingScope);
    }

    public final void pushTrimValues(int i) {
        Operations operations = this.operations;
        Operation.TrimParentValues trimParentValues = Operation.TrimParentValues.INSTANCE;
        operations.pushOp(trimParentValues);
        Operations operationsM2680constructorimpl = Operations.WriteScope.m2680constructorimpl(operations);
        operationsM2680constructorimpl.intArgs[operationsM2680constructorimpl.intArgsSize - operationsM2680constructorimpl.opCodes[operationsM2680constructorimpl.opCodesSize - 1].getInts()] = i;
        operations.ensureAllArgumentsPushedFor(trimParentValues);
    }

    public final void pushUpdateAnchoredValue(Object obj, GapAnchor gapAnchor, int i) {
        Operations operations = this.operations;
        Operation.UpdateAnchoredValue updateAnchoredValue = Operation.UpdateAnchoredValue.INSTANCE;
        operations.pushOp(updateAnchoredValue);
        Operations operationsM2680constructorimpl = Operations.WriteScope.m2680constructorimpl(operations);
        Operations.WriteScope.m2683setObjectsEsEZvaA(operationsM2680constructorimpl, 0, obj, 1, gapAnchor);
        operationsM2680constructorimpl.intArgs[operationsM2680constructorimpl.intArgsSize - operationsM2680constructorimpl.opCodes[operationsM2680constructorimpl.opCodesSize - 1].getInts()] = i;
        operations.ensureAllArgumentsPushedFor(updateAnchoredValue);
    }

    public final void pushUpdateAuxData(Object obj) {
        Operations operations = this.operations;
        Operation.UpdateAuxData updateAuxData = Operation.UpdateAuxData.INSTANCE;
        operations.pushOp(updateAuxData);
        Operations.WriteScope.m2682setObjectsGr0YRc(Operations.WriteScope.m2680constructorimpl(operations), 0, obj);
        operations.ensureAllArgumentsPushedFor(updateAuxData);
    }

    public final <T, V> void pushUpdateNode(V v, Function2 function2) {
        Operations operations = this.operations;
        Operation.UpdateNode updateNode = Operation.UpdateNode.INSTANCE;
        operations.pushOp(updateNode);
        Operations operationsM2680constructorimpl = Operations.WriteScope.m2680constructorimpl(operations);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function2);
        Operations.WriteScope.m2683setObjectsEsEZvaA(operationsM2680constructorimpl, 0, v, 1, function2);
        operations.ensureAllArgumentsPushedFor(updateNode);
    }

    public final void pushUpdateValue(Object obj, int i) {
        Operations operations = this.operations;
        Operation.UpdateValue updateValue = Operation.UpdateValue.INSTANCE;
        operations.pushOp(updateValue);
        Operations operationsM2680constructorimpl = Operations.WriteScope.m2680constructorimpl(operations);
        Operations.WriteScope.m2682setObjectsGr0YRc(operationsM2680constructorimpl, 0, obj);
        operationsM2680constructorimpl.intArgs[operationsM2680constructorimpl.intArgsSize - operationsM2680constructorimpl.opCodes[operationsM2680constructorimpl.opCodesSize - 1].getInts()] = i;
        operations.ensureAllArgumentsPushedFor(updateValue);
    }

    public final void pushUps(int i) {
        Operations operations = this.operations;
        Operation.Ups ups = Operation.Ups.INSTANCE;
        operations.pushOp(ups);
        Operations operationsM2680constructorimpl = Operations.WriteScope.m2680constructorimpl(operations);
        operationsM2680constructorimpl.intArgs[operationsM2680constructorimpl.intArgsSize - operationsM2680constructorimpl.opCodes[operationsM2680constructorimpl.opCodesSize - 1].getInts()] = i;
        operations.ensureAllArgumentsPushedFor(ups);
    }

    public final void pushUseNode(Object obj) {
        if (obj instanceof ComposeNodeLifecycleCallback) {
            this.operations.push(Operation.UseCurrentNode.INSTANCE);
        }
    }

    @Override // androidx.compose.runtime.composer.DebugStringFormattable
    public String toDebugString(String str) {
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m("ChangeList instance containing ");
        sbM.append(getSize());
        sbM.append(" operations");
        if (sbM.length() > 0) {
            sbM.append(":\n");
            sbM.append(this.operations.toDebugString(str));
        }
        return sbM.toString();
    }

    public final void pushInsertSlots(GapAnchor gapAnchor, SlotTable slotTable, FixupList fixupList) {
        Operations operations = this.operations;
        Operation.InsertSlotsWithFixups insertSlotsWithFixups = Operation.InsertSlotsWithFixups.INSTANCE;
        operations.pushOp(insertSlotsWithFixups);
        Operations.WriteScope.m2684setObjectsJOGOPjs(Operations.WriteScope.m2680constructorimpl(operations), gapAnchor, slotTable, fixupList);
        operations.ensureAllArgumentsPushedFor(insertSlotsWithFixups);
    }
}
