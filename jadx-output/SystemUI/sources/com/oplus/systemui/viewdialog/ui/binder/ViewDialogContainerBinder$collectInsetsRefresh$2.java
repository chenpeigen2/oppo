package com.oplus.systemui.viewdialog.ui.binder;

import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ViewDialogContainerBinder$collectInsetsRefresh$2 implements FlowCollector {
    public /* synthetic */ ViewGroup $container;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        this.$container.setOnApplyWindowInsetsListener(((Boolean) obj).booleanValue() ? ViewDialogContainerBinder.windowInsetsListener : ViewDialogContainerBinder.windowInsetsDisableListener);
        this.$container.requestApplyInsets();
        return Unit.INSTANCE;
    }
}
