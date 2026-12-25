package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ShortcutElementProvider f$0;
    public /* synthetic */ Ref$BooleanRef f$1;
    public /* synthetic */ KeyguardQuickAffordanceHapticViewModel f$2;
    public /* synthetic */ KeyguardQuickAffordanceViewModel f$3;
    public /* synthetic */ Expandable f$4;
    public /* synthetic */ Function1 f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ShortcutElementProvider shortcutElementProvider = this.f$0;
        Ref$BooleanRef ref$BooleanRef = this.f$1;
        KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel = this.f$2;
        KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel = this.f$3;
        Expandable expandable = this.f$4;
        Function1 function1 = this.f$5;
        if (!shortcutElementProvider.falsingManager.isFalseLongTap(2) && ref$BooleanRef.element) {
            keyguardQuickAffordanceHapticViewModel.longPressed = true;
            ShortcutElementProvider.triggerQuickAffordance(keyguardQuickAffordanceViewModel, expandable);
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }
}
