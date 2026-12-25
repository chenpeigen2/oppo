package com.android.systemui.inputdevice.tutorial.ui.composable;

import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TutorialActionState$Companion$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TutorialActionState tutorialActionState = (TutorialActionState) obj2;
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
        mapCreateMapBuilder.put("class", tutorialActionState.getClass().getName());
        if (tutorialActionState instanceof TutorialActionState.Finished) {
            mapCreateMapBuilder.put("animation", Integer.valueOf(((TutorialActionState.Finished) tutorialActionState).getSuccessAnimation()));
        }
        return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
    }
}
