package com.android.settingslib.media;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.media.MediaRoute2Info;
import android.media.NearbyDevice;
import android.media.RouteListingPreference;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class MediaDevice implements Comparable {
    public int mConnectedRecord;
    public final Context mContext;
    public final DynamicRouteAttributes mDynamicRouteAttributes;
    public boolean mIsSuggested;
    public boolean mIsSuggestedByApp;
    public int mRangeZone = 0;
    public final RouteListingPreference.Item mRlpItem;
    public final MediaRoute2Info mRouteInfo;
    public int mState;
    int mType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Api34Impl {
        public static String composeSubtext(RouteListingPreference.Item item, Context context) {
            int subText = item.getSubText();
            if (subText == 10000) {
                return (String) item.getCustomSubtextMessage();
            }
            switch (subText) {
                case 1:
                    return context.getString(R.string.media_output_status_unknown_error);
                case 2:
                    return context.getString(R.string.media_output_status_require_premium);
                case 3:
                    return context.getString(R.string.media_output_status_not_support_downloads);
                case 4:
                    return context.getString(R.string.media_output_status_try_after_ad);
                case 5:
                    return context.getString(R.string.media_output_status_device_in_low_power_mode);
                case 6:
                    return context.getString(R.string.media_output_status_unauthorized);
                case 7:
                    return context.getString(R.string.media_output_status_track_unsupported);
                default:
                    return "";
            }
        }

        public static boolean hasOngoingSession(RouteListingPreference.Item item) {
            return (item == null || (item.getFlags() & 1) == 0) ? false : true;
        }

        public static boolean isHostForOngoingSession(RouteListingPreference.Item item) {
            int flags = item != null ? item.getFlags() : 0;
            return ((flags & 1) == 0 || (flags & 2) == 0) ? false : true;
        }

        public static boolean isSuggestedDevice(RouteListingPreference.Item item) {
            return (item == null || (item.getFlags() & 4) == 0) ? false : true;
        }
    }

    public MediaDevice(Context context, MediaRoute2Info mediaRoute2Info, DynamicRouteAttributes dynamicRouteAttributes, RouteListingPreference.Item item) {
        this.mContext = context;
        this.mRouteInfo = mediaRoute2Info;
        this.mRlpItem = item;
        this.mDynamicRouteAttributes = dynamicRouteAttributes;
        setType(mediaRoute2Info);
        this.mState = 2;
    }

    @NonNull
    private String getDynamicAttributesString() {
        ArrayList arrayList = new ArrayList();
        if (isSelected()) {
            arrayList.add("selected");
        }
        DynamicRouteAttributes dynamicRouteAttributes = this.mDynamicRouteAttributes;
        if (dynamicRouteAttributes == null ? false : dynamicRouteAttributes.getTransferable()) {
            arrayList.add("transferable");
        }
        DynamicRouteAttributes dynamicRouteAttributes2 = this.mDynamicRouteAttributes;
        if (dynamicRouteAttributes2 == null ? false : dynamicRouteAttributes2.getSelectable()) {
            arrayList.add("selectable");
        }
        DynamicRouteAttributes dynamicRouteAttributes3 = this.mDynamicRouteAttributes;
        if (dynamicRouteAttributes3 != null ? dynamicRouteAttributes3.getDeselectable() : false) {
            arrayList.add("deselectable");
        }
        if (this.mRlpItem != null) {
            arrayList.add("hasRLP");
        }
        if (Api34Impl.hasOngoingSession(this.mRlpItem)) {
            arrayList.add("ongoingSession");
        }
        if (Api34Impl.isHostForOngoingSession(this.mRlpItem)) {
            arrayList.add("ongoingSessionHost");
        }
        if (isMutingExpectedDevice()) {
            arrayList.add("mutingExpectedDevice");
        }
        return "[" + TextUtils.join(", ", arrayList) + "]";
    }

    private String getRouteFeaturesString() {
        return String.join("|", getFeatures());
    }

    @NonNull
    private String getSuggestedSourceString() {
        ArrayList arrayList = new ArrayList();
        if (this.mIsSuggested) {
            arrayList.add("IDS");
        }
        if (Api34Impl.isSuggestedDevice(this.mRlpItem)) {
            arrayList.add("RLP");
        }
        return "[" + TextUtils.join(", ", arrayList) + "]";
    }

    @NonNull
    private String getVolumeString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(getCurrentVolume());
        sb.append("/");
        sb.append(getMaxVolume());
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, isVolumeFixed() ? "/fixed" : "", "]");
    }

    private void setType(MediaRoute2Info mediaRoute2Info) {
        if (mediaRoute2Info == null) {
            this.mType = 5;
            return;
        }
        int type = mediaRoute2Info.getType();
        if (type == 2) {
            this.mType = 1;
            return;
        }
        if (type == 3 || type == 4 || type == 5 || type == 6 || type == 19) {
            this.mType = 3;
            return;
        }
        if (type != 26) {
            if (type != 29) {
                if (type == 1003) {
                    this.mType = 8;
                    return;
                }
                if (type == 2000) {
                    this.mType = 7;
                    return;
                }
                if (type != 22) {
                    if (type != 23) {
                        switch (type) {
                            case 8:
                                break;
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                                break;
                            default:
                                this.mType = 6;
                                break;
                        }
                        return;
                    }
                }
            }
            this.mType = 2;
            return;
        }
        this.mType = 5;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        MediaDevice mediaDevice = (MediaDevice) obj;
        if (mediaDevice == null) {
            return -1;
        }
        if (isConnected() ^ mediaDevice.isConnected()) {
            return isConnected() ? -1 : 1;
        }
        if (getState() == 4) {
            return -1;
        }
        if (mediaDevice.getState() == 4) {
            return 1;
        }
        if (isSuggestedDevice()) {
            return -1;
        }
        if (mediaDevice.isSuggestedDevice()) {
            return 1;
        }
        int i = this.mType;
        int i2 = mediaDevice.mType;
        if (i != i2) {
            return i < i2 ? -1 : 1;
        }
        if (isMutingExpectedDevice()) {
            return -1;
        }
        if (mediaDevice.isMutingExpectedDevice()) {
            return 1;
        }
        if (isFastPairDevice()) {
            return -1;
        }
        if (mediaDevice.isFastPairDevice()) {
            return 1;
        }
        if (isCarKitDevice()) {
            return -1;
        }
        if (mediaDevice.isCarKitDevice()) {
            return 1;
        }
        if (NearbyDevice.compareRangeZones(getRangeZone(), mediaDevice.getRangeZone()) != 0) {
            return NearbyDevice.compareRangeZones(getRangeZone(), mediaDevice.getRangeZone());
        }
        String lastSelectedDevice = ConnectionRecordManager.getInstance().getLastSelectedDevice();
        if (TextUtils.equals(lastSelectedDevice, getId())) {
            return -1;
        }
        if (TextUtils.equals(lastSelectedDevice, mediaDevice.getId())) {
            return 1;
        }
        int i3 = this.mConnectedRecord;
        int i4 = mediaDevice.mConnectedRecord;
        return (i3 == i4 || (i4 <= 0 && i3 <= 0)) ? getName().compareToIgnoreCase(mediaDevice.getName()) : i4 - i3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof MediaDevice) {
            return ((MediaDevice) obj).getId().equals(getId());
        }
        return false;
    }

    public String getClientPackageName() {
        MediaRoute2Info mediaRoute2Info = this.mRouteInfo;
        if (mediaRoute2Info != null) {
            return mediaRoute2Info.getClientPackageName();
        }
        Log.w("MediaDevice", "Unable to get client package name. RouteInfo is empty");
        return null;
    }

    public int getCurrentVolume() {
        MediaRoute2Info mediaRoute2Info = this.mRouteInfo;
        if (mediaRoute2Info != null) {
            return mediaRoute2Info.getVolume();
        }
        Log.w("MediaDevice", "Unable to get current volume. RouteInfo is empty");
        return 0;
    }

    public int getDeviceType() {
        return this.mType;
    }

    public List<String> getFeatures() {
        MediaRoute2Info mediaRoute2Info = this.mRouteInfo;
        if (mediaRoute2Info != null) {
            return mediaRoute2Info.getFeatures();
        }
        Log.w("MediaDevice", "Unable to get features. RouteInfo is empty");
        return new ArrayList();
    }

    public abstract Drawable getIcon();

    public abstract Drawable getIconWithoutBackground();

    public abstract String getId();

    public int getMaxVolume() {
        MediaRoute2Info mediaRoute2Info = this.mRouteInfo;
        if (mediaRoute2Info != null) {
            return mediaRoute2Info.getVolumeMax();
        }
        Log.w("MediaDevice", "Unable to get max volume. RouteInfo is empty");
        return 0;
    }

    public abstract String getName();

    public int getRangeZone() {
        return this.mRangeZone;
    }

    @Nullable
    public MediaRoute2Info getRouteInfo() {
        return this.mRouteInfo;
    }

    public int getRouteType() {
        MediaRoute2Info mediaRoute2Info = this.mRouteInfo;
        if (mediaRoute2Info == null) {
            return 0;
        }
        return mediaRoute2Info.getType();
    }

    public int getSelectionBehavior() {
        RouteListingPreference.Item item = this.mRlpItem;
        if (item != null) {
            return item.getSelectionBehavior();
        }
        return 1;
    }

    public int getState() {
        return this.mState;
    }

    public int getSubtext() {
        RouteListingPreference.Item item = this.mRlpItem;
        if (item != null) {
            return item.getSubText();
        }
        return 0;
    }

    public String getSubtextString() {
        RouteListingPreference.Item item = this.mRlpItem;
        if (item != null) {
            return Api34Impl.composeSubtext(item, this.mContext);
        }
        return null;
    }

    public int getSuggestionProvider() {
        if (!isSuggestedDevice()) {
            return 0;
        }
        if (Api34Impl.isSuggestedDevice(this.mRlpItem)) {
            return 1;
        }
        return this.mIsSuggestedByApp ? 2 : 3;
    }

    public abstract String getSummary();

    public final void initDeviceRecord() {
        int i;
        ConnectionRecordManager connectionRecordManager = ConnectionRecordManager.getInstance();
        Context context = this.mContext;
        synchronized (connectionRecordManager) {
            connectionRecordManager.mLastSelectedDevice = context.getSharedPreferences("seamless_transfer_record", 0).getString("last_selected_device", null);
        }
        ConnectionRecordManager connectionRecordManager2 = ConnectionRecordManager.getInstance();
        Context context2 = this.mContext;
        String id = getId();
        synchronized (connectionRecordManager2) {
            i = context2.getSharedPreferences("seamless_transfer_record", 0).getInt(id, 0);
        }
        this.mConnectedRecord = i;
    }

    public boolean isCarKitDevice() {
        return false;
    }

    public abstract boolean isConnected();

    public boolean isFastPairDevice() {
        return false;
    }

    public boolean isMutingExpectedDevice() {
        return false;
    }

    public boolean isSelected() {
        DynamicRouteAttributes dynamicRouteAttributes = this.mDynamicRouteAttributes;
        if (dynamicRouteAttributes == null) {
            return false;
        }
        return dynamicRouteAttributes.getSelected();
    }

    public final boolean isSuggestedDevice() {
        return this.mIsSuggested || Api34Impl.isSuggestedDevice(this.mRlpItem);
    }

    public boolean isVolumeFixed() {
        MediaRoute2Info mediaRoute2Info = this.mRouteInfo;
        if (mediaRoute2Info != null) {
            return mediaRoute2Info.getVolumeHandling() == 0;
        }
        Log.w("MediaDevice", "RouteInfo is empty, regarded as volume fixed.");
        return true;
    }

    public void setRangeZone(int i) {
        this.mRangeZone = i;
    }

    public void setState(int i) {
        this.mState = i;
    }

    public final String toString() {
        String simple;
        String str;
        StringBuilder sb = new StringBuilder("MediaDevice (");
        sb.append(getClass().getSimpleName());
        sb.append("): { name=");
        sb.append(getName());
        sb.append(", type=");
        int i = this.mType;
        switch (i) {
            case 0:
                simple = "UNKNOWN";
                break;
            case 1:
                simple = "PHONE_DEVICE";
                break;
            case 2:
                simple = "USB_C_AUDIO_DEVICE";
                break;
            case 3:
                simple = "3POINT5_MM_AUDIO_DEVICE";
                break;
            case 4:
                simple = "FAST_PAIR_BLUETOOTH_DEVICE";
                break;
            case 5:
                simple = "BLUETOOTH_DEVICE";
                break;
            case 6:
                simple = "CAST_DEVICE";
                break;
            case 7:
                simple = "CAST_GROUP_DEVICE";
                break;
            case 8:
                simple = "REMOTE_AUDIO_VIDEO_RECEIVER";
                break;
            default:
                simple = TextUtils.formatSimple("UNSUPPORTED(%d)", new Object[]{Integer.valueOf(i)});
                break;
        }
        sb.append(simple);
        sb.append(", id=");
        sb.append(getId());
        sb.append(", volume=");
        sb.append(getVolumeString());
        sb.append(", attributes=");
        sb.append(getDynamicAttributesString());
        if (isSuggestedDevice()) {
            str = ",  suggestedBy=" + getSuggestedSourceString();
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(", rangeZone=");
        sb.append(NearbyDevice.rangeZoneToString(getRangeZone()));
        sb.append(", routeFeatures=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, getRouteFeaturesString(), " }");
    }
}
