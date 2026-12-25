package com.android.systemui.statusbar.notification.stack.domain.interactor;

import com.android.systemui.shade.shared.model.ShadeMode;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class NotificationStackAppearanceInteractor$shadeScrimRounding$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        NotificationStackAppearanceInteractor$shadeScrimRounding$1 notificationStackAppearanceInteractor$shadeScrimRounding$1 = new NotificationStackAppearanceInteractor$shadeScrimRounding$1(4, (Continuation) obj4);
        notificationStackAppearanceInteractor$shadeScrimRounding$1.L$0 = (ShadeMode) obj;
        notificationStackAppearanceInteractor$shadeScrimRounding$1.Z$0 = zBooleanValue;
        notificationStackAppearanceInteractor$shadeScrimRounding$1.Z$1 = zBooleanValue2;
        return notificationStackAppearanceInteractor$shadeScrimRounding$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            com.android.systemui.shade.shared.model.ShadeMode r0 = (com.android.systemui.shade.shared.model.ShadeMode) r0
            boolean r1 = r6.Z$0
            boolean r2 = r6.Z$1
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r6 = r6.label
            if (r6 != 0) goto L34
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimRounding r6 = new com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimRounding
            boolean r7 = r0 instanceof com.android.systemui.shade.shared.model.ShadeMode.Single
            r3 = 1
            if (r7 == 0) goto L1b
        L19:
            r5 = r3
            goto L2a
        L1b:
            boolean r4 = r0 instanceof com.android.systemui.shade.shared.model.ShadeMode.Split
            r5 = 0
            if (r4 == 0) goto L23
            if (r2 != 0) goto L2a
            goto L19
        L23:
            boolean r0 = r0 instanceof com.android.systemui.shade.shared.model.ShadeMode.Dual
            if (r0 == 0) goto L2f
            if (r1 != 0) goto L2a
            goto L19
        L2a:
            r7 = r7 ^ r3
            r6.<init>(r5, r7)
            return r6
        L2f:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            r6 = 0
            return r6
        L34:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.domain.interactor.NotificationStackAppearanceInteractor$shadeScrimRounding$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
