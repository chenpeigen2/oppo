package com.android.systemui.shade;

import android.graphics.Rect;
import com.android.systemui.shade.QuickSettingsControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ QuickSettingsControllerImpl.QsFragmentListener f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.this$0.mQs.getHeaderBoundsOnScreen((Rect) obj);
        return Unit.INSTANCE;
    }
}
