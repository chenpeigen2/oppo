package com.android.systemui.statusbar.systemstatusicons.ui.viewmodel;

import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.Activatable;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsState;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface SystemStatusIconViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Default extends SystemStatusIconViewModel {
        Icon getIcon();

        @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
        /* synthetic */ String getSlotName();

        @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
        /* synthetic */ boolean getVisible();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface External extends SystemStatusIconViewModel {
        @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
        /* synthetic */ String getSlotName();

        StatusBarIcon getStatusBarIcon();

        @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
        /* synthetic */ boolean getVisible();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MobileIcons extends SystemStatusIconViewModel, Activatable {
        @Override // com.android.systemui.lifecycle.Activatable
        /* synthetic */ Object activate(Continuation continuation);

        MobileIconsState getMobileIcons();

        @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
        /* synthetic */ String getSlotName();

        StackedMobileIconViewModel getStackedMobileIconViewModel();

        @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
        /* synthetic */ boolean getVisible();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Wifi extends SystemStatusIconViewModel {
        Icon getIcon();

        @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
        /* synthetic */ String getSlotName();

        @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
        /* synthetic */ boolean getVisible();
    }

    String getSlotName();

    boolean getVisible();
}
