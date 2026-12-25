package com.android.systemui.bouncer.ui.composable;

import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.focus.FocusStateImpl;
import com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PasswordBouncerKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PasswordBouncerViewModel f$0;

    public /* synthetic */ PasswordBouncerKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        PasswordBouncerViewModel passwordBouncerViewModel = this.f$0;
        switch (i) {
            case 0:
                PasswordBouncerKt$PasswordBouncer$lambda$11$lambda$10$$inlined$onDispose$1 passwordBouncerKt$PasswordBouncer$lambda$11$lambda$10$$inlined$onDispose$1 = new PasswordBouncerKt$PasswordBouncer$lambda$11$lambda$10$$inlined$onDispose$1();
                passwordBouncerKt$PasswordBouncer$lambda$11$lambda$10$$inlined$onDispose$1.$viewModel$inlined = passwordBouncerViewModel;
                VarHandle.storeStoreFence();
                return passwordBouncerKt$PasswordBouncer$lambda$11$lambda$10$$inlined$onDispose$1;
            default:
                passwordBouncerViewModel.onTextFieldFocusChanged(((FocusStateImpl) ((FocusState) obj)).isFocused());
                return Unit.INSTANCE;
        }
    }
}
