package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.R;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ ShortcutElementProvider f$2;
    public /* synthetic */ KeyguardQuickAffordanceViewModel f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        Function1 function12 = this.f$1;
        ShortcutElementProvider shortcutElementProvider = this.f$2;
        KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel = this.f$3;
        function1.invoke(Integer.valueOf(R.string.keyguard_affordance_press_too_short));
        function12.invoke(Boolean.TRUE);
        shortcutElementProvider.logger.logQuickAffordanceTapped(keyguardQuickAffordanceViewModel.getConfigKey());
        return Unit.INSTANCE;
    }
}
