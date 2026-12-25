package com.android.systemui;

import com.android.systemui.ScreenDecorHwcLayer;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ScreenDecorHwcLayer$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScreenDecorHwcLayer.Companion companion = ScreenDecorHwcLayer.Companion;
        return OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().createScreenDecorHwcLayerEx();
    }
}
