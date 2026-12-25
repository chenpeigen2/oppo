package com.oplus.systemui.plugins.qs.customize.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class TileEditViewModel$processIntentOfOthers$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ TileEditIntent $uiIntent;
    int label;
    final /* synthetic */ TileEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileEditViewModel$processIntentOfOthers$2(TileEditIntent tileEditIntent, TileEditViewModel tileEditViewModel, Continuation continuation) {
        super(2, continuation);
        this.$uiIntent = tileEditIntent;
        this.this$0 = tileEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TileEditViewModel$processIntentOfOthers$2(this.$uiIntent, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TileEditViewModel$processIntentOfOthers$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (r7.this$0.addOneTile((com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent.AddOneTileIntent) r8, r2, r7) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
    
        if (r7.this$0.removeOneTile((com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent.RemoveOneTileIntent) r8, r2, r7) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0095, code lost:
    
        if (r8.drag(r1, r2, r7) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a9, code lost:
    
        if (r8.dragEnd(false, r7) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ab, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L21
            if (r1 == r5) goto L1c
            if (r1 == r4) goto L1c
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L15
            goto L1c
        L15:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L1c:
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lac
        L21:
            kotlin.ResultKt.throwOnFailure(r8)
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent r8 = r7.$uiIntent
            boolean r1 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r1 == 0) goto L4d
            java.lang.String r1 = "QuickSettings"
            boolean r1 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r1)
            if (r1 == 0) goto L4d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = "[processIntentOfOthers] "
            r1.<init>(r6)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            java.lang.String r1 = "TileEditViewModel-->"
            java.lang.String r8 = r1.concat(r8)
            java.lang.String r1 = "SystemUi--QuickSettings"
            android.util.Log.d(r1, r8)
        L4d:
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent r8 = r7.$uiIntent
            boolean r1 = r8 instanceof com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent.AddOneTileIntent
            if (r1 == 0) goto L62
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel r1 = r7.this$0
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent$AddOneTileIntent r8 = (com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent.AddOneTileIntent) r8
            com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget r2 = com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget.OTHER_LIST
            r7.label = r5
            java.lang.Object r7 = r1.addOneTile(r8, r2, r7)
            if (r7 != r0) goto Lac
            goto Lab
        L62:
            boolean r1 = r8 instanceof com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent.RemoveOneTileIntent
            if (r1 == 0) goto L75
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel r1 = r7.this$0
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent$RemoveOneTileIntent r8 = (com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent.RemoveOneTileIntent) r8
            com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget r2 = com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget.OTHER_LIST
            r7.label = r4
            java.lang.Object r7 = r1.removeOneTile(r8, r2, r7)
            if (r7 != r0) goto Lac
            goto Lab
        L75:
            boolean r1 = r8 instanceof com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent.DragTileIntent
            if (r1 == 0) goto L98
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel r8 = r7.this$0
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor r8 = com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel.access$getTileEditInteractor$p(r8)
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent r1 = r7.$uiIntent
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent$DragTileIntent r1 = (com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent.DragTileIntent) r1
            int r1 = r1.getDraggingIndex()
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent r2 = r7.$uiIntent
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent$DragTileIntent r2 = (com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent.DragTileIntent) r2
            int r2 = r2.getEndPosition()
            r7.label = r3
            java.lang.Object r7 = r8.drag(r1, r2, r7)
            if (r7 != r0) goto Lac
            goto Lab
        L98:
            boolean r8 = r8 instanceof com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent.DragEndIntent
            if (r8 == 0) goto Lac
            com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel r8 = r7.this$0
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor r8 = com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel.access$getTileEditInteractor$p(r8)
            r7.label = r2
            r1 = 0
            java.lang.Object r7 = r8.dragEnd(r1, r7)
            if (r7 != r0) goto Lac
        Lab:
            return r0
        Lac:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$processIntentOfOthers$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
