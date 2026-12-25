package com.oplus.systemui.notification.lockscreen.capsule;

import android.content.Context;
import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleItemViewExImpl extends OplusExpandableViewExImpl {
    public float capsuleProgress;

    public CapsuleItemViewExImpl(Context context) {
        super(context);
        this.capsuleProgress = 1.0f;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    public /* bridge */ /* synthetic */ void bind(View view) {
        super.bind(view);
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public float getCapsuleProgress() {
        return this.capsuleProgress;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public /* bridge */ /* synthetic */ NotificationBackgroundView getNotificationBackgroundView() {
        return super.getNotificationBackgroundView();
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setCapsuleProgress(float f) {
        this.capsuleProgress = f;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public final void updateClipping() {
        super.updateClipping();
        ExpandableView view = getView();
        CapsuleItemView capsuleItemView = view instanceof CapsuleItemView ? (CapsuleItemView) view : null;
        if (capsuleItemView != null) {
            capsuleItemView.getLocation().loadViewStateClipInfo(capsuleItemView.getViewState());
            capsuleItemView.invalidateItemLocation();
        }
    }
}
