package com.oplus.systemui.plugins.qs.customize.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class TileEditViewModel$processIntentOfPersonal$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ TileEditIntent $uiIntent;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ TileEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileEditViewModel$processIntentOfPersonal$2(TileEditIntent tileEditIntent, TileEditViewModel tileEditViewModel, Continuation continuation) {
        super(2, continuation);
        this.$uiIntent = tileEditIntent;
        this.this$0 = tileEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TileEditViewModel$processIntentOfPersonal$2(this.$uiIntent, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TileEditViewModel$processIntentOfPersonal$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0083, code lost:
    
        if (r1.addOneTile(r6, com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget.PERSONAL_LIST, r5) == r0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009b, code lost:
    
        if (r5.this$0.removeOneTile((com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditIntent.RemoveOneTileIntent) r6, com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget.PERSONAL_LIST, r5) == r0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e8, code lost:
    
        if (r1.drag(r2, r3, r5) == r0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0115, code lost:
    
        if (r6.deform(r1, r2, r5) == r0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012c, code lost:
    
        if (r6.dragEnd(true, r5) == r0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x015f, code lost:
    
        if (r6.clipTileSize(r1, r2, r3, r5) == r0) goto L68;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel$processIntentOfPersonal$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
