package com.oplus.systemui.statusbar.notification.row.menupanel;

import android.graphics.Rect;
import android.view.View;
import com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView;
import com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationRowCloner$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ NotificationExtButtonView f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ Rect f$3;
    public /* synthetic */ View f$4;
    public /* synthetic */ ExtButtonContentCaptureState f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationExtButtonView notificationExtButtonView = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        Rect rect = this.f$3;
        View view = this.f$4;
        ExtButtonContentCaptureState extButtonContentCaptureState = this.f$5;
        NotificationRowCloner.Companion companion = NotificationRowCloner.Companion;
        notificationExtButtonView.setTranslationX(f);
        notificationExtButtonView.setTranslationY(f2);
        notificationExtButtonView.setClipBounds(rect);
        if (view != null && extButtonContentCaptureState != null) {
            view.setTranslationX(extButtonContentCaptureState.getTranslationX());
            view.setTranslationY(extButtonContentCaptureState.getTranslationY());
            view.setScaleX(extButtonContentCaptureState.getScaleX());
            view.setScaleY(extButtonContentCaptureState.getScaleY());
            view.setPivotX(extButtonContentCaptureState.getPivotX());
            view.setPivotY(extButtonContentCaptureState.getPivotY());
        }
        return Unit.INSTANCE;
    }
}
