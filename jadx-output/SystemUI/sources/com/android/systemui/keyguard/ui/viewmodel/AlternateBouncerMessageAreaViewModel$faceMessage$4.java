package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.deviceentry.shared.model.FaceMessage;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class AlternateBouncerMessageAreaViewModel$faceMessage$4 extends AdaptedFunctionReference implements Function3 {
    public static final AlternateBouncerMessageAreaViewModel$faceMessage$4 INSTANCE = new AlternateBouncerMessageAreaViewModel$faceMessage$4();

    public AlternateBouncerMessageAreaViewModel$faceMessage$4() {
        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new Pair((FaceMessage) obj, (Pair) obj2);
    }
}
