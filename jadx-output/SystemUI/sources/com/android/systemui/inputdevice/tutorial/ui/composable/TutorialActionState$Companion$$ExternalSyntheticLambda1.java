package com.android.systemui.inputdevice.tutorial.ui.composable;

import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TutorialActionState$Companion$$ExternalSyntheticLambda1 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map map = (Map) obj;
        Object obj2 = map.get("class");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (Intrinsics.areEqual(str, TutorialActionState.NotStarted.class.getName()) || Intrinsics.areEqual(str, TutorialActionState.InProgress.class.getName())) {
            return TutorialActionState.NotStarted.INSTANCE;
        }
        if (Intrinsics.areEqual(str, TutorialActionState.PartialSuccess.class.getName())) {
            return TutorialActionState.PartialSuccess.INSTANCE;
        }
        if (Intrinsics.areEqual(str, TutorialActionState.Error.class.getName()) || Intrinsics.areEqual(str, TutorialActionState.InProgressAfterError.class.getName())) {
            return TutorialActionState.Error.INSTANCE;
        }
        if (!Intrinsics.areEqual(str, TutorialActionState.Finished.class.getName())) {
            return TutorialActionState.NotStarted.INSTANCE;
        }
        Object obj3 = map.get("animation");
        obj3.getClass();
        return new TutorialActionState.Finished(((Integer) obj3).intValue());
    }
}
