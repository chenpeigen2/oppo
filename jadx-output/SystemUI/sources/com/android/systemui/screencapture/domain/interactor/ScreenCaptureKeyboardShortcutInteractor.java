package com.android.systemui.screencapture.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.screencapture.record.largescreen.domain.interactor.LargeScreenCaptureFeaturesInteractor;
import com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType;
import com.android.systemui.statusbar.policy.domain.interactor.UserSetupInteractor;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.user.domain.interactor.HeadlessSystemUserMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenCaptureKeyboardShortcutInteractor {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "ScreenCaptureKeyboardShortcutInteractor";
    private final CoroutineScope backgroundScope;
    private final LargeScreenCaptureFeaturesInteractor featuresInteractor;
    private final HeadlessSystemUserMode hsum;
    private final KeyguardInteractor keyguardInteractor;
    private final ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor;
    private final ScreenCaptureUiInteractor screenCaptureUiInteractor;
    private final ScreenshotInteractor screenshotInteractor;
    private final UserRepository userRepository;
    private final UserSetupInteractor userSetupInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.domain.interactor.ScreenCaptureKeyboardShortcutInteractor$attemptAppWindowScreenshot$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenCaptureKeyboardShortcutInteractor.this.new AnonymousClass1(continuation);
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
                ScreenCaptureKeyboardShortcutInteractor screenCaptureKeyboardShortcutInteractor = ScreenCaptureKeyboardShortcutInteractor.this;
                ScreenCaptureType screenCaptureType = ScreenCaptureType.SCREENSHOT;
                ScreenCaptureRegion screenCaptureRegion = ScreenCaptureRegion.APP_WINDOW;
                this.label = 1;
                if (ScreenCaptureKeyboardShortcutInteractor.access$launchPreCaptureUi(screenCaptureKeyboardShortcutInteractor, screenCaptureType, screenCaptureRegion, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.domain.interactor.ScreenCaptureKeyboardShortcutInteractor$attemptPartialRegionScreenshot$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C15401 extends SuspendLambda implements Function2 {
        int label;

        public C15401(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenCaptureKeyboardShortcutInteractor.this.new C15401(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15401) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScreenCaptureKeyboardShortcutInteractor screenCaptureKeyboardShortcutInteractor = ScreenCaptureKeyboardShortcutInteractor.this;
                ScreenCaptureType screenCaptureType = ScreenCaptureType.SCREENSHOT;
                ScreenCaptureRegion screenCaptureRegion = ScreenCaptureRegion.PARTIAL;
                this.label = 1;
                if (ScreenCaptureKeyboardShortcutInteractor.access$launchPreCaptureUi(screenCaptureKeyboardShortcutInteractor, screenCaptureType, screenCaptureRegion, this) == coroutine_suspended) {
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

    public ScreenCaptureKeyboardShortcutInteractor(CoroutineScope coroutineScope, ScreenCaptureUiInteractor screenCaptureUiInteractor, KeyguardInteractor keyguardInteractor, UserRepository userRepository, HeadlessSystemUserMode headlessSystemUserMode, LargeScreenCaptureFeaturesInteractor largeScreenCaptureFeaturesInteractor, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor, ScreenshotInteractor screenshotInteractor, UserSetupInteractor userSetupInteractor) {
        this.backgroundScope = coroutineScope;
        this.screenCaptureUiInteractor = screenCaptureUiInteractor;
        this.keyguardInteractor = keyguardInteractor;
        this.userRepository = userRepository;
        this.hsum = headlessSystemUserMode;
        this.featuresInteractor = largeScreenCaptureFeaturesInteractor;
        this.screenCaptureRecordFeaturesInteractor = screenCaptureRecordFeaturesInteractor;
        this.screenshotInteractor = screenshotInteractor;
        this.userSetupInteractor = userSetupInteractor;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
    
        if (r9.requestFullscreenScreenshot(((java.lang.Number) r9.focusedDisplayRepository.getFocusedDisplayId().getValue()).intValue(), null, r0) == r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$launchPreCaptureUi(com.android.systemui.screencapture.domain.interactor.ScreenCaptureKeyboardShortcutInteractor r9, com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType r10, com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.domain.interactor.ScreenCaptureKeyboardShortcutInteractor.access$launchPreCaptureUi(com.android.systemui.screencapture.domain.interactor.ScreenCaptureKeyboardShortcutInteractor, com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType, com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void attemptAppWindowScreenshot() {
        if (this.featuresInteractor.getAppWindowRegionSupported()) {
            BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(null), 3);
        }
    }

    public final void attemptPartialRegionScreenshot() {
        BuildersKt.launch$default(this.backgroundScope, null, null, new C15401(null), 3);
    }
}
