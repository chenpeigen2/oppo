package com.android.systemui.wallpapers.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 {
        public boolean isKeyguardShowing;
        public Boolean requestEarlyKeyguardPresentation;
        public boolean supportReverseCast;

        public final Boolean getRequestEarlyKeyguardPresentation() {
            return this.requestEarlyKeyguardPresentation;
        }

        public final boolean getSupportReverseCast() {
            return this.supportReverseCast;
        }
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1 displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1 = new DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1(4, (Continuation) obj4);
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1.Z$0 = zBooleanValue;
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1.Z$1 = zBooleanValue2;
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1.L$0 = (Boolean) obj3;
        return displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        Boolean bool = (Boolean) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.isKeyguardShowing = z;
        anonymousClass1.supportReverseCast = z2;
        anonymousClass1.requestEarlyKeyguardPresentation = bool;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
