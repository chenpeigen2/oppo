package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutElementProvider$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ ShortcutElementProvider f$0;
    public /* synthetic */ KeyguardQuickAffordanceViewModel f$1;
    public /* synthetic */ KeyguardQuickAffordanceHapticViewModel f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ShortcutElementProvider shortcutElementProvider = this.f$0;
        KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel = this.f$1;
        KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        shortcutElementProvider.onViewModelUpdated(keyguardQuickAffordanceViewModel, keyguardQuickAffordanceHapticViewModel, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
