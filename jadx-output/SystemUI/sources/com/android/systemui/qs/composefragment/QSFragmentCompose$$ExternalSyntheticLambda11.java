package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.State;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda11 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                int i2 = QSFragmentCompose.$r8$clinit;
                Boolean bool = (Boolean) ((State) obj).getValue();
                bool.booleanValue();
                return bool;
            case 1:
                int i3 = QSFragmentCompose.$r8$clinit;
                Boolean bool2 = (Boolean) ((State) obj).getValue();
                bool2.booleanValue();
                return bool2;
            default:
                int i4 = QSFragmentCompose.$r8$clinit;
                ((Runnable) obj).run();
                return Boolean.TRUE;
        }
    }
}
