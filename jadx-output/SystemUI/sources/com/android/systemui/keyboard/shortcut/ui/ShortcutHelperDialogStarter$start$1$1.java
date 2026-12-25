package com.android.systemui.keyboard.shortcut.ui;

import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ShortcutHelperDialogStarter$start$1$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ ShortcutHelperDialogStarter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutHelperDialogStarter$start$1$1(ShortcutHelperDialogStarter shortcutHelperDialogStarter, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shortcutHelperDialogStarter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShortcutHelperDialogStarter$start$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShortcutHelperDialogStarter$start$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ShortcutHelperDialogStarter shortcutHelperDialogStarter = this.this$0;
        ComponentSystemUIDialog componentSystemUIDialogAccess$createShortcutHelperDialog = ShortcutHelperDialogStarter.access$createShortcutHelperDialog(shortcutHelperDialogStarter);
        componentSystemUIDialogAccess$createShortcutHelperDialog.show();
        shortcutHelperDialogStarter.setDialog(componentSystemUIDialogAccess$createShortcutHelperDialog);
        return Unit.INSTANCE;
    }
}
