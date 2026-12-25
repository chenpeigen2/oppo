package com.oplus.systemui.notification.row.menupanel.session;

import android.graphics.drawable.Drawable;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.oplus.posteffect.drawable.MetaBallBlurDrawable;
import com.oplus.systemui.notification.row.NotificationMenuRowProviderKt;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MetaBallBlendPrepare implements OverlayMenuPrepare {
    public boolean cancelled;
    private final ExpandableNotificationRow row;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.menupanel.session.MetaBallBlendPrepare$start$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OverlayMenuPrepareCallback $callback;
        public /* synthetic */ MetaBallBlendPrepare this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.cancelled) {
                return;
            }
            this.$callback.onReady();
        }
    }

    public MetaBallBlendPrepare(ExpandableNotificationRow expandableNotificationRow) {
        this.row = expandableNotificationRow;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public final void cancel() {
        this.cancelled = true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public void start(OverlayMenuPrepareCallback overlayMenuPrepareCallback) {
        NotificationBackgroundViewExt ext;
        ViewBlurProxy viewBlurProxy;
        MetaBallBlurDrawable metaBallBlurDrawableTryGetMetaBallBlurDrawable;
        this.cancelled = false;
        NotificationBackgroundView notificationBackgroundView = this.row.mBackgroundNormal;
        if (notificationBackgroundView != null && (ext = notificationBackgroundView.getExt()) != null && (viewBlurProxy = ext.getViewBlurProxy()) != null) {
            ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
            Drawable blurDrawable = viewBlurProxy.getBlurDrawable(null);
            if (blurDrawable != null && (metaBallBlurDrawableTryGetMetaBallBlurDrawable = NotificationMenuRowProviderKt.tryGetMetaBallBlurDrawable(blurDrawable)) != null) {
                NotificationMenuRowProviderKt.setBlendRange(metaBallBlurDrawableTryGetMetaBallBlurDrawable, 1, "MetaBallBlendPrepare", 1);
            }
        }
        ExpandableNotificationRow expandableNotificationRow = this.row;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$callback = overlayMenuPrepareCallback;
        VarHandle.storeStoreFence();
        expandableNotificationRow.post(anonymousClass1);
    }
}
