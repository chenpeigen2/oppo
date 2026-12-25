package com.android.systemui.dreams;

import android.view.View;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamOverlayContainerViewController$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ float f$0;
    public /* synthetic */ float f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        float f = this.f$0;
        float f2 = this.f$1;
        View view = (View) obj;
        view.setAlpha(f);
        view.setTranslationY(f2);
    }
}
