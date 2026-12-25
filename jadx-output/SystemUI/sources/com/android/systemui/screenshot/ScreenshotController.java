package com.android.systemui.screenshot;

import android.animation.Animator;
import android.app.assist.AssistContent;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.ScrollCaptureResponse;
import android.view.Window;
import android.widget.Toast;
import android.window.WindowContext;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.applications.InterestingConfigChanges;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.screenshot.ActionExecutor;
import com.android.systemui.screenshot.AssistContentRequester;
import com.android.systemui.screenshot.ImageExporter;
import com.android.systemui.screenshot.InteractiveScreenshotHandler;
import com.android.systemui.screenshot.ScreenshotActionsController;
import com.android.systemui.screenshot.ScreenshotNotificationsController;
import com.android.systemui.screenshot.ScreenshotShelfViewProxy;
import com.android.systemui.screenshot.ScreenshotWindow;
import com.android.systemui.screenshot.TakeScreenshotService;
import com.android.systemui.screenshot.scroll.ScrollCaptureExecutor;
import java.lang.invoke.VarHandle;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotController implements InteractiveScreenshotHandler {
    public static final Companion Companion = new Companion();
    private static final String SETTINGS_SECURE_USER_SETUP_COMPLETE = "user_setup_complete";
    private static final String TAG = "Screenshot";
    private final ActionExecutor actionExecutor;
    private final ActionIntentCreator actionIntentCreator;
    private final ScreenshotActionsController actionsController;
    private final AnnouncementResolver announcementResolver;
    private final AssistContentRequester assistContentRequester;
    private final BroadcastDispatcher broadcastDispatcher;
    private final BroadcastSender broadcastSender;
    private final InterestingConfigChanges configChanges;
    private final WindowContext context;
    private final BroadcastReceiver copyBroadcastReceiver;
    private final Display display;
    private final ImageCapture imageCapture;
    private final ImageExporter imageExporter;
    private final Executor mainExecutor;
    private final MessageContainerController messageContainerController;
    private final ScreenshotNotificationsController notificationController;
    private Bitmap screenBitmap;
    private Animator screenshotAnimation;
    private final TimeoutHandler screenshotHandler;
    private final ScreenshotSoundController screenshotSoundController;
    public boolean screenshotTakenInPortrait;
    private final ScrollCaptureExecutor scrollCaptureExecutor;
    private final UiEventLogger uiEventLogger;
    private final UserManager userManager;
    private final ScreenshotShelfViewProxy viewProxy;
    private final ScreenshotWindow window;
    private final ExecutorService bgExecutor = Executors.newSingleThreadExecutor();
    private final List<TakeScreenshotService.RequestCallback> currentRequestCallbacks = new ArrayList();
    private String packageName = "";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotController$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ScreenshotController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.viewProxy.requestDismissal(ScreenshotEvent.SCREENSHOT_INTERACTION_TIMEOUT);
                    break;
                case 1:
                    this.this$0.viewProxy.restoreNonScrollingUi();
                    break;
                default:
                    Toast.makeText((Context) this.this$0.context, R.string.screenshot_saved_title, 0).show();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory extends InteractiveScreenshotHandler.Factory {
        @Override // com.android.systemui.screenshot.InteractiveScreenshotHandler.Factory
        /* synthetic */ InteractiveScreenshotHandler create(Display display);

        @Override // com.android.systemui.screenshot.InteractiveScreenshotHandler.Factory
        ScreenshotController create(Display display);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotController$handleScreenshot$1, reason: invalid class name and case insensitive filesystem */
    public final class C15631 implements Consumer {
        public /* synthetic */ UUID $requestId;
        public /* synthetic */ ScreenshotData $screenshot;
        public /* synthetic */ ScreenshotController this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ImageExporter.Result result = (ImageExporter.Result) obj;
            Uri uri = result.uri;
            if (uri != null) {
                this.this$0.actionsController.setCompletedScreenshot(this.$requestId, new ScreenshotSavedResult(uri, this.$screenshot.getUserHandle(), result.timestamp));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotController$handleScreenshot$2, reason: invalid class name */
    public final class AnonymousClass2 implements AssistContentRequester.Callback {
        public /* synthetic */ UUID $requestId;
        public /* synthetic */ ScreenshotController this$0;

        @Override // com.android.systemui.screenshot.AssistContentRequester.Callback
        public final void onAssistContentAvailable(AssistContent assistContent) {
            this.this$0.actionsController.onAssistContent(this.$requestId, assistContent);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotController$handleScreenshot$3, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC15643 implements Runnable {
        public /* synthetic */ Ref$ObjectRef $bounds;
        public /* synthetic */ ScreenshotData $screenshot;
        public /* synthetic */ boolean $showFlash;
        public /* synthetic */ ScreenshotController this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screenshot.ScreenshotController$handleScreenshot$3$1, reason: invalid class name */
        public final class AnonymousClass1 implements Runnable {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ ScreenshotData $screenshot;
            public /* synthetic */ ScreenshotController this$0;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (this.$r8$classId) {
                    case 0:
                        this.this$0.messageContainerController.onScreenshotTaken(this.$screenshot);
                        break;
                    default:
                        AnnouncementResolver announcementResolver = this.this$0.announcementResolver;
                        int identifier = this.$screenshot.getUserHandle().getIdentifier();
                        ScreenshotController screenshotController = this.this$0;
                        ScreenshotController$saveScreenshotAndToast$1 screenshotController$saveScreenshotAndToast$1 = new ScreenshotController$saveScreenshotAndToast$1(1);
                        screenshotController$saveScreenshotAndToast$1.this$0 = screenshotController;
                        VarHandle.storeStoreFence();
                        announcementResolver.getScreenshotAnnouncement(identifier, screenshotController$saveScreenshotAndToast$1);
                        break;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            ScreenshotController screenshotController = this.this$0;
            Rect rect = (Rect) this.$bounds.element;
            boolean z = this.$showFlash;
            ScreenshotData screenshotData = this.$screenshot;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = screenshotController;
            anonymousClass1.$screenshot = screenshotData;
            VarHandle.storeStoreFence();
            ScreenshotController.access$startAnimation(screenshotController, rect, z, anonymousClass1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotController$saveScreenshotInBackground$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC15651 implements Runnable {
        public /* synthetic */ Consumer $finisher;
        public /* synthetic */ CallbackToFutureAdapter.SafeFuture $future;
        public /* synthetic */ Consumer $onResult;
        public /* synthetic */ ScreenshotData $screenshot;
        public /* synthetic */ ScreenshotController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            String str;
            List listSplit$default;
            String str2;
            List listSplit$default2;
            try {
                ImageExporter.Result result = (ImageExporter.Result) this.$future.get();
                Log.d(ScreenshotController.TAG, "Saved screenshot: " + result);
                if (this.$screenshot.getCustomSaveUri() != null && !StringsKt__StringsJVMKt.startsWith(result.uri.toString(), this.$screenshot.getCustomSaveUri().toString(), false)) {
                    String lastPathSegment = this.$screenshot.getCustomSaveUri().getLastPathSegment();
                    if (lastPathSegment == null || (listSplit$default = StringsKt__StringsKt.split$default(lastPathSegment, new String[]{UserA11yQsShortcutsRepository.SETTING_SEPARATOR}, 0, 6)) == null || (str2 = (String) CollectionsKt___CollectionsKt.last(listSplit$default)) == null || (listSplit$default2 = StringsKt__StringsKt.split$default(str2, new String[]{"/"}, 0, 6)) == null || (str = (String) CollectionsKt___CollectionsKt.last(listSplit$default2)) == null) {
                        str = null;
                    } else if (str.length() > 15) {
                        str = StringsKt___StringsKt.take(str, 15) + "…";
                    }
                    this.this$0.notificationController.notifyCustomUriSaveError(this.this$0.context.getString(R.string.screenshot_custom_uri_save_fail_message, new Object[]{str}));
                }
                ScreenshotController.access$logScreenshotResultStatus(this.this$0, result.uri, this.$screenshot.getUserHandle());
                this.$onResult.accept(result);
                this.$finisher.accept(result.uri);
            } catch (Exception e) {
                Log.d(ScreenshotController.TAG, "Failed to store screenshot", e);
                this.$finisher.accept(null);
            }
        }
    }

    public static Unit $r8$lambda$gp6JhfydWoE6bvPTD9UquAKsz9Y(ScreenshotController screenshotController, UUID uuid, UserHandle userHandle, ScrollCaptureResponse scrollCaptureResponse) {
        Log.i(TAG, "Scroll capture response: " + scrollCaptureResponse);
        screenshotController.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_IMPRESSION, 0, scrollCaptureResponse.getPackageName());
        ScreenshotActionsController screenshotActionsController = screenshotController.actionsController;
        ScreenshotController$$ExternalSyntheticLambda1 screenshotController$$ExternalSyntheticLambda1 = new ScreenshotController$$ExternalSyntheticLambda1(1);
        screenshotController$$ExternalSyntheticLambda1.f$0 = screenshotController;
        screenshotController$$ExternalSyntheticLambda1.f$2 = userHandle;
        screenshotController$$ExternalSyntheticLambda1.f$1 = scrollCaptureResponse;
        VarHandle.storeStoreFence();
        screenshotActionsController.onScrollChipReady(uuid, screenshotController$$ExternalSyntheticLambda1);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$iLR_C0dxvOZ32xLpry0Te3WqytE(Uri uri, UserHandle userHandle, ScrollCaptureResponse scrollCaptureResponse, ScreenshotController screenshotController) {
        screenshotController.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_REQUESTED, 0, scrollCaptureResponse.getPackageName());
        Bitmap bitmapCaptureDisplay = screenshotController.imageCapture.captureDisplay(screenshotController.display.getDisplayId(), null);
        if (bitmapCaptureDisplay == null) {
            Log.e(TAG, "Failed to capture current screenshot for scroll transition!");
        } else {
            ScreenshotShelfViewProxy screenshotShelfViewProxy = screenshotController.viewProxy;
            boolean z = screenshotController.screenshotTakenInPortrait;
            ScreenshotController$onScrollButtonClicked$1 screenshotController$onScrollButtonClicked$1 = new ScreenshotController$onScrollButtonClicked$1();
            screenshotController$onScrollButtonClicked$1.this$0 = screenshotController;
            screenshotController$onScrollButtonClicked$1.$response = scrollCaptureResponse;
            screenshotController$onScrollButtonClicked$1.$owner = userHandle;
            screenshotController$onScrollButtonClicked$1.$originalBitmapUri = uri;
            VarHandle.storeStoreFence();
            screenshotShelfViewProxy.prepareScrollingTransition(scrollCaptureResponse, bitmapCaptureDisplay, z, screenshotController$onScrollButtonClicked$1);
        }
        return Unit.INSTANCE;
    }

    public ScreenshotController(Context context, ScreenshotWindow.Factory factory, ScreenshotShelfViewProxy.Factory factory2, ScreenshotNotificationsController.Factory factory3, ScreenshotActionsController.Factory factory4, ActionExecutor.Factory factory5, ScreenshotSoundController screenshotSoundController, UiEventLogger uiEventLogger, ImageExporter imageExporter, ImageCapture imageCapture, ScrollCaptureExecutor scrollCaptureExecutor, TimeoutHandler timeoutHandler, BroadcastSender broadcastSender, BroadcastDispatcher broadcastDispatcher, UserManager userManager, AssistContentRequester assistContentRequester, MessageContainerController messageContainerController, AnnouncementResolver announcementResolver, Executor executor, ActionIntentCreator actionIntentCreator, Display display) {
        this.screenshotSoundController = screenshotSoundController;
        this.uiEventLogger = uiEventLogger;
        this.imageExporter = imageExporter;
        this.imageCapture = imageCapture;
        this.scrollCaptureExecutor = scrollCaptureExecutor;
        this.screenshotHandler = timeoutHandler;
        this.broadcastSender = broadcastSender;
        this.broadcastDispatcher = broadcastDispatcher;
        this.userManager = userManager;
        this.assistContentRequester = assistContentRequester;
        this.messageContainerController = messageContainerController;
        this.announcementResolver = announcementResolver;
        this.mainExecutor = executor;
        this.actionIntentCreator = actionIntentCreator;
        this.display = display;
        this.notificationController = factory3.create(display.getDisplayId());
        InterestingConfigChanges interestingConfigChanges = new InterestingConfigChanges(-2147474556);
        this.configChanges = interestingConfigChanges;
        timeoutHandler.setDefaultTimeoutMillis(6000);
        ScreenshotWindow screenshotWindowCreate = factory.create(display);
        this.window = screenshotWindowCreate;
        this.context = screenshotWindowCreate.getContext();
        ScreenshotShelfViewProxy proxy = factory2.getProxy(screenshotWindowCreate, display.getDisplayId());
        this.viewProxy = proxy;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        timeoutHandler.setOnTimeoutRunnable(anonymousClass1);
        interestingConfigChanges.applyNewConfig(context.getResources());
        messageContainerController.setView(proxy.getView());
        ScreenshotController$reloadAssets$1 screenshotController$reloadAssets$1 = new ScreenshotController$reloadAssets$1();
        screenshotController$reloadAssets$1.this$0 = this;
        VarHandle.storeStoreFence();
        proxy.setCallbacks(screenshotController$reloadAssets$1);
        screenshotWindowCreate.setContentView(proxy.getView());
        Window window = screenshotWindowCreate.getWindow();
        ScreenshotController$$ExternalSyntheticLambda0 screenshotController$$ExternalSyntheticLambda0 = new ScreenshotController$$ExternalSyntheticLambda0();
        screenshotController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ActionExecutor actionExecutorCreate = factory5.create(window, proxy, screenshotController$$ExternalSyntheticLambda0);
        this.actionExecutor = actionExecutorCreate;
        this.actionsController = factory4.getController(actionExecutorCreate);
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.screenshot.ScreenshotController.3
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if ("com.android.systemui.COPY".equals(intent.getAction())) {
                    ScreenshotController.this.viewProxy.requestDismissal(ScreenshotEvent.SCREENSHOT_DISMISSED_OTHER);
                }
            }
        };
        this.copyBroadcastReceiver = broadcastReceiver;
        broadcastDispatcher.registerReceiver(broadcastReceiver, new IntentFilter("com.android.systemui.COPY"), null, null, 4, "com.android.systemui.permission.SELF");
    }

    public static final void access$executeBatchScrollCapture(Uri uri, UserHandle userHandle, ScrollCaptureResponse scrollCaptureResponse, ScreenshotController screenshotController) {
        ScrollCaptureExecutor scrollCaptureExecutor = screenshotController.scrollCaptureExecutor;
        ScreenshotController$executeBatchScrollCapture$1 screenshotController$executeBatchScrollCapture$1 = new ScreenshotController$executeBatchScrollCapture$1(0);
        screenshotController$executeBatchScrollCapture$1.this$0 = screenshotController;
        screenshotController$executeBatchScrollCapture$1.$owner = userHandle;
        screenshotController$executeBatchScrollCapture$1.$originalBitmapUri = uri;
        VarHandle.storeStoreFence();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = screenshotController;
        VarHandle.storeStoreFence();
        ScreenshotController$reloadAssets$1 screenshotController$reloadAssets$1 = new ScreenshotController$reloadAssets$1();
        screenshotController$reloadAssets$1.this$0 = screenshotController;
        VarHandle.storeStoreFence();
        scrollCaptureExecutor.executeBatchScrollCapture(scrollCaptureResponse, screenshotController$executeBatchScrollCapture$1, anonymousClass1, screenshotController$reloadAssets$1);
    }

    public static final void access$logScreenshotResultStatus(ScreenshotController screenshotController, Uri uri, UserHandle userHandle) {
        UiEventLogger uiEventLogger = screenshotController.uiEventLogger;
        if (uri == null) {
            uiEventLogger.log(ScreenshotEvent.SCREENSHOT_NOT_SAVED, 0, screenshotController.packageName);
            screenshotController.notificationController.notifyScreenshotError(R.string.screenshot_failed_to_save_text);
        } else {
            uiEventLogger.log(ScreenshotEvent.SCREENSHOT_SAVED, 0, screenshotController.packageName);
            if (screenshotController.userManager.isManagedProfile(userHandle.getIdentifier())) {
                screenshotController.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_SAVED_TO_WORK_PROFILE, 0, screenshotController.packageName);
            }
        }
    }

    public static final void access$requestScrollCapture(ScreenshotController screenshotController, UUID uuid, UserHandle userHandle) {
        ScrollCaptureExecutor scrollCaptureExecutor = screenshotController.scrollCaptureExecutor;
        int displayId = screenshotController.display.getDisplayId();
        IBinder windowToken = screenshotController.window.getWindowToken();
        ScreenshotController$$ExternalSyntheticLambda1 screenshotController$$ExternalSyntheticLambda1 = new ScreenshotController$$ExternalSyntheticLambda1(0);
        screenshotController$$ExternalSyntheticLambda1.f$0 = screenshotController;
        screenshotController$$ExternalSyntheticLambda1.f$1 = uuid;
        screenshotController$$ExternalSyntheticLambda1.f$2 = userHandle;
        VarHandle.storeStoreFence();
        scrollCaptureExecutor.requestScrollCapture(displayId, windowToken, screenshotController$$ExternalSyntheticLambda1);
    }

    public static final void access$startAnimation(ScreenshotController screenshotController, Rect rect, boolean z, RunnableC15643.AnonymousClass1 anonymousClass1) {
        Animator animator = screenshotController.screenshotAnimation;
        if (animator != null && animator.isRunning()) {
            animator.cancel();
        }
        Animator animatorCreateScreenshotDropInAnimation = screenshotController.viewProxy.createScreenshotDropInAnimation(rect, z);
        ScreenshotController$startAnimation$lambda$5$$inlined$doOnEnd$1 screenshotController$startAnimation$lambda$5$$inlined$doOnEnd$1 = new ScreenshotController$startAnimation$lambda$5$$inlined$doOnEnd$1();
        screenshotController$startAnimation$lambda$5$$inlined$doOnEnd$1.$onAnimationComplete$inlined = anonymousClass1;
        VarHandle.storeStoreFence();
        animatorCreateScreenshotDropInAnimation.addListener(screenshotController$startAnimation$lambda$5$$inlined$doOnEnd$1);
        ((ScreenshotSoundControllerImpl) screenshotController.screenshotSoundController).playScreenshotSoundAsync();
        animatorCreateScreenshotDropInAnimation.start();
        screenshotController.screenshotAnimation = animatorCreateScreenshotDropInAnimation;
    }

    private final Rect getFullScreenRect() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.display.getRealMetrics(displayMetrics);
        return new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public final void finishDismiss() throws RemoteException {
        Log.d(TAG, "finishDismiss");
        this.actionsController.endScreenshotSession();
        this.scrollCaptureExecutor.close();
        Iterator<T> it = this.currentRequestCallbacks.iterator();
        while (it.hasNext()) {
            Messenger messenger = ((TakeScreenshotService.RequestCallbackImpl) ((TakeScreenshotService.RequestCallback) it.next())).mReplyTo;
            int i = TakeScreenshotService.$r8$clinit;
            try {
                messenger.send(Message.obtain((Handler) null, 2));
            } catch (RemoteException e) {
                Log.d("Screenshot", "ignored remote exception", e);
            }
        }
        this.currentRequestCallbacks.clear();
        this.viewProxy.reset();
        removeWindow();
        this.screenshotHandler.removeMessages(2);
    }

    @Override // com.android.systemui.screenshot.InteractiveScreenshotHandler
    public Display getDisplay() {
        return this.display;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ae  */
    /* JADX WARN: Type inference failed for: r13v21, types: [T, android.graphics.Rect] */
    @Override // com.android.systemui.screenshot.InteractiveScreenshotHandler, com.android.systemui.screenshot.ScreenshotHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleScreenshot(com.android.systemui.screenshot.ScreenshotData r11, java.util.function.Consumer<android.net.Uri> r12, com.android.systemui.screenshot.TakeScreenshotService.RequestCallback r13) throws android.os.RemoteException {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ScreenshotController.handleScreenshot(com.android.systemui.screenshot.ScreenshotData, java.util.function.Consumer, com.android.systemui.screenshot.TakeScreenshotService$RequestCallback):void");
    }

    public final boolean isPendingSharedTransition() {
        return this.actionExecutor.isPendingSharedTransition;
    }

    public final void onDestroy() {
        removeWindow();
        ((ScreenshotSoundControllerImpl) this.screenshotSoundController).releaseScreenshotSoundAsync();
        this.broadcastDispatcher.unregisterReceiver(this.copyBroadcastReceiver);
        this.context.release();
        this.bgExecutor.shutdown();
        this.screenshotHandler.removeMessages(2);
    }

    public final void removeWindow() {
        this.window.removeWindow();
        this.viewProxy.stopInputListening();
    }

    @Override // com.android.systemui.screenshot.InteractiveScreenshotHandler
    public void requestDismissal(ScreenshotEvent screenshotEvent) {
        this.viewProxy.requestDismissal(screenshotEvent);
    }

    public final void saveScreenshotInBackground(ScreenshotData screenshotData, UUID uuid, Consumer consumer, Consumer consumer2) {
        ImageExporter imageExporter = this.imageExporter;
        ExecutorService executorService = this.bgExecutor;
        Bitmap bitmap = screenshotData.getBitmap();
        UserHandle userHandle = screenshotData.getUserHandle();
        int displayId = this.display.getDisplayId();
        Uri customSaveUri = screenshotData.getCustomSaveUri();
        imageExporter.getClass();
        ZonedDateTime zonedDateTimeNow = ZonedDateTime.now(ZoneId.systemDefault());
        ContentResolver contentResolver = imageExporter.mResolver;
        Bitmap.CompressFormat compressFormat = imageExporter.mCompressFormat;
        ImageExporter.Task task = new ImageExporter.Task(contentResolver, uuid, bitmap, zonedDateTimeNow, compressFormat, imageExporter.mQuality, userHandle, ImageExporter.createFilename(zonedDateTimeNow, compressFormat, displayId), customSaveUri);
        ImageExporter$$ExternalSyntheticLambda0 imageExporter$$ExternalSyntheticLambda0 = new ImageExporter$$ExternalSyntheticLambda0();
        imageExporter$$ExternalSyntheticLambda0.f$0 = executorService;
        imageExporter$$ExternalSyntheticLambda0.f$1 = task;
        VarHandle.storeStoreFence();
        CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(imageExporter$$ExternalSyntheticLambda0);
        RunnableC15651 runnableC15651 = new RunnableC15651();
        runnableC15651.$future = future;
        runnableC15651.$screenshot = screenshotData;
        runnableC15651.this$0 = this;
        runnableC15651.$onResult = consumer2;
        runnableC15651.$finisher = consumer;
        VarHandle.storeStoreFence();
        future.delegate.addListener(this.mainExecutor, runnableC15651);
    }
}
