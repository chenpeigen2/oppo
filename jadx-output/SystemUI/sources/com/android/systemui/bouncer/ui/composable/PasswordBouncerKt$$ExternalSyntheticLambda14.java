package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PasswordBouncerKt$$ExternalSyntheticLambda14 implements Function2 {
    public /* synthetic */ PasswordBouncerViewModel f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ State f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PasswordBouncerViewModel passwordBouncerViewModel = this.f$0;
        long j = this.f$1;
        State state = this.f$2;
        State state2 = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-90765199, iIntValue, -1, "com.android.systemui.bouncer.ui.composable.PasswordBouncer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PasswordBouncer.kt:160)");
            }
            PasswordBouncerKt.m5504trailingIcons3IgeMak(passwordBouncerViewModel, j, ((Boolean) state.getValue()).booleanValue(), ((Boolean) state2.getValue()).booleanValue(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
