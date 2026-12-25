package com.android.systemui.qs.composefragment.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentComposeViewModel$statusBarState$2$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QSFragmentComposeViewModel f$0;
    public /* synthetic */ QSFragmentComposeViewModel$statusBarState$2$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.f$0;
        qSFragmentComposeViewModel.sysuiStatusBarStateController.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
