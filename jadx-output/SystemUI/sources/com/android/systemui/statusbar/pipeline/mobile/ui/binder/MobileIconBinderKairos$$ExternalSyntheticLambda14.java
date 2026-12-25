package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import android.widget.ImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconBinderKairos$$ExternalSyntheticLambda14 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ImageView f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ImageView imageView = this.f$0;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        switch (i) {
            case 0:
                imageView.setVisibility(zBooleanValue ? 0 : 8);
                break;
            default:
                imageView.setVisibility(zBooleanValue ? 0 : 8);
                break;
        }
        return Unit.INSTANCE;
    }
}
