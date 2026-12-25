package com.android.settingslib.media;

import android.content.ComponentName;
import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.RouteListingPreference;
import android.media.RoutingChangeInfo;
import android.media.RoutingSessionInfo;
import android.media.SuggestedDeviceInfo;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.HandlerThread;
import android.os.Process;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.media.LocalMediaManager;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import java.lang.invoke.VarHandle;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class InfoMediaManager {
    public static final boolean DEBUG = Log.isLoggable("InfoMediaManager", 3);
    public final LocalBluetoothManager mBluetoothManager;
    public HandlerThread mCallbackHandlerThread;
    public final Context mContext;
    public MediaDevice mCurrentConnectedDevice;
    public MediaController.PlaybackInfo mLastKnownPlaybackInfo;
    public MissingPermissionsInfo mLastNotifiedMissingPermissionsInfo;
    public MediaController mMediaController;
    public final String mPackageName;
    public final UserHandle mUserHandle;
    public final Object mLock = new Object();
    public final List mMediaDevices = new ArrayList();
    public final Set mCallbacks = new CopyOnWriteArraySet();
    public final Map mSuggestedDeviceMap = new HashMap();
    public final MediaControllerCallback mMediaControllerCallback = new MediaControllerCallback();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Api34Impl {
        public static List<MediaRoute2Info> arrangeRouteListByPreference(List<MediaRoute2Info> list, List<MediaRoute2Info> list2, RouteListingPreference routeListingPreference) {
            List<RouteListingPreference.Item> items = routeListingPreference.getItems();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            HashSet hashSet = new HashSet();
            if (preferRouteListingOrdering(routeListingPreference)) {
                Iterator<MediaRoute2Info> it = list.iterator();
                while (it.hasNext()) {
                    hashSet.add(it.next().getId());
                }
                for (RouteListingPreference.Item item : items) {
                    if (hashSet.contains(item.getRouteId())) {
                        linkedHashSet.add(item.getRouteId());
                    }
                }
            }
            if (linkedHashSet.size() != list.size()) {
                Iterator<MediaRoute2Info> it2 = list.iterator();
                while (it2.hasNext()) {
                    linkedHashSet.add(it2.next().getId());
                }
            }
            for (MediaRoute2Info mediaRoute2Info : list2) {
                if (mediaRoute2Info.isSystemRoute()) {
                    linkedHashSet.add(mediaRoute2Info.getId());
                }
            }
            Map map = (Map) Stream.concat(list.stream(), list2.stream()).collect(Collectors.toMap(new InfoMediaManager$$ExternalSyntheticLambda0(2), Function.identity(), new InfoMediaManager$Api34Impl$$ExternalSyntheticLambda1()));
            Iterator<RouteListingPreference.Item> it3 = items.iterator();
            while (it3.hasNext()) {
                MediaRoute2Info mediaRoute2Info2 = (MediaRoute2Info) map.get(it3.next().getRouteId());
                if (mediaRoute2Info2 != null) {
                    linkedHashSet.add(mediaRoute2Info2.getId());
                }
            }
            Stream stream = linkedHashSet.stream();
            Objects.requireNonNull(map);
            InfoMediaManager$Api34Impl$$ExternalSyntheticLambda2 infoMediaManager$Api34Impl$$ExternalSyntheticLambda2 = new InfoMediaManager$Api34Impl$$ExternalSyntheticLambda2();
            infoMediaManager$Api34Impl$$ExternalSyntheticLambda2.f$0 = map;
            VarHandle.storeStoreFence();
            return (List) stream.map(infoMediaManager$Api34Impl$$ExternalSyntheticLambda2).collect(Collectors.toList());
        }

        public static List<MediaRoute2Info> filterDuplicatedIds(List<MediaRoute2Info> list) {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            for (MediaRoute2Info mediaRoute2Info : list) {
                if (Collections.disjoint(mediaRoute2Info.getDeduplicationIds(), hashSet)) {
                    arrayList.add(mediaRoute2Info);
                    hashSet.addAll(mediaRoute2Info.getDeduplicationIds());
                }
            }
            return arrayList;
        }

        public static ComponentName getLinkedItemComponentName(RouteListingPreference routeListingPreference) {
            if (routeListingPreference == null) {
                return null;
            }
            return routeListingPreference.getLinkedItemComponentName();
        }

        public static boolean preferRouteListingOrdering(RouteListingPreference routeListingPreference) {
            return (routeListingPreference == null || routeListingPreference.getUseSystemOrdering()) ? false : true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaControllerCallback extends MediaController.Callback {
        public MediaControllerCallback() {
        }

        @Override // android.media.session.MediaController.Callback
        public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            if (playbackInfo.getPlaybackType() != InfoMediaManager.this.mLastKnownPlaybackInfo.getPlaybackType() || !TextUtils.equals(playbackInfo.getVolumeControlId(), InfoMediaManager.this.mLastKnownPlaybackInfo.getVolumeControlId())) {
                InfoMediaManager.this.refreshDevices();
            }
            InfoMediaManager.this.mLastKnownPlaybackInfo = playbackInfo;
        }

        @Override // android.media.session.MediaController.Callback
        public final void onSessionDestroyed() {
            InfoMediaManager infoMediaManager = InfoMediaManager.this;
            infoMediaManager.mMediaController = null;
            infoMediaManager.refreshDevices();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class PackageNotAvailableException extends Exception {
    }

    public InfoMediaManager(Context context, String str, UserHandle userHandle, LocalBluetoothManager localBluetoothManager, MediaController mediaController) {
        this.mContext = context;
        this.mBluetoothManager = localBluetoothManager;
        this.mPackageName = str;
        this.mUserHandle = userHandle;
        this.mMediaController = mediaController;
        if (mediaController != null) {
            this.mLastKnownPlaybackInfo = mediaController.getPlaybackInfo();
        }
    }

    public static InfoMediaManager createInstance(Context context, String str, UserHandle userHandle, LocalBluetoothManager localBluetoothManager, MediaSession.Token token) {
        Context context2;
        LocalBluetoothManager localBluetoothManager2;
        MediaController mediaController = token != null ? new MediaController(context, token) : null;
        if (TextUtils.isEmpty(str)) {
            str = context.getPackageName();
        }
        String str2 = str;
        if (userHandle == null) {
            userHandle = Process.myUserHandle();
        }
        UserHandle userHandle2 = userHandle;
        try {
            context2 = context;
            localBluetoothManager2 = localBluetoothManager;
            try {
                return new RouterInfoMediaManager(context2, str2, userHandle2, localBluetoothManager2, mediaController);
            } catch (PackageNotAvailableException e) {
                e = e;
                Log.w("InfoMediaManager", "Returning a no-op InfoMediaManager for package " + str2, e);
                return new NoOpInfoMediaManager(context2, str2, userHandle2, localBluetoothManager2, mediaController);
            }
        } catch (PackageNotAvailableException e2) {
            e = e2;
            context2 = context;
            localBluetoothManager2 = localBluetoothManager;
        }
    }

    private RoutingSessionInfo getActiveRoutingSession() {
        List<RoutingSessionInfo> routingSessionsForPackage = getRoutingSessionsForPackage();
        RoutingSessionInfo routingSessionInfo = (RoutingSessionInfo) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, routingSessionsForPackage);
        MediaController mediaController = this.mMediaController;
        if (mediaController != null) {
            MediaController.PlaybackInfo playbackInfo = mediaController.getPlaybackInfo();
            if (playbackInfo.getPlaybackType() == 1) {
                return routingSessionsForPackage.get(0);
            }
            String volumeControlId = playbackInfo.getVolumeControlId();
            for (RoutingSessionInfo routingSessionInfo2 : routingSessionsForPackage) {
                if (TextUtils.equals(volumeControlId, routingSessionInfo2.getId()) || (TextUtils.equals(volumeControlId, routingSessionInfo2.getOriginalId()) && TextUtils.equals(this.mMediaController.getPackageName(), routingSessionInfo2.getOwnerPackageName()))) {
                    return routingSessionInfo2;
                }
            }
        }
        return routingSessionInfo;
    }

    public static String getLogInfo(List list) {
        StringBuilder sb = new StringBuilder("[");
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                MediaRoute2Info mediaRoute2Info = (MediaRoute2Info) list.get(i);
                if (mediaRoute2Info != null) {
                    sb.append(replaceFullNameWithSecureChar(mediaRoute2Info.getName()));
                    sb.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                    sb.append(mediaRoute2Info.getType());
                    if (i != size - 1) {
                        sb.append(" | ");
                    }
                }
            }
        }
        sb.append("]");
        return sb.toString();
    }

    private List<MediaDevice> getMediaDevices() {
        ArrayList arrayList;
        synchronized (this.mLock) {
            arrayList = new ArrayList(this.mMediaDevices);
        }
        return arrayList;
    }

    private Map<String, RouteListingPreference.Item> getRouteListingPreferenceMap() {
        RouteListingPreference routeListingPreference = getRouteListingPreference();
        return routeListingPreference != null ? (Map) routeListingPreference.getItems().stream().collect(Collectors.toMap(new InfoMediaManager$$ExternalSyntheticLambda0(0), new InfoMediaManager$$ExternalSyntheticLambda0(1))) : new HashMap();
    }

    private Map.Entry<String, List<SuggestedDeviceInfo>> getSuggestionsWithPackage() {
        synchronized (this.mLock) {
            try {
                List list = (List) this.mSuggestedDeviceMap.get(this.mPackageName);
                if (list != null) {
                    return new AbstractMap.SimpleEntry(this.mPackageName, list);
                }
                if (this.mSuggestedDeviceMap.size() == 1) {
                    Map.Entry<String, List<SuggestedDeviceInfo>> entry = (Map.Entry) ((HashMap) this.mSuggestedDeviceMap).entrySet().iterator().next();
                    if (entry.getValue() != null) {
                        return entry;
                    }
                }
                return new AbstractMap.SimpleEntry("", Collections.EMPTY_LIST);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String replaceFullNameWithSecureChar(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        if (charSequence.isEmpty()) {
            return "";
        }
        int length = charSequence.length();
        int i = length / 2;
        char[] cArr = new char[length];
        for (int i2 = 0; i2 < length; i2++) {
            if (i2 < i) {
                cArr[i2] = charSequence.charAt(i2);
            } else {
                cArr[i2] = '*';
            }
        }
        return new String(cArr);
    }

    public static void setDeviceState(MediaDevice mediaDevice, int i) {
        if (mediaDevice.getState() == i) {
            return;
        }
        mediaDevice.setState(i);
    }

    public final boolean addDeviceToPlayMedia(MediaDevice mediaDevice, RoutingChangeInfo routingChangeInfo) {
        Log.i("InfoMediaManager", "addDeviceToPlayMedia(), device = " + replaceFullNameWithSecureChar(mediaDevice.getName()) + "/" + replaceFullNameWithSecureChar(mediaDevice.getId()));
        RoutingSessionInfo activeRoutingSession = getActiveRoutingSession();
        if (activeRoutingSession.getSelectableRoutes().contains(mediaDevice.mRouteInfo.getId())) {
            selectRoute(mediaDevice.mRouteInfo, activeRoutingSession, routingChangeInfo);
            return true;
        }
        Log.w("InfoMediaManager", "addDeviceToPlayMedia() Ignoring selecting a non-selectable device : " + replaceFullNameWithSecureChar(mediaDevice.getName()));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e1  */
    /* JADX WARN: Type inference failed for: r11v15, types: [com.android.settingslib.media.MediaDevice] */
    /* JADX WARN: Type inference failed for: r11v17, types: [com.android.settingslib.media.MediaDevice, com.android.settingslib.media.PhoneMediaDevice] */
    /* JADX WARN: Type inference failed for: r2v23, types: [com.android.settingslib.media.BluetoothMediaDevice] */
    @com.android.internal.annotations.GuardedBy({"mLock"})
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void addMediaDeviceLocked(android.media.MediaRoute2Info r10, android.media.RoutingSessionInfo r11, android.media.RouteListingPreference.Item r12) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.InfoMediaManager.addMediaDeviceLocked(android.media.MediaRoute2Info, android.media.RoutingSessionInfo, android.media.RouteListingPreference$Item):void");
    }

    public final void adjustSessionVolume(int i) {
        ExifInterface$$ExternalSyntheticOutline1.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "adjustSessionVolume() adjust volume: ", ", with : "), this.mPackageName, "InfoMediaManager");
        setSessionVolume(getActiveRoutingSession(), i);
    }

    public abstract void deselectRoute(MediaRoute2Info mediaRoute2Info, RoutingSessionInfo routingSessionInfo, RoutingChangeInfo routingChangeInfo);

    public final void dispatchDeviceListAdded(List list) {
        Log.i("InfoMediaManager", "dispatchDeviceListAdded()");
        if (DEBUG) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Log.d("InfoMediaManager", ((MediaDevice) it.next()).toString());
            }
        }
        Iterator it2 = ((CopyOnWriteArraySet) this.mCallbacks).iterator();
        while (it2.hasNext()) {
            ((LocalMediaManager.MediaDeviceCallback) it2.next()).onDeviceListAdded(new ArrayList(list));
        }
    }

    @VisibleForTesting
    public final MediaDevice findMediaDevice(String str) {
        Stream<MediaDevice> stream = getMediaDevices().stream();
        InfoMediaManager$$ExternalSyntheticLambda2 infoMediaManager$$ExternalSyntheticLambda2 = new InfoMediaManager$$ExternalSyntheticLambda2(0);
        infoMediaManager$$ExternalSyntheticLambda2.f$0 = str;
        VarHandle.storeStoreFence();
        return stream.filter(infoMediaManager$$ExternalSyntheticLambda2).findFirst().orElse(null);
    }

    public abstract List<MediaRoute2Info> getAllRoutes();

    /* JADX WARN: Multi-variable type inference failed */
    public final List getAvailableRoutes(RoutingSessionInfo routingSessionInfo) {
        ArrayList arrayList = new ArrayList();
        List selectedRoutes = getSelectedRoutes(routingSessionInfo);
        List selectableRoutes = getSelectableRoutes(routingSessionInfo);
        arrayList.addAll(selectedRoutes);
        arrayList.addAll(selectableRoutes);
        List<MediaRoute2Info> transferableRoutes = getTransferableRoutes();
        for (MediaRoute2Info mediaRoute2Info : transferableRoutes) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    arrayList.add(mediaRoute2Info);
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                if (TextUtils.equals(mediaRoute2Info.getId(), ((MediaRoute2Info) obj).getId())) {
                    break;
                }
            }
        }
        Log.d("InfoMediaManager", "getAvailableRoutes: selectedRoutes = ".concat(getLogInfo(selectedRoutes)));
        Log.d("InfoMediaManager", "getAvailableRoutes: selectableRoutes = ".concat(getLogInfo(selectableRoutes)));
        Log.d("InfoMediaManager", "getAvailableRoutes: transferableRoute = ".concat(getLogInfo(transferableRoutes)));
        RouteListingPreference routeListingPreference = getRouteListingPreference();
        List list = arrayList;
        if (routeListingPreference != null) {
            List listArrangeRouteListByPreference = Api34Impl.arrangeRouteListByPreference(selectedRoutes, getAvailableRoutesFromRouter(), routeListingPreference);
            Log.d("InfoMediaManager", "getAvailableRoutes: availableRoutes = ".concat(getLogInfo(listArrangeRouteListByPreference)));
            list = listArrangeRouteListByPreference;
        }
        return Api34Impl.filterDuplicatedIds(list);
    }

    public abstract List<MediaRoute2Info> getAvailableRoutesFromRouter();

    public MediaDevice getCurrentConnectedDevice() {
        MediaDevice mediaDevice;
        synchronized (this.mLock) {
            mediaDevice = this.mCurrentConnectedDevice;
        }
        return mediaDevice;
    }

    public abstract List getDeselectableRoutes(RoutingSessionInfo routingSessionInfo);

    public ComponentName getLinkedItemComponentName() {
        return Api34Impl.getLinkedItemComponentName(getRouteListingPreference());
    }

    public abstract Set<String> getMissingPermissions();

    public MissingPermissionsInfo getMissingPermissionsInfo() {
        MissingPermissionsInfo missingPermissionsInfo;
        synchronized (this.mLock) {
            missingPermissionsInfo = this.mLastNotifiedMissingPermissionsInfo;
        }
        return missingPermissionsInfo;
    }

    public abstract List<RoutingSessionInfo> getRemoteSessions();

    public abstract RouteListingPreference getRouteListingPreference();

    public abstract List<RoutingSessionInfo> getRoutingSessionsForPackage();

    public abstract List getSelectableRoutes(RoutingSessionInfo routingSessionInfo);

    public abstract List getSelectedRoutes(RoutingSessionInfo routingSessionInfo);

    public CharSequence getSessionName() {
        return getActiveRoutingSession().getName();
    }

    public int getSessionReleaseType() {
        return getActiveRoutingSession().getReleaseType();
    }

    public int getSessionVolume() {
        return getActiveRoutingSession().getVolume();
    }

    public int getSessionVolumeMax() {
        return getActiveRoutingSession().getVolumeMax();
    }

    public List<SuggestedDeviceInfo> getSuggestions() {
        return getSuggestionsWithPackage().getValue();
    }

    public abstract List getTransferableRoutes();

    public abstract List getTransferableRoutes(RoutingSessionInfo routingSessionInfo);

    public UserHandle getUserHandle() {
        return this.mUserHandle;
    }

    public final void notifyDeviceSuggestionUpdated(String str, List list) {
        synchronized (this.mLock) {
            Map map = this.mSuggestedDeviceMap;
            try {
                if (list == null) {
                    map.remove(str);
                } else {
                    map.put(str, list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (updateMediaDevicesSuggestionState()) {
            dispatchDeviceListAdded(getMediaDevices());
        }
        Log.i("InfoMediaManager", "dispatchDeviceSuggestionsUpdated()");
        Iterator it = ((CopyOnWriteArraySet) this.mCallbacks).iterator();
        while (it.hasNext()) {
            LocalMediaManager.MediaDeviceCallback mediaDeviceCallback = (LocalMediaManager.MediaDeviceCallback) it.next();
            mediaDeviceCallback.this$0.dispatchDeviceSuggestionsUpdated(getSuggestions());
        }
    }

    public final void rebuildDeviceList() {
        Map<String, RouteListingPreference.Item> routeListingPreferenceMap = getRouteListingPreferenceMap();
        synchronized (this.mLock) {
            try {
                this.mMediaDevices.clear();
                RoutingSessionInfo activeRoutingSession = getActiveRoutingSession();
                for (MediaRoute2Info mediaRoute2Info : getAvailableRoutes(activeRoutingSession)) {
                    addMediaDeviceLocked(mediaRoute2Info, activeRoutingSession, routeListingPreferenceMap.get(mediaRoute2Info.getId()));
                }
                if (!this.mMediaDevices.isEmpty()) {
                    Iterator it = this.mMediaDevices.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        MediaDevice mediaDevice = (MediaDevice) it.next();
                        if (mediaDevice.getState() == 4) {
                            Log.d("InfoMediaManager", "buildAvailableRoutes() first selected device : " + mediaDevice.getDeviceType());
                            this.mCurrentConnectedDevice = mediaDevice;
                            break;
                        }
                    }
                    if (this.mCurrentConnectedDevice == null) {
                        this.mCurrentConnectedDevice = (MediaDevice) ((ArrayList) this.mMediaDevices).get(0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        updateMediaDevicesSuggestionState();
    }

    public final void refreshDevices() {
        rebuildDeviceList();
        dispatchDeviceListAdded(getMediaDevices());
    }

    public final void refreshMissingPermissionsInfo() {
        MissingPermissionsInfo missingPermissionsInfo;
        RouteListingPreference routeListingPreference = getRouteListingPreference();
        if (routeListingPreference == null || routeListingPreference.getMissingPermissionsComponentName() == null) {
            missingPermissionsInfo = null;
        } else {
            missingPermissionsInfo = new MissingPermissionsInfo(routeListingPreference.getMissingPermissionsComponentName(), getMissingPermissions());
        }
        synchronized (this.mLock) {
            try {
                if (Objects.equals(missingPermissionsInfo, this.mLastNotifiedMissingPermissionsInfo)) {
                    return;
                }
                this.mLastNotifiedMissingPermissionsInfo = missingPermissionsInfo;
                Log.i("InfoMediaManager", "dispatchMissingPermissionsUpdated()");
                Iterator it = ((CopyOnWriteArraySet) this.mCallbacks).iterator();
                while (it.hasNext()) {
                    LocalMediaManager.m5366$$Nest$mdispatchMissingPermissionsUpdated(((LocalMediaManager.MediaDeviceCallback) it.next()).this$0, missingPermissionsInfo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void registerRouter(InfoMediaManager$$ExternalSyntheticLambda4 infoMediaManager$$ExternalSyntheticLambda4);

    public final void releaseSession() {
        releaseSession(getActiveRoutingSession());
    }

    public abstract void releaseSession(RoutingSessionInfo routingSessionInfo);

    public final boolean removeDeviceFromPlayMedia(MediaDevice mediaDevice, RoutingChangeInfo routingChangeInfo) {
        Log.i("InfoMediaManager", "removeDeviceFromPlayMedia(), device = " + replaceFullNameWithSecureChar(mediaDevice.getName()) + "/" + replaceFullNameWithSecureChar(mediaDevice.getId()));
        RoutingSessionInfo activeRoutingSession = getActiveRoutingSession();
        if (activeRoutingSession.getSelectedRoutes().contains(mediaDevice.mRouteInfo.getId())) {
            deselectRoute(mediaDevice.mRouteInfo, activeRoutingSession, routingChangeInfo);
            return true;
        }
        Log.w("InfoMediaManager", "removeDeviceFromMedia() Ignoring deselecting a non-deselectable device : " + replaceFullNameWithSecureChar(mediaDevice.getName()));
        return false;
    }

    public abstract void requestDeviceSuggestion();

    public abstract void selectRoute(MediaRoute2Info mediaRoute2Info, RoutingSessionInfo routingSessionInfo, RoutingChangeInfo routingChangeInfo);

    public abstract void setRouteVolume(MediaRoute2Info mediaRoute2Info, int i);

    public abstract void setSessionVolume(RoutingSessionInfo routingSessionInfo, int i);

    public abstract void startScanOnRouter();

    public abstract void stopScanOnRouter();

    public abstract void transferToRoute(MediaRoute2Info mediaRoute2Info, RoutingChangeInfo routingChangeInfo);

    public abstract void unregisterRouter();

    public final boolean updateMediaDevicesSuggestionState() {
        boolean z;
        HashSet hashSet = new HashSet();
        Map.Entry<String, List<SuggestedDeviceInfo>> suggestionsWithPackage = getSuggestionsWithPackage();
        Iterator<SuggestedDeviceInfo> it = suggestionsWithPackage.getValue().iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getRouteId());
        }
        boolean zEquals = this.mPackageName.equals(suggestionsWithPackage.getKey());
        synchronized (this.mLock) {
            try {
                z = false;
                for (MediaDevice mediaDevice : this.mMediaDevices) {
                    boolean zIsSuggestedDevice = mediaDevice.isSuggestedDevice();
                    if (hashSet.contains(mediaDevice.getId())) {
                        mediaDevice.mIsSuggested = true;
                        mediaDevice.mIsSuggestedByApp = zEquals;
                    } else {
                        mediaDevice.mIsSuggested = false;
                        mediaDevice.mIsSuggestedByApp = false;
                    }
                    if (zIsSuggestedDevice != mediaDevice.isSuggestedDevice()) {
                        z = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
