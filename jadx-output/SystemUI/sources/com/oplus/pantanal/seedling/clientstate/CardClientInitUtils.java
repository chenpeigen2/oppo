package com.oplus.pantanal.seedling.clientstate;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.SeedlingCardWidgetProvider;
import com.oplus.pantanal.seedling.util.Logger;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CardClientInitUtils {
    private static final String QUERY_UMS_SETTING_KEY = "ums_allowed_apps";
    private static final String SETTING_JSON_KEY = "apps";
    private static final String TAG = "CardClientInitUtils";
    private static Context appContextRef;
    private static ContentObserver initSwitchObserver;
    public static final CardClientInitUtils INSTANCE = new CardClientInitUtils();
    private static AtomicBoolean isCanShowCard = new AtomicBoolean(false);
    private static final AtomicBoolean isQuerying = new AtomicBoolean(false);
    private static final AtomicReference<ICardClientInitStateCallBack> initCallBackRef = new AtomicReference<>(null);

    public static final void access$registerInitContentObserver(Context context) {
        Object objM10817constructorimpl;
        Unit unit;
        ContentResolver contentResolver;
        try {
            Uri uriFor = Settings.Secure.getUriFor(QUERY_UMS_SETTING_KEY);
            Logger.INSTANCE.i(TAG, "registerInitContentObserver register uri:" + uriFor);
            if (uriFor != null) {
                ContentObserver contentObserver = initSwitchObserver;
                if (contentObserver != null) {
                    try {
                        Context context2 = appContextRef;
                        if (context2 == null || (contentResolver = context2.getContentResolver()) == null) {
                            unit = null;
                        } else {
                            contentResolver.unregisterContentObserver(contentObserver);
                            unit = Unit.INSTANCE;
                        }
                        Result.m10817constructorimpl(unit);
                    } catch (Throwable th) {
                        Result.m10817constructorimpl(ResultKt.createFailure(th));
                    }
                }
                if (initSwitchObserver == null) {
                    initSwitchObserver = new CardClientInitUtils$registerInitContentObserver$1$2(null);
                }
                ContentObserver contentObserver2 = initSwitchObserver;
                if (contentObserver2 != null) {
                    context.getContentResolver().registerContentObserver(uriFor, false, contentObserver2);
                    Logger.INSTANCE.i(TAG, "registerInitContentObserver register success");
                }
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("registerInitContentObserver fail msg:", thM10818exceptionOrNullimpl.getMessage(), Logger.INSTANCE, TAG);
        }
    }

    public static final void checkDeviceOsType(Context context) {
        OSTypeUtils.initOSType(context);
        if (OSTypeUtils.isLightLowVersion()) {
            return;
        }
        isCanShowCard.set(true);
        Logger.INSTANCE.i(TAG, "checkDeviceOsType isCanShowCard:true");
    }

    public static final void init(Context context, ICardClientInitStateCallBack iCardClientInitStateCallBack) {
        if (isCanShowCard.get() || !OSTypeUtils.isLightLowVersion()) {
            Logger.INSTANCE.i(TAG, "init success return");
            if (iCardClientInitStateCallBack != null) {
                ((SeedlingCardWidgetProvider.AnonymousClass1) iCardClientInitStateCallBack).onInitClient();
                return;
            }
            return;
        }
        Logger.INSTANCE.i(TAG, "init start");
        initCallBackRef.set(iCardClientInitStateCallBack);
        final Context applicationContext = context.getApplicationContext();
        appContextRef = applicationContext;
        Function0 function0 = new Function0() { // from class: com.oplus.pantanal.seedling.clientstate.CardClientInitUtils.init.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CardClientInitUtils.tryQueryCurClientState();
                CardClientInitUtils.access$registerInitContentObserver(applicationContext);
                return Unit.INSTANCE;
            }
        };
        CardClientInitUtils$$ExternalSyntheticLambda0 cardClientInitUtils$$ExternalSyntheticLambda0 = new CardClientInitUtils$$ExternalSyntheticLambda0();
        cardClientInitUtils$$ExternalSyntheticLambda0.f$0 = function0;
        VarHandle.storeStoreFence();
        new Thread(cardClientInitUtils$$ExternalSyntheticLambda0, TAG).start();
    }

    public static final boolean isInitSuccess() {
        if (!isCanShowCard.get()) {
            C19961 c19961 = new Function0() { // from class: com.oplus.pantanal.seedling.clientstate.CardClientInitUtils.isInitSuccess.1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    CardClientInitUtils.tryQueryCurClientState();
                    return Unit.INSTANCE;
                }
            };
            CardClientInitUtils$$ExternalSyntheticLambda0 cardClientInitUtils$$ExternalSyntheticLambda0 = new CardClientInitUtils$$ExternalSyntheticLambda0();
            cardClientInitUtils$$ExternalSyntheticLambda0.f$0 = c19961;
            VarHandle.storeStoreFence();
            new Thread(cardClientInitUtils$$ExternalSyntheticLambda0, TAG).start();
        }
        return isCanShowCard.get();
    }

    public static final void queryCurClientState() {
        Object objM10817constructorimpl;
        Context context;
        try {
            context = appContextRef;
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (context == null) {
            return;
        }
        String string = Settings.Secure.getString(context.getContentResolver(), QUERY_UMS_SETTING_KEY);
        Logger logger = Logger.INSTANCE;
        logger.i(TAG, "queryCurClientState result data:" + string);
        if (string == null || string.length() == 0) {
            logger.i(TAG, "queryCurClientState data is null or empty");
        } else {
            String strOptString = new JSONObject(string).optString(SETTING_JSON_KEY);
            if (strOptString == null || strOptString.length() == 0) {
                logger.i(TAG, "queryCurClientState appsInfo is empty");
            } else {
                JSONObject jSONObject = new JSONObject(strOptString);
                String packageName = context.getPackageName();
                boolean zOptBoolean = jSONObject.optBoolean(packageName, false);
                AtomicReference<ICardClientInitStateCallBack> atomicReference = initCallBackRef;
                logger.i(TAG, "queryCurClientState pkgName:" + packageName + " isCanInit:" + zOptBoolean + ",initCallBack is empty = " + (atomicReference.get() == null));
                if (zOptBoolean) {
                    isCanShowCard.set(true);
                    ICardClientInitStateCallBack iCardClientInitStateCallBack = atomicReference.get();
                    if (iCardClientInitStateCallBack != null) {
                        ((SeedlingCardWidgetProvider.AnonymousClass1) iCardClientInitStateCallBack).onInitClient();
                    }
                }
            }
        }
        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("queryCurClientState fail msg:", thM10818exceptionOrNullimpl.getMessage(), Logger.INSTANCE, TAG);
        }
    }

    public static final void tryQueryCurClientState() {
        AtomicBoolean atomicBoolean = isQuerying;
        if (!atomicBoolean.compareAndSet(false, true)) {
            Logger.INSTANCE.i(TAG, "tryQueryCurClientState skip, already querying");
            return;
        }
        try {
            queryCurClientState();
            atomicBoolean.set(false);
        } catch (Throwable th) {
            isQuerying.set(false);
            throw th;
        }
    }
}
