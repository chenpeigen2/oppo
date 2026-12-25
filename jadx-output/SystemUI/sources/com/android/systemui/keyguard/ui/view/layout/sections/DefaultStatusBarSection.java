package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.keyguard.dagger.KeyguardStatusBarViewComponent;
import com.android.systemui.R;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.shade.NotificationPanelView;
import com.android.systemui.util.Utils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DefaultStatusBarSection extends KeyguardSection {
    private final Context context;
    private final KeyguardStatusBarViewComponent.Factory keyguardStatusBarViewComponentFactory;
    private final NotificationPanelView notificationPanelView;

    public DefaultStatusBarSection(Context context, NotificationPanelView notificationPanelView, KeyguardStatusBarViewComponent.Factory factory) {
        this.context = context;
        this.notificationPanelView = notificationPanelView;
        this.keyguardStatusBarViewComponentFactory = factory;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) {
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) {
        constraintSet.constrainHeight(R.id.keyguard_header, Utils.getStatusBarHeaderHeightKeyguard(this.context));
        constraintSet.connect(R.id.keyguard_header, 3, 0, 3);
        constraintSet.connect(R.id.keyguard_header, 6, 0, 6);
        constraintSet.connect(R.id.keyguard_header, 7, 0, 7);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
        ExtensionsKt.removeView(constraintLayout, R.id.keyguard_header);
    }
}
