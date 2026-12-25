package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutElementProvider$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ ShortcutElementProvider f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ KeyguardQuickAffordanceHapticViewModel f$3;
    public /* synthetic */ Animatable f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ShortcutElementProvider shortcutElementProvider = this.f$0;
        boolean z = this.f$1;
        Function1 function1 = this.f$2;
        KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel = this.f$3;
        Animatable animatable = this.f$4;
        int i = this.f$5;
        ((Integer) obj2).getClass();
        shortcutElementProvider.failureAnimation(z, function1, keyguardQuickAffordanceHapticViewModel, animatable, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
