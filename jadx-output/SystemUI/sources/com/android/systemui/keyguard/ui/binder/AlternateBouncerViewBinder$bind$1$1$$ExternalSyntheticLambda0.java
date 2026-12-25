package com.android.systemui.keyguard.ui.binder;

import com.android.systemui.keyguard.ui.SwipeUpAnywhereGestureHandler;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerDependencies;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerViewModel;
import com.android.systemui.power.data.repository.PowerRepositoryImpl;
import com.android.systemui.statusbar.gesture.TapGestureDetector;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AlternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ AlternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler = (SwipeUpAnywhereGestureHandler) this.f$0;
                TapGestureDetector tapGestureDetector = (TapGestureDetector) this.f$1;
                swipeUpAnywhereGestureHandler.removeOnGestureDetectedCallback("AlternateBouncer-SWIPE");
                tapGestureDetector.removeOnGestureDetectedCallback("AlternateBouncer-TAP");
                break;
            case 1:
                AlternateBouncerDependencies alternateBouncerDependencies = (AlternateBouncerDependencies) this.f$0;
                AlternateBouncerViewModel alternateBouncerViewModel = (AlternateBouncerViewModel) this.f$1;
                ((PowerRepositoryImpl) alternateBouncerDependencies.getPowerInteractor().repository).userTouch();
                alternateBouncerViewModel.onTapped();
                break;
            default:
                AlternateBouncerDependencies alternateBouncerDependencies2 = (AlternateBouncerDependencies) this.f$0;
                AlternateBouncerViewModel alternateBouncerViewModel2 = (AlternateBouncerViewModel) this.f$1;
                ((PowerRepositoryImpl) alternateBouncerDependencies2.getPowerInteractor().repository).userTouch();
                alternateBouncerViewModel2.onTapped();
                break;
        }
        return Unit.INSTANCE;
    }
}
