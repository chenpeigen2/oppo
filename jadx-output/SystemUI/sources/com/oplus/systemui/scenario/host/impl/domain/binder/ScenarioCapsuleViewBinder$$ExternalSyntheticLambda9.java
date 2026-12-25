package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.view.View;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.State;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ScenarioCapsuleViewBinder$$ExternalSyntheticLambda9 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ State f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        View view = this.f$1;
        State state = this.f$2;
        int i = (((Boolean) state.getValue()).booleanValue() || !z) ? view.getVisibility() == 4 ? 4 : 0 : 8;
        if (view.getVisibility() != i) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                MobileInputLogger$$ExternalSyntheticOutline0.m(i, "ScenarioCapsuleViewBinder-->", "SystemUi--QuickSettings", TextFieldImplKt$$ExternalSyntheticOutline0.m("SyncHostVisibility showCapsule=", ", isLandscape=", ", visibility=", ((Boolean) state.getValue()).booleanValue(), z));
            }
            view.setVisibility(i);
        }
        return Unit.INSTANCE;
    }
}
