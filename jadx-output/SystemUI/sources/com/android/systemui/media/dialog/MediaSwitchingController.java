package com.android.systemui.media.dialog;

import android.app.KeyguardManager;
import android.app.Notification;
import android.app.WallpaperColors;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.AudioDeviceAttributes;
import android.media.AudioManager;
import android.media.INearbyMediaDevicesUpdateCallback;
import android.media.MediaDescription;
import android.media.MediaMetadata;
import android.media.NearbyDevice;
import android.media.RoutingChangeInfo;
import android.media.RoutingSessionInfo;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PowerExemptionManager;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.graphics.drawable.RoundedBitmapDrawable21;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.settingslib.RestrictedLockUtilsInternal;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.media.InfoMediaManager;
import com.android.settingslib.media.InputMediaDevice;
import com.android.settingslib.media.InputRouteManager;
import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.media.MediaDevice;
import com.android.settingslib.media.MissingPermissionsInfo;
import com.android.settingslib.utils.ThreadUtils;
import com.android.settingslib.volume.data.repository.AudioSharingRepository;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.media.dialog.MediaItem;
import com.android.systemui.media.nearby.NearbyMediaDevicesManager;
import com.android.systemui.monet.ColorScheme;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.systemui.volume.dialog.domain.interactor.ExpandedAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.panel.domain.interactor.VolumePanelGlobalStateInteractor;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaSwitchingController implements LocalMediaManager.DeviceCallback, INearbyMediaDevicesUpdateCallback {
    public static final int $stable = 8;
    private static final String ACTION_AUDIO_SHARING = "com.android.settings.BLUETOOTH_AUDIO_SHARING_SETTINGS";
    private static final long ALLOWLIST_DURATION_MS = 20000;
    private static final String ALLOWLIST_REASON = "mediaoutput:remote_transfer";
    private static final String EXTRA_SHOW_FRAGMENT_ARGUMENTS = ":settings:show_fragment_args";
    private static final long LIST_CHANGE_ALLOWED_TIMEOUT_MS = 2000;
    private static final String PAGE_CONNECTED_DEVICES_KEY = "top_level_connected_devices";
    private final ActivityStarter mActivityStarter;
    private final AudioManager mAudioManager;
    private Job mAudioShareJob;
    private final AudioSharingRepository mAudioSharingRepository;
    private final Executor mBackgroundExecutor;
    public Callback mCallback;
    public final MediaController.Callback mCb;
    private final SystemClock mClock;
    private final Context mContext;
    private int mCurrentState;
    private final DialogTransitionAnimator mDialogTransitionAnimator;
    private final ExpandedAudioTileDetailsFeatureInteractor mExpandedAudioTileDetailsFeatureInteractor;
    private Boolean mGroupSelectedItems;
    private boolean mHasAdjustVolumeUserRestriction;
    private boolean mInAudioSharing;
    private final InfoMediaManager mInfoMediaManager;
    public final InputRouteManager.InputDeviceCallback mInputDeviceCallback;
    public InputRouteManager mInputRouteManager;
    private boolean mIsGroupListCollapsed;
    private boolean mIsRefreshing;
    private final JavaAdapter mJavaAdapter;
    private final KeyguardManager mKeyGuardManager;
    private final LocalBluetoothManager mLocalBluetoothManager;
    public LocalMediaManager mLocalMediaManager;
    private MediaController mMediaController;
    private MediaOutputColorScheme mMediaOutputColorScheme;
    private final MediaSessionManager mMediaSessionManager;
    private final MediaSwitchingType mMediaSwitchingType;
    public MediaOutputMetricLogger mMetricLogger;
    private final NearbyMediaDevicesManager mNearbyMediaDevicesManager;
    public boolean mNeedRefresh;
    private final CommonNotifCollection mNotifCollection;
    private final OutputMediaItemListProxy mOutputMediaItemListProxy;
    private final String mPackageName;
    private final PowerExemptionManager mPowerExemptionManager;
    private long mStartTime;
    private final MediaSession.Token mToken;
    private final UserTracker mUserTracker;
    private final VolumePanelGlobalStateInteractor mVolumePanelGlobalStateInteractor;
    private boolean needGetStreamVolume;
    private final UserHandle userHandle;
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaSwitchingController";
    private static final boolean DEBUG = Log.isLoggable(TAG, 3);
    private final Object mMediaDevicesLock = new Object();
    private final Object mInputMediaDevicesLock = new Object();
    private final List<MediaDevice> mCachedMediaDevices = new CopyOnWriteArrayList();
    private final List<MediaItem> mInputMediaItemList = new CopyOnWriteArrayList();
    private final Map<String, Integer> mNearbyDeviceInfoMap = new ConcurrentHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        void dismissDialog();

        void onDeviceListChanged();

        void onMediaChanged();

        void onMediaStoppedOrPaused();

        void onQuickAccessButtonsChanged();

        void onRouteChanged();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        MediaSwitchingController create(String str, UserHandle userHandle, MediaSession.Token token, MediaSwitchingType mediaSwitchingType);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.dialog.MediaSwitchingController$adjustVolume$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MediaDevice $device;
        public /* synthetic */ int $volume;
        public /* synthetic */ MediaSwitchingController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mLocalMediaManager.adjustDeviceVolume(this.$device, this.$volume);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.dialog.MediaSwitchingController$connectDevice$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC14571 implements Runnable {
        public /* synthetic */ MediaDevice $device;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ MediaSwitchingController this$0;

        public /* synthetic */ RunnableC14571(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    InputRouteManager inputRouteManager = this.this$0.mInputRouteManager;
                    if (inputRouteManager != null) {
                        inputRouteManager.selectDevice(this.$device);
                        break;
                    }
                    break;
                default:
                    this.this$0.mLocalMediaManager.connectDevice(this.$device, new RoutingChangeInfo(1, this.$device.isSuggestedDevice()));
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.dialog.MediaSwitchingController$notifyStreamVolumeChanged$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC14581 implements Runnable {
        public /* synthetic */ MediaSwitchingController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mAudioManager.getLastAudibleStreamVolume(3);
            this.this$0.needGetStreamVolume = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.dialog.MediaSwitchingController$start$3, reason: invalid class name */
    public final class AnonymousClass3 implements Consumer {
        public /* synthetic */ MediaSwitchingController this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            this.this$0.mInAudioSharing = ((Boolean) obj).booleanValue();
            this.this$0.getMCallback().onQuickAccessButtonsChanged();
        }
    }

    public MediaSwitchingController(Context context, String str, UserHandle userHandle, MediaSession.Token token, MediaSwitchingType mediaSwitchingType, MediaSessionManager mediaSessionManager, LocalBluetoothManager localBluetoothManager, ActivityStarter activityStarter, CommonNotifCollection commonNotifCollection, DialogTransitionAnimator dialogTransitionAnimator, NearbyMediaDevicesManager nearbyMediaDevicesManager, AudioManager audioManager, PowerExemptionManager powerExemptionManager, KeyguardManager keyguardManager, SystemClock systemClock, Executor executor, VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor, UserTracker userTracker, JavaAdapter javaAdapter, AudioSharingRepository audioSharingRepository, ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor) {
        this.mContext = context;
        this.mPackageName = str;
        this.userHandle = userHandle;
        this.mToken = token;
        this.mMediaSessionManager = mediaSessionManager;
        this.mLocalBluetoothManager = localBluetoothManager;
        this.mActivityStarter = activityStarter;
        this.mNotifCollection = commonNotifCollection;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mNearbyMediaDevicesManager = nearbyMediaDevicesManager;
        this.mAudioManager = audioManager;
        this.mPowerExemptionManager = powerExemptionManager;
        this.mKeyGuardManager = keyguardManager;
        this.mClock = systemClock;
        this.mBackgroundExecutor = executor;
        this.mVolumePanelGlobalStateInteractor = volumePanelGlobalStateInteractor;
        this.mUserTracker = userTracker;
        this.mJavaAdapter = javaAdapter;
        this.mAudioSharingRepository = audioSharingRepository;
        this.mExpandedAudioTileDetailsFeatureInteractor = expandedAudioTileDetailsFeatureInteractor;
        this.mOutputMediaItemListProxy = new OutputMediaItemListProxy(context);
        InfoMediaManager infoMediaManagerCreateInstance = InfoMediaManager.createInstance(context, str, userHandle, localBluetoothManager, token);
        this.mInfoMediaManager = infoMediaManagerCreateInstance;
        this.mLocalMediaManager = new LocalMediaManager(context, localBluetoothManager, infoMediaManagerCreateInstance, str);
        this.mMetricLogger = new MediaOutputMetricLogger(context, str);
        this.mMediaOutputColorScheme = MediaOutputColorScheme.Factory.fromSystemColors(context);
        this.mIsGroupListCollapsed = true;
        MediaSwitchingController$mInputDeviceCallback$1 mediaSwitchingController$mInputDeviceCallback$1 = new MediaSwitchingController$mInputDeviceCallback$1();
        mediaSwitchingController$mInputDeviceCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mInputDeviceCallback = mediaSwitchingController$mInputDeviceCallback$1;
        if (DEBUG) {
            Log.d(TAG, "Controller for " + userHandle + " | " + str + " | " + token);
        }
        mediaSwitchingType = mediaSwitchingType == null ? enableInputRouting() ? MediaSwitchingType.ALL : MediaSwitchingType.OUTPUT : mediaSwitchingType;
        this.mMediaSwitchingType = mediaSwitchingType;
        if (mediaSwitchingType != MediaSwitchingType.OUTPUT) {
            this.mInputRouteManager = new InputRouteManager(context, audioManager, infoMediaManagerCreateInstance);
        }
        this.mCb = new MediaController.Callback() { // from class: com.android.systemui.media.dialog.MediaSwitchingController$mCb$1
            @Override // android.media.session.MediaController.Callback
            public final void onMetadataChanged(MediaMetadata mediaMetadata) {
                this.this$0.getMCallback().onMediaChanged();
            }

            @Override // android.media.session.MediaController.Callback
            public final void onPlaybackStateChanged(PlaybackState playbackState) {
                int state = playbackState != null ? playbackState.getState() : 1;
                if (this.this$0.mCurrentState == state) {
                    return;
                }
                if (state == 1) {
                    this.this$0.getMCallback().onMediaStoppedOrPaused();
                }
                this.this$0.mCurrentState = state;
            }
        };
    }

    private final void addInputDevices(List<MediaItem> list) {
        list.add(new MediaItem.GroupDividerMediaItem(this.mContext.getString(R.string.media_input_group_title), 6));
        list.addAll(this.mInputMediaItemList);
    }

    private final void addOutputDevices(List<MediaItem> list) {
        list.add(new MediaItem.GroupDividerMediaItem(this.mContext.getString(R.string.media_output_group_title), 6));
        list.addAll(getOutputDeviceList());
    }

    private final void addSeparatorForTheFirstGroupDivider(List<MediaItem> list) {
        int i = 0;
        for (MediaItem mediaItem : list) {
            int i2 = i + 1;
            if (mediaItem instanceof MediaItem.GroupDividerMediaItem) {
                MediaItem.GroupDividerMediaItem groupDividerMediaItem = (MediaItem.GroupDividerMediaItem) mediaItem;
                list.set(i, groupDividerMediaItem.copy(groupDividerMediaItem.title, groupDividerMediaItem.isExpandable, true));
                return;
            }
            i = i2;
        }
    }

    private final void attachRangeInfo(List<? extends MediaDevice> list) {
        for (MediaDevice mediaDevice : list) {
            Integer num = this.mNearbyDeviceInfoMap.get(mediaDevice.getId());
            if (num != null) {
                mediaDevice.setRangeZone(num.intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void buildInputMediaItems(List<? extends MediaDevice> list) {
        synchronized (this.mInputMediaDevicesLock) {
            try {
                List<? extends MediaDevice> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new MediaItem.DeviceMediaItem((MediaDevice) it.next()));
                }
                this.mInputMediaItemList.clear();
                this.mInputMediaItemList.addAll(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void buildMediaItems(List<MediaDevice> list) {
        synchronized (this.mMediaDevicesLock) {
            try {
                boolean z = false;
                if (!InfoMediaManager.Api34Impl.preferRouteListingOrdering(this.mLocalMediaManager.mInfoMediaManager.getRouteListingPreference())) {
                    attachRangeInfo(list);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (((MediaDevice) obj).isSelected()) {
                            arrayList.add(obj);
                        }
                    }
                    list.removeAll(arrayList);
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(list, Comparator.naturalOrder());
                    list.addAll(0, arrayList);
                }
                if (containsMutingExpectedDevice(list) && !isCurrentConnectedDeviceRemote()) {
                    z = true;
                }
                MediaDevice currentConnectedMediaDevice = z ? null : getCurrentConnectedMediaDevice();
                if (isDeviceListRearrangementAllowed()) {
                    this.mOutputMediaItemListProxy.clear();
                }
                this.mOutputMediaItemListProxy.updateMediaDevices(list, currentConnectedMediaDevice, z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final boolean checkIfAdjustVolumeRestrictionEnforced() {
        if (RestrictedLockUtilsInternal.checkIfRestrictionEnforced(this.mContext, "no_adjust_volume", UserHandle.myUserId()) != null) {
            return true;
        }
        UserManager userManager = (UserManager) this.mContext.getSystemService(UserManager.class);
        return userManager != null && userManager.hasBaseUserRestriction("no_adjust_volume", UserHandle.of(UserHandle.myUserId()));
    }

    private final void coalesceSelectedDevices(List<MediaItem> list) {
        List<MediaItem> selectedDeviceItems = getSelectedDeviceItems();
        if (Intrinsics.areEqual(this.mGroupSelectedItems, Boolean.TRUE) && hasGroupPlayback()) {
            List<MediaItem> list2 = selectedDeviceItems;
            list.removeAll(list2);
            if (isGroupListCollapsed()) {
                list.add(0, MediaItem.DeviceGroupMediaItem.INSTANCE);
            } else {
                list.addAll(0, list2);
            }
            list.add(0, getConnectedSpeakersExpandableGroupDivider());
        }
    }

    private final boolean containsMutingExpectedDevice(List<MediaDevice> list) {
        List<MediaDevice> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((MediaDevice) it.next()).isMutingExpectedDevice()) {
                return true;
            }
        }
        return false;
    }

    private final boolean enableInputRouting() {
        return this.mContext.getResources().getBoolean(R.bool.config_enableInputRouting);
    }

    private final String getAppName(PackageManager packageManager, String str, String str2) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        try {
            applicationInfo = packageManager.getApplicationInfo(str, PackageManager.ApplicationInfoFlags.of(0L));
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        return applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo).toString() : str2;
    }

    public static /* synthetic */ void getMCachedMediaDevices$annotations() {
    }

    public static /* synthetic */ void getMCallback$annotations() {
    }

    public static /* synthetic */ void getMCb$annotations() {
    }

    public static /* synthetic */ void getMInputDeviceCallback$annotations() {
    }

    public static /* synthetic */ void getMInputRouteManager$annotations() {
    }

    public static /* synthetic */ void getMLocalMediaManager$annotations() {
    }

    public static /* synthetic */ void getMMetricLogger$annotations() {
    }

    public static /* synthetic */ void getMNeedRefresh$annotations() {
    }

    private final MediaController getMediaController() {
        MediaSession.Token token;
        if (this.mToken != null) {
            return new MediaController(this.mContext, this.mToken);
        }
        for (NotificationEntry notificationEntry : this.mNotifCollection.getAllNotifs()) {
            Notification notification = notificationEntry.getSbn().getNotification();
            if (notification.isMediaNotification() && Intrinsics.areEqual(notificationEntry.getSbn().getPackageName(), this.mPackageName) && (token = (MediaSession.Token) notification.extras.getParcelable("android.mediaSession")) != null) {
                return new MediaController(this.mContext, token);
            }
        }
        for (MediaController mediaController : this.mMediaSessionManager.getActiveSessionsForUser(null, this.mUserTracker.getUserHandle())) {
            if (Intrinsics.areEqual(mediaController.getPackageName(), this.mPackageName)) {
                return mediaController;
            }
        }
        return null;
    }

    private final MissingPermissionsInfo getMissingPermissionsInfo() {
        MissingPermissionsInfo missingPermissionsInfo = this.mLocalMediaManager.getMissingPermissionsInfo();
        if (missingPermissionsInfo == null || missingPermissionsInfo.getPermissions().isEmpty()) {
            return null;
        }
        return missingPermissionsInfo;
    }

    private final Intent getMissingPermissionsResolveIntent() {
        MissingPermissionsInfo missingPermissionsInfo = getMissingPermissionsInfo();
        if (missingPermissionsInfo == null) {
            return null;
        }
        Intent intent = new Intent("android.media.action.RESOLVE_MISSING_PERMISSIONS");
        intent.setComponent(missingPermissionsInfo.getComponentName());
        intent.putStringArrayListExtra("android.media.extra.MISSING_PERMISSIONS", new ArrayList<>(missingPermissionsInfo.getPermissions()));
        intent.addFlags(268435456);
        return intent;
    }

    private final List<MediaItem> getOutputDeviceList() {
        List<MediaItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.mOutputMediaItemListProxy.getOutputMediaItemList());
        addSeparatorForTheFirstGroupDivider(mutableList);
        coalesceSelectedDevices(mutableList);
        return mutableList;
    }

    private final PackageManager getPackageManagerForUser(UserHandle userHandle) {
        return this.mContext.createContextAsUser(userHandle, 0).getPackageManager();
    }

    private final boolean isDeviceListRearrangementAllowed() {
        ((SystemClockImpl) this.mClock).getClass();
        return android.os.SystemClock.elapsedRealtime() - this.mStartTime <= LIST_CHANGE_ALLOWED_TIMEOUT_MS;
    }

    private final void startActivity(Intent intent, ActivityTransitionAnimator.Controller controller, UserHandle userHandle) {
        this.mVolumePanelGlobalStateInteractor.setVisible(false);
        this.mActivityStarter.startActivity(intent, true, controller, false, userHandle);
    }

    public static /* synthetic */ void startActivity$default(MediaSwitchingController mediaSwitchingController, Intent intent, ActivityTransitionAnimator.Controller controller, UserHandle userHandle, int i, Object obj) {
        if ((i & 2) != 0) {
            controller = null;
        }
        if ((i & 4) != 0) {
            userHandle = null;
        }
        mediaSwitchingController.startActivity(intent, controller, userHandle);
    }

    private final void startMediaAppActivity(Intent intent, ActivityTransitionAnimator.Controller controller) {
        startActivity(intent, controller, this.userHandle);
    }

    public static /* synthetic */ void startMediaAppActivity$default(MediaSwitchingController mediaSwitchingController, Intent intent, ActivityTransitionAnimator.Controller controller, int i, Object obj) {
        if ((i & 2) != 0) {
            controller = null;
        }
        mediaSwitchingController.startMediaAppActivity(intent, controller);
    }

    public final void addDeviceToPlayMedia(MediaDevice mediaDevice) {
        this.mMetricLogger.logInteractionExpansion(mediaDevice);
        RoutingChangeInfo routingChangeInfo = new RoutingChangeInfo(1, mediaDevice.isSuggestedDevice());
        InfoMediaManager infoMediaManager = this.mLocalMediaManager.mInfoMediaManager;
        infoMediaManager.getClass();
        InfoMediaManager.setDeviceState(mediaDevice, 5);
        infoMediaManager.addDeviceToPlayMedia(mediaDevice, routingChangeInfo);
    }

    public final void adjustSessionVolume(int i) {
        this.mLocalMediaManager.mInfoMediaManager.adjustSessionVolume(i);
    }

    public final void adjustVolume(MediaDevice mediaDevice, int i) {
        Executor executor = this.mBackgroundExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$device = mediaDevice;
        anonymousClass1.$volume = i;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public IBinder asBinder() {
        return null;
    }

    public final void cancelMuteAwaitConnection() {
        AudioDeviceAttributes mutingExpectedDevice = this.mAudioManager.getMutingExpectedDevice();
        if (mutingExpectedDevice == null) {
            return;
        }
        try {
            synchronized (this.mMediaDevicesLock) {
                this.mOutputMediaItemListProxy.removeMutingExpectedDevices();
            }
            this.mAudioManager.cancelMuteAwaitConnection(mutingExpectedDevice);
        } catch (Exception unused) {
            Log.d(TAG, "Unable to cancel mute await connection");
        }
    }

    public final void clearMediaItemList() {
        this.mOutputMediaItemListProxy.clear();
    }

    public final void connectDevice(MediaDevice mediaDevice) {
        this.mInfoMediaManager.getClass();
        int i = 1;
        InfoMediaManager.setDeviceState(mediaDevice, 1);
        if (mediaDevice instanceof InputMediaDevice) {
            Executor executor = this.mBackgroundExecutor;
            RunnableC14571 runnableC14571 = new RunnableC14571(0);
            runnableC14571.this$0 = this;
            runnableC14571.$device = mediaDevice;
            VarHandle.storeStoreFence();
            executor.execute(runnableC14571);
            return;
        }
        this.mMetricLogger.updateOutputEndPoints(getCurrentConnectedMediaDevice(), mediaDevice);
        Executor executor2 = this.mBackgroundExecutor;
        RunnableC14571 runnableC145712 = new RunnableC14571(i);
        runnableC145712.this$0 = this;
        runnableC145712.$device = mediaDevice;
        VarHandle.storeStoreFence();
        executor2.execute(runnableC145712);
    }

    public final List<RoutingSessionInfo> getActiveRemoteMediaDevices() {
        return CollectionsKt___CollectionsKt.toList(this.mLocalMediaManager.getRemoteRoutingSessions());
    }

    public final Drawable getAppIcon() {
        Drawable notificationSmallIcon = getNotificationSmallIcon();
        return notificationSmallIcon == null ? getAppSourceIconFromPackage() : notificationSmallIcon;
    }

    public final Intent getAppLaunchIntent() {
        String str = this.mPackageName;
        if (str == null || str.length() == 0) {
            return null;
        }
        UserHandle userHandle = this.userHandle;
        return (userHandle != null ? getPackageManagerForUser(userHandle) : this.mContext.getPackageManager()).getLaunchIntentForPackage(str);
    }

    public final Drawable getAppSourceIconFromPackage() {
        String str = this.mPackageName;
        if (str != null && str.length() != 0) {
            try {
                Log.d(TAG, "try to get app icon");
                UserHandle userHandle = this.userHandle;
                return userHandle != null ? getPackageManagerForUser(userHandle).getApplicationIcon(str) : this.mContext.getPackageManager().getApplicationIcon(str);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d(TAG, "icon not found");
            }
        }
        return null;
    }

    public final String getAppSourceName() {
        String str = this.mPackageName;
        if (str == null || str.length() == 0) {
            return null;
        }
        return getAppName(this.mContext.getPackageManager(), str, this.mContext.getString(R.string.media_output_dialog_unknown_launch_app_name));
    }

    public final AudioSharingButtonState getAudioSharingButtonState() {
        if (this.mMediaSwitchingType == MediaSwitchingType.INPUT) {
            return null;
        }
        if (this.mInAudioSharing) {
            return new AudioSharingButtonState(R.string.media_output_dialog_button_sharing_audio, true);
        }
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        if (localBluetoothManager != null) {
            List list = BluetoothUtils.BLUETOOTH_DEVICE_CLASS_HEADSET;
            if (localBluetoothManager.getProfileManager().getLeAudioBroadcastAssistantProfile() == null ? false : !r3.getAllConnectedDevices().isEmpty()) {
                return new AudioSharingButtonState(R.string.media_output_dialog_button_share_audio, false);
            }
        }
        return null;
    }

    public final MediaOutputColorScheme getColorScheme() {
        return this.mMediaOutputColorScheme;
    }

    public final MediaItem getConnectedSpeakersExpandableGroupDivider() {
        return new MediaItem.GroupDividerMediaItem(this.mContext.getString(R.string.media_output_group_title_connected_speakers), 4);
    }

    public final MediaDevice getCurrentConnectedMediaDevice() {
        return this.mLocalMediaManager.getCurrentConnectedDevice();
    }

    public final IconCompat getDeviceIconCompat(MediaDevice mediaDevice) {
        Bitmap bitmap;
        Drawable deviceIconDrawable = getDeviceIconDrawable(mediaDevice);
        List list = BluetoothUtils.BLUETOOTH_DEVICE_CLASS_HEADSET;
        if (deviceIconDrawable instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) deviceIconDrawable).getBitmap();
        } else {
            int intrinsicWidth = deviceIconDrawable.getIntrinsicWidth();
            int intrinsicHeight = deviceIconDrawable.getIntrinsicHeight();
            if (intrinsicWidth <= 0) {
                intrinsicWidth = 1;
            }
            if (intrinsicHeight <= 0) {
                intrinsicHeight = 1;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            deviceIconDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            deviceIconDrawable.draw(canvas);
            bitmap = bitmapCreateBitmap;
        }
        return IconCompat.createWithBitmap(bitmap);
    }

    public final Drawable getDeviceIconDrawable(MediaDevice mediaDevice) {
        Drawable icon = mediaDevice.getIcon();
        if (icon != null) {
            return icon;
        }
        if (DEBUG) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("getDeviceIconCompat() device : ", mediaDevice.getName(), ", drawable is null", TAG);
        }
        return this.mContext.getDrawable(android.R.drawable.ic_dialog_alert_holo_dark);
    }

    public final IconCompat getHeaderIcon() {
        MediaMetadata metadata;
        MediaDescription description;
        Bitmap iconBitmap;
        MediaController mediaController = this.mMediaController;
        if (mediaController == null || (metadata = mediaController.getMetadata()) == null || (description = metadata.getDescription()) == null || (iconBitmap = description.getIconBitmap()) == null) {
            if (DEBUG) {
                Log.d(TAG, "Media meta data does not contain icon information");
            }
            return getNotificationIcon();
        }
        Context context = this.mContext;
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.media_output_dialog_icon_corner_radius);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iconBitmap.getWidth(), iconBitmap.getHeight(), Bitmap.Config.ARGB_8888);
        RoundedBitmapDrawable21 roundedBitmapDrawable21Create = RoundedBitmapDrawableFactory.create(context.getResources(), iconBitmap);
        roundedBitmapDrawable21Create.setAntiAlias(true);
        roundedBitmapDrawable21Create.setCornerRadius(dimensionPixelSize);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        roundedBitmapDrawable21Create.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        roundedBitmapDrawable21Create.draw(canvas);
        return IconCompat.createWithBitmap(bitmapCreateBitmap);
    }

    public final CharSequence getHeaderSubTitle() {
        MediaMetadata metadata;
        MediaDescription description;
        MediaController mediaController = this.mMediaController;
        if (mediaController == null || (metadata = mediaController.getMetadata()) == null || (description = metadata.getDescription()) == null) {
            return null;
        }
        return description.getSubtitle();
    }

    public final CharSequence getHeaderTitle() {
        MediaMetadata metadata;
        MediaDescription description;
        CharSequence title;
        MediaController mediaController = this.mMediaController;
        return (mediaController == null || (metadata = mediaController.getMetadata()) == null || (description = metadata.getDescription()) == null || (title = description.getTitle()) == null) ? this.mContext.getText(R.string.controls_media_title) : title;
    }

    public final List<MediaDevice> getMCachedMediaDevices() {
        return this.mCachedMediaDevices;
    }

    public final Callback getMCallback() {
        Callback callback = this.mCallback;
        if (callback != null) {
            return callback;
        }
        return null;
    }

    public final List<MediaItem> getMediaItemList() {
        int iOrdinal = this.mMediaSwitchingType.ordinal();
        if (iOrdinal == 0) {
            ArrayList arrayList = new ArrayList();
            addOutputDevices(arrayList);
            addInputDevices(arrayList);
            return arrayList;
        }
        if (iOrdinal == 1) {
            return this.mInputMediaItemList;
        }
        if (iOrdinal == 2) {
            return getOutputDeviceList();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final MissingPermissionsWarning getMissingPermissionsWarning() {
        PackageManager packageManager;
        MissingPermissionsInfo missingPermissionsInfo = getMissingPermissionsInfo();
        if (missingPermissionsInfo == null) {
            return null;
        }
        UserHandle userHandle = this.userHandle;
        if (userHandle != null) {
            packageManager = getPackageManagerForUser(userHandle);
        } else {
            packageManager = this.mContext.createContextAsUser(this.mLocalMediaManager.getUserHandle(), 0).getPackageManager();
        }
        packageManager.getClass();
        return new MissingPermissionsWarning(getAppName(packageManager, missingPermissionsInfo.getComponentName().getPackageName(), missingPermissionsInfo.getComponentName().getPackageName()));
    }

    public final IconCompat getNotificationIcon() {
        String str = this.mPackageName;
        if (str != null && str.length() != 0) {
            Iterator<NotificationEntry> it = this.mNotifCollection.getAllNotifs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                NotificationEntry next = it.next();
                Notification notification = next.getSbn().getNotification();
                if (notification.isMediaNotification() && Intrinsics.areEqual(next.getSbn().getPackageName(), this.mPackageName)) {
                    Icon largeIcon = notification.getLargeIcon();
                    if (largeIcon != null) {
                        return IconCompat.createFromIcon(largeIcon);
                    }
                }
            }
        }
        return null;
    }

    public final Drawable getNotificationSmallIcon() {
        String str = this.mPackageName;
        if (str != null && str.length() != 0) {
            Iterator<NotificationEntry> it = this.mNotifCollection.getAllNotifs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                NotificationEntry next = it.next();
                Notification notification = next.getSbn().getNotification();
                if (notification.isMediaNotification() && Intrinsics.areEqual(next.getSbn().getPackageName(), this.mPackageName)) {
                    Icon smallIcon = notification.getSmallIcon();
                    if (smallIcon != null) {
                        return smallIcon.loadDrawable(this.mContext);
                    }
                }
            }
        }
        return null;
    }

    public final String getPackageName() {
        return this.mPackageName;
    }

    public final List<MediaItem> getSelectedDeviceItems() {
        List<MediaItem> outputMediaItemList = this.mOutputMediaItemListProxy.getOutputMediaItemList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : outputMediaItemList) {
            MediaItem mediaItem = (MediaItem) obj;
            if ((mediaItem instanceof MediaItem.DeviceMediaItem) && ((MediaItem.DeviceMediaItem) mediaItem).getMediaDevice().isSelected()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final CharSequence getSessionName() {
        return this.mLocalMediaManager.getSessionName();
    }

    public final int getSessionReleaseType() {
        return this.mLocalMediaManager.getSessionReleaseType();
    }

    public final MediaSession.Token getSessionToken() {
        return this.mToken;
    }

    public final int getSessionVolume() {
        return this.mLocalMediaManager.getSessionVolume();
    }

    public final int getSessionVolumeMax() {
        return this.mLocalMediaManager.getSessionVolumeMax();
    }

    public final Integer getStopButtonStringRes() {
        if (this.mMediaSwitchingType == MediaSwitchingType.INPUT) {
            return null;
        }
        int sessionReleaseType = getSessionReleaseType();
        if (sessionReleaseType == 1) {
            return Integer.valueOf(R.string.media_output_dialog_button_stop_casting);
        }
        if (sessionReleaseType != 2) {
            return null;
        }
        return Integer.valueOf(R.string.media_output_dialog_button_stop_sharing);
    }

    public final boolean hasAdjustVolumeUserRestriction() {
        return this.mHasAdjustVolumeUserRestriction;
    }

    public final boolean hasConnectDeviceButton() {
        return (isCurrentConnectedDeviceRemote() || hasGroupPlayback()) ? false : true;
    }

    public final boolean hasGroupPlayback() {
        return getSelectedDeviceItems().size() > 1;
    }

    public final boolean hasMutingExpectedDevice() {
        List<MediaItem> outputMediaItemList = this.mOutputMediaItemListProxy.getOutputMediaItemList();
        if ((outputMediaItemList instanceof Collection) && outputMediaItemList.isEmpty()) {
            return false;
        }
        for (MediaItem mediaItem : outputMediaItemList) {
            if ((mediaItem instanceof MediaItem.DeviceMediaItem) && ((MediaItem.DeviceMediaItem) mediaItem).getMediaDevice().isMutingExpectedDevice()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isActiveRemoteDevice(MediaDevice mediaDevice) {
        List<String> features = mediaDevice.getFeatures();
        return features.contains("android.media.route.feature.REMOTE_PLAYBACK") || features.contains("android.media.route.feature.REMOTE_AUDIO_PLAYBACK") || features.contains("android.media.route.feature.REMOTE_VIDEO_PLAYBACK") || features.contains("android.media.route.feature.REMOTE_GROUP_PLAYBACK");
    }

    public final boolean isAnyDeviceTransferring() {
        synchronized (this.mMediaDevicesLock) {
            for (MediaItem mediaItem : this.mOutputMediaItemListProxy.getOutputMediaItemList()) {
                if ((mediaItem instanceof MediaItem.DeviceMediaItem) && ((MediaItem.DeviceMediaItem) mediaItem).getMediaDevice().getState() == 1) {
                    return true;
                }
            }
            return false;
        }
    }

    public final boolean isCurrentConnectedDeviceRemote() {
        MediaDevice currentConnectedMediaDevice = getCurrentConnectedMediaDevice();
        return currentConnectedMediaDevice != null && isActiveRemoteDevice(currentConnectedMediaDevice);
    }

    public final boolean isExpandedAudioTileDetailsFeatureEnabled() {
        this.mExpandedAudioTileDetailsFeatureInteractor.getClass();
        return false;
    }

    public final boolean isGroupListCollapsed() {
        return this.mIsGroupListCollapsed;
    }

    public final boolean isPlaying() {
        PlaybackState playbackState;
        MediaController mediaController = this.mMediaController;
        return (mediaController == null || (playbackState = mediaController.getPlaybackState()) == null || playbackState.getState() != 3) ? false : true;
    }

    public final boolean isRefreshing() {
        return this.mIsRefreshing;
    }

    public final boolean isSingleConnectedDevice(MediaDevice mediaDevice) {
        String id = mediaDevice.getId();
        MediaDevice currentConnectedMediaDevice = getCurrentConnectedMediaDevice();
        if (Intrinsics.areEqual(id, currentConnectedMediaDevice != null ? currentConnectedMediaDevice.getId() : null)) {
            return true;
        }
        return !hasGroupPlayback() && mediaDevice.isSelected();
    }

    public final boolean isVolumeControlEnabled(MediaDevice mediaDevice) {
        return !mediaDevice.isVolumeFixed();
    }

    public final boolean isVolumeControlEnabledForSession() {
        InfoMediaManager infoMediaManager = this.mLocalMediaManager.mInfoMediaManager;
        for (RoutingSessionInfo routingSessionInfo : infoMediaManager.getRoutingSessionsForPackage()) {
            if (!routingSessionInfo.isSystemSession() && routingSessionInfo.getVolumeHandling() != 0) {
                return true;
            }
        }
        ExifInterface$$ExternalSyntheticOutline1.m(new StringBuilder("No routing session for "), infoMediaManager.mPackageName, "InfoMediaManager");
        return false;
    }

    public final void launchAudioSharing(View view) {
        KeyguardManager keyguardManager;
        DialogTransitionAnimator dialogTransitionAnimator = this.mDialogTransitionAnimator;
        DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
        ActivityTransitionAnimator.Controller controllerCreateActivityTransitionController = dialogTransitionAnimator.createActivityTransitionController(view, (Integer) null);
        if (controllerCreateActivityTransitionController == null || ((keyguardManager = this.mKeyGuardManager) != null && keyguardManager.isKeyguardLocked())) {
            getMCallback().dismissDialog();
        }
        Intent intent = new Intent("com.android.settings.BLUETOOTH_AUDIO_SHARING_SETTINGS");
        intent.addFlags(335544320);
        Bundle bundle = new Bundle();
        bundle.putBoolean("START_LE_AUDIO_SHARING", true);
        intent.putExtra(":settings:show_fragment_args", bundle);
        startActivity$default(this, intent, controllerCreateActivityTransitionController, null, 4, null);
    }

    public final void launchBluetoothPairing(View view) {
        KeyguardManager keyguardManager;
        DialogTransitionAnimator dialogTransitionAnimator = this.mDialogTransitionAnimator;
        DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
        ActivityTransitionAnimator.Controller controllerCreateActivityTransitionController = dialogTransitionAnimator.createActivityTransitionController(view, (Integer) null);
        if (controllerCreateActivityTransitionController == null || ((keyguardManager = this.mKeyGuardManager) != null && keyguardManager.isKeyguardLocked())) {
            getMCallback().dismissDialog();
        }
        Intent intentAddFlags = new Intent("android.settings.BLUETOOTH_SETTINGS").addFlags(335544320);
        Intent intent = new Intent("android.settings.SETTINGS_EMBED_DEEP_LINK_ACTIVITY");
        if (intent.resolveActivity(getPackageManagerForUser(this.mUserTracker.getUserHandle())) == null) {
            startActivity$default(this, intentAddFlags, controllerCreateActivityTransitionController, null, 4, null);
            return;
        }
        Log.d(TAG, "Device support split mode, launch page with deep link");
        intent.setFlags(268435456);
        intent.putExtra("android.provider.extra.SETTINGS_EMBEDDED_DEEP_LINK_INTENT_URI", intentAddFlags.toUri(1));
        intent.putExtra("android.provider.extra.SETTINGS_EMBEDDED_DEEP_LINK_HIGHLIGHT_MENU_KEY", PAGE_CONNECTED_DEVICES_KEY);
        startActivity$default(this, intent, controllerCreateActivityTransitionController, null, 4, null);
    }

    public final void logInteractionAdjustVolume(MediaDevice mediaDevice) {
        this.mMetricLogger.logInteractionAdjustVolume(mediaDevice);
    }

    public final void notifyStreamVolumeChanged() {
        if (this.needGetStreamVolume) {
            RunnableC14581 runnableC14581 = new RunnableC14581();
            runnableC14581.this$0 = this;
            VarHandle.storeStoreFence();
            ThreadUtils.postOnBackgroundThread(runnableC14581);
        }
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public /* bridge */ /* synthetic */ void onAboutToConnectDeviceAdded(String str, String str2, Drawable drawable) {
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public /* bridge */ /* synthetic */ void onAboutToConnectDeviceRemoved() {
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public void onDeviceAttributesChanged() {
        getMCallback().onRouteChanged();
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public void onDeviceListUpdate(List<MediaDevice> list) {
        if (this.mOutputMediaItemListProxy.isEmpty() || !this.mIsRefreshing) {
            buildMediaItems(list);
            if (this.mGroupSelectedItems == null) {
                this.mGroupSelectedItems = Boolean.valueOf(hasGroupPlayback() && isVolumeControlEnabledForSession());
            }
            getMCallback().onDeviceListChanged();
            return;
        }
        synchronized (this.mMediaDevicesLock) {
            this.mNeedRefresh = true;
            this.mCachedMediaDevices.clear();
            this.mCachedMediaDevices.addAll(list);
        }
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public /* bridge */ /* synthetic */ void onDeviceSuggestionsUpdated(List list) {
    }

    public void onDevicesUpdated(List<NearbyDevice> list) {
        this.mNearbyDeviceInfoMap.clear();
        for (NearbyDevice nearbyDevice : list) {
            this.mNearbyDeviceInfoMap.put(nearbyDevice.getMediaRoute2Id(), Integer.valueOf(nearbyDevice.getRangeZone()));
        }
        NearbyMediaDevicesManager nearbyMediaDevicesManager = this.mNearbyMediaDevicesManager;
        if (nearbyMediaDevicesManager != null) {
            nearbyMediaDevicesManager.unregisterNearbyDevicesCallback(this);
        }
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public void onMissingPermissionsUpdated(MissingPermissionsInfo missingPermissionsInfo) {
        getMCallback().onRouteChanged();
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public void onRequestFailed(int i) {
        getMCallback().onRouteChanged();
        this.mMetricLogger.logOutputItemFailure(CollectionsKt___CollectionsKt.toList(this.mOutputMediaItemListProxy.getOutputMediaItemList()), i);
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public void onSelectedDeviceStateChanged(MediaDevice mediaDevice, int i) {
        getMCallback().onRouteChanged();
        this.mMetricLogger.logOutputItemSuccess(mediaDevice.toString(), CollectionsKt___CollectionsKt.toList(this.mOutputMediaItemListProxy.getOutputMediaItemList()));
    }

    public final void refreshDataSetIfNeeded() {
        if (this.mNeedRefresh) {
            if (this.mCachedMediaDevices.isEmpty()) {
                LogUtil.w$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(this.mOutputMediaItemListProxy.getOutputMediaItemList().size(), "refreshDataSetIfNeeded: skip, listSize="), null, 8);
                this.mNeedRefresh = false;
            } else {
                LogUtil.i$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(this.mCachedMediaDevices.size(), "refreshDataSetIfNeeded: apply deferred cached="), null, 8);
                buildMediaItems(this.mCachedMediaDevices);
                this.mNeedRefresh = false;
                getMCallback().onDeviceListChanged();
            }
        }
    }

    public final void releaseSession() {
        int sessionReleaseType = getSessionReleaseType();
        MediaOutputMetricLogger mediaOutputMetricLogger = this.mMetricLogger;
        if (sessionReleaseType == 2) {
            mediaOutputMetricLogger.logInteractionStopSharing();
        } else {
            mediaOutputMetricLogger.logInteractionStopCasting();
        }
        this.mLocalMediaManager.mInfoMediaManager.releaseSession();
    }

    public final void removeDeviceFromPlayMedia(MediaDevice mediaDevice) {
        this.mMetricLogger.logInteractionContraction(mediaDevice);
        RoutingChangeInfo routingChangeInfo = new RoutingChangeInfo(1, mediaDevice.isSuggestedDevice());
        InfoMediaManager infoMediaManager = this.mLocalMediaManager.mInfoMediaManager;
        infoMediaManager.getClass();
        InfoMediaManager.setDeviceState(mediaDevice, 5);
        infoMediaManager.removeDeviceFromPlayMedia(mediaDevice, routingChangeInfo);
    }

    public final void setGroupListCollapsed(boolean z) {
        this.mIsGroupListCollapsed = z;
    }

    public final void setMCallback(Callback callback) {
        this.mCallback = callback;
    }

    public final void setRefreshing(boolean z) {
        this.mIsRefreshing = z;
    }

    public final void setTemporaryAllowListExceptionIfNeeded() {
        String str;
        PowerExemptionManager powerExemptionManager = this.mPowerExemptionManager;
        if (powerExemptionManager == null || (str = this.mPackageName) == null) {
            Log.w(TAG, "powerExemptionManager or package name is null");
        } else {
            powerExemptionManager.addToTemporaryAllowList(str, 325, ALLOWLIST_REASON, ALLOWLIST_DURATION_MS);
        }
    }

    public final void start(Callback callback) {
        InputRouteManager inputRouteManager;
        ((SystemClockImpl) this.mClock).getClass();
        this.mStartTime = android.os.SystemClock.elapsedRealtime();
        synchronized (this.mMediaDevicesLock) {
            this.mCachedMediaDevices.clear();
            this.mOutputMediaItemListProxy.clear();
        }
        String str = this.mPackageName;
        if (str != null && str.length() != 0) {
            MediaController mediaController = getMediaController();
            if (mediaController != null) {
                mediaController.unregisterCallback(this.mCb);
                PlaybackState playbackState = mediaController.getPlaybackState();
                if (playbackState != null) {
                    this.mCurrentState = playbackState.getState();
                }
                mediaController.registerCallback(this.mCb);
            } else {
                mediaController = null;
            }
            this.mMediaController = mediaController;
        }
        if (this.mMediaController == null && DEBUG) {
            Fragment$5$$ExternalSyntheticOutline0.m("No media controller for ", this.mPackageName, TAG);
        }
        setMCallback(callback);
        this.mNearbyDeviceInfoMap.clear();
        if (this.mMediaSwitchingType != MediaSwitchingType.INPUT) {
            NearbyMediaDevicesManager nearbyMediaDevicesManager = this.mNearbyMediaDevicesManager;
            if (nearbyMediaDevicesManager != null) {
                nearbyMediaDevicesManager.registerNearbyDevicesCallback(this);
            }
            this.mLocalMediaManager.registerCallback(this);
            InfoMediaManager infoMediaManager = this.mLocalMediaManager.mInfoMediaManager;
            infoMediaManager.getClass();
            Log.i("InfoMediaManager", "startScan()");
            infoMediaManager.startScanOnRouter();
        }
        if (this.mMediaSwitchingType != MediaSwitchingType.OUTPUT && (inputRouteManager = this.mInputRouteManager) != null) {
            inputRouteManager.registerCallback(this.mInputDeviceCallback);
        }
        this.mHasAdjustVolumeUserRestriction = checkIfAdjustVolumeRestrictionEnforced();
        JavaAdapter javaAdapter = this.mJavaAdapter;
        StateFlow inAudioSharing = this.mAudioSharingRepository.getInAudioSharing();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAudioShareJob = javaAdapter.alwaysCollectFlow(inAudioSharing, anonymousClass3);
    }

    public final void stop() {
        boolean z = this.mNeedRefresh;
        if (z || this.mIsRefreshing) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("stop: clear flags needRefresh=", " refreshing=", z, this.mIsRefreshing), null, 8);
        }
        this.mNeedRefresh = false;
        this.mIsRefreshing = false;
        MediaController mediaController = this.mMediaController;
        if (mediaController != null) {
            mediaController.unregisterCallback(this.mCb);
        }
        this.mMediaController = null;
        if (this.mMediaSwitchingType != MediaSwitchingType.INPUT) {
            this.mLocalMediaManager.unregisterCallback(this);
            this.mLocalMediaManager.stopScan();
            NearbyMediaDevicesManager nearbyMediaDevicesManager = this.mNearbyMediaDevicesManager;
            if (nearbyMediaDevicesManager != null) {
                nearbyMediaDevicesManager.unregisterNearbyDevicesCallback(this);
            }
        }
        synchronized (this.mMediaDevicesLock) {
            this.mCachedMediaDevices.clear();
            this.mOutputMediaItemListProxy.clear();
        }
        this.mNearbyDeviceInfoMap.clear();
        if (this.mMediaSwitchingType != MediaSwitchingType.OUTPUT) {
            InputRouteManager inputRouteManager = this.mInputRouteManager;
            if (inputRouteManager != null) {
                InputRouteManager.InputDeviceCallback inputDeviceCallback = this.mInputDeviceCallback;
                synchronized (inputRouteManager.mCallbackLock) {
                    ((CopyOnWriteArrayList) inputRouteManager.mCallbacks).remove(inputDeviceCallback);
                }
            }
            synchronized (this.mInputMediaDevicesLock) {
                this.mInputMediaItemList.clear();
            }
        }
        Job job = this.mAudioShareJob;
        if (job != null) {
            job.cancel(new CancellationException("MediaSwitchingController stopped"));
        }
    }

    public final void tryToLaunchInAppRoutingIntent(String str, View view) {
        ComponentName linkedItemComponentName = this.mLocalMediaManager.getLinkedItemComponentName();
        if (linkedItemComponentName != null) {
            DialogTransitionAnimator dialogTransitionAnimator = this.mDialogTransitionAnimator;
            DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
            ActivityTransitionAnimator.Controller controllerCreateActivityTransitionController = dialogTransitionAnimator.createActivityTransitionController(view, (Integer) null);
            Intent intent = new Intent("android.media.action.TRANSFER_MEDIA");
            intent.setComponent(linkedItemComponentName);
            intent.putExtra("android.media.extra.ROUTE_ID", str);
            intent.addFlags(268435456);
            getMCallback().dismissDialog();
            startMediaAppActivity(intent, controllerCreateActivityTransitionController);
        }
    }

    public final void tryToLaunchMediaApplication(View view) {
        DialogTransitionAnimator dialogTransitionAnimator = this.mDialogTransitionAnimator;
        DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
        ActivityTransitionAnimator.Controller controllerCreateActivityTransitionController = dialogTransitionAnimator.createActivityTransitionController(view, (Integer) null);
        Intent appLaunchIntent = getAppLaunchIntent();
        if (appLaunchIntent != null) {
            appLaunchIntent.addFlags(268435456);
            getMCallback().dismissDialog();
            startMediaAppActivity(appLaunchIntent, controllerCreateActivityTransitionController);
        }
    }

    public final void tryToLaunchMissingPermissionsResolveIntent() {
        Intent missingPermissionsResolveIntent = getMissingPermissionsResolveIntent();
        if (missingPermissionsResolveIntent != null) {
            getMCallback().dismissDialog();
            startMediaAppActivity$default(this, missingPermissionsResolveIntent, null, 2, null);
        }
    }

    public final void updateCurrentColorScheme(WallpaperColors wallpaperColors, boolean z) {
        this.mMediaOutputColorScheme = MediaOutputColorScheme.Factory.fromDynamicColors(new ColorScheme(wallpaperColors, z, 1));
    }
}
