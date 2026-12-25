package com.oplus.pantanal.seedling.utrace;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.bean.SeedlingIntent;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.intent.IIntentResultCallBack;
import com.oplus.pantanal.seedling.intent.IntentManager;
import com.oplus.pantanal.seedling.util.Logger;
import com.oplus.pantanal.seedling.util.SeedlingTool;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IntentManagerWrapper {
    public static final IntentManagerWrapper INSTANCE = new IntentManagerWrapper();

    public static int seedlingIntentToUMS(Context context, Bundle bundle) {
        if (SeedlingTool.isSupportSystemSendIntent$seedling_support_manualRelease(context, bundle)) {
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(Uri.parse(IntentManager.START_INTENTS));
            try {
                Logger logger = Logger.INSTANCE;
                logger.i(Constants.TAG, "seedlingIntent to UMS start: " + IntentManager.Companion.getINSTANCE().logMessage$seedling_support_manualRelease(bundle));
                Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient != null ? contentProviderClientAcquireUnstableContentProviderClient.call(IntentManager.START_INTENTS_METHOD, null, bundle) : null;
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
                int i = bundleCall != null ? bundleCall.getInt("result", 0) : 0;
                logger.e(Constants.TAG, "seedlingIntent to UMS end resultCode:" + i);
                return i;
            } catch (Throwable th) {
                Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
                if (thM != null) {
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        contentProviderClientAcquireUnstableContentProviderClient.close();
                    }
                    Logger.INSTANCE.e(Constants.TAG, FileProvider$$ExternalSyntheticOutline0.m("seedlingIntent to UMS error:", thM.getMessage()));
                }
            }
        }
        return 0;
    }

    public final int sendSeedling$seedling_support_manualRelease(Context context, SeedlingIntent seedlingIntent, IIntentResultCallBack iIntentResultCallBack) {
        Object objM10817constructorimpl;
        Logger.INSTANCE.i(Constants.TAG, "sendSeedling, instanceId：" + seedlingIntent.getTimestamp());
        IntentManager instance = IntentManager.Companion.getINSTANCE();
        Bundle intentBundleValues$seedling_support_manualRelease = instance.getIntentBundleValues$seedling_support_manualRelease(instance.intentToJsonString$seedling_support_manualRelease(seedlingIntent));
        int iSeedlingIntentToUMS = 0;
        try {
            instance.createCallBackAndRegisterListener(iIntentResultCallBack, context, seedlingIntent, instance, intentBundleValues$seedling_support_manualRelease);
            INSTANCE.getClass();
            iSeedlingIntentToUMS = seedlingIntentToUMS(context, intentBundleValues$seedling_support_manualRelease);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
            Logger.INSTANCE.e(Constants.TAG, "seedlingIntent to UMS error: $ {it.message}");
        }
        return iSeedlingIntentToUMS;
    }

    public final int sendSeedlings$seedling_support_manualRelease(Context context, List<SeedlingIntent> list) {
        Object objM10817constructorimpl;
        IntentManager instance = IntentManager.Companion.getINSTANCE();
        Bundle intentBundleValues$seedling_support_manualRelease = instance.getIntentBundleValues$seedling_support_manualRelease(instance.intentsToJsonString$seedling_support_manualRelease(list));
        int iSeedlingIntentToUMS = 0;
        try {
            INSTANCE.getClass();
            iSeedlingIntentToUMS = seedlingIntentToUMS(context, intentBundleValues$seedling_support_manualRelease);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("seedlingIntent to UMS error: ", thM10818exceptionOrNullimpl.getMessage(), Logger.INSTANCE, Constants.TAG);
        }
        return iSeedlingIntentToUMS;
    }
}
