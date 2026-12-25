package com.android.systemui.screencapture.record.largescreen.ui.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.screencapture.ScreenCaptureEvent;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.screencapture.record.largescreen.domain.interactor.LargeScreenCaptureFeaturesInteractor;
import com.android.systemui.screencapture.record.largescreen.domain.interactor.LargeScreenCaptureParametersInteractor;
import com.android.systemui.screencapture.record.largescreen.ui.DirectoryPickerActivity;
import com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordParametersViewModel;
import com.android.systemui.settings.UserTracker;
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
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PreCaptureToolbarViewModel extends HydratedActivatable implements DrawableLoaderViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(PreCaptureToolbarViewModel.class, "customSaveLocationUriString", "getCustomSaveLocationUriString()Ljava/lang/String;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, PreCaptureToolbarViewModel.class, "isCustomSaveLocationActive", "isCustomSaveLocationActive()Z", 0), new PropertyReference1Impl(PreCaptureToolbarViewModel.class, "toolbarOpacity", "getToolbarOpacity()F", 0)};
    public final boolean appWindowRegionSupported;
    private final CoroutineScope backgroundScope;
    private final Context context;
    private final State currentSaveLocationString$delegate;
    private final State currentSaveLocationUri$delegate;
    private final State customSaveLocationDisplayName$delegate;
    public final boolean customSaveLocationSupported;
    private final ReadOnlyProperty customSaveLocationUriString$delegate;
    private final DrawableLoaderViewModel drawableLoaderViewModel;
    public final boolean frontCameraSupported;
    private final ReadOnlyProperty isCustomSaveLocationActive$delegate;
    private final LargeScreenCaptureParametersInteractor largeScreenCaptureParametersInteractor;
    private final ScreenCaptureRecordParametersViewModel recordParametersViewModel;
    public final boolean regionRecordingSupported;
    private final ScreenCaptureUiInteractor screenCaptureUiInteractor;
    public final boolean screenRecordingSupported;
    public final boolean showClicksAndKeysSupported;
    private final MutableStateFlow toolbarBoundsSource;
    private final ReadOnlyProperty toolbarOpacity$delegate;
    private final MutableStateFlow toolbarOpacitySource;
    private final UiEventLogger uiEventLogger;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        PreCaptureToolbarViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureToolbarViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureToolbarViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PreCaptureToolbarViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PreCaptureToolbarViewModel preCaptureToolbarViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = preCaptureToolbarViewModel;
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
                    ScreenCaptureRecordParametersViewModel recordParametersViewModel = this.this$0.getRecordParametersViewModel();
                    this.label = 1;
                    if (recordParametersViewModel.activate(this) == coroutine_suspended) {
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
            AnonymousClass2 anonymousClass2 = PreCaptureToolbarViewModel.this.new AnonymousClass2(continuation);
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
                return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(PreCaptureToolbarViewModel.this, null), 3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureToolbarViewModel$setCustomSaveLocationActiveStatus$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $activeStatus;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$activeStatus = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PreCaptureToolbarViewModel.this.new AnonymousClass1(this.$activeStatus, continuation);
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
                if (PreCaptureToolbarViewModel.this.isCustomSaveLocationActive() != this.$activeStatus) {
                    LargeScreenCaptureParametersInteractor largeScreenCaptureParametersInteractor = PreCaptureToolbarViewModel.this.largeScreenCaptureParametersInteractor;
                    boolean z = this.$activeStatus;
                    this.label = 1;
                    if (largeScreenCaptureParametersInteractor.setIsCustomSaveLocationActive(z, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    /* JADX WARN: Multi-variable type inference failed */
    public PreCaptureToolbarViewModel(Context context, CoroutineScope coroutineScope, UiEventLogger uiEventLogger, UserTracker userTracker, ScreenCaptureUiInteractor screenCaptureUiInteractor, LargeScreenCaptureParametersInteractor largeScreenCaptureParametersInteractor, DrawableLoaderViewModel drawableLoaderViewModel, LargeScreenCaptureFeaturesInteractor largeScreenCaptureFeaturesInteractor, ScreenCaptureRecordParametersViewModel.Factory factory) {
        super(3, null, false);
        this.context = context;
        this.backgroundScope = coroutineScope;
        this.uiEventLogger = uiEventLogger;
        this.userTracker = userTracker;
        this.screenCaptureUiInteractor = screenCaptureUiInteractor;
        this.largeScreenCaptureParametersInteractor = largeScreenCaptureParametersInteractor;
        this.drawableLoaderViewModel = drawableLoaderViewModel;
        this.toolbarBoundsSource = StateFlowKt.MutableStateFlow(new Rect());
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Float.valueOf(1.0f));
        this.toolbarOpacitySource = MutableStateFlow;
        this.recordParametersViewModel = factory.create();
        this.appWindowRegionSupported = largeScreenCaptureFeaturesInteractor.getAppWindowRegionSupported();
        this.screenRecordingSupported = largeScreenCaptureFeaturesInteractor.getScreenRecordingSupported();
        this.customSaveLocationSupported = largeScreenCaptureFeaturesInteractor.getCustomSaveLocationSupported();
        this.regionRecordingSupported = largeScreenCaptureFeaturesInteractor.getRegionRecordingSupported();
        this.showClicksAndKeysSupported = largeScreenCaptureFeaturesInteractor.getShowClicksAndKeysSupported();
        this.frontCameraSupported = largeScreenCaptureFeaturesInteractor.getFrontCameraSupported();
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(largeScreenCaptureParametersInteractor.getCustomSaveLocationUriString(), (Flow) "");
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.customSaveLocationUriString$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.isCustomSaveLocationActive$delegate = hydratedStateOf(largeScreenCaptureParametersInteractor.isCustomSaveLocationActive(), (Flow) Boolean.FALSE).provideDelegate(this, kPropertyArr[1]);
        PreCaptureToolbarViewModel$$ExternalSyntheticLambda0 preCaptureToolbarViewModel$$ExternalSyntheticLambda0 = new PreCaptureToolbarViewModel$$ExternalSyntheticLambda0(0 == true ? 1 : 0);
        preCaptureToolbarViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.customSaveLocationDisplayName$delegate = SnapshotStateKt.derivedStateOf(preCaptureToolbarViewModel$$ExternalSyntheticLambda0);
        PreCaptureToolbarViewModel$$ExternalSyntheticLambda0 preCaptureToolbarViewModel$$ExternalSyntheticLambda02 = new PreCaptureToolbarViewModel$$ExternalSyntheticLambda0(1);
        preCaptureToolbarViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.currentSaveLocationString$delegate = SnapshotStateKt.derivedStateOf(preCaptureToolbarViewModel$$ExternalSyntheticLambda02);
        PreCaptureToolbarViewModel$$ExternalSyntheticLambda0 preCaptureToolbarViewModel$$ExternalSyntheticLambda03 = new PreCaptureToolbarViewModel$$ExternalSyntheticLambda0(2);
        preCaptureToolbarViewModel$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.currentSaveLocationUri$delegate = SnapshotStateKt.derivedStateOf(preCaptureToolbarViewModel$$ExternalSyntheticLambda03);
        this.toolbarOpacity$delegate = hydratedStateOf(MutableStateFlow).provideDelegate(this, kPropertyArr[2]);
    }

    public final boolean getAppWindowRegionSupported() {
        return this.appWindowRegionSupported;
    }

    public final String getCurrentSaveLocationString() {
        return (String) this.currentSaveLocationString$delegate.getValue();
    }

    public final Uri getCurrentSaveLocationUri() {
        return (Uri) this.currentSaveLocationUri$delegate.getValue();
    }

    public final String getCustomSaveLocationDisplayName() {
        return (String) this.customSaveLocationDisplayName$delegate.getValue();
    }

    public final boolean getCustomSaveLocationSupported() {
        return this.customSaveLocationSupported;
    }

    public final String getCustomSaveLocationUriString() {
        return (String) this.customSaveLocationUriString$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final boolean getFrontCameraSupported() {
        return this.frontCameraSupported;
    }

    public final ScreenCaptureRecordParametersViewModel getRecordParametersViewModel() {
        return this.recordParametersViewModel;
    }

    public final boolean getRegionRecordingSupported() {
        return this.regionRecordingSupported;
    }

    public final boolean getScreenRecordingSupported() {
        return this.screenRecordingSupported;
    }

    public final boolean getShowClicksAndKeysSupported() {
        return this.showClicksAndKeysSupported;
    }

    public final float getToolbarOpacity() {
        return ((Number) this.toolbarOpacity$delegate.getValue(this, $$delegatedProperties[2])).floatValue();
    }

    public final boolean isCustomSaveLocationActive() {
        return ((Boolean) this.isCustomSaveLocationActive$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel
    public Object loadDrawable(Context context, int i, Continuation continuation) {
        return this.drawableLoaderViewModel.loadDrawable(context, i, continuation);
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void recordClose() {
        this.uiEventLogger.log(ScreenCaptureEvent.SCREEN_CAPTURE_LARGE_SCREEN_CLOSE_UI_WITHOUT_CAPTURE);
    }

    public final void requestLaunchDirectoryPicker() {
        this.screenCaptureUiInteractor.hide(ScreenCaptureType.RECORD);
        Intent intent = new Intent(this.context, (Class<?>) DirectoryPickerActivity.class);
        intent.addFlags(268435456);
        this.context.startActivityAsUser(intent, this.userTracker.getUserHandle());
    }

    public final void setCustomSaveLocationActiveStatus(boolean z) {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(z, null), 3);
    }

    public final void setToolbarBounds(Rect rect) {
        this.toolbarBoundsSource.setValue(rect);
    }

    public final void updateOpacityForRegionBox(boolean z, Rect rect) {
        Float fValueOf = Float.valueOf(1.0f);
        if (z) {
            this.toolbarOpacitySource.setValue(Float.valueOf(0.0f));
            return;
        }
        if (rect == null) {
            this.toolbarOpacitySource.setValue(fValueOf);
            return;
        }
        Rect rect2 = (Rect) this.toolbarBoundsSource.getValue();
        if (rect2.isEmpty() || !Rect.intersects(rect, rect2)) {
            this.toolbarOpacitySource.setValue(fValueOf);
        } else {
            this.toolbarOpacitySource.setValue(Float.valueOf(0.15f));
        }
    }
}
