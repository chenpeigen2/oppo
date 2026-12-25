package com.android.systemui.accessibility;

import android.graphics.Rect;
import java.util.Collections;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WindowMagnificationSettings$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowMagnificationSettings f$0;

    public /* synthetic */ WindowMagnificationSettings$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        WindowMagnificationSettings windowMagnificationSettings = this.f$0;
        switch (i) {
            case 0:
                windowMagnificationSettings.mSettingView.setSystemGestureExclusionRects(Collections.singletonList(new Rect(0, 0, windowMagnificationSettings.mSettingView.getWidth(), windowMagnificationSettings.mSettingView.getHeight())));
                break;
            default:
                WindowMagnificationSettings.$r8$lambda$bxyNh4R18ABcZjryutC1scHvM5M(windowMagnificationSettings);
                break;
        }
    }
}
