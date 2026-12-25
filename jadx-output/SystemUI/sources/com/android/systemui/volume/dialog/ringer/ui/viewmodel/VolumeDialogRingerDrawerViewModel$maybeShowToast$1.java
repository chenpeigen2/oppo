package com.android.systemui.volume.dialog.ringer.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VolumeDialogRingerDrawerViewModel$maybeShowToast$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $ringerMode;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ VolumeDialogRingerDrawerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogRingerDrawerViewModel$maybeShowToast$1(VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = volumeDialogRingerDrawerViewModel;
        this.$ringerMode = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VolumeDialogRingerDrawerViewModel$maybeShowToast$1(this.this$0, this.$ringerMode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeDialogRingerDrawerViewModel$maybeShowToast$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00be, code lost:
    
        if (r1.updateToastCount(r9, r8) == r0) goto L34;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L18
            java.lang.Object r8 = r8.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lc1
        L18:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r2
        L1e:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L35
        L22:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel r9 = r8.this$0
            com.android.systemui.volume.dialog.ringer.domain.VolumeDialogRingerInteractor r9 = com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel.access$getRingerInteractor$p(r9)
            r8.label = r4
            java.lang.Object r9 = r9.getToastCount(r8)
            if (r9 != r0) goto L35
            goto Lc0
        L35:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r1 = 12
            if (r9 <= r1) goto L42
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L42:
            int r1 = r8.$ringerMode
            if (r1 == 0) goto L8d
            com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel r5 = r8.this$0
            r6 = 17042322(0x1040b92, float:2.4252872E-38)
            if (r1 == r4) goto L84
            if (r1 == r3) goto L58
            android.content.Context r1 = com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel.access$getApplicationContext$p(r5)
            java.lang.String r2 = r1.getString(r6)
            goto L9a
        L58:
            int r1 = r5.level
            r4 = -1
            if (r1 == r4) goto L9a
            int r1 = r5.levelMax
            if (r1 == r4) goto L9a
            android.content.Context r1 = com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel.access$getApplicationContext$p(r5)
            com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel r2 = r8.this$0
            int r4 = r2.level
            long r4 = (long) r4
            int r2 = r2.levelMax
            long r6 = (long) r2
            double r4 = (double) r4
            double r6 = (double) r6
            double r4 = r4 / r6
            android.icu.text.NumberFormat r2 = android.icu.text.NumberFormat.getPercentInstance()
            java.lang.String r2 = r2.format(r4)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r4 = 2131957201(0x7f1315d1, float:1.955098E38)
            java.lang.String r2 = r1.getString(r4, r2)
            goto L9a
        L84:
            android.content.Context r1 = com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel.access$getApplicationContext$p(r5)
            java.lang.String r2 = r1.getString(r6)
            goto L9a
        L8d:
            com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel r1 = r8.this$0
            android.content.Context r1 = com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel.access$getApplicationContext$p(r1)
            r2 = 17042321(0x1040b91, float:2.425287E-38)
            java.lang.String r2 = r1.getString(r2)
        L9a:
            if (r2 == 0) goto Laa
            com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel r1 = r8.this$0
            android.content.Context r1 = com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel.access$getApplicationContext$p(r1)
            r4 = 0
            android.widget.Toast r1 = android.widget.Toast.makeText(r1, r2, r4)
            r1.show()
        Laa:
            com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel r1 = r8.this$0
            com.android.systemui.volume.dialog.ringer.domain.VolumeDialogRingerInteractor r1 = com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel.access$getRingerInteractor$p(r1)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r8.L$0 = r2
            r8.I$0 = r9
            r8.label = r3
            java.lang.Object r8 = r1.updateToastCount(r9, r8)
            if (r8 != r0) goto Lc1
        Lc0:
            return r0
        Lc1:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel$maybeShowToast$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
