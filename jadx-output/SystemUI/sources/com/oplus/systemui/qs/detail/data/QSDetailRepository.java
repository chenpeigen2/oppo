package com.oplus.systemui.qs.detail.data;

import android.content.Context;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface QSDetailRepository {
    Flow getSwitchState();

    Context getThemeContext();

    Flow getUpdateConfigEvent();

    Context updateThemeContext();
}
