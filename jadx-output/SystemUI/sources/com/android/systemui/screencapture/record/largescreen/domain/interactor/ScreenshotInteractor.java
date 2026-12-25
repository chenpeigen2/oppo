package com.android.systemui.screencapture.record.largescreen.domain.interactor;

import android.os.Handler;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.util.ScreenshotHelper;
import com.android.internal.util.ScreenshotRequest;
import com.android.systemui.display.data.repository.FocusedDisplayRepository;
import com.android.systemui.screenshot.ImageCapture;
import com.android.systemui.user.data.repository.UserRepository;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenshotInteractor {
    private final CoroutineContext backgroundContext;
    private final Handler backgroundHandler;
    private final FocusedDisplayRepository focusedDisplayRepository;
    private final ImageCapture imageCapture;
    private final ScreenshotHelper screenshotHelper;
    private final UiEventLogger uiEventLogger;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestAppWindowScreenshot$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenshotInteractor.this.requestAppWindowScreenshot(0, 0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestFullscreenScreenshot$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C15511 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C15511(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenshotInteractor.this.requestFullscreenScreenshot(0, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestPartialScreenshot$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C15521 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C15521(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenshotInteractor.this.requestPartialScreenshot(null, 0, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$takeScreenshot$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ScreenshotRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ScreenshotRequest screenshotRequest, Continuation continuation) {
            super(2, continuation);
            this.$request = screenshotRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenshotInteractor.this.new AnonymousClass2(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ScreenshotInteractor.this.screenshotHelper.takeScreenshot(this.$request, ScreenshotInteractor.this.backgroundHandler, (Consumer) null);
            return Unit.INSTANCE;
        }
    }

    public ScreenshotInteractor(CoroutineContext coroutineContext, Handler handler, UiEventLogger uiEventLogger, ImageCapture imageCapture, ScreenshotHelper screenshotHelper, UserRepository userRepository, FocusedDisplayRepository focusedDisplayRepository) {
        this.backgroundContext = coroutineContext;
        this.backgroundHandler = handler;
        this.uiEventLogger = uiEventLogger;
        this.imageCapture = imageCapture;
        this.screenshotHelper = screenshotHelper;
        this.userRepository = userRepository;
        this.focusedDisplayRepository = focusedDisplayRepository;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0091, code lost:
    
        if (takeScreenshot(r2, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object requestAppWindowScreenshot(int r7, int r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestAppWindowScreenshot$1 r0 = (com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestAppWindowScreenshot$1 r0 = new com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestAppWindowScreenshot$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L43
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L35
            java.lang.Object r7 = r0.L$1
            com.android.internal.util.ScreenshotRequest r7 = (com.android.internal.util.ScreenshotRequest) r7
            java.lang.Object r7 = r0.L$0
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L94
        L35:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L3b:
            int r8 = r0.I$1
            int r7 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5a
        L43:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.coroutines.CoroutineContext r9 = r6.backgroundContext
            com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestAppWindowScreenshot$bitmap$1 r2 = new com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestAppWindowScreenshot$bitmap$1
            r2.<init>(r6, r7, r3)
            r0.I$0 = r7
            r0.I$1 = r8
            r0.label = r5
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r2, r0)
            if (r9 != r1) goto L5a
            goto L93
        L5a:
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            com.android.internal.util.ScreenshotRequest$Builder r2 = new com.android.internal.util.ScreenshotRequest$Builder
            r3 = 3
            r5 = 7
            r2.<init>(r3, r5)
            com.android.internal.util.ScreenshotRequest$Builder r2 = r2.setBitmap(r9)
            com.android.internal.util.ScreenshotRequest$Builder r2 = r2.setDisplayId(r8)
            com.android.systemui.user.data.repository.UserRepository r3 = r6.userRepository
            android.content.pm.UserInfo r3 = r3.getSelectedUserInfo()
            int r3 = r3.id
            com.android.internal.util.ScreenshotRequest$Builder r2 = r2.setUserId(r3)
            com.android.internal.util.ScreenshotRequest r2 = r2.build()
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$1 = r9
            r0.I$0 = r7
            r0.I$1 = r8
            r0.label = r4
            java.lang.Object r7 = r6.takeScreenshot(r2, r0)
            if (r7 != r1) goto L94
        L93:
            return r1
        L94:
            com.android.internal.logging.UiEventLogger r6 = r6.uiEventLogger
            com.android.systemui.screencapture.ScreenCaptureEvent r7 = com.android.systemui.screencapture.ScreenCaptureEvent.SCREEN_CAPTURE_LARGE_SCREEN_APP_WINDOW_SCREENSHOT_REQUESTED
            r6.log(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor.requestAppWindowScreenshot(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object requestFullscreenScreenshot(int r5, android.net.Uri r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor.C15511
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestFullscreenScreenshot$1 r0 = (com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor.C15511) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestFullscreenScreenshot$1 r0 = new com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestFullscreenScreenshot$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$1
            com.android.internal.util.ScreenshotRequest r5 = (com.android.internal.util.ScreenshotRequest) r5
            java.lang.Object r5 = r0.L$0
            android.net.Uri r5 = (android.net.Uri) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L67
        L31:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.internal.util.ScreenshotRequest$Builder r7 = new com.android.internal.util.ScreenshotRequest$Builder
            r2 = 7
            r7.<init>(r3, r2)
            com.android.internal.util.ScreenshotRequest$Builder r7 = r7.setDisplayId(r5)
            com.android.internal.util.ScreenshotRequest$Builder r7 = r7.setCustomSaveUri(r6)
            com.android.internal.util.ScreenshotRequest r7 = r7.build()
            r7.getClass()
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r6
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r5 = r4.takeScreenshot(r7, r0)
            if (r5 != r1) goto L67
            return r1
        L67:
            com.android.internal.logging.UiEventLogger r4 = r4.uiEventLogger
            com.android.systemui.screencapture.ScreenCaptureEvent r5 = com.android.systemui.screencapture.ScreenCaptureEvent.SCREEN_CAPTURE_LARGE_SCREEN_FULLSCREEN_SCREENSHOT_REQUESTED
            r4.log(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor.requestFullscreenScreenshot(int, android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b8, code lost:
    
        if (takeScreenshot(r2, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object requestPartialScreenshot(android.graphics.Rect r7, int r8, android.net.Uri r9, kotlin.coroutines.Continuation r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor.C15521
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestPartialScreenshot$1 r0 = (com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor.C15521) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestPartialScreenshot$1 r0 = new com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestPartialScreenshot$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L53
            if (r2 == r5) goto L44
            if (r2 != r4) goto L3e
            java.lang.Object r7 = r0.L$3
            com.android.internal.util.ScreenshotRequest r7 = (com.android.internal.util.ScreenshotRequest) r7
            java.lang.Object r7 = r0.L$2
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            java.lang.Object r7 = r0.L$1
            android.net.Uri r7 = (android.net.Uri) r7
            java.lang.Object r7 = r0.L$0
            android.graphics.Rect r7 = (android.graphics.Rect) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lbb
        L3e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L44:
            int r8 = r0.I$0
            java.lang.Object r7 = r0.L$1
            r9 = r7
            android.net.Uri r9 = (android.net.Uri) r9
            java.lang.Object r7 = r0.L$0
            android.graphics.Rect r7 = (android.graphics.Rect) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6c
        L53:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.coroutines.CoroutineContext r10 = r6.backgroundContext
            com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestPartialScreenshot$bitmap$1 r2 = new com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor$requestPartialScreenshot$bitmap$1
            r2.<init>(r6, r8, r7, r3)
            r0.L$0 = r7
            r0.L$1 = r9
            r0.I$0 = r8
            r0.label = r5
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r10, r2, r0)
            if (r10 != r1) goto L6c
            goto Lba
        L6c:
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            com.android.internal.util.ScreenshotRequest$Builder r2 = new com.android.internal.util.ScreenshotRequest$Builder
            r3 = 3
            r5 = 7
            r2.<init>(r3, r5)
            com.android.internal.util.ScreenshotRequest$Builder r2 = r2.setBitmap(r10)
            com.android.internal.util.ScreenshotRequest$Builder r2 = r2.setBoundsOnScreen(r7)
            com.android.internal.util.ScreenshotRequest$Builder r2 = r2.setDisplayId(r8)
            com.android.systemui.user.data.repository.UserRepository r3 = r6.userRepository
            android.content.pm.UserInfo r3 = r3.getSelectedUserInfo()
            int r3 = r3.id
            com.android.internal.util.ScreenshotRequest$Builder r2 = r2.setUserId(r3)
            com.android.internal.util.ScreenshotRequest$Builder r2 = r2.setCustomSaveUri(r9)
            com.android.internal.util.ScreenshotRequest r2 = r2.build()
            r2.getClass()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$2 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$3 = r7
            r0.I$0 = r8
            r0.label = r4
            java.lang.Object r7 = r6.takeScreenshot(r2, r0)
            if (r7 != r1) goto Lbb
        Lba:
            return r1
        Lbb:
            com.android.internal.logging.UiEventLogger r6 = r6.uiEventLogger
            com.android.systemui.screencapture.ScreenCaptureEvent r7 = com.android.systemui.screencapture.ScreenCaptureEvent.SCREEN_CAPTURE_LARGE_SCREEN_PARTIAL_SCREENSHOT_REQUESTED
            r6.log(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.domain.interactor.ScreenshotInteractor.requestPartialScreenshot(android.graphics.Rect, int, android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object takeScreenshot(ScreenshotRequest screenshotRequest, ContinuationImpl continuationImpl) {
        Object objWithContext = BuildersKt.withContext(this.backgroundContext, new AnonymousClass2(screenshotRequest, null), continuationImpl);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
