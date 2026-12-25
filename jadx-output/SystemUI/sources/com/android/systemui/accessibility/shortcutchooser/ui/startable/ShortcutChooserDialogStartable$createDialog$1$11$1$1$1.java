package com.android.systemui.accessibility.shortcutchooser.ui.startable;

import com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel;
import com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel;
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
final class ShortcutChooserDialogStartable$createDialog$1$11$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AccessibilityTargetModel $target;
    int label;
    final /* synthetic */ ShortcutChooserDialogStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutChooserDialogStartable$createDialog$1$11$1$1$1(ShortcutChooserDialogStartable shortcutChooserDialogStartable, AccessibilityTargetModel accessibilityTargetModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shortcutChooserDialogStartable;
        this.$target = accessibilityTargetModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShortcutChooserDialogStartable$createDialog$1$11$1$1$1(this.this$0, this.$target, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShortcutChooserDialogStartable$createDialog$1$11$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ShortcutChooserDialogViewModel shortcutChooserDialogViewModel = this.this$0.viewModel;
            String targetName = this.$target.getTargetName();
            this.label = 1;
            if (shortcutChooserDialogViewModel.onNavBarTargetSelected(targetName, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
