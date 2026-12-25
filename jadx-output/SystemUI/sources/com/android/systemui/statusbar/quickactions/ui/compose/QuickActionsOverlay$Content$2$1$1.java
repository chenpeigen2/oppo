package com.android.systemui.statusbar.quickactions.ui.compose;

import com.android.systemui.statusbar.quickactions.ui.viewmodel.QuickActionOverlayViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final /* synthetic */ class QuickActionsOverlay$Content$2$1$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((QuickActionOverlayViewModel) this.receiver).close();
        return Unit.INSTANCE;
    }
}
