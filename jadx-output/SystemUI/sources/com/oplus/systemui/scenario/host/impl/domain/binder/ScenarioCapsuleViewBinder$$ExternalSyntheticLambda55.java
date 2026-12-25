package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.content.Context;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.qs.base.res.drawable.TileDrawableWrapper;
import com.oplus.systemui.scenario.host.impl.domain.widget.ScenarioLightBackgroundDrawable;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ScenarioCapsuleViewBinder$$ExternalSyntheticLambda55 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view = new View((Context) obj);
        view.setId(R.id.scenario_dialog_view_bg);
        ScenarioLightBackgroundDrawable scenarioLightBackgroundDrawable = new ScenarioLightBackgroundDrawable(view, new TileDrawableWrapper(null));
        view.setTag(scenarioLightBackgroundDrawable);
        view.setBackground(scenarioLightBackgroundDrawable);
        return view;
    }
}
