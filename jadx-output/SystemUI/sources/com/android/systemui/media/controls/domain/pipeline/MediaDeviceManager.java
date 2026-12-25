package com.android.systemui.media.controls.domain.pipeline;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.MediaRouter2Manager;
import android.media.RoutingChangeInfo;
import android.media.RoutingSessionInfo;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.UserHandle;
import android.util.Log;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManager;
import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.media.MediaDevice;
import com.android.settingslib.media.SuggestedDeviceManager;
import com.android.settingslib.media.SuggestedDeviceState;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.media.MediaDeviceDrawableResult;
import com.android.systemui.media.OplusMediaDeviceManagerEx;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.MediaControlDrawables;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.shared.model.SuggestedMediaDeviceData;
import com.android.systemui.media.controls.shared.model.SuggestionData;
import com.android.systemui.media.controls.util.LocalMediaManagerFactory;
import com.android.systemui.media.controls.util.MediaControllerFactory;
import com.android.systemui.media.controls.util.SuggestedDeviceManagerFactory;
import com.android.systemui.media.muteawait.MediaMuteAwaitConnectionManager;
import com.android.systemui.media.muteawait.MediaMuteAwaitConnectionManagerFactory;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.heytap.accessory.constant.AFConstants;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaDeviceManager implements MediaDataManager.Listener {
    public static final Companion Companion = new Companion();
    private static final MediaDeviceData EMPTY_AND_DISABLED_MEDIA_DEVICE_DATA = new MediaDeviceData(false, null, null, null, null, 0, null, 120);
    private final Executor bgExecutor;
    private final ConfigurationController configurationController;
    private final Context context;
    private final MediaControllerFactory controllerFactory;
    private final Executor fgExecutor;
    private final Lazy localBluetoothManager;
    private final LocalMediaManagerFactory localMediaManagerFactory;
    private final MediaDeviceLogger logger;
    private final Lazy mr2manager;
    private final MediaMuteAwaitConnectionManagerFactory muteAwaitConnectionManagerFactory;
    private final SuggestedDeviceManagerFactory suggestedDeviceManagerFactory;
    private final Set<Listener> listeners = new LinkedHashSet();
    private final Map<String, Entry> entries = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Entry extends MediaController.Callback implements LocalMediaManager.DeviceCallback, SuggestedDeviceManager.Listener {
        public static final /* synthetic */ int $r8$clinit = 0;
        private AboutToConnectDevice aboutToConnectDeviceOverride;
        private final MediaDeviceManager$Entry$configListener$1 configListener;
        private final MediaController controller;
        private MediaDeviceData current;
        public final boolean isResumption;
        public boolean isThemeChange;
        private final String key;
        private final LocalMediaManager localMediaManager;
        private final MediaMuteAwaitConnectionManager muteAwaitConnectionManager;
        private final String oldKey;
        public int playbackType;
        private String playbackVolumeControlId;
        private final Runnable requestSuggestionRunnable;
        public boolean started;
        private final SuggestedDeviceManager suggestedDeviceManager;
        private SuggestionData suggestionData;

        public static Unit $r8$lambda$OqTePxwUbGvcWlcK6lv1iUZfbD8(Entry entry, SuggestedDeviceState suggestedDeviceState) {
            entry.suggestedDeviceManager.connectSuggestedDevice(suggestedDeviceState, new RoutingChangeInfo(2, true));
            return Unit.INSTANCE;
        }

        public Entry(String str, String str2, MediaController mediaController, LocalMediaManager localMediaManager, MediaMuteAwaitConnectionManager mediaMuteAwaitConnectionManager, SuggestedDeviceManager suggestedDeviceManager, boolean z) {
            this.key = str;
            this.oldKey = str2;
            this.controller = mediaController;
            this.localMediaManager = localMediaManager;
            this.muteAwaitConnectionManager = mediaMuteAwaitConnectionManager;
            this.suggestedDeviceManager = suggestedDeviceManager;
            this.isResumption = z;
            MediaDeviceManager$Entry$stop$1 mediaDeviceManager$Entry$stop$1 = new MediaDeviceManager$Entry$stop$1(1);
            mediaDeviceManager$Entry$stop$1.this$1 = MediaDeviceManager.this;
            mediaDeviceManager$Entry$stop$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.requestSuggestionRunnable = mediaDeviceManager$Entry$stop$1;
            MediaDeviceManager$Entry$configListener$1 mediaDeviceManager$Entry$configListener$1 = new MediaDeviceManager$Entry$configListener$1();
            mediaDeviceManager$Entry$configListener$1.this$0 = this;
            mediaDeviceManager$Entry$configListener$1.this$1 = MediaDeviceManager.this;
            VarHandle.storeStoreFence();
            this.configListener = mediaDeviceManager$Entry$configListener$1;
        }

        private final MediaDeviceData getBroadcastDevice() {
            LocalBluetoothManager localBluetoothManager = (LocalBluetoothManager) MediaDeviceManager.this.localBluetoothManager.get();
            if (localBluetoothManager == null) {
                Log.d("MediaDeviceManager", "Can not get LocalBluetoothManager");
                return null;
            }
            LocalBluetoothProfileManager profileManager = localBluetoothManager.getProfileManager();
            if (profileManager == null) {
                Log.d("MediaDeviceManager", "Can not get LocalBluetoothProfileManager");
                return null;
            }
            LocalBluetoothLeBroadcast leAudioBroadcastProfile = profileManager.getLeAudioBroadcastProfile();
            if (leAudioBroadcastProfile != null && leAudioBroadcastProfile.isEnabled(null)) {
                return new MediaDeviceData(true, MediaControlDrawables.INSTANCE.getLeAudioSharing(MediaDeviceManager.this.context), MediaDeviceManager.this.context.getString(R.string.audio_sharing_description), null, null, 0, null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
            }
            Log.d("MediaDeviceManager", "Can not get LocalBluetoothLeBroadcast");
            return null;
        }

        private final MediaDeviceData getRemoteDeviceFallback() {
            return new MediaDeviceData(false, MediaControlDrawables.INSTANCE.getHomeDevices(MediaDeviceManager.this.context), MediaDeviceManager.this.context.getString(R.string.media_seamless_other_device), null, null, 0, null, 120);
        }

        private final MediaDeviceData getSassDevice() {
            AboutToConnectDevice aboutToConnectDevice = this.aboutToConnectDeviceOverride;
            if (aboutToConnectDevice == null) {
                return null;
            }
            MediaDevice fullMediaDevice = aboutToConnectDevice.getFullMediaDevice();
            return fullMediaDevice != null ? toMediaDeviceData(fullMediaDevice) : aboutToConnectDevice.getBackupMediaDeviceData();
        }

        public final void dump(PrintWriter printWriter) {
            MediaController.PlaybackInfo playbackInfo;
            MediaController.PlaybackInfo playbackInfo2;
            MediaController mediaController = this.controller;
            String volumeControlId = null;
            RoutingSessionInfo routingSessionForMediaController = mediaController != null ? ((MediaRouter2Manager) MediaDeviceManager.this.mr2manager.get()).getRoutingSessionForMediaController(mediaController) : null;
            List selectedRoutes = routingSessionForMediaController != null ? ((MediaRouter2Manager) MediaDeviceManager.this.mr2manager.get()).getSelectedRoutes(routingSessionForMediaController) : null;
            MediaDeviceData mediaDeviceData = this.current;
            printWriter.println("    current device is " + ((Object) (mediaDeviceData != null ? mediaDeviceData.getName() : null)));
            MediaController mediaController2 = this.controller;
            Integer numValueOf = (mediaController2 == null || (playbackInfo2 = mediaController2.getPlaybackInfo()) == null) ? null : Integer.valueOf(playbackInfo2.getPlaybackType());
            printWriter.println("    PlaybackType=" + numValueOf + " (1 for local, 2 for remote) cached=" + this.playbackType);
            MediaController mediaController3 = this.controller;
            if (mediaController3 != null && (playbackInfo = mediaController3.getPlaybackInfo()) != null) {
                volumeControlId = playbackInfo.getVolumeControlId();
            }
            printWriter.println("    volumeControlId=" + volumeControlId + " cached= " + this.playbackVolumeControlId);
            StringBuilder sb = new StringBuilder("    routingSession=");
            sb.append(routingSessionForMediaController);
            printWriter.println(sb.toString());
            printWriter.println("    selectedRoutes=" + selectedRoutes);
            List<MediaDevice> mediaDevices = this.localMediaManager.getMediaDevices();
            ArrayList arrayList = new ArrayList();
            for (Object obj : mediaDevices) {
                if (((MediaDevice) obj).isSelected()) {
                    arrayList.add(obj);
                }
            }
            printWriter.println("    selectedDevices=" + arrayList);
            printWriter.println("    currentConnectedDevice=" + this.localMediaManager.getCurrentConnectedDevice());
        }

        public final MediaController getController() {
            return this.controller;
        }

        public final String getKey() {
            return this.key;
        }

        public final LocalMediaManager getLocalMediaManager() {
            return this.localMediaManager;
        }

        public final MediaMuteAwaitConnectionManager getMuteAwaitConnectionManager() {
            return this.muteAwaitConnectionManager;
        }

        public final String getOldKey() {
            return this.oldKey;
        }

        public final SuggestedDeviceManager getSuggestedDeviceManager() {
            return this.suggestedDeviceManager;
        }

        public final MediaSession.Token getToken() {
            MediaController mediaController = this.controller;
            if (mediaController != null) {
                return mediaController.getSessionToken();
            }
            return null;
        }

        @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
        public void onAboutToConnectDeviceAdded(String str, String str2, Drawable drawable) {
            this.aboutToConnectDeviceOverride = new AboutToConnectDevice(this.localMediaManager.getMediaDeviceById(str), new MediaDeviceData(true, drawable, str2, null, null, 0, null, 120));
            updateCurrent(true);
        }

        @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
        public final void onAboutToConnectDeviceRemoved() {
            this.aboutToConnectDeviceOverride = null;
            updateCurrent(true);
        }

        @Override // android.media.session.MediaController.Callback
        public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            int playbackType = playbackInfo.getPlaybackType();
            String volumeControlId = playbackInfo.getVolumeControlId();
            if (playbackType == this.playbackType && Intrinsics.areEqual(volumeControlId, this.playbackVolumeControlId)) {
                return;
            }
            this.playbackType = playbackType;
            this.playbackVolumeControlId = volumeControlId;
            updateCurrent(true);
        }

        @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
        public void onDeviceListUpdate(List<? extends MediaDevice> list) {
            Executor executor = MediaDeviceManager.this.bgExecutor;
            MediaDeviceManager$Entry$onDeviceListUpdate$1 mediaDeviceManager$Entry$onDeviceListUpdate$1 = new MediaDeviceManager$Entry$onDeviceListUpdate$1(0);
            mediaDeviceManager$Entry$onDeviceListUpdate$1.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(mediaDeviceManager$Entry$onDeviceListUpdate$1);
        }

        @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
        public void onSelectedDeviceStateChanged(MediaDevice mediaDevice, int i) {
            Executor executor = MediaDeviceManager.this.bgExecutor;
            MediaDeviceManager$Entry$onDeviceListUpdate$1 mediaDeviceManager$Entry$onDeviceListUpdate$1 = new MediaDeviceManager$Entry$onDeviceListUpdate$1(2);
            mediaDeviceManager$Entry$onDeviceListUpdate$1.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(mediaDeviceManager$Entry$onDeviceListUpdate$1);
        }

        @Override // com.android.settingslib.media.SuggestedDeviceManager.Listener
        public void onSuggestedDeviceStateUpdated(SuggestedDeviceState suggestedDeviceState) {
            if (this.isResumption) {
                return;
            }
            Executor executor = MediaDeviceManager.this.bgExecutor;
            MediaDeviceManager$Entry$stop$1 mediaDeviceManager$Entry$stop$1 = new MediaDeviceManager$Entry$stop$1(4);
            mediaDeviceManager$Entry$stop$1.this$0 = this;
            mediaDeviceManager$Entry$stop$1.this$1 = suggestedDeviceState;
            VarHandle.storeStoreFence();
            executor.execute(mediaDeviceManager$Entry$stop$1);
        }

        public final void stop() {
            Executor executor = MediaDeviceManager.this.bgExecutor;
            MediaDeviceManager mediaDeviceManager = MediaDeviceManager.this;
            MediaDeviceManager$Entry$stop$1 mediaDeviceManager$Entry$stop$1 = new MediaDeviceManager$Entry$stop$1(0);
            mediaDeviceManager$Entry$stop$1.this$0 = this;
            mediaDeviceManager$Entry$stop$1.this$1 = mediaDeviceManager;
            VarHandle.storeStoreFence();
            executor.execute(mediaDeviceManager$Entry$stop$1);
        }

        public final MediaDeviceData toMediaDeviceData(MediaDevice mediaDevice) {
            MediaDeviceDrawableResult mediaDrawable = ((OplusMediaDeviceManagerEx) DependencyEx.sDependency.getDependency(OplusMediaDeviceManagerEx.class)).getMediaDrawable(mediaDevice);
            Drawable icon = mediaDrawable.getIcon();
            OplusMediaDeviceManagerEx oplusMediaDeviceManagerEx = (OplusMediaDeviceManagerEx) DependencyEx.sDependency.getDependency(OplusMediaDeviceManagerEx.class);
            MediaController mediaController = this.controller;
            return new MediaDeviceData(true, icon, oplusMediaDeviceManagerEx.getPhoneName(mediaDevice, mediaController, mediaController != null ? ((MediaRouter2Manager) MediaDeviceManager.this.mr2manager.get()).getRoutingSessionForMediaController(mediaController) : null), null, mediaDevice.getId(), mediaDrawable.getIconResId(), mediaDrawable.getIconWithoutTheme(), 8);
        }

        public final void updateCurrent(boolean z) {
            MediaDeviceData broadcastDevice;
            MediaController.PlaybackInfo playbackInfo;
            int i;
            MediaDeviceData mediaDeviceData = this.current;
            MediaDevice currentConnectedDevice = this.localMediaManager.getCurrentConnectedDevice();
            MediaDeviceData mediaDeviceData2 = currentConnectedDevice != null ? toMediaDeviceData(currentConnectedDevice) : null;
            MediaController mediaController = this.controller;
            int i2 = 0;
            if (mediaController == null || (playbackInfo = mediaController.getPlaybackInfo()) == null || playbackInfo.getPlaybackType() != 2) {
                broadcastDevice = getBroadcastDevice();
                MediaDeviceData sassDevice = getSassDevice();
                if (broadcastDevice == null) {
                    MediaDeviceData mediaDeviceData3 = sassDevice == null ? mediaDeviceData2 : sassDevice;
                    MediaDeviceManager.this.logger.logLocalDevice(broadcastDevice, sassDevice, mediaDeviceData2);
                    broadcastDevice = mediaDeviceData3;
                }
            } else {
                CharSequence sessionName = this.localMediaManager.getSessionName();
                if (mediaDeviceData2 == null) {
                    broadcastDevice = null;
                } else {
                    List<MediaDevice> mediaDevices = this.localMediaManager.getMediaDevices();
                    if ((mediaDevices instanceof Collection) && mediaDevices.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator<T> it = mediaDevices.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (((MediaDevice) it.next()).isSelected() && (i = i + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                                throw null;
                            }
                        }
                    }
                    broadcastDevice = mediaDeviceData2.copy(mediaDeviceData2.enabled, i > 1 ? MediaControlDrawables.INSTANCE.getGroupDevice(MediaDeviceManager.this.context) : mediaDeviceData2.getIcon(), sessionName == null ? mediaDeviceData2.getName() : sessionName, mediaDeviceData2.intent, mediaDeviceData2.id, mediaDeviceData2.iconResId, mediaDeviceData2.iconWithoutTheme);
                }
                if (broadcastDevice == null) {
                    broadcastDevice = getRemoteDeviceFallback();
                }
                MediaDeviceManager.this.logger.logRemoteDevice(sessionName, mediaDeviceData2);
            }
            if (broadcastDevice == null) {
                broadcastDevice = MediaDeviceManager.EMPTY_AND_DISABLED_MEDIA_DEVICE_DATA;
                MediaDeviceLogger mediaDeviceLogger = MediaDeviceManager.this.logger;
                CharSequence name = broadcastDevice.getName();
                mediaDeviceLogger.logNewDeviceName(name != null ? name.toString() : null);
            }
            boolean zEqualsWithoutIcon = broadcastDevice.equalsWithoutIcon(mediaDeviceData);
            if (this.started && zEqualsWithoutIcon && !this.isThemeChange) {
                return;
            }
            this.isThemeChange = false;
            this.current = broadcastDevice;
            if (z) {
                Executor executor = MediaDeviceManager.this.fgExecutor;
                MediaDeviceManager mediaDeviceManager = MediaDeviceManager.this;
                MediaDeviceManager$Entry$updateCurrent$1 mediaDeviceManager$Entry$updateCurrent$1 = new MediaDeviceManager$Entry$updateCurrent$1(i2);
                mediaDeviceManager$Entry$updateCurrent$1.this$0 = mediaDeviceManager;
                mediaDeviceManager$Entry$updateCurrent$1.this$1 = this;
                mediaDeviceManager$Entry$updateCurrent$1.$newCurrent = broadcastDevice;
                VarHandle.storeStoreFence();
                executor.execute(mediaDeviceManager$Entry$updateCurrent$1);
            }
        }

        public final void updateSuggestion(SuggestedDeviceState suggestedDeviceState, boolean z) {
            SuggestedMediaDeviceData suggestedMediaDeviceData;
            SuggestionData suggestionData = this.suggestionData;
            if (suggestedDeviceState != null) {
                MediaDeviceManager mediaDeviceManager = MediaDeviceManager.this;
                String deviceDisplayName = suggestedDeviceState.getSuggestedDeviceInfo().getDeviceDisplayName();
                Drawable icon = suggestedDeviceState.getIcon(mediaDeviceManager.context);
                int connectionState = suggestedDeviceState.getConnectionState();
                MediaDeviceManager$Entry$$ExternalSyntheticLambda0 mediaDeviceManager$Entry$$ExternalSyntheticLambda0 = new MediaDeviceManager$Entry$$ExternalSyntheticLambda0();
                mediaDeviceManager$Entry$$ExternalSyntheticLambda0.f$0 = this;
                mediaDeviceManager$Entry$$ExternalSyntheticLambda0.f$1 = suggestedDeviceState;
                VarHandle.storeStoreFence();
                suggestedMediaDeviceData = new SuggestedMediaDeviceData(deviceDisplayName, connectionState, icon, mediaDeviceManager$Entry$$ExternalSyntheticLambda0);
            } else {
                suggestedMediaDeviceData = null;
            }
            SuggestionData suggestionData2 = new SuggestionData(suggestedMediaDeviceData, this.requestSuggestionRunnable);
            if (suggestionData2.equalsWithoutConnect(suggestionData)) {
                return;
            }
            this.suggestionData = suggestionData2;
            if (z) {
                Executor executor = MediaDeviceManager.this.fgExecutor;
                MediaDeviceManager mediaDeviceManager2 = MediaDeviceManager.this;
                MediaDeviceManager$Entry$updateCurrent$1 mediaDeviceManager$Entry$updateCurrent$1 = new MediaDeviceManager$Entry$updateCurrent$1(1);
                mediaDeviceManager$Entry$updateCurrent$1.this$0 = mediaDeviceManager2;
                mediaDeviceManager$Entry$updateCurrent$1.this$1 = this;
                mediaDeviceManager$Entry$updateCurrent$1.$newCurrent = suggestionData2;
                VarHandle.storeStoreFence();
                executor.execute(mediaDeviceManager$Entry$updateCurrent$1);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener {
        void onKeyRemoved(String str, boolean z);

        void onMediaDeviceAndSuggestionDataChanged(String str, String str2, MediaDeviceData mediaDeviceData, SuggestionData suggestionData);

        void onMediaDeviceChanged(String str, String str2, MediaDeviceData mediaDeviceData);

        void onSuggestionDataChanged(String str, String str2, SuggestionData suggestionData);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager$onMediaDataRemoved$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $key;
        public /* synthetic */ boolean $userInitiated;
        public /* synthetic */ MediaDeviceManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            MediaDeviceManager.access$onMediaRemoved(this.this$0, this.$key, this.$userInitiated);
        }
    }

    public MediaDeviceManager(Context context, MediaControllerFactory mediaControllerFactory, LocalMediaManagerFactory localMediaManagerFactory, SuggestedDeviceManagerFactory suggestedDeviceManagerFactory, Lazy lazy, MediaMuteAwaitConnectionManagerFactory mediaMuteAwaitConnectionManagerFactory, ConfigurationController configurationController, Lazy lazy2, Executor executor, Executor executor2, MediaDeviceLogger mediaDeviceLogger) {
        this.context = context;
        this.controllerFactory = mediaControllerFactory;
        this.localMediaManagerFactory = localMediaManagerFactory;
        this.suggestedDeviceManagerFactory = suggestedDeviceManagerFactory;
        this.mr2manager = lazy;
        this.muteAwaitConnectionManagerFactory = mediaMuteAwaitConnectionManagerFactory;
        this.configurationController = configurationController;
        this.localBluetoothManager = lazy2;
        this.fgExecutor = executor;
        this.bgExecutor = executor2;
        this.logger = mediaDeviceLogger;
    }

    public static final void access$onMediaLoaded(MediaDeviceManager mediaDeviceManager, String str, String str2, MediaData mediaData) {
        Entry entryRemove;
        if (str2 != null && !str2.equals(str) && (entryRemove = mediaDeviceManager.entries.remove(str2)) != null) {
            entryRemove.stop();
        }
        Entry entry = mediaDeviceManager.entries.get(str);
        if (entry == null || !Intrinsics.areEqual(entry.getToken(), mediaData.getToken())) {
            if (entry != null) {
                entry.stop();
            }
            if (mediaData.getDevice() != null) {
                Executor executor = mediaDeviceManager.fgExecutor;
                MediaDeviceManager$onMediaLoaded$1 mediaDeviceManager$onMediaLoaded$1 = new MediaDeviceManager$onMediaLoaded$1(0);
                mediaDeviceManager$onMediaLoaded$1.this$0 = mediaDeviceManager;
                mediaDeviceManager$onMediaLoaded$1.$key = str;
                mediaDeviceManager$onMediaLoaded$1.$oldKey = str2;
                mediaDeviceManager$onMediaLoaded$1.$data = mediaData;
                VarHandle.storeStoreFence();
                executor.execute(mediaDeviceManager$onMediaLoaded$1);
                return;
            }
            MediaSession.Token token = mediaData.getToken();
            MediaController mediaControllerCreate = token != null ? mediaDeviceManager.controllerFactory.create(token) : null;
            LocalMediaManager localMediaManagerCreateForAppRouting = mediaDeviceManager.localMediaManagerFactory.createForAppRouting(UserHandle.getUserHandleForUid(mediaData.getAppUid()), mediaData.getPackageName(), mediaControllerCreate != null ? mediaControllerCreate.getSessionToken() : null);
            Entry entry2 = mediaDeviceManager.new Entry(str, str2, mediaControllerCreate, localMediaManagerCreateForAppRouting, mediaDeviceManager.muteAwaitConnectionManagerFactory.create(localMediaManagerCreateForAppRouting), mediaDeviceManager.suggestedDeviceManagerFactory.create(localMediaManagerCreateForAppRouting), mediaData.getResumption());
            mediaDeviceManager.entries.put(str, entry2);
            MediaDeviceManager mediaDeviceManager2 = MediaDeviceManager.this;
            Executor executor2 = mediaDeviceManager2.bgExecutor;
            MediaDeviceManager$Entry$stop$1 mediaDeviceManager$Entry$stop$1 = new MediaDeviceManager$Entry$stop$1(3);
            mediaDeviceManager$Entry$stop$1.this$0 = entry2;
            mediaDeviceManager$Entry$stop$1.this$1 = mediaDeviceManager2;
            VarHandle.storeStoreFence();
            executor2.execute(mediaDeviceManager$Entry$stop$1);
        }
    }

    public static final void access$onMediaRemoved(MediaDeviceManager mediaDeviceManager, String str, boolean z) {
        Entry entryRemove = mediaDeviceManager.entries.remove(str);
        if (entryRemove != null) {
            entryRemove.stop();
        }
        Executor executor = mediaDeviceManager.fgExecutor;
        MediaDeviceManager$onMediaRemoved$1 mediaDeviceManager$onMediaRemoved$1 = new MediaDeviceManager$onMediaRemoved$1();
        mediaDeviceManager$onMediaRemoved$1.$token = entryRemove;
        mediaDeviceManager$onMediaRemoved$1.this$0 = mediaDeviceManager;
        mediaDeviceManager$onMediaRemoved$1.$key = str;
        mediaDeviceManager$onMediaRemoved$1.$userInitiated = z;
        VarHandle.storeStoreFence();
        executor.execute(mediaDeviceManager$onMediaRemoved$1);
    }

    public static final void access$processDevice(MediaDeviceManager mediaDeviceManager, String str, String str2, MediaDeviceData mediaDeviceData) {
        Iterator<T> it = mediaDeviceManager.listeners.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).onMediaDeviceChanged(str, str2, mediaDeviceData);
        }
    }

    public static final void access$processMediaDeviceAndSuggestionData(MediaDeviceManager mediaDeviceManager, String str, String str2, MediaDeviceData mediaDeviceData, SuggestionData suggestionData) {
        Iterator<T> it = mediaDeviceManager.listeners.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).onMediaDeviceAndSuggestionDataChanged(str, str2, mediaDeviceData, suggestionData);
        }
    }

    public static final void access$processSuggestionData(MediaDeviceManager mediaDeviceManager, String str, String str2, SuggestionData suggestionData) {
        Iterator<T> it = mediaDeviceManager.listeners.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).onSuggestionDataChanged(str, str2, suggestionData);
        }
    }

    public final boolean addListener(Listener listener) {
        return this.listeners.add(listener);
    }

    public final void dump(PrintWriter printWriter) {
        printWriter.println("MediaDeviceManager state:");
        for (Map.Entry<String, Entry> entry : this.entries.entrySet()) {
            String key = entry.getKey();
            Entry value = entry.getValue();
            printWriter.println("  key=" + key);
            value.dump(printWriter);
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        this.logger.logMediaNotificationEnteredDeviceManager(mediaData.getPackageName(), mediaData.getSong());
        Executor executor = this.bgExecutor;
        MediaDeviceManager$onMediaLoaded$1 mediaDeviceManager$onMediaLoaded$1 = new MediaDeviceManager$onMediaLoaded$1(1);
        mediaDeviceManager$onMediaLoaded$1.this$0 = this;
        mediaDeviceManager$onMediaLoaded$1.$key = str;
        mediaDeviceManager$onMediaLoaded$1.$oldKey = str2;
        mediaDeviceManager$onMediaLoaded$1.$data = mediaData;
        VarHandle.storeStoreFence();
        executor.execute(mediaDeviceManager$onMediaLoaded$1);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataRemoved(String str, boolean z) {
        Executor executor = this.bgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$key = str;
        anonymousClass1.$userInitiated = z;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public final boolean removeListener(Listener listener) {
        return this.listeners.remove(listener);
    }
}
