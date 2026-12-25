package com.oplus.systemui.media.seedling.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.media.MediaDataExtKt;
import com.android.systemui.media.controls.models.player.OplusMediaActionEx;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.dialog.MediaOutputDialogManager;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.plugins.ActivityStarter;
import com.oplus.systemui.media.controls.ui.MediaActionBinderKt;
import com.oplus.systemui.media.controls.ui.OplusMediaActions;
import com.oplus.systemui.media.seedling.OplusSeedlingMediaDataCombineLatest;
import com.oplus.systemui.media.seedling.client.loader.album.IAlbumLoader;
import com.oplus.systemui.media.seedling.client.loader.appicon.IAppIconLoader;
import com.oplus.systemui.media.seedling.utils.FileUtil;
import com.oplus.systemui.media.seedling.utils.HandlerExtKt;
import com.oplus.systemui.media.seedling.utils.StatisticsManager;
import com.oplus.systemui.seedlingservice.R;
import com.oplus.systemui.seedlingservice.mediaControl.LyricData;
import com.oplus.systemui.seedlingservice.mediaControl.MediaAction;
import com.oplus.systemui.seedlingservice.mediaControl.MediaActionRunnable;
import com.oplus.systemui.seedlingservice.mediaControl.MediaButton;
import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;
import com.oplus.systemui.seedlingservice.utils.UriExtKt;
import com.oplus.wrapper.os.UserHandle;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class AbsMediaClient {
    public static final Companion Companion = new Companion();
    private static final String ROTATE_LEFT = "rotate-l";
    private static final String ROTATE_RIGHT = "rotate-r";
    private static final String TAG = "AbsMediaClient";
    private final ActivityStarter activityStarter;
    private final IAlbumLoader albumLoader;
    private final IAppIconLoader appIconLoader;
    private final Handler bgHandler;
    private MediaSession.Token cacheToken;
    private MediaDeviceData cachedDevice;
    private OplusMediaActions cachedMediaActions;
    private final Context context;
    public int custom0Count;
    public int custom1Count;
    public int deviceCount;
    public volatile boolean isDestroyed;
    private AtomicBoolean isFirstDispatch;
    public boolean isFirstInit;
    public int lastArtworkBitmapIdentity;
    private final Runnable loadArtworkAndUpdateTask;
    private final Handler mainHandler;
    private volatile MediaController mediaController;
    private final MediaController.Callback mediaControllerCallback = new MediaController.Callback() { // from class: com.oplus.systemui.media.seedling.client.AbsMediaClient$mediaControllerCallback$1
        @Override // android.media.session.MediaController.Callback
        public final void onPlaybackStateChanged(PlaybackState playbackState) {
            if (this.this$0.isDestroyed) {
                return;
            }
            HandlerExtKt.runTaskDelayed(this.this$0.getMainHandler(), this.this$0.getPlaybackStateChangedTask(), this.this$0.isFirstDispatch.compareAndSet(true, false) ? 0L : 50L);
        }
    };
    private SeedlingMediaData mediaData;
    private final OplusSeedlingMediaDataCombineLatest mediaDataCombineLatest;
    public int nextCount;
    private final MediaOutputDialogManager outputDialogFactory;
    public int playOrPauseCount;
    private final Runnable playbackStateChangedTask;
    public int preCount;
    private final CoroutineDispatcher seedlingBgDispatcher;
    private final CoroutineScope seedlingBgScope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.client.AbsMediaClient$generateIconMaps$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbsMediaClient.this.generateIconMaps(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.client.AbsMediaClient$getIconUri$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20921 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C20921(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbsMediaClient.this.getIconUri(null, null, 0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.client.AbsMediaClient$onDestroy$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public final class RunnableC20931 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ AbsMediaClient this$0;

        public /* synthetic */ RunnableC20931(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Boolean bool = null;
            switch (this.$r8$classId) {
                case 0:
                    MediaController mediaController = this.this$0.getMediaController();
                    this.this$0.setMediaController(null);
                    if (mediaController != null) {
                        mediaController.unregisterCallback(this.this$0.getMediaControllerCallback());
                        break;
                    }
                    break;
                case 1:
                    AbsMediaClient absMediaClient = this.this$0;
                    if (!absMediaClient.isDestroyed) {
                        OplusNotificationLogger.logMediaSeedling(AbsMediaClient.TAG, "loadArtworkAndUpdate start");
                        Triple<Object, Object, Boolean> tripleLoad = absMediaClient.getAlbumLoader().load(absMediaClient.getMediaData().getPackageName(), absMediaClient.getMediaData().getPlayerId(), absMediaClient.getMediaData());
                        Object objComponent1 = tripleLoad.component1();
                        Object objComponent2 = tripleLoad.component2();
                        boolean zBooleanValue = ((Boolean) tripleLoad.component3()).booleanValue();
                        if (objComponent1 != null) {
                            bool = Boolean.TRUE;
                        } else if (zBooleanValue) {
                            bool = Boolean.FALSE;
                        }
                        if (bool != null) {
                            boolean zBooleanValue2 = bool.booleanValue();
                            Handler mainHandler = absMediaClient.getMainHandler();
                            AbsMediaClient$loadArtworkAndUpdate$1$1 absMediaClient$loadArtworkAndUpdate$1$1 = new AbsMediaClient$loadArtworkAndUpdate$1$1();
                            absMediaClient$loadArtworkAndUpdate$1$1.this$0 = absMediaClient;
                            absMediaClient$loadArtworkAndUpdate$1$1.$artworkUri = objComponent1;
                            absMediaClient$loadArtworkAndUpdate$1$1.$albumBgColor = objComponent2;
                            absMediaClient$loadArtworkAndUpdate$1$1.$it = zBooleanValue2;
                            VarHandle.storeStoreFence();
                            mainHandler.post(absMediaClient$loadArtworkAndUpdate$1$1);
                            break;
                        }
                    }
                    break;
                default:
                    if (!this.this$0.isDestroyed) {
                        AbsMediaClient absMediaClient2 = this.this$0;
                        MediaController mediaController2 = absMediaClient2.getMediaController();
                        absMediaClient2.updatePositionByPlaybackState(mediaController2 != null ? mediaController2.getPlaybackState() : null, true);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.client.AbsMediaClient$onMediaDataLoaded$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class CallableC20941 implements Callable {
        public /* synthetic */ Object $data;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ CallableC20941(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.concurrent.Callable
        public final Object call() {
            switch (this.$r8$classId) {
                case 0:
                    return "seedling lyric: " + ((MediaData) this.$data).getMediaDataEx().getLyricData();
                default:
                    return FileProvider$$ExternalSyntheticOutline0.m("handleBgMediaDataLoaded failed: ", ((Throwable) this.$data).getMessage());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.client.AbsMediaClient$onMediaDataLoaded$2, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ MediaData $data;
        final /* synthetic */ long $newDuration;
        final /* synthetic */ MediaSession.Token $newToken;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ AbsMediaClient this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, MediaSession.Token token, MediaData mediaData, AbsMediaClient absMediaClient, Continuation continuation) {
            super(2, continuation);
            this.this$0 = absMediaClient;
            this.$data = mediaData;
            this.$newToken = token;
            this.$newDuration = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AbsMediaClient absMediaClient = this.this$0;
            MediaData mediaData = this.$data;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$newDuration, this.$newToken, mediaData, absMediaClient, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM10817constructorimpl;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AbsMediaClient absMediaClient = this.this$0;
                    MediaData mediaData = this.$data;
                    MediaSession.Token token = this.$newToken;
                    long j = this.$newDuration;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.I$0 = 0;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(absMediaClient.getSeedlingBgDispatcher(), new AbsMediaClient$handleBgMediaDataLoaded$2(j, token, mediaData, absMediaClient, null), this);
                    if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objWithContext = Unit.INSTANCE;
                    }
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                CallableC20941 callableC20941 = new CallableC20941(i2);
                callableC20941.$data = thM10818exceptionOrNullimpl;
                VarHandle.storeStoreFence();
                OplusNotificationLogger.logMediaSeedlingDebug(AbsMediaClient.TAG, callableC20941);
                thM10818exceptionOrNullimpl.printStackTrace();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.client.AbsMediaClient$setMediaDeviceIcon$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C20951 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C20951(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbsMediaClient.this.setMediaDeviceIcon(this);
        }
    }

    public AbsMediaClient(Context context, SeedlingMediaData seedlingMediaData, ActivityStarter activityStarter, MediaOutputDialogManager mediaOutputDialogManager, OplusSeedlingMediaDataCombineLatest oplusSeedlingMediaDataCombineLatest, IAppIconLoader iAppIconLoader, IAlbumLoader iAlbumLoader, Handler handler, Handler handler2, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
        this.context = context;
        this.mediaData = seedlingMediaData;
        this.activityStarter = activityStarter;
        this.outputDialogFactory = mediaOutputDialogManager;
        this.mediaDataCombineLatest = oplusSeedlingMediaDataCombineLatest;
        this.appIconLoader = iAppIconLoader;
        this.albumLoader = iAlbumLoader;
        this.mainHandler = handler;
        this.bgHandler = handler2;
        this.seedlingBgDispatcher = coroutineDispatcher;
        this.seedlingBgScope = coroutineScope;
        RunnableC20931 runnableC20931 = new RunnableC20931(2);
        runnableC20931.this$0 = this;
        VarHandle.storeStoreFence();
        this.playbackStateChangedTask = runnableC20931;
        this.isFirstDispatch = new AtomicBoolean(true);
        RunnableC20931 runnableC209312 = new RunnableC20931(1);
        runnableC209312.this$0 = this;
        VarHandle.storeStoreFence();
        this.loadArtworkAndUpdateTask = runnableC209312;
    }

    public static final void access$bindMediaController(AbsMediaClient absMediaClient, MediaSession.Token token) {
        if (absMediaClient.getMediaData().isSpotifyWhichSupportsOplusMediaController() || Intrinsics.areEqual(absMediaClient.getCacheToken(), token)) {
            return;
        }
        OplusNotificationLogger.logMediaSeedling(TAG, "bindMediaController cacheToken: " + absMediaClient.getCacheToken() + " token: " + token);
        absMediaClient.setCacheToken(token);
        MediaController mediaController = absMediaClient.mediaController;
        if (mediaController != null) {
            mediaController.unregisterCallback(absMediaClient.mediaControllerCallback);
        }
        absMediaClient.mediaController = token != null ? new MediaController(absMediaClient.getContext(), token) : null;
        MediaController mediaController2 = absMediaClient.mediaController;
        if (mediaController2 != null) {
            mediaController2.registerCallback(absMediaClient.mediaControllerCallback);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$bindSeedlingMediaActionButtons(com.oplus.systemui.media.seedling.client.AbsMediaClient r16, com.android.systemui.media.controls.shared.model.MediaData r17, kotlin.coroutines.jvm.internal.ContinuationImpl r18) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.seedling.client.AbsMediaClient.access$bindSeedlingMediaActionButtons(com.oplus.systemui.media.seedling.client.AbsMediaClient, com.android.systemui.media.controls.shared.model.MediaData, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static HashMap createMapFromUri(Pair pair) {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("Default", new Pair(null, pair.getFirst())), TuplesKt.to(MediaAction.ICON_SECOND_HOME, new Pair(null, pair.getSecond())));
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.oplus.systemui.media.seedling.client.AbsMediaClient$createMediaActionRunnable$1] */
    public static AbsMediaClient$createMediaActionRunnable$1 createMediaActionRunnable$default(final AbsMediaClient absMediaClient, final String str, final Runnable runnable, final Integer num, String str2, int i) {
        final boolean z = (i & 8) == 0;
        final boolean z2 = (i & 16) == 0;
        if ((i & 32) != 0) {
            str2 = "";
        }
        final String str3 = str2;
        return new MediaActionRunnable() { // from class: com.oplus.systemui.media.seedling.client.AbsMediaClient$createMediaActionRunnable$1
            @Override // java.lang.Runnable
            public final void run() {
                OplusNotificationLogger.logMediaSeedling("AbsMediaClient", "click " + str + ", runnable=" + runnable);
                runnable.run();
                if (z) {
                    absMediaClient.getMediaDataCombineLatest().tempSuppressMediaListSort();
                }
                if (z || z2) {
                    absMediaClient.tempSuppressSeekBarUpdate();
                }
                absMediaClient.getMediaData().setAlbumRotationDirection(str3);
                Integer num2 = num;
                if (num2 != null) {
                    StatisticsManager.Companion.getInstance().doUpload(num2.intValue(), getCardEntrance(), StatisticsManager.UPLOAD_VALUE_DEFAULT, StatisticsManager.EVENT_ID_MEDIA_ACTION);
                }
            }
        };
    }

    public static /* synthetic */ void getMediaControllerCallback$annotations() {
    }

    public static boolean isUriNullInMap(Map map) {
        Pair pair = (Pair) map.get("Default");
        return (pair != null ? (Uri) pair.getSecond() : null) == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @android.annotation.SuppressLint({"UseCompatLoadingForDrawables"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setMediaDeviceIcon(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.oplus.systemui.media.seedling.client.AbsMediaClient.C20951
            if (r0 == 0) goto L14
            r0 = r9
            com.oplus.systemui.media.seedling.client.AbsMediaClient$setMediaDeviceIcon$1 r0 = (com.oplus.systemui.media.seedling.client.AbsMediaClient.C20951) r0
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
            com.oplus.systemui.media.seedling.client.AbsMediaClient$setMediaDeviceIcon$1 r0 = new com.oplus.systemui.media.seedling.client.AbsMediaClient$setMediaDeviceIcon$1
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L42
            if (r1 != r3) goto L3c
            java.lang.Object r8 = r6.L$3
            com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData r8 = (com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData) r8
            java.lang.Object r0 = r6.L$2
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            java.lang.Object r0 = r6.L$1
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            java.lang.Object r0 = r6.L$0
            com.android.systemui.media.controls.shared.model.MediaDeviceData r0 = (com.android.systemui.media.controls.shared.model.MediaDeviceData) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9d
        L3c:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r2
        L42:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.media.controls.shared.model.MediaDeviceData r9 = r8.cachedDevice
            if (r9 == 0) goto L52
            android.graphics.drawable.Drawable r1 = r9.getIconWithoutTheme()
            if (r1 != 0) goto L50
            goto L52
        L50:
            r2 = r1
            goto L66
        L52:
            if (r9 == 0) goto L58
            android.graphics.drawable.Drawable r2 = r9.getIcon()
        L58:
            if (r2 != 0) goto L66
            android.content.Context r1 = r8.getContext()
            r2 = 2131237131(0x7f08190b, float:1.8090504E38)
            android.graphics.drawable.Drawable r1 = r1.getDrawable(r2)
            goto L50
        L66:
            if (r2 == 0) goto La8
            com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData r7 = r8.getMediaData()
            android.content.Context r1 = r8.getContext()
            int r4 = r8.deviceCount
            int r5 = r4 + 1
            r8.deviceCount = r5
            kotlinx.coroutines.CoroutineDispatcher r5 = r8.getSeedlingBgDispatcher()
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r6.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r6.L$1 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r6.L$2 = r8
            r6.L$3 = r7
            r8 = 0
            r6.I$0 = r8
            r6.label = r3
            java.lang.String r3 = "device"
            java.lang.Object r9 = com.oplus.systemui.media.seedling.utils.FileUtil.convertDrawableToUri(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto L9c
            return r0
        L9c:
            r8 = r7
        L9d:
            kotlin.Pair r9 = (kotlin.Pair) r9
            java.lang.Object r9 = r9.getFirst()
            android.net.Uri r9 = (android.net.Uri) r9
            r8.setDeviceIconUri(r9)
        La8:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.seedling.client.AbsMediaClient.setMediaDeviceIcon(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public MediaButton createActionsFromState(PlaybackState playbackState) {
        AbsMediaClient absMediaClient;
        MediaAction standardAction = SeedlingMediaData.Companion.isPlayState(playbackState.getState()) ? getStandardAction(playbackState.getActions(), 2L, MediaButton.BTN_NAME_PLAY_OR_PAUSE) : getStandardAction(playbackState.getActions(), 4L, MediaButton.BTN_NAME_PLAY_OR_PAUSE);
        MediaAction standardAction2 = getStandardAction(playbackState.getActions(), 32L, MediaButton.BTN_NAME_NEXT_OR_CUSTOM);
        MediaAction standardAction3 = getStandardAction(playbackState.getActions(), 16L, MediaButton.BTN_NAME_PREV_OR_CUSTOM);
        Uri deviceIconUri = getMediaData().getDeviceIconUri();
        MediaAction mediaAction = null;
        if (OsBinderCacheUtils.getCurrentUserId() == UserHandle.USER_SYSTEM) {
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("Default", new Pair(null, deviceIconUri)));
            String deviceNameLabel = getMediaData().getDeviceNameLabel();
            if (deviceNameLabel == null) {
                deviceNameLabel = "";
            }
            MediaAction mediaAction2 = new MediaAction(MediaButton.BTN_NAME_CUSTOM1, mapHashMapOf, null, deviceNameLabel, false, null, 52, null);
            absMediaClient = this;
            mediaAction2.setAction(new AbsMediaClient$createPlayAction$1$1(absMediaClient, 1));
            mediaAction = mediaAction2;
        } else {
            absMediaClient = this;
        }
        return new MediaButton(absMediaClient.getMediaData().getPlayerId(), standardAction, standardAction2, standardAction3, null, mediaAction);
    }

    public final MediaAction createCustom0Action(Icon icon, OplusMediaActions oplusMediaActions, HashMap map, boolean z) {
        if (z && isUriNullInMap(map)) {
            return null;
        }
        com.android.systemui.media.controls.shared.model.MediaAction action0 = oplusMediaActions.getAction0();
        Runnable action = action0 != null ? action0.getAction() : null;
        if (action == null) {
            OplusNotificationLogger.logMediaSeedling(TAG, "createCustom0Action runnable is null");
            return null;
        }
        CharSequence contentDescription = oplusMediaActions.getAction0().getContentDescription();
        String string = contentDescription != null ? contentDescription.toString() : null;
        if (string == null) {
            string = "";
        }
        MediaAction mediaAction = new MediaAction(MediaButton.BTN_NAME_CUSTOM0, map, null, string, false, icon, 20, null);
        mediaAction.setAction(createMediaActionRunnable$default(this, mediaAction.getButtonName(), action, null, null, 56));
        return mediaAction;
    }

    public final MediaAction createCustom1Action(Icon icon, OplusMediaActions oplusMediaActions, HashMap map, boolean z) {
        if (z && isUriNullInMap(map)) {
            return null;
        }
        com.android.systemui.media.controls.shared.model.MediaAction action1 = oplusMediaActions.getAction1();
        Runnable action = action1 != null ? action1.getAction() : null;
        if (action == null) {
            OplusNotificationLogger.logMediaSeedling(TAG, "createCustom1Action runnable is null");
            return null;
        }
        CharSequence contentDescription = oplusMediaActions.getAction1().getContentDescription();
        String string = contentDescription != null ? contentDescription.toString() : null;
        if (string == null) {
            string = "";
        }
        MediaAction mediaAction = new MediaAction(MediaButton.BTN_NAME_CUSTOM1, map, null, string, false, icon, 20, null);
        mediaAction.setAction(createMediaActionRunnable$default(this, mediaAction.getButtonName(), action, 5, null, 56));
        return mediaAction;
    }

    public final MediaAction createNextAction(HashMap map, OplusMediaActions oplusMediaActions, Icon icon) {
        com.android.systemui.media.controls.shared.model.MediaAction nextOrCustom = oplusMediaActions.getNextOrCustom();
        Runnable action = nextOrCustom != null ? nextOrCustom.getAction() : null;
        if (action == null) {
            OplusNotificationLogger.logMediaSeedling(TAG, "createNextAction runnable is null");
            return null;
        }
        if (isUriNullInMap(map)) {
            map = MapsKt__MapsKt.hashMapOf(TuplesKt.to("Default", new Pair(getContext().getString(R.string.nextBtnIconRes), null)), TuplesKt.to(MediaAction.ICON_SECOND_HOME, new Pair(getContext().getString(R.string.nextBtnIconRes), null)));
        }
        HashMap map2 = map;
        CharSequence contentDescription = oplusMediaActions.getNextOrCustom().getContentDescription();
        String string = contentDescription != null ? contentDescription.toString() : null;
        MediaAction mediaAction = new MediaAction(MediaButton.BTN_NAME_NEXT_OR_CUSTOM, map2, null, string == null ? "" : string, oplusMediaActions.getNextOrCustom().getMediaActionEx().isStandardAction, icon, 4, null);
        mediaAction.setAction(createMediaActionRunnable$default(this, mediaAction.getButtonName(), action, 2, oplusMediaActions.getNextOrCustom().getMediaActionEx().isStandardAction ? ROTATE_RIGHT : "", 16));
        if (mediaAction.isStandardAction()) {
            mediaAction.setAnimRes(getContext().getString(R.string.nextBtnAnimRes));
        }
        return mediaAction;
    }

    public final MediaAction createPlayPauseAction(Icon icon, OplusMediaActions oplusMediaActions, HashMap map, boolean z) {
        HashMap mapHashMapOf;
        com.android.systemui.media.controls.shared.model.MediaAction playPauseOrCustom = oplusMediaActions.getPlayPauseOrCustom();
        Runnable action = playPauseOrCustom != null ? playPauseOrCustom.getAction() : null;
        if (action == null) {
            OplusNotificationLogger.logMediaSeedling(TAG, "createPlayPauseAction runnable is null");
            return null;
        }
        if (isUriNullInMap(map)) {
            String string = getContext().getString(R.string.pauseBtnIconRes);
            String string2 = getContext().getString(R.string.playBtnIconRes);
            mapHashMapOf = z ? MapsKt__MapsKt.hashMapOf(TuplesKt.to("Default", new Pair(string, null)), TuplesKt.to(MediaAction.ICON_SECOND_HOME, new Pair(string, null))) : MapsKt__MapsKt.hashMapOf(TuplesKt.to("Default", new Pair(string2, null)), TuplesKt.to(MediaAction.ICON_SECOND_HOME, new Pair(string2, null)));
        } else {
            mapHashMapOf = map;
        }
        CharSequence contentDescription = oplusMediaActions.getPlayPauseOrCustom().getContentDescription();
        String string3 = contentDescription != null ? contentDescription.toString() : null;
        if (string3 == null) {
            string3 = "";
        }
        MediaAction mediaAction = new MediaAction(MediaButton.BTN_NAME_PLAY_OR_PAUSE, mapHashMapOf, null, string3, oplusMediaActions.getPlayPauseOrCustom().getMediaActionEx().isStandardAction, icon, 4, null);
        mediaAction.setAction(createMediaActionRunnable$default(this, mediaAction.getButtonName(), action, Integer.valueOf(z ? 4 : 3), null, 40));
        return mediaAction;
    }

    public final MediaAction createPrevAction(HashMap map, OplusMediaActions oplusMediaActions, Icon icon) {
        com.android.systemui.media.controls.shared.model.MediaAction preOrCustom = oplusMediaActions.getPreOrCustom();
        Runnable action = preOrCustom != null ? preOrCustom.getAction() : null;
        if (action == null) {
            OplusNotificationLogger.logMediaSeedling(TAG, "createPrevAction runnable is null");
            return null;
        }
        if (isUriNullInMap(map)) {
            map = MapsKt__MapsKt.hashMapOf(TuplesKt.to("Default", new Pair(getContext().getString(R.string.preBtnIconRes), null)), TuplesKt.to(MediaAction.ICON_SECOND_HOME, new Pair(getContext().getString(R.string.preBtnIconRes), null)));
        }
        HashMap map2 = map;
        CharSequence contentDescription = oplusMediaActions.getPreOrCustom().getContentDescription();
        String string = contentDescription != null ? contentDescription.toString() : null;
        MediaAction mediaAction = new MediaAction(MediaButton.BTN_NAME_PREV_OR_CUSTOM, map2, null, string == null ? "" : string, oplusMediaActions.getPreOrCustom().getMediaActionEx().isStandardAction, icon, 4, null);
        mediaAction.setAction(createMediaActionRunnable$default(this, mediaAction.getButtonName(), action, 1, oplusMediaActions.getPreOrCustom().getMediaActionEx().isStandardAction ? ROTATE_LEFT : "", 16));
        if (mediaAction.isStandardAction()) {
            mediaAction.setAnimRes(getContext().getString(R.string.preBtnAnimRes));
        }
        return mediaAction;
    }

    public final void dispatchMediaDataLoaded(int i, String str) {
        boolean z = this.isDestroyed;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "dispatchMediaDataLoaded needUpdate=", " reason=", str, " isDestroyed=");
        sbM.append(z);
        OplusNotificationLogger.logMediaSeedling(TAG, sbM.toString());
        if (this.isDestroyed) {
            return;
        }
        getMediaDataCombineLatest().onMediaDataLoaded(getMediaData().getPlayerId(), getMediaData(), i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0128, code lost:
    
        if (r13 != r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e1 A[PHI: r2 r12 r13
  0x00e1: PHI (r2v6 com.oplus.systemui.media.controls.ui.OplusMediaActions) = 
  (r2v5 com.oplus.systemui.media.controls.ui.OplusMediaActions)
  (r2v16 com.oplus.systemui.media.controls.ui.OplusMediaActions)
 binds: [B:30:0x00de, B:19:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x00e1: PHI (r12v6 com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData) = 
  (r12v5 com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData)
  (r12v32 com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData)
 binds: [B:30:0x00de, B:19:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x00e1: PHI (r13v12 java.lang.Object) = (r13v11 java.lang.Object), (r13v1 java.lang.Object) binds: [B:30:0x00de, B:19:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0104 A[PHI: r2 r12 r13
  0x0104: PHI (r2v7 com.oplus.systemui.media.controls.ui.OplusMediaActions) = 
  (r2v6 com.oplus.systemui.media.controls.ui.OplusMediaActions)
  (r2v18 com.oplus.systemui.media.controls.ui.OplusMediaActions)
 binds: [B:33:0x0101, B:18:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0104: PHI (r12v8 com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData) = 
  (r12v7 com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData)
  (r12v34 com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData)
 binds: [B:33:0x0101, B:18:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0104: PHI (r13v16 java.lang.Object) = (r13v15 java.lang.Object), (r13v1 java.lang.Object) binds: [B:33:0x0101, B:18:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object generateIconMaps(com.oplus.systemui.media.controls.ui.OplusMediaActions r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.seedling.client.AbsMediaClient.generateIconMaps(com.oplus.systemui.media.controls.ui.OplusMediaActions, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public ActivityStarter getActivityStarter() {
        return this.activityStarter;
    }

    public IAlbumLoader getAlbumLoader() {
        return this.albumLoader;
    }

    public IAppIconLoader getAppIconLoader() {
        return this.appIconLoader;
    }

    public Handler getBgHandler() {
        return this.bgHandler;
    }

    public MediaSession.Token getCacheToken() {
        return this.cacheToken;
    }

    public Context getContext() {
        return this.context;
    }

    public final MediaAction getCustomAction(final PlaybackState.CustomAction customAction, String str, String str2, String str3, String str4, String str5, int i) {
        if (customAction == null) {
            return null;
        }
        String action = customAction.getAction();
        boolean z = action == null || StringsKt__StringsKt.isBlank(action);
        final boolean z2 = !z;
        if (z) {
            str = str2;
        }
        MediaAction mediaAction = new MediaAction(str5, MapsKt__MapsKt.hashMapOf(TuplesKt.to("Default", new Pair(str, UriExtKt.toUri(i)))), str3, str4, false, null, 48, null);
        mediaAction.setAction(new MediaActionRunnable() { // from class: com.oplus.systemui.media.seedling.client.AbsMediaClient$getCustomAction$1$1
            @Override // java.lang.Runnable
            public final void run() {
                MediaController mediaController;
                MediaController.TransportControls transportControls;
                OplusNotificationLogger.logMediaSeedling("AbsMediaClient", "click customAction: " + customAction.getAction() + " enable " + z2);
                if (!z2 || (mediaController = this.getMediaController()) == null || (transportControls = mediaController.getTransportControls()) == null) {
                    return;
                }
                PlaybackState.CustomAction customAction2 = customAction;
                transportControls.sendCustomAction(customAction2, customAction2.getExtras());
            }
        });
        return mediaAction;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d9, code lost:
    
        if (r12 == r0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x011a, code lost:
    
        if (r12 == r0) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getIconUri(com.android.systemui.media.controls.shared.model.MediaAction r9, java.lang.String r10, int r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.seedling.client.AbsMediaClient.getIconUri(com.android.systemui.media.controls.shared.model.MediaAction, java.lang.String, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public Handler getMainHandler() {
        return this.mainHandler;
    }

    public final MediaController getMediaController() {
        return this.mediaController;
    }

    public final MediaController.Callback getMediaControllerCallback() {
        return this.mediaControllerCallback;
    }

    public SeedlingMediaData getMediaData() {
        return this.mediaData;
    }

    public OplusSeedlingMediaDataCombineLatest getMediaDataCombineLatest() {
        return this.mediaDataCombineLatest;
    }

    public MediaOutputDialogManager getOutputDialogFactory() {
        return this.outputDialogFactory;
    }

    public final Runnable getPlaybackStateChangedTask() {
        return this.playbackStateChangedTask;
    }

    public CoroutineDispatcher getSeedlingBgDispatcher() {
        return this.seedlingBgDispatcher;
    }

    public CoroutineScope getSeedlingBgScope() {
        return this.seedlingBgScope;
    }

    public final Icon getSimpleIcon(com.android.systemui.media.controls.shared.model.MediaAction mediaAction) {
        Drawable icon;
        Bitmap bitmapConvertDrawableToBitmap;
        OplusMediaActionEx mediaActionEx;
        Icon icon2;
        OplusMediaActionEx mediaActionEx2;
        if (mediaAction != null && (mediaActionEx2 = mediaAction.getMediaActionEx()) != null && mediaActionEx2.isStandardAction) {
            return null;
        }
        if (mediaAction == null || (mediaActionEx = mediaAction.getMediaActionEx()) == null || (icon2 = mediaActionEx.getIcon()) == null || (icon = icon2.loadDrawableAsUser(getContext(), OsBinderCacheUtils.getCurrentUserId())) == null) {
            icon = mediaAction != null ? mediaAction.getIcon() : null;
        }
        if (icon == null || (bitmapConvertDrawableToBitmap = FileUtil.convertDrawableToBitmap(getContext(), icon)) == null) {
            return null;
        }
        return Icon.createWithBitmap(bitmapConvertDrawableToBitmap);
    }

    public final MediaAction getStandardAction(long j, long j2, String str) {
        if (((j2 != 4 && j2 != 2) || (j & 512) <= 0) && (j & j2) == 0) {
            OplusNotificationLogger.logMediaSeedling(TAG, "getStandardAction action return null is：" + j2);
            return null;
        }
        if (j2 == 4) {
            MediaAction mediaAction = new MediaAction(str, MapsKt__MapsKt.hashMapOf(TuplesKt.to("Default", new Pair(getContext().getString(R.string.playBtnIconRes), null)), TuplesKt.to(MediaAction.ICON_SECOND_HOME, new Pair(getContext().getString(R.string.playBtnIconResSecondHome), null))), null, getContext().getString(R.string.controls_media_button_pause), true, null, 36, null);
            mediaAction.setAction(new AbsMediaClient$createPlayAction$1$1(this, 0));
            return mediaAction;
        }
        if (j2 == 2) {
            MediaAction mediaAction2 = new MediaAction(str, MapsKt__MapsKt.hashMapOf(TuplesKt.to("Default", new Pair(getContext().getString(R.string.pauseBtnIconRes), null)), TuplesKt.to(MediaAction.ICON_SECOND_HOME, new Pair(getContext().getString(R.string.pauseBtnIconResSecondHome), null))), null, getContext().getString(R.string.controls_media_button_play), true, null, 36, null);
            mediaAction2.setAction(new AbsMediaClient$createPlayAction$1$1(this, 2));
            return mediaAction2;
        }
        if (j2 == 16) {
            MediaAction mediaAction3 = new MediaAction(str, MapsKt__MapsKt.hashMapOf(TuplesKt.to("Default", new Pair(getContext().getString(R.string.preBtnIconRes), null)), TuplesKt.to(MediaAction.ICON_SECOND_HOME, new Pair(getContext().getString(R.string.preBtnIconResSecondHome), null))), getContext().getString(R.string.preBtnAnimRes), getContext().getString(R.string.controls_media_button_prev), true, null, 32, null);
            mediaAction3.setAction(new AbsMediaClient$createPlayAction$1$1(this, 4));
            return mediaAction3;
        }
        if (j2 != 32) {
            return null;
        }
        MediaAction mediaAction4 = new MediaAction(str, MapsKt__MapsKt.hashMapOf(TuplesKt.to("Default", new Pair(getContext().getString(R.string.nextBtnIconRes), null)), TuplesKt.to(MediaAction.ICON_SECOND_HOME, new Pair(getContext().getString(R.string.nextBtnIconResSecondHome), null))), getContext().getString(R.string.nextBtnAnimRes), getContext().getString(R.string.controls_media_button_next), true, null, 32, null);
        mediaAction4.setAction(new AbsMediaClient$createPlayAction$1$1(this, 3));
        return mediaAction4;
    }

    public abstract void onCreate();

    public void onDestroy() {
        OplusNotificationLogger.logMediaSeedling(TAG, "onDestroy");
        MediaActionBinderKt.releaseCache();
        setDestroyed(true);
        this.lastArtworkBitmapIdentity = 0;
        getBgHandler().removeCallbacks(this.loadArtworkAndUpdateTask);
        getAlbumLoader().onDestroy();
        getMainHandler().removeCallbacks(this.playbackStateChangedTask);
        Handler bgHandler = getBgHandler();
        RunnableC20931 runnableC20931 = new RunnableC20931(0);
        runnableC20931.this$0 = this;
        VarHandle.storeStoreFence();
        bgHandler.post(runnableC20931);
    }

    public final void onMediaDataLoaded(MediaData mediaData) {
        long j;
        MediaData mediaData2;
        String str;
        int i;
        AbsMediaClient absMediaClient;
        Object objM10817constructorimpl;
        int iIdentityHashCode;
        OplusNotificationLogger.logMediaSeedling(TAG, "onMediaDataLoaded: data=" + MediaDataExtKt.printInfo(mediaData, true) + " isDestroyed=" + this.isDestroyed);
        if (this.isDestroyed) {
            return;
        }
        getMediaData().setArtworkIcon(mediaData.getArtwork());
        CharSequence song = mediaData.getSong();
        CharSequence artist = mediaData.getArtist();
        long duration = mediaData.getMediaDataEx().getDuration();
        int userId = mediaData.getUserId();
        MediaSession.Token token = mediaData.getToken();
        String app = mediaData.getApp();
        String artworkColor = mediaData.getMediaDataEx().getArtworkColor();
        String string = getContext().getString(R.string.quick_settings_media_device_label);
        int playbackLocation = mediaData.getPlaybackLocation();
        int preState = mediaData.getMediaDataEx().getPreState();
        String packageName = mediaData.getPackageName();
        String string2 = getContext().getString(R.string.controls_media_playing_item_description, song, artist, app);
        boolean active = mediaData.getActive();
        boolean lyricSupport = mediaData.getMediaDataEx().getLyricSupport();
        int immersiveFullBgMode = mediaData.getMediaDataEx().getImmersiveFullBgMode();
        LyricData lyricData = new LyricData(mediaData.getMediaDataEx().getLyricData().getSong(), mediaData.getMediaDataEx().getLyricData().getArtist(), mediaData.getMediaDataEx().getLyricData().getLines(), mediaData.getMediaDataEx().getLyricData().getOriLyric(), mediaData.getMediaDataEx().getLyricData().isEnabled(4), mediaData.getMediaDataEx().getLyricData().isEnabled(16), mediaData.getMediaDataEx().getLyricData().getDisplayPolicy());
        if (Intrinsics.areEqual(getMediaData().getSong(), song) && Intrinsics.areEqual(getMediaData().getArtist(), artist) && getMediaData().getDuration() == duration && getMediaData().getUserId() == userId && Intrinsics.areEqual(getMediaData().getToken(), token) && Intrinsics.areEqual(getMediaData().getAppLabel(), app) && Intrinsics.areEqual(getMediaData().getArtworkColor(), artworkColor) && Intrinsics.areEqual(getMediaData().getDeviceNameLabel(), string) && getMediaData().getPlaybackLocation() == playbackLocation && getMediaData().getOldState() == preState && Intrinsics.areEqual(getMediaData().getPackageName(), packageName) && Intrinsics.areEqual(getMediaData().getVoiceLabel(), string2) && Intrinsics.areEqual(getMediaData().getLyricData(), lyricData) && getMediaData().getLyricSupport() == lyricSupport && getMediaData().getImmersiveFullBgMode() == immersiveFullBgMode && getMediaData().getActive() == active && duration != 0) {
            absMediaClient = this;
            mediaData2 = mediaData;
            str = TAG;
            j = duration;
            i = 0;
        } else {
            if (!Intrinsics.areEqual(getMediaData().getSong(), song)) {
                tempSuppressSeekBarUpdate();
            }
            getMediaData().setSong(song);
            getMediaData().setArtist(artist);
            getMediaData().setUserId(userId);
            getMediaData().setToken(token);
            j = duration;
            getMediaData().setDuration(j);
            getMediaData().setAppLabel(app);
            getMediaData().setArtworkColor(artworkColor);
            getMediaData().setDeviceNameLabel(string);
            getMediaData().setPlaybackLocation(playbackLocation);
            getMediaData().setOldState(preState);
            getMediaData().setPackageName(packageName);
            getMediaData().setVoiceLabel(string2);
            if (Intrinsics.areEqual(getMediaData().getLyricData(), lyricData)) {
                mediaData2 = mediaData;
                str = TAG;
            } else {
                CallableC20941 callableC20941 = new CallableC20941(0);
                mediaData2 = mediaData;
                callableC20941.$data = mediaData2;
                VarHandle.storeStoreFence();
                str = TAG;
                OplusNotificationLogger.logMediaSeedlingDebug(str, callableC20941);
            }
            getMediaData().setLyricData(lyricData);
            getMediaData().setLyricSupport(lyricSupport);
            getMediaData().setImmersiveFullBgMode(immersiveFullBgMode);
            getMediaData().setActive(active);
            i = 0;
            absMediaClient = this;
            absMediaClient.dispatchMediaDataLoaded(0, "onMediaDataLoaded");
        }
        Icon artwork = mediaData2.getArtwork();
        if (artwork == null) {
            absMediaClient.lastArtworkBitmapIdentity = i;
            HandlerExtKt.runTaskDelayed(absMediaClient.getBgHandler(), absMediaClient.loadArtworkAndUpdateTask, 500L);
        } else {
            int type = artwork.getType();
            if (type == 1 || type == 5) {
                try {
                    objM10817constructorimpl = Result.m10817constructorimpl(artwork.getBitmap());
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                if (objM10817constructorimpl instanceof Result.Failure) {
                    objM10817constructorimpl = null;
                }
                Bitmap bitmap = (Bitmap) objM10817constructorimpl;
                iIdentityHashCode = (bitmap == null || bitmap.isRecycled()) ? System.identityHashCode(artwork) : System.identityHashCode(bitmap);
            } else {
                iIdentityHashCode = System.identityHashCode(artwork);
            }
            if (iIdentityHashCode != absMediaClient.lastArtworkBitmapIdentity) {
                absMediaClient.lastArtworkBitmapIdentity = iIdentityHashCode;
                HandlerExtKt.runTaskImmediately(absMediaClient.getBgHandler(), absMediaClient.loadArtworkAndUpdateTask);
            } else {
                OplusNotificationLogger.logMediaSeedling(str, "loadArtwork: same bitmap/icon identity, skip schedule");
            }
        }
        BuildersKt.launch$default(absMediaClient.getSeedlingBgScope(), null, null, new AnonymousClass2(j, token, mediaData2, absMediaClient, null), 3);
    }

    public final void onMediaDataRemoved(String str) {
        OplusNotificationLogger.logMediaSeedling(TAG, "onMediaDataRemoved: " + str);
        getMediaDataCombineLatest().onMediaDataRemoved(getMediaData().getPlayerId());
    }

    public void setCacheToken(MediaSession.Token token) {
        this.cacheToken = token;
    }

    public void setDestroyed(boolean z) {
        this.isDestroyed = z;
    }

    public final void setMediaController(MediaController mediaController) {
        this.mediaController = mediaController;
    }

    public void setMediaData(SeedlingMediaData seedlingMediaData) {
        this.mediaData = seedlingMediaData;
    }

    public final void showMediaOutputDialog(String str) {
        OplusNotificationLogger.logMediaSeedling(TAG, "showMediaOutputDialog: pkg=" + str);
        if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            MediaOutputDialogManager.create$default(getOutputDialogFactory(), str, true, null, false, false, null, false, 248);
            return;
        }
        Handler mainHandler = getMainHandler();
        AbsMediaClient$loadAppIconAndUpdate$1 absMediaClient$loadAppIconAndUpdate$1 = new AbsMediaClient$loadAppIconAndUpdate$1(1);
        absMediaClient$loadAppIconAndUpdate$1.this$0 = this;
        absMediaClient$loadAppIconAndUpdate$1.$appIcon = str;
        VarHandle.storeStoreFence();
        mainHandler.post(absMediaClient$loadAppIconAndUpdate$1);
    }

    public final void tempSuppressSeekBarUpdate() {
        OplusSeedlingMediaDataCombineLatest mediaDataCombineLatest = getMediaDataCombineLatest();
        AbsMediaClient$$ExternalSyntheticLambda0 absMediaClient$$ExternalSyntheticLambda0 = new AbsMediaClient$$ExternalSyntheticLambda0();
        absMediaClient$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        mediaDataCombineLatest.tempSuppressSeekBarUpdate(absMediaClient$$ExternalSyntheticLambda0);
    }

    public boolean updateMediaButton(PlaybackState playbackState) {
        MediaButton mediaButtonCreateActionsFromState = createActionsFromState(playbackState);
        OplusNotificationLogger.logMediaSeedling(TAG, "currentMediaButton " + getMediaData().getMediaButton() + " newMediaButton " + mediaButtonCreateActionsFromState);
        if (Intrinsics.areEqual(mediaButtonCreateActionsFromState, getMediaData().getMediaButton())) {
            return false;
        }
        getMediaData().setMediaButton(mediaButtonCreateActionsFromState);
        return true;
    }

    public final boolean updatePositionByPlaybackState(PlaybackState playbackState, boolean z) {
        if (playbackState != null) {
            int state = playbackState.getState();
            long position = playbackState.getPosition();
            long lastPositionUpdateTime = playbackState.getLastPositionUpdateTime();
            float playbackSpeed = playbackState.getPlaybackSpeed();
            boolean suppressSeekBarUpdate = getMediaDataCombineLatest().getSuppressSeekBarUpdate();
            boolean seekEnable = getMediaData().getSeekEnable();
            boolean seekAvailable = getMediaData().getSeekAvailable();
            if (state != getMediaData().getState() || position != getMediaData().getPosition() || lastPositionUpdateTime != getMediaData().getLastPositionUpdateTime() || playbackSpeed != getMediaData().getPlaybackSpeed()) {
                getMediaData().setState(state);
                getMediaData().setPosition(playbackState.getPosition());
                getMediaData().setLastPositionUpdateTime(playbackState.getLastPositionUpdateTime());
                getMediaData().setPlaybackSpeed(playbackState.getPlaybackSpeed());
                if (suppressSeekBarUpdate) {
                    getMediaData().setSeekEnable(seekEnable);
                    getMediaData().setSeekAvailable(seekAvailable);
                } else {
                    getMediaData().setSeekEnable(playbackState.getState() != 0 && getMediaData().getDuration() > 0);
                    getMediaData().setSeekAvailable((playbackState.getActions() & 256) != 0);
                }
                long position2 = getMediaData().getPosition();
                long duration = getMediaData().getDuration();
                boolean seekEnable2 = getMediaData().getSeekEnable();
                boolean seekAvailable2 = getMediaData().getSeekAvailable();
                String packageName = getMediaData().getPackageName();
                StringBuilder sb = new StringBuilder("updateMediaDataByPlaybackState newState=");
                sb.append(state);
                sb.append(", newPosition=");
                sb.append(position2);
                DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", duration=", duration, ", seekEnable=");
                KeyguardLogger$$ExternalSyntheticOutline0.m(", seekAvailable=", ", seekUpdateSuppressed=", sb, seekEnable2, seekAvailable2);
                sb.append(suppressSeekBarUpdate);
                sb.append(", packageName=");
                sb.append(packageName);
                OplusNotificationLogger.logMediaSeedling(TAG, sb.toString());
                if (z) {
                    dispatchMediaDataLoaded(0, "updatePositionByPlaybackState");
                }
                return true;
            }
        }
        return false;
    }
}
