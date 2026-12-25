package com.android.systemui.statusbar.policy;

import android.content.res.ColorStateList;
import android.view.ViewRootImpl;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.android.systemui.notification.NotificationEx;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.policy.RemoteInputView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class RemoteInputViewExt implements NotificationEx {
    public void checkRegister(RemoteInputView remoteInputView) {
    }

    public void forceUnRegister(ViewRootImpl viewRootImpl) {
    }

    public abstract int getEditBgColor(int i);

    public ColorStateList getRemoteTextColor(ColorStateList colorStateList) {
        return colorStateList;
    }

    public abstract int getRemoteTextHintColor(int i);

    public void onVisibilityChanged(int i, ExpandableNotificationRow expandableNotificationRow, LinearLayout linearLayout, RemoteInputView.RemoteEditText remoteEditText) {
    }

    public void setImageTintList(ImageButton imageButton, ColorStateList colorStateList) {
        imageButton.setImageTintList(colorStateList);
    }

    public void setRemoteEditImeVisible(NotificationEntry notificationEntry, boolean z) {
    }

    public void setSendImageDrawable(ImageButton imageButton) {
    }
}
