package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import android.graphics.RectF;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final /* synthetic */ class StatusBarRootKt$addStartSideComposable$composeView$1$2$5$1 extends FunctionReferenceImpl implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((HomeStatusBarViewModel) this.receiver).onChipBoundsChanged((String) obj, (RectF) obj2);
        return Unit.INSTANCE;
    }
}
