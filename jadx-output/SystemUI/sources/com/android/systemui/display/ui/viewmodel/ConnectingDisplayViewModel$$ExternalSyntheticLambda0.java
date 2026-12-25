package com.android.systemui.display.ui.viewmodel;

import android.view.WindowInsets;
import com.android.systemui.biometrics.Utils;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ConnectingDisplayViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ConnectingDisplayViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Utils.getInsetsOf(this.f$0.context, WindowInsets.Type.displayCutout() | WindowInsets.Type.navigationBars());
    }
}
