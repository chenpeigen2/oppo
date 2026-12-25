package com.android.systemui.statusbar.notification.row.dagger;

import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BundleRowComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        BundleRowComponent create(BundleRepository bundleRepository);
    }

    BundleHeaderViewModel.Factory bundleViewModelFactory();
}
