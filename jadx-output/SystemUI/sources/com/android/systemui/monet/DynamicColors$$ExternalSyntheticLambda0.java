package com.android.systemui.monet;

import android.util.Pair;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import java.lang.invoke.VarHandle;
import java.util.function.Function;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DynamicColors$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((DynamicScheme) obj).primaryPalette;
            case 1:
                return ((DynamicScheme) obj).secondaryPalette;
            case 2:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 3:
                return ((DynamicScheme) obj).neutralPalette;
            case 4:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 5:
                return (String) ((Pair) obj).first;
            case 6:
                return ((DynamicScheme) obj).errorPalette;
            default:
                Pair pair = (Pair) obj;
                String str = (String) pair.first;
                Function function = (Function) pair.second;
                Stream stream = TonalPalette.SHADE_KEYS.stream();
                DynamicColors$$ExternalSyntheticLambda10 dynamicColors$$ExternalSyntheticLambda10 = new DynamicColors$$ExternalSyntheticLambda10();
                dynamicColors$$ExternalSyntheticLambda10.f$0 = str;
                dynamicColors$$ExternalSyntheticLambda10.f$1 = function;
                VarHandle.storeStoreFence();
                return stream.map(dynamicColors$$ExternalSyntheticLambda10);
        }
    }
}
