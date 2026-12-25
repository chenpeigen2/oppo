package com.android.systemui.statusbar.layout.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class StatusBarBoundsViewModel$_clockBounds$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarBoundsViewModel f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                StatusBarBoundsViewModel statusBarBoundsViewModel = this.f$0;
                statusBarBoundsViewModel.clockView.removeOnLayoutChangeListener((StatusBarBoundsViewModel$_clockBounds$1$layoutListener$1) this.f$1);
                break;
            default:
                StatusBarBoundsViewModel statusBarBoundsViewModel2 = this.f$0;
                statusBarBoundsViewModel2.startSideContainerView.removeOnLayoutChangeListener((StatusBarBoundsViewModel$_clockBounds$1$layoutListener$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
