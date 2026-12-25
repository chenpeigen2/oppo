package com.android.systemui.statusbar.notification.icon.domain.interactor;

import com.android.systemui.kairos.util.Either;
import com.android.systemui.kairos.util.EitherKt;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore;
import com.android.systemui.statusbar.notification.shared.ActiveBundleModel;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationGroupModel;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.statusbar.notification.shared.ActivePipelineEntryModel;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ActiveNotificationsStore f$0;
    public /* synthetic */ NotificationIconsInteractor f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ String f$7;
    public /* synthetic */ boolean f$8;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Either eitherSecond;
        ActiveNotificationsStore activeNotificationsStore = this.f$0;
        NotificationIconsInteractor notificationIconsInteractor = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        boolean z3 = this.f$4;
        boolean z4 = this.f$5;
        boolean z5 = this.f$6;
        String str = this.f$7;
        boolean z6 = this.f$8;
        ActivePipelineEntryModel activePipelineEntryModel = activeNotificationsStore.get((ActiveNotificationsStore.Key) obj);
        if (activePipelineEntryModel != null) {
            if (activePipelineEntryModel instanceof ActiveBundleModel) {
                ActiveBundleModel activeBundleModel = (ActiveBundleModel) activePipelineEntryModel;
                notificationIconsInteractor.getClass();
                eitherSecond = (z2 && (z || !NotificationIconsInteractor.areAllChildrenSuppressed(activeBundleModel.getChildren()))) ? Either.Companion.first(new ActiveNotificationIconModel(activeBundleModel.getKey(), activeBundleModel.getKey(), activeBundleModel.getIcon(), activeBundleModel.getIcon(), activeBundleModel.getIcon(), false, activeBundleModel.getKey(), activeBundleModel.getChildren().size())) : null;
            } else if (activePipelineEntryModel instanceof ActiveNotificationGroupModel) {
                eitherSecond = Either.Companion.second(((ActiveNotificationGroupModel) activePipelineEntryModel).getSummary());
            } else if (activePipelineEntryModel instanceof ActiveNotificationModel) {
                eitherSecond = Either.Companion.second(activePipelineEntryModel);
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            }
            if (eitherSecond != null) {
                NotificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1 notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1 = new NotificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1();
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$0 = notificationIconsInteractor;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$1 = z;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$2 = z2;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$3 = z3;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$4 = z4;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$5 = z5;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$6 = str;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$7 = z6;
                VarHandle.storeStoreFence();
                return (ActiveNotificationIconModel) EitherKt.mergeSecond(eitherSecond, notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1);
            }
        }
        return null;
    }
}
