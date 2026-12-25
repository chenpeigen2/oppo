package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.qs.panels.ui.compose.selection.PlacementEvent;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MutableSelectionState {
    private final MutableState selection$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState placementEnabled$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState placementEvent$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState$tileStateFor$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MutableSelectionState.this.tileStateFor(null, null, false, this);
        }
    }

    private final void setPlacementEnabled(boolean z) {
        this.placementEnabled$delegate.setValue(Boolean.valueOf(z));
    }

    private final void setSelection(TileSpec tileSpec) {
        this.selection$delegate.setValue(tileSpec);
    }

    public final void enterPlacementMode(TileSpec tileSpec) {
        setSelection(tileSpec);
        setPlacementEnabled(true);
    }

    public final boolean getPlacementEnabled() {
        return ((Boolean) this.placementEnabled$delegate.getValue()).booleanValue();
    }

    public final PlacementEvent getPlacementEvent() {
        return (PlacementEvent) this.placementEvent$delegate.getValue();
    }

    public final boolean getSelected() {
        return getSelection() != null;
    }

    public final TileSpec getSelection() {
        return (TileSpec) this.selection$delegate.getValue();
    }

    public final void onTap(TileSpec tileSpec) {
        if (getPlacementEnabled() && Intrinsics.areEqual(getSelection(), tileSpec)) {
            setPlacementEnabled(false);
        } else if (getPlacementEnabled()) {
            placeTileAt(tileSpec);
        } else {
            select(tileSpec);
        }
    }

    public final void placeTileAt(TileSpec tileSpec) {
        if (getPlacementEnabled()) {
            TileSpec selection = getSelection();
            if (selection != null) {
                setPlacementEvent(new PlacementEvent.PlaceToTileSpec(selection, tileSpec));
            }
            setPlacementEnabled(false);
        }
    }

    public final void select(TileSpec tileSpec) {
        setSelection(tileSpec);
    }

    public final void setPlacementEvent(PlacementEvent placementEvent) {
        this.placementEvent$delegate.setValue(placementEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object tileStateFor(com.android.systemui.qs.pipeline.shared.TileSpec r5, com.android.systemui.qs.panels.ui.compose.selection.TileState r6, boolean r7, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState$tileStateFor$1 r0 = (com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState$tileStateFor$1 r0 = new com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState$tileStateFor$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            java.lang.Object r4 = r0.L$1
            com.android.systemui.qs.panels.ui.compose.selection.TileState r4 = (com.android.systemui.qs.panels.ui.compose.selection.TileState) r4
            java.lang.Object r4 = r0.L$0
            com.android.systemui.qs.pipeline.shared.TileSpec r4 = (com.android.systemui.qs.pipeline.shared.TileSpec) r4
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7e
        L31:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r4.getPlacementEnabled()
            if (r8 == 0) goto L4e
            com.android.systemui.qs.pipeline.shared.TileSpec r8 = r4.getSelection()
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r5)
            if (r8 == 0) goto L4e
            com.android.systemui.qs.panels.ui.compose.selection.TileState r4 = com.android.systemui.qs.panels.ui.compose.selection.TileState.Placeable
            return r4
        L4e:
            boolean r8 = r4.getPlacementEnabled()
            if (r8 == 0) goto L57
            com.android.systemui.qs.panels.ui.compose.selection.TileState r4 = com.android.systemui.qs.panels.ui.compose.selection.TileState.GreyedOut
            return r4
        L57:
            com.android.systemui.qs.pipeline.shared.TileSpec r4 = r4.getSelection()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L81
            com.android.systemui.qs.panels.ui.compose.selection.TileState r4 = com.android.systemui.qs.panels.ui.compose.selection.TileState.New
            if (r6 != r4) goto L7e
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r4
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r4
            r0.Z$0 = r7
            r0.label = r3
            r4 = 250(0xfa, double:1.235E-321)
            java.lang.Object r4 = kotlinx.coroutines.DelayKt.delay(r4, r0)
            if (r4 != r1) goto L7e
            return r1
        L7e:
            com.android.systemui.qs.panels.ui.compose.selection.TileState r4 = com.android.systemui.qs.panels.ui.compose.selection.TileState.Selected
            return r4
        L81:
            if (r7 == 0) goto L86
            com.android.systemui.qs.panels.ui.compose.selection.TileState r4 = com.android.systemui.qs.panels.ui.compose.selection.TileState.Removable
            return r4
        L86:
            com.android.systemui.qs.panels.ui.compose.selection.TileState r4 = com.android.systemui.qs.panels.ui.compose.selection.TileState.None
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState.tileStateFor(com.android.systemui.qs.pipeline.shared.TileSpec, com.android.systemui.qs.panels.ui.compose.selection.TileState, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void togglePlacementMode(TileSpec tileSpec) {
        if (getPlacementEnabled()) {
            setPlacementEnabled(false);
        } else {
            enterPlacementMode(tileSpec);
        }
    }

    public final void toggleSelection(TileSpec tileSpec) {
        if (Intrinsics.areEqual(getSelection(), tileSpec)) {
            unSelect();
        } else {
            select(tileSpec);
        }
    }

    public final void unSelect() {
        setSelection(null);
        setPlacementEnabled(false);
    }

    public final void onTap(int i) {
        if (getPlacementEnabled()) {
            TileSpec selection = getSelection();
            if (selection != null) {
                setPlacementEvent(new PlacementEvent.PlaceToIndex(selection, i));
            }
            setPlacementEnabled(false);
        }
    }
}
