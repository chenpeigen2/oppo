package com.android.systemui.screenshot;

import com.android.systemui.screenshot.ScreenshotShelfViewProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenshotShelfViewProxy$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ ScreenshotShelfViewProxy f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScreenshotShelfViewProxy.Companion companion = ScreenshotShelfViewProxy.Companion;
        this.f$0.requestDismissal((ScreenshotEvent) obj, (Float) obj2);
        return Unit.INSTANCE;
    }
}
