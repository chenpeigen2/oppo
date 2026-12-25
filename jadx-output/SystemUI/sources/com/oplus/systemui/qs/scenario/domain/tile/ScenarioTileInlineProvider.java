package com.oplus.systemui.qs.scenario.domain.tile;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileInlineActionInfo;
import com.oplus.sysuiinlineview.host.SysUiInlineViewHost;
import com.oplus.sysuiinlineview.host.controller.SysUiInlineHostViewController;
import com.oplus.sysuiinlineview.host.view.SysUiInlineHostView;
import com.oplusos.systemui.common.inline.OplusQsInlineHostView;
import com.oplusos.systemui.common.inline.SystemUIInlineViewHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileInlineProvider implements ScenarioTileActionProvider, ScenarioTileActionProvider.ScenarioTileDetailProvider {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ScenarioTileInlineProvider";
    private final ScenarioTileInlineActionInfo inlineInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ScenarioTileInlineProviderFactory {
        ScenarioTileInlineProvider create(ScenarioTileInlineActionInfo scenarioTileInlineActionInfo);
    }

    public ScenarioTileInlineProvider(ScenarioTileInlineActionInfo scenarioTileInlineActionInfo) {
        this.inlineInfo = scenarioTileInlineActionInfo;
    }

    public static final View access$createInlinePageView(ScenarioTileInlineProvider scenarioTileInlineProvider, Context context) {
        Object objM10817constructorimpl;
        SysUiInlineHostViewController controller;
        Bundle baseExtras;
        String category = scenarioTileInlineProvider.inlineInfo.getCategory();
        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(scenarioTileInlineProvider.inlineInfo.getComponent());
        componentNameUnflattenFromString.getClass();
        int qSDetailHeightResID = SystemUIInlineViewHelper.getQSDetailHeightResID(SystemUIInlineViewHelper.getTileServiceMetadata(context, componentNameUnflattenFromString));
        SystemUIInlineViewHelper.setViewFactory$default(category);
        ScenarioTileInlineProvider$createInlinePageView$1 scenarioTileInlineProvider$createInlinePageView$1 = new ScenarioTileInlineProvider$createInlinePageView$1();
        scenarioTileInlineProvider$createInlinePageView$1.$detailComponent = componentNameUnflattenFromString;
        VarHandle.storeStoreFence();
        SystemUIInlineViewHelper.setComponentProvider(category, scenarioTileInlineProvider$createInlinePageView$1);
        SysUiInlineViewHost inlineViewHost = SystemUIInlineViewHelper.getInlineViewHost(context, category, UserHandle.CURRENT);
        SysUiInlineHostView sysUiInlineHostViewBuildHostView = inlineViewHost != null ? inlineViewHost.buildHostView(context, null, false) : null;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(Integer.valueOf(context.getPackageManager().getResourcesForApplication(componentNameUnflattenFromString.getPackageName()).getDimensionPixelSize(qSDetailHeightResID)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
            objM10817constructorimpl = Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.detail_height));
        }
        int iIntValue = ((Number) objM10817constructorimpl).intValue();
        OplusQsInlineHostView oplusQsInlineHostView = sysUiInlineHostViewBuildHostView instanceof OplusQsInlineHostView ? (OplusQsInlineHostView) sysUiInlineHostViewBuildHostView : null;
        if (oplusQsInlineHostView != null) {
            oplusQsInlineHostView.setExpectedHeight(iIntValue);
        }
        if (sysUiInlineHostViewBuildHostView != null && (controller = sysUiInlineHostViewBuildHostView.getController()) != null && (baseExtras = controller.getBaseExtras()) != null) {
            SystemUIInlineViewHelper.setQSDetailDarkTheme(baseExtras, QsColorUtil.isNeedDarkThemeColor(context, false));
            SystemUIInlineViewHelper.setQSDetailThirdTheme(baseExtras, BaseQSResPool.globalThemeApplied());
        }
        if (sysUiInlineHostViewBuildHostView != null) {
            sysUiInlineHostViewBuildHostView.setLayoutParams(new ViewGroup.LayoutParams(-1, iIntValue));
        }
        return sysUiInlineHostViewBuildHostView != null ? sysUiInlineHostViewBuildHostView : new View(context);
    }

    @Override // com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider.ScenarioTileDetailProvider
    public void navigationToDetail(ScenarioAssistantNavigation scenarioAssistantNavigation) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "ScenarioTileInlineProvider-->".concat("navigationToDetail: inlineInfo = " + this.inlineInfo));
        }
        ScenarioTileInlineProvider$navigationToDetail$detailPage$1 scenarioTileInlineProvider$navigationToDetail$detailPage$1 = new ScenarioTileInlineProvider$navigationToDetail$detailPage$1();
        scenarioTileInlineProvider$navigationToDetail$detailPage$1.this$0 = this;
        scenarioTileInlineProvider$navigationToDetail$detailPage$1.id = this.inlineInfo.getCategory();
        VarHandle.storeStoreFence();
        scenarioAssistantNavigation.navigateTo(scenarioTileInlineProvider$navigationToDetail$detailPage$1);
    }
}
