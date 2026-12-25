package com.android.systemui.keyboard.shortcut.ui.viewmodel;

import com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ShortcutHelperViewModel$shouldShow$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ShortcutHelperViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutHelperViewModel$shouldShow$1(ShortcutHelperViewModel shortcutHelperViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = shortcutHelperViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ShortcutHelperViewModel$shouldShow$1 shortcutHelperViewModel$shouldShow$1 = new ShortcutHelperViewModel$shouldShow$1(this.this$0, (Continuation) obj3);
        shortcutHelperViewModel$shouldShow$1.L$0 = (List) obj;
        shortcutHelperViewModel$shouldShow$1.L$1 = (ShortcutHelperState) obj2;
        return shortcutHelperViewModel$shouldShow$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.L$0
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r1 = r4.L$1
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState r1 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState) r1
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r4.label
            r3 = 0
            if (r2 != 0) goto L36
            kotlin.ResultKt.throwOnFailure(r5)
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r5 = r0.isEmpty()
            if (r5 != 0) goto L30
            boolean r5 = r1 instanceof com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState.Active
            if (r5 == 0) goto L22
            r3 = r1
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState$Active r3 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperState.Active) r3
        L22:
            if (r3 == 0) goto L30
            int r5 = r3.getDisplayId()
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel r4 = r4.this$0
            int r4 = r4.displayId
            if (r5 != r4) goto L30
            r4 = 1
            goto L31
        L30:
            r4 = 0
        L31:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r4
        L36:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$shouldShow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
