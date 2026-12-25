package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel;
import com.android.systemui.common.ui.compose.SelectedUserAwareInputConnectionKt;
import com.android.systemui.common.ui.compose.SelectedUserAwareLocalContextKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PasswordBouncerKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;
    public /* synthetic */ PasswordBouncerViewModel f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ FocusRequester f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ State f$5;
    public /* synthetic */ State f$6;
    public /* synthetic */ State f$7;

    public /* synthetic */ PasswordBouncerKt$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                State state = this.f$0;
                PasswordBouncerViewModel passwordBouncerViewModel = this.f$1;
                Modifier modifier = this.f$2;
                FocusRequester focusRequester = this.f$3;
                long j = this.f$4;
                State state2 = this.f$5;
                State state3 = this.f$6;
                State state4 = this.f$7;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(768224762, iIntValue, -1, "com.android.systemui.bouncer.ui.composable.PasswordBouncer.<anonymous> (PasswordBouncer.kt:123)");
                    }
                    int iIntValue2 = ((Number) state.getValue()).intValue();
                    PasswordBouncerKt$$ExternalSyntheticLambda3 passwordBouncerKt$$ExternalSyntheticLambda3 = new PasswordBouncerKt$$ExternalSyntheticLambda3(i);
                    passwordBouncerKt$$ExternalSyntheticLambda3.f$0 = state;
                    passwordBouncerKt$$ExternalSyntheticLambda3.f$1 = passwordBouncerViewModel;
                    passwordBouncerKt$$ExternalSyntheticLambda3.f$2 = modifier;
                    passwordBouncerKt$$ExternalSyntheticLambda3.f$3 = focusRequester;
                    passwordBouncerKt$$ExternalSyntheticLambda3.f$4 = j;
                    passwordBouncerKt$$ExternalSyntheticLambda3.f$5 = state2;
                    passwordBouncerKt$$ExternalSyntheticLambda3.f$6 = state3;
                    passwordBouncerKt$$ExternalSyntheticLambda3.f$7 = state4;
                    VarHandle.storeStoreFence();
                    SelectedUserAwareInputConnectionKt.SelectedUserAwareInputConnection(iIntValue2, ComposableLambdaKt.rememberComposableLambda(501919608, true, passwordBouncerKt$$ExternalSyntheticLambda3, composer, 54), composer, 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                State state5 = this.f$0;
                PasswordBouncerViewModel passwordBouncerViewModel2 = this.f$1;
                Modifier modifier2 = this.f$2;
                FocusRequester focusRequester2 = this.f$3;
                long j2 = this.f$4;
                State state6 = this.f$5;
                State state7 = this.f$6;
                State state8 = this.f$7;
                Composer composer2 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(501919608, iIntValue3, -1, "com.android.systemui.bouncer.ui.composable.PasswordBouncer.<anonymous>.<anonymous> (PasswordBouncer.kt:124)");
                    }
                    int iIntValue4 = ((Number) state5.getValue()).intValue();
                    PasswordBouncerKt$$ExternalSyntheticLambda12 passwordBouncerKt$$ExternalSyntheticLambda12 = new PasswordBouncerKt$$ExternalSyntheticLambda12();
                    passwordBouncerKt$$ExternalSyntheticLambda12.f$0 = passwordBouncerViewModel2;
                    passwordBouncerKt$$ExternalSyntheticLambda12.f$1 = modifier2;
                    passwordBouncerKt$$ExternalSyntheticLambda12.f$2 = focusRequester2;
                    passwordBouncerKt$$ExternalSyntheticLambda12.f$3 = j2;
                    passwordBouncerKt$$ExternalSyntheticLambda12.f$4 = state6;
                    passwordBouncerKt$$ExternalSyntheticLambda12.f$5 = state7;
                    passwordBouncerKt$$ExternalSyntheticLambda12.f$6 = state8;
                    VarHandle.storeStoreFence();
                    SelectedUserAwareLocalContextKt.SelectedUserAwareLocalContext(iIntValue4, ComposableLambdaKt.rememberComposableLambda(-1512129912, true, passwordBouncerKt$$ExternalSyntheticLambda12, composer2, 54), composer2, 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
