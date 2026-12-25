package com.android.systemui.screenshot;

import com.android.systemui.screenshot.ScreenshotShelfViewProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenshotShelfViewProxy$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenshotShelfViewProxy f$0;

    public /* synthetic */ ScreenshotShelfViewProxy$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ScreenshotShelfViewProxy screenshotShelfViewProxy = this.f$0;
        ScreenshotShelfViewProxy.Companion companion = ScreenshotShelfViewProxy.Companion;
        switch (i) {
            case 0:
                screenshotShelfViewProxy.requestDismissal(ScreenshotEvent.SCREENSHOT_DISMISSED_OTHER);
                break;
            default:
                screenshotShelfViewProxy.requestDismissal(ScreenshotEvent.SCREENSHOT_DISMISSED_OTHER);
                break;
        }
        return Unit.INSTANCE;
    }
}
