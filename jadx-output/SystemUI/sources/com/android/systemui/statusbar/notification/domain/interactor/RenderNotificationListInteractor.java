package com.android.systemui.statusbar.notification.domain.interactor;

import android.content.Context;
import android.os.Trace;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.provider.SectionStyleProvider;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationListRepository;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RenderNotificationListInteractor {
    public static final Companion Companion = new Companion();
    public static final String IS_SCREEN_SHARE_NOTIFICATION = "android.isScreenShareLiveUpdate";
    private final Context context;
    private final ActiveNotificationListRepository repository;
    private final SectionStyleProvider sectionStyleProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getIS_SCREEN_SHARE_NOTIFICATION$annotations() {
        }
    }

    public RenderNotificationListInteractor(ActiveNotificationListRepository activeNotificationListRepository, SectionStyleProvider sectionStyleProvider, Context context) {
        this.repository = activeNotificationListRepository;
        this.sectionStyleProvider = sectionStyleProvider;
        this.context = context;
    }

    public final void setRenderedList(List<? extends PipelineEntry> list) {
        Object value;
        ActiveNotificationsStoreBuilder activeNotificationsStoreBuilder;
        String str = Trace.isTagEnabled(4096L) ? "RenderNotificationListInteractor.setRenderedList" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            MutableStateFlow activeNotifications = this.repository.getActiveNotifications();
            do {
                value = activeNotifications.getValue();
                activeNotificationsStoreBuilder = new ActiveNotificationsStoreBuilder((ActiveNotificationsStore) value, this.sectionStyleProvider, this.context);
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    activeNotificationsStoreBuilder.addPipelineEntry((PipelineEntry) it.next());
                }
                activeNotificationsStoreBuilder.setRankingsMap(list);
            } while (!((StateFlowImpl) activeNotifications).compareAndSet(value, activeNotificationsStoreBuilder.build()));
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
