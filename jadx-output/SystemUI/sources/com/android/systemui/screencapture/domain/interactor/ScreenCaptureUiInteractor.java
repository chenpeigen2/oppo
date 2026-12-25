package com.android.systemui.screencapture.domain.interactor;

import android.content.Context;
import android.os.UserHandle;
import android.widget.Toast;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDevicePolicyResolver;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiSource;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import com.android.systemui.screencapture.data.repository.ScreenCaptureDeviceStateRepository;
import com.android.systemui.screencapture.data.repository.ScreenCaptureUiRepository;
import com.android.systemui.user.data.repository.UserRepository;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenCaptureUiInteractor {
    private final CoroutineScope applicationScope;
    private final Context context;
    private final Lazy devicePolicyResolver;
    private final StateFlow isLargeScreen;
    private final ScreenCaptureUiRepository repository;
    private final UiEventLogger uiEventLogger;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor$show$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenCaptureUiInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Toast.makeText(ScreenCaptureUiInteractor.this.context, R.string.screen_capture_blocked_by_admin, 0).show();
            return Unit.INSTANCE;
        }
    }

    public ScreenCaptureUiInteractor(Context context, CoroutineScope coroutineScope, ScreenCaptureDeviceStateRepository screenCaptureDeviceStateRepository, ScreenCaptureUiRepository screenCaptureUiRepository, UserRepository userRepository, Lazy lazy, UiEventLogger uiEventLogger) {
        this.context = context;
        this.applicationScope = coroutineScope;
        this.repository = screenCaptureUiRepository;
        this.userRepository = userRepository;
        this.devicePolicyResolver = lazy;
        this.uiEventLogger = uiEventLogger;
        this.isLargeScreen = screenCaptureDeviceStateRepository.isLargeScreen();
    }

    public final void hide(ScreenCaptureType screenCaptureType) {
        this.repository.updateStateForType(screenCaptureType, new ScreenCaptureUiInteractor$$ExternalSyntheticLambda1());
    }

    public final StateFlow isLargeScreen() {
        return this.isLargeScreen;
    }

    public final boolean isVisible(ScreenCaptureType screenCaptureType) {
        return uiState(screenCaptureType).getValue() instanceof ScreenCaptureUiState.Visible;
    }

    public final void show(ScreenCaptureUiParameters screenCaptureUiParameters, ScreenCaptureUiSource screenCaptureUiSource) {
        if (((ScreenCaptureDevicePolicyResolver) this.devicePolicyResolver.get()).isScreenCaptureCompletelyDisabled(UserHandle.of(this.userRepository.getSelectedUserInfo().id))) {
            BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass1(null), 3);
            return;
        }
        ScreenCaptureUiRepository screenCaptureUiRepository = this.repository;
        ScreenCaptureType screenCaptureType = screenCaptureUiParameters.getScreenCaptureType();
        ScreenCaptureUiInteractor$$ExternalSyntheticLambda0 screenCaptureUiInteractor$$ExternalSyntheticLambda0 = new ScreenCaptureUiInteractor$$ExternalSyntheticLambda0();
        screenCaptureUiInteractor$$ExternalSyntheticLambda0.f$0 = screenCaptureUiParameters;
        VarHandle.storeStoreFence();
        screenCaptureUiRepository.updateStateForType(screenCaptureType, screenCaptureUiInteractor$$ExternalSyntheticLambda0);
        if (screenCaptureUiSource != null) {
            this.uiEventLogger.log(screenCaptureUiSource.getEvent());
        }
    }

    public final StateFlow uiState(ScreenCaptureType screenCaptureType) {
        return this.repository.uiState(screenCaptureType);
    }
}
