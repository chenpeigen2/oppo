package com.oplus.pantanal.seedling.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingIntent;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.convertor.WidgetCodeToSeedlingCardConvertor;
import com.oplus.pantanal.seedling.intelligent.IntelligentData;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ExtsKt {
    public static final void copyValue(JSONObject jSONObject, JSONObject jSONObject2, String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            if (jSONObject2.has(str)) {
                jSONObject.put(str, jSONObject2.opt(str));
                sb.append(str + " = " + jSONObject2.opt(str) + ";");
            }
        }
        Logger.INSTANCE.i(Constants.TAG, "copyValue:" + ((Object) sb));
    }

    public static final String format(String str, String str2, Object... objArr) {
        return Bundler$$ExternalSyntheticOutline0.m(str, ArraysKt___ArraysKt.joinToString$default(objArr, str2, null, null, 62));
    }

    public static final String formatSeedlingCard(Object... objArr) {
        return format(WidgetCodeToSeedlingCardConvertor.CARD_PREFIX, WidgetCodeToSeedlingCardConvertor.CARD_SPLIT, Arrays.copyOf(objArr, objArr.length));
    }

    public static final Map<String, String> genTraceTags(IntelligentData intelligentData, Context context) {
        HashMap map = new HashMap();
        map.put("pkgName", context.getPackageName());
        map.put("appVersionName", getAppVersionName(context));
        map.put("event", intelligentData.getEvent());
        map.put("eventCode", String.valueOf(intelligentData.getEventCode()));
        map.put("seedling_support_ver", "4.0.7");
        Logger.INSTANCE.d(Constants.TAG, "genTraceTags tags:" + map);
        return map;
    }

    public static /* synthetic */ Map genTraceTags$default(SeedlingCard seedlingCard, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            context = null;
        }
        return genTraceTags(seedlingCard, context);
    }

    public static final String getAppVersionName(Context context) {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(context.getPackageManager().getPackageInfo(context.getPackageName(), 1).versionName);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl == null) {
            return "";
        }
        Logger.INSTANCE.e(Constants.TAG, "getAppVersionName error:" + thM10818exceptionOrNullimpl);
        return "";
    }

    public static final String getInstanceId(String str) {
        Object objM10817constructorimpl;
        List listSplit$default;
        Object obj = "";
        try {
            listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{WidgetCodeToSeedlingCardConvertor.CARD_SPLIT}, 0, 6);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (listSplit$default.size() - 1 < 9) {
            return "";
        }
        obj = listSplit$default.get(9);
        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Logger.INSTANCE.e(Constants.TAG, "getInstanceId, error: " + thM10818exceptionOrNullimpl);
        }
        return (String) obj;
    }

    public static final int parseInt(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM != null) {
                SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("parseInt error:", thM.getMessage(), Logger.INSTANCE, Constants.TAG);
            }
            return i;
        }
    }

    public static final void registerExportedReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        context.registerReceiver(broadcastReceiver, intentFilter, 2);
    }

    public static final void registerNotExportedReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        context.registerReceiver(broadcastReceiver, intentFilter, 4);
    }

    public static final <T> void runOnThread(T t, ExecutorService executorService, Function1 function1) {
        Logger.INSTANCE.d(Constants.TAG, "runOnCardThread:" + t);
        ExtsKt$$ExternalSyntheticLambda0 extsKt$$ExternalSyntheticLambda0 = new ExtsKt$$ExternalSyntheticLambda0();
        extsKt$$ExternalSyntheticLambda0.f$0 = function1;
        extsKt$$ExternalSyntheticLambda0.f$1 = t;
        VarHandle.storeStoreFence();
        executorService.submit(extsKt$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runOnThread$lambda$2(final Function1 function1, final Object obj) {
        UtilsKt.runWithCatch(Constants.TAG, new Function0() { // from class: com.oplus.pantanal.seedling.util.ExtsKt$runOnThread$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                function1.invoke(obj);
                return Unit.INSTANCE;
            }
        });
    }

    public static final int parseInt(String str) {
        return parseInt(str, -1);
    }

    public static final Map<String, String> genTraceTags(SeedlingIntent seedlingIntent, Context context) {
        HashMap map = new HashMap();
        map.put("pkgName", context.getPackageName());
        map.put("appVersionName", getAppVersionName(context));
        map.put("intent", seedlingIntent.getAction());
        map.put("seedling_support_ver", "4.0.7");
        Logger.INSTANCE.d(Constants.TAG, "genTraceTags tags:" + map);
        return map;
    }

    public static final Map<String, String> genTraceTags(SeedlingCard seedlingCard, Context context) {
        HashMap map = new HashMap();
        if (context != null) {
            map.put("pkgName", context.getPackageName());
        }
        map.put("serviceId", seedlingCard.getServiceId());
        map.put("seedling_support_ver", "4.0.7");
        Logger.INSTANCE.d(Constants.TAG, "genTraceTags tags:" + map);
        return map;
    }
}
