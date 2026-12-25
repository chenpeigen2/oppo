package com.oplus.pantanal.seedling.util;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.channel.client.utils.LogUtil;
import com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingIntent;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.intelligent.IIntelligent;
import com.oplus.pantanal.seedling.intelligent.IntelligentData;
import com.oplus.pantanal.seedling.intelligent.IntelligentManager;
import com.oplus.pantanal.seedling.intent.IIntentManager;
import com.oplus.pantanal.seedling.intent.IIntentResultCallBack;
import com.oplus.pantanal.seedling.intent.IntentManager;
import com.oplus.pantanal.seedling.unlock.UserUnlockManager;
import com.oplus.pantanal.seedling.update.INegativeFeedbackCallback;
import com.oplus.pantanal.seedling.update.ISeedlingDataUpdate;
import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import com.oplus.pantanal.seedling.update.SeedlingUpdateManager;
import com.oplus.pantanal.seedling.util.BaseTool;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeedlingTool extends BaseTool implements ISeedlingDataUpdate, IIntelligent, IIntentManager {
    private static final int CODE_SUCCESS = 1;
    public static final int DECISION_RESULT_FAILED = 1;
    public static final int DECISION_RESULT_REPEATED_ACTION = 2;
    public static final int DECISION_RESULT_SUCCEED = 0;
    private static final int EVENT_CODE_BUILD_INTENT_DIRECTLY = 20104;
    public static final SeedlingTool INSTANCE = new SeedlingTool();
    public static final int INSTANCE_ID_MATCH_TYPE_STRONG = 2;
    public static final int INSTANCE_ID_MATCH_TYPE_WEAK = 1;
    private static final int MAX_RETRY_COUNT = 3;
    private static final long RETRY_DELAY_TIME = 400;
    private static boolean initSdkOnCreate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantanal.seedling.util.SeedlingTool$isServiceEnabled$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeedlingTool.this.isServiceEnabled(null, 0, this);
        }
    }

    private SeedlingTool() {
    }

    private final boolean getBooleanMetaValue(Context context, String str) {
        Object objM10817constructorimpl;
        boolean z = false;
        try {
            z = context.getPackageManager().getApplicationInfo("com.oplus.pantanal.ums", 128).metaData.getBoolean(str);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Logger.INSTANCE.e(Constants.TAG, "getBooleanMetaValue error:" + thM10818exceptionOrNullimpl);
        }
        Logger.INSTANCE.i(Constants.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("getBooleanMetaValue, key = ", str, ", value = ", z));
        return z;
    }

    public static final boolean isSupportFluidCloud(Context context) {
        BaseTool.Companion companion = BaseTool.Companion;
        if (!companion.isUserUnlocked$seedling_support_manualRelease(context, null)) {
            Logger.INSTANCE.e(Constants.TAG, "isSupportFluidCloud error, because isUserUnlocked is false");
            return false;
        }
        boolean zIsSupport$seedling_support_manualRelease = companion.isSupport$seedling_support_manualRelease(context, Constants.METHOD_FLUID_CLOUD_SUPPORT, Constants.KEY_FLUID_CLOUD_SUPPORT, 3000L);
        Logger.INSTANCE.i(Constants.TAG, "isSupportFluidCloud, isSupportFluidCloud = " + zIsSupport$seedling_support_manualRelease);
        return zIsSupport$seedling_support_manualRelease;
    }

    public static final boolean isSupportSeedlingCard(Context context) {
        BaseTool.Companion companion = BaseTool.Companion;
        if (!companion.isUserUnlocked$seedling_support_manualRelease(context, null)) {
            Logger.INSTANCE.e(Constants.TAG, "isSupportSeedlingCard error, because isUserUnlocked is false");
            return false;
        }
        SeedlingTool seedlingTool = INSTANCE;
        if (seedlingTool.getBooleanMetaValue(context, Constants.META_DATA_ABNORMAL_MODE_SUPPORT)) {
            boolean zIsSupport$seedling_support_manualRelease = companion.isSupport$seedling_support_manualRelease(context, Constants.METHOD_SEEDLING_SUPPORT, Constants.KEY_SEEDLING_CARD_SUPPORT, 3000L);
            Logger.INSTANCE.i(Constants.TAG, "isSupportSeedlingCard, support = " + zIsSupport$seedling_support_manualRelease);
            return zIsSupport$seedling_support_manualRelease;
        }
        boolean booleanMetaValue = seedlingTool.getBooleanMetaValue(context, Constants.META_DATA_IS_SEEDLING_CARD_SUPPORT);
        Logger.INSTANCE.i(Constants.TAG, "isSupportSeedlingCard, metaDataValue = " + booleanMetaValue);
        return booleanMetaValue;
    }

    public static final boolean isSupportSystemSendIntent(Context context) {
        BaseTool.Companion companion = BaseTool.Companion;
        if (!companion.isUserUnlocked$seedling_support_manualRelease(context, null)) {
            Logger.INSTANCE.e(Constants.TAG, "isSupportSystemSendIntent error, because isUserUnlocked is false");
            return false;
        }
        SeedlingTool seedlingTool = INSTANCE;
        if (seedlingTool.getBooleanMetaValue(context, Constants.META_DATA_ABNORMAL_MODE_SUPPORT)) {
            boolean zIsSupport$seedling_support_manualRelease = companion.isSupport$seedling_support_manualRelease(context, Constants.METHOD_SYSTEM_INTENT_SUPPORT, Constants.KEY_SEEDLING_INTENT_SUPPORT, 3000L);
            Logger.INSTANCE.i(Constants.TAG, "isSupportSystemSendIntent, support = " + zIsSupport$seedling_support_manualRelease);
            return zIsSupport$seedling_support_manualRelease;
        }
        boolean booleanMetaValue = seedlingTool.getBooleanMetaValue(context, Constants.META_DATA_IS_SEEDLING_INTENT_SUPPORT);
        Logger.INSTANCE.i(Constants.TAG, "isSupportSystemSendIntent, metaDataValue = " + booleanMetaValue);
        return booleanMetaValue;
    }

    public static final boolean isSupportSystemSendIntent$seedling_support_manualRelease(Context context, Bundle bundle) {
        BaseTool.Companion companion = BaseTool.Companion;
        if (!companion.isUserUnlocked$seedling_support_manualRelease(context, bundle)) {
            Logger.INSTANCE.e(Constants.TAG, "isSupportSystemSendIntent error, because isUserUnlocked is false");
            return false;
        }
        SeedlingTool seedlingTool = INSTANCE;
        if (seedlingTool.getBooleanMetaValue(context, Constants.META_DATA_ABNORMAL_MODE_SUPPORT)) {
            boolean zIsSupport$seedling_support_manualRelease = companion.isSupport$seedling_support_manualRelease(context, Constants.METHOD_SYSTEM_INTENT_SUPPORT, Constants.KEY_SEEDLING_INTENT_SUPPORT, 3000L);
            Logger.INSTANCE.i(Constants.TAG, "isSupportSystemSendIntent, support = " + zIsSupport$seedling_support_manualRelease);
            return zIsSupport$seedling_support_manualRelease;
        }
        boolean booleanMetaValue = seedlingTool.getBooleanMetaValue(context, Constants.META_DATA_IS_SEEDLING_INTENT_SUPPORT);
        Logger.INSTANCE.i(Constants.TAG, "isSupportSystemSendIntent, metaDataValue = " + booleanMetaValue);
        return booleanMetaValue;
    }

    private final boolean queryServiceEnabled(Context context, int i) {
        Unit unit;
        boolean z;
        Cursor cursorQuery = context.getContentResolver().query(Constants.INSTANCE.getSWITCH_QUERY_URI(), null, null, new String[]{Integer.toString(i)}, null);
        if (cursorQuery == null) {
            unit = null;
            z = false;
        } else if (cursorQuery.moveToFirst()) {
            int i2 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(Constants.KEY_CODE));
            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(Constants.KEY_MESSAGE));
            int i3 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("result"));
            Logger logger = Logger.INSTANCE;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("isServiceEnabled ", i, i2, ",code=", ",isServiceOn=");
            sbM.append(i3);
            logger.i(Constants.TAG, sbM.toString());
            z = true;
            if (1 != i2 || 1 != i3) {
                logger.i(Constants.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("isServiceEnabled false,", i, ",message=", string));
                z = false;
            }
            cursorQuery.close();
            unit = Unit.INSTANCE;
        } else {
            z = false;
            cursorQuery.close();
            unit = Unit.INSTANCE;
        }
        if (unit != null) {
            return z;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("cursor is null");
        return false;
    }

    public static final void setInitSdkOnCreate(boolean z) {
        initSdkOnCreate = z;
        Logger.INSTANCE.i(Constants.TAG, "setInitSdkOnCreate initOnCreate=" + z + "}");
    }

    public final boolean getInitSdkOnCreate$seedling_support_manualRelease() {
        return initSdkOnCreate;
    }

    public final HashMap<String, List<SeedlingCard>> getSeedlingCardMap() {
        return SeedlingUpdateManager.Companion.getINSTANCE().getSeedlingCardCache().getSeedlingCardMap$seedling_support_manualRelease();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c2, code lost:
    
        if (r0.element >= 3) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf A[Catch: all -> 0x0060, TRY_LEAVE, TryCatch #0 {all -> 0x0060, blocks: (B:28:0x0092, B:30:0x00bf, B:25:0x007a, B:19:0x0056, B:24:0x0064), top: B:42:0x0026, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.jvm.internal.Ref$BooleanRef] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008f -> B:28:0x0092). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isServiceEnabled(android.content.Context r11, int r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.util.SeedlingTool.isServiceEnabled(android.content.Context, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public void registerResultCallBack(Context context, String[] strArr) {
        Object objM10817constructorimpl;
        try {
            IntentManager.Companion.getINSTANCE().registerResultCallBack(context, strArr);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("registerResultCallBack has error = ", thM10818exceptionOrNullimpl.getMessage(), Logger.INSTANCE, Constants.TAG);
        }
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public int sendSeedling(Context context, SeedlingIntent seedlingIntent, IIntentResultCallBack iIntentResultCallBack) {
        try {
            return IntentManager.Companion.getINSTANCE().sendSeedling(context, seedlingIntent, iIntentResultCallBack);
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM == null) {
                return 0;
            }
            LogUtil.e(Constants.TAG, "sendSeedling error=" + thM.getMessage());
            return 0;
        }
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    @Deprecated
    public int sendSeedlings(Context context, List<SeedlingIntent> list) {
        try {
            return IntentManager.Companion.getINSTANCE().sendSeedlings(context, list);
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM == null) {
                return 0;
            }
            LogUtil.e(Constants.TAG, "sendSeedlings error=" + thM.getMessage());
            return 0;
        }
    }

    public final void setInitSdkOnCreate$seedling_support_manualRelease(boolean z) {
        initSdkOnCreate = z;
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public void unRegisterResultCallBack(Context context) {
        Object objM10817constructorimpl;
        try {
            IntentManager.Companion.getINSTANCE().unRegisterResultCallBack(context);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("unRegisterResultCallBack has error = ", thM10818exceptionOrNullimpl.getMessage(), Logger.INSTANCE, Constants.TAG);
        }
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateAllCardData(SeedlingCard seedlingCard, String str, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions, int i, INegativeFeedbackCallback iNegativeFeedbackCallback) {
        Object objM10817constructorimpl;
        try {
            SeedlingUpdateManager.Companion.getINSTANCE().updateAllCardData(seedlingCard, str, jSONObject, seedlingCardOptions, i, iNegativeFeedbackCallback);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("updateAllCardData instance error.msg=", thM10818exceptionOrNullimpl.getMessage(), Logger.INSTANCE, Constants.TAG);
        }
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateData(SeedlingCard seedlingCard, String str, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions, int i, INegativeFeedbackCallback iNegativeFeedbackCallback) {
        Object objM10817constructorimpl;
        try {
            Logger.INSTANCE.i(Constants.TAG, "updateData with instance id card=" + seedlingCard + ",businessData is null=" + (jSONObject == null) + ".cardOptions=" + seedlingCardOptions);
            SeedlingUpdateManager.Companion.getINSTANCE().updateData(seedlingCard, str, jSONObject, seedlingCardOptions, i, iNegativeFeedbackCallback);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("updateData with instance id error.msg=", thM10818exceptionOrNullimpl.getMessage(), Logger.INSTANCE, Constants.TAG);
        }
    }

    @Override // com.oplus.pantanal.seedling.intelligent.IIntelligent
    public void updateIntelligentData(Context context, IntelligentData intelligentData) {
        if (intelligentData.getEventCode() != 20104 && (intelligentData.getBusinessData() != null || intelligentData.getSeedlingCardOptions() != null)) {
            Logger.INSTANCE.e(Constants.TAG, "metis do not support deal with businessData or seedlingCardOptions when eventCode is not 20104");
        }
        IntelligentManager.Companion.getINSTANCE().updateIntelligentData(context, intelligentData);
    }

    public static final void isSupportFluidCloud(Context context, Function1 function1) {
        UserUnlockManager userUnlockManager = UserUnlockManager.INSTANCE;
        userUnlockManager.init(context, function1);
        if (!BaseTool.Companion.isUserUnlocked$seedling_support_manualRelease(context, null)) {
            Logger.INSTANCE.e(Constants.TAG, "isSupportFluidCloud error, because isUserUnlocked is false");
            function1.invoke(Boolean.FALSE);
        } else {
            userUnlockManager.release(context);
            function1.invoke(Boolean.valueOf(isSupportFluidCloud(context)));
        }
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateAllCardData(SeedlingCard seedlingCard, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        Object objM10817constructorimpl;
        try {
            SeedlingUpdateManager.Companion.getINSTANCE().updateAllCardData(seedlingCard, jSONObject, seedlingCardOptions);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("updateAllCardData error.msg=", thM10818exceptionOrNullimpl.getMessage(), Logger.INSTANCE, Constants.TAG);
        }
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataUpdate
    public void updateData(SeedlingCard seedlingCard, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) {
        Object objM10817constructorimpl;
        try {
            Logger.INSTANCE.i(Constants.TAG, "updateData card=" + seedlingCard + ",businessData is null=" + (jSONObject == null) + ".cardOptions=" + seedlingCardOptions);
            SeedlingUpdateManager.Companion.getINSTANCE().updateData(seedlingCard, jSONObject, seedlingCardOptions);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("updateData error.msg=", thM10818exceptionOrNullimpl.getMessage(), Logger.INSTANCE, Constants.TAG);
        }
    }
}
