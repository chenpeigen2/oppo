package com.oplus.systemui.media.seedling.livealert;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.recordissue.IssueRecordingState;
import com.heytap.accessory.bean.FlowControlConfig$$ExternalSyntheticOutline0;
import com.oplus.content.OplusIntent;
import com.oplus.systemui.media.livealert.MediaLiveAlertData;
import com.oplus.systemui.media.seedling.MediaSeedlingBgThread;
import com.oplus.systemui.seedlingservice.R;
import com.oplus.systemui.seedlingservice.mediaControl.MediaAction;
import com.oplus.systemui.seedlingservice.mediaControl.MediaButton;
import com.oplus.systemui.seedlingservice.mediaControl.MediaRecommendationData;
import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;
import com.oplus.systemui.seedlingservice.utils.UriExtKt;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaLiveAlertController {
    private static final String ASSET_PREFIX = "./assets/";
    public static final Companion Companion = new Companion();
    private static final String EVENT_SCHEDULE_MEDIA_SEEDLING = "scheduleForMediaSeeding";
    private static final String KEY_ALBUM_ROTATION_DIRECTION = "rotate";
    private static final String KEY_ART_FULLSCREEN_ENABLE = "immersiveFullBgEnable";
    private static final String KEY_ART_FULLSCREEN_MODE = "immersiveFullBgMode";
    private static final String KEY_BTN_ACTION_EXTRA = "actionExtra";
    private static final String KEY_BTN_ACTION_NAME = "action_name";
    private static final String KEY_BTN_ACTION_URI = "actionUri";
    private static final String KEY_BTN_ANIM = "anim";
    private static final String KEY_BTN_CLOSE_ONCE_EVENT = "CloseOnceEvent";
    private static final String KEY_BTN_CONTENT_DESC = "contentDescription";
    private static final String KEY_BTN_EVENT_TYPE = "EventType";
    private static final String KEY_BTN_MEDIA_ACTION_NAME = "MediaActionName";
    private static final String KEY_BTN_MEDIA_ACTION_SEEK = "MediaActionSeek";
    private static final String KEY_BTN_MEDIA_ACTION_TYPE = "MediaActionType";
    private static final String KEY_BTN_MEDIA_ENTRANCE = "CardEntranceEvent";
    private static final String KEY_BTN_MEDIA_ENTRANCE_STATUS_BAR = "StatusBar";
    private static final String KEY_BTN_MEDIA_EVENT = "MediaEvent";
    private static final String KEY_BTN_MEDIA_LABEL = "MediaLabel";
    private static final String KEY_BTN_MEDIA_PLAY_ID = "MediaPlayId";
    private static final String KEY_BTN_MEDIA_RECOMMENDATION = "MediaRecommendation";
    private static final String KEY_BTN_MEDIA_TOTAL_DURATION = "MediaTotalDuration";
    private static final String KEY_BTN_NAME_PROGRESS_BAR = "progress_bar";
    private static final String KEY_BTN_NEXT_ACTION = "nextAction";
    private static final String KEY_CAPSULE = "oplus.livealert.capsule";
    private static final String KEY_CAPSULE_EXTRA = "extraData";
    private static final String KEY_CAPSULE_ICON = "smallPic";
    private static final String KEY_CAPSULE_SHOW_LOTTIE = "isShowStaticLottie";
    private static final String KEY_CARD = "oplus.livealert.card";
    private static final String KEY_CARD_BTN_LIST = "btnList";
    private static final String KEY_CARD_PIC = "desPic";
    private static final String KEY_CARD_PICTURE = "picture";
    private static final String KEY_CARD_PIC_LIST = "picList";
    private static final String KEY_CARD_RIGHT_ICON = "topRightIcon";
    private static final String KEY_CARD_SLIDER_VALUE = "value";
    private static final String KEY_EXTENSION_DATA = "extensionData";
    private static final String KEY_EXTRA = "extra";
    private static final String KEY_IS_MILESTONE = "isMilestone";
    private static final String KEY_LA_OPTIONS = "oplusLiveAlertOptions";
    private static final String KEY_LYRIC = "lyric";
    private static final String KEY_LYRIC_SUPPORTED = "isLyricSupported";
    private static final String KEY_MEDIA_DATA = "oplus.mediaData";
    private static final String KEY_NEW_SIZE = "newSize";
    private static final String KEY_OLD_SIZE = "oldSize";
    private static final String KEY_OPTION_EXTENSIBLE_ACTION_MAP = "extensibleActionMap";
    private static final String KEY_OPTION_ID = "id";
    private static final String KEY_OPTION_IMMERSE_CARD_TYPE = "immersiveCardType";
    private static final String KEY_OPTION_RECEIVER_URI = "receiverUri";
    private static final String KEY_OPTION_SHOW_HOST_MAP = "showHostMap";
    private static final String KEY_OPTION_SHOW_HOST_MAP_LOCKED = "lockScreenShowHostMap";
    private static final String KEY_OPTION_SOURCE_PKG = "dataSourcePkgName";
    private static final String KEY_PLAYER_ARR = "playerArr";
    private static final String KEY_PRIMARY_ACTIVE = "active";
    private static final String KEY_PRIMARY_BACKGROUND = "background";
    private static final String KEY_PRIMARY_CONTENT = "content";
    private static final String KEY_PRIMARY_CONTENT_ICON = "iconBeforeArtist";
    private static final String KEY_PRIMARY_CONTENT_ICON_VOICE_LABEL = "smallIconBeforeArtistVoiceLabel";
    private static final String KEY_PRIMARY_CONTENT_LABEL = "contentLabel";
    private static final String KEY_PRIMARY_DATA = "primaryData";
    private static final String KEY_PRIMARY_DESC = "desc";
    private static final String KEY_PRIMARY_ICON = "icon";
    private static final String KEY_PRIMARY_INTENT = "intent";
    private static final String KEY_PRIMARY_MODEL = "processModel";
    private static final String KEY_PRIMARY_MODEL_NORMAL = "normal";
    private static final String KEY_PRIMARY_PKG = "pkg";
    private static final String KEY_PRIMARY_PROGRESS = "progress";
    private static final String KEY_PRIMARY_PROGRESS_CURRENT = "currentTime";
    private static final String KEY_PRIMARY_PROGRESS_TOTAL = "duration";
    private static final String KEY_RESULT_CODE = "resultCode";
    private static final String KEY_SBN_KEY = "key";
    private static final String KEY_SEEKBAR_AVAILABLE = "seekAvailable";
    private static final String KEY_SEEKBAR_ENABLE = "seekEnable";
    private static final String KEY_SHAPE_ARTWORK = "shapeArtWork";
    private static final String KEY_TITLE = "title";
    private static final String KEY_UNIQUE_ID = "uniqueId";
    private static final String KEY_USER_ID = "userId";
    private static final String LOTTIE_PAUSE = "images/pauseTransitionDark.json";
    private static final String LOTTIE_PAUSE_SPOTIFY = "images/spotifyTransitionToPlay.json";
    private static final String LOTTIE_PLAY = "images/playTransitionDark.json";
    private static final String LOTTIE_PLAY_SPOTIFY = "images/spotifyTransitionToPause.json";
    private static final String MEDIA_ACTION = "com.oplus.systemui.seedling.livealert.LiveAlertPendingIntentService";
    private static final String MEDIA_PROVIDER = "com.oplus.systemui.media.seedling.livealert.MediaLiveAlertProvider";
    private static final String MEDIA_SERVICE_ID = "268452006";
    private static final String METHOD_CANCEL = "cancelLiveAlert";
    private static final String METHOD_SEND = "sendLiveAlert";
    private static final String PROVIDER = "com.oplus.card.server.systemui.provider";
    private static final String SPOTIFY_PACKAGE_NAME = "com.spotify.music";
    private static final String TAG = "MediaLiveAlertController";

    @SuppressLint({"StaticFieldLeak"})
    private static MediaLiveAlertController instance;
    public final boolean isExpRegion;
    public boolean isPackageChangeRegistered;
    public int mediaCurrentState;
    private final MediaLiveAlertController$packageChangeReceiver$1 packageChangeReceiver;
    private StatusBarNotification sbn;
    private final Runnable scheduleMediaSeedingEndRunnable;
    private final Runnable statusBarTimeoutRunnable;
    private final Context sysContext;
    private CopyOnWriteArrayList<SeedlingMediaData> mediaDataList = new CopyOnWriteArrayList<>();
    private final Handler myHandler = new Handler(MediaSeedlingBgThread.INSTANCE.getThreadLooper());
    private MediaLiveAlertData mediaLiveAlertData = new MediaLiveAlertData(CollectionsKt__CollectionsKt.emptyList(), false, true, true, false, false, false, false, false, false, false, true, false, false, false, false);
    private final Map<String, PendingIntent> activityIntentMap = new LinkedHashMap();
    private String timeStamp = String.valueOf(System.currentTimeMillis());
    public boolean isMediaCardDestroy = true;
    private String lastStatusBarPlayerId = "";
    public boolean showOnStatusBar = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MediaLiveAlertController getInstance(Context context) {
            MediaLiveAlertController mediaLiveAlertController;
            MediaLiveAlertController mediaLiveAlertController2 = MediaLiveAlertController.instance;
            if (mediaLiveAlertController2 != null) {
                return mediaLiveAlertController2;
            }
            synchronized (this) {
                mediaLiveAlertController = MediaLiveAlertController.instance;
                if (mediaLiveAlertController == null) {
                    mediaLiveAlertController = new MediaLiveAlertController(context);
                    MediaLiveAlertController.instance = mediaLiveAlertController;
                }
            }
            return mediaLiveAlertController;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.livealert.MediaLiveAlertController$cancel$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Object $bundle;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ MediaLiveAlertController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() throws NumberFormatException {
            switch (this.$r8$classId) {
                case 0:
                    Bundle bundle = (Bundle) this.$bundle;
                    String string = bundle != null ? bundle.getString("key", "") : null;
                    StatusBarNotification statusBarNotification = this.this$0.sbn;
                    String key = statusBarNotification != null ? statusBarNotification.getKey() : null;
                    boolean z = this.this$0.isMediaCardDestroy;
                    StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("cancel-", key, IssueRecordingState.TAG_TITLE_DELIMITER, string, ", ");
                    sbM.append(z);
                    OplusNotificationLogger.logMediaSeedling(MediaLiveAlertController.TAG, sbM.toString());
                    StatusBarNotification statusBarNotification2 = this.this$0.sbn;
                    if (Intrinsics.areEqual(string, statusBarNotification2 != null ? statusBarNotification2.getKey() : null)) {
                        MediaLiveAlertController.access$closeThisEvent(this.this$0);
                        MediaLiveAlertController.access$onDestroy(this.this$0);
                        break;
                    }
                    break;
                case 1:
                    Bundle bundle2 = (Bundle) this.$bundle;
                    String string2 = bundle2 != null ? bundle2.getString("key", "") : null;
                    StatusBarNotification statusBarNotification3 = this.this$0.sbn;
                    String key2 = statusBarNotification3 != null ? statusBarNotification3.getKey() : null;
                    boolean z2 = this.this$0.isMediaCardDestroy;
                    StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("destroy-", key2, IssueRecordingState.TAG_TITLE_DELIMITER, string2, ", ");
                    sbM2.append(z2);
                    OplusNotificationLogger.logMediaSeedling(MediaLiveAlertController.TAG, sbM2.toString());
                    StatusBarNotification statusBarNotification4 = this.this$0.sbn;
                    if (Intrinsics.areEqual(string2, statusBarNotification4 != null ? statusBarNotification4.getKey() : null)) {
                        MediaLiveAlertController.access$onDestroy(this.this$0);
                        break;
                    }
                    break;
                case 2:
                    int i = ((Bundle) this.$bundle).getInt(MediaLiveAlertController.KEY_OLD_SIZE);
                    int i2 = ((Bundle) this.$bundle).getInt(MediaLiveAlertController.KEY_NEW_SIZE);
                    String string3 = ((Bundle) this.$bundle).getString("key");
                    StringBuilder sbM3 = FloatList$$ExternalSyntheticOutline0.m("onSizeChange, oldSize=", i, i2, ", newSize=", ", sbnKey=");
                    sbM3.append(string3);
                    OplusNotificationLogger.logMediaSeedling(MediaLiveAlertController.TAG, sbM3.toString());
                    StatusBarNotification statusBarNotification5 = this.this$0.sbn;
                    if (!Intrinsics.areEqual(string3, statusBarNotification5 != null ? statusBarNotification5.getKey() : null)) {
                        OplusNotificationLogger.logMediaSeedling(MediaLiveAlertController.TAG, "sbn key is not available, ignore");
                        break;
                    } else if (i2 == 1 || i2 == 3) {
                        MediaLiveAlertController mediaLiveAlertController = this.this$0;
                        if (mediaLiveAlertController.mediaCurrentState != i2) {
                            mediaLiveAlertController.mediaCurrentState = i2;
                            mediaLiveAlertController.myHandler.removeCallbacks(this.this$0.statusBarTimeoutRunnable);
                            this.this$0.sendLiveAlertData(MediaLiveAlertController.METHOD_SEND);
                            break;
                        }
                    }
                    break;
                default:
                    this.this$0.mediaLiveAlertData = (MediaLiveAlertData) this.$bundle;
                    MediaLiveAlertController.access$updateNotificationMediaDataList(this.this$0, ((MediaLiveAlertData) this.$bundle).getMediaData());
                    boolean zIsEmpty = this.this$0.mediaDataList.isEmpty();
                    MediaLiveAlertController mediaLiveAlertController2 = this.this$0;
                    if (!zIsEmpty) {
                        mediaLiveAlertController2.sendLiveAlertData(MediaLiveAlertController.METHOD_SEND);
                        break;
                    } else {
                        MediaLiveAlertController.access$closeThisEvent(mediaLiveAlertController2);
                        break;
                    }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.livealert.MediaLiveAlertController$release$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    public final class RunnableC20971 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ MediaLiveAlertController this$0;

        public /* synthetic */ RunnableC20971(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() throws NumberFormatException {
            switch (this.$r8$classId) {
                case 0:
                    StatusBarNotification statusBarNotification = this.this$0.sbn;
                    String key = statusBarNotification != null ? statusBarNotification.getKey() : null;
                    OplusNotificationLogger.logMediaSeedling(MediaLiveAlertController.TAG, "release-" + key + IssueRecordingState.TAG_TITLE_DELIMITER + this.this$0.isMediaCardDestroy);
                    MediaLiveAlertController.access$closeThisEvent(this.this$0);
                    MediaLiveAlertController.access$onDestroy(this.this$0);
                    MediaLiveAlertController.access$unregisterPackageChangeListener(this.this$0);
                    break;
                default:
                    MediaLiveAlertController mediaLiveAlertController = this.this$0;
                    mediaLiveAlertController.showOnStatusBar = false;
                    mediaLiveAlertController.sendLiveAlertData(MediaLiveAlertController.METHOD_SEND);
                    break;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [com.oplus.systemui.media.seedling.livealert.MediaLiveAlertController$packageChangeReceiver$1] */
    public MediaLiveAlertController(Context context) {
        this.sysContext = context;
        RunnableC20971 runnableC20971 = new RunnableC20971(1);
        runnableC20971.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarTimeoutRunnable = runnableC20971;
        this.scheduleMediaSeedingEndRunnable = MediaLiveAlertController$scheduleMediaSeedingEndRunnable$1.INSTANCE;
        this.packageChangeReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.media.seedling.livealert.MediaLiveAlertController$packageChangeReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) throws NumberFormatException {
                Uri data;
                String schemeSpecificPart;
                Bundle extras;
                if (intent == null || (data = intent.getData()) == null || (schemeSpecificPart = data.getSchemeSpecificPart()) == null || (extras = intent.getExtras()) == null) {
                    return;
                }
                int i = extras.getInt("android.intent.extra.UID");
                String action = intent.getAction();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "onReceive ", schemeSpecificPart, " ", " ");
                sbM4621m.append(action);
                OplusNotificationLogger.logMediaSeedling("MediaLiveAlertController", sbM4621m.toString());
                String strM = PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(UserHandle.getUserId(i), schemeSpecificPart, "#");
                if (this.this$0.activityIntentMap.containsKey(strM)) {
                    this.this$0.activityIntentMap.remove(strM);
                    this.this$0.sendLiveAlertData("sendLiveAlert");
                }
            }
        };
        this.mediaCurrentState = 1;
        this.isExpRegion = true ^ TextUtils.equals(SystemProperties.get("ro.oplus.image.system_ext.area", "domestic"), "domestic");
    }

    public static final void access$closeThisEvent(MediaLiveAlertController mediaLiveAlertController) {
        if (mediaLiveAlertController.sendLiveAlertData(METHOD_CANCEL)) {
            mediaLiveAlertController.timeStamp = String.valueOf(System.currentTimeMillis());
        }
        mediaLiveAlertController.myHandler.removeCallbacks(mediaLiveAlertController.statusBarTimeoutRunnable);
    }

    public static final void access$onDestroy(MediaLiveAlertController mediaLiveAlertController) {
        if (mediaLiveAlertController.isMediaCardDestroy) {
            return;
        }
        mediaLiveAlertController.activityIntentMap.clear();
        mediaLiveAlertController.isMediaCardDestroy = true;
        mediaLiveAlertController.myHandler.removeCallbacks(mediaLiveAlertController.statusBarTimeoutRunnable);
        mediaLiveAlertController.myHandler.removeCallbacks(mediaLiveAlertController.scheduleMediaSeedingEndRunnable);
        OplusSysUiSchedMgr.Companion.getInstance().schedForSeedlingEventTriggered(false, EVENT_SCHEDULE_MEDIA_SEEDLING);
    }

    public static final void access$unregisterPackageChangeListener(MediaLiveAlertController mediaLiveAlertController) {
        if (mediaLiveAlertController.isPackageChangeRegistered) {
            ((BroadcastDispatcher) DependencyEx.sDependency.getDependency(BroadcastDispatcher.class)).unregisterReceiverForUser(mediaLiveAlertController.packageChangeReceiver, UserHandle.ALL);
            mediaLiveAlertController.isPackageChangeRegistered = false;
        }
    }

    public static final void access$updateNotificationMediaDataList(MediaLiveAlertController mediaLiveAlertController, List list) {
        int i = 0;
        if (!mediaLiveAlertController.mediaLiveAlertData.isShowKeyguard) {
            mediaLiveAlertController.mediaDataList.clear();
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                SeedlingMediaData seedlingMediaData = (SeedlingMediaData) obj;
                if (mediaLiveAlertController.mediaDataList.size() >= 3) {
                    return;
                }
                mediaLiveAlertController.mediaDataList.add(seedlingMediaData);
                i = i2;
            }
            return;
        }
        List list2 = list;
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (Object obj2 : list2) {
            linkedHashMap.put(((SeedlingMediaData) obj2).getPlayerId(), obj2);
        }
        CopyOnWriteArrayList<SeedlingMediaData> copyOnWriteArrayList = mediaLiveAlertController.mediaDataList;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            SeedlingMediaData seedlingMediaData2 = (SeedlingMediaData) linkedHashMap.get(((SeedlingMediaData) it.next()).getPlayerId());
            if (seedlingMediaData2 != null) {
                arrayList.add(seedlingMediaData2);
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        for (Object obj3 : list2) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            SeedlingMediaData seedlingMediaData3 = (SeedlingMediaData) obj3;
            if (mutableList.size() < 3) {
                List list3 = mutableList;
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    mutableList.add(seedlingMediaData3);
                } else {
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(((SeedlingMediaData) it2.next()).getPlayerId(), seedlingMediaData3.getPlayerId())) {
                            break;
                        }
                    }
                    mutableList.add(seedlingMediaData3);
                }
            }
            i = i3;
        }
        mediaLiveAlertController.mediaDataList.clear();
        mediaLiveAlertController.mediaDataList.addAll(mutableList);
    }

    public static int choosePlayOrPauseButtonDefaultIconSrc(boolean z, boolean z2, MediaAction mediaAction) {
        return !z ? (!z2 || mediaAction == null) ? z2 ? R.drawable.pause_dark_disable : mediaAction != null ? R.drawable.play_dark : R.drawable.play_dark_disable : R.drawable.pause_dark : (!z2 || mediaAction == null) ? z2 ? R.drawable.spotify_pause_dark_disable : mediaAction != null ? R.drawable.spotify_play_dark : R.drawable.spotify_play_dark_disable : R.drawable.spotify_pause_dark;
    }

    public static Notification.Action createMediaButton(Icon icon, String str, String str2, MediaAction mediaAction, String str3, Notification.Action action) {
        Bundle bundleCreateMediaButtonActionExtra = createMediaButtonActionExtra(str2, mediaAction);
        String str4 = bundleCreateMediaButtonActionExtra != null ? MEDIA_PROVIDER : null;
        Notification.Action.Builder builder = new Notification.Action.Builder(icon, str, (PendingIntent) null);
        Bundle bundle = new Bundle();
        bundle.putString(KEY_BTN_ACTION_URI, str4);
        bundle.putBundle(KEY_BTN_ACTION_EXTRA, bundleCreateMediaButtonActionExtra);
        bundle.putString("title", str);
        bundle.putString(KEY_BTN_ACTION_NAME, str2);
        bundle.putString(KEY_BTN_CONTENT_DESC, str);
        bundle.putString(KEY_BTN_ANIM, str3 != null ? StringsKt__StringsKt.removePrefix(str3, (CharSequence) ASSET_PREFIX) : null);
        bundle.putParcelable(KEY_BTN_NEXT_ACTION, action);
        return builder.addExtras(bundle).build();
    }

    public static Bundle createMediaButtonActionExtra(String str, MediaAction mediaAction) {
        if (mediaAction == null || mediaAction.getButtonName() == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("EventType", "MediaEvent");
        bundle.putString("MediaEvent", "MediaEvent");
        bundle.putString(KEY_BTN_MEDIA_ACTION_TYPE, KEY_BTN_MEDIA_ACTION_NAME);
        bundle.putString(KEY_BTN_MEDIA_ACTION_NAME, mediaAction.getButtonName());
        bundle.putString(KEY_BTN_MEDIA_ENTRANCE, "StatusBar");
        bundle.putString(KEY_BTN_MEDIA_PLAY_ID, str);
        return bundle;
    }

    public static Notification.Action createMediaCustomButton(String str, MediaAction mediaAction, Context context) {
        HashMap<String, Pair<String, Uri>> iconMap;
        Pair<String, Uri> pair;
        Uri second;
        String animRes = mediaAction != null ? mediaAction.getAnimRes() : null;
        Icon iconResolveStaticButtonIcon = resolveStaticButtonIcon(mediaAction, context, animRes, (mediaAction == null || (iconMap = mediaAction.getIconMap()) == null || (pair = iconMap.get("Default")) == null || (second = pair.getSecond()) == null) ? null : UriExtKt.toResourceId(second));
        if ((iconResolveStaticButtonIcon == null && (animRes == null || animRes.length() == 0)) || mediaAction == null) {
            return new Notification.Action.Builder((Icon) null, (CharSequence) null, (PendingIntent) null).build();
        }
        String voiceLabel = mediaAction.getVoiceLabel();
        Notification.Action.Builder builder = new Notification.Action.Builder(iconResolveStaticButtonIcon, voiceLabel, (PendingIntent) null);
        Bundle bundleM = FlowControlConfig$$ExternalSyntheticOutline0.m(KEY_BTN_ACTION_URI, MEDIA_PROVIDER);
        bundleM.putBundle(KEY_BTN_ACTION_EXTRA, createMediaButtonActionExtra(str, mediaAction));
        bundleM.putString("title", voiceLabel);
        bundleM.putString(KEY_BTN_ACTION_NAME, str);
        bundleM.putString(KEY_BTN_CONTENT_DESC, voiceLabel);
        bundleM.putString(KEY_BTN_ANIM, animRes != null ? StringsKt__StringsKt.removePrefix(animRes, (CharSequence) ASSET_PREFIX) : null);
        Notification.Action actionBuild = builder.addExtras(bundleM).build();
        actionBuild.getClass();
        return actionBuild;
    }

    public static Icon resolveStaticButtonIcon(MediaAction mediaAction, Context context, String str, Integer num) {
        Icon icon;
        if (str != null && str.length() != 0) {
            return null;
        }
        if (mediaAction != null && (icon = mediaAction.getIcon()) != null) {
            return icon;
        }
        if (num != null) {
            return Icon.createWithResource(context, num.intValue());
        }
        return null;
    }

    public final void cancel(Bundle bundle) {
        Handler handler = this.myHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$bundle = bundle;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    public final void destroy(Bundle bundle) {
        Handler handler = this.myHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.$bundle = bundle;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    public final void onEventForLiveAlert(MediaLiveAlertData mediaLiveAlertData) {
        Handler handler = this.myHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(3);
        anonymousClass1.this$0 = this;
        anonymousClass1.$bundle = mediaLiveAlertData;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    public final void onSizeChange(Bundle bundle) {
        Handler handler = this.myHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.$bundle = bundle;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    public final void release() {
        Handler handler = this.myHandler;
        RunnableC20971 runnableC20971 = new RunnableC20971(0);
        runnableC20971.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(runnableC20971);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007d A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:30:0x0077, B:32:0x007d, B:35:0x0086, B:38:0x008d, B:29:0x006f, B:17:0x003d, B:19:0x0045, B:23:0x005a, B:27:0x0066), top: B:45:0x003b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean sendDataToPlugin(java.lang.String r11, android.service.notification.StatusBarNotification r12) {
        /*
            r10 = this;
            r0 = 0
            if (r12 == 0) goto L8
            java.lang.String r1 = r12.getKey()
            goto L9
        L8:
            r1 = r0
        L9:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "sendDataToPlugin, method="
            r2.<init>(r3)
            r2.append(r11)
            java.lang.String r3 = ", notification.key="
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "MediaLiveAlertController"
            com.oplusos.systemui.notification.logger.OplusNotificationLogger.logMediaSeedling(r2, r1)
            r3 = 4096(0x1000, double:2.0237E-320)
            boolean r5 = android.os.Trace.isTagEnabled(r3)
            if (r5 == 0) goto L2e
            goto L2f
        L2e:
            r1 = r0
        L2f:
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L35
            r7 = r5
            goto L36
        L35:
            r7 = r6
        L36:
            if (r7 == 0) goto L3b
            com.android.app.tracing.TraceUtilsKt.beginSlice(r3, r1)
        L3b:
            if (r12 == 0) goto L58
            android.content.Context r10 = r10.sysContext     // Catch: java.lang.Throwable -> L56
            android.content.ContentResolver r10 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L56
            if (r10 == 0) goto L58
            java.lang.String r1 = "com.oplus.card.server.systemui.provider"
            android.os.Bundle r8 = new android.os.Bundle     // Catch: java.lang.Throwable -> L56
            r8.<init>()     // Catch: java.lang.Throwable -> L56
            java.lang.String r9 = "content"
            r8.putParcelable(r9, r12)     // Catch: java.lang.Throwable -> L56
            android.os.Bundle r0 = r10.call(r1, r11, r0, r8)     // Catch: java.lang.Throwable -> L56
            goto L58
        L56:
            r10 = move-exception
            goto L6f
        L58:
            if (r0 == 0) goto L65
            java.lang.String r10 = "resultCode"
            int r10 = r0.getInt(r10, r6)     // Catch: java.lang.Throwable -> L56
            r11 = -1
            if (r10 != r11) goto L65
            goto L66
        L65:
            r5 = r6
        L66:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Throwable -> L56
            java.lang.Object r10 = kotlin.Result.m10817constructorimpl(r10)     // Catch: java.lang.Throwable -> L56
            goto L77
        L6f:
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)     // Catch: java.lang.Throwable -> L84
            java.lang.Object r10 = kotlin.Result.m10817constructorimpl(r10)     // Catch: java.lang.Throwable -> L84
        L77:
            java.lang.Throwable r11 = kotlin.Result.m10818exceptionOrNullimpl(r10)     // Catch: java.lang.Throwable -> L84
            if (r11 == 0) goto L86
            java.lang.String r11 = "provider call sendLiveAlert failure"
            com.oplusos.systemui.notification.logger.OplusNotificationLogger.logMediaSeedling(r2, r11)     // Catch: java.lang.Throwable -> L84
            goto L86
        L84:
            r10 = move-exception
            goto L99
        L86:
            java.lang.Boolean r11 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L84
            boolean r12 = r10 instanceof kotlin.Result.Failure     // Catch: java.lang.Throwable -> L84
            if (r12 == 0) goto L8d
            r10 = r11
        L8d:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L84
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L84
            if (r7 == 0) goto L98
            android.os.Trace.traceEnd(r3)
        L98:
            return r10
        L99:
            if (r7 == 0) goto L9e
            android.os.Trace.traceEnd(r3)
        L9e:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.seedling.livealert.MediaLiveAlertController.sendDataToPlugin(java.lang.String, android.service.notification.StatusBarNotification):boolean");
    }

    public final boolean sendLiveAlertData(String str) throws NumberFormatException {
        CopyOnWriteArrayList<SeedlingMediaData> copyOnWriteArrayList;
        int i;
        String string;
        Notification notification;
        Iterator<SeedlingMediaData> it;
        SeedlingMediaData seedlingMediaData;
        Bundle bundle;
        String str2;
        Notification.Builder builder;
        char c;
        long j;
        String str3;
        PendingIntent activityAsUser;
        Parcelable parcelable;
        String string2;
        Icon appIcon;
        String string3;
        String voiceLabel;
        String voiceLabel2;
        String voiceLabel3;
        String str4;
        boolean z;
        String str5;
        Iterator it2;
        String str6;
        String str7;
        String voiceLabel4;
        MediaLiveAlertController mediaLiveAlertController = this;
        if (mediaLiveAlertController.isMediaCardDestroy) {
            mediaLiveAlertController.isMediaCardDestroy = !mediaLiveAlertController.mediaLiveAlertData.getAllowCreateCard();
        }
        boolean z2 = mediaLiveAlertController.isMediaCardDestroy;
        String str8 = TAG;
        if (z2) {
            OplusNotificationLogger.logMediaSeedling(TAG, "Media liveAlert is already destroy");
            return false;
        }
        if (mediaLiveAlertController.mediaDataList.isEmpty() && str.equals(METHOD_SEND)) {
            OplusNotificationLogger.logMediaSeedling(TAG, "Media liveAlert is empty");
            return false;
        }
        int currentUserId = OsBinderCacheUtils.getCurrentUserId();
        int userId = mediaLiveAlertController.sysContext.getUserId();
        Context contextCreateContextAsUser = mediaLiveAlertController.sysContext;
        if (currentUserId != userId) {
            contextCreateContextAsUser = contextCreateContextAsUser.createContextAsUser(UserHandle.of(currentUserId), 4);
        }
        Context context = contextCreateContextAsUser;
        CopyOnWriteArrayList<SeedlingMediaData> copyOnWriteArrayList2 = mediaLiveAlertController.mediaDataList;
        MediaLiveAlertData mediaLiveAlertData = mediaLiveAlertController.mediaLiveAlertData;
        String packageName = context.getPackageName();
        int i2 = Integer.parseInt("268452006");
        String str9 = mediaLiveAlertController.timeStamp;
        Notification.Builder builder2 = new Notification.Builder(context, "268452006");
        builder2.setStyle(new Notification.MediaStyle());
        builder2.setSmallIcon(R.drawable.app_icon_dark);
        builder2.setAutoCancel(false);
        Bundle bundle2 = new Bundle();
        SeedlingMediaData seedlingMediaData2 = (SeedlingMediaData) CollectionsKt___CollectionsKt.firstOrNull((List) copyOnWriteArrayList2);
        String str10 = MEDIA_PROVIDER;
        Notification.Builder builder3 = builder2;
        if (seedlingMediaData2 == null) {
            string = "";
            copyOnWriteArrayList = copyOnWriteArrayList2;
        } else {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            if (SeedlingMediaData.Companion.isPlayState(seedlingMediaData2.getState())) {
                copyOnWriteArrayList = copyOnWriteArrayList2;
                mediaLiveAlertController.lastStatusBarPlayerId = seedlingMediaData2.getPlayerId();
                mediaLiveAlertController.showOnStatusBar = true;
                mediaLiveAlertController.myHandler.removeCallbacks(mediaLiveAlertController.statusBarTimeoutRunnable);
            } else {
                if (mediaLiveAlertController.mediaCurrentState == 1 && !mediaLiveAlertController.myHandler.hasCallbacks(mediaLiveAlertController.statusBarTimeoutRunnable) && mediaLiveAlertController.showOnStatusBar) {
                    copyOnWriteArrayList = copyOnWriteArrayList2;
                    mediaLiveAlertController.myHandler.postDelayed(mediaLiveAlertController.statusBarTimeoutRunnable, 5000L);
                } else {
                    copyOnWriteArrayList = copyOnWriteArrayList2;
                }
                if (!Intrinsics.areEqual(mediaLiveAlertController.lastStatusBarPlayerId, seedlingMediaData2.getPlayerId())) {
                    mediaLiveAlertController.showOnStatusBar = false;
                }
            }
            if (mediaLiveAlertData.isMediaSeedlingShowOnStatusBar && mediaLiveAlertController.showOnStatusBar) {
                jSONArray.put(8);
            }
            if (mediaLiveAlertData.getShouldNotificationSeedlingCardHidden()) {
                i = 16;
            } else {
                i = 16;
                jSONArray.put(16);
            }
            if (mediaLiveAlertData.isUmsSeedlingShowOnLockScreen) {
                jSONArray2.put(i);
            }
            string = new JSONObject().put("id", seedlingMediaData2.getPlayerId()).put("dataSourcePkgName", seedlingMediaData2.getPackageName()).put("isMilestone", mediaLiveAlertData.isMilestone || mediaLiveAlertData.isUpdateMedia).put("showHostMap", jSONArray).put("lockScreenShowHostMap", jSONArray2).put("extensibleActionMap", new JSONObject().put("immersiveCardType", 2).put(KEY_OPTION_RECEIVER_URI, MEDIA_PROVIDER)).put("userId", seedlingMediaData2.getUserId()).toString();
            MediaLiveAlertController$createLiveAlertOptions$1 mediaLiveAlertController$createLiveAlertOptions$1 = new MediaLiveAlertController$createLiveAlertOptions$1();
            mediaLiveAlertController$createLiveAlertOptions$1.$optionJson = string;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaSeedlingDebug(TAG, mediaLiveAlertController$createLiveAlertOptions$1);
        }
        bundle2.putString(KEY_LA_OPTIONS, string);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator<SeedlingMediaData> it3 = copyOnWriteArrayList.iterator();
        while (it3.hasNext()) {
            SeedlingMediaData next = it3.next();
            Bundle bundle3 = new Bundle();
            String strM = PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(next.getUserId(), next.getPackageName(), "#");
            if (mediaLiveAlertController.activityIntentMap.containsKey(strM)) {
                parcelable = (PendingIntent) mediaLiveAlertController.activityIntentMap.get(strM);
                it = it3;
                seedlingMediaData = next;
                bundle = bundle2;
                str2 = str10;
                builder = builder3;
                c = 16;
                j = 1000;
                str3 = str9;
            } else {
                if (mediaLiveAlertController.isPackageChangeRegistered) {
                    it = it3;
                } else {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addDataScheme("package");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    it = it3;
                    BroadcastDispatcher.registerReceiverWithHandler$default((BroadcastDispatcher) DependencyEx.sDependency.getDependency(BroadcastDispatcher.class), mediaLiveAlertController.packageChangeReceiver, intentFilter, mediaLiveAlertController.myHandler, UserHandle.ALL, 0, 48);
                    mediaLiveAlertController.isPackageChangeRegistered = true;
                }
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(next.getPackageName());
                if (launchIntentForPackage != null) {
                    OplusIntent.setOplusFlags(launchIntentForPackage, 2048);
                    UserHandle userHandleOf = UserHandle.of(next.getUserId());
                    bundle = bundle2;
                    seedlingMediaData = next;
                    builder = builder3;
                    c = 16;
                    j = 1000;
                    str3 = str9;
                    str2 = str10;
                    activityAsUser = PendingIntent.getActivityAsUser(context, 0, launchIntentForPackage, 201326592, null, userHandleOf);
                } else {
                    seedlingMediaData = next;
                    bundle = bundle2;
                    str2 = str10;
                    builder = builder3;
                    c = 16;
                    j = 1000;
                    str3 = str9;
                    activityAsUser = null;
                }
                mediaLiveAlertController.activityIntentMap.put(strM, activityAsUser);
                parcelable = activityAsUser;
            }
            Bundle bundle4 = new Bundle();
            Bundle bundle5 = new Bundle();
            Bundle bundle6 = new Bundle();
            Icon artworkIcon = seedlingMediaData.getArtworkIcon();
            if (artworkIcon == null) {
                artworkIcon = Icon.createWithResource(context, R.drawable.artwork_dark);
            }
            bundle6.putParcelable(KEY_CAPSULE_ICON, artworkIcon);
            boolean z3 = mediaLiveAlertController.isExpRegion;
            if (z3) {
                string2 = context.getString(R.string.shapeArtworkRoundRectangle);
                string2.getClass();
            } else {
                string2 = context.getString(R.string.shapeArtworkCircle);
                string2.getClass();
            }
            bundle6.putString(KEY_SHAPE_ARTWORK, string2);
            String str11 = packageName;
            bundle6.putString(KEY_ALBUM_ROTATION_DIRECTION, seedlingMediaData.getAlbumRotationDirection());
            bundle5.putParcelable(KEY_PRIMARY_ICON, bundle6);
            SeedlingMediaData.Companion companion = SeedlingMediaData.Companion;
            int i3 = i2;
            bundle5.putBoolean(KEY_PRIMARY_ACTIVE, companion.isPlayState(companion.isConnectingState(seedlingMediaData.getState()) ? seedlingMediaData.getOldState() : seedlingMediaData.getState()));
            bundle4.putParcelable(KEY_PRIMARY_DATA, bundle5);
            Bundle bundle7 = new Bundle();
            String str12 = str8;
            bundle7.putBoolean(KEY_CAPSULE_SHOW_LOTTIE, false);
            bundle4.putParcelable(KEY_CAPSULE_EXTRA, bundle7);
            CharSequence song = seedlingMediaData.getSong();
            if (song != null) {
                bundle4.putString(KEY_PRIMARY_DESC, song.toString());
            }
            bundle4.putString(KEY_PRIMARY_BACKGROUND, seedlingMediaData.getArtworkBgColor());
            bundle4.putParcelable(KEY_PRIMARY_INTENT, parcelable);
            ArrayList<? extends Parcelable> arrayList2 = arrayList;
            bundle3.putParcelable(KEY_CAPSULE, bundle4);
            Bundle bundle8 = new Bundle();
            Bundle bundle9 = new Bundle();
            if ("com.spotify.music".equals(seedlingMediaData.getPackageName())) {
                appIcon = Icon.createWithResource(context, R.drawable.spotify_logo);
            } else {
                appIcon = seedlingMediaData.getAppIcon();
                if (appIcon == null) {
                    appIcon = Icon.createWithResource(context, R.drawable.app_icon_dark);
                }
            }
            appIcon.getClass();
            Parcelable parcelable2 = parcelable;
            Bundle bundle10 = new Bundle();
            Icon artworkIcon2 = seedlingMediaData.getArtworkIcon();
            if (artworkIcon2 == null) {
                artworkIcon2 = Icon.createWithResource(context, R.drawable.artwork_dark);
            }
            bundle10.putParcelable(KEY_CARD_PICTURE, artworkIcon2);
            if (z3) {
                string3 = context.getString(R.string.shapeArtworkRoundRectangle);
                string3.getClass();
            } else {
                string3 = context.getString(R.string.shapeArtworkCircle);
                string3.getClass();
            }
            bundle10.putString(KEY_SHAPE_ARTWORK, string3);
            bundle10.putString(KEY_ALBUM_ROTATION_DIRECTION, seedlingMediaData.getAlbumRotationDirection());
            bundle9.putParcelable(KEY_PRIMARY_ICON, bundle10);
            bundle9.putString(KEY_ALBUM_ROTATION_DIRECTION, seedlingMediaData.getAlbumRotationDirection());
            Bundle bundle11 = new Bundle();
            bundle11.putParcelable(KEY_CARD_RIGHT_ICON, appIcon);
            bundle9.putParcelable(KEY_CARD_PIC, bundle11);
            String song2 = seedlingMediaData.getLyricData().getSong();
            if (song2 == null) {
                CharSequence song3 = seedlingMediaData.getSong();
                song2 = song3 != null ? song3.toString() : null;
            }
            bundle9.putString("title", song2);
            String artist = seedlingMediaData.getLyricData().getArtist();
            if (artist == null) {
                CharSequence artist2 = seedlingMediaData.getArtist();
                artist = artist2 != null ? artist2.toString() : null;
            }
            bundle9.putString(KEY_PRIMARY_CONTENT, artist);
            Bundle bundle12 = new Bundle();
            if (seedlingMediaData.isSpotifyWhichSupportsOplusMediaController() && seedlingMediaData.isRecommendation()) {
                bundle12.putParcelable(KEY_PRIMARY_CONTENT_ICON, Icon.createWithResource(context, R.drawable.spotify_enhancebadge));
                bundle12.putString(KEY_PRIMARY_CONTENT_ICON_VOICE_LABEL, context.getString(R.string.spotify_smart_shuffle_voice_label));
            }
            bundle9.putParcelable(KEY_PRIMARY_CONTENT_LABEL, bundle12);
            long jComputerPosition = seedlingMediaData.computerPosition();
            Bundle bundleM = CommunalWidgetHost$$ExternalSyntheticOutline0.m(seedlingMediaData.getDuration() > 0 ? MathKt.roundToInt((jComputerPosition * 1000.0f) / seedlingMediaData.getDuration()) : 0, "value");
            bundleM.putBoolean(KEY_SEEKBAR_AVAILABLE, seedlingMediaData.getSeekAvailable());
            bundleM.putBoolean(KEY_SEEKBAR_ENABLE, seedlingMediaData.getSeekEnable());
            bundleM.putLong(KEY_PRIMARY_PROGRESS_CURRENT, jComputerPosition);
            bundleM.putLong(KEY_PRIMARY_PROGRESS_TOTAL, seedlingMediaData.getDuration() / j);
            bundle9.putParcelable("progress", bundleM);
            bundle9.putString(KEY_PRIMARY_MODEL, KEY_PRIMARY_MODEL_NORMAL);
            bundle9.putString("pkg", seedlingMediaData.getPackageName());
            bundle9.putBoolean(KEY_PRIMARY_ACTIVE, companion.isPlayState(companion.isConnectingState(seedlingMediaData.getState()) ? seedlingMediaData.getOldState() : seedlingMediaData.getState()));
            bundle8.putParcelable(KEY_PRIMARY_DATA, bundle9);
            Bundle bundle13 = new Bundle();
            ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(6);
            boolean zEquals = "com.spotify.music".equals(seedlingMediaData.getPackageName());
            MediaButton mediaButton = seedlingMediaData.getMediaButton();
            MediaAction prevOrCustom = mediaButton != null ? mediaButton.getPrevOrCustom() : null;
            String animRes = prevOrCustom != null ? prevOrCustom.getAnimRes() : null;
            Icon iconResolveStaticButtonIcon = resolveStaticButtonIcon(prevOrCustom, context, animRes, Integer.valueOf(zEquals ? R.drawable.spotify_previous_dark_disable : R.drawable.previous_dark_disable));
            String string4 = zEquals ? context.getString(R.string.controls_media_button_prev_disabled) : seedlingMediaData.getVoiceLabel();
            string4.getClass();
            if (prevOrCustom == null || (voiceLabel = prevOrCustom.getVoiceLabel()) == null) {
                voiceLabel = string4;
            }
            arrayList3.add(0, createMediaButton(iconResolveStaticButtonIcon, voiceLabel, seedlingMediaData.getPlayerId(), prevOrCustom, animRes, null));
            MediaButton mediaButton2 = seedlingMediaData.getMediaButton();
            MediaAction playOrPause = mediaButton2 != null ? mediaButton2.getPlayOrPause() : null;
            if (playOrPause == null || (voiceLabel2 = playOrPause.getVoiceLabel()) == null) {
                voiceLabel2 = seedlingMediaData.getVoiceLabel();
            }
            String str13 = LOTTIE_PAUSE;
            String str14 = playOrPause == null ? null : !zEquals ? LOTTIE_PLAY : !zEquals ? LOTTIE_PAUSE : LOTTIE_PLAY_SPOTIFY;
            if (playOrPause == null || (voiceLabel3 = playOrPause.getVoiceLabel()) == null) {
                voiceLabel3 = seedlingMediaData.getVoiceLabel();
            }
            if (playOrPause == null) {
                z = true;
                str4 = null;
            } else {
                if (zEquals) {
                    str13 = LOTTIE_PAUSE_SPOTIFY;
                }
                str4 = str13;
                z = true;
            }
            arrayList3.add(z ? 1 : 0, createMediaButton(resolveStaticButtonIcon(playOrPause, context, str14, Integer.valueOf(choosePlayOrPauseButtonDefaultIconSrc(zEquals, z, playOrPause))), voiceLabel2, seedlingMediaData.getPlayerId(), playOrPause, str14, createMediaButton(resolveStaticButtonIcon(playOrPause, context, str4, Integer.valueOf(choosePlayOrPauseButtonDefaultIconSrc(zEquals, false, playOrPause))), voiceLabel3, seedlingMediaData.getPlayerId(), playOrPause, str4, null)));
            MediaButton mediaButton3 = seedlingMediaData.getMediaButton();
            MediaAction nextOrCustom = mediaButton3 != null ? mediaButton3.getNextOrCustom() : null;
            String animRes2 = nextOrCustom != null ? nextOrCustom.getAnimRes() : null;
            Icon iconResolveStaticButtonIcon2 = resolveStaticButtonIcon(nextOrCustom, context, animRes2, Integer.valueOf(zEquals ? R.drawable.spotify_next_dark_disable : R.drawable.next_dark_disable));
            String string5 = zEquals ? context.getString(R.string.controls_media_button_next_disabled) : seedlingMediaData.getVoiceLabel();
            string5.getClass();
            arrayList3.add(2, createMediaButton(iconResolveStaticButtonIcon2, (nextOrCustom == null || (voiceLabel4 = nextOrCustom.getVoiceLabel()) == null) ? string5 : voiceLabel4, seedlingMediaData.getPlayerId(), nextOrCustom, animRes2, null));
            String playerId = seedlingMediaData.getPlayerId();
            MediaButton mediaButton4 = seedlingMediaData.getMediaButton();
            arrayList3.add(3, createMediaCustomButton(playerId, mediaButton4 != null ? mediaButton4.getCustom1() : null, context));
            String playerId2 = seedlingMediaData.getPlayerId();
            long duration = seedlingMediaData.getDuration();
            Notification.Action.Builder builder4 = new Notification.Action.Builder((Icon) null, KEY_BTN_NAME_PROGRESS_BAR, (PendingIntent) null);
            Bundle bundleM2 = FlowControlConfig$$ExternalSyntheticOutline0.m(KEY_BTN_ACTION_URI, str2);
            Bundle bundle14 = new Bundle();
            bundle14.putString("EventType", "MediaEvent");
            bundle14.putString("MediaEvent", "MediaEvent");
            bundle14.putString(KEY_BTN_MEDIA_ACTION_TYPE, KEY_BTN_MEDIA_ACTION_SEEK);
            String str15 = KEY_BTN_MEDIA_ACTION_TYPE;
            bundle14.putString(KEY_BTN_MEDIA_ACTION_NAME, KEY_BTN_MEDIA_ACTION_SEEK);
            bundle14.putString(KEY_BTN_MEDIA_PLAY_ID, playerId2);
            String str16 = "EventType";
            bundle14.putLong(KEY_BTN_MEDIA_ACTION_SEEK, 0L);
            bundle14.putLong(KEY_BTN_MEDIA_TOTAL_DURATION, duration);
            bundleM2.putBundle(KEY_BTN_ACTION_EXTRA, bundle14);
            bundleM2.putString("title", KEY_BTN_NAME_PROGRESS_BAR);
            bundleM2.putString(KEY_BTN_ACTION_NAME, playerId2);
            bundleM2.putString(KEY_BTN_CONTENT_DESC, KEY_BTN_NAME_PROGRESS_BAR);
            arrayList3.add(4, builder4.addExtras(bundleM2).build());
            String playerId3 = seedlingMediaData.getPlayerId();
            MediaButton mediaButton5 = seedlingMediaData.getMediaButton();
            arrayList3.add(5, createMediaCustomButton(playerId3, mediaButton5 != null ? mediaButton5.getCustom0() : null, context));
            bundle13.putParcelableArrayList(KEY_CARD_BTN_LIST, arrayList3);
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(6);
            Iterator it4 = seedlingMediaData.getRecommendations().iterator();
            int i4 = 0;
            while (it4.hasNext()) {
                Object next2 = it4.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                MediaRecommendationData mediaRecommendationData = (MediaRecommendationData) next2;
                Uri artworkUri = mediaRecommendationData.getArtworkUri();
                if (artworkUri != null) {
                    Notification.Action.Builder builder5 = new Notification.Action.Builder(Icon.createWithContentUri(artworkUri), mediaRecommendationData.getVoiceLabel(), (PendingIntent) null);
                    Bundle bundleM3 = FlowControlConfig$$ExternalSyntheticOutline0.m(KEY_BTN_ACTION_URI, str2);
                    String playerId4 = seedlingMediaData.getPlayerId();
                    String voiceLabel5 = mediaRecommendationData.getVoiceLabel();
                    Bundle bundle15 = new Bundle();
                    str5 = str2;
                    str7 = str16;
                    bundle15.putString(str7, "MediaEvent");
                    bundle15.putString("MediaEvent", "MediaEvent");
                    it2 = it4;
                    str6 = str15;
                    bundle15.putString(str6, KEY_BTN_MEDIA_RECOMMENDATION);
                    bundle15.putInt(KEY_BTN_MEDIA_RECOMMENDATION, i4);
                    bundle15.putString(KEY_BTN_MEDIA_PLAY_ID, playerId4);
                    bundle15.putString(KEY_BTN_MEDIA_LABEL, voiceLabel5);
                    bundleM3.putBundle(KEY_BTN_ACTION_EXTRA, bundle15);
                    arrayList4.add(builder5.addExtras(bundleM3).build());
                } else {
                    str5 = str2;
                    it2 = it4;
                    str6 = str15;
                    str7 = str16;
                }
                str15 = str6;
                str16 = str7;
                i4 = i5;
                str2 = str5;
                it4 = it2;
            }
            String str17 = str2;
            bundle13.putParcelableArrayList(KEY_CARD_PIC_LIST, arrayList4);
            bundle8.putParcelable(KEY_EXTENSION_DATA, bundle13);
            CharSequence song4 = seedlingMediaData.getSong();
            if (song4 != null) {
                bundle8.putString(KEY_PRIMARY_DESC, song4.toString());
            }
            bundle8.putString(KEY_PRIMARY_BACKGROUND, seedlingMediaData.getArtworkBgColor());
            bundle8.putParcelable(KEY_PRIMARY_INTENT, parcelable2);
            Bundle bundle16 = new Bundle();
            String originalLines = seedlingMediaData.getLyricData().getOriginalLines();
            if (originalLines != null) {
                bundle16.putString("lyric", originalLines);
            }
            bundle16.putBoolean(KEY_LYRIC_SUPPORTED, seedlingMediaData.getLyricSupport() && (seedlingMediaData.getLyricData().getDisplayPolicy() & 16) != 0);
            bundle16.putBoolean(KEY_ART_FULLSCREEN_ENABLE, FeatureOption.isMediaImmersiveFullEnable);
            bundle16.putInt(KEY_ART_FULLSCREEN_MODE, seedlingMediaData.getImmersiveFullBgMode());
            bundle8.putParcelable("extra", bundle16);
            bundle8.putString(KEY_UNIQUE_ID, seedlingMediaData.getPlayerId());
            bundle3.putParcelable(KEY_CARD, bundle8);
            arrayList2.add(bundle3);
            arrayList = arrayList2;
            str9 = str3;
            str10 = str17;
            builder3 = builder;
            packageName = str11;
            bundle2 = bundle;
            i2 = i3;
            str8 = str12;
            it3 = it;
            mediaLiveAlertController = this;
        }
        String str18 = packageName;
        Bundle bundle17 = bundle2;
        Notification.Builder builder6 = builder3;
        MediaLiveAlertController$createLiveAlertMediaData$2 mediaLiveAlertController$createLiveAlertMediaData$2 = new MediaLiveAlertController$createLiveAlertMediaData$2();
        mediaLiveAlertController$createLiveAlertMediaData$2.$userContext = context;
        mediaLiveAlertController$createLiveAlertMediaData$2.$dataList = copyOnWriteArrayList;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug(str8, mediaLiveAlertController$createLiveAlertMediaData$2);
        Bundle bundle18 = new Bundle();
        bundle18.putParcelableArrayList(KEY_PLAYER_ARR, arrayList);
        bundle17.putBundle(KEY_MEDIA_DATA, bundle18);
        builder6.addExtras(bundle17);
        StatusBarNotification statusBarNotification = new StatusBarNotification(str18, str18, i2, str9, 0, 0, 0, builder6.build(), UserHandle.of(context.getUserId()), 0L);
        String key = statusBarNotification.getKey();
        StatusBarNotification statusBarNotification2 = this.sbn;
        if (Intrinsics.areEqual(key, statusBarNotification2 != null ? statusBarNotification2.getKey() : null)) {
            Notification notification2 = statusBarNotification.getNotification();
            StatusBarNotification statusBarNotification3 = this.sbn;
            notification2.deleteIntent = (statusBarNotification3 == null || (notification = statusBarNotification3.getNotification()) == null) ? null : notification.deleteIntent;
        } else {
            this.myHandler.removeCallbacks(this.scheduleMediaSeedingEndRunnable);
            OplusSysUiSchedMgr.Companion.getInstance().schedForSeedlingEventTriggered(true, EVENT_SCHEDULE_MEDIA_SEEDLING);
            this.myHandler.postDelayed(this.scheduleMediaSeedingEndRunnable, 1000L);
            Bundle bundle19 = new Bundle();
            bundle19.putString("EventType", KEY_BTN_CLOSE_ONCE_EVENT);
            bundle19.putString("key", statusBarNotification.getKey());
            statusBarNotification.getNotification().deleteIntent = PendingIntent.getService(this.sysContext, bundle19.hashCode(), new Intent(MEDIA_ACTION).setPackage(context.getPackageName()).putExtras(bundle19), 67108864);
            sendDataToPlugin(METHOD_CANCEL, this.sbn);
        }
        this.sbn = statusBarNotification;
        return sendDataToPlugin(str, statusBarNotification);
    }
}
