package com.android.systemui.statusbar.notification.collection;

import android.net.Uri;
import android.view.ContentInfo;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.policy.RemoteInputView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RemoteInputEntryAdapter {
    private final NotificationEntry entry;

    public RemoteInputEntryAdapter(NotificationEntry notificationEntry) {
        this.entry = notificationEntry;
    }

    public final void closeRemoteInput() {
        ExpandableNotificationRow expandableNotificationRow = this.entry.row;
        if (expandableNotificationRow != null) {
            for (NotificationContentView notificationContentView : expandableNotificationRow.mLayouts) {
                RemoteInputView remoteInputView = notificationContentView.mHeadsUpRemoteInput;
                if (remoteInputView != null) {
                    RemoteInputView.RemoteEditText remoteEditText = remoteInputView.mEditText;
                    int i = RemoteInputView.RemoteEditText.$r8$clinit;
                    remoteEditText.defocusIfNeeded(false);
                }
                RemoteInputView remoteInputView2 = notificationContentView.mExpandedRemoteInput;
                if (remoteInputView2 != null) {
                    RemoteInputView.RemoteEditText remoteEditText2 = remoteInputView2.mEditText;
                    int i2 = RemoteInputView.RemoteEditText.$r8$clinit;
                    remoteEditText2.defocusIfNeeded(false);
                }
            }
        }
    }

    public final String getKey() {
        return this.entry.getKey();
    }

    public final boolean getRemoteInputAnimatingAway() {
        return this.entry.mRemoteEditImeAnimatingAway;
    }

    public final ContentInfo getRemoteInputAttachment() {
        return this.entry.remoteInputAttachment;
    }

    public final boolean getRemoteInputImeVisible() {
        return this.entry.mRemoteEditImeVisible;
    }

    public final String getRemoteInputMimeType() {
        return this.entry.remoteInputMimeType;
    }

    public final CharSequence getRemoteInputText() {
        return this.entry.remoteInputText;
    }

    public final CharSequence getRemoteInputTextWhenReset() {
        return this.entry.remoteInputTextWhenReset;
    }

    public final Uri getRemoteInputUri() {
        return this.entry.remoteInputUri;
    }

    public final ExpandableNotificationRow getRow() {
        return this.entry.getRow();
    }

    public final boolean getRowExists() {
        return this.entry.rowExists();
    }

    public final String getStyle() {
        return this.entry.getNotificationStyle();
    }

    public final boolean isSameEntryAs(NotificationEntry notificationEntry) {
        return this.entry == notificationEntry;
    }

    public final void notifyHeightChanged() {
        ExpandableNotificationRow expandableNotificationRow = this.entry.row;
        if (expandableNotificationRow != null) {
            expandableNotificationRow.notifyHeightChanged("NotifEntry.notifyHeightChanged", true);
        }
    }

    public final void setRemoteInputActive(HeadsUpManager headsUpManager, boolean z) {
        headsUpManager.setRemoteInputActive(this.entry, z);
    }

    public final void setRemoteInputAnimatingAway(boolean z) {
        this.entry.mRemoteEditImeAnimatingAway = z;
    }

    public final void setRemoteInputAttachment(ContentInfo contentInfo) {
        this.entry.remoteInputAttachment = contentInfo;
    }

    public final void setRemoteInputImeVisible(boolean z) {
        this.entry.mRemoteEditImeVisible = z;
    }

    public final void setRemoteInputMimeType(String str) {
        this.entry.remoteInputMimeType = str;
    }

    public final void setRemoteInputText(CharSequence charSequence) {
        this.entry.remoteInputText = charSequence;
    }

    public final void setRemoteInputTextWhenReset(CharSequence charSequence) {
        this.entry.remoteInputTextWhenReset = charSequence;
    }

    public final void setRemoteInputUri(Uri uri) {
        this.entry.remoteInputUri = uri;
    }
}
