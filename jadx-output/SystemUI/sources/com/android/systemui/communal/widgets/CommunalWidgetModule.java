package com.android.systemui.communal.widgets;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.util.Optional;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CommunalWidgetModule {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String DEFAULT_WIDGETS = "default_widgets";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String DEFAULT_WIDGETS = "default_widgets";

        public final CommunalAppWidgetHost provideCommunalAppWidgetHost(Context context, CoroutineScope coroutineScope, LogBuffer logBuffer, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper) {
            return new CommunalAppWidgetHost(context, coroutineScope, 116, logBuffer, glanceableHubMultiUserHelper);
        }

        public final CommunalWidgetHost provideCommunalWidgetHost(CoroutineScope coroutineScope, Optional<AppWidgetManager> optional, CommunalAppWidgetHost communalAppWidgetHost, SelectedUserInteractor selectedUserInteractor, LogBuffer logBuffer, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper) {
            return new CommunalWidgetHost(coroutineScope, optional, communalAppWidgetHost, selectedUserInteractor, logBuffer, glanceableHubMultiUserHelper);
        }

        public final String[] provideDefaultWidgets(Resources resources) {
            return resources.getStringArray(R.array.config_communalWidgetAllowlist);
        }
    }
}
