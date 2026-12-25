package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.State;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutElementProvider$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ ShortcutElementProvider f$2;

    public /* synthetic */ ShortcutElementProvider$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ShortcutElementProvider.$r8$lambda$QJA7YkePw47bgM6Z69cXy6Fb4O4((KeyguardQuickAffordanceHapticViewModel) this.f$0, (KeyguardQuickAffordanceViewModel) this.f$1, this.f$2);
            case 1:
                return ShortcutElementProvider.$r8$lambda$99b2g3KwSHAybm0jQIwn0hOVe5Q(this.f$2, (KeyguardQuickAffordanceViewModel) this.f$1, (Expandable) this.f$0);
            default:
                ShortcutElementProvider shortcutElementProvider = this.f$2;
                Expandable expandable = (Expandable) this.f$0;
                KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel = (KeyguardQuickAffordanceViewModel) ((State) this.f$1).getValue();
                shortcutElementProvider.getClass();
                ShortcutElementProvider.triggerQuickAffordance(keyguardQuickAffordanceViewModel, expandable);
                return Boolean.TRUE;
        }
    }
}
