package com.android.systemui.personalcontext.attribution;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AttributionDialogComposableKt$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Context context = this.f$0;
        switch (i) {
            case 0:
                context.startActivity(new Intent("android.settings.PERSONAL_CONTEXT_SETTINGS"));
                Activity activity = AttributionDialogComposableKt.getActivity(context);
                if (activity != null) {
                    activity.finish();
                }
                break;
            case 1:
                Activity activity2 = AttributionDialogComposableKt.getActivity(context);
                if (activity2 != null) {
                    activity2.finish();
                }
                break;
            default:
                Activity activity3 = AttributionDialogComposableKt.getActivity(context);
                if (activity3 != null) {
                    activity3.finish();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
