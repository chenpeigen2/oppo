package com.oplus.pantanal.seedling.cache;

import android.content.Context;
import android.os.Bundle;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle;
import com.oplus.pantanal.seedling.update.SeedlingUpdateManager;
import com.oplus.pantanal.seedling.util.Logger;
import com.oplus.pantanal.seedling.util.UtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableList;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeedlingCardCache implements ISeedlingCardCache, ISeedlingCardLifecycle {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SEEDLING_SUPPORT_SDK(4000007)_SeedlingCardCache";
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<SeedlingCard>> mSeedlingCardMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<SeedlingCard>> mCardObserveMap = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final HashMap<String, List<SeedlingCard>> getSeedlingCardMap$seedling_support_manualRelease() {
        HashMap<String, List<SeedlingCard>> mapDeepCopySeedlingCard = UtilsKt.deepCopySeedlingCard(this.mSeedlingCardMap);
        Iterator<Map.Entry<String, CopyOnWriteArrayList<SeedlingCard>>> it = this.mCardObserveMap.entrySet().iterator();
        while (it.hasNext()) {
            for (SeedlingCard seedlingCard : it.next().getValue()) {
                List<SeedlingCard> arrayList = mapDeepCopySeedlingCard.get(seedlingCard.getServiceId());
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    mapDeepCopySeedlingCard.put(seedlingCard.getServiceId(), arrayList);
                }
                if (!arrayList.contains(seedlingCard)) {
                    arrayList.add(seedlingCard);
                }
            }
        }
        Logger.INSTANCE.i(TAG, "SeedlingCardMap size=" + this.mSeedlingCardMap.size() + "," + this.mSeedlingCardMap + "  CardObserveMap size= " + this.mCardObserveMap.size() + "," + this.mCardObserveMap + "  resultMap size= " + mapDeepCopySeedlingCard.size() + "," + mapDeepCopySeedlingCard);
        return mapDeepCopySeedlingCard;
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onCardCreate(Context context, SeedlingCard seedlingCard) {
        Logger logger = Logger.INSTANCE;
        logger.i(TAG, seedlingCard.getPrintKey$seedling_support_manualRelease(true) + " onCardCreate instanceId=" + seedlingCard.getServiceInstanceId());
        String serviceId = seedlingCard.getServiceId();
        CopyOnWriteArrayList<SeedlingCard> copyOnWriteArrayList = this.mSeedlingCardMap.get(serviceId);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        }
        int size = copyOnWriteArrayList.size();
        if (!copyOnWriteArrayList.contains(seedlingCard)) {
            copyOnWriteArrayList.add(seedlingCard);
        }
        this.mSeedlingCardMap.put(serviceId, copyOnWriteArrayList);
        logger.i(TAG, "saveSeedlingCard,seedlingCard:" + seedlingCard + ",originSize=" + size + ", resultSize=" + copyOnWriteArrayList.size() + "," + copyOnWriteArrayList);
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onDestroy(Context context, SeedlingCard seedlingCard) {
        Logger.INSTANCE.i(TAG, seedlingCard.getPrintKey$seedling_support_manualRelease(true) + " onDestroy instanceId=" + seedlingCard.getServiceInstanceId());
        removeSeedlingCard(seedlingCard);
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onHide(Context context, SeedlingCard seedlingCard) {
        Logger.INSTANCE.i(TAG, seedlingCard.getPrintKey$seedling_support_manualRelease(true) + " onHide instanceId=" + seedlingCard.getServiceInstanceId());
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onHostChange(Context context, SeedlingCard seedlingCard, JSONObject jSONObject) {
        Logger.INSTANCE.i(TAG, seedlingCard.getPrintKey$seedling_support_manualRelease(true) + " onHostChange instanceId=" + seedlingCard.getServiceInstanceId());
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onShow(Context context, SeedlingCard seedlingCard) {
        Logger.INSTANCE.i(TAG, seedlingCard.getPrintKey$seedling_support_manualRelease(true) + " onShow instanceId=" + seedlingCard.getServiceInstanceId());
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onSizeChanged(Context context, SeedlingCard seedlingCard, int i, int i2) {
        Logger.INSTANCE.i(TAG, seedlingCard.getPrintKey$seedling_support_manualRelease(true) + " onSizeChange instanceId=" + seedlingCard.getServiceInstanceId());
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onSubscribed(Context context, SeedlingCard seedlingCard) {
        Logger.INSTANCE.i(TAG, seedlingCard.getPrintKey$seedling_support_manualRelease(true) + " onSubscribed instanceId=" + seedlingCard.getServiceInstanceId());
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onUnSubscribed(Context context, SeedlingCard seedlingCard) {
        Logger.INSTANCE.i(TAG, seedlingCard.getPrintKey$seedling_support_manualRelease(true) + " onUnSubscribed instanceId=" + seedlingCard.getServiceInstanceId());
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public void onUpdateData(Context context, SeedlingCard seedlingCard, Bundle bundle) {
        Logger.INSTANCE.i(TAG, seedlingCard.getPrintKey$seedling_support_manualRelease(true) + " onUpdateData instanceId=" + seedlingCard.getServiceInstanceId());
    }

    @Override // com.oplus.pantanal.seedling.cache.ISeedlingCardCache
    public List<SeedlingCard> querySeedlingCardList(String str, String str2, boolean z, int i) {
        List<SeedlingCard> listQuerySeedlingCardListByServiceId = querySeedlingCardListByServiceId(str);
        Logger.INSTANCE.i(TAG, "querySeedlingCardListInternal, size: " + listQuerySeedlingCardListByServiceId.size() + ", caCheSameServiceIdList: " + listQuerySeedlingCardListByServiceId);
        if (z) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listQuerySeedlingCardListByServiceId) {
                SeedlingCard seedlingCard = (SeedlingCard) obj;
                if (i == 2 ? Intrinsics.areEqual(seedlingCard.getServiceInstanceId(), str2) : Intrinsics.areEqual(seedlingCard.getServiceInstanceId(), str2) || seedlingCard.getServiceInstanceId().length() == 0) {
                    arrayList.add(obj);
                }
            }
            if ((arrayList instanceof KMappedMarker) && !(arrayList instanceof KMutableList)) {
                TypeIntrinsics.throwCce(arrayList, "kotlin.collections.MutableList");
                throw null;
            }
            listQuerySeedlingCardListByServiceId = arrayList;
        }
        Logger logger = Logger.INSTANCE;
        int size = listQuerySeedlingCardListByServiceId.size();
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("querySeedlingCardListInternal serviceId=", str, ",serviceInstanceId=", str2, ",size=");
        sbM.append(size);
        sbM.append(",");
        sbM.append(listQuerySeedlingCardListByServiceId);
        logger.i(TAG, sbM.toString());
        return listQuerySeedlingCardListByServiceId;
    }

    public final List<SeedlingCard> querySeedlingCardListByServiceId(String str) {
        List<SeedlingCard> arrayList;
        CopyOnWriteArrayList<SeedlingCard> copyOnWriteArrayList = this.mSeedlingCardMap.get(str);
        if (copyOnWriteArrayList == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) copyOnWriteArrayList)) == null) {
            arrayList = new ArrayList<>();
        }
        Iterator<Map.Entry<String, CopyOnWriteArrayList<SeedlingCard>>> it = this.mCardObserveMap.entrySet().iterator();
        while (it.hasNext()) {
            for (SeedlingCard seedlingCard : it.next().getValue()) {
                if (Intrinsics.areEqual(seedlingCard.getServiceId(), str) && !arrayList.contains(seedlingCard)) {
                    arrayList.add(seedlingCard);
                }
            }
        }
        return arrayList;
    }

    public final void removeCardByWidgetCode(String str) {
        Object objM10817constructorimpl;
        try {
            Iterator<T> it = this.mSeedlingCardMap.values().iterator();
            Unit unit = null;
            SeedlingCard seedlingCard = null;
            while (it.hasNext()) {
                CopyOnWriteArrayList<SeedlingCard> copyOnWriteArrayList = (CopyOnWriteArrayList) it.next();
                copyOnWriteArrayList.getClass();
                for (SeedlingCard seedlingCard2 : copyOnWriteArrayList) {
                    if (Intrinsics.areEqual(seedlingCard2.getWidgetCode(), str)) {
                        seedlingCard = seedlingCard2;
                    }
                }
            }
            Logger.INSTANCE.i(TAG, "removeCardByWidgetCode widgetCode=" + str + " seedlingCard=" + seedlingCard);
            if (seedlingCard != null) {
                removeSeedlingCard(seedlingCard);
                unit = Unit.INSTANCE;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(unit);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Logger.INSTANCE.e(TAG, CursorUtil$$ExternalSyntheticOutline0.m("removeCardByWidgetCode widgetCode=", str, " error=", thM10818exceptionOrNullimpl.getMessage()));
        }
    }

    public final void removeSeedlingCard(SeedlingCard seedlingCard) {
        String serviceId = seedlingCard.getServiceId();
        CopyOnWriteArrayList<SeedlingCard> copyOnWriteArrayList = this.mSeedlingCardMap.get(serviceId);
        Logger logger = Logger.INSTANCE;
        logger.i(TAG, "unObserveSeedlingCard size=" + (copyOnWriteArrayList != null ? Integer.valueOf(copyOnWriteArrayList.size()) : null) + ",seedlingCard:" + seedlingCard);
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(seedlingCard);
        }
        if (copyOnWriteArrayList != null) {
            this.mSeedlingCardMap.put(serviceId, copyOnWriteArrayList);
            logger.i(TAG, "unObserveSeedlingCard cardList size=" + copyOnWriteArrayList.size() + "," + copyOnWriteArrayList);
        }
        CopyOnWriteArrayList<SeedlingCard> copyOnWriteArrayList2 = this.mCardObserveMap.get(seedlingCard.getClientName$seedling_support_manualRelease());
        if (copyOnWriteArrayList2 != null) {
            copyOnWriteArrayList2.remove(seedlingCard);
        }
        List<SeedlingCard> listQuerySeedlingCardListByServiceId = querySeedlingCardListByServiceId(serviceId);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQuerySeedlingCardListByServiceId) {
            if (((SeedlingCard) obj).getServiceInstanceId().length() == 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            SeedlingUpdateManager.Companion.getINSTANCE().removeDisableEntryIfNoInstance();
        }
    }

    public final void updateCardObserveList$seedling_support_manualRelease(String str, List<SeedlingCard> list) {
        CopyOnWriteArrayList<SeedlingCard> copyOnWriteArrayList = this.mCardObserveMap.get(str);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        }
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(list);
        this.mCardObserveMap.put(str, copyOnWriteArrayList);
    }
}
