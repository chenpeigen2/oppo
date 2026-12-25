package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.shade.NotificationPanelView;
import com.android.systemui.statusbar.notification.stack.ui.view.SharedNotificationContainer;
import com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SplitShadeNotificationStackScrollLayoutSection extends NotificationStackScrollLayoutSection {
    public SplitShadeNotificationStackScrollLayoutSection(Context context, NotificationPanelView notificationPanelView, SharedNotificationContainer sharedNotificationContainer, SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder) {
        super(context, notificationPanelView, sharedNotificationContainer, sharedNotificationContainerViewModel, sharedNotificationContainerBinder);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) {
        constraintSet.connect(R.id.nssl_placeholder, 3, 0, 3, getContext().getResources().getDimensionPixelSize(R.dimen.keyguard_split_shade_top_margin));
        constraintSet.connect(R.id.nssl_placeholder, 6, 0, 6);
        constraintSet.connect(R.id.nssl_placeholder, 7, 0, 7);
        addNotificationPlaceholderBarrier(constraintSet);
    }
}
