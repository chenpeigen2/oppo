package com.android.systemui.wallpapers.domain.interactor;

import com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractor;
import com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1 extends SuspendLambda implements Function6 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;
    final /* synthetic */ DisplayWallpaperPresentationInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1(DisplayWallpaperPresentationInteractorImpl displayWallpaperPresentationInteractorImpl, Continuation continuation) {
        super(6, continuation);
        this.this$0 = displayWallpaperPresentationInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        int iIntValue = ((Number) obj3).intValue();
        boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
        DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1 displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1 = new DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1(this.this$0, (Continuation) obj6);
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1.L$0 = (DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1.AnonymousClass1) obj;
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1.Z$0 = zBooleanValue;
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1.I$0 = iIntValue;
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1.Z$1 = zBooleanValue2;
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1.Z$2 = zBooleanValue3;
        return displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1.AnonymousClass1 anonymousClass1 = (DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1.AnonymousClass1) this.L$0;
        boolean z = this.Z$0;
        int i = this.I$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        DisplayWallpaperPresentationInteractor.WallpaperPresentationType wallpaperPresentationTypeAccess$determinePresentationType = DisplayWallpaperPresentationInteractorImpl.access$determinePresentationType(this.this$0, anonymousClass1.isKeyguardShowing, anonymousClass1.getSupportReverseCast(), anonymousClass1.getRequestEarlyKeyguardPresentation().booleanValue(), z, i, z2, z3);
        DisplayWallpaperPresentationInteractorImpl displayWallpaperPresentationInteractorImpl = this.this$0;
        DisplayWallpaperPresentationInteractorImpl.Companion.getDEBUG();
        DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1$$ExternalSyntheticLambda0 displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1$$ExternalSyntheticLambda0 = new DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1$$ExternalSyntheticLambda0();
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1$$ExternalSyntheticLambda0.f$0 = displayWallpaperPresentationInteractorImpl;
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1$$ExternalSyntheticLambda0.f$1 = anonymousClass1;
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1$$ExternalSyntheticLambda0.f$2 = z;
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1$$ExternalSyntheticLambda0.f$3 = i;
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1$$ExternalSyntheticLambda0.f$4 = z2;
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1$$ExternalSyntheticLambda0.f$5 = z3;
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1$$ExternalSyntheticLambda0.f$6 = wallpaperPresentationTypeAccess$determinePresentationType;
        VarHandle.storeStoreFence();
        displayWallpaperPresentationInteractorImpl.getClass();
        KgdLogUtil.i(DisplayWallpaperPresentationInteractorImpl.TAG, (String) displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1$$ExternalSyntheticLambda0.invoke());
        return wallpaperPresentationTypeAccess$determinePresentationType;
    }
}
