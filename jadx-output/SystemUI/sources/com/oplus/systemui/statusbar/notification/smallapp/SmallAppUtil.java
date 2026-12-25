package com.oplus.systemui.statusbar.notification.smallapp;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ThreadManager;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SmallAppUtil {
    public static AnonymousClass1 sRunnable;
    public static final Map SMALL_APP_MAP = new ConcurrentHashMap();
    public static final Handler HANDLER = ThreadManager.getInstance().getThreadHandler();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.smallapp.SmallAppUtil$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public volatile boolean mIsCancelled;
        public /* synthetic */ Context val$context;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.mIsCancelled) {
                return;
            }
            SmallAppUtil.SMALL_APP_MAP.clear();
            Cursor cursorQuery = null;
            try {
                try {
                    Context context = this.val$context;
                    Context currentUserContext = MultiUserContentHelper.getCurrentUserContext(context);
                    if (currentUserContext != null) {
                        context = currentUserContext;
                    }
                    cursorQuery = context.getContentResolver().query(Uri.parse("content://com.nearme.instant.setting/notification"), null, null, null, null);
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        while (!this.mIsCancelled) {
                            SmallApp smallAppCreateByCursor = SmallApp.createByCursor(cursorQuery);
                            SmallAppUtil.SMALL_APP_MAP.put(smallAppCreateByCursor.getPackageName(), smallAppCreateByCursor);
                            if (!cursorQuery.moveToNext()) {
                            }
                        }
                        SmallAppUtil.SMALL_APP_MAP.clear();
                        cursorQuery.close();
                        return;
                    }
                } catch (Exception e) {
                    LogUtil.e(LogUtil.TAG_COMMON, "SystemUi_SmallAppUtil", "initSmallAppInfo-e:" + e.getMessage(), e);
                    if (cursorQuery != null) {
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (LogUtil.getNormalDebug()) {
                    Log.i("SystemUi_SmallAppUtil", "initSmallAppInfo:" + SmallAppUtil.SMALL_APP_MAP);
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c A[PHI: r1 r10
  0x006c: PHI (r1v5 com.oplus.systemui.statusbar.notification.smallapp.SmallApp) = 
  (r1v12 com.oplus.systemui.statusbar.notification.smallapp.SmallApp)
  (r1v8 com.oplus.systemui.statusbar.notification.smallapp.SmallApp)
 binds: [B:37:0x008b, B:30:0x006a] A[DONT_GENERATE, DONT_INLINE]
  0x006c: PHI (r10v5 android.database.Cursor) = (r10v2 android.database.Cursor), (r10v9 android.database.Cursor) binds: [B:37:0x008b, B:30:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.oplus.systemui.statusbar.notification.smallapp.SmallApp getSmallAppForCache(android.content.Context r10, java.lang.String r11) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.util.Map r0 = com.oplus.systemui.statusbar.notification.smallapp.SmallAppUtil.SMALL_APP_MAP
            java.lang.Object r0 = r0.get(r11)
            com.oplus.systemui.statusbar.notification.smallapp.SmallApp r0 = (com.oplus.systemui.statusbar.notification.smallapp.SmallApp) r0
            if (r0 != 0) goto La6
            java.lang.String r0 = "Notification"
            java.lang.String r2 = "SystemUi_SmallAppUtil"
            if (r10 != 0) goto L24
            boolean r10 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r10 == 0) goto L23
            java.lang.String r10 = "getSmallApp for cache failed --> context = null"
            com.oplusos.systemui.common.util.LogUtil.d(r0, r2, r10)
        L23:
            return r1
        L24:
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r3 == 0) goto L2f
            java.lang.String r3 = "getSmallApp for cache before init --> "
            com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m(r3, r11, r0, r2)
        L2f:
            java.lang.String r3 = "getSmallApp-e:"
            java.lang.String r0 = "content://com.nearme.instant.setting/notification/"
            android.content.Context r4 = com.oplusos.systemui.common.multiuser.MultiUserContentHelper.getCurrentUserContext(r10)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L73
            if (r4 == 0) goto L3a
            r10 = r4
        L3a:
            android.content.ContentResolver r4 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L73
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L73
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L73
            r10.append(r11)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L73
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L73
            android.net.Uri r5 = android.net.Uri.parse(r10)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L73
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r10 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L73
            if (r10 == 0) goto L6a
            boolean r11 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L67
            if (r11 == 0) goto L6a
            com.oplus.systemui.statusbar.notification.smallapp.SmallApp r1 = com.oplus.systemui.statusbar.notification.smallapp.SmallApp.createByCursor(r10)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L67
            goto L6a
        L63:
            r0 = move-exception
            r11 = r0
            r1 = r10
            goto La0
        L67:
            r0 = move-exception
            r11 = r0
            goto L76
        L6a:
            if (r10 == 0) goto L8e
        L6c:
            r10.close()
            goto L8e
        L70:
            r0 = move-exception
            r11 = r0
            goto La0
        L73:
            r0 = move-exception
            r11 = r0
            r10 = r1
        L76:
            java.lang.String r0 = "Common"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L63
            java.lang.String r3 = r11.getMessage()     // Catch: java.lang.Throwable -> L63
            r4.append(r3)     // Catch: java.lang.Throwable -> L63
            java.lang.String r3 = r4.toString()     // Catch: java.lang.Throwable -> L63
            com.oplusos.systemui.common.util.LogUtil.e(r0, r2, r3, r11)     // Catch: java.lang.Throwable -> L63
            if (r10 == 0) goto L8e
            goto L6c
        L8e:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "getSmallApp:"
            r10.<init>(r11)
            r10.append(r1)
            java.lang.String r10 = r10.toString()
            android.util.Log.i(r2, r10)
            return r1
        La0:
            if (r1 == 0) goto La5
            r1.close()
        La5:
            throw r11
        La6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.smallapp.SmallAppUtil.getSmallAppForCache(android.content.Context, java.lang.String):com.oplus.systemui.statusbar.notification.smallapp.SmallApp");
    }

    public static void initSmallAppInfo(Context context) {
        Handler handler = HANDLER;
        if (handler == null) {
            return;
        }
        AnonymousClass1 anonymousClass1 = sRunnable;
        if (anonymousClass1 != null) {
            anonymousClass1.mIsCancelled = true;
            handler.removeCallbacks(sRunnable);
        }
        AnonymousClass1 anonymousClass12 = new AnonymousClass1();
        anonymousClass12.val$context = context;
        anonymousClass12.mIsCancelled = false;
        VarHandle.storeStoreFence();
        sRunnable = anonymousClass12;
        handler.post(anonymousClass12);
    }
}
