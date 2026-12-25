package com.android.systemui.communal.data.repository;

import android.content.pm.UserInfo;
import com.android.systemui.communal.data.model.SuppressionReason;
import java.util.List;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CommunalSettingsRepository {
    Flow getAllowedByDevicePolicy(UserInfo userInfo);

    Flow getBackground();

    boolean getFlagEnabled();

    Flow getSettingEnabledByUser();

    boolean getV2FlagEnabled();

    Flow getWhenToStartHubState();

    Flow isEnabled(int i);

    void setSuppressionReasons(List<? extends SuppressionReason> list);
}
