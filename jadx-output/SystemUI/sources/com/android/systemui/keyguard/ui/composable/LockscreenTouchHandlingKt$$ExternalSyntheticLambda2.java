package com.android.systemui.keyguard.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenTouchHandlingKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ KeyguardTouchHandlingViewModel.Factory f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function4 f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        KeyguardTouchHandlingViewModel.Factory factory = this.f$0;
        Modifier modifier = this.f$1;
        Function4 function4 = this.f$2;
        int i = this.f$3;
        int i2 = this.f$4;
        ((Integer) obj2).intValue();
        LockscreenTouchHandlingKt.LockscreenTouchHandling(factory, modifier, function4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
