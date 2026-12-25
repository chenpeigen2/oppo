package com.android.systemui.qs.ui.viewmodel;

import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.shared.model.ShadeMode;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class QuickSettingsShadeOverlayContentViewModel$detectShadeModeChanges$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ShadeMode $shadeMode;
    int label;
    final /* synthetic */ QuickSettingsShadeOverlayContentViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickSettingsShadeOverlayContentViewModel$detectShadeModeChanges$2$1(ShadeMode shadeMode, QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel, Continuation continuation) {
        super(2, continuation);
        this.$shadeMode = shadeMode;
        this.this$0 = quickSettingsShadeOverlayContentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QuickSettingsShadeOverlayContentViewModel$detectShadeModeChanges$2$1(this.$shadeMode, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickSettingsShadeOverlayContentViewModel$detectShadeModeChanges$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ShadeMode shadeMode = this.$shadeMode;
        if (shadeMode instanceof ShadeMode.Single) {
            this.this$0.getSceneInteractor().snapToScene(Scenes.QuickSettings, "Fold while on quick settings shade", SceneInteractor.HideOverlayCommand.HideAll.INSTANCE, null);
        } else if (shadeMode instanceof ShadeMode.Split) {
            this.this$0.getSceneInteractor().snapToScene(Scenes.Shade, "Fold while on quick settings shade", SceneInteractor.HideOverlayCommand.HideAll.INSTANCE, null);
        } else if (!(shadeMode instanceof ShadeMode.Dual)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return Unit.INSTANCE;
    }
}
