package com.oplus.systemui.statusbar.notification.row;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.ActivatableNotificationView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx;
import com.oplus.systemui.notification.material.NotificationSpotLightDelegate;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusActivatableNotificationViewExImpl extends OplusExpandableOutlineViewExImpl implements OplusActivatableNotificationViewEx {
    private final Context context;
    private NotificationBackgroundView notiBgView;
    public boolean skipNotificationSpotLightForCapture;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.OplusActivatableNotificationViewExImpl$drawNotificationSpotLightIfInstalled$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements NotificationSpotLightDelegate.NotificationSpotLightClipPathProvider {
        public /* synthetic */ ActivatableNotificationView $host;
        public /* synthetic */ OplusActivatableNotificationViewExImpl this$0;

        @Override // com.oplus.systemui.notification.material.NotificationSpotLightDelegate.NotificationSpotLightClipPathProvider
        public final NotificationSpotLightDelegate.ClipSpec getClipSpec() {
            return this.this$0.getSpotLightClipSpec(this.$host);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.OplusActivatableNotificationViewExImpl$initRowBg$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC22651 implements Runnable {
        public /* synthetic */ OplusActivatableNotificationViewExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            NotificationBackgroundView notiBgView = this.this$0.getNotiBgView();
            if (notiBgView != null) {
                notiBgView.invalidate();
            }
        }
    }

    public OplusActivatableNotificationViewExImpl(Context context) {
        super(context);
        this.context = context;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableOutlineViewExImpl, com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    public /* bridge */ /* synthetic */ void bind(View view) {
        super.bind(view);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx
    public void drawNotificationSpotLightIfInstalled(ActivatableNotificationView activatableNotificationView, Canvas canvas) {
        NotificationSpotLightDelegate.Companion companion = NotificationSpotLightDelegate.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$host = activatableNotificationView;
        VarHandle.storeStoreFence();
        companion.draw(activatableNotificationView, canvas, anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx
    public int getNormalColor(Context context) {
        return context.getColor(R.color.notification_material_background_color_compass);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx
    public NotificationBackgroundView getNotiBgView() {
        return this.notiBgView;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableOutlineViewExImpl, com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public /* bridge */ /* synthetic */ NotificationBackgroundView getNotificationBackgroundView() {
        return super.getNotificationBackgroundView();
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx
    public boolean getSkipNotificationSpotLightForCapture() {
        return this.skipNotificationSpotLightForCapture;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx
    public void initRowBg(NotificationBackgroundView notificationBackgroundView) {
        NotificationBackgroundView notiBgView;
        NotificationBackgroundViewExt ext;
        setNotiBgView(notificationBackgroundView);
        NotificationBackgroundView notiBgView2 = getNotiBgView();
        if (notiBgView2 != null && (ext = notiBgView2.getExt()) != null) {
            ext.init();
        }
        NotificationBackgroundView notiBgView3 = getNotiBgView();
        if (notiBgView3 == null || !notiBgView3.isAttachedToWindow() || (notiBgView = getNotiBgView()) == null) {
            return;
        }
        RunnableC22651 runnableC22651 = new RunnableC22651();
        runnableC22651.this$0 = this;
        VarHandle.storeStoreFence();
        notiBgView.post(runnableC22651);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx
    public void setNotiBgView(NotificationBackgroundView notificationBackgroundView) {
        this.notiBgView = notificationBackgroundView;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx
    public void setSkipNotificationSpotLightForCapture(boolean z) {
        this.skipNotificationSpotLightForCapture = z;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    public final boolean shouldUseSmoothClip() {
        NotificationBackgroundViewExt ext;
        if (super.shouldUseSmoothClip()) {
            return true;
        }
        NotificationBackgroundView notiBgView = getNotiBgView();
        return (notiBgView == null || (ext = notiBgView.getExt()) == null || ext.noColorized()) ? false : true;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    public final void syncClipCanvasToBgView(float f, int i, int i2, float f2, int i3, int i4) {
        NotificationBackgroundView notiBgView = getNotiBgView();
        if ((notiBgView != null ? notiBgView.getExt() : null) instanceof NotificationBackgroundViewExtImp) {
            NotificationBackgroundView notiBgView2 = getNotiBgView();
            notiBgView2.getClass();
            NotificationBackgroundViewExtImp notificationBackgroundViewExtImp = (NotificationBackgroundViewExtImp) notiBgView2.getExt();
            if (notificationBackgroundViewExtImp.getClipLeft() == i && notificationBackgroundViewExtImp.getClipRight() == i3 && notificationBackgroundViewExtImp.getClipTop() == i2 && notificationBackgroundViewExtImp.getClipBottom() == i4 && notificationBackgroundViewExtImp.getClipTopRadius() == f && notificationBackgroundViewExtImp.getClipBottomRadius() == f2) {
                return;
            }
            notificationBackgroundViewExtImp.setClipLeft(i);
            notificationBackgroundViewExtImp.setClipRight(i3);
            notificationBackgroundViewExtImp.setClipTop(i2);
            notificationBackgroundViewExtImp.setClipBottom(i4);
            notificationBackgroundViewExtImp.setClipTopRadius(f);
            notificationBackgroundViewExtImp.setClipBottomRadius(f2);
            shouldUseSmoothClip();
            notificationBackgroundViewExtImp.updateRadius(f, f2);
            NotificationBackgroundView notiBgView3 = getNotiBgView();
            if (notiBgView3 != null) {
                notiBgView3.invalidate();
            }
        }
    }
}
