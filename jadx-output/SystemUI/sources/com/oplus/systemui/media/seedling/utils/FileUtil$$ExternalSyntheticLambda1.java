package com.oplus.systemui.media.seedling.utils;

import android.graphics.Bitmap;
import com.oplus.launcher.graphic.GaussianBlur;
import com.oplus.systemui.media.seedling.OplusMediaSeedlingController$mediaDataUpdateListener$1$$ExternalSyntheticOutline0;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FileUtil$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Bitmap f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ long f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objM10817constructorimpl;
        Bitmap bitmapCopy = this.f$0;
        int i = this.f$1;
        float f = this.f$2;
        long j = this.f$3;
        try {
            if (bitmapCopy.hasAlpha()) {
                bitmapCopy = bitmapCopy.copy(Bitmap.Config.RGB_565, false);
            }
            objM10817constructorimpl = Result.m10817constructorimpl(GaussianBlur.getInstance().generateGaussianBitmap(bitmapCopy, (int) (i * f), 1.0f, false));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusMediaSeedlingController$mediaDataUpdateListener$1$$ExternalSyntheticOutline0.m("[blur] exception ", thM10818exceptionOrNullimpl.getMessage(), "FileUtil");
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        Bitmap bitmap = (Bitmap) objM10817constructorimpl;
        OplusNotificationLogger.logMediaSeedling("FileUtil", "[blur] cost " + (System.currentTimeMillis() - j) + "ms, " + bitmap);
        return bitmap;
    }
}
