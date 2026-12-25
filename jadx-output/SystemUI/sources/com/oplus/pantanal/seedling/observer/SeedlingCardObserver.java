package com.oplus.pantanal.seedling.observer;

import android.content.Context;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.update.SeedlingUpdateManager;
import com.oplus.pantanal.seedling.util.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeedlingCardObserver extends BaseSeedlingCardObserver {
    @Override // com.oplus.pantanal.seedling.observer.ISeedlingCardObserver
    public void onCardObserve(Context context, String str, List<SeedlingCard> list) {
        Logger logger = Logger.INSTANCE;
        int size = list.size();
        List<SeedlingCard> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(SeedlingCard.getCardUniqueKey$seedling_support_manualRelease$default((SeedlingCard) it.next(), false, 1, null));
        }
        logger.i(Constants.TAG, "SeedlingUpdateManager onCardObserve size:" + size + ",CardUniqueKeyList:" + arrayList);
        SeedlingUpdateManager.Companion.getINSTANCE().getSeedlingCardCache().updateCardObserveList$seedling_support_manualRelease(str, list);
        Iterator<T> it2 = getObserverList().iterator();
        while (it2.hasNext()) {
            ((ISeedlingCardObserver) it2.next()).onCardObserve(context, str, list);
        }
    }
}
