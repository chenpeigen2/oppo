package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final /* synthetic */ class CommunalInteractor$showCommunalFromOccluded$2$4 extends AdaptedFunctionReference implements Function3 {
    public static final CommunalInteractor$showCommunalFromOccluded$2$4 INSTANCE = new CommunalInteractor$showCommunalFromOccluded$2$4();

    public CommunalInteractor$showCommunalFromOccluded$2$4() {
        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        CommunalInteractor.Companion companion = CommunalInteractor.Companion;
        return new Pair((TransitionStep) obj, Boxing.boxBoolean(zBooleanValue));
    }
}
