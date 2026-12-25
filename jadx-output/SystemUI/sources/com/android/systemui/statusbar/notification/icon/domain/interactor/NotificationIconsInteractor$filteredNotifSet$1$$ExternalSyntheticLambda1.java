package com.android.systemui.statusbar.notification.icon.domain.interactor;

import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.wm.shell.bubbles.Bubbles;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.optionals.OptionalsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class NotificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ NotificationIconsInteractor f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ String f$6;
    public /* synthetic */ boolean f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        NotificationIconsInteractor notificationIconsInteractor = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        boolean z3 = this.f$3;
        boolean z4 = this.f$4;
        boolean z5 = this.f$5;
        String str2 = this.f$6;
        boolean z6 = this.f$7;
        ActiveNotificationModel activeNotificationModel = (ActiveNotificationModel) obj;
        boolean zAccess$shouldShowNotificationIcon = NotificationIconsInteractor.access$shouldShowNotificationIcon(notificationIconsInteractor, activeNotificationModel, z, z2 || activeNotificationModel.isCtsTest, z3, z4, z5, str2, z6);
        if (!z && activeNotificationModel.isAmbient) {
            str = "isAmbient";
        } else if (!z2 && activeNotificationModel.isOplusNormalSilent) {
            str = "isOplusNormalSilent";
        } else if (!activeNotificationModel.getOplusShouldShowIcon()) {
            str = "oplusShouldShowIcon";
        } else if (!z2 && activeNotificationModel.isSilent) {
            str = "isSilent";
        } else if (!z3 && activeNotificationModel.isRowDismissed) {
            str = "isRowDismissed";
        } else if (!z4 && activeNotificationModel.isLastMessageFromReply) {
            str = "isLastMessageFromReply";
        } else if (!z && activeNotificationModel.isSuppressedFromStatusBar) {
            str = "isSuppressedFromStatusBar";
        } else if (z5 || !activeNotificationModel.isPulsing || z6) {
            Bubbles bubbles = (Bubbles) OptionalsKt.getOrNull(notificationIconsInteractor.bubbles);
            str = (bubbles == null || !bubbles.isBubbleExpanded(activeNotificationModel.getKey())) ? Intrinsics.areEqual(activeNotificationModel.getKey(), str2) ? "aodPromotedKeyToHide" : "other reason" : "isBubbleExpanded";
        } else {
            str = "isPulsing";
        }
        if (!zAccess$shouldShowNotificationIcon) {
            notificationIconsInteractor.collapsedStatusBarFragmentLogger.logHideNotificationIcon(activeNotificationModel.getPackageName(), str);
        }
        if (!zAccess$shouldShowNotificationIcon) {
            activeNotificationModel = null;
        }
        if (activeNotificationModel == null || activeNotificationModel.getGroupKey() == null) {
            return null;
        }
        return new ActiveNotificationIconModel(activeNotificationModel.getKey(), activeNotificationModel.getGroupKey(), activeNotificationModel.getShelfIcon(), activeNotificationModel.getStatusBarIcon(), activeNotificationModel.getAodIcon(), activeNotificationModel.isAmbient, activeNotificationModel.getPackageName(), activeNotificationModel.getUntruncatedChildCount());
    }
}
