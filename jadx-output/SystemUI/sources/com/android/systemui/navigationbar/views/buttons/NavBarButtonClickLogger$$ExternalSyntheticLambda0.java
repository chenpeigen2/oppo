package com.android.systemui.navigationbar.views.buttons;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NavBarButtonClickLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NavBarButtonClickLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return "Home Button Triggered";
            case 1:
                return "Ime Switcher Triggered";
            case 2:
                return "Back Button Triggered";
            case 3:
                return "Accessibility Button Triggered";
            default:
                return "Recents Button Triggered";
        }
    }
}
