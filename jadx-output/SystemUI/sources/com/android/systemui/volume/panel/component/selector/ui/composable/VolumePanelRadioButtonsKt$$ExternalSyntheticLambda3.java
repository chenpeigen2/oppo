package com.android.systemui.volume.panel.component.selector.ui.composable;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumePanelRadioButtonsKt$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ List f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((Item) this.f$0.get(this.f$1)).getOnItemSelected().invoke();
                break;
            default:
                ((Item) this.f$0.get(this.f$1)).getOnItemSelected().invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
