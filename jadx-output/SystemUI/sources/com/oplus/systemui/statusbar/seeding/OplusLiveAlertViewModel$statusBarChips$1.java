package com.oplus.systemui.statusbar.seeding;

import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusLiveAlertViewModel$statusBarChips$1 extends SuspendLambda implements Function3 {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ OplusLiveAlertViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusLiveAlertViewModel$statusBarChips$1(OplusLiveAlertViewModel oplusLiveAlertViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = oplusLiveAlertViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusLiveAlertViewModel$statusBarChips$1 oplusLiveAlertViewModel$statusBarChips$1 = new OplusLiveAlertViewModel$statusBarChips$1(this.this$0, (Continuation) obj3);
        oplusLiveAlertViewModel$statusBarChips$1.L$0 = (List) obj;
        oplusLiveAlertViewModel$statusBarChips$1.L$1 = (Locale) obj2;
        return oplusLiveAlertViewModel$statusBarChips$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0142  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x010e -> B:23:0x0110). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x011f -> B:27:0x0130). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.seeding.OplusLiveAlertViewModel$statusBarChips$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
