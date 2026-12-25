package com.android.systemui.screenshot.policy;

import android.content.ComponentName;
import android.graphics.Rect;
import android.os.UserHandle;
import com.android.systemui.screenshot.data.model.DisplayContentModel;
import com.android.systemui.screenshot.policy.CaptureType;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenshotPolicy$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DisplayContentModel f$0;
    public /* synthetic */ ComponentName f$1;
    public /* synthetic */ UserHandle f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DisplayContentModel displayContentModel = this.f$0;
        ComponentName componentName = this.f$1;
        UserHandle userHandle = this.f$2;
        return new CaptureParameters(new CaptureType.FullScreen(displayContentModel.getDisplayId()), userHandle, new TaskReference(-1, componentName, userHandle, new Rect()));
    }
}
