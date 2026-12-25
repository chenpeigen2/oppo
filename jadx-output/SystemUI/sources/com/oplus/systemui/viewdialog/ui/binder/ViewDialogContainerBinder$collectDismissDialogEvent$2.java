package com.oplus.systemui.viewdialog.ui.binder;

import android.view.ViewGroup;
import com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContainerViewModel;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ViewDialogContainerBinder$collectDismissDialogEvent$2 implements FlowCollector {
    public /* synthetic */ ViewGroup $container;
    public /* synthetic */ ViewDialogContainerViewModel $viewModel;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        LogUtil.i$default(LogUtil.TAG_QS, "ViewDialogContainerBinder", "collectDismissDialogEvent: ", null, 8);
        if (this.$container.getChildCount() != 0) {
            this.$container.removeAllViews();
        }
        if (this.$container.getVisibility() != 8) {
            this.$container.setVisibility(8);
        }
        ViewDialogContainerBinder viewDialogContainerBinder = ViewDialogContainerBinder.INSTANCE;
        ViewGroup viewGroup = this.$container;
        ViewDialogContainerViewModel viewDialogContainerViewModel = this.$viewModel;
        viewDialogContainerBinder.getClass();
        LogUtil.i$default(LogUtil.TAG_QS, "ViewDialogContainerBinder", "onDialogDismiss: ", null, 8);
        viewGroup.setOnClickListener(null);
        viewGroup.setClickable(false);
        viewGroup.setOnTouchListener(null);
        viewDialogContainerViewModel.setDialogDismiss();
        return Unit.INSTANCE;
    }
}
