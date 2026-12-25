package com.oplus.systemui.keyguard.wallpaper.pictorial;

import android.content.ContentValues;
import android.os.Trace;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PictorialMediator$$ExternalSyntheticLambda8 implements Runnable {
    public /* synthetic */ PictorialMediator f$0;
    public /* synthetic */ ContentValues f$1;

    @Override // java.lang.Runnable
    public final void run() {
        PictorialMediator pictorialMediator = this.f$0;
        ContentValues contentValues = this.f$1;
        AtomicBoolean atomicBoolean = PictorialMediator.sPictorialFestivalWallpaperUsed;
        pictorialMediator.getClass();
        Trace.traceBegin(8L, "notifyPictorialFinish");
        try {
            pictorialMediator.mPictorialCursorHelper.update(pictorialMediator.mContentResolver, pictorialMediator.mPictorialAppDataImpl.getKeyguardNotifyFinishUri(), contentValues);
        } catch (Exception e) {
            KgdLogUtil.w("PictorialMediator", "e = " + e.toString());
        }
        Trace.traceEnd(8L);
    }
}
