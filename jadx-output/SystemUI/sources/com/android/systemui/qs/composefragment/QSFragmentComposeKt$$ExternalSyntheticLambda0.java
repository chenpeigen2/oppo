package com.android.systemui.qs.composefragment;

import android.widget.FrameLayout;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.util.animation.UniqueObjectHostView;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentComposeKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MediaHost f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        UniqueObjectHostView hostView = this.f$0.getHostView();
        hostView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return hostView;
    }
}
