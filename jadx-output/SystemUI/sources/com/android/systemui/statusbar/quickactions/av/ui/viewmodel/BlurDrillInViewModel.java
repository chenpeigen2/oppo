package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.quickactions.av.domain.interactor.DesktopEffectInteractor;
import com.android.systemui.statusbar.quickactions.av.shared.model.BlurLevel;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BlurDrillInViewModel extends HydratedActivatable {
    private final Button blurFullButton;
    private final Button blurLightButton;
    private final Button blurOffButton;
    private final DesktopEffectInteractor desktopEffectInteractor;
    public final int drillInTitle;
    private final Function0 returnToMainPage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Button extends HydratedActivatable implements ButtonViewModel {
        public static final /* synthetic */ KProperty[] $$delegatedProperties;
        private final DesktopEffectInteractor desktopEffectInteractor;
        private final ReadOnlyProperty state$delegate;
        private final BlurLevel targetBlur;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Button.class, "state", "getState()Lcom/android/systemui/statusbar/quickactions/av/ui/viewmodel/ButtonUiState;", 0);
            Reflection.factory.getClass();
            $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        }

        public Button(BlurLevel blurLevel, DesktopEffectInteractor desktopEffectInteractor) {
            super(3, null, false);
            this.targetBlur = blurLevel;
            this.desktopEffectInteractor = desktopEffectInteractor;
            StateFlow model = desktopEffectInteractor.getModel();
            BlurDrillInViewModel$Button$special$$inlined$map$1 blurDrillInViewModel$Button$special$$inlined$map$1 = new BlurDrillInViewModel$Button$special$$inlined$map$1();
            blurDrillInViewModel$Button$special$$inlined$map$1.$this_unsafeTransform$inlined = model;
            blurDrillInViewModel$Button$special$$inlined$map$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.state$delegate = hydratedStateOf((Flow) blurDrillInViewModel$Button$special$$inlined$map$1, (BlurDrillInViewModel$Button$special$$inlined$map$1) buttonState(blurLevel, BlurLevel.OFF)).provideDelegate(this, $$delegatedProperties[0]);
        }

        public static ButtonUiState buttonState(BlurLevel blurLevel, BlurLevel blurLevel2) {
            int i;
            int i2;
            boolean z = blurLevel == blurLevel2;
            int iOrdinal = blurLevel.ordinal();
            if (iOrdinal == 0) {
                i = R.drawable.gs_background_blur_full_off;
            } else if (iOrdinal == 1) {
                i = R.drawable.gs_background_blur_light;
            } else {
                if (iOrdinal != 2) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                i = R.drawable.gs_background_blur_full;
            }
            int iOrdinal2 = blurLevel.ordinal();
            if (iOrdinal2 == 0) {
                i2 = R.string.av_camera_blur_off;
            } else if (iOrdinal2 == 1) {
                i2 = R.string.av_camera_blur_light;
            } else {
                if (iOrdinal2 != 2) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                i2 = R.string.av_camera_blur_full;
            }
            return new ButtonUiState(z, Integer.valueOf(i2), null, null, null, Integer.valueOf(i), 28);
        }

        @Override // com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel
        public ButtonUiState getState() {
            return (ButtonUiState) this.state$delegate.getValue(this, $$delegatedProperties[0]);
        }

        @Override // com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel
        public Object onClick(Continuation continuation) {
            Object blurLevel = this.desktopEffectInteractor.setBlurLevel(this.targetBlur, null, continuation);
            return blurLevel == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? blurLevel : Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        BlurDrillInViewModel create(Function0 function0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurDrillInViewModel$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BlurDrillInViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurDrillInViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurDrillInViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Button $activatable;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Button button, Continuation continuation) {
                super(2, continuation);
                this.$activatable = button;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$activatable, continuation);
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
                    Button button = this.$activatable;
                    this.label = 1;
                    if (button.activate(this) == coroutine_suspended) {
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
            AnonymousClass2 anonymousClass2 = BlurDrillInViewModel.this.new AnonymousClass2(continuation);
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
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Button[]{BlurDrillInViewModel.this.getBlurOffButton(), BlurDrillInViewModel.this.getBlurLightButton(), BlurDrillInViewModel.this.getBlurFullButton()}).iterator();
                while (it.hasNext()) {
                    BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1((Button) it.next(), null), 3);
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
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

    public BlurDrillInViewModel(DesktopEffectInteractor desktopEffectInteractor, Function0 function0) {
        super(3, null, false);
        this.desktopEffectInteractor = desktopEffectInteractor;
        this.returnToMainPage = function0;
        this.drillInTitle = R.string.av_camera_blur_drill_in_title;
        this.blurOffButton = new Button(BlurLevel.OFF, desktopEffectInteractor);
        this.blurLightButton = new Button(BlurLevel.LIGHT, desktopEffectInteractor);
        this.blurFullButton = new Button(BlurLevel.FULL, desktopEffectInteractor);
    }

    public final Button getBlurFullButton() {
        return this.blurFullButton;
    }

    public final Button getBlurLightButton() {
        return this.blurLightButton;
    }

    public final Button getBlurOffButton() {
        return this.blurOffButton;
    }

    public final int getDrillInTitle() {
        return this.drillInTitle;
    }

    public final Function0 getReturnToMainPage() {
        return this.returnToMainPage;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurDrillInViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurDrillInViewModel$onActivated$1 r0 = (com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurDrillInViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurDrillInViewModel$onActivated$1 r0 = new com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurDrillInViewModel$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L41
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurDrillInViewModel$onActivated$2 r6 = new com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurDrillInViewModel$onActivated$2
            r6.<init>(r3)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurDrillInViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
