package com.android.systemui.util.animation;

import android.content.Context;
import android.view.Display;
import kotlin.jvm.functions.Function0;
import kotlin.properties.ReadWriteProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ScreenOffAnimationGuardKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ReadWriteProperty f$0;

    public /* synthetic */ ScreenOffAnimationGuardKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Display display;
        Display display2;
        int i = this.$r8$classId;
        ReadWriteProperty readWriteProperty = this.f$0;
        switch (i) {
            case 0:
                Context context = (Context) readWriteProperty.getValue(null, ScreenOffAnimationGuardKt.$$delegatedProperties[0]);
                return Boolean.valueOf((context == null || (display = context.getDisplay()) == null || display.getCommittedState() != 1) ? false : true);
            default:
                Context context2 = (Context) readWriteProperty.getValue(null, ScreenOffAnimationGuardKt.$$delegatedProperties[1]);
                return Boolean.valueOf((context2 == null || (display2 = context2.getDisplay()) == null || display2.getCommittedState() != 1) ? false : true);
        }
    }
}
