package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.data.model.ShowWhenLockedActivityInfoModel;
import com.android.systemui.keyguard.domain.model.OcclusionStateModel;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class KeyguardOcclusionInteractor$occlusionState$1 extends AdaptedFunctionReference implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ((KeyguardOcclusionInteractor) this.receiver).getClass();
        return (!((ShowWhenLockedActivityInfoModel) obj).isOnTop || zBooleanValue) ? OcclusionStateModel.NONE : OcclusionStateModel.LEGACY_OCCLUDED_GENERIC;
    }
}
