package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils;

import android.content.Context;
import android.util.Log;
import com.oplus.app.IOplusAccessControlObserver;
import com.oplus.app.OPlusAccessControlManager;
import com.oplus.app.OplusAccessControlInfo;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ProtectAppHelper {
    public static final Companion Companion = new Companion();
    private static final String PKG_USERID_SEPARATOR = ":";
    private static final String TAG = "ProtectAppHelper";
    private static volatile ProtectAppHelper sInstance;
    private IOplusAccessControlObserver mAccessControlObserver;
    private Context mContext;
    private final List<String> mHiddenList = new ArrayList();
    private final List<String> mHiddenClonedList = new ArrayList();
    private final List<ProtectListener> mProtectListeners = new ArrayList();
    private final Object mLock = new Object();
    public boolean isProtectEnable = OPlusAccessControlManager.getInstance().getAccessControlEnabled("type_hide", OPlusAccessControlManager.USER_CURRENT);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ProtectAppHelper getInstance(Context context) {
            if (ProtectAppHelper.sInstance == null) {
                synchronized (Reflection.getOrCreateKotlinClass(ProtectAppHelper.class)) {
                    if (ProtectAppHelper.sInstance == null && context != null) {
                        ProtectAppHelper.sInstance = new ProtectAppHelper(context.getApplicationContext());
                    }
                }
            }
            ProtectAppHelper protectAppHelper = ProtectAppHelper.sInstance;
            protectAppHelper.getClass();
            return protectAppHelper;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ProtectListener {
        void onProtectListUpdate();
    }

    public ProtectAppHelper(Context context) {
        this.mContext = context;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "ProtectAppHelper-->registerObserver");
        }
        if (this.mContext != null) {
            if (this.mAccessControlObserver == null) {
                this.mAccessControlObserver = new IOplusAccessControlObserver.Stub() { // from class: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper$registerObserver$2
                    public void onEncryptEnableChange(boolean z) {
                    }

                    public void onEncryptStateChange(OplusAccessControlInfo oplusAccessControlInfo) {
                    }

                    public void onHideEnableChange(boolean z) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ProtectAppHelper-->onHideEnableChange");
                        }
                        ProtectAppHelper protectAppHelper = this.this$0;
                        protectAppHelper.isProtectEnable = z;
                        protectAppHelper.mProtectListeners.forEach(ProtectAppHelper$updateProtectStatus$1.INSTANCE);
                    }

                    public void onHideStateChange(OplusAccessControlInfo oplusAccessControlInfo) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ProtectAppHelper-->onHideStateChange");
                        }
                        this.this$0.updateProtectList(true);
                    }
                };
            }
            OPlusAccessControlManager.getInstance().registerAccessControlObserver("type_hide", this.mAccessControlObserver);
        }
        updateProtectList(false);
    }

    public final void addListener(ProtectListener protectListener) {
        if (this.mProtectListeners.contains(protectListener)) {
            return;
        }
        this.mProtectListeners.add(protectListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isHidden(java.lang.String r7, boolean r8, int r9) {
        /*
            r6 = this;
            java.lang.String r0 = "ProtectAppHelper-->"
            java.lang.String r1 = "isHidden pkg:"
            java.lang.Object r2 = r6.mLock
            monitor-enter(r2)
            boolean r3 = r6.isProtectEnable     // Catch: java.lang.Throwable -> L28
            if (r3 == 0) goto L34
            if (r8 == 0) goto L2a
            java.util.List<java.lang.String> r3 = r6.mHiddenClonedList     // Catch: java.lang.Throwable -> L28
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L28
            r4.<init>()     // Catch: java.lang.Throwable -> L28
            r4.append(r7)     // Catch: java.lang.Throwable -> L28
            java.lang.String r5 = ":"
            r4.append(r5)     // Catch: java.lang.Throwable -> L28
            r4.append(r9)     // Catch: java.lang.Throwable -> L28
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L28
            boolean r3 = r3.contains(r4)     // Catch: java.lang.Throwable -> L28
            goto L30
        L28:
            r6 = move-exception
            goto L7c
        L2a:
            java.util.List<java.lang.String> r3 = r6.mHiddenList     // Catch: java.lang.Throwable -> L28
            boolean r3 = r3.contains(r7)     // Catch: java.lang.Throwable -> L28
        L30:
            if (r3 == 0) goto L34
            r3 = 1
            goto L35
        L34:
            r3 = 0
        L35:
            java.lang.String r4 = "Keyguard"
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Throwable -> L28
            if (r5 == 0) goto L7a
            boolean r4 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r4)     // Catch: java.lang.Throwable -> L28
            if (r4 == 0) goto L7a
            java.lang.String r4 = "SystemUi--Keyguard"
            boolean r6 = r6.isProtectEnable     // Catch: java.lang.Throwable -> L28
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L28
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L28
            r5.append(r7)     // Catch: java.lang.Throwable -> L28
            java.lang.String r7 = " userId:"
            r5.append(r7)     // Catch: java.lang.Throwable -> L28
            r5.append(r9)     // Catch: java.lang.Throwable -> L28
            java.lang.String r7 = " isCloned:"
            r5.append(r7)     // Catch: java.lang.Throwable -> L28
            r5.append(r8)     // Catch: java.lang.Throwable -> L28
            java.lang.String r7 = " isProtectEnable:"
            r5.append(r7)     // Catch: java.lang.Throwable -> L28
            r5.append(r6)     // Catch: java.lang.Throwable -> L28
            java.lang.String r6 = " result:"
            r5.append(r6)     // Catch: java.lang.Throwable -> L28
            r5.append(r3)     // Catch: java.lang.Throwable -> L28
            java.lang.String r6 = r5.toString()     // Catch: java.lang.Throwable -> L28
            java.lang.String r6 = r0.concat(r6)     // Catch: java.lang.Throwable -> L28
            android.util.Log.d(r4, r6)     // Catch: java.lang.Throwable -> L28
        L7a:
            monitor-exit(r2)
            return r3
        L7c:
            monitor-exit(r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper.isHidden(java.lang.String, boolean, int):boolean");
    }

    public final void removeListener(ProtectListener protectListener) {
        if (protectListener != null) {
            this.mProtectListeners.remove(protectListener);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateProtectList(boolean r11) {
        /*
            Method dump skipped, instructions count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper.updateProtectList(boolean):void");
    }
}
