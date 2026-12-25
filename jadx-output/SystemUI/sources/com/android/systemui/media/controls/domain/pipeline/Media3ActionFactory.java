package com.android.systemui.media.controls.domain.pipeline;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.util.Log;
import androidx.media3.session.CommandButton;
import androidx.media3.session.MediaController;
import androidx.media3.session.SessionCommand;
import androidx.media3.session.SessionResult;
import androidx.media3.session.SessionToken;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.graphics.ImageLoader;
import com.android.systemui.media.controls.shared.MediaControlDrawables;
import com.android.systemui.media.controls.shared.MediaLogger;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.util.MediaControllerFactory;
import com.android.systemui.media.controls.util.SessionTokenFactory;
import com.android.systemui.util.concurrency.Execution;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.Futures;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class Media3ActionFactory {
    private final CoroutineScope bgScope;
    private final Context context;
    private final MediaControllerFactory controllerFactory;
    private final Execution execution;
    private final Handler handler;
    private final ImageLoader imageLoader;
    private final MediaLogger logger;
    private final Looper looper;
    private final SessionTokenFactory tokenFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.Media3ActionFactory$createActionsFromSession$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Media3ActionFactory.this.createActionsFromSession(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.Media3ActionFactory$executeAction$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14431 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $command;
        final /* synthetic */ CommandButton $customAction;
        final /* synthetic */ String $packageName;
        final /* synthetic */ SessionToken $token;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.media.controls.domain.pipeline.Media3ActionFactory$executeAction$1$1, reason: invalid class name and collision with other inner class name */
        public final class RunnableC03171 implements Runnable {
            public /* synthetic */ int $command;
            public /* synthetic */ MediaController $controller;
            public /* synthetic */ CommandButton $customAction;
            public /* synthetic */ String $packageName;
            public /* synthetic */ Media3ActionFactory this$0;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    int i = this.$command;
                    if (i == -1) {
                        CommandButton commandButton = this.$customAction;
                        if ((commandButton != null ? commandButton.sessionCommand : null) != null) {
                            SessionCommand sessionCommand = commandButton.sessionCommand;
                            sessionCommand.getClass();
                            if (this.$controller.getAvailableSessionCommands().commands.contains(sessionCommand)) {
                                MediaController mediaController = this.$controller;
                                Bundle bundle = this.$customAction.extras;
                                MediaController.MediaControllerImpl mediaControllerImpl = mediaController.impl;
                                mediaController.verifyApplicationThread();
                                Preconditions.checkArgument(sessionCommand.commandCode == 0, "command must be a custom command");
                                (mediaControllerImpl.isConnected() ? mediaControllerImpl.sendCustomCommand(sessionCommand, bundle) : Futures.immediateFuture(new SessionResult(-100))).getClass();
                            } else {
                                this.this$0.logger.logMedia3UnsupportedCommand(sessionCommand + ", action " + this.$customAction);
                            }
                        } else {
                            this.this$0.logger.logMedia3UnsupportedCommand(this.$command + ", action " + this.$customAction);
                        }
                    } else if (i != 1) {
                        switch (i) {
                            case 6:
                                MediaController mediaController2 = this.$controller;
                                mediaController2.verifyApplicationThread();
                                MediaController.MediaControllerImpl mediaControllerImpl2 = mediaController2.impl;
                                if (!mediaControllerImpl2.isConnected()) {
                                    Log.w("MediaController", "The controller is not connected. Ignoring seekToPreviousMediaItem().");
                                    break;
                                } else {
                                    mediaControllerImpl2.seekToPreviousMediaItem();
                                    break;
                                }
                            case 7:
                                MediaController mediaController3 = this.$controller;
                                mediaController3.verifyApplicationThread();
                                MediaController.MediaControllerImpl mediaControllerImpl3 = mediaController3.impl;
                                if (!mediaControllerImpl3.isConnected()) {
                                    Log.w("MediaController", "The controller is not connected. Ignoring seekToPrevious().");
                                    break;
                                } else {
                                    mediaControllerImpl3.seekToPrevious();
                                    break;
                                }
                            case 8:
                                MediaController mediaController4 = this.$controller;
                                mediaController4.verifyApplicationThread();
                                MediaController.MediaControllerImpl mediaControllerImpl4 = mediaController4.impl;
                                if (!mediaControllerImpl4.isConnected()) {
                                    Log.w("MediaController", "The controller is not connected. Ignoring seekToNextMediaItem().");
                                    break;
                                } else {
                                    mediaControllerImpl4.seekToNextMediaItem();
                                    break;
                                }
                            case 9:
                                MediaController mediaController5 = this.$controller;
                                mediaController5.verifyApplicationThread();
                                MediaController.MediaControllerImpl mediaControllerImpl5 = mediaController5.impl;
                                if (!mediaControllerImpl5.isConnected()) {
                                    Log.w("MediaController", "The controller is not connected. Ignoring seekToNext().");
                                    break;
                                } else {
                                    mediaControllerImpl5.seekToNext();
                                    break;
                                }
                            default:
                                this.this$0.logger.logMedia3UnsupportedCommand(String.valueOf(this.$command));
                                break;
                        }
                    } else {
                        MediaController mediaController6 = this.$controller;
                        mediaController6.verifyApplicationThread();
                        MediaController.MediaControllerImpl mediaControllerImpl6 = mediaController6.impl;
                        if (mediaControllerImpl6.isConnected() && mediaControllerImpl6.isPlaying()) {
                            z = true;
                        }
                        MediaController mediaController7 = this.$controller;
                        MediaController.MediaControllerImpl mediaControllerImpl7 = mediaController7.impl;
                        if (z) {
                            mediaController7.verifyApplicationThread();
                            if (mediaControllerImpl7.isConnected()) {
                                mediaControllerImpl7.pause();
                            } else {
                                Log.w("MediaController", "The controller is not connected. Ignoring pause().");
                            }
                        } else {
                            mediaController7.verifyApplicationThread();
                            if (mediaControllerImpl7.isConnected()) {
                                mediaControllerImpl7.play();
                            } else {
                                Log.w("MediaController", "The controller is not connected. Ignoring play().");
                            }
                        }
                    }
                    Media3ActionFactoryKt.access$tryRelease(this.$controller, this.$packageName, this.this$0.logger);
                } catch (Throwable th) {
                    Media3ActionFactoryKt.access$tryRelease(this.$controller, this.$packageName, this.this$0.logger);
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14431(SessionToken sessionToken, String str, int i, CommandButton commandButton, Continuation continuation) {
            super(2, continuation);
            this.$token = sessionToken;
            this.$packageName = str;
            this.$command = i;
            this.$customAction = commandButton;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return Media3ActionFactory.this.new C14431(this.$token, this.$packageName, this.$command, this.$customAction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14431) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaControllerFactory mediaControllerFactory = Media3ActionFactory.this.controllerFactory;
                SessionToken sessionToken = this.$token;
                Looper looper = Media3ActionFactory.this.looper;
                this.label = 1;
                obj = mediaControllerFactory.create(sessionToken, looper, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            MediaController mediaController = (MediaController) obj;
            Media3ActionFactory media3ActionFactory = Media3ActionFactory.this;
            if (mediaController == null) {
                media3ActionFactory.logger.logCreateFailed(this.$packageName, "executeAction");
                return Unit.INSTANCE;
            }
            Handler handler = media3ActionFactory.handler;
            int i2 = this.$command;
            CommandButton commandButton = this.$customAction;
            Media3ActionFactory media3ActionFactory2 = Media3ActionFactory.this;
            String str = this.$packageName;
            RunnableC03171 runnableC03171 = new RunnableC03171();
            runnableC03171.$command = i2;
            runnableC03171.$controller = mediaController;
            runnableC03171.$customAction = commandButton;
            runnableC03171.this$0 = media3ActionFactory2;
            runnableC03171.$packageName = str;
            VarHandle.storeStoreFence();
            handler.post(runnableC03171);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.Media3ActionFactory$getStandardAction$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class RunnableC14441 implements Runnable {
        public /* synthetic */ String $packageName;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SessionToken $token;
        public /* synthetic */ Media3ActionFactory this$0;

        public /* synthetic */ RunnableC14441(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.executeAction(this.$packageName, this.$token, 1, null);
                    break;
                default:
                    this.this$0.executeAction(this.$packageName, this.$token, 1, null);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.Media3ActionFactory$getStandardAction$3, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ int $command;
        public /* synthetic */ String $packageName;
        public /* synthetic */ SessionToken $token;
        public /* synthetic */ Media3ActionFactory this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.executeAction(this.$packageName, this.$token, this.$command, null);
        }
    }

    public static MediaAction $r8$lambda$fSlvv6KUYuxPKqCphImJxKT1cYY(Media3ActionFactory media3ActionFactory, String str, SessionToken sessionToken, CommandButton commandButton) throws Resources.NotFoundException {
        commandButton.getClass();
        int dimensionPixelSize = media3ActionFactory.context.getResources().getDimensionPixelSize(R.dimen.min_clickable_item_size);
        int i = commandButton.iconResId;
        Drawable drawable = null;
        if (i != 0) {
            drawable = (Drawable) CoroutineTracingKt.runBlockingTraced$default(null, new Media3ActionFactory$getIconForActionBlocking$1(media3ActionFactory, new ImageLoader.Res(i, media3ActionFactory.context.createPackageContext(str, 0)), dimensionPixelSize, null), 3);
        } else {
            Uri uri = commandButton.iconUri;
            if (uri != null) {
                drawable = (Drawable) CoroutineTracingKt.runBlockingTraced$default(null, new Media3ActionFactory$getIconForActionBlocking$2(media3ActionFactory, new ImageLoader.Uri(uri), dimensionPixelSize, null), 3);
            }
        }
        Drawable drawable2 = drawable;
        Media3ActionFactory$getCustomActionBlocking$1 media3ActionFactory$getCustomActionBlocking$1 = new Media3ActionFactory$getCustomActionBlocking$1();
        media3ActionFactory$getCustomActionBlocking$1.this$0 = media3ActionFactory;
        media3ActionFactory$getCustomActionBlocking$1.$packageName = str;
        media3ActionFactory$getCustomActionBlocking$1.$token = sessionToken;
        media3ActionFactory$getCustomActionBlocking$1.$customAction = commandButton;
        VarHandle.storeStoreFence();
        return new MediaAction(drawable2, media3ActionFactory$getCustomActionBlocking$1, commandButton.displayName, null, null, null, 48);
    }

    public Media3ActionFactory(Context context, ImageLoader imageLoader, MediaControllerFactory mediaControllerFactory, SessionTokenFactory sessionTokenFactory, MediaLogger mediaLogger, Looper looper, Handler handler, CoroutineScope coroutineScope, Execution execution) {
        this.context = context;
        this.imageLoader = imageLoader;
        this.controllerFactory = mediaControllerFactory;
        this.tokenFactory = sessionTokenFactory;
        this.logger = mediaLogger;
        this.looper = looper;
        this.handler = handler;
        this.bgScope = coroutineScope;
        this.execution = execution;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.systemui.media.controls.shared.model.MediaButton access$getMedia3Actions(com.android.systemui.media.controls.domain.pipeline.Media3ActionFactory r17, java.lang.String r18, androidx.media3.session.MediaController r19, androidx.media3.session.SessionToken r20, kotlin.coroutines.jvm.internal.ContinuationImpl r21) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.Media3ActionFactory.access$getMedia3Actions(com.android.systemui.media.controls.domain.pipeline.Media3ActionFactory, java.lang.String, androidx.media3.session.MediaController, androidx.media3.session.SessionToken, kotlin.coroutines.jvm.internal.ContinuationImpl):com.android.systemui.media.controls.shared.model.MediaButton");
    }

    public static final MediaAction getMedia3Actions$nextCustomAction(Iterator it) {
        if (it.hasNext()) {
            return (MediaAction) it.next();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00fc, code lost:
    
        if (r0 == r8) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createActionsFromSession(java.lang.String r15, android.media.session.MediaSession.Token r16, kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.Media3ActionFactory.createActionsFromSession(java.lang.String, android.media.session.MediaSession$Token, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void executeAction(String str, SessionToken sessionToken, int i, CommandButton commandButton) {
        BuildersKt.launch$default(this.bgScope, null, null, new C14431(sessionToken, str, i, commandButton, null), 3);
    }

    public final Context getContext() {
        return this.context;
    }

    public final MediaAction getStandardAction(String str, MediaController mediaController, SessionToken sessionToken, int... iArr) {
        Drawable prevIcon;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            String string = null;
            if (i2 >= length) {
                return null;
            }
            int i3 = iArr[i2];
            if (mediaController.getAvailableCommands().contains(i3)) {
                int i4 = 1;
                if (i3 == 1) {
                    mediaController.verifyApplicationThread();
                    MediaController.MediaControllerImpl mediaControllerImpl = mediaController.impl;
                    boolean z = mediaControllerImpl.isConnected() && mediaControllerImpl.isPlaying();
                    Context context = this.context;
                    if (z) {
                        Drawable drawable = context.getDrawable(R.drawable.ic_media_pause_button);
                        RunnableC14441 runnableC14441 = new RunnableC14441(i4);
                        runnableC14441.this$0 = this;
                        runnableC14441.$packageName = str;
                        runnableC14441.$token = sessionToken;
                        VarHandle.storeStoreFence();
                        return new MediaAction(drawable, runnableC14441, this.context.getString(R.string.controls_media_button_pause), this.context.getDrawable(R.drawable.ic_media_pause_button_container), null, null, 48);
                    }
                    Drawable drawable2 = context.getDrawable(R.drawable.ic_media_play_button);
                    RunnableC14441 runnableC144412 = new RunnableC14441(i);
                    runnableC144412.this$0 = this;
                    runnableC144412.$packageName = str;
                    runnableC144412.$token = sessionToken;
                    VarHandle.storeStoreFence();
                    return new MediaAction(drawable2, runnableC144412, this.context.getString(R.string.controls_media_button_play), this.context.getDrawable(R.drawable.ic_media_play_button_container), null, null, 48);
                }
                switch (i3) {
                    case 6:
                        prevIcon = MediaControlDrawables.INSTANCE.getPrevIcon(this.context);
                        break;
                    case 7:
                        prevIcon = MediaControlDrawables.INSTANCE.getPrevIcon(this.context);
                        break;
                    case 8:
                        prevIcon = MediaControlDrawables.INSTANCE.getNextIcon(this.context);
                        break;
                    case 9:
                        prevIcon = MediaControlDrawables.INSTANCE.getNextIcon(this.context);
                        break;
                    default:
                        WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i3, "Unknown icon for ", "Media3ActionFactory");
                        prevIcon = null;
                        break;
                }
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.this$0 = this;
                anonymousClass3.$packageName = str;
                anonymousClass3.$token = sessionToken;
                anonymousClass3.$command = i3;
                VarHandle.storeStoreFence();
                switch (i3) {
                    case 6:
                        string = this.context.getString(R.string.controls_media_button_prev);
                        break;
                    case 7:
                        string = this.context.getString(R.string.controls_media_button_prev);
                        break;
                    case 8:
                        string = this.context.getString(R.string.controls_media_button_next);
                        break;
                    case 9:
                        string = this.context.getString(R.string.controls_media_button_next);
                        break;
                    default:
                        WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i3, "Unknown content description for ", "Media3ActionFactory");
                        break;
                }
                return new MediaAction(prevIcon, anonymousClass3, string, null, null, null, 48);
            }
            i2++;
        }
    }
}
