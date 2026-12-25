package com.oplus.systemui.keyguard.wallpaper;

import android.content.Context;
import android.graphics.Bitmap;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusWallpaperColorManager$addCallback$2$2$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ OplusWallpaperColorManagerCallback $callback;
    final /* synthetic */ Context $context;
    final /* synthetic */ Bitmap $it;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWallpaperColorManager$addCallback$2$2$1$1(OplusWallpaperColorManagerCallback oplusWallpaperColorManagerCallback, Bitmap bitmap, Context context, Continuation continuation) {
        super(2, continuation);
        this.$callback = oplusWallpaperColorManagerCallback;
        this.$it = bitmap;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusWallpaperColorManager$addCallback$2$2$1$1(this.$callback, this.$it, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusWallpaperColorManager$addCallback$2$2$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Bitmap bitmap$default = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OplusWallpaperColorManager oplusWallpaperColorManager = OplusWallpaperColorManager.INSTANCE;
            OplusWallpaperColorManagerCallback oplusWallpaperColorManagerCallback = this.$callback;
            Bitmap bitmap = this.$it;
            int wallpaperColorScene = oplusWallpaperColorManagerCallback.getWallpaperColorScene();
            oplusWallpaperColorManager.getClass();
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportUdfps() && wallpaperColorScene == 1 && !((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isAutoPlaySwitchOn()) {
                bitmap$default = OplusWallpaperBitmapUtil.readBitmap$default(this.$context, oplusWallpaperColorManager.getDisplayId(), false, null, 168);
            }
            this.label = 1;
            if (OplusWallpaperColorManager.access$notifyLightColorChange(oplusWallpaperColorManager, oplusWallpaperColorManagerCallback, bitmap, bitmap$default, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
