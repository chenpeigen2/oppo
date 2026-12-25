package com.android.systemui.screenshot;

import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.util.ScreenshotRequest;
import com.android.systemui.R;
import com.android.systemui.screenshot.InteractiveScreenshotHandler;
import com.android.systemui.screenshot.ScreenshotNotificationsController;
import com.android.systemui.screenshot.TakeScreenshotService;
import com.android.systemui.screenshot.proxy.ScreenshotProxy;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TakeScreenshotExecutorImpl implements TakeScreenshotExecutor {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final Companion Companion = new Companion();
    private final CoroutineDispatcher backgroundDispatcher;
    private final DisplayManager displayManager;
    private final InteractiveScreenshotHandler.Factory interactiveScreenshotHandlerFactory;
    private final CoroutineScope mainScope;
    private final Map<Integer, ScreenshotNotificationsController> notificationControllers = new LinkedHashMap();
    private InteractiveScreenshotHandler screenshotController;
    private final ScreenshotNotificationsController.Factory screenshotNotificationControllerFactory;
    private final ScreenshotProxy screenshotProxy;
    private final ScreenshotRequestProcessor screenshotRequestProcessor;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String getTAG() {
            int i = TakeScreenshotExecutorImpl.$r8$clinit;
            return "Screenshot";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.TakeScreenshotExecutorImpl$dispatchToController$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            TakeScreenshotExecutorImpl takeScreenshotExecutorImpl = TakeScreenshotExecutorImpl.this;
            int i = TakeScreenshotExecutorImpl.$r8$clinit;
            return takeScreenshotExecutorImpl.dispatchToController(null, null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.TakeScreenshotExecutorImpl$executeScreenshots$1, reason: invalid class name and case insensitive filesystem */
    final class C15721 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C15721(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TakeScreenshotExecutorImpl.this.executeScreenshots(null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.TakeScreenshotExecutorImpl$executeScreenshotsAsync$1, reason: invalid class name and case insensitive filesystem */
    final class C15731 extends SuspendLambda implements Function2 {
        final /* synthetic */ Consumer<Uri> $onSaved;
        final /* synthetic */ TakeScreenshotService.RequestCallback $requestCallback;
        final /* synthetic */ ScreenshotRequest $screenshotRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15731(ScreenshotRequest screenshotRequest, TakeScreenshotService.RequestCallback requestCallback, Consumer consumer, Continuation continuation) {
            super(2, continuation);
            this.$screenshotRequest = screenshotRequest;
            this.$requestCallback = requestCallback;
            this.$onSaved = consumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TakeScreenshotExecutorImpl.this.new C15731(this.$screenshotRequest, this.$requestCallback, this.$onSaved, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15731) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TakeScreenshotExecutorImpl takeScreenshotExecutorImpl = TakeScreenshotExecutorImpl.this;
                ScreenshotRequest screenshotRequest = this.$screenshotRequest;
                Consumer<Uri> consumer = this.$onSaved;
                TakeScreenshotExecutorImpl$executeScreenshotsAsync$1$$ExternalSyntheticLambda0 takeScreenshotExecutorImpl$executeScreenshotsAsync$1$$ExternalSyntheticLambda0 = new TakeScreenshotExecutorImpl$executeScreenshotsAsync$1$$ExternalSyntheticLambda0();
                takeScreenshotExecutorImpl$executeScreenshotsAsync$1$$ExternalSyntheticLambda0.f$0 = consumer;
                VarHandle.storeStoreFence();
                TakeScreenshotService.RequestCallback requestCallback = this.$requestCallback;
                this.label = 1;
                if (takeScreenshotExecutorImpl.executeScreenshots(screenshotRequest, takeScreenshotExecutorImpl$executeScreenshotsAsync$1$$ExternalSyntheticLambda0, requestCallback, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getDisplayToScreenshot$1, reason: invalid class name and case insensitive filesystem */
    final class C15741 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C15741(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            TakeScreenshotExecutorImpl takeScreenshotExecutorImpl = TakeScreenshotExecutorImpl.this;
            int i = TakeScreenshotExecutorImpl.$r8$clinit;
            return takeScreenshotExecutorImpl.getDisplayToScreenshot(null, this);
        }
    }

    public TakeScreenshotExecutorImpl(InteractiveScreenshotHandler.Factory factory, DisplayManager displayManager, CoroutineScope coroutineScope, ScreenshotRequestProcessor screenshotRequestProcessor, UiEventLogger uiEventLogger, ScreenshotNotificationsController.Factory factory2, ScreenshotProxy screenshotProxy, CoroutineDispatcher coroutineDispatcher) {
        this.interactiveScreenshotHandlerFactory = factory;
        this.displayManager = displayManager;
        this.mainScope = coroutineScope;
        this.screenshotRequestProcessor = screenshotRequestProcessor;
        this.uiEventLogger = uiEventLogger;
        this.screenshotNotificationControllerFactory = factory2;
        this.screenshotProxy = screenshotProxy;
        this.backgroundDispatcher = coroutineDispatcher;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11, types: [com.android.systemui.screenshot.ScreenshotHandler] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object dispatchToController(com.android.systemui.screenshot.InteractiveScreenshotHandler r7, com.android.systemui.screenshot.ScreenshotData r8, kotlin.jvm.functions.Function1 r9, com.android.systemui.screenshot.TakeScreenshotService.RequestCallback r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) throws android.os.RemoteException {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.TakeScreenshotExecutorImpl.dispatchToController(com.android.systemui.screenshot.InteractiveScreenshotHandler, com.android.systemui.screenshot.ScreenshotData, kotlin.jvm.functions.Function1, com.android.systemui.screenshot.TakeScreenshotService$RequestCallback, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ca, code lost:
    
        if (dispatchToController(r2, r9, r4, r5, r6) == r0) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.android.systemui.screenshot.TakeScreenshotExecutor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object executeScreenshots(com.android.internal.util.ScreenshotRequest r8, kotlin.jvm.functions.Function1 r9, com.android.systemui.screenshot.TakeScreenshotService.RequestCallback r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.android.systemui.screenshot.TakeScreenshotExecutorImpl.C15721
            if (r0 == 0) goto L14
            r0 = r11
            com.android.systemui.screenshot.TakeScreenshotExecutorImpl$executeScreenshots$1 r0 = (com.android.systemui.screenshot.TakeScreenshotExecutorImpl.C15721) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.android.systemui.screenshot.TakeScreenshotExecutorImpl$executeScreenshots$1 r0 = new com.android.systemui.screenshot.TakeScreenshotExecutorImpl$executeScreenshots$1
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L5e
            if (r1 == r4) goto L4a
            if (r1 != r3) goto L44
            java.lang.Object r7 = r6.L$4
            com.android.systemui.screenshot.InteractiveScreenshotHandler r7 = (com.android.systemui.screenshot.InteractiveScreenshotHandler) r7
            java.lang.Object r7 = r6.L$3
            android.view.Display r7 = (android.view.Display) r7
            java.lang.Object r7 = r6.L$2
            com.android.systemui.screenshot.TakeScreenshotService$RequestCallback r7 = (com.android.systemui.screenshot.TakeScreenshotService.RequestCallback) r7
            java.lang.Object r7 = r6.L$1
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r7 = r6.L$0
            com.android.internal.util.ScreenshotRequest r7 = (com.android.internal.util.ScreenshotRequest) r7
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lcd
        L44:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r2
        L4a:
            java.lang.Object r8 = r6.L$2
            r10 = r8
            com.android.systemui.screenshot.TakeScreenshotService$RequestCallback r10 = (com.android.systemui.screenshot.TakeScreenshotService.RequestCallback) r10
            java.lang.Object r8 = r6.L$1
            r9 = r8
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            java.lang.Object r8 = r6.L$0
            com.android.internal.util.ScreenshotRequest r8 = (com.android.internal.util.ScreenshotRequest) r8
            kotlin.ResultKt.throwOnFailure(r11)
        L5b:
            r4 = r9
            r5 = r10
            goto L70
        L5e:
            kotlin.ResultKt.throwOnFailure(r11)
            r6.L$0 = r8
            r6.L$1 = r9
            r6.L$2 = r10
            r6.label = r4
            java.lang.Object r11 = r7.getDisplayToScreenshot(r8, r6)
            if (r11 != r0) goto L5b
            goto Lcc
        L70:
            android.view.Display r11 = (android.view.Display) r11
            com.android.systemui.screenshot.InteractiveScreenshotHandler r9 = r7.screenshotController
            if (r9 == 0) goto L7b
            android.view.Display r9 = r9.getDisplay()
            goto L7c
        L7b:
            r9 = r2
        L7c:
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r11)
            if (r9 != 0) goto L8d
            com.android.systemui.screenshot.InteractiveScreenshotHandler r9 = r7.screenshotController
            if (r9 == 0) goto L8b
            com.android.systemui.screenshot.ScreenshotController r9 = (com.android.systemui.screenshot.ScreenshotController) r9
            r9.onDestroy()
        L8b:
            r7.screenshotController = r2
        L8d:
            com.android.systemui.screenshot.InteractiveScreenshotHandler r9 = r7.screenshotController
            if (r9 != 0) goto L97
            com.android.systemui.screenshot.InteractiveScreenshotHandler$Factory r9 = r7.interactiveScreenshotHandlerFactory
            com.android.systemui.screenshot.InteractiveScreenshotHandler r9 = r9.create(r11)
        L97:
            r2 = r9
            r7.screenshotController = r2
            com.android.systemui.screenshot.ScreenshotData$Companion r9 = com.android.systemui.screenshot.ScreenshotData.Companion
            int r10 = r11.getDisplayId()
            com.android.systemui.screenshot.ScreenshotData r9 = r9.fromRequest(r8, r10)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r6.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r6.L$1 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r6.L$2 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r6.L$3 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r6.L$4 = r8
            r6.label = r3
            r1 = r7
            r3 = r9
            java.lang.Object r7 = r1.dispatchToController(r2, r3, r4, r5, r6)
            if (r7 != r0) goto Lcd
        Lcc:
            return r0
        Lcd:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.TakeScreenshotExecutorImpl.executeScreenshots(com.android.internal.util.ScreenshotRequest, kotlin.jvm.functions.Function1, com.android.systemui.screenshot.TakeScreenshotService$RequestCallback, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.screenshot.TakeScreenshotExecutor
    public void executeScreenshotsAsync(ScreenshotRequest screenshotRequest, Consumer<Uri> consumer, TakeScreenshotService.RequestCallback requestCallback) {
        CoroutineTracingKt.launchTraced$default(this.mainScope, null, null, null, new C15731(screenshotRequest, requestCallback, consumer, null), 7);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getDisplayToScreenshot(com.android.internal.util.ScreenshotRequest r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.android.systemui.screenshot.TakeScreenshotExecutorImpl.C15741
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getDisplayToScreenshot$1 r0 = (com.android.systemui.screenshot.TakeScreenshotExecutorImpl.C15741) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getDisplayToScreenshot$1 r0 = new com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getDisplayToScreenshot$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            java.lang.String r4 = "Can't find default display"
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L37
            if (r2 != r6) goto L31
            java.lang.Object r8 = r0.L$0
            com.android.internal.util.ScreenshotRequest r8 = (com.android.internal.util.ScreenshotRequest) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5f
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L37:
            kotlin.ResultKt.throwOnFailure(r9)
            int r9 = r8.getSource()
            if (r9 == r6) goto La8
            r2 = 3
            if (r9 == r2) goto L8e
            r2 = 6
            if (r9 == r2) goto La8
            r2 = 7
            if (r9 == r2) goto L8e
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r8
            r0.label = r6
            kotlinx.coroutines.CoroutineDispatcher r8 = r7.backgroundDispatcher
            com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getFocusedDisplay$2 r9 = new com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getFocusedDisplay$2
            r9.<init>(r7, r3)
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r8, r9, r0)
            if (r9 != r1) goto L5f
            return r1
        L5f:
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Focused display ID is "
            r9.<init>(r0)
            r9.append(r8)
            java.lang.String r9 = r9.toString()
            java.lang.String r0 = "Screenshot"
            android.util.Log.i(r0, r9)
            android.hardware.display.DisplayManager r9 = r7.displayManager
            android.view.Display r8 = r9.getDisplay(r8)
            if (r8 != 0) goto L8d
            android.hardware.display.DisplayManager r7 = r7.displayManager
            android.view.Display r7 = r7.getDisplay(r5)
            if (r7 == 0) goto L89
            return r7
        L89:
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r3
        L8d:
            return r8
        L8e:
            android.hardware.display.DisplayManager r9 = r7.displayManager
            int r8 = r8.getDisplayId()
            android.view.Display r8 = r9.getDisplay(r8)
            if (r8 != 0) goto La7
            android.hardware.display.DisplayManager r7 = r7.displayManager
            android.view.Display r7 = r7.getDisplay(r5)
            if (r7 == 0) goto La3
            return r7
        La3:
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r3
        La7:
            return r8
        La8:
            android.hardware.display.DisplayManager r7 = r7.displayManager
            android.view.Display r7 = r7.getDisplay(r5)
            if (r7 == 0) goto Lb1
            return r7
        Lb1:
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.TakeScreenshotExecutorImpl.getDisplayToScreenshot(com.android.internal.util.ScreenshotRequest, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void onCloseSystemDialogsReceived() {
        InteractiveScreenshotHandler interactiveScreenshotHandler;
        InteractiveScreenshotHandler interactiveScreenshotHandler2 = this.screenshotController;
        if (interactiveScreenshotHandler2 == null || ((ScreenshotController) interactiveScreenshotHandler2).isPendingSharedTransition() || (interactiveScreenshotHandler = this.screenshotController) == null) {
            return;
        }
        interactiveScreenshotHandler.requestDismissal(ScreenshotEvent.SCREENSHOT_DISMISSED_OTHER);
    }

    public final void onDestroy() {
        InteractiveScreenshotHandler interactiveScreenshotHandler = this.screenshotController;
        if (interactiveScreenshotHandler != null) {
            ((ScreenshotController) interactiveScreenshotHandler).onDestroy();
        }
        this.screenshotController = null;
    }

    public final void onFailedScreenshotRequest(ScreenshotData screenshotData, TakeScreenshotService.RequestCallback requestCallback) throws RemoteException {
        this.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_CAPTURE_FAILED, 0, screenshotData.getPackageNameString());
        int displayId = screenshotData.getDisplayId();
        Map<Integer, ScreenshotNotificationsController> map = this.notificationControllers;
        Integer numValueOf = Integer.valueOf(displayId);
        TakeScreenshotExecutorImpl$getNotificationController$1 takeScreenshotExecutorImpl$getNotificationController$1 = new TakeScreenshotExecutorImpl$getNotificationController$1();
        takeScreenshotExecutorImpl$getNotificationController$1.this$0 = this;
        takeScreenshotExecutorImpl$getNotificationController$1.$id = displayId;
        VarHandle.storeStoreFence();
        map.computeIfAbsent(numValueOf, takeScreenshotExecutorImpl$getNotificationController$1).notifyScreenshotError(R.string.screenshot_failed_to_capture_text);
        TakeScreenshotService.RequestCallbackImpl requestCallbackImpl = (TakeScreenshotService.RequestCallbackImpl) requestCallback;
        Messenger messenger = requestCallbackImpl.mReplyTo;
        int i = TakeScreenshotService.$r8$clinit;
        try {
            messenger.send(Message.obtain(null, 1, null));
        } catch (RemoteException e) {
            Log.d("Screenshot", "ignored remote exception", e);
        }
        try {
            requestCallbackImpl.mReplyTo.send(Message.obtain((Handler) null, 2));
        } catch (RemoteException e2) {
            Log.d("Screenshot", "ignored remote exception", e2);
        }
    }

    public final void removeWindows() {
        InteractiveScreenshotHandler interactiveScreenshotHandler = this.screenshotController;
        if (interactiveScreenshotHandler != null) {
            ((ScreenshotController) interactiveScreenshotHandler).removeWindow();
        }
    }
}
