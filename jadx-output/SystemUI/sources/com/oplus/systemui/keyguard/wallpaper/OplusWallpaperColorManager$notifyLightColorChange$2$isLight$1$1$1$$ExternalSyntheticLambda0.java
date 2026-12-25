package com.oplus.systemui.keyguard.wallpaper;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusWallpaperColorManager$notifyLightColorChange$2$isLight$1$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Bitmap f$0;
    public /* synthetic */ Rect f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zBooleanValue;
        Object objM10817constructorimpl;
        Bitmap bitmap = this.f$0;
        Rect rect = this.f$1;
        OplusWallpaperColorManager.INSTANCE.getClass();
        if (bitmap == null || rect == null) {
            zBooleanValue = OplusWallpaperColorManager.isLightColor;
        } else {
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(KeyguardUtils.Companion.isLightWallpaper(bitmap, rect)));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("isColorLightByRect err=", thM10818exceptionOrNullimpl.getMessage(), "WallpaperColorManager");
            }
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = null;
            }
            Boolean bool = (Boolean) objM10817constructorimpl;
            zBooleanValue = bool != null ? bool.booleanValue() : false;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "WallpaperColorManager-->".concat("isColorLightByRect isLight=" + zBooleanValue + " rect=" + rect));
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
