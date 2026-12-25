package com.oplus.systemui.qs.scenario.domain.interactor;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation;
import com.oplus.systemui.privacy.dialog.QSPrivacyDialogElement;
import com.oplus.systemui.qs.scenario.data.repository.OplusQSPrivacyRepository;
import com.oplus.systemui.qs.scenario.domain.adapter.PrivacyDialogHomePageAdapter;
import com.oplus.systemui.qs.scenario.domain.model.PrivacyViewDialogNavigation;
import java.util.List;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PrivacyViewInteractor {
    private final PrivacyDialogHomePageAdapter.Factory homePageAdapterFactory;
    private final PrivacyViewDialogNavigation.Factory navigationFactory;
    private final StateFlow privacyElementList;
    private final OplusQSPrivacyRepository privacyRepository;

    public PrivacyViewInteractor(OplusQSPrivacyRepository oplusQSPrivacyRepository, PrivacyViewDialogNavigation.Factory factory, PrivacyDialogHomePageAdapter.Factory factory2) {
        this.privacyRepository = oplusQSPrivacyRepository;
        this.navigationFactory = factory;
        this.homePageAdapterFactory = factory2;
        this.privacyElementList = oplusQSPrivacyRepository.getPrivacyElementList();
    }

    public final View createSepQSDialogView(Context context, ScenarioAssistantNavigation scenarioAssistantNavigation) {
        List<QSPrivacyDialogElement> list = (List) this.privacyRepository.getPrivacyElementList().getValue();
        if (list.isEmpty()) {
            return null;
        }
        return this.homePageAdapterFactory.create(this.navigationFactory.create(scenarioAssistantNavigation), list).createPageView(context);
    }

    public final StateFlow getPrivacyElementList() {
        return this.privacyElementList;
    }
}
