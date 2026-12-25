package com.android.systemui.keyguard.ui.viewmodel;

import android.transition.Transition;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardBlueprintViewModel$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transition f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Transition transition = this.f$0;
        Set set = (Set) obj;
        switch (i) {
            case 0:
                set.add(transition);
                break;
            case 1:
                set.remove(transition);
                break;
            case 2:
                set.remove(transition);
                break;
            case 3:
                set.remove(transition);
                break;
            case 4:
                set.add(transition);
                break;
            case 5:
                set.add(transition);
                break;
            default:
                set.remove(transition);
                break;
        }
        return Unit.INSTANCE;
    }
}
