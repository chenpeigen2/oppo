package com.oplus.systemui.aod.bitmoji.download.task;

import com.oplus.systemui.aod.bitmoji.download.item.Pack;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PackDownloadTask extends BaseDownloadTask {
    public Pack mPack;

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0065, code lost:
    
        if (java.lang.Thread.currentThread().isInterrupted() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
    
        r0 = java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        if (r1 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
    
        r0.setNeedsUpdate(false);
        r0.mIsNew = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0071, code lost:
    
        r0.writeToFile(r9.mContext);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
    
        android.util.Log.e(r9.mTag, "pack write to file fail" + r2, r0);
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object call() {
        /*
            r9 = this;
            com.oplus.systemui.aod.bitmoji.download.item.Pack r0 = r9.mPack
            r1 = 1
            java.lang.String r2 = r0.getPackId()     // Catch: java.lang.Throwable -> L31
            java.util.HashMap r3 = r0.mStickerMap     // Catch: java.lang.Throwable -> L31
            java.util.Collection r3 = r3.values()     // Catch: java.lang.Throwable -> L31
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L31
        L11:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L31
            r5 = 0
            if (r4 == 0) goto L5d
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L31
            com.oplus.systemui.aod.bitmoji.download.item.Sticker r4 = (com.oplus.systemui.aod.bitmoji.download.item.Sticker) r4     // Catch: java.lang.Throwable -> L31
            java.lang.Thread r6 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L31
            boolean r6 = r6.isInterrupted()     // Catch: java.lang.Throwable -> L31
            if (r6 == 0) goto L34
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L31
        L2a:
            r9.onTaskDone()
            r9.onDownloadDone(r1)
            return r0
        L31:
            r0 = move-exception
            goto La7
        L34:
            com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper r6 = r9.getBitmojiHelper()     // Catch: java.lang.Throwable -> L31
            android.net.Uri r7 = r4.getUri()     // Catch: java.lang.Throwable -> L31
            r6.getClass()     // Catch: java.lang.Throwable -> L31
            java.lang.String r7 = r7.getLastPathSegment()     // Catch: java.lang.Throwable -> L31
            java.io.File r6 = r6.getRootFolder()     // Catch: java.lang.Throwable -> L31
            java.io.File r8 = new java.io.File     // Catch: java.lang.Throwable -> L31
            r8.<init>(r6, r2)     // Catch: java.lang.Throwable -> L31
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L31
            r6.<init>(r8, r7)     // Catch: java.lang.Throwable -> L31
            android.net.Uri r4 = r4.getUri()     // Catch: java.lang.Throwable -> L31
            boolean r4 = r9.saveImageToFile(r4, r6)     // Catch: java.lang.Throwable -> L31
            if (r4 != 0) goto L11
            r1 = r5
            goto L11
        L5d:
            java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L31
            boolean r3 = r3.isInterrupted()     // Catch: java.lang.Throwable -> L31
            if (r3 == 0) goto L6a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L31
            goto L2a
        L6a:
            if (r1 == 0) goto L8f
            r0.setNeedsUpdate(r5)     // Catch: java.lang.Throwable -> L31
            r0.mIsNew = r5     // Catch: java.lang.Throwable -> L31
            android.content.Context r3 = r9.mContext     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L77
            r0.writeToFile(r3)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L77
            goto L8f
        L77:
            r0 = move-exception
            java.lang.String r3 = r9.mTag     // Catch: java.lang.Throwable -> L31
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L31
            r4.<init>()     // Catch: java.lang.Throwable -> L31
            java.lang.String r5 = "pack write to file fail"
            r4.append(r5)     // Catch: java.lang.Throwable -> L31
            r4.append(r2)     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L31
            android.util.Log.e(r3, r4, r0)     // Catch: java.lang.Throwable -> L31
        L8f:
            com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper r0 = com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper.getInstance()     // Catch: java.lang.Throwable -> L31
            com.oplus.systemui.aod.bitmoji.OplusBitmojiManager r0 = r0.getBitmojiManager()     // Catch: java.lang.Throwable -> L31
            java.util.HashMap r3 = com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager.DOWNLOAD_PACK_INFO     // Catch: java.lang.Throwable -> L31
            java.lang.Object r3 = r3.get(r2)     // Catch: java.lang.Throwable -> L31
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L31
            r0.onImagePackUpdate(r3, r2)     // Catch: java.lang.Throwable -> L31
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L31
            goto L2a
        La7:
            r9.onTaskDone()
            r9.onDownloadDone(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.bitmoji.download.task.PackDownloadTask.call():java.lang.Object");
    }

    @Override // com.oplus.systemui.aod.bitmoji.download.task.BaseDownloadTask
    public final String key() {
        return this.mPack.getPackId();
    }
}
