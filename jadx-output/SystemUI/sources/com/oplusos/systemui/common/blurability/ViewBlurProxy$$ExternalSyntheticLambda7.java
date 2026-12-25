package com.oplusos.systemui.common.blurability;

import com.android.internal.graphics.drawable.BackgroundBlurDrawable;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable;
import com.oplusos.systemui.common.blurability.wallpaper.BlendWallpaperBlurDrawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewBlurProxy$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ViewBlurProxy f$0;

    public /* synthetic */ ViewBlurProxy$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ViewBlurProxy viewBlurProxy = this.f$0;
        switch (i) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
                viewBlurProxy.setBlurAmount(fFloatValue);
                return Unit.INSTANCE;
            case 1:
                return ViewBlurProxy.m10798$r8$lambda$8t_XuFii7VSfJ9jUUqbRHiRid0(viewBlurProxy, (PlatformBlurDrawable) obj);
            case 2:
                return ViewBlurProxy.$r8$lambda$CVSfGTb0Z8Id5x6lk4e0U1OeOGM(viewBlurProxy, (BackgroundBlurDrawable) obj);
            default:
                return ViewBlurProxy.$r8$lambda$f4VnhX1oSYzlYSd2QzggJs25mNg(viewBlurProxy, (BlendWallpaperBlurDrawable) obj);
        }
    }
}
