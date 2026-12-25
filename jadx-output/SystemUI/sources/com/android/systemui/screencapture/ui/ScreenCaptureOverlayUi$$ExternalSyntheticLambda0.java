package com.android.systemui.screencapture.ui;

import android.view.MotionEvent;
import com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureOverlayUiDialogViewModel;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureOverlayUi$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ScreenCaptureOverlayUiDialogViewModel f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(this.f$0.onTouchEvent((MotionEvent) obj2));
    }
}
