package com.android.systemui.statusbar;

import android.content.Context;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class LockScreenNotificationDispatcher {
    private final StateFlow lockScreenNotificationIconData = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface LockScreenNotificationObserver {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        }

        void updateLockScreenNotifications(List<? extends PipelineEntry> list, int i);
    }

    public LockScreenNotificationDispatcher(Context context) {
    }

    public StateFlow getLockScreenNotificationIconData() {
        return this.lockScreenNotificationIconData;
    }

    public List<PipelineEntry> getNotificationListOnKg() {
        return new ArrayList();
    }

    public boolean registerObserver(LockScreenNotificationObserver lockScreenNotificationObserver) {
        return false;
    }

    public boolean unregisterObserver(LockScreenNotificationObserver lockScreenNotificationObserver) {
        return false;
    }

    public void updateNotificationListOnKg() {
    }

    public void updateNotificationListOnKg(List<? extends PipelineEntry> list) {
    }
}
