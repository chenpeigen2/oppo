package com.android.systemui.statusbar;

import android.util.ArrayMap;
import android.util.Pair;
import com.android.systemui.statusbar.notification.RemoteInputControllerLogger;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.RemoteInputEntryAdapter;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.policy.RemoteInputUriController;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RemoteInputController {
    public ArrayList mCallbacks;
    public NotificationStackScrollLayoutController.AnonymousClass8 mDelegate;
    public Boolean mLastAppliedRemoteInputActive;
    public RemoteInputControllerLogger mLogger;
    public ArrayList mOpen;
    public RemoteInputUriController mRemoteInputUriController;
    public ArrayMap mSpinning;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Callback {
        default void onRemoteInputActive(boolean z) {
        }

        default void onRemoteInputSent(NotificationEntry notificationEntry) {
        }
    }

    public final void apply(RemoteInputEntryAdapter remoteInputEntryAdapter, boolean z) {
        remoteInputEntryAdapter.setRemoteInputActive(this.mDelegate.this$0.mHeadsUpManager, z);
        remoteInputEntryAdapter.notifyHeightChanged();
        boolean zIsRemoteInputActive$2 = isRemoteInputActive$2();
        int size = this.mCallbacks.size();
        for (int i = 0; i < size; i++) {
            Callback callback = (Callback) this.mCallbacks.get(i);
            if (callback != null) {
                callback.onRemoteInputActive(zIsRemoteInputActive$2);
            }
        }
        this.mLastAppliedRemoteInputActive = Boolean.valueOf(zIsRemoteInputActive$2);
    }

    public final boolean isRemoteInputActive$2() {
        pruneWeakThenRemoveAndContains((RemoteInputEntryAdapter) null, (RemoteInputEntryAdapter) null, (Object) null);
        return !this.mOpen.isEmpty();
    }

    public final boolean pruneWeakThenRemoveAndContains(NotificationEntry notificationEntry, NotificationEntry notificationEntry2, Object obj) {
        boolean z = false;
        for (int size = this.mOpen.size() - 1; size >= 0; size--) {
            RemoteInputEntryAdapter remoteInputEntryAdapter = (RemoteInputEntryAdapter) ((WeakReference) ((Pair) this.mOpen.get(size)).first).get();
            Object obj2 = ((Pair) this.mOpen.get(size)).second;
            boolean z2 = obj == null || obj2 == obj;
            if (remoteInputEntryAdapter == null || (notificationEntry2 != null && remoteInputEntryAdapter.isSameEntryAs(notificationEntry2) && z2)) {
                this.mOpen.remove(size);
            } else if (remoteInputEntryAdapter.isSameEntryAs(notificationEntry)) {
                if (obj == null || obj == obj2) {
                    z = true;
                } else {
                    this.mOpen.remove(size);
                }
            }
        }
        return z;
    }

    public final void removeRemoteInput(NotificationEntry notificationEntry, Object obj, String str) {
        Objects.requireNonNull(notificationEntry);
        if (notificationEntry.mRemoteEditImeVisible && notificationEntry.mRemoteEditImeAnimatingAway) {
            this.mLogger.logRemoveRemoteInput(notificationEntry.getKey(), true, true, pruneWeakThenRemoveAndContains(notificationEntry, (NotificationEntry) null, (Object) null), isRemoteInputActive$2(), str, notificationEntry.getNotificationStyle());
            return;
        }
        boolean zPruneWeakThenRemoveAndContains = pruneWeakThenRemoveAndContains(notificationEntry, (NotificationEntry) null, (Object) null);
        boolean zIsRemoteInputActive$2 = isRemoteInputActive$2();
        this.mLogger.logRemoveRemoteInput(notificationEntry.getKey(), notificationEntry.mRemoteEditImeVisible, notificationEntry.mRemoteEditImeAnimatingAway, zPruneWeakThenRemoveAndContains, zIsRemoteInputActive$2, str, notificationEntry.getNotificationStyle());
        if (zPruneWeakThenRemoveAndContains) {
            pruneWeakThenRemoveAndContains((NotificationEntry) null, notificationEntry, obj);
            apply(new RemoteInputEntryAdapter(notificationEntry), pruneWeakThenRemoveAndContains(notificationEntry, (NotificationEntry) null, (Object) null));
            return;
        }
        Boolean bool = this.mLastAppliedRemoteInputActive;
        if (bool == null || !bool.booleanValue() || zIsRemoteInputActive$2) {
            return;
        }
        this.mLogger.logRemoteInputApplySkipped(notificationEntry.getKey(), str, notificationEntry.getNotificationStyle());
    }

    public final boolean pruneWeakThenRemoveAndContains(RemoteInputEntryAdapter remoteInputEntryAdapter, RemoteInputEntryAdapter remoteInputEntryAdapter2, Object obj) {
        boolean z = false;
        for (int size = this.mOpen.size() - 1; size >= 0; size--) {
            RemoteInputEntryAdapter remoteInputEntryAdapter3 = (RemoteInputEntryAdapter) ((WeakReference) ((Pair) this.mOpen.get(size)).first).get();
            Object obj2 = ((Pair) this.mOpen.get(size)).second;
            boolean z2 = obj == null || obj2 == obj;
            if (remoteInputEntryAdapter3 == null || (remoteInputEntryAdapter3 == remoteInputEntryAdapter2 && z2)) {
                this.mOpen.remove(size);
            } else if (remoteInputEntryAdapter3 == remoteInputEntryAdapter) {
                if (obj == null || obj == obj2) {
                    z = true;
                } else {
                    this.mOpen.remove(size);
                }
            }
        }
        return z;
    }

    public final void removeRemoteInput(RemoteInputEntryAdapter remoteInputEntryAdapter, Object obj, String str) {
        Objects.requireNonNull(remoteInputEntryAdapter);
        if (remoteInputEntryAdapter.getRemoteInputImeVisible() && remoteInputEntryAdapter.getRemoteInputAnimatingAway()) {
            this.mLogger.logRemoveRemoteInput(remoteInputEntryAdapter.getKey(), remoteInputEntryAdapter.getRemoteInputImeVisible(), remoteInputEntryAdapter.getRemoteInputAnimatingAway(), pruneWeakThenRemoveAndContains(remoteInputEntryAdapter, (RemoteInputEntryAdapter) null, (Object) null), isRemoteInputActive$2(), str, remoteInputEntryAdapter.getStyle());
            return;
        }
        boolean zPruneWeakThenRemoveAndContains = pruneWeakThenRemoveAndContains(remoteInputEntryAdapter, (RemoteInputEntryAdapter) null, (Object) null);
        boolean zIsRemoteInputActive$2 = isRemoteInputActive$2();
        if (!zPruneWeakThenRemoveAndContains) {
            Boolean bool = this.mLastAppliedRemoteInputActive;
            if (bool == null || !bool.booleanValue() || zIsRemoteInputActive$2) {
                return;
            }
            this.mLogger.logRemoteInputApplySkipped(remoteInputEntryAdapter.getKey(), str, remoteInputEntryAdapter.getStyle());
            return;
        }
        pruneWeakThenRemoveAndContains((RemoteInputEntryAdapter) null, remoteInputEntryAdapter, obj);
        apply(remoteInputEntryAdapter, pruneWeakThenRemoveAndContains(remoteInputEntryAdapter, (RemoteInputEntryAdapter) null, (Object) null));
    }
}
