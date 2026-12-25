package com.android.systemui.keyguard.ui.viewmodel;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBypassInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.wallpapers.domain.interactor.WallpaperFocalAreaInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenRootViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(LockscreenRootViewModel.class, "isFullWidthShade", "isFullWidthShade()Z", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, LockscreenRootViewModel.class, "isBypassEnabled", "isBypassEnabled()Z", 0), new PropertyReference1Impl(LockscreenRootViewModel.class, "isUdfpsSupported", "isUdfpsSupported()Z", 0)};
    private final BurnInMovementState burnIn;
    private final BurnInMovementState.Factory burnInMovementFactory;
    private final ReadOnlyProperty isBypassEnabled$delegate;
    private final ReadOnlyProperty isFullWidthShade$delegate;
    private final ReadOnlyProperty isUdfpsSupported$delegate;
    private final KeyguardTouchHandlingViewModel.Factory touchHandlingFactory;
    private final WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        LockscreenRootViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.LockscreenRootViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.viewmodel.LockscreenRootViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ LockscreenRootViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(LockscreenRootViewModel lockscreenRootViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = lockscreenRootViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BurnInMovementState burnIn = this.this$0.getBurnIn();
                    this.label = 1;
                    if (burnIn.activate(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = LockscreenRootViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return CoroutineTracingKt.launchTraced$default(coroutineScope, "BurnIn", null, null, new AnonymousClass1(LockscreenRootViewModel.this, null), 6);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public LockscreenRootViewModel(KeyguardTouchHandlingViewModel.Factory factory, ShadeModeInteractor shadeModeInteractor, DeviceEntryBypassInteractor deviceEntryBypassInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, BurnInMovementState.Factory factory2, WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor) {
        super(3, null, false);
        this.touchHandlingFactory = factory;
        this.burnInMovementFactory = factory2;
        this.wallpaperFocalAreaInteractor = wallpaperFocalAreaInteractor;
        this.burnIn = factory2.create();
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(shadeModeInteractor.isFullWidthShade());
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.isFullWidthShade$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.isBypassEnabled$delegate = hydratedStateOf(deviceEntryBypassInteractor.isBypassEnabled()).provideDelegate(this, kPropertyArr[1]);
        this.isUdfpsSupported$delegate = hydratedStateOf(deviceEntryUdfpsInteractor.isUdfpsSupported()).provideDelegate(this, kPropertyArr[2]);
    }

    public final BurnInMovementState getBurnIn() {
        return this.burnIn;
    }

    public final KeyguardTouchHandlingViewModel.Factory getTouchHandlingFactory() {
        return this.touchHandlingFactory;
    }

    public final boolean isUdfpsSupported() {
        return ((Boolean) this.isUdfpsSupported$delegate.getValue(this, $$delegatedProperties[2])).booleanValue();
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void setMediaPlayerBottom(float f) {
        this.wallpaperFocalAreaInteractor.setMediaPlayerBottom(f);
    }

    public final void setShortcutTop(float f) {
        this.wallpaperFocalAreaInteractor.setShortcutTop(f);
    }

    public final void setSmallClockBottom(float f) {
        this.wallpaperFocalAreaInteractor.setSmallClockBottom(f);
    }

    public final void setSmartspaceCardBottom(float f) {
        this.wallpaperFocalAreaInteractor.setSmartspaceCardBottom(f);
    }
}
