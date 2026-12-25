package com.android.systemui.touchpad.tutorial.ui.view;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TouchpadTutorialActivity$special$$inlined$viewModels$default$2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TouchpadTutorialActivity $this_viewModels;

    public /* synthetic */ TouchpadTutorialActivity$special$$inlined$viewModels$default$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return this.$this_viewModels.getViewModelStore();
            default:
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
        }
    }
}
