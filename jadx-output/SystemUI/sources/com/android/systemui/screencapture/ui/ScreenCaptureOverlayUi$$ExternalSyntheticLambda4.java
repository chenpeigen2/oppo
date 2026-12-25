package com.android.systemui.screencapture.ui;

import android.view.Display;
import com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureOverlayUi$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ ScreenCaptureCameraViewModel f$0;
    public /* synthetic */ Display f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.onDisplayReady(this.f$1);
        return Unit.INSTANCE;
    }
}
