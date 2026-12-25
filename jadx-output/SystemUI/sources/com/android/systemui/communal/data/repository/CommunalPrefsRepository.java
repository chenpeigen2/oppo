package com.android.systemui.communal.data.repository;

import android.content.pm.UserInfo;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CommunalPrefsRepository {
    Flow isCtaDismissed(UserInfo userInfo);

    Flow isDreamButtonTooltipDismissed(UserInfo userInfo);

    Flow isHubOnboardingDismissed(UserInfo userInfo);

    Object setCtaDismissed(UserInfo userInfo, Continuation continuation);

    Object setDreamButtonTooltipDismissed(UserInfo userInfo, Continuation continuation);

    Object setHubOnboardingDismissed(UserInfo userInfo, Continuation continuation);
}
