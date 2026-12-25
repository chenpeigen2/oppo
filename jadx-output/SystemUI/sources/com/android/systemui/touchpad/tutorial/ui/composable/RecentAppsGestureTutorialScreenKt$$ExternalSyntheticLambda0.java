package com.android.systemui.touchpad.tutorial.ui.composable;

import android.view.MotionEvent;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.EasterEggGestureViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.RecentAppsGestureScreenViewModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RecentAppsGestureTutorialScreenKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ EasterEggGestureViewModel f$0;
    public /* synthetic */ RecentAppsGestureScreenViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EasterEggGestureViewModel easterEggGestureViewModel = this.f$0;
        RecentAppsGestureScreenViewModel recentAppsGestureScreenViewModel = this.f$1;
        MotionEvent motionEvent = (MotionEvent) obj;
        easterEggGestureViewModel.accept(motionEvent);
        return Boolean.valueOf(recentAppsGestureScreenViewModel.handleEvent(motionEvent));
    }
}
