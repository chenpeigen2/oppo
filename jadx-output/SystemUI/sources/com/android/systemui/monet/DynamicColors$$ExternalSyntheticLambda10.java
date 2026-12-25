package com.android.systemui.monet;

import android.util.Pair;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DynamicColors$$ExternalSyntheticLambda10 implements Function {
    public /* synthetic */ String f$0;
    public /* synthetic */ Function f$1;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        String str = this.f$0;
        Function function = this.f$1;
        Integer num = (Integer) obj;
        String str2 = str + "_" + num;
        DynamicColors$$ExternalSyntheticLambda11 dynamicColors$$ExternalSyntheticLambda11 = new DynamicColors$$ExternalSyntheticLambda11();
        dynamicColors$$ExternalSyntheticLambda11.f$0 = num;
        VarHandle.storeStoreFence();
        DynamicColor$$ExternalSyntheticLambda0 dynamicColor$$ExternalSyntheticLambda0 = new DynamicColor$$ExternalSyntheticLambda0(1);
        VarHandle.storeStoreFence();
        return new Pair(str2, new DynamicColor(str2, function, dynamicColors$$ExternalSyntheticLambda11, true, null, null, null, dynamicColor$$ExternalSyntheticLambda0, null, null));
    }
}
