package com.oplus.systemui.statusbar.notification.helper;

import android.content.ContentResolver;
import android.content.Context;
import com.oplus.systemui.statusbar.notification.util.SoundUtil;
import com.oplus.systemui.statusbar.observer.GlobalDeleteSoundObserver;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class DeleteSoundHelper {
    public SoundUtil mColorSoundUtil;
    public Context mContext;
    public int mDeleteSoundId;
    public boolean mDeleteSoundSwitch;
    public final AnonymousClass1 mGlobalDeleteSoundObserver = new GlobalDeleteSoundObserver() { // from class: com.oplus.systemui.statusbar.notification.helper.DeleteSoundHelper.1
        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            DeleteSoundHelper deleteSoundHelper = DeleteSoundHelper.this;
            ExecutorService executorService = deleteSoundHelper.mSoundEexecutor;
            DeleteSoundHelper$$ExternalSyntheticLambda2 deleteSoundHelper$$ExternalSyntheticLambda2 = new DeleteSoundHelper$$ExternalSyntheticLambda2(1);
            deleteSoundHelper$$ExternalSyntheticLambda2.f$0 = deleteSoundHelper;
            VarHandle.storeStoreFence();
            executorService.execute(deleteSoundHelper$$ExternalSyntheticLambda2);
        }
    };
    public boolean mPrepared;
    public ContentResolver mResolver;
    public final ExecutorService mSoundEexecutor;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.statusbar.notification.helper.DeleteSoundHelper$1] */
    public DeleteSoundHelper(Context context) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
        this.mSoundEexecutor = executorServiceNewFixedThreadPool;
        DeleteSoundHelper$$ExternalSyntheticLambda0 deleteSoundHelper$$ExternalSyntheticLambda0 = new DeleteSoundHelper$$ExternalSyntheticLambda0();
        deleteSoundHelper$$ExternalSyntheticLambda0.f$0 = this;
        deleteSoundHelper$$ExternalSyntheticLambda0.f$1 = context;
        VarHandle.storeStoreFence();
        executorServiceNewFixedThreadPool.execute(deleteSoundHelper$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void play() {
        /*
            r13 = this;
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            java.lang.String r1 = "DeleteSoundManager"
            java.lang.String r2 = "Common"
            if (r0 == 0) goto L2b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "play: mDeleteSoundSwitch "
            r0.<init>(r3)
            boolean r3 = r13.mDeleteSoundSwitch
            r0.append(r3)
            java.lang.String r3 = " mDeleteSoundId: "
            r0.append(r3)
            int r3 = r13.mDeleteSoundId
            r0.append(r3)
            java.lang.String r3 = " mPrepared："
            r0.append(r3)
            boolean r3 = r13.mPrepared
            com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0.m(r2, r1, r0, r3)
        L2b:
            int r0 = r13.mDeleteSoundId
            r3 = 0
            if (r0 != 0) goto L85
            android.content.Context r0 = r13.mContext
            java.lang.String r4 = "global_delete.ogg"
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            r6 = 0
            if (r5 == 0) goto L3c
            goto L78
        L3c:
            android.content.ContentResolver r7 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            android.net.Uri r8 = android.provider.MediaStore.Audio.Media.INTERNAL_CONTENT_URI     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            java.lang.String r0 = "_data"
            java.lang.String[] r9 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            java.lang.String r10 = "_display_name like ?"
            java.lang.String[] r11 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            r12 = 0
            android.database.Cursor r4 = r7.query(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            if (r4 == 0) goto L67
            boolean r0 = r4.moveToFirst()     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L75
            if (r0 == 0) goto L67
            java.lang.String r6 = r4.getString(r3)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L75
        L5f:
            r4.close()
            goto L78
        L63:
            r0 = move-exception
            r13 = r0
            r6 = r4
            goto L6f
        L67:
            if (r4 == 0) goto L78
            goto L5f
        L6a:
            r0 = move-exception
            r13 = r0
            goto L6f
        L6d:
            r4 = r6
            goto L75
        L6f:
            if (r6 == 0) goto L74
            r6.close()
        L74:
            throw r13
        L75:
            if (r4 == 0) goto L78
            goto L5f
        L78:
            if (r6 == 0) goto L85
            com.oplus.systemui.statusbar.notification.util.SoundUtil r0 = r13.mColorSoundUtil
            r4 = 1
            android.media.SoundPool r0 = r0.mSoundPool
            int r0 = r0.load(r6, r4)
            r13.mDeleteSoundId = r0
        L85:
            boolean r0 = r13.mDeleteSoundSwitch
            if (r0 == 0) goto Lc1
            int r5 = r13.mDeleteSoundId
            if (r5 == 0) goto Lc1
            boolean r0 = r13.mPrepared
            if (r0 == 0) goto Lc1
            com.oplus.systemui.statusbar.notification.util.SoundUtil r0 = r13.mColorSoundUtil
            r10 = 1065353216(0x3f800000, float:1.0)
            android.media.SoundPool r4 = r0.mSoundPool
            r6 = 1065353216(0x3f800000, float:1.0)
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 1
            r9 = 0
            int r0 = r4.play(r5, r6, r7, r8, r9, r10)
            if (r0 != 0) goto Lc1
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto Laf
            java.lang.String r0 = "release"
            com.oplusos.systemui.common.util.LogUtil.d(r2, r1, r0)
        Laf:
            r13.mPrepared = r3
            r13.mDeleteSoundId = r3
            com.oplus.systemui.statusbar.notification.util.SoundUtil r13 = r13.mColorSoundUtil
            android.media.SoundPool r0 = r13.mSoundPool
            if (r0 == 0) goto Lc1
            r0.release()
            java.util.HashMap r13 = r13.mSoundMap
            r13.clear()
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.helper.DeleteSoundHelper.play():void");
    }
}
