package com.android.systemui.media.controls.domain.pipeline;

import android.R;
import android.app.PendingIntent;
import android.app.StatusBarManager;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.media.MediaDescription;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.UserHandle;
import android.util.Log;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.Utils;
import com.android.systemui.graphics.ImageLoader;
import com.android.systemui.media.controls.shared.MediaLogger;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.shared.model.MediaNotificationAction;
import com.android.systemui.media.controls.util.MediaControllerFactory;
import com.android.systemui.media.controls.util.MediaFlags;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MediaDataLoader {
    private static final String TAG = "MediaDataLoader";
    public final int artworkHeight;
    public final int artworkWidth;
    private final CoroutineScope backgroundScope;
    private final Context context;
    private final ImageLoader imageLoader;
    private final CoroutineDispatcher mainDispatcher;
    private final Media3ActionFactory media3ActionFactory;
    private final MediaControllerFactory mediaControllerFactory;
    private final MediaDataManager mediaDataManager;
    private final MediaFlags mediaFlags;
    private final MediaLogger mediaLogger;
    private final ConcurrentHashMap<String, Job> mediaProcessingJobs = new ConcurrentHashMap<>();
    private final StatusBarManager statusBarManager;
    public final int themeText;
    public static final Companion Companion = new Companion();
    private static final String[] ART_URIS = {"android.media.metadata.ALBUM_ART_URI", "android.media.metadata.ART_URI", "android.media.metadata.DISPLAY_ICON_URI"};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class MediaDataLoaderResult {
        private final List<MediaNotificationAction> actionIcons;
        private final List<Integer> actionsToShowInCompact;
        private final Icon appIcon;
        private final String appName;
        public final int appUid;
        private final CharSequence artist;
        private final Icon artworkIcon;
        private final PendingIntent clickIntent;
        private final MediaDeviceData device;
        public final boolean isExplicit;
        private final Boolean isPlaying;
        public final int playbackLocation;
        private final Runnable resumeAction;
        private final Double resumeProgress;
        private final MediaButton semanticActions;
        private final CharSequence song;
        private final MediaSession.Token token;

        public MediaDataLoaderResult(String str, Icon icon, CharSequence charSequence, CharSequence charSequence2, Icon icon2, List<MediaNotificationAction> list, List<Integer> list2, MediaButton mediaButton, MediaSession.Token token, PendingIntent pendingIntent, MediaDeviceData mediaDeviceData, int i, Boolean bool, int i2, boolean z, Runnable runnable, Double d) {
            this.appName = str;
            this.appIcon = icon;
            this.artist = charSequence;
            this.song = charSequence2;
            this.artworkIcon = icon2;
            this.actionIcons = list;
            this.actionsToShowInCompact = list2;
            this.semanticActions = mediaButton;
            this.token = token;
            this.clickIntent = pendingIntent;
            this.device = mediaDeviceData;
            this.playbackLocation = i;
            this.isPlaying = bool;
            this.appUid = i2;
            this.isExplicit = z;
            this.resumeAction = runnable;
            this.resumeProgress = d;
        }

        public final String component1() {
            return this.appName;
        }

        public final PendingIntent component10() {
            return this.clickIntent;
        }

        public final MediaDeviceData component11() {
            return this.device;
        }

        public final Boolean component13() {
            return this.isPlaying;
        }

        public final Runnable component16() {
            return this.resumeAction;
        }

        public final Double component17() {
            return this.resumeProgress;
        }

        public final Icon component2() {
            return this.appIcon;
        }

        public final CharSequence component3() {
            return this.artist;
        }

        public final CharSequence component4() {
            return this.song;
        }

        public final Icon component5() {
            return this.artworkIcon;
        }

        public final List<MediaNotificationAction> component6() {
            return this.actionIcons;
        }

        public final List<Integer> component7() {
            return this.actionsToShowInCompact;
        }

        public final MediaButton component8() {
            return this.semanticActions;
        }

        public final MediaSession.Token component9() {
            return this.token;
        }

        public final MediaDataLoaderResult copy(String str, Icon icon, CharSequence charSequence, CharSequence charSequence2, Icon icon2, List<MediaNotificationAction> list, List<Integer> list2, MediaButton mediaButton, MediaSession.Token token, PendingIntent pendingIntent, MediaDeviceData mediaDeviceData, int i, Boolean bool, int i2, boolean z, Runnable runnable, Double d) {
            return new MediaDataLoaderResult(str, icon, charSequence, charSequence2, icon2, list, list2, mediaButton, token, pendingIntent, mediaDeviceData, i, bool, i2, z, runnable, d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaDataLoaderResult)) {
                return false;
            }
            MediaDataLoaderResult mediaDataLoaderResult = (MediaDataLoaderResult) obj;
            return Intrinsics.areEqual(this.appName, mediaDataLoaderResult.appName) && Intrinsics.areEqual(this.appIcon, mediaDataLoaderResult.appIcon) && Intrinsics.areEqual(this.artist, mediaDataLoaderResult.artist) && Intrinsics.areEqual(this.song, mediaDataLoaderResult.song) && Intrinsics.areEqual(this.artworkIcon, mediaDataLoaderResult.artworkIcon) && Intrinsics.areEqual(this.actionIcons, mediaDataLoaderResult.actionIcons) && Intrinsics.areEqual(this.actionsToShowInCompact, mediaDataLoaderResult.actionsToShowInCompact) && Intrinsics.areEqual(this.semanticActions, mediaDataLoaderResult.semanticActions) && Intrinsics.areEqual(this.token, mediaDataLoaderResult.token) && Intrinsics.areEqual(this.clickIntent, mediaDataLoaderResult.clickIntent) && Intrinsics.areEqual(this.device, mediaDataLoaderResult.device) && this.playbackLocation == mediaDataLoaderResult.playbackLocation && Intrinsics.areEqual(this.isPlaying, mediaDataLoaderResult.isPlaying) && this.appUid == mediaDataLoaderResult.appUid && this.isExplicit == mediaDataLoaderResult.isExplicit && Intrinsics.areEqual(this.resumeAction, mediaDataLoaderResult.resumeAction) && Intrinsics.areEqual(this.resumeProgress, mediaDataLoaderResult.resumeProgress);
        }

        public final List<MediaNotificationAction> getActionIcons() {
            return this.actionIcons;
        }

        public final List<Integer> getActionsToShowInCompact() {
            return this.actionsToShowInCompact;
        }

        public final Icon getAppIcon() {
            return this.appIcon;
        }

        public final String getAppName() {
            return this.appName;
        }

        public final int getAppUid() {
            return this.appUid;
        }

        public final CharSequence getArtist() {
            return this.artist;
        }

        public final Icon getArtworkIcon() {
            return this.artworkIcon;
        }

        public final PendingIntent getClickIntent() {
            return this.clickIntent;
        }

        public final MediaDeviceData getDevice() {
            return this.device;
        }

        public final int getPlaybackLocation() {
            return this.playbackLocation;
        }

        public final Runnable getResumeAction() {
            return this.resumeAction;
        }

        public final Double getResumeProgress() {
            return this.resumeProgress;
        }

        public final MediaButton getSemanticActions() {
            return this.semanticActions;
        }

        public final CharSequence getSong() {
            return this.song;
        }

        public final MediaSession.Token getToken() {
            return this.token;
        }

        public final int hashCode() {
            String str = this.appName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Icon icon = this.appIcon;
            int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
            CharSequence charSequence = this.artist;
            int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.song;
            int iHashCode4 = (iHashCode3 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            Icon icon2 = this.artworkIcon;
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode4 + (icon2 == null ? 0 : icon2.hashCode())) * 31, 31, this.actionIcons), 31, this.actionsToShowInCompact);
            MediaButton mediaButton = this.semanticActions;
            int iHashCode5 = (iM + (mediaButton == null ? 0 : mediaButton.hashCode())) * 31;
            MediaSession.Token token = this.token;
            int iHashCode6 = (iHashCode5 + (token == null ? 0 : token.hashCode())) * 31;
            PendingIntent pendingIntent = this.clickIntent;
            int iHashCode7 = (iHashCode6 + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31;
            MediaDeviceData mediaDeviceData = this.device;
            int iM2 = MonoSpline$$ExternalSyntheticOutline0.m(this.playbackLocation, (iHashCode7 + (mediaDeviceData == null ? 0 : mediaDeviceData.hashCode())) * 31, 31);
            Boolean bool = this.isPlaying;
            int iM3 = ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.appUid, (iM2 + (bool == null ? 0 : bool.hashCode())) * 31, 31), 31, this.isExplicit);
            Runnable runnable = this.resumeAction;
            int iHashCode8 = (iM3 + (runnable == null ? 0 : runnable.hashCode())) * 31;
            Double d = this.resumeProgress;
            return iHashCode8 + (d != null ? d.hashCode() : 0);
        }

        public final Boolean isPlaying() {
            return this.isPlaying;
        }

        public String toString() {
            String str = this.appName;
            Icon icon = this.appIcon;
            CharSequence charSequence = this.artist;
            CharSequence charSequence2 = this.song;
            return "MediaDataLoaderResult(appName=" + str + ", appIcon=" + icon + ", artist=" + ((Object) charSequence) + ", song=" + ((Object) charSequence2) + ", artworkIcon=" + this.artworkIcon + ", actionIcons=" + this.actionIcons + ", actionsToShowInCompact=" + this.actionsToShowInCompact + ", semanticActions=" + this.semanticActions + ", token=" + this.token + ", clickIntent=" + this.clickIntent + ", device=" + this.device + ", playbackLocation=" + this.playbackLocation + ", isPlaying=" + this.isPlaying + ", appUid=" + this.appUid + ", isExplicit=" + this.isExplicit + ", resumeAction=" + this.resumeAction + ", resumeProgress=" + this.resumeProgress + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUri$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaDataLoader.this.loadBitmapFromUri(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUriChecked$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14451 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C14451(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaDataLoader.this.loadBitmapFromUriChecked(null, 0, 0, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadMediaData$1, reason: invalid class name and case insensitive filesystem */
    final class C14461 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public C14461(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaDataLoader.this.loadMediaData(null, null, false, false, this);
        }
    }

    public static Unit $r8$lambda$73bddMYVyjhIbyKaHQSWktt6EGw(MediaDataLoader mediaDataLoader, String str, Deferred deferred) {
        mediaDataLoader.mediaProcessingJobs.remove(str, deferred);
        return Unit.INSTANCE;
    }

    public MediaDataLoader(Context context, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, MediaControllerFactory mediaControllerFactory, MediaFlags mediaFlags, ImageLoader imageLoader, StatusBarManager statusBarManager, Media3ActionFactory media3ActionFactory, MediaLogger mediaLogger, MediaDataManager mediaDataManager) {
        this.context = context;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundScope = coroutineScope;
        this.mediaControllerFactory = mediaControllerFactory;
        this.mediaFlags = mediaFlags;
        this.imageLoader = imageLoader;
        this.statusBarManager = statusBarManager;
        this.media3ActionFactory = media3ActionFactory;
        this.mediaLogger = mediaLogger;
        this.mediaDataManager = mediaDataManager;
        this.artworkWidth = context.getResources().getDimensionPixelSize(R.dimen.date_picker_year_label_size);
        this.artworkHeight = context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.qs_media_session_height_expanded);
        this.themeText = Utils.getColorAttr(R.attr.textColorPrimary, context).getDefaultColor();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$loadMediaDataForResumptionInBackground(com.android.systemui.media.controls.domain.pipeline.MediaDataLoader r29, int r30, android.media.MediaDescription r31, java.lang.Runnable r32, com.android.systemui.media.controls.shared.model.MediaData r33, android.media.session.MediaSession.Token r34, java.lang.String r35, android.app.PendingIntent r36, java.lang.String r37, kotlin.coroutines.jvm.internal.ContinuationImpl r38) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.access$loadMediaDataForResumptionInBackground(com.android.systemui.media.controls.domain.pipeline.MediaDataLoader, int, android.media.MediaDescription, java.lang.Runnable, com.android.systemui.media.controls.shared.model.MediaData, android.media.session.MediaSession$Token, java.lang.String, android.app.PendingIntent, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0442 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04bc A[PHI: r2
  0x04bc: PHI (r2v17 char) = (r2v14 char), (r2v15 char), (r2v16 char) binds: [B:161:0x04ba, B:168:0x04cf, B:166:0x04ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0285  */
    /* JADX WARN: Type inference failed for: r0v13, types: [android.content.pm.ApplicationInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.android.systemui.media.controls.util.MediaControllerFactory] */
    /* JADX WARN: Type inference failed for: r12v10, types: [android.media.session.MediaSession$Token, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r1v13, types: [android.content.pm.PackageManager] */
    /* JADX WARN: Type inference failed for: r3v39, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r3v65 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.support.v4.media.MediaMetadataCompat] */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$loadMediaDataInBackground(com.android.systemui.media.controls.domain.pipeline.MediaDataLoader r43, java.lang.String r44, android.service.notification.StatusBarNotification r45, boolean r46, boolean r47, kotlin.coroutines.jvm.internal.ContinuationImpl r48) {
        /*
            Method dump skipped, instructions count: 1283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.access$loadMediaDataInBackground(com.android.systemui.media.controls.domain.pipeline.MediaDataLoader, java.lang.String, android.service.notification.StatusBarNotification, boolean, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final CoroutineScope getBackgroundScope() {
        return this.backgroundScope;
    }

    public final Context getContext() {
        return this.context;
    }

    public final CoroutineDispatcher getMainDispatcher() {
        return this.mainDispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0060 -> B:29:0x00a6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0081 -> B:22:0x0088). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadBitmapFromUri(android.media.MediaMetadata r11, android.os.UserHandle r12, kotlin.coroutines.Continuation r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r13
            com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUri$1 r0 = (com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUri$1 r0 = new com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUri$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L48
            if (r2 != r4) goto L42
            int r11 = r0.I$1
            int r12 = r0.I$0
            java.lang.Object r2 = r0.L$4
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r2 = r0.L$3
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r5 = r0.L$2
            java.lang.String[] r5 = (java.lang.String[]) r5
            java.lang.Object r6 = r0.L$1
            android.os.UserHandle r6 = (android.os.UserHandle) r6
            java.lang.Object r7 = r0.L$0
            android.media.MediaMetadata r7 = (android.media.MediaMetadata) r7
            kotlin.ResultKt.throwOnFailure(r13)
            goto L88
        L42:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r3
        L48:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.String[] r13 = com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.ART_URIS
            int r2 = r13.length
            r5 = 0
            r9 = r12
            r12 = r11
            r11 = r2
            r2 = r13
            r13 = r9
        L54:
            if (r5 >= r11) goto La8
            r6 = r2[r5]
            java.lang.String r7 = r12.getString(r6)
            boolean r8 = android.text.TextUtils.isEmpty(r7)
            if (r8 != 0) goto La6
            android.net.Uri r8 = android.net.Uri.parse(r7)
            r0.L$0 = r12
            r0.L$1 = r13
            r0.L$2 = r2
            r0.L$3 = r6
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$4 = r7
            r0.I$0 = r5
            r0.I$1 = r11
            r0.label = r4
            java.lang.Object r7 = r10.loadBitmapFromUriAsUser(r8, r13, r0)
            if (r7 != r1) goto L81
            return r1
        L81:
            r9 = r7
            r7 = r12
            r12 = r5
            r5 = r2
            r2 = r6
            r6 = r13
            r13 = r9
        L88:
            android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
            kotlin.coroutines.CoroutineContext r8 = r0.getContext()
            kotlinx.coroutines.JobKt.ensureActive(r8)
            if (r13 == 0) goto La2
            r10 = 3
            java.lang.String r11 = "MediaDataLoader"
            boolean r10 = android.util.Log.isLoggable(r11, r10)
            if (r10 == 0) goto La1
            java.lang.String r10 = "loaded art from "
            androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0.m(r10, r2, r11)
        La1:
            return r13
        La2:
            r2 = r5
            r13 = r6
            r5 = r12
            r12 = r7
        La6:
            int r5 = r5 + r4
            goto L54
        La8:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.loadBitmapFromUri(android.media.MediaMetadata, android.os.UserHandle, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object loadBitmapFromUriAsUser(Uri uri, UserHandle userHandle, ContinuationImpl continuationImpl) {
        OplusNotificationLogger.logMediaPanel(TAG, "loadBitmapFromUri uri: " + uri);
        if (!CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"content", "android.resource", "file"}), uri.getScheme())) {
            Log.w(TAG, "Invalid album art uri " + uri);
            return null;
        }
        int userId = this.context.getUserId();
        int identifier = userHandle.getIdentifier();
        Context contextCreateContextAsUser = this.context;
        if (userId != identifier) {
            contextCreateContextAsUser = contextCreateContextAsUser.createContextAsUser(userHandle, 0);
            contextCreateContextAsUser.getClass();
        }
        return this.imageLoader.loadBitmap(new ImageLoader.Uri(uri, contextCreateContextAsUser), this.artworkWidth, this.artworkHeight, 1, continuationImpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadBitmapFromUriChecked(android.net.Uri r13, int r14, int r15, java.lang.String r16, kotlin.coroutines.jvm.internal.ContinuationImpl r17) {
        /*
            r12 = this;
            r0 = r17
            boolean r1 = r0 instanceof com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.C14451
            if (r1 == 0) goto L15
            r1 = r0
            com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUriChecked$1 r1 = (com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.C14451) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUriChecked$1 r1 = new com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadBitmapFromUriChecked$1
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L41
            if (r3 != r5) goto L3b
            java.lang.Object r12 = r1.L$2
            android.app.IUriGrantsManager r12 = (android.app.IUriGrantsManager) r12
            java.lang.Object r12 = r1.L$1
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r12 = r1.L$0
            android.net.Uri r12 = (android.net.Uri) r12
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.SecurityException -> L38
            return r0
        L38:
            r0 = move-exception
            r12 = r0
            goto L7b
        L3b:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            return r4
        L41:
            kotlin.ResultKt.throwOnFailure(r0)
            android.app.IUriGrantsManager r6 = android.app.UriGrantsManager.getService()     // Catch: java.lang.SecurityException -> L38
            android.net.Uri r9 = android.content.ContentProvider.getUriWithoutUserId(r13)     // Catch: java.lang.SecurityException -> L38
            int r11 = android.content.ContentProvider.getUserIdFromUri(r13, r14)     // Catch: java.lang.SecurityException -> L38
            r10 = 1
            r7 = r15
            r8 = r16
            r6.checkGrantUriPermission_ignoreNonSystem(r7, r8, r9, r10, r11)     // Catch: java.lang.SecurityException -> L38
            android.os.UserHandle r0 = android.os.UserHandle.of(r14)     // Catch: java.lang.SecurityException -> L38
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)     // Catch: java.lang.SecurityException -> L38
            r1.L$0 = r3     // Catch: java.lang.SecurityException -> L38
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r16)     // Catch: java.lang.SecurityException -> L38
            r1.L$1 = r3     // Catch: java.lang.SecurityException -> L38
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.SecurityException -> L38
            r1.L$2 = r3     // Catch: java.lang.SecurityException -> L38
            r1.I$0 = r14     // Catch: java.lang.SecurityException -> L38
            r1.I$1 = r15     // Catch: java.lang.SecurityException -> L38
            r1.label = r5     // Catch: java.lang.SecurityException -> L38
            java.lang.Object r12 = r12.loadBitmapFromUriAsUser(r13, r0, r1)     // Catch: java.lang.SecurityException -> L38
            if (r12 != r2) goto L7a
            return r2
        L7a:
            return r12
        L7b:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Failed to get URI permission: "
            r13.<init>(r14)
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            java.lang.String r13 = "MediaDataLoader"
            android.util.Log.e(r13, r12)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.loadBitmapFromUriChecked(android.net.Uri, int, int, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* JADX WARN: Type inference failed for: r5v7, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadMediaData(java.lang.String r14, android.service.notification.StatusBarNotification r15, boolean r16, boolean r17, kotlin.coroutines.Continuation r18) {
        /*
            r13 = this;
            r0 = r18
            boolean r1 = r0 instanceof com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.C14461
            if (r1 == 0) goto L16
            r1 = r0
            com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadMediaData$1 r1 = (com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.C14461) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r7 = r1
            goto L1c
        L16:
            com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadMediaData$1 r1 = new com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadMediaData$1
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r7.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r9 = 1
            r10 = 0
            if (r1 == 0) goto L45
            if (r1 != r9) goto L3f
            java.lang.Object r14 = r7.L$3
            kotlin.jvm.internal.Ref$ObjectRef r14 = (kotlin.jvm.internal.Ref$ObjectRef) r14
            java.lang.Object r14 = r7.L$2
            kotlinx.coroutines.Deferred r14 = (kotlinx.coroutines.Deferred) r14
            java.lang.Object r14 = r7.L$1
            android.service.notification.StatusBarNotification r14 = (android.service.notification.StatusBarNotification) r14
            java.lang.Object r14 = r7.L$0
            java.lang.String r14 = (java.lang.String) r14
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.util.concurrent.CancellationException -> Lcf
            goto Lcc
        L3f:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r13)
            return r10
        L45:
            kotlin.ResultKt.throwOnFailure(r0)
            kotlinx.coroutines.CoroutineScope r11 = r13.backgroundScope
            com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadMediaData$loadMediaJob$1 r0 = new com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$loadMediaData$loadMediaJob$1
            r6 = 0
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r3 = 7
            kotlinx.coroutines.Deferred r0 = com.android.app.tracing.coroutines.CoroutineTracingKt.asyncTraced$default(r11, r10, r10, r0, r3)
            com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$$ExternalSyntheticLambda0 r3 = new com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$$ExternalSyntheticLambda0
            r3.<init>()
            r3.f$0 = r13
            r3.f$1 = r14
            r3.f$2 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.invokeOnCompletion(r3)
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            if (r4 != 0) goto L85
            java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlinx.coroutines.Job> r5 = r13.mediaProcessingJobs
            java.lang.Object r5 = r5.put(r14, r0)
            r3.element = r5
            kotlinx.coroutines.Job r5 = (kotlinx.coroutines.Job) r5
            if (r5 == 0) goto L85
            java.lang.String r6 = "New processing job incoming."
            kotlinx.coroutines.JobKt.cancel(r5, r6, r10)
        L85:
            r5 = 3
            java.lang.String r6 = "MediaDataLoader"
            boolean r5 = android.util.Log.isLoggable(r6, r5)
            if (r5 == 0) goto La9
            T r5 = r3.element
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Loading media data for "
            r11.<init>(r12)
            r11.append(r14)
            java.lang.String r12 = "... / existing job: "
            r11.append(r12)
            r11.append(r5)
            java.lang.String r5 = r11.toString()
            android.util.Log.d(r6, r5)
        La9:
            r7.L$0 = r14     // Catch: java.util.concurrent.CancellationException -> Lcf
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15)     // Catch: java.util.concurrent.CancellationException -> Lcf
            r7.L$1 = r15     // Catch: java.util.concurrent.CancellationException -> Lcf
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.util.concurrent.CancellationException -> Lcf
            r7.L$2 = r15     // Catch: java.util.concurrent.CancellationException -> Lcf
            java.lang.Object r15 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)     // Catch: java.util.concurrent.CancellationException -> Lcf
            r7.L$3 = r15     // Catch: java.util.concurrent.CancellationException -> Lcf
            r7.Z$0 = r4     // Catch: java.util.concurrent.CancellationException -> Lcf
            r5 = r17
            r7.Z$1 = r5     // Catch: java.util.concurrent.CancellationException -> Lcf
            r7.label = r9     // Catch: java.util.concurrent.CancellationException -> Lcf
            java.lang.Object r0 = r0.await(r7)     // Catch: java.util.concurrent.CancellationException -> Lcf
            if (r0 != r8) goto Lcc
            return r8
        Lcc:
            com.android.systemui.media.controls.domain.pipeline.MediaDataLoader$MediaDataLoaderResult r0 = (com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.MediaDataLoaderResult) r0     // Catch: java.util.concurrent.CancellationException -> Lcf
            return r0
        Lcf:
            com.android.systemui.media.controls.shared.MediaLogger r13 = r13.mediaLogger
            r13.logLoadingMediaDataCanceled(r14)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.MediaDataLoader.loadMediaData(java.lang.String, android.service.notification.StatusBarNotification, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object loadMediaDataForResumption(int i, MediaDescription mediaDescription, Runnable runnable, MediaData mediaData, MediaSession.Token token, String str, PendingIntent pendingIntent, String str2, Continuation continuation) {
        return CoroutineTracingKt.asyncTraced$default(this.backgroundScope, null, null, new MediaDataLoader$loadMediaDataForResumption$mediaData$1(this, i, mediaDescription, runnable, mediaData, token, str, pendingIntent, str2, null), 7).await(continuation);
    }
}
