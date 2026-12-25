package com.oplus.systemui.statusbar.notification.customcard;

import android.content.Context;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.oplus.systemui.notification.row.NotificationBackgroundCustomRowHandler;
import com.oplus.systemui.notification.row.NotificationMenuRowProviderKt;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusCustomRowControllerManager$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ OplusCustomRowController f$0;
    public /* synthetic */ ViewBlurProxy f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OplusCustomRowController oplusCustomRowController = this.f$0;
        ViewBlurProxy viewBlurProxy = this.f$1;
        NotificationBackgroundCustomRowHandler notificationBackgroundCustomRowHandler = NotificationBackgroundCustomRowHandler.INSTANCE;
        Context context = oplusCustomRowController.getView().getContext();
        CustomRowEntry entry = oplusCustomRowController.getView().getEntry();
        ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
        notificationBackgroundCustomRowHandler.updateDrawableMetaColor(context, entry, NotificationMenuRowProviderKt.tryGetMetaBallBlurDrawable(viewBlurProxy.getBlurDrawable(null)));
        return Unit.INSTANCE;
    }
}
