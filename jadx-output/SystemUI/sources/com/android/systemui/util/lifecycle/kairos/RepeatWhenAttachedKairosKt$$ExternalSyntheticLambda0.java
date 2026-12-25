package com.android.systemui.util.lifecycle.kairos;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RepeatWhenAttachedKairosKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        String str2 = (String) obj;
        switch (this.$r8$classId) {
            case 0:
                str = "-focusState";
                break;
            case 1:
                str = "-attachedState";
                break;
            default:
                str = "-visibleState";
                break;
        }
        return Bundler$$ExternalSyntheticOutline0.m(str2, str);
    }
}
