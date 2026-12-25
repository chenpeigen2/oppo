package com.oplusos.systemui.common.util;

import android.graphics.Color;
import androidx.core.graphics.ColorUtils;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ShaderBlendParamHelper$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(ColorUtils.setAlphaComponent(((Integer) obj).intValue(), (int) (Color.alpha(r0) * ((Float) obj2).floatValue())));
    }
}
