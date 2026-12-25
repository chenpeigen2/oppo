package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.focus.FocusRequester;
import com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinBouncerKt$$ExternalSyntheticLambda20 implements Function2 {
    public /* synthetic */ FocusRequester f$0;
    public /* synthetic */ PinBouncerViewModel f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        FocusRequester focusRequester = this.f$0;
        PinBouncerViewModel pinBouncerViewModel = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).getClass();
        PinBouncerKt.RequestFocus(focusRequester, pinBouncerViewModel, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
