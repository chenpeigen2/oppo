package com.android.systemui.media.dialog;

import android.content.Context;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.R;
import com.android.systemui.media.dialog.MediaItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OutputMediaItemListProxy {
    public static final Companion Companion = new Companion();
    private final Context mContext;
    private final List<MediaItem> mOutputMediaItemList = new CopyOnWriteArrayList();
    private final List<MediaItem> mSelectedMediaItems = new CopyOnWriteArrayList();
    private final List<MediaItem> mSuggestedMediaItems = new CopyOnWriteArrayList();
    private final List<MediaItem> mSpeakersAndDisplaysMediaItems = new CopyOnWriteArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OutputMediaItemListProxy(Context context) {
        this.mContext = context;
    }

    public static List getRemainingMediaItems(List list, Set set) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof MediaItem.DeviceMediaItem) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (!set.contains(((MediaItem.DeviceMediaItem) obj2).getMediaDevice().getId())) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public static void updateMediaItems(List list, List list2, Map map, Set set) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof MediaItem.DeviceMediaItem) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(((MediaItem.DeviceMediaItem) obj2).getMediaDevice().getId());
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            String str = (String) obj3;
            MediaItem mediaItem = (MediaItem) map.get(str);
            if (mediaItem != null) {
                ((CopyOnWriteArrayList) list2).add(mediaItem);
                set.add(str);
            }
        }
    }

    public final void clear() {
        this.mSelectedMediaItems.clear();
        this.mSuggestedMediaItems.clear();
        this.mSpeakersAndDisplaysMediaItems.clear();
        this.mOutputMediaItemList.clear();
    }

    public final List<MediaItem> getOutputMediaItemList() {
        if (isEmpty() && !this.mOutputMediaItemList.isEmpty()) {
            this.mOutputMediaItemList.clear();
        } else if (!isEmpty() && this.mOutputMediaItemList.isEmpty()) {
            List<MediaItem> list = this.mOutputMediaItemList;
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            copyOnWriteArrayList.addAll(this.mSelectedMediaItems);
            if (!this.mSuggestedMediaItems.isEmpty()) {
                copyOnWriteArrayList.add(new MediaItem.GroupDividerMediaItem(this.mContext.getString(R.string.media_output_group_title_suggested), 6));
                copyOnWriteArrayList.addAll(this.mSuggestedMediaItems);
            }
            if (!this.mSpeakersAndDisplaysMediaItems.isEmpty()) {
                copyOnWriteArrayList.add(new MediaItem.GroupDividerMediaItem(this.mContext.getString(R.string.media_output_group_title_speakers_and_displays), 6));
                copyOnWriteArrayList.addAll(this.mSpeakersAndDisplaysMediaItems);
            }
            list.addAll(copyOnWriteArrayList);
        }
        return this.mOutputMediaItemList;
    }

    public final boolean isEmpty() {
        return this.mSelectedMediaItems.isEmpty() && this.mSuggestedMediaItems.isEmpty() && this.mSpeakersAndDisplaysMediaItems.isEmpty();
    }

    public final void removeMutingExpectedDevices() {
        List<MediaItem> list = this.mSelectedMediaItems;
        OutputMediaItemListProxy$removeMutingExpectedDevicesFromList$1 outputMediaItemListProxy$removeMutingExpectedDevicesFromList$1 = OutputMediaItemListProxy$removeMutingExpectedDevicesFromList$1.INSTANCE;
        list.removeIf(outputMediaItemListProxy$removeMutingExpectedDevicesFromList$1);
        this.mSuggestedMediaItems.removeIf(outputMediaItemListProxy$removeMutingExpectedDevicesFromList$1);
        this.mSpeakersAndDisplaysMediaItems.removeIf(outputMediaItemListProxy$removeMutingExpectedDevicesFromList$1);
        this.mOutputMediaItemList.removeIf(outputMediaItemListProxy$removeMutingExpectedDevicesFromList$1);
    }

    public final void updateMediaDevices(List<? extends MediaDevice> list, MediaDevice mediaDevice, boolean z) {
        Set set = (Set) list.stream().filter(OutputMediaItemListProxy$updateMediaDevices$selectedOrConnectedMediaDeviceIds$1.INSTANCE).map(OutputMediaItemListProxy$updateMediaDevices$selectedOrConnectedMediaDeviceIds$2.INSTANCE).collect(Collectors.toSet());
        if (mediaDevice != null) {
            set.add(mediaDevice.getId());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        HashMap map = new HashMap();
        set.getClass();
        for (MediaDevice mediaDevice2 : list) {
            String id = mediaDevice2.getId();
            MediaItem.DeviceMediaItem deviceMediaItem = new MediaItem.DeviceMediaItem(mediaDevice2);
            if (z && mediaDevice2.isMutingExpectedDevice()) {
                arrayList.add(0, deviceMediaItem);
            } else if (!z && set.contains(mediaDevice2.getId())) {
                arrayList.add(deviceMediaItem);
            } else if (!mediaDevice2.isSuggestedDevice() || arrayList2.size() >= 2) {
                arrayList3.add(deviceMediaItem);
            } else {
                arrayList2.add(deviceMediaItem);
            }
            id.getClass();
            map.put(id, deviceMediaItem);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList3 = new CopyOnWriteArrayList();
        if (isEmpty()) {
            copyOnWriteArrayList.addAll(arrayList);
            copyOnWriteArrayList2.addAll(arrayList2);
            copyOnWriteArrayList3.addAll(arrayList3);
        } else {
            HashSet hashSet = new HashSet();
            updateMediaItems(this.mSelectedMediaItems, copyOnWriteArrayList, map, hashSet);
            updateMediaItems(this.mSuggestedMediaItems, copyOnWriteArrayList2, map, hashSet);
            updateMediaItems(this.mSpeakersAndDisplaysMediaItems, copyOnWriteArrayList3, map, hashSet);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.addAll(getRemainingMediaItems(arrayList, hashSet));
            arrayList4.addAll(getRemainingMediaItems(arrayList2, hashSet));
            arrayList4.addAll(getRemainingMediaItems(arrayList3, hashSet));
            copyOnWriteArrayList3.addAll(arrayList4);
        }
        this.mSelectedMediaItems.clear();
        this.mSelectedMediaItems.addAll(copyOnWriteArrayList);
        this.mSuggestedMediaItems.clear();
        this.mSuggestedMediaItems.addAll(copyOnWriteArrayList2);
        this.mSpeakersAndDisplaysMediaItems.clear();
        this.mSpeakersAndDisplaysMediaItems.addAll(copyOnWriteArrayList3);
        this.mOutputMediaItemList.clear();
    }
}
