package com.oplus.systemui.notification.aod.notification;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.row.overlay.NotificationOverlayBackgroundView;
import com.oplus.systemui.notification.row.overlay.OplusNotificationOverlayInteractor;
import com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NormalBgAodWrapper implements AodViewWrapper {
    private final NotificationAodBackgroundChanger aodBackgroundChanger;
    private final NotificationAodLogger aodLog;
    private final NotificationAodStrokeInnerShadowChanger aodStrokeInnerShadowChanger;
    private final Context context;
    private Pair<Integer, Integer> layer0;
    private Pair<Integer, Integer> layer1;
    private Pair<Integer, Integer> layer2;
    private final OplusNotificationOverlayInteractor overlayInteractor;
    public ExpandableNotificationRow view;

    public NormalBgAodWrapper(Context context, OplusNotificationOverlayInteractor oplusNotificationOverlayInteractor, NotificationAodBackgroundChanger notificationAodBackgroundChanger, NotificationAodStrokeInnerShadowChanger notificationAodStrokeInnerShadowChanger, NotificationAodLogger notificationAodLogger) {
        this.context = context;
        this.overlayInteractor = oplusNotificationOverlayInteractor;
        this.aodBackgroundChanger = notificationAodBackgroundChanger;
        this.aodStrokeInnerShadowChanger = notificationAodStrokeInnerShadowChanger;
        this.aodLog = notificationAodLogger;
        this.layer0 = TuplesKt.to(Integer.valueOf(context.getColor(R.color.aod_notification_card_normal_top_layer)), Integer.valueOf(context.getColor(R.color.aod_notification_card_normal_bottom_layer)));
        this.layer1 = TuplesKt.to(Integer.valueOf(context.getColor(R.color.aod_notification_card_first_top_layer)), Integer.valueOf(context.getColor(R.color.aod_notification_card_first_bottom_layer)));
        this.layer2 = TuplesKt.to(Integer.valueOf(context.getColor(R.color.aod_notification_card_second_top_layer)), Integer.valueOf(context.getColor(R.color.aod_notification_card_second_bottom_layer)));
    }

    private final Pair<Integer, Integer> getEndColor() {
        int type = getType();
        return type != 1 ? type != 2 ? this.layer0 : this.layer2 : this.layer1;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair getOplusDrawableAndType(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r4, int r5) {
        /*
            com.android.systemui.statusbar.notification.row.NotificationBackgroundView r0 = r4.mBackgroundNormal
            com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt r0 = r0.getExt()
            com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp r0 = (com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp) r0
            r1 = 0
            if (r5 == 0) goto L41
            r2 = 2131364403(0x7f0a0a33, float:1.8348642E38)
            android.view.View r2 = r4.findViewById(r2)
            com.oplus.systemui.notification.row.overlay.NotificationOverlayBackgroundView r2 = (com.oplus.systemui.notification.row.overlay.NotificationOverlayBackgroundView) r2
            if (r2 == 0) goto L21
            android.graphics.drawable.Drawable r2 = r2.getBlurDrawable()
            boolean r3 = r2 instanceof com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable
            if (r3 == 0) goto L21
            com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable r2 = (com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable) r2
            goto L22
        L21:
            r2 = r1
        L22:
            if (r2 != 0) goto L42
            com.android.systemui.statusbar.notification.row.NotificationBackgroundView r4 = r4.mBackgroundNormal
            com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt r4 = r4.getExt()
            com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp r4 = (com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp) r4
            com.oplus.systemui.notification.row.stacking.KeyguardStackingBackgroundControl r4 = r4.getKeyguardStackingBackgroundControl()
            android.graphics.drawable.Drawable r4 = r4.getTagStackBlurDrawable()
            boolean r2 = r4 instanceof com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable
            if (r2 == 0) goto L3c
            com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable r4 = (com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable) r4
            r2 = r4
            goto L3d
        L3c:
            r2 = r1
        L3d:
            if (r2 == 0) goto L42
            r5 = 1
            goto L42
        L41:
            r2 = r1
        L42:
            if (r2 != 0) goto L5a
            com.oplusos.systemui.common.blurability.ViewBlurProxy r4 = r0.getViewBlurProxy()
            if (r4 == 0) goto L51
            com.oplusos.systemui.common.blurability.ViewBlurProxy$Companion r0 = com.oplusos.systemui.common.blurability.ViewBlurProxy.Companion
            android.graphics.drawable.Drawable r4 = r4.getBlurDrawable(r1)
            goto L52
        L51:
            r4 = r1
        L52:
            boolean r0 = r4 instanceof com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable
            if (r0 == 0) goto L5b
            r1 = r4
            com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable r1 = (com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable) r1
            goto L5b
        L5a:
            r1 = r2
        L5b:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            kotlin.Pair r4 = kotlin.TuplesKt.to(r1, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.aod.notification.NormalBgAodWrapper.getOplusDrawableAndType(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow, int):kotlin.Pair");
    }

    private final int getType() {
        NotificationBackgroundViewExtImp notificationBackgroundViewExtImp = (NotificationBackgroundViewExtImp) getView().mBackgroundNormal.getExt();
        if (!this.overlayInteractor.isOverlayShowing(getView(), true) && (notificationBackgroundViewExtImp.getStackedNotificationMaskColor() == 0 || notificationBackgroundViewExtImp.getStackedType() != 2)) {
            return (notificationBackgroundViewExtImp.getStackedNotificationMaskColor() == 0 || notificationBackgroundViewExtImp.getStackedType() != 1) ? 0 : 1;
        }
        return 2;
    }

    public final void clearStackColor(NotificationOverlayBackgroundView notificationOverlayBackgroundView) {
        Drawable blurDrawable = notificationOverlayBackgroundView.getBlurDrawable();
        PlatformBlurDrawable platformBlurDrawable = blurDrawable instanceof PlatformBlurDrawable ? (PlatformBlurDrawable) blurDrawable : null;
        if (platformBlurDrawable != null) {
            platformBlurDrawable.setAodState(false);
            if (platformBlurDrawable.isAodDirty) {
                this.aodLog.logClearAodDirty(platformBlurDrawable, "clearStackColor", getView(), 2);
                platformBlurDrawable.changeBlurColor(platformBlurDrawable.getCurrentBlurMixConfig(), true);
            }
        }
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public NormalBgAodColor createAodColor(int i) {
        BgAodData empty;
        Set<PlatformBlurDrawable> linkedHashSet;
        PlatformBlurDrawable platformBlurDrawable = (PlatformBlurDrawable) getOplusDrawableAndType(getView(), getType()).getFirst();
        if (platformBlurDrawable == null || (empty = AodBgViewWrapperKt.access$readBgAodData(platformBlurDrawable, getType())) == null) {
            empty = AodBgConstants.INSTANCE.getEMPTY();
        }
        Pair<Integer, Integer> endColor = getEndColor();
        int type = getType();
        NormalBgAodColor aodColor = getAodColor();
        if (aodColor == null || (linkedHashSet = aodColor.getFirstStackCache()) == null) {
            linkedHashSet = new LinkedHashSet<>();
        }
        return AodBgViewWrapperKt.access$createBgAodColor(empty, endColor, type, linkedHashSet);
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public NormalBgAodColor getAodColor() {
        AodColor aodColor = AodViewWrapper.Companion.getAodColor(getView().mBackgroundNormal);
        if (aodColor instanceof NormalBgAodColor) {
            return (NormalBgAodColor) aodColor;
        }
        return null;
    }

    public final NotificationAodStrokeInnerShadowChanger getAodStrokeInnerShadowChanger() {
        return this.aodStrokeInnerShadowChanger;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public ExpandableNotificationRow getView() {
        ExpandableNotificationRow expandableNotificationRow = this.view;
        if (expandableNotificationRow != null) {
            return expandableNotificationRow;
        }
        return null;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public boolean isSame(NormalBgAodColor normalBgAodColor) {
        BgAodData bgAodDataAccess$readBgAodData;
        PlatformBlurDrawable platformBlurDrawable = (PlatformBlurDrawable) getOplusDrawableAndType(getView(), getType()).getFirst();
        return Intrinsics.areEqual((platformBlurDrawable == null || (bgAodDataAccess$readBgAodData = AodBgViewWrapperKt.access$readBgAodData(platformBlurDrawable, getType())) == null) ? null : bgAodDataAccess$readBgAodData.getOrigin(), normalBgAodColor.getStart().getOrigin());
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void restoreColor(NormalBgAodColor normalBgAodColor) {
        int type = getType();
        PlatformBlurDrawable platformBlurDrawable = (PlatformBlurDrawable) getOplusDrawableAndType(getView(), type).getFirst();
        if (platformBlurDrawable != null) {
            this.aodLog.logClearAodDirty(platformBlurDrawable, "restoreColor", getView(), type);
            platformBlurDrawable.setAodState(false);
            platformBlurDrawable.changeBlurColor(platformBlurDrawable.getCurrentBlurMixConfig(), true);
        }
        this.aodBackgroundChanger.changeAodViewColor(getView(), 0.0f);
        this.aodStrokeInnerShadowChanger.changeAodEffectAlpha(getView(), 0.0f, OplusDarkModeUtil.isNightMode(this.context));
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void setAodColor(NormalBgAodColor normalBgAodColor) {
        Set<PlatformBlurDrawable> firstStackCache;
        NormalBgAodColor aodColor = getAodColor();
        AodViewWrapper.Companion.setAodColor(getView().mBackgroundNormal, normalBgAodColor);
        if (normalBgAodColor == null) {
            PlatformBlurDrawable platformBlurDrawable = (PlatformBlurDrawable) getOplusDrawableAndType(getView(), 0).getFirst();
            if (platformBlurDrawable != null) {
                platformBlurDrawable.setAodState(false);
                if (platformBlurDrawable.isAodDirty) {
                    this.aodLog.logClearAodDirty(platformBlurDrawable, "setNull", getView(), 0);
                    platformBlurDrawable.changeBlurColor(platformBlurDrawable.getCurrentBlurMixConfig(), true);
                }
            }
            if (aodColor == null || (firstStackCache = aodColor.getFirstStackCache()) == null) {
                return;
            }
            for (PlatformBlurDrawable platformBlurDrawable2 : firstStackCache) {
                if (platformBlurDrawable2.isAodDirty) {
                    this.aodLog.logClearAodDirty(platformBlurDrawable2, "setNull", getView(), 1);
                    platformBlurDrawable2.changeBlurColor(platformBlurDrawable2.getCurrentBlurMixConfig(), true);
                }
            }
        }
    }

    public final void setStackColor(NotificationOverlayBackgroundView notificationOverlayBackgroundView) {
        NormalBgAodColor aodColor = getAodColor();
        BgAodData curr = aodColor != null ? aodColor.getCurr() : null;
        notificationOverlayBackgroundView.preApplyBlurConfig();
        Drawable blurDrawable = notificationOverlayBackgroundView.getBlurDrawable();
        PlatformBlurDrawable platformBlurDrawable = blurDrawable instanceof PlatformBlurDrawable ? (PlatformBlurDrawable) blurDrawable : null;
        if (platformBlurDrawable != null) {
            this.aodLog.tryLogStart(platformBlurDrawable, "setStackColor", getView(), 2);
            platformBlurDrawable.setAodState(curr != null);
            if (curr == null) {
                curr = AodBgConstants.INSTANCE.getEMPTY();
            }
            AodBgViewWrapperKt.writeBgAodData(platformBlurDrawable, curr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bf  */
    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateColor(com.oplus.systemui.notification.aod.notification.NormalBgAodColor r13, float r14) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.aod.notification.NormalBgAodWrapper.updateColor(com.oplus.systemui.notification.aod.notification.NormalBgAodColor, float):void");
    }

    public final void updateResource() {
        this.layer0 = TuplesKt.to(Integer.valueOf(this.context.getColor(R.color.aod_notification_card_normal_top_layer)), Integer.valueOf(this.context.getColor(R.color.aod_notification_card_normal_bottom_layer)));
        this.layer1 = TuplesKt.to(Integer.valueOf(this.context.getColor(R.color.aod_notification_card_first_top_layer)), Integer.valueOf(this.context.getColor(R.color.aod_notification_card_first_bottom_layer)));
        this.layer2 = TuplesKt.to(Integer.valueOf(this.context.getColor(R.color.aod_notification_card_second_top_layer)), Integer.valueOf(this.context.getColor(R.color.aod_notification_card_second_bottom_layer)));
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void setView(ExpandableNotificationRow expandableNotificationRow) {
        this.view = expandableNotificationRow;
    }
}
