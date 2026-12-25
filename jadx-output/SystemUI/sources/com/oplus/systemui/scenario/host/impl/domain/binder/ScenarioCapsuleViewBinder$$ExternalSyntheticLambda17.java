package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.util.Log;
import android.view.View;
import androidx.compose.runtime.State;
import com.oplus.systemui.notification.mediapanel.util.AodMediaStatisticUtil;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel;
import com.oplus.systemui.scenario.host.impl.domain.widget.ScenarioLightBackgroundDrawable;
import com.oplusos.systemui.common.outline.RoundRectOutlineProvider;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ScenarioCapsuleViewBinder$$ExternalSyntheticLambda17 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ RoundRectOutlineProvider f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ PrivacyScenarioCapsuleViewModel f$3;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        RoundRectOutlineProvider roundRectOutlineProvider = this.f$1;
        State state2 = this.f$2;
        PrivacyScenarioCapsuleViewModel privacyScenarioCapsuleViewModel = this.f$3;
        View view = (View) obj;
        ScenarioLightBackgroundDrawable scenarioLightBackgroundDrawable = (ScenarioLightBackgroundDrawable) view.getTag();
        LogUtil.i$default(LogUtil.TAG_QS, "ScenarioCapsuleViewBinder", "collectContainerBackground: builder=" + state + ", outline" + roundRectOutlineProvider, null, 8);
        scenarioLightBackgroundDrawable.setBaseDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) state.getValue(), view, false, 6));
        scenarioLightBackgroundDrawable.setPathProvider(roundRectOutlineProvider);
        String str = (String) state2.getValue();
        switch (str.hashCode()) {
            case 3202370:
                if (str.equals("hide")) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", "ScenarioCapsuleViewBinder-->hide scenario light");
                    }
                    scenarioLightBackgroundDrawable.setLightVisible(false);
                    break;
                }
                break;
            case 3387234:
                if (str.equals("noop") && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "ScenarioCapsuleViewBinder-->scenario NO_OP");
                    break;
                }
                break;
            case 3443508:
                if (str.equals(AodMediaStatisticUtil.EVENT_PLAY)) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", "ScenarioCapsuleViewBinder-->start scenario light");
                    }
                    scenarioLightBackgroundDrawable.restartLight();
                    break;
                }
                break;
            case 246481698:
                if (str.equals("show_final_frame")) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", "ScenarioCapsuleViewBinder-->show scenario light final frame");
                    }
                    scenarioLightBackgroundDrawable.showLightFinalFrame();
                    break;
                }
                break;
            case 399460135:
                if (str.equals("fade_in_first_frame")) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", "ScenarioCapsuleViewBinder-->fade in scenario light first frame");
                    }
                    scenarioLightBackgroundDrawable.fadeInLightFirstFrame();
                    break;
                }
                break;
            case 547478111:
                if (str.equals("fade_in_then_play")) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", "ScenarioCapsuleViewBinder-->fade in then start scenario light");
                    }
                    scenarioLightBackgroundDrawable.fadeInThenRestartLight();
                    break;
                }
                break;
            case 1420530160:
                if (str.equals("fade_out_then_hide")) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", "ScenarioCapsuleViewBinder-->fade out scenario light");
                    }
                    ScenarioCapsuleViewBinder$$ExternalSyntheticLambda19 scenarioCapsuleViewBinder$$ExternalSyntheticLambda19 = new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda19(14);
                    scenarioCapsuleViewBinder$$ExternalSyntheticLambda19.f$0 = privacyScenarioCapsuleViewModel;
                    VarHandle.storeStoreFence();
                    scenarioLightBackgroundDrawable.fadeOutThenHideLight(scenarioCapsuleViewBinder$$ExternalSyntheticLambda19);
                    break;
                }
                break;
            case 1422508252:
                if (str.equals("show_first_frame")) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", "ScenarioCapsuleViewBinder-->show scenario light first frame");
                    }
                    scenarioLightBackgroundDrawable.showLightFirstFrame();
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
