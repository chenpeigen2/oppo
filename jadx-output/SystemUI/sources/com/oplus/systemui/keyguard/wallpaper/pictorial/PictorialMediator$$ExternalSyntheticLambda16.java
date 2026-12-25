package com.oplus.systemui.keyguard.wallpaper.pictorial;

import android.content.ContentValues;
import android.os.Trace;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppDataImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PictorialMediator$$ExternalSyntheticLambda16 implements Runnable {
    public /* synthetic */ PictorialMediator f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ ContentValues f$2;

    @Override // java.lang.Runnable
    public final void run() {
        PictorialMediator pictorialMediator = this.f$0;
        boolean z = this.f$1;
        ContentValues contentValues = this.f$2;
        AtomicBoolean atomicBoolean = PictorialMediator.sPictorialFestivalWallpaperUsed;
        pictorialMediator.getClass();
        Trace.traceBegin(8L, "reportVerticalStyleData");
        PictorialAppDataImpl pictorialAppDataImpl = pictorialMediator.mPictorialAppDataImpl;
        try {
            pictorialMediator.mPictorialCursorHelper.insert(pictorialMediator.mContentResolver, z ? pictorialAppDataImpl.getPictorialNudgeUri() : pictorialAppDataImpl.getPictorialSysFlagUri(), contentValues);
        } catch (IllegalArgumentException e) {
            KgdLogUtil.w("PictorialMediator", "IllegalArgumentException;e = " + e.toString());
        }
        Trace.traceEnd(8L);
    }
}
