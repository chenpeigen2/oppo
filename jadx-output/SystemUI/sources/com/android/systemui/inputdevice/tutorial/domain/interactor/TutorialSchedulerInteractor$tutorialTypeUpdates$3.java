package com.android.systemui.inputdevice.tutorial.domain.interactor;

import com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class TutorialSchedulerInteractor$tutorialTypeUpdates$3 extends AdaptedFunctionReference implements Function3 {
    public static final TutorialSchedulerInteractor$tutorialTypeUpdates$3 INSTANCE = new TutorialSchedulerInteractor$tutorialTypeUpdates$3();

    public TutorialSchedulerInteractor$tutorialTypeUpdates$3() {
        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        TutorialSchedulerInteractor.Companion companion = TutorialSchedulerInteractor.Companion;
        return new Pair(Boxing.boxBoolean(zBooleanValue), Boxing.boxBoolean(zBooleanValue2));
    }
}
