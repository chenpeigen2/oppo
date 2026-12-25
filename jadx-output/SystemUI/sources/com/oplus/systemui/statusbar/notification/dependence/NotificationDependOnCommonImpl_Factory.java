package com.oplus.systemui.statusbar.notification.dependence;

import android.content.Context;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotificationDependOnCommonImpl_Factory implements Factory {
    public static NotificationDependOnCommonImpl newInstance(Context context, ShadeInteractor shadeInteractor, ShadeDisplaysRepository shadeDisplaysRepository, PerDisplayRepository perDisplayRepository) {
        return new NotificationDependOnCommonImpl(context, shadeInteractor, shadeDisplaysRepository, perDisplayRepository);
    }
}
