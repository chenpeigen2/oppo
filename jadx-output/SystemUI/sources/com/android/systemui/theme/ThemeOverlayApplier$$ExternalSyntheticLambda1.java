package com.android.systemui.theme;

import android.util.ArrayMap;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ThemeOverlayApplier$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ ThemeOverlayApplier f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return (String) ((ArrayMap) this.f$0.mCategoryToTargetPackage).get((String) obj);
    }
}
