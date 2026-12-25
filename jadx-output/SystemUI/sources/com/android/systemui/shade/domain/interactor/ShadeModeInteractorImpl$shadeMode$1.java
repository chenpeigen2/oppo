package com.android.systemui.shade.domain.interactor;

import com.android.systemui.shade.shared.flag.DualShadeFlag;
import com.android.systemui.shade.shared.model.ShadeMode;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class ShadeModeInteractorImpl$shadeMode$1 extends AdaptedFunctionReference implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Boolean) obj).getClass();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ((ShadeModeInteractorImpl) this.receiver).getClass();
        DualShadeFlag.INSTANCE.getClass();
        return zBooleanValue ? ShadeMode.Single.INSTANCE : ShadeMode.Split.INSTANCE;
    }
}
