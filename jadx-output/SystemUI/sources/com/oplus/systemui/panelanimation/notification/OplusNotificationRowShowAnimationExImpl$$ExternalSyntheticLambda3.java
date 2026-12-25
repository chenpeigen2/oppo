package com.oplus.systemui.panelanimation.notification;

import com.android.systemui.statusbar.notification.row.ExpandableView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusNotificationRowShowAnimationExImpl$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusNotificationRowShowAnimationExImpl f$0;
    public /* synthetic */ ExpandableView f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.updateViewStateAlpha(this.f$1, ((Float) obj).floatValue(), this.f$2);
                break;
            case 1:
                this.f$0.updateViewStateScale(this.f$1, ((Float) obj).floatValue(), this.f$2);
                break;
            case 2:
                this.f$0.updateViewStateAlpha(this.f$1, ((Float) obj).floatValue(), this.f$2);
                break;
            default:
                this.f$0.updateViewStateScale(this.f$1, ((Float) obj).floatValue(), this.f$2);
                break;
        }
        return Unit.INSTANCE;
    }
}
