package com.android.systemui.communal.posturing.domain.interactor;

import com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor;
import com.android.systemui.communal.posturing.domain.model.AggregatedConfidenceState;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class PosturingInteractor$posturedSmoothed$3 extends AdaptedFunctionReference implements Function3 {
    public static final PosturingInteractor$posturedSmoothed$3 INSTANCE = new PosturingInteractor$posturedSmoothed$3();

    public PosturingInteractor$posturedSmoothed$3() {
        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PosturingInteractor.Companion companion = PosturingInteractor.Companion;
        return new Pair((AggregatedConfidenceState) obj, (AggregatedConfidenceState) obj2);
    }
}
