package com.oplus.systemui.viewdialog.ui.binder;

import com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ViewDialogContentBinder$collectCancelAnimationEvent$2 implements FlowCollector {
    public /* synthetic */ ViewDialogAnimationManager $animationManager;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ((DetailAnimationManager) this.$animationManager).cancelAndSkipToEnd();
        return Unit.INSTANCE;
    }
}
