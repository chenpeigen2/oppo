package com.android.systemui.util.lifecycle.kairos;

import com.android.systemui.kairos.BuildScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RepeatWhenAttachedKairosKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Function1 function1 = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        switch (i) {
            case 0:
                if (zBooleanValue) {
                    function1.invoke(buildScope);
                }
                break;
            case 1:
                if (zBooleanValue) {
                    function1.invoke(buildScope);
                }
                break;
            default:
                if (zBooleanValue) {
                    function1.invoke(buildScope);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
