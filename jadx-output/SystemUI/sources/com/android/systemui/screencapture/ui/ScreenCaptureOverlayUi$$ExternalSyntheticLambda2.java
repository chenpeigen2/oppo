package com.android.systemui.screencapture.ui;

import android.view.Window;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureOverlayUi$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ ScreenCaptureOverlayUi f$0;
    public /* synthetic */ Window f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        this.f$0.DialogContent(this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
