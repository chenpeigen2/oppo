package com.oplus.epona.ipc.local;

import com.oplus.epona.internal.BinderCache;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DefaultTransferController implements RemoteTransferController {
    public BinderCache mBinderCache;

    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.IBinder fetch(java.lang.String r9) throws android.os.RemoteException {
        /*
            r8 = this;
            com.oplus.epona.internal.BinderCache r8 = r8.mBinderCache
            java.util.Map r0 = r8.mCache
            java.lang.Object r0 = r0.get(r9)
            android.os.IBinder r0 = (android.os.IBinder) r0
            if (r0 != 0) goto Lb6
            android.content.Context r1 = com.oplus.epona.Epona.getContext()
            java.lang.String r2 = "com.oplus.appplatform"
            java.lang.String r3 = r1.getPackageName()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L2a
            com.oplus.epona.ipc.remote.Dispatcher r0 = com.oplus.epona.ipc.remote.Dispatcher.getInstance()
            java.util.Map r0 = r0.mTransferBinders
            java.lang.Object r0 = r0.get(r9)
            android.os.IBinder r0 = (android.os.IBinder) r0
            goto La5
        L2a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "content://com.oplus.appplatform.dispatcher/find_transfer/"
            r2.<init>(r3)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            android.net.Uri r2 = android.net.Uri.parse(r2)
            java.lang.String r3 = "Epona->ProviderUtils"
            r4 = 0
            r5 = 0
            android.content.ContentResolver r6 = r1.getContentResolver()     // Catch: java.lang.Exception -> L58
            android.database.Cursor r2 = r6.query(r2, r5, r5, r5)     // Catch: java.lang.Exception -> L58
            if (r2 != 0) goto L5c
            java.lang.String r6 = "Get cursor null."
            java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L5a
            com.oplus.utils.Logger.e(r3, r6, r7)     // Catch: java.lang.Throwable -> L5a
            if (r2 == 0) goto L56
            r2.close()     // Catch: java.lang.Exception -> L58
        L56:
            r6 = r5
            goto L80
        L58:
            r2 = move-exception
            goto L71
        L5a:
            r6 = move-exception
            goto L66
        L5c:
            java.lang.String[] r6 = com.oplus.epona.ipc.cursor.ProviderCursor.DEFAULT_COLUMNS     // Catch: java.lang.Throwable -> L5a
            android.os.Bundle r6 = r2.getExtras()     // Catch: java.lang.Throwable -> L5a
            r2.close()     // Catch: java.lang.Exception -> L58
            goto L80
        L66:
            if (r2 == 0) goto L70
            r2.close()     // Catch: java.lang.Throwable -> L6c
            goto L70
        L6c:
            r2 = move-exception
            r6.addSuppressed(r2)     // Catch: java.lang.Exception -> L58
        L70:
            throw r6     // Catch: java.lang.Exception -> L58
        L71:
            java.lang.String r6 = "Get cursor Exception : "
            java.lang.String r6 = com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0.m(r6, r2)
            java.lang.Object[] r7 = new java.lang.Object[r4]
            com.oplus.utils.Logger.e(r3, r6, r7)
            r2.printStackTrace()
            goto L56
        L80:
            if (r6 != 0) goto L9d
            java.lang.String r2 = "com.oplus.epona.Dispatcher.TRANSFER_KEY"
            android.os.Bundle r2 = com.heytap.accessory.bean.FlowControlConfig$$ExternalSyntheticOutline0.m(r2, r9)
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.lang.Exception -> L95
            java.lang.String r6 = "com.oplus.appplatform.dispatcher"
            java.lang.String r7 = "com.oplus.epona.Dispatcher.FIND_TRANSFER"
            android.os.Bundle r5 = r1.call(r6, r7, r5, r2)     // Catch: java.lang.Exception -> L95
            goto L9c
        L95:
            java.lang.String r1 = "failed to call provider: com.oplus.appplatform.dispatcher"
            java.lang.Object[] r2 = new java.lang.Object[r4]
            com.oplus.utils.Logger.e(r3, r1, r2)
        L9c:
            r6 = r5
        L9d:
            if (r6 == 0) goto La5
            java.lang.String r0 = "com.oplus.epona.Dispatcher.TRANSFER_VALUE"
            android.os.IBinder r0 = r6.getBinder(r0)
        La5:
            if (r0 == 0) goto Lab
            r8.put(r9, r0)
            goto Lb6
        Lab:
            java.lang.String r8 = "Get remote binder null. ComponentName : %s"
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r1 = "Epona->DefaultTransferController"
            com.oplus.utils.Logger.e(r1, r8, r9)
        Lb6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.epona.ipc.local.DefaultTransferController.fetch(java.lang.String):android.os.IBinder");
    }
}
