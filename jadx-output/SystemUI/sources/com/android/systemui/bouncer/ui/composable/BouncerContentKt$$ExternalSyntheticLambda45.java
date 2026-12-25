package com.android.systemui.bouncer.ui.composable;

import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda45 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BouncerContentKt$$ExternalSyntheticLambda45(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                BouncerOverlayContentViewModel bouncerOverlayContentViewModel = (BouncerOverlayContentViewModel) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                bouncerOverlayContentViewModel.onUserSwitcherDropdown();
                function1.invoke(Boolean.FALSE);
                break;
            default:
                Function0 function0 = (Function0) this.f$0;
                BouncerOverlayContentViewModel.UserSwitcherDropdownItemViewModel userSwitcherDropdownItemViewModel = (BouncerOverlayContentViewModel.UserSwitcherDropdownItemViewModel) this.f$1;
                function0.invoke();
                userSwitcherDropdownItemViewModel.getOnClick().invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
