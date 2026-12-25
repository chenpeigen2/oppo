package com.android.systemui.statusbar.systemstatusicons.ui.viewmodel;

import android.content.Context;
import com.android.systemui.statusbar.systemstatusicons.domain.interactor.SystemStatusIconBlocklistInteractor;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface SystemStatusIconsViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        SystemStatusIconsViewModel create(Context context, SystemStatusIconBlocklistInteractor systemStatusIconBlocklistInteractor);
    }

    List<SystemStatusIconViewModel> getIconViewModels();
}
