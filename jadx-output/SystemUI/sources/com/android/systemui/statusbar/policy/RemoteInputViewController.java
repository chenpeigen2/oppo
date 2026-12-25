package com.android.systemui.statusbar.policy;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface RemoteInputViewController {
    void addOnSendRemoteInputListener(OnSendRemoteInputListener onSendRemoteInputListener);

    NotificationRemoteInputManager.BouncerChecker getBouncerChecker();

    PendingIntent getPendingIntent();

    RemoteInput getRemoteInput();

    RemoteInput[] getRemoteInputs();

    void removeOnSendRemoteInputListener(OnSendRemoteInputListener onSendRemoteInputListener);

    void setBouncerChecker(NotificationRemoteInputManager.BouncerChecker bouncerChecker);

    void setEditedSuggestionInfo(NotificationEntry.EditedSuggestionInfo editedSuggestionInfo);

    void setPendingIntent(PendingIntent pendingIntent);

    void setRemoteInput(RemoteInput remoteInput);

    void setRemoteInputs(RemoteInput[] remoteInputArr);

    default void stealFocusFrom(RemoteInputViewController remoteInputViewController) {
        RemoteInputViewControllerImpl remoteInputViewControllerImpl = (RemoteInputViewControllerImpl) remoteInputViewController;
        remoteInputViewControllerImpl.close();
        setRemoteInput(remoteInputViewControllerImpl.getRemoteInput());
        setRemoteInputs(remoteInputViewControllerImpl.getRemoteInputs());
        setPendingIntent(remoteInputViewControllerImpl.getPendingIntent());
        ((RemoteInputViewControllerImpl) this).focus();
    }

    boolean updatePendingIntentFromActions(Notification.Action[] actionArr);
}
