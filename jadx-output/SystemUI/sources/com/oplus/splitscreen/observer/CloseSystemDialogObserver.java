package com.oplus.splitscreen.observer;

import android.app.AppGlobals;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CloseSystemDialogObserver extends BroadcastReceiver {
    public Context mContext;
    public ArrayList mListeners;
    public Object mSyncRoot;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class LazyHolder {
        public static final CloseSystemDialogObserver INSTANCE;

        static {
            CloseSystemDialogObserver closeSystemDialogObserver = new CloseSystemDialogObserver();
            closeSystemDialogObserver.mListeners = new ArrayList();
            closeSystemDialogObserver.mSyncRoot = new Object();
            closeSystemDialogObserver.mContext = AppGlobals.getInitialApplication();
            VarHandle.storeStoreFence();
            INSTANCE = closeSystemDialogObserver;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnCloseSystemDialogListener {
        void onCloseSystemDialog();
    }

    public static CloseSystemDialogObserver getInstance() {
        return LazyHolder.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003c A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:6:0x0006, B:8:0x000e, B:9:0x0018, B:11:0x0020, B:19:0x0034, B:21:0x003c, B:24:0x0045, B:17:0x002a), top: B:28:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addListener(com.oplus.splitscreen.observer.CloseSystemDialogObserver.OnCloseSystemDialogListener r10) {
        /*
            r9 = this;
            if (r10 != 0) goto L3
            goto L46
        L3:
            java.lang.Object r1 = r9.mSyncRoot
            monitor-enter(r1)
            java.util.ArrayList r0 = r9.mListeners     // Catch: java.lang.Throwable -> L42
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L42
            if (r0 != 0) goto L33
            android.content.IntentFilter r5 = new android.content.IntentFilter     // Catch: java.lang.Throwable -> L42
            r5.<init>()     // Catch: java.lang.Throwable -> L42
            java.lang.String r0 = "android.intent.action.CLOSE_SYSTEM_DIALOGS"
            r5.addAction(r0)     // Catch: java.lang.Throwable -> L42
            android.content.Context r2 = r9.mContext     // Catch: java.lang.Exception -> L27 java.lang.Throwable -> L42
            android.os.UserHandle r4 = android.os.UserHandle.ALL     // Catch: java.lang.Exception -> L27 java.lang.Throwable -> L42
            r7 = 0
            r8 = 4
            r6 = 0
            r3 = r9
            r2.registerReceiverAsUser(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L24 java.lang.Throwable -> L42
            goto L34
        L24:
            r0 = move-exception
        L25:
            r9 = r0
            goto L2a
        L27:
            r0 = move-exception
            r3 = r9
            goto L25
        L2a:
            java.lang.String r0 = "CloseSystemDialog"
            java.lang.String r2 = "registerReceiver error: "
            android.util.Log.e(r0, r2, r9)     // Catch: java.lang.Throwable -> L42
            goto L34
        L33:
            r3 = r9
        L34:
            java.util.ArrayList r9 = r3.mListeners     // Catch: java.lang.Throwable -> L42
            boolean r9 = r9.contains(r10)     // Catch: java.lang.Throwable -> L42
            if (r9 != 0) goto L45
            java.util.ArrayList r9 = r3.mListeners     // Catch: java.lang.Throwable -> L42
            r9.add(r10)     // Catch: java.lang.Throwable -> L42
            goto L45
        L42:
            r0 = move-exception
            r9 = r0
            goto L47
        L45:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L42
        L46:
            return
        L47:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L42
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.splitscreen.observer.CloseSystemDialogObserver.addListener(com.oplus.splitscreen.observer.CloseSystemDialogObserver$OnCloseSystemDialogListener):void");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null && "android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
            synchronized (this.mSyncRoot) {
                try {
                    ArrayList arrayList = this.mListeners;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((OnCloseSystemDialogListener) obj).onCloseSystemDialog();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void removeListener(OnCloseSystemDialogListener onCloseSystemDialogListener) {
        if (onCloseSystemDialogListener == null) {
            return;
        }
        synchronized (this.mSyncRoot) {
            if (this.mListeners.remove(onCloseSystemDialogListener) && this.mListeners.size() == 0) {
                try {
                    this.mContext.unregisterReceiver(this);
                } catch (Exception unused) {
                }
            }
        }
    }
}
