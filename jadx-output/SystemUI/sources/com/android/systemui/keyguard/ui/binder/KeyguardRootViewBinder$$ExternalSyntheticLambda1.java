package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardRootViewBinder$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                View view = (View) ((Map) obj).get(Integer.valueOf(R.id.burn_in_layer));
                if (view != null) {
                    return Float.valueOf(view.getTranslationY());
                }
                return null;
            case 1:
                View view2 = (View) ((Map) obj).get(Integer.valueOf(R.id.burn_in_layer));
                if (view2 != null) {
                    return Float.valueOf(view2.getTranslationX());
                }
                return null;
            default:
                return Float.valueOf(((ViewGroup) obj).getAlpha());
        }
    }
}
