package com.oplus.pantanal.seedling.util;

import android.content.ContentProviderClient;
import android.content.Context;
import android.os.Bundle;
import android.os.UserManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.channel.client.ClientChannel;
import com.oplus.channel.client.IClientUserContext;
import com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.constants.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class BaseTool {
    private static final long CACHE_DURATION = 600000;
    private static final long CACHE_TIME_DURING = 3000;
    private static final int ENABLE = 1;
    private static final String KEY_IS_USER_UNLOCKED = "isUserUnlocked";
    private static final int QUERY_TYPE = 1004;
    private boolean isInitializing;
    private volatile IClientUserContext userContext;
    public static final Companion Companion = new Companion();
    private static ConcurrentHashMap<String, Pair<Long, Boolean>> servicesSupportCacheMap = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, Long> keyCacheTimeMap = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean isSupport$seedling_support_manualRelease(android.content.Context r8, java.lang.String r9, java.lang.String r10, long r11) {
            /*
                r7 = this;
                java.util.concurrent.ConcurrentHashMap r7 = com.oplus.pantanal.seedling.util.BaseTool.access$getKeyCacheTimeMap$cp()
                java.lang.Object r7 = r7.get(r10)
                java.lang.Long r7 = (java.lang.Long) r7
                long r0 = java.lang.System.currentTimeMillis()
                java.lang.String r2 = "isSupport, "
                java.lang.String r3 = "SEEDLING_SUPPORT_SDK(4000007)"
                if (r7 == 0) goto L3d
                long r4 = r7.longValue()
                long r4 = r0 - r4
                long r4 = java.lang.Math.abs(r4)
                int r11 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
                if (r11 >= 0) goto L3d
                com.oplus.pantanal.seedling.util.Logger r8 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
                java.lang.StringBuilder r10 = new java.lang.StringBuilder
                r10.<init>(r2)
                r10.append(r9)
                java.lang.String r9 = " = true,lastCacheTime="
                r10.append(r9)
                r10.append(r7)
                java.lang.String r7 = r10.toString()
                r8.i(r3, r7)
                r7 = 1
                return r7
            L3d:
                r7 = 0
                r11 = 0
                android.content.ContentResolver r8 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L68
                com.oplus.pantanal.seedling.constants.Constants r12 = com.oplus.pantanal.seedling.constants.Constants.INSTANCE     // Catch: java.lang.Throwable -> L68
                android.net.Uri r12 = r12.getINTENT_PROVIDER_URI()     // Catch: java.lang.Throwable -> L68
                android.content.ContentProviderClient r8 = r8.acquireUnstableContentProviderClient(r12)     // Catch: java.lang.Throwable -> L68
                if (r8 == 0) goto L56
                android.os.Bundle r11 = r8.call(r9, r11, r11)     // Catch: java.lang.Throwable -> L54
                goto L56
            L54:
                r11 = move-exception
                goto L6c
            L56:
                if (r8 == 0) goto L5b
                r8.close()     // Catch: java.lang.Throwable -> L54
            L5b:
                if (r11 == 0) goto L61
                boolean r7 = r11.getBoolean(r10)     // Catch: java.lang.Throwable -> L54
            L61:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L54
                java.lang.Object r11 = kotlin.Result.m10817constructorimpl(r11)     // Catch: java.lang.Throwable -> L54
                goto L74
            L68:
                r8 = move-exception
                r6 = r11
                r11 = r8
                r8 = r6
            L6c:
                java.lang.Object r11 = kotlin.ResultKt.createFailure(r11)
                java.lang.Object r11 = kotlin.Result.m10817constructorimpl(r11)
            L74:
                java.lang.Throwable r11 = kotlin.Result.m10818exceptionOrNullimpl(r11)
                if (r11 == 0) goto L95
                if (r8 == 0) goto L7f
                r8.close()
            L7f:
                com.oplus.pantanal.seedling.util.Logger r8 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
                java.lang.StringBuilder r11 = new java.lang.StringBuilder
                r11.<init>(r2)
                r11.append(r9)
                java.lang.String r12 = ", exception"
                r11.append(r12)
                java.lang.String r11 = r11.toString()
                r8.e(r3, r11)
            L95:
                if (r7 == 0) goto La2
                java.lang.Long r8 = java.lang.Long.valueOf(r0)
                java.util.concurrent.ConcurrentHashMap r11 = com.oplus.pantanal.seedling.util.BaseTool.access$getKeyCacheTimeMap$cp()
                r11.put(r10, r8)
            La2:
                com.oplus.pantanal.seedling.util.Logger r8 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
                java.lang.String r10 = " = "
                java.lang.String r9 = com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r2, r9, r10, r7)
                r8.i(r3, r9)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.util.BaseTool.Companion.isSupport$seedling_support_manualRelease(android.content.Context, java.lang.String, java.lang.String, long):boolean");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:43:0x013a  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x017e  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x018c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.Map<java.lang.String, java.lang.Boolean> isSupportByServices$seedling_support_manualRelease(android.content.Context r18, java.lang.String r19, java.lang.String r20, java.util.List<java.lang.String> r21) {
            /*
                Method dump skipped, instructions count: 437
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.util.BaseTool.Companion.isSupportByServices$seedling_support_manualRelease(android.content.Context, java.lang.String, java.lang.String, java.util.List):java.util.Map");
        }

        public final boolean isUserUnlocked$seedling_support_manualRelease(Context context, Bundle bundle) {
            try {
                Long l = (Long) BaseTool.keyCacheTimeMap.get(BaseTool.KEY_IS_USER_UNLOCKED);
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean zIsUserUnlocked = true;
                if (l != null && Math.abs(jCurrentTimeMillis - l.longValue()) < BaseTool.CACHE_TIME_DURING) {
                    Logger.INSTANCE.i(Constants.TAG, "isUserUnlocked true, lastCacheTime=" + l);
                    return true;
                }
                Object systemService = context.getSystemService("user");
                UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
                if (userManager != null) {
                    zIsUserUnlocked = userManager.isUserUnlocked();
                } else {
                    Logger.INSTANCE.i(Constants.TAG, "isUserUnlocked = null, default = true");
                }
                if (zIsUserUnlocked) {
                    BaseTool.keyCacheTimeMap.put(BaseTool.KEY_IS_USER_UNLOCKED, Long.valueOf(jCurrentTimeMillis));
                }
                Logger.INSTANCE.i(Constants.TAG, "isUserUnlocked = " + zIsUserUnlocked);
                return zIsUserUnlocked;
            } catch (Throwable th) {
                Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
                if (thM == null) {
                    return false;
                }
                Logger.INSTANCE.e(Constants.TAG, FileProvider$$ExternalSyntheticOutline0.m("isUserUnlocked error.msg=", thM.getMessage()));
                return false;
            }
        }
    }

    public final String genServiceInstanceId() {
        return System.nanoTime() + "_" + Thread.currentThread().getId();
    }

    public final IClientUserContext getUserContext$seedling_support_manualRelease() {
        return this.userContext;
    }

    public final Object isServicesEnabled(Context context, List<String> list, Continuation continuation) {
        Object objM10817constructorimpl;
        Bundle bundleCall;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(Constants.INSTANCE.getUMS_QUERY_ADVICE_URI());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Bundle bundle = new Bundle();
            bundle.putInt(Constants.KEY_QUERYTYPE, 1004);
            bundle.putSerializable(Constants.KEY_SERVICE_IDS, new ArrayList(list));
            bundleCall = contentProviderClientAcquireUnstableContentProviderClient != null ? contentProviderClientAcquireUnstableContentProviderClient.call(Constants.KEY_QUERY_FLUID_CLOUD_METHOD, null, bundle) : null;
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (bundleCall != null && bundleCall.containsKey(Constants.KEY_FLUID_CLOUD_RESULT)) {
            String string = bundleCall.getString(Constants.KEY_FLUID_CLOUD_RESULT);
            Logger.INSTANCE.i(Constants.TAG, "isServicesEnabled fluidCloudResult = " + string);
            JSONArray jSONArray = new JSONArray(string);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string2 = jSONObject.getString("serviceId");
                int i2 = jSONObject.getInt(Constants.KEY_SERVICE_SWITCH);
                string2.getClass();
                boolean z = true;
                if (i2 != 1) {
                    z = false;
                }
                linkedHashMap.put(string2, Boxing.boxBoolean(z));
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("isServicesEnabled occur error:", thM10818exceptionOrNullimpl.getMessage(), Logger.INSTANCE, Constants.TAG);
            }
            return linkedHashMap;
        }
        Logger.INSTANCE.e(Constants.TAG, "isServicesEnabled error, resultBundle:" + bundleCall);
        return linkedHashMap;
    }

    public final boolean isSupportMultiInstance(Context context) {
        Companion companion = Companion;
        if (!companion.isUserUnlocked$seedling_support_manualRelease(context, null)) {
            Logger.INSTANCE.e(Constants.TAG, "isSupportMultiInstance error, because isUserUnlocked is false");
            return false;
        }
        boolean zIsSupport$seedling_support_manualRelease = companion.isSupport$seedling_support_manualRelease(context, Constants.KEY_IS_SUPPORT_MULTI_INSTANCE, Constants.KEY_IS_SUPPORT_MULTI_INSTANCE, CACHE_TIME_DURING);
        Logger.INSTANCE.i(Constants.TAG, "isSupportMultiInstance, isSupportMultiInstance = " + zIsSupport$seedling_support_manualRelease);
        return zIsSupport$seedling_support_manualRelease;
    }

    public final void setUserContext(IClientUserContext iClientUserContext) {
        this.userContext = iClientUserContext;
        ClientChannel.INSTANCE.setUserContext(iClientUserContext);
    }

    public final void setUserContext$seedling_support_manualRelease(IClientUserContext iClientUserContext) {
        this.userContext = iClientUserContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean startInit(android.content.Context r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = "content://"
            java.lang.String r1 = "startInit start authority="
            boolean r2 = r8.isInitializing
            r3 = 0
            java.lang.String r4 = "SEEDLING_SUPPORT_SDK(4000007)"
            if (r2 == 0) goto L14
            com.oplus.pantanal.seedling.util.Logger r8 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            java.lang.String r9 = "SeedlingSupportSDK is initializing,please wait!"
            r8.e(r4, r9)
            return r3
        L14:
            boolean r2 = com.oplus.pantanal.seedling.clientstate.CardClientInitUtils.isInitSuccess()
            if (r2 != 0) goto L23
            com.oplus.pantanal.seedling.util.Logger r8 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            java.lang.String r9 = "startInit current client not support"
            r8.e(r4, r9)
            return r3
        L23:
            r2 = 1
            r8.isInitializing = r2
            r5 = 0
            com.oplus.pantanal.seedling.util.Logger r6 = com.oplus.pantanal.seedling.util.Logger.INSTANCE     // Catch: java.lang.Throwable -> L6a
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6a
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L6a
            r7.append(r10)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> L6a
            r6.i(r4, r1)     // Catch: java.lang.Throwable -> L6a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6a
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L6a
            r1.append(r10)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L6a
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L6a
            android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L6a
            android.content.ContentProviderClient r9 = r9.acquireUnstableContentProviderClient(r10)     // Catch: java.lang.Throwable -> L6a
            if (r9 == 0) goto L5a
            r9.update(r0, r5, r5, r5)     // Catch: java.lang.Throwable -> L56
            goto L5a
        L56:
            r10 = move-exception
            r5 = r9
        L58:
            r2 = r3
            goto L6c
        L5a:
            if (r9 == 0) goto L65
            r9.close()     // Catch: java.lang.Throwable -> L62
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L62
            goto L65
        L62:
            r10 = move-exception
            r5 = r9
            goto L6c
        L65:
            java.lang.Object r10 = kotlin.Result.m10817constructorimpl(r5)     // Catch: java.lang.Throwable -> L62
            goto L75
        L6a:
            r10 = move-exception
            goto L58
        L6c:
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m10817constructorimpl(r9)
            r9 = r5
        L75:
            java.lang.Throwable r10 = kotlin.Result.m10818exceptionOrNullimpl(r10)
            if (r10 == 0) goto L98
            if (r9 == 0) goto L80
            r9.close()
        L80:
            com.oplus.pantanal.seedling.util.Logger r9 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            java.lang.String r10 = r10.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "startInit: error = "
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r9.i(r4, r10)
        L98:
            r8.isInitializing = r3
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.util.BaseTool.startInit(android.content.Context, java.lang.String):boolean");
    }

    public final Map<String, Boolean> isSupportMultiInstance(Context context, List<String> list) {
        Map<String, Boolean> mapIsSupportByServices$seedling_support_manualRelease = Companion.isSupportByServices$seedling_support_manualRelease(context, Constants.KEY_IS_SERVICE_SUPPORT_MULTI_INSTANCE, Constants.KEY_IS_SERVICE_SUPPORT_MULTI_INSTANCE, list);
        Logger.INSTANCE.i(Constants.TAG, "isSupportMultiInstance valueSupport=" + mapIsSupportByServices$seedling_support_manualRelease);
        return mapIsSupportByServices$seedling_support_manualRelease;
    }
}
