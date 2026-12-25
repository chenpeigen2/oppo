package com.oplus.systemui.viewdialog;

import android.view.ViewGroup;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.oplus.systemui.viewdialog.ui.binder.ViewDialogContainerBinder;
import com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContainerViewModel;
import com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SysUIViewDialogConfigurator implements CoreStartable {
    private final ViewDialogContainerViewModel containerViewModel;
    private final ViewDialogContentViewModel.Factory contentViewModelFactory;
    private final DisposableHandles disposables = new DisposableHandles();
    private final NotificationShadeWindowView rootView;

    public SysUIViewDialogConfigurator(NotificationShadeWindowView notificationShadeWindowView, ViewDialogContainerViewModel viewDialogContainerViewModel, ViewDialogContentViewModel.Factory factory) {
        this.rootView = notificationShadeWindowView;
        this.containerViewModel = viewDialogContainerViewModel;
        this.contentViewModelFactory = factory;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.disposables.dispose();
        this.disposables.plusAssign(ViewDialogContainerBinder.INSTANCE.bind((ViewGroup) this.rootView.findViewById(R.id.view_dialog_container), this.containerViewModel, this.contentViewModelFactory));
    }
}
