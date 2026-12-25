package com.oplus.pantanal.seedling.event;

import android.content.Context;
import android.os.Bundle;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.bean.SeedlingCardEvent;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.convertor.ConvertorFactory;
import com.oplus.pantanal.seedling.convertor.JsonToBundleConvertor;
import com.oplus.pantanal.seedling.convertor.WidgetCodeToSeedlingCardConvertor;
import com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle;
import com.oplus.pantanal.seedling.lifecycle.SeedlingLifecycleEnum;
import com.oplus.pantanal.seedling.util.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeedlingLifecycleProcessor extends BaseEventProcessor {
    public static final Companion Companion = new Companion();
    public static final String KEY_BUSINESS_DATA = "business_data";
    public static final String KEY_LIFE_CIRCLE = "life_circle";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static final JSONObject access$getUpdateDataParams(SeedlingLifecycleProcessor seedlingLifecycleProcessor, JSONObject jSONObject) {
        Object objM10817constructorimpl;
        String strOptString;
        seedlingLifecycleProcessor.getClass();
        try {
            if (jSONObject.has(KEY_BUSINESS_DATA) && (strOptString = jSONObject.optString(KEY_BUSINESS_DATA)) != null && strOptString.length() != 0) {
                return new JSONObject(jSONObject.optString(KEY_BUSINESS_DATA));
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("getUpdateDataParams : ", thM10818exceptionOrNullimpl.getMessage(), Logger.INSTANCE, Constants.TAG);
        }
        return new JSONObject();
    }

    public final List<Integer> getSizeChangeParams(JSONObject jSONObject) {
        Object objM10817constructorimpl;
        String strOptString;
        Logger.INSTANCE.i(Constants.TAG, "getSizeChangeParams. " + jSONObject);
        try {
            if (jSONObject.has(KEY_BUSINESS_DATA) && (strOptString = jSONObject.optString(KEY_BUSINESS_DATA)) != null && strOptString.length() != 0) {
                List listSplit$default = StringsKt__StringsKt.split$default(jSONObject.optString(KEY_BUSINESS_DATA), new String[]{WidgetCodeToSeedlingCardConvertor.CARD_SPLIT}, 0, 6);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                }
                return arrayList;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("getSizeChangeParams error: ", thM10818exceptionOrNullimpl.getMessage(), Logger.INSTANCE, Constants.TAG);
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{-1, -1});
    }

    @Override // com.oplus.pantanal.seedling.event.BaseEventProcessor, com.oplus.pantanal.seedling.event.ISeedlingEventProcessor
    public void handleEvent(final Context context, final SeedlingCardEvent seedlingCardEvent) {
        Object objM10817constructorimpl;
        Function2 function2 = new Function2() { // from class: com.oplus.pantanal.seedling.event.SeedlingLifecycleProcessor.handleEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final void invoke(SeedlingLifecycleEnum seedlingLifecycleEnum, ISeedlingCardLifecycle iSeedlingCardLifecycle) {
                switch (seedlingLifecycleEnum.ordinal()) {
                    case 0:
                        iSeedlingCardLifecycle.onCardCreate(context, seedlingCardEvent.getCard());
                        break;
                    case 1:
                        iSeedlingCardLifecycle.onShow(context, seedlingCardEvent.getCard());
                        break;
                    case 2:
                        iSeedlingCardLifecycle.onHide(context, seedlingCardEvent.getCard());
                        break;
                    case 3:
                        iSeedlingCardLifecycle.onDestroy(context, seedlingCardEvent.getCard());
                        break;
                    case 4:
                        iSeedlingCardLifecycle.onUpdateData(context, seedlingCardEvent.getCard(), (Bundle) ConvertorFactory.INSTANCE.get(JsonToBundleConvertor.class).to(SeedlingLifecycleProcessor.access$getUpdateDataParams(this, seedlingCardEvent.getParams())));
                        break;
                    case 5:
                        iSeedlingCardLifecycle.onSubscribed(context, seedlingCardEvent.getCard());
                        break;
                    case 6:
                        iSeedlingCardLifecycle.onUnSubscribed(context, seedlingCardEvent.getCard());
                        break;
                    case 7:
                        List<Integer> sizeChangeParams = this.getSizeChangeParams(seedlingCardEvent.getParams());
                        if (sizeChangeParams.size() != 2) {
                            Logger.INSTANCE.d(Constants.TAG, "The number of parameters of onSizeChanged is wrong");
                            break;
                        } else {
                            iSeedlingCardLifecycle.onSizeChanged(context, seedlingCardEvent.getCard(), sizeChangeParams.get(0).intValue(), sizeChangeParams.get(1).intValue());
                            break;
                        }
                    case 8:
                        iSeedlingCardLifecycle.onHostChange(context, seedlingCardEvent.getCard(), SeedlingLifecycleProcessor.access$getUpdateDataParams(this, seedlingCardEvent.getParams()));
                        break;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((SeedlingLifecycleEnum) obj, (ISeedlingCardLifecycle) obj2);
                return Unit.INSTANCE;
            }
        };
        try {
            Unit unit = null;
            if ((seedlingCardEvent.getAction() == 2 ? seedlingCardEvent : null) != null) {
                String strOptString = seedlingCardEvent.getParams().optString("life_circle");
                Logger.INSTANCE.i(Constants.TAG, seedlingCardEvent.getCard().getPrintKey$seedling_support_manualRelease(true) + " dispatchLifecycle=" + strOptString + ",host=" + seedlingCardEvent.getCard().getHost() + " instance=" + seedlingCardEvent.getCard().getServiceInstanceId());
                SeedlingLifecycleEnum.Companion companion = SeedlingLifecycleEnum.Companion;
                strOptString.getClass();
                SeedlingLifecycleEnum seedlingLifecycleEnumByName = companion.byName(strOptString);
                if (seedlingLifecycleEnumByName != null) {
                    Iterator<T> it = getMLifecycleList().iterator();
                    while (it.hasNext()) {
                        function2.invoke(seedlingLifecycleEnumByName, (ISeedlingCardLifecycle) it.next());
                    }
                    unit = Unit.INSTANCE;
                }
            }
            objM10817constructorimpl = Result.m10817constructorimpl(unit);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Logger.INSTANCE.e(Constants.TAG, CursorUtil$$ExternalSyntheticOutline0.m(" ", seedlingCardEvent.getCard().getPrintKey$seedling_support_manualRelease(true), " dispatchLifecycle error:", thM10818exceptionOrNullimpl.getMessage()));
        }
    }
}
