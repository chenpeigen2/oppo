package com.android.systemui.touchpad.tutorial.ui.composable;

import android.view.MotionEvent;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class GestureTutorialScreenKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ TutorialActionState f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.f$0 instanceof TutorialActionState.Finished ? false : ((Boolean) this.f$1.invoke((MotionEvent) obj)).booleanValue());
    }
}
