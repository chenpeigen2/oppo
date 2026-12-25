package com.android.systemui.statusbar.pipeline.shared.ui.view;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SingleBindableStatusBarComposeIconView f$0;
    public /* synthetic */ SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView = this.f$0;
        singleBindableStatusBarComposeIconView.getTypefaceHelper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
