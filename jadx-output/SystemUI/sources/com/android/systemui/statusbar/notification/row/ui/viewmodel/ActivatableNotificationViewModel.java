package com.android.systemui.statusbar.notification.row.ui.viewmodel;

import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ActivatableNotificationViewModel extends ExpandableOutlineViewModel {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final ActivatableNotificationViewModel invoke(AccessibilityInteractor accessibilityInteractor) {
            return new ActivatableNotificationViewModelImpl(accessibilityInteractor);
        }
    }

    Flow isTouchable();
}
