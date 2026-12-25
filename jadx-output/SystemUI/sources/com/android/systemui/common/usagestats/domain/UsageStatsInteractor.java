package com.android.systemui.common.usagestats.domain;

import android.os.UserHandle;
import com.android.systemui.common.usagestats.data.model.UsageStatsQuery;
import com.android.systemui.common.usagestats.data.repository.UsageStatsRepository;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UsageStatsInteractor {
    private final UsageStatsRepository repository;
    private final SystemClock systemClock;
    private final UserTracker userTracker;

    public UsageStatsInteractor(UserTracker userTracker, UsageStatsRepository usageStatsRepository, SystemClock systemClock) {
        this.userTracker = userTracker;
        this.repository = usageStatsRepository;
        this.systemClock = systemClock;
    }

    public static Object queryActivityEvents$default(UsageStatsInteractor usageStatsInteractor, long j, Continuation continuation) {
        ((SystemClockImpl) usageStatsInteractor.systemClock).getClass();
        return usageStatsInteractor.queryActivityEvents(j, System.currentTimeMillis(), UserHandle.CURRENT, CollectionsKt__CollectionsKt.emptyList(), continuation);
    }

    public final Object queryActivityEvents(long j, long j2, UserHandle userHandle, List<String> list, Continuation continuation) {
        if (Intrinsics.areEqual(userHandle, UserHandle.CURRENT)) {
            userHandle = this.userTracker.getUserHandle();
        }
        return this.repository.queryActivityEvents(new UsageStatsQuery(userHandle, j, j2, list), continuation);
    }
}
