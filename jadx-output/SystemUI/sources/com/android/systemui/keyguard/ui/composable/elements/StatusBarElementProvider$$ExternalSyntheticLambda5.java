package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.ui.viewmodel.KeyguardStatusBarViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StatusBarElementProvider$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ StatusBarElementProvider f$0;
    public /* synthetic */ KeyguardStatusBarViewModel.Factory f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        StatusBarElementProvider statusBarElementProvider = this.f$0;
        KeyguardStatusBarViewModel.Factory factory = this.f$1;
        Modifier modifier = this.f$2;
        int i = this.f$3;
        int i2 = this.f$4;
        ((Integer) obj2).getClass();
        statusBarElementProvider.StatusBar(factory, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
