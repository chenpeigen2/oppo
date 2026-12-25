package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.State;
import com.android.systemui.haptics.msdl.qs.TileHapticsViewModel;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.PaginatableGridLayout;
import com.android.systemui.qs.panels.ui.compose.infinitegrid.EditAction;
import com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate;
import com.android.systemui.qs.panels.ui.viewmodel.DetailsViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.IconTilesViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridSnapshotViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.TextFeedbackContentViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InfiniteGridLayout implements PaginatableGridLayout {
    private final DetailsViewModel detailsViewModel;
    private final IconTilesViewModel iconTilesViewModel;
    private final TextFeedbackContentViewModel.Factory textFeedbackContentViewModelFactory;
    private final TileHapticsViewModel.Factory tileHapticsViewModelFactory;
    private final InfiniteGridViewModel.Factory viewModelFactory;

    /* JADX WARN: Removed duplicated region for block: B:20:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit $r8$lambda$QykfW7_b_26IMr8GFXh1gJmSw9k(com.android.systemui.qs.panels.shared.model.SizedTileImpl r20, com.android.systemui.qs.panels.ui.compose.infinitegrid.InfiniteGridLayout r21, java.util.List r22, int r23, int r24, int r25, boolean r26, boolean r27, com.android.systemui.qs.panels.ui.viewmodel.TextFeedbackContentViewModel r28, com.android.compose.animation.scene.ContentScope r29, androidx.compose.runtime.State r30, kotlinx.coroutines.CoroutineScope r31, kotlin.jvm.functions.Function0 r32, boolean r33, androidx.compose.runtime.Composer r34, int r35) {
        /*
            r0 = r21
            r1 = r30
            r12 = r34
            r2 = r35
            r3 = r2 & 17
            r4 = 16
            r5 = 1
            if (r3 == r4) goto L11
            r3 = r5
            goto L12
        L11:
            r3 = 0
        L12:
            r4 = r2 & 1
            boolean r3 = r12.shouldExecute(r3, r4)
            if (r3 == 0) goto Lcd
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L29
            r3 = -1
            java.lang.String r4 = "com.android.systemui.qs.panels.ui.compose.infinitegrid.InfiniteGridLayout.TileGrid.<anonymous>.<anonymous> (InfiniteGridLayout.kt:113)"
            r6 = -81839(0xfffffffffffec051, float:NaN)
            androidx.compose.runtime.ComposerKt.traceEventStart(r6, r2, r3, r4)
        L29:
            java.lang.Object r2 = r20.getTile()
            com.android.systemui.qs.panels.ui.viewmodel.TileViewModel r2 = (com.android.systemui.qs.panels.ui.viewmodel.TileViewModel) r2
            com.android.systemui.qs.panels.ui.viewmodel.IconTilesViewModel r3 = r0.iconTilesViewModel
            java.lang.Object r4 = r20.getTile()
            com.android.systemui.qs.panels.ui.viewmodel.TileViewModel r4 = (com.android.systemui.qs.panels.ui.viewmodel.TileViewModel) r4
            com.android.systemui.qs.pipeline.shared.TileSpec r4 = r4.getSpec()
            boolean r3 = r3.isIconTile(r4)
            com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$Factory r6 = r0.tileHapticsViewModelFactory
            r14 = r20
            r13 = r22
            r15 = r23
            r16 = r24
            r17 = r25
            r18 = r26
            r19 = r27
            com.android.systemui.qs.panels.ui.compose.BounceableInfo r4 = com.android.systemui.qs.panels.ui.compose.BounceableInfoKt.bounceableInfo(r13, r14, r15, r16, r17, r18, r19)
            com.android.systemui.qs.panels.ui.viewmodel.DetailsViewModel r10 = r0.detailsViewModel
            r0 = r28
            boolean r7 = r12.changedInstance(r0)
            java.lang.Object r8 = r12.rememberedValue()
            if (r7 != 0) goto L69
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r8 != r7) goto L89
        L69:
            com.android.systemui.qs.panels.ui.compose.infinitegrid.InfiniteGridLayout$TileGrid$2$1$1$1 r7 = new com.android.systemui.qs.panels.ui.compose.infinitegrid.InfiniteGridLayout$TileGrid$2$1$1$1
            java.lang.String r8 = "requestShowFeedback(Lcom/android/systemui/qs/pipeline/shared/TileSpec;)V"
            r9 = 0
            r11 = 1
            java.lang.Class<com.android.systemui.qs.panels.ui.viewmodel.TextFeedbackContentViewModel> r13 = com.android.systemui.qs.panels.ui.viewmodel.TextFeedbackContentViewModel.class
            java.lang.String r14 = "requestShowFeedback"
            r22 = r0
            r20 = r7
            r25 = r8
            r26 = r9
            r21 = r11
            r23 = r13
            r24 = r14
            r20.<init>(r21, r22, r23, r24, r25, r26)
            r8 = r20
            r12.updateRememberedValue(r8)
        L89:
            kotlin.reflect.KFunction r8 = (kotlin.reflect.KFunction) r8
            boolean r0 = r12.changed(r1)
            java.lang.Object r7 = r12.rememberedValue()
            if (r0 != 0) goto L9d
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r7 != r0) goto Laa
        L9d:
            com.android.systemui.qs.panels.ui.compose.infinitegrid.InfiniteGridLayout$$ExternalSyntheticLambda9 r7 = new com.android.systemui.qs.panels.ui.compose.infinitegrid.InfiniteGridLayout$$ExternalSyntheticLambda9
            r7.<init>(r5)
            r7.f$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r12.updateRememberedValue(r7)
        Laa:
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            r9 = r8
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            r14 = 0
            r15 = 64
            r1 = r2
            r2 = r3
            r3 = r7
            r7 = 0
            r13 = 0
            r0 = r29
            r8 = r32
            r11 = r33
            r5 = r4
            r4 = r31
            com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt.Tile(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Ld0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Ld0
        Lcd:
            r34.skipToGroupEnd()
        Ld0:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.InfiniteGridLayout.$r8$lambda$QykfW7_b_26IMr8GFXh1gJmSw9k(com.android.systemui.qs.panels.shared.model.SizedTileImpl, com.android.systemui.qs.panels.ui.compose.infinitegrid.InfiniteGridLayout, java.util.List, int, int, int, boolean, boolean, com.android.systemui.qs.panels.ui.viewmodel.TextFeedbackContentViewModel, com.android.compose.animation.scene.ContentScope, androidx.compose.runtime.State, kotlinx.coroutines.CoroutineScope, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public static Unit $r8$lambda$yURLkXq8H9ANE11JPOIWEAiBYYc(InfiniteGridSnapshotViewModel infiniteGridSnapshotViewModel, Function2 function2, EditTileListState editTileListState, Function1 function1, QSResetDialogDelegate qSResetDialogDelegate, InfiniteGridLayout infiniteGridLayout, Function1 function12, State state, State state2, EditAction editAction) {
        if (!Intrinsics.areEqual(editAction, EditAction.ResetGrid.INSTANCE)) {
            List list = (List) state.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((EditTileViewModel) it.next()).getTileSpec());
            }
            infiniteGridSnapshotViewModel.takeSnapshot(arrayList, (Set) state2.getValue());
        }
        if (editAction instanceof EditAction.AddTile) {
            function2.invoke(((EditAction.AddTile) editAction).getTileSpec(), Integer.valueOf(editTileListState.tileSpecs().size()));
        } else if (editAction instanceof EditAction.InsertTile) {
            EditAction.InsertTile insertTile = (EditAction.InsertTile) editAction;
            function2.invoke(insertTile.getTileSpec(), Integer.valueOf(insertTile.getPosition()));
        } else if (editAction instanceof EditAction.RemoveTile) {
            function1.invoke(((EditAction.RemoveTile) editAction).getTileSpec());
        } else if (Intrinsics.areEqual(editAction, EditAction.ResetGrid.INSTANCE)) {
            qSResetDialogDelegate.showDialog();
        } else if (editAction instanceof EditAction.ResizeTile) {
            EditAction.ResizeTile resizeTile = (EditAction.ResizeTile) editAction;
            infiniteGridLayout.iconTilesViewModel.resize(resizeTile.getTileSpec(), resizeTile.getToIcon());
        } else {
            if (!(editAction instanceof EditAction.SetTiles)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            function12.invoke(((EditAction.SetTiles) editAction).getTileSpecs());
        }
        return Unit.INSTANCE;
    }

    public InfiniteGridLayout(DetailsViewModel detailsViewModel, IconTilesViewModel iconTilesViewModel, InfiniteGridViewModel.Factory factory, TextFeedbackContentViewModel.Factory factory2, TileHapticsViewModel.Factory factory3) {
        this.detailsViewModel = detailsViewModel;
        this.iconTilesViewModel = iconTilesViewModel;
        this.viewModelFactory = factory;
        this.textFeedbackContentViewModelFactory = factory2;
        this.tileHapticsViewModelFactory = factory3;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017f  */
    @Override // com.android.systemui.qs.panels.ui.compose.PaginatableGridLayout, com.android.systemui.qs.panels.ui.compose.GridLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void EditTileGrid(java.util.List<com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel> r27, androidx.compose.ui.Modifier r28, kotlin.jvm.functions.Function2 r29, kotlin.jvm.functions.Function1 r30, kotlin.jvm.functions.Function1 r31, kotlin.jvm.functions.Function0 r32, androidx.compose.runtime.Composer r33, int r34) {
        /*
            Method dump skipped, instructions count: 949
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.InfiniteGridLayout.EditTileGrid(java.util.List, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0116  */
    @Override // com.android.systemui.qs.panels.ui.compose.PaginatableGridLayout, com.android.systemui.qs.panels.ui.compose.GridLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void TileGrid(com.android.compose.animation.scene.ContentScope r25, java.util.List<com.android.systemui.qs.panels.ui.viewmodel.TileViewModel> r26, androidx.compose.ui.Modifier r27, kotlin.jvm.functions.Function0 r28, boolean r29, androidx.compose.runtime.Composer r30, int r31) {
        /*
            Method dump skipped, instructions count: 776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.InfiniteGridLayout.TileGrid(com.android.compose.animation.scene.ContentScope, java.util.List, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.Composer, int):void");
    }

    @Override // com.android.systemui.qs.panels.ui.compose.PaginatableGridLayout
    public InfiniteGridViewModel.Factory getViewModelFactory() {
        return this.viewModelFactory;
    }
}
