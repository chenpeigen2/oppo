package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.widget.ImageView;
import com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ScenarioCapsuleViewBinder$$ExternalSyntheticLambda16 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                break;
            case 1:
                ((ImageView) obj).setImageResource(((Number) ((Function0) obj2).invoke()).intValue());
                break;
            default:
                ((PrivacyScenarioCapsuleViewModel) obj2).onCapsuleClick(null);
                break;
        }
        return Unit.INSTANCE;
    }
}
