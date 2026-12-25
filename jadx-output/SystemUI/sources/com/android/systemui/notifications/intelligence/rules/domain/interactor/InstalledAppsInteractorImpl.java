package com.android.systemui.notifications.intelligence.rules.domain.interactor;

import android.content.Context;
import com.android.systemui.notifications.intelligence.rules.data.repository.InstalledAppsRepository;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InstalledAppsInteractorImpl implements InstalledAppsInteractor {
    private final InstalledAppsRepository repository;

    public InstalledAppsInteractorImpl(InstalledAppsRepository installedAppsRepository) {
        this.repository = installedAppsRepository;
    }

    @Override // com.android.systemui.notifications.intelligence.rules.domain.interactor.InstalledAppsInteractor
    public Object fetchInstalledApps(Context context, Continuation continuation) {
        return this.repository.fetchInstalledApps(context, continuation);
    }
}
