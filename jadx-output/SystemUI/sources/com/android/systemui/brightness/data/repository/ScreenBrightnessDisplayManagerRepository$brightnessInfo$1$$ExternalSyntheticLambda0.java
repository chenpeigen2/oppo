package com.android.systemui.brightness.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenBrightnessDisplayManagerRepository$brightnessInfo$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ScreenBrightnessDisplayManagerRepository f$0;
    public /* synthetic */ ScreenBrightnessDisplayManagerRepository$brightnessInfo$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScreenBrightnessDisplayManagerRepository screenBrightnessDisplayManagerRepository = this.f$0;
        screenBrightnessDisplayManagerRepository.displayManager.unregisterDisplayListener(this.f$1);
        return Unit.INSTANCE;
    }
}
