package com.android.systemui.screenshot;

import android.app.ActivityOptions;
import android.app.BroadcastOptions;
import android.app.ExitTransitionCoordinator;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.PersistableBundle;
import android.os.UserHandle;
import android.util.Log;
import android.util.Pair;
import android.view.Window;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.clipboardoverlay.ClipboardOverlaySuppressionControllerImpl;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.user.utils.UserScopedService;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ActionExecutor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ActionExecutor";
    private final CoroutineScope applicationScope;
    private final UserScopedService clipboardManager;
    private final Context context;
    private final Function0 finishDismiss;
    private final ActionIntentExecutor intentExecutor;
    public boolean isPendingSharedTransition;
    private final UserRepository userRepository;
    private final ScreenshotShelfViewProxy viewProxy;
    private final Window window;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        ActionExecutor create(Window window, ScreenshotShelfViewProxy screenshotShelfViewProxy, Function0 function0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ActionExecutor$startSharedTransition$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Intent $intent;
        final /* synthetic */ boolean $overrideTransition;
        final /* synthetic */ UserHandle $user;
        final /* synthetic */ Pair<ActivityOptions, ExitTransitionCoordinator> $windowTransition;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Intent intent, UserHandle userHandle, boolean z, Pair pair, Continuation continuation) {
            super(2, continuation);
            this.$intent = intent;
            this.$user = userHandle;
            this.$overrideTransition = z;
            this.$windowTransition = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ActionExecutor.this.new AnonymousClass1(this.$intent, this.$user, this.$overrideTransition, this.$windowTransition, continuation);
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
                ActionIntentExecutor actionIntentExecutor = ActionExecutor.this.intentExecutor;
                Intent intent = this.$intent;
                UserHandle userHandle = this.$user;
                boolean z = this.$overrideTransition;
                Pair<ActivityOptions, ExitTransitionCoordinator> pair = this.$windowTransition;
                ActivityOptions activityOptions = (ActivityOptions) pair.first;
                ExitTransitionCoordinator exitTransitionCoordinator = (ExitTransitionCoordinator) pair.second;
                this.label = 1;
                if (actionIntentExecutor.launchIntent(intent, userHandle, z, activityOptions, exitTransitionCoordinator, this) == coroutine_suspended) {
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

    public ActionExecutor(Context context, ActionIntentExecutor actionIntentExecutor, UserRepository userRepository, UserScopedService userScopedService, CoroutineScope coroutineScope, Window window, ScreenshotShelfViewProxy screenshotShelfViewProxy, Function0 function0) {
        this.context = context;
        this.intentExecutor = actionIntentExecutor;
        this.userRepository = userRepository;
        this.clipboardManager = userScopedService;
        this.applicationScope = coroutineScope;
        this.window = window;
        this.viewProxy = screenshotShelfViewProxy;
        this.finishDismiss = function0;
    }

    private final UserHandle getCurrentUserHandle() {
        return this.userRepository.getSelectedUserInfo().getUserHandle();
    }

    public final void copyScreenshotToClipboard(Uri uri) {
        ClipData clipDataNewUri = ClipData.newUri(this.context.getContentResolver(), "Screenshot", uri);
        ClipDescription description = clipDataNewUri.getDescription();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putBoolean(ClipboardOverlaySuppressionControllerImpl.EXTRA_SUPPRESS_OVERLAY, true);
        description.setExtras(persistableBundle);
        ((ClipboardManager) this.clipboardManager.forUser(getCurrentUserHandle())).setPrimaryClip(clipDataNewUri);
        this.viewProxy.requestDismissal(null);
    }

    public final Function0 getFinishDismiss() {
        return this.finishDismiss;
    }

    public final ScreenshotShelfViewProxy getViewProxy() {
        return this.viewProxy;
    }

    public final Window getWindow() {
        return this.window;
    }

    public final void sendPendingIntent(PendingIntent pendingIntent) throws PendingIntent.CanceledException {
        try {
            BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
            broadcastOptionsMakeBasic.setInteractive(true);
            broadcastOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            pendingIntent.send(broadcastOptionsMakeBasic.toBundle());
            this.viewProxy.requestDismissal(null);
        } catch (PendingIntent.CanceledException e) {
            Log.e(TAG, "Intent cancelled", e);
        }
    }

    public final void startSharedTransition(Intent intent, UserHandle userHandle, boolean z) {
        this.isPendingSharedTransition = true;
        this.viewProxy.fadeForSharedTransition();
        ActionExecutor$createWindowTransition$callbacks$1 actionExecutor$createWindowTransition$callbacks$1 = new ActionExecutor$createWindowTransition$callbacks$1();
        actionExecutor$createWindowTransition$callbacks$1.this$0 = this;
        VarHandle.storeStoreFence();
        Pair pairStartSharedElementAnimation = ActivityOptions.startSharedElementAnimation(this.window, actionExecutor$createWindowTransition$callbacks$1, null, new Pair[]{Pair.create(this.viewProxy.getScreenshotPreview(), "screenshot_preview_image")});
        ((ActivityOptions) pairStartSharedElementAnimation.first).setLaunchDisplayId(this.window.getContext().getDisplayId());
        CoroutineTracingKt.launchTraced$default(this.applicationScope, "ActionExecutor#launchIntentAsync", null, null, new AnonymousClass1(intent, userHandle, z, pairStartSharedElementAnimation, null), 6);
    }
}
