package com.android.systemui.qs.ui.viewmodel;

import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import com.android.systemui.display.data.repository.DisplayTypeRepository;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCarouselVisibility;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.DetailsViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.MediaInRowInLandscapeViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.TileGridViewModel;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import java.lang.invoke.VarHandle;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettingsContainerViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(QuickSettingsContainerViewModel.class, "isBrightnessSliderVisible", "isBrightnessSliderVisible()Z", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, QuickSettingsContainerViewModel.class, "isEditing", "isEditing()Z", 0), new PropertyReference1Impl(QuickSettingsContainerViewModel.class, "showMedia", "getShowMedia()Z", 0)};
    public static final Companion Companion = new Companion();
    private static final MediaUiBehavior mediaUiBehavior = new MediaUiBehavior(false, false, MediaCarouselVisibility.WhenNotEmpty, null, 10);
    private final BrightnessSliderViewModel brightnessSliderViewModel;
    private final DetailsViewModel detailsViewModel;
    private final EditModeViewModel editModeViewModel;
    private final ReadOnlyProperty isBrightnessSliderVisible$delegate;
    private final ReadOnlyProperty isEditing$delegate;
    private final MediaCarouselInteractor mediaCarouselInteractor;
    private final MediaViewModel.Factory mediaViewModelFactory;
    private final MediaInRowInLandscapeViewModel qsMediaInRowViewModel;
    private final ShadeHeaderViewModel shadeHeaderViewModel;
    private final ReadOnlyProperty showMedia$delegate;
    private final TileGridViewModel tileGridViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MediaUiBehavior getMediaUiBehavior() {
            return QuickSettingsContainerViewModel.mediaUiBehavior;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        QuickSettingsContainerViewModel create(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QuickSettingsContainerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(QuickSettingsContainerViewModel quickSettingsContainerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = quickSettingsContainerViewModel;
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
                    BrightnessSliderViewModel brightnessSliderViewModel = this.this$0.getBrightnessSliderViewModel();
                    this.label = 1;
                    if (brightnessSliderViewModel.activate(this) == coroutine_suspended) {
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C03762 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QuickSettingsContainerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03762(QuickSettingsContainerViewModel quickSettingsContainerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = quickSettingsContainerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03762(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03762) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ShadeHeaderViewModel shadeHeaderViewModel = this.this$0.getShadeHeaderViewModel();
                    this.label = 1;
                    if (shadeHeaderViewModel.activate(this) == coroutine_suspended) {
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QuickSettingsContainerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(QuickSettingsContainerViewModel quickSettingsContainerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = quickSettingsContainerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    TileGridViewModel tileGridViewModel = this.this$0.getTileGridViewModel();
                    this.label = 1;
                    if (tileGridViewModel.activate(this) == coroutine_suspended) {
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel$onActivated$2$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QuickSettingsContainerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(QuickSettingsContainerViewModel quickSettingsContainerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = quickSettingsContainerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel = this.this$0.qsMediaInRowViewModel;
                    this.label = 1;
                    if (mediaInRowInLandscapeViewModel.activate(this) == coroutine_suspended) {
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
            AnonymousClass2 anonymousClass2 = QuickSettingsContainerViewModel.this.new AnonymousClass2(continuation);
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
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(QuickSettingsContainerViewModel.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new C03762(QuickSettingsContainerViewModel.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(QuickSettingsContainerViewModel.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(QuickSettingsContainerViewModel.this, null), 3);
        }
    }

    public QuickSettingsContainerViewModel(BrightnessSliderViewModel.Factory factory, ShadeHeaderViewModel.Factory factory2, TileGridViewModel.Factory factory3, boolean z, EditModeViewModel editModeViewModel, DetailsViewModel detailsViewModel, MediaCarouselInteractor mediaCarouselInteractor, MediaViewModel.Factory factory4, MediaInRowInLandscapeViewModel.Factory factory5, DisplayTypeRepository displayTypeRepository) {
        super(3, null, false);
        this.editModeViewModel = editModeViewModel;
        this.detailsViewModel = detailsViewModel;
        this.mediaCarouselInteractor = mediaCarouselInteractor;
        this.mediaViewModelFactory = factory4;
        StateFlow displayType = displayTypeRepository.getDisplayType();
        QuickSettingsContainerViewModel$special$$inlined$map$1 quickSettingsContainerViewModel$special$$inlined$map$1 = new QuickSettingsContainerViewModel$special$$inlined$map$1();
        quickSettingsContainerViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = displayType;
        VarHandle.storeStoreFence();
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf((Flow) quickSettingsContainerViewModel$special$$inlined$map$1, (QuickSettingsContainerViewModel$special$$inlined$map$1) Boolean.valueOf(((Number) displayTypeRepository.getDisplayType().getValue()).intValue() == 1));
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.isBrightnessSliderVisible$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.isEditing$delegate = hydratedStateOf(editModeViewModel.isEditing()).provideDelegate(this, kPropertyArr[1]);
        this.brightnessSliderViewModel = factory.create(z);
        this.shadeHeaderViewModel = factory2.create(false);
        this.tileGridViewModel = factory3.create();
        this.showMedia$delegate = hydratedStateOf(mediaCarouselInteractor.getHasAnyMedia()).provideDelegate(this, kPropertyArr[2]);
        this.qsMediaInRowViewModel = factory5.create(0, mediaUiBehavior);
    }

    public final BrightnessSliderViewModel getBrightnessSliderViewModel() {
        return this.brightnessSliderViewModel;
    }

    public final DetailsViewModel getDetailsViewModel() {
        return this.detailsViewModel;
    }

    public final EditModeViewModel getEditModeViewModel() {
        return this.editModeViewModel;
    }

    public final MediaViewModel.Factory getMediaViewModelFactory() {
        return this.mediaViewModelFactory;
    }

    public final ShadeHeaderViewModel getShadeHeaderViewModel() {
        return this.shadeHeaderViewModel;
    }

    public final boolean getShowMedia() {
        return ((Boolean) this.showMedia$delegate.getValue(this, $$delegatedProperties[2])).booleanValue();
    }

    public final boolean getShowMediaInRow() {
        return this.qsMediaInRowViewModel.getShouldMediaShowInRow();
    }

    public final TileGridViewModel getTileGridViewModel() {
        return this.tileGridViewModel;
    }

    public final boolean isBrightnessSliderVisible() {
        return ((Boolean) this.isBrightnessSliderVisible$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final boolean isEditing() {
        return ((Boolean) this.isEditing$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void onMediaSwipeToDismiss() {
        this.mediaCarouselInteractor.onSwipeToDismiss();
    }
}
