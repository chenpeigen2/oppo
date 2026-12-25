package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.power.shared.model.WakefulnessModel;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final /* synthetic */ class KeyguardOcclusionInteractor$showWhenLockedActivityLaunchedFromPowerGesture$3 extends AdaptedFunctionReference implements Function3 {
    public static final KeyguardOcclusionInteractor$showWhenLockedActivityLaunchedFromPowerGesture$3 INSTANCE = new KeyguardOcclusionInteractor$showWhenLockedActivityLaunchedFromPowerGesture$3();

    public KeyguardOcclusionInteractor$showWhenLockedActivityLaunchedFromPowerGesture$3() {
        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new Pair((WakefulnessModel) obj, Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
    }
}
