package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.shared.data.model.ConnectivitySlot;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        State dataEnabled;
        switch (this.$r8$classId) {
            case 0:
                MobileMappings.Config config = (MobileMappings.Config) obj2;
                return Boolean.valueOf(config != null ? config.alwaysShowDataRatIcon : false);
            case 1:
                BuildScope buildScope = (BuildScope) obj;
                return buildScope.holdState(BuildScopeKt.asyncEvent(buildScope, TaggingKt.nameTag("MobileIconsInteractorKairos.delayForcingCellularValidation"), new MobileIconsInteractorKairosImpl$forcingCellularValidation$1$1$1(2, null)), Boolean.TRUE, TaggingKt.nameTag("MobileIconsInteractorKairos.forcingCellularValidationInnerState"));
            case 2:
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj2;
                return (mobileConnectionRepositoryKairos == null || (dataEnabled = mobileConnectionRepositoryKairos.getDataEnabled()) == null) ? StateKt.stateOf(Boolean.FALSE) : dataEnabled;
            case 3:
                Collection collectionValues = ((Map) obj2).values();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MobileIconInteractorKairos) it.next()).getSignalLevelIcon());
                }
                return CombineKt.combine(arrayList, new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(5));
            case 4:
                return Boolean.valueOf(((Set) obj2).contains(ConnectivitySlot.MOBILE));
            case 5:
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : (List) obj2) {
                    if (obj3 instanceof SignalIconModel.CellularTypeIconModel.Cellular) {
                        arrayList2.add(obj3);
                    }
                }
                return Boolean.valueOf(arrayList2.size() == 2 && ((SignalIconModel.CellularTypeIconModel.Cellular) arrayList2.get(0)).getNumberOfLevels() == ((SignalIconModel.CellularTypeIconModel.Cellular) arrayList2.get(1)).getNumberOfLevels());
            case 6:
                return SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence((List) obj2), new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda18(2)));
            case 7:
                MobileMappings.Config config2 = (MobileMappings.Config) obj2;
                return Boolean.valueOf(config2 != null ? config2.alwaysShowCdmaRssi : false);
            default:
                return Boolean.valueOf(((List) obj2).size() == 1);
        }
    }
}
