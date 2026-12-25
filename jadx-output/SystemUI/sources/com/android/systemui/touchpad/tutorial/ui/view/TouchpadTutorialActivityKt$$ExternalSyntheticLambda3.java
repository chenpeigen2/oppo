package com.android.systemui.touchpad.tutorial.ui.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.BackGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.EasterEggGestureViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.HomeGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.RecentAppsGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.SwitchAppsGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.TouchpadTutorialViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TouchpadTutorialActivityKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ TouchpadTutorialViewModel f$0;
    public /* synthetic */ BackGestureScreenViewModel f$1;
    public /* synthetic */ HomeGestureScreenViewModel f$2;
    public /* synthetic */ RecentAppsGestureScreenViewModel f$3;
    public /* synthetic */ SwitchAppsGestureScreenViewModel f$4;
    public /* synthetic */ EasterEggGestureViewModel f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TouchpadTutorialViewModel touchpadTutorialViewModel = this.f$0;
        BackGestureScreenViewModel backGestureScreenViewModel = this.f$1;
        HomeGestureScreenViewModel homeGestureScreenViewModel = this.f$2;
        RecentAppsGestureScreenViewModel recentAppsGestureScreenViewModel = this.f$3;
        SwitchAppsGestureScreenViewModel switchAppsGestureScreenViewModel = this.f$4;
        EasterEggGestureViewModel easterEggGestureViewModel = this.f$5;
        Function0 function0 = this.f$6;
        int i = this.f$7;
        ((Integer) obj2).intValue();
        TouchpadTutorialActivityKt.TouchpadTutorialScreen(touchpadTutorialViewModel, backGestureScreenViewModel, homeGestureScreenViewModel, recentAppsGestureScreenViewModel, switchAppsGestureScreenViewModel, easterEggGestureViewModel, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
