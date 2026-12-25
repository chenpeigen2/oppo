package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import android.view.ViewGroup;
import android.widget.ImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconBinderKairos$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ ViewGroup f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ ImageView f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewGroup viewGroup = this.f$0;
        boolean z = this.f$1;
        ImageView imageView = this.f$2;
        viewGroup.setVisibility(z ? 0 : 8);
        imageView.setVisibility(0);
        return Unit.INSTANCE;
    }
}
