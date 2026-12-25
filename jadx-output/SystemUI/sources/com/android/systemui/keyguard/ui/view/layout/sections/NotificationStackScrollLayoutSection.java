package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.shade.NotificationPanelView;
import com.android.systemui.statusbar.notification.stack.ui.view.SharedNotificationContainer;
import com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class NotificationStackScrollLayoutSection extends KeyguardSection {
    private final Context context;
    private DisposableHandle disposableHandle;
    private final NotificationPanelView notificationPanelView;
    private final SharedNotificationContainer sharedNotificationContainer;
    private final SharedNotificationContainerBinder sharedNotificationContainerBinder;
    private final SharedNotificationContainerViewModel sharedNotificationContainerViewModel;

    public NotificationStackScrollLayoutSection(Context context, NotificationPanelView notificationPanelView, SharedNotificationContainer sharedNotificationContainer, SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder) {
        this.context = context;
        this.notificationPanelView = notificationPanelView;
        this.sharedNotificationContainer = sharedNotificationContainer;
        this.sharedNotificationContainerViewModel = sharedNotificationContainerViewModel;
        this.sharedNotificationContainerBinder = sharedNotificationContainerBinder;
    }

    public final void addNotificationPlaceholderBarrier(ConstraintSet constraintSet) {
        constraintSet.createBarrier(R.id.nssl_placeholder_barrier_bottom, 2, 0, R.id.device_entry_icon_view, R.id.ambient_indication_container);
        constraintSet.connect(R.id.nssl_placeholder, 4, R.id.nssl_placeholder_barrier_bottom, 3);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) {
        View viewFindViewById = this.notificationPanelView.findViewById(R.id.notification_stack_scroller);
        if (viewFindViewById != null) {
            ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
            if (!Intrinsics.areEqual(viewGroup, this.sharedNotificationContainer)) {
                viewGroup.removeView(viewFindViewById);
                this.sharedNotificationContainer.addNotificationStackScrollLayout(viewFindViewById);
            }
        }
        View view = new View(this.context, null);
        view.setId(R.id.nssl_placeholder);
        constraintLayout.addView(view);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
        DisposableHandle disposableHandle = this.disposableHandle;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        this.disposableHandle = this.sharedNotificationContainerBinder.bind(this.sharedNotificationContainer, this.sharedNotificationContainerViewModel);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
        DisposableHandle disposableHandle = this.disposableHandle;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        this.disposableHandle = null;
        ExtensionsKt.removeView(constraintLayout, R.id.nssl_placeholder);
    }
}
