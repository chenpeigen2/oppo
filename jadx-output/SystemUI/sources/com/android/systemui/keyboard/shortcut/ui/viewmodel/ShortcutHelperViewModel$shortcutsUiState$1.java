package com.android.systemui.keyboard.shortcut.ui.viewmodel;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ShortcutHelperViewModel$shortcutsUiState$1 extends SuspendLambda implements Function4 {
    int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ ShortcutHelperViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutHelperViewModel$shortcutsUiState$1(ShortcutHelperViewModel shortcutHelperViewModel, Continuation continuation) {
        super(4, continuation);
        this.this$0 = shortcutHelperViewModel;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        ShortcutHelperViewModel$shortcutsUiState$1 shortcutHelperViewModel$shortcutsUiState$1 = new ShortcutHelperViewModel$shortcutsUiState$1(this.this$0, (Continuation) obj4);
        shortcutHelperViewModel$shortcutsUiState$1.L$0 = (String) obj;
        shortcutHelperViewModel$shortcutsUiState$1.L$1 = (List) obj2;
        shortcutHelperViewModel$shortcutsUiState$1.Z$0 = zBooleanValue;
        return shortcutHelperViewModel$shortcutsUiState$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0287  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel$shortcutsUiState$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
