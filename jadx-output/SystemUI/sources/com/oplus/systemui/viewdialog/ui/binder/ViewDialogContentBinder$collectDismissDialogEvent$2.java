package com.oplus.systemui.viewdialog.ui.binder;

import com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ViewDialogContentBinder$collectDismissDialogEvent$2 implements FlowCollector {
    public /* synthetic */ ViewDialogAnimationManager $animationManager;
    public /* synthetic */ ViewDialogContentViewModel $viewModel;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ViewDialogContentViewModel viewDialogContentViewModel = this.$viewModel;
        viewDialogContentViewModel.breakCpuFrequencyLimit();
        ViewDialogContentBinder viewDialogContentBinder = ViewDialogContentBinder.INSTANCE;
        ViewDialogAnimationManager viewDialogAnimationManager = this.$animationManager;
        viewDialogContentBinder.getClass();
        viewDialogAnimationManager.hideDetailToView(viewDialogContentViewModel.getOriginView(), (String) obj, viewDialogContentViewModel.getHideContentViewId());
        return Unit.INSTANCE;
    }
}
