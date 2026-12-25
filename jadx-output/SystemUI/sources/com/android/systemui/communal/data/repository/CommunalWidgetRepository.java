package com.android.systemui.communal.data.repository;

import android.content.ComponentName;
import android.os.UserHandle;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import java.util.Map;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CommunalWidgetRepository {
    void abortRestoreWidgets();

    default void addWidget(ComponentName componentName, UserHandle userHandle, Integer num, WidgetConfigurator widgetConfigurator) {
    }

    void deleteWidget(int i);

    Flow getCommunalWidgets();

    void resizeWidget(int i, int i2, Map<Integer, Integer> map);

    void restoreWidgets(Map<Integer, Integer> map);

    void updateWidgetOrder(Map<Integer, Integer> map);
}
