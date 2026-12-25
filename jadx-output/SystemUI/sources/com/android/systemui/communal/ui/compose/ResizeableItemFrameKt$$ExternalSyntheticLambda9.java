package com.android.systemui.communal.ui.compose;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ View f$2;
    public /* synthetic */ String f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                Function0 function0 = this.f$1;
                View view = this.f$2;
                String str = this.f$3;
                if (z) {
                    function0.invoke();
                    view.announceForAccessibility(str);
                }
                break;
            default:
                boolean z2 = this.f$0;
                Function0 function02 = this.f$1;
                View view2 = this.f$2;
                String str2 = this.f$3;
                if (z2) {
                    function02.invoke();
                    view2.announceForAccessibility(str2);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
