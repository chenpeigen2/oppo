package com.android.systemui.media.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MediaOutputAdapterBase extends RecyclerView.Adapter {
    private final MediaSwitchingController mController;
    public boolean mIsDragging;
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaOutputAdapterBase";
    public static final boolean DEBUG = Log.isLoggable(TAG, 3);
    private final List<MediaItem> mMediaItemList = new CopyOnWriteArrayList();
    public int mCurrentActivePosition = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Api34Impl {
        public static final Api34Impl INSTANCE = new Api34Impl();

        public final View.OnClickListener getClickListenerBasedOnSelectionBehavior(MediaDevice mediaDevice, MediaSwitchingController mediaSwitchingController, View.OnClickListener onClickListener) {
            int selectionBehavior = mediaDevice.getSelectionBehavior();
            if (selectionBehavior == 0) {
                return null;
            }
            if (selectionBehavior != 2) {
                return onClickListener;
            }
            MediaOutputAdapterBase$MediaDeviceViewHolderBase$renderItem$1 mediaOutputAdapterBase$MediaDeviceViewHolderBase$renderItem$1 = new MediaOutputAdapterBase$MediaDeviceViewHolderBase$renderItem$1(4);
            mediaOutputAdapterBase$MediaDeviceViewHolderBase$renderItem$1.this$0 = mediaSwitchingController;
            mediaOutputAdapterBase$MediaDeviceViewHolderBase$renderItem$1.$device = mediaDevice;
            VarHandle.storeStoreFence();
            return mediaOutputAdapterBase$MediaDeviceViewHolderBase$renderItem$1;
        }

        public final Drawable getDeviceStatusIconBasedOnSelectionBehavior(MediaDevice mediaDevice, Context context) {
            int selectionBehavior = mediaDevice.getSelectionBehavior();
            if (selectionBehavior == 0) {
                return context.getDrawable(R.drawable.media_output_status_failed);
            }
            if (selectionBehavior == 1 || selectionBehavior != 2) {
                return null;
            }
            return context.getDrawable(R.drawable.media_output_status_help);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConnectionState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ConnectionState[] $VALUES;
        public static final ConnectionState CONNECTED;
        public static final ConnectionState CONNECTING;
        public static final ConnectionState DISCONNECTED;

        static {
            ConnectionState connectionState = new ConnectionState("CONNECTED", 0);
            CONNECTED = connectionState;
            ConnectionState connectionState2 = new ConnectionState("CONNECTING", 1);
            CONNECTING = connectionState2;
            ConnectionState connectionState3 = new ConnectionState("DISCONNECTED", 2);
            DISCONNECTED = connectionState3;
            ConnectionState[] connectionStateArr = {connectionState, connectionState2, connectionState3};
            $VALUES = connectionStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(connectionStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ConnectionState valueOf(String str) {
            return (ConnectionState) Enum.valueOf(ConnectionState.class, str);
        }

        public static ConnectionState[] values() {
            return (ConnectionState[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GroupStatus {
        public final boolean deselectable;
        public final boolean selected;

        public GroupStatus(boolean z, boolean z2) {
            this.selected = z;
            this.deselectable = z2;
        }

        public final GroupStatus copy(boolean z, boolean z2) {
            return new GroupStatus(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GroupStatus)) {
                return false;
            }
            GroupStatus groupStatus = (GroupStatus) obj;
            return this.selected == groupStatus.selected && this.deselectable == groupStatus.deselectable;
        }

        public final boolean getDeselectable() {
            return this.deselectable;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.deselectable) + (Boolean.hashCode(this.selected) * 31);
        }

        public String toString() {
            return IconProvider$$ExternalSyntheticOutline0.m("GroupStatus(selected=", ", deselectable=", ")", this.selected, this.deselectable);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class MediaDeviceViewHolderBase extends RecyclerView.ViewHolder {
        private Context mContext;

        public MediaDeviceViewHolderBase(View view, Context context) {
            super(view);
            this.mContext = context;
        }

        public abstract void disableSeekBar();

        public final Context getMContext() {
            return this.mContext;
        }

        public void itemClickFunction(MediaDevice mediaDevice) {
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onGroupActionTriggered(boolean r3, com.android.settingslib.media.MediaDevice r4) {
            /*
                r2 = this;
                r2.disableSeekBar()
                r0 = 0
                com.android.systemui.media.dialog.MediaOutputAdapterBase r2 = com.android.systemui.media.dialog.MediaOutputAdapterBase.this
                if (r3 == 0) goto L1c
                com.android.settingslib.media.DynamicRouteAttributes r1 = r4.mDynamicRouteAttributes
                if (r1 != 0) goto Le
                r1 = r0
                goto L12
            Le:
                boolean r1 = r1.getSelectable()
            L12:
                if (r1 == 0) goto L1c
                com.android.systemui.media.dialog.MediaSwitchingController r3 = r2.getMController()
                r3.addDeviceToPlayMedia(r4)
                goto L30
            L1c:
                if (r3 != 0) goto L30
                com.android.settingslib.media.DynamicRouteAttributes r3 = r4.mDynamicRouteAttributes
                if (r3 != 0) goto L23
                goto L27
            L23:
                boolean r0 = r3.getDeselectable()
            L27:
                if (r0 == 0) goto L30
                com.android.systemui.media.dialog.MediaSwitchingController r3 = r2.getMController()
                r3.removeDeviceFromPlayMedia(r4)
            L30:
                r2.notifyDataSetChanged()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.dialog.MediaOutputAdapterBase.MediaDeviceViewHolderBase.onGroupActionTriggered(boolean, com.android.settingslib.media.MediaDevice):void");
        }

        public abstract void renderDeviceItem(MediaDevice mediaDevice, ConnectionState connectionState, boolean z, GroupStatus groupStatus, OngoingSessionStatus ongoingSessionStatus, View.OnClickListener onClickListener, boolean z2, String str, Drawable drawable);

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:101:0x01e2  */
        /* JADX WARN: Removed duplicated region for block: B:105:0x01ef  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00d1  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0125  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x012d A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0139  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x013b  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0149  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0173  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x01cb  */
        /* JADX WARN: Type inference failed for: r2v16, types: [com.android.systemui.media.dialog.MediaOutputAdapterBase$MediaDeviceViewHolderBase$renderItem$1] */
        /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View$OnClickListener] */
        /* JADX WARN: Type inference failed for: r3v10, types: [com.android.systemui.media.dialog.MediaOutputAdapterBase$OngoingSessionStatus] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void renderItem(com.android.systemui.media.dialog.MediaItem.DeviceMediaItem r14, int r15) {
            /*
                Method dump skipped, instructions count: 501
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.dialog.MediaOutputAdapterBase.MediaDeviceViewHolderBase.renderItem(com.android.systemui.media.dialog.MediaItem$DeviceMediaItem, int):void");
        }

        public final void setMContext(Context context) {
            this.mContext = context;
        }

        public final void transferOutput(MediaDevice mediaDevice) {
            MediaOutputAdapterBase mediaOutputAdapterBase = MediaOutputAdapterBase.this;
            if (mediaOutputAdapterBase.getMController().isAnyDeviceTransferring()) {
                return;
            }
            if (mediaOutputAdapterBase.getMController().isSingleConnectedDevice(mediaDevice)) {
                Fragment$5$$ExternalSyntheticOutline0.m("This device is already connected! : ", mediaDevice.getName(), MediaOutputAdapterBase.TAG);
                return;
            }
            itemClickFunction(mediaDevice);
            mediaOutputAdapterBase.getMController().setTemporaryAllowListExceptionIfNeeded();
            mediaOutputAdapterBase.mCurrentActivePosition = -1;
            mediaOutputAdapterBase.getMController().connectDevice(mediaDevice);
            mediaOutputAdapterBase.notifyDataSetChanged();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OngoingSessionStatus {
        public final boolean host;

        public OngoingSessionStatus(boolean z) {
            this.host = z;
        }

        public final OngoingSessionStatus copy(boolean z) {
            return new OngoingSessionStatus(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OngoingSessionStatus) && this.host == ((OngoingSessionStatus) obj).host;
        }

        public final boolean getHost() {
            return this.host;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.host);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("OngoingSessionStatus(host=", ")", this.host);
        }
    }

    public MediaOutputAdapterBase(MediaSwitchingController mediaSwitchingController) {
        this.mController = mediaSwitchingController;
        setHasStableIds(true);
    }

    public final int getCurrentActivePosition() {
        return this.mCurrentActivePosition;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mMediaItemList.size();
    }

    public final MediaSwitchingController getMController() {
        return this.mController;
    }

    public final List<MediaItem> getMMediaItemList() {
        return this.mMediaItemList;
    }

    public void setIsDragging(boolean z) {
        this.mIsDragging = z;
    }
}
