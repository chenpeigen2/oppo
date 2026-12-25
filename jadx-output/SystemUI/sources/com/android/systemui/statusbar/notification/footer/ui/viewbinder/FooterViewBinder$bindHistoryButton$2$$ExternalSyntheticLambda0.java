package com.android.systemui.statusbar.notification.footer.ui.viewbinder;

import android.view.View;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FooterViewBinder$bindHistoryButton$2$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationActivityStarter f$0;
    public /* synthetic */ NotificationActivityStarter.SettingsIntent f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.startSettingsIntent((View) obj, this.f$1);
                break;
            default:
                this.f$0.startSettingsIntent((View) obj, this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
