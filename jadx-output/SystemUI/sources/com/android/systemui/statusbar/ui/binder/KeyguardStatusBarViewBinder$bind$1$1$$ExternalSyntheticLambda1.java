package com.android.systemui.statusbar.ui.binder;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class KeyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ View f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        View view = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        switch (i) {
            case 0:
                view.setTranslationX(fFloatValue);
                break;
            case 1:
                view.setAlpha(fFloatValue);
                break;
            case 2:
                view.setTranslationX(fFloatValue);
                break;
            default:
                view.setAlpha(fFloatValue);
                break;
        }
        return Unit.INSTANCE;
    }
}
