package com.android.systemui.statusbar.notification.icon;

import android.app.Notification;
import android.app.Person;
import android.content.Context;
import android.content.pm.LauncherApps;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.Trace;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.widget.ImageView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.R;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.InflationException;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class IconManager implements ConversationIconManager {
    private final CoroutineScope applicationCoroutineScope;
    private final CoroutineContext bgCoroutineContext;
    private final IconManager$entryListener$1 entryListener;
    private final IconBuilder iconBuilder;
    private final LauncherApps launcherApps;
    private final CoroutineContext mainCoroutineContext;
    private final CommonNotifCollection notifCollection;
    private final PipelineEntry.OnSensitivityChangedListener sensitivityListener;
    private final Context shadeContext;
    private final Set<OnIconUpdateRequiredListener> onIconUpdateRequiredListeners = new LinkedHashSet();
    private Set<String> unimportantConversationKeys = SetsKt__SetsKt.emptySet();
    private ConcurrentHashMap<String, Job> launcherPeopleAvatarIconJobs = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnIconUpdateRequiredListener {
        void onIconUpdateRequired(NotificationEntry notificationEntry);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StatusBarIcon.Type.values().length];
            try {
                iArr[StatusBarIcon.Type.PeopleAvatar.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static Unit $r8$lambda$Qz_QmLwev7KKmYGB7_2g91tD_Go(IconManager iconManager, NotificationEntry notificationEntry) {
        iconManager.launcherPeopleAvatarIconJobs.remove(notificationEntry.getKey());
        return Unit.INSTANCE;
    }

    public IconManager(CommonNotifCollection commonNotifCollection, LauncherApps launcherApps, IconBuilder iconBuilder, CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, Context context) {
        this.notifCollection = commonNotifCollection;
        this.launcherApps = launcherApps;
        this.iconBuilder = iconBuilder;
        this.applicationCoroutineScope = coroutineScope;
        this.bgCoroutineContext = coroutineContext;
        this.mainCoroutineContext = coroutineContext2;
        this.shadeContext = context;
        IconManager$entryListener$1 iconManager$entryListener$1 = new IconManager$entryListener$1();
        iconManager$entryListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.entryListener = iconManager$entryListener$1;
        IconManager$sensitivityListener$1 iconManager$sensitivityListener$1 = new IconManager$sensitivityListener$1();
        iconManager$sensitivityListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sensitivityListener = iconManager$sensitivityListener$1;
    }

    public static final Object access$getLauncherShortcutIconForPeopleAvatar(NotificationEntry notificationEntry, IconManager iconManager, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(iconManager.bgCoroutineContext, new IconManager$getLauncherShortcutIconForPeopleAvatar$2(notificationEntry, iconManager, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public static Pair getIconDescriptors(Context context, BundleEntry bundleEntry) throws InflationException {
        StatusBarIcon smallIconDescriptor = bundleEntry.getIcons().getSmallIconDescriptor();
        if (smallIconDescriptor == null) {
            Pair pair = TuplesKt.to(Icon.createWithResource(context, bundleEntry.getBundleRepository().getBundleIcon()), StatusBarIcon.Type.ResourceIcon);
            Icon icon = (Icon) pair.component1();
            StatusBarIcon.Type type = (StatusBarIcon.Type) pair.component2();
            if (icon == null) {
                throw new InflationException(ListPopupWindow$$ExternalSyntheticOutline0.m(bundleEntry.getBundleRepository().getBundleType(), "No icon for bundle "));
            }
            StatusBarIcon statusBarIcon = new StatusBarIcon(context.getUser(), context.getPackageName(), icon, 0, 0, context.getString(bundleEntry.getBundleRepository().getTitleText()), type);
            bundleEntry.getIcons().setSmallIconDescriptor(statusBarIcon);
            smallIconDescriptor = statusBarIcon;
        }
        return new Pair(smallIconDescriptor, smallIconDescriptor);
    }

    public final void addIconsUpdateListener(OnIconUpdateRequiredListener onIconUpdateRequiredListener) {
        this.onIconUpdateRequiredListeners.add(onIconUpdateRequiredListener);
    }

    public final void attach() {
        this.notifCollection.addCollectionListener(this.entryListener);
    }

    public final void createIcons(NotificationEntry notificationEntry) {
        String str = Trace.isTagEnabled(4096L) ? "IconManager.createIcons" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            StatusBarIconView statusBarIconViewCreateIconView = this.iconBuilder.createIconView(notificationEntry);
            statusBarIconViewCreateIconView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            Pair iconDescriptors = getIconDescriptors(notificationEntry);
            StatusBarIcon statusBarIcon = (StatusBarIcon) iconDescriptors.component1();
            try {
                setIcon(notificationEntry, statusBarIcon, statusBarIconViewCreateIconView);
                Bundle bundle = notificationEntry.getSbn().getNotification().extras;
                if (bundle != null && bundle.getBoolean("android.hideStatusBarNotification")) {
                    Log.i("IconManager", "EXTRA_HIDE_STATUS_BAR_NOTIFICATION set, hiding the icon.");
                    statusBarIconViewCreateIconView.setVisibility(8);
                }
                notificationEntry.setIcons(new IconPack(true, statusBarIconViewCreateIconView, null, null, notificationEntry.getIcons()));
                if (z) {
                    Trace.traceEnd(4096L);
                }
            } catch (InflationException e) {
                notificationEntry.setIcons(new IconPack(false, null, null, null, notificationEntry.getIcons()));
                throw e;
            }
        } finally {
        }
    }

    public final StatusBarIconView createSbIconView(Context context, NotificationEntry notificationEntry) {
        String str = Trace.isTagEnabled(4096L) ? "IconManager.createSbIconView" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            StatusBarIconView statusBarIconViewCreateIconView = this.iconBuilder.createIconView(notificationEntry, context);
            statusBarIconViewCreateIconView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            setIcon(notificationEntry, (StatusBarIcon) getIconDescriptors(notificationEntry).component1(), statusBarIconViewCreateIconView);
            return statusBarIconViewCreateIconView;
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final StatusBarIcon getIconDescriptor(NotificationEntry notificationEntry, boolean z) throws InflationException {
        Pair pair;
        boolean z2 = !z && isImportantConversation(notificationEntry);
        StatusBarIcon peopleAvatarDescriptor = notificationEntry.getIcons().getPeopleAvatarDescriptor();
        StatusBarIcon smallIconDescriptor = notificationEntry.getIcons().getSmallIconDescriptor();
        Icon smallIcon = null;
        if (!z2 || peopleAvatarDescriptor == null) {
            peopleAvatarDescriptor = smallIconDescriptor == null ? null : smallIconDescriptor;
        }
        if (peopleAvatarDescriptor != null) {
            return peopleAvatarDescriptor;
        }
        Notification notification = notificationEntry.getSbn().getNotification();
        if (z2) {
            Job job = this.launcherPeopleAvatarIconJobs.get(notificationEntry.getKey());
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            ConcurrentHashMap<String, Job> concurrentHashMap = this.launcherPeopleAvatarIconJobs;
            String key2 = notificationEntry.getKey();
            Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(this.applicationCoroutineScope, null, null, null, new IconManager$createPeopleAvatar$1(notificationEntry, this, null), 7);
            IconManager$$ExternalSyntheticLambda0 iconManager$$ExternalSyntheticLambda0 = new IconManager$$ExternalSyntheticLambda0();
            iconManager$$ExternalSyntheticLambda0.f$0 = this;
            iconManager$$ExternalSyntheticLambda0.f$1 = notificationEntry;
            VarHandle.storeStoreFence();
            jobLaunchTraced$default.invokeOnCompletion(iconManager$$ExternalSyntheticLambda0);
            concurrentHashMap.put(key2, jobLaunchTraced$default);
            Bundle bundle = notificationEntry.getSbn().getNotification().extras;
            List<Notification.MessagingStyle.Message> messagesFromBundleArray = Notification.MessagingStyle.Message.getMessagesFromBundleArray(bundle.getParcelableArray("android.messages"));
            Person person = (Person) bundle.getParcelable("android.messagingUser");
            int size = messagesFromBundleArray.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    Notification.MessagingStyle.Message message = messagesFromBundleArray.get(size);
                    Person senderPerson = message.getSenderPerson();
                    if (senderPerson != null && senderPerson != person) {
                        Person senderPerson2 = message.getSenderPerson();
                        senderPerson2.getClass();
                        smallIcon = senderPerson2.getIcon();
                        break;
                    }
                    if (i < 0) {
                        break;
                    }
                    size = i;
                }
            }
            if (smallIcon == null) {
                smallIcon = notificationEntry.getSbn().getNotification().getLargeIcon();
            }
            if (smallIcon == null) {
                smallIcon = notificationEntry.getSbn().getNotification().getSmallIcon();
            }
            if (smallIcon == null) {
                throw new InflationException(FileProvider$$ExternalSyntheticOutline0.m("No icon in notification from ", notificationEntry.getSbn().getPackageName()));
            }
            pair = TuplesKt.to(smallIcon, StatusBarIcon.Type.PeopleAvatar);
        } else {
            pair = TuplesKt.to(notification.getSmallIcon(), StatusBarIcon.Type.NotifSmallIcon);
        }
        Icon icon = (Icon) pair.component1();
        StatusBarIcon.Type type = (StatusBarIcon.Type) pair.component2();
        if (icon == null) {
            throw new InflationException(FileProvider$$ExternalSyntheticOutline0.m("No icon in notification from ", notificationEntry.getSbn().getPackageName()));
        }
        StatusBarIcon statusBarIcon = toStatusBarIcon(icon, notificationEntry, type);
        StatusBarIcon.Type type2 = statusBarIcon.type;
        if ((type2 != null ? WhenMappings.$EnumSwitchMapping$0[type2.ordinal()] : -1) == 1) {
            notificationEntry.getIcons().setPeopleAvatarDescriptor(statusBarIcon);
            return statusBarIcon;
        }
        notificationEntry.getIcons().setSmallIconDescriptor(statusBarIcon);
        return statusBarIcon;
    }

    public final boolean isImportantConversation(NotificationEntry notificationEntry) {
        return notificationEntry.getRanking().getChannel() != null && notificationEntry.getRanking().getChannel().isImportantConversation() && notificationEntry.getSbn().getNotification().isStyle(Notification.MessagingStyle.class) && !this.unimportantConversationKeys.contains(notificationEntry.getKey());
    }

    public final void recalculateForImportantConversationChange() {
        for (NotificationEntry notificationEntry : this.notifCollection.getAllNotifs()) {
            notificationEntry.getClass();
            boolean zIsImportantConversation = isImportantConversation(notificationEntry);
            if (notificationEntry.getIcons().getAreIconsAvailable() && zIsImportantConversation != notificationEntry.getIcons().mIsImportantConversation) {
                try {
                    updateIcons(notificationEntry, false);
                } catch (InflationException e) {
                    Log.e("IconManager", "Unable to update icon", e);
                }
            }
            notificationEntry.getIcons().setImportantConversation(zIsImportantConversation);
        }
    }

    public final void removeIconsUpdateListener(OnIconUpdateRequiredListener onIconUpdateRequiredListener) {
        this.onIconUpdateRequiredListeners.remove(onIconUpdateRequiredListener);
    }

    public final void setIcon(NotificationEntry notificationEntry, StatusBarIcon statusBarIcon, StatusBarIconView statusBarIconView) throws InflationException {
        statusBarIconView.setShowsConversation((!isImportantConversation(notificationEntry) || statusBarIcon.icon.equals(notificationEntry.getSbn().getNotification().getSmallIcon()) || ((statusBarIconView == notificationEntry.getIcons().getShelfIcon() || statusBarIconView == notificationEntry.getIcons().getAodIcon()) && ((Boolean) notificationEntry.mSensitive.getValue()).booleanValue())) ? false : true);
        statusBarIconView.setTag(R.id.icon_is_pre_L, Boolean.valueOf(notificationEntry.targetSdk < 21));
        if (statusBarIconView.set(statusBarIcon)) {
            return;
        }
        throw new InflationException("Couldn't create icon " + statusBarIcon);
    }

    @Override // com.android.systemui.statusbar.notification.icon.ConversationIconManager
    public void setUnimportantConversations(Collection<String> collection) {
        Set<String> set = CollectionsKt___CollectionsKt.toSet(collection);
        boolean zAreEqual = Intrinsics.areEqual(this.unimportantConversationKeys, set);
        this.unimportantConversationKeys = set;
        if (zAreEqual) {
            return;
        }
        recalculateForImportantConversationChange();
    }

    public final StatusBarIcon toStatusBarIcon(Icon icon, NotificationEntry notificationEntry, StatusBarIcon.Type type) {
        Notification notification = notificationEntry.getSbn().getNotification();
        return new StatusBarIcon(notificationEntry.getSbn().getUser(), notificationEntry.getSbn().getPackageName(), icon, notification.iconLevel, notification.number, this.iconBuilder.getIconContentDescription(notification), type);
    }

    public final Unit updateIcons(NotificationEntry notificationEntry, boolean z) {
        String str = Trace.isTagEnabled(4096L) ? "IconManager.updateIcons" : null;
        boolean z2 = str != null;
        if (z2) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            if (notificationEntry.getIcons().getAreIconsAvailable()) {
                if (!z) {
                    notificationEntry.getIcons().setSmallIconDescriptor(null);
                    notificationEntry.getIcons().setPeopleAvatarDescriptor(null);
                }
                Iterator<T> it = this.onIconUpdateRequiredListeners.iterator();
                while (it.hasNext()) {
                    ConnectedDisplaysStatusBarNotificationIconViewStore.access$updateIconView(((ConnectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1) ((OnIconUpdateRequiredListener) it.next())).this$0, notificationEntry.getKey());
                }
                Pair iconDescriptors = getIconDescriptors(notificationEntry);
                StatusBarIcon statusBarIcon = (StatusBarIcon) iconDescriptors.component1();
                StatusBarIcon statusBarIcon2 = (StatusBarIcon) iconDescriptors.component2();
                Notification notification = notificationEntry.getSbn().getNotification();
                CharSequence iconContentDescription = notification != null ? this.iconBuilder.getIconContentDescription(notification) : null;
                StatusBarIconView statusBarIcon3 = notificationEntry.getIcons().getStatusBarIcon();
                if (statusBarIcon3 != null) {
                    statusBarIcon3.setNotification(notificationEntry.getSbn(), iconContentDescription);
                    setIcon(notificationEntry, statusBarIcon, statusBarIcon3);
                }
                StatusBarIconView statusBarChipIcon = notificationEntry.getIcons().getStatusBarChipIcon();
                if (statusBarChipIcon != null) {
                    statusBarChipIcon.setNotification(notificationEntry.getSbn(), iconContentDescription);
                    setIcon(notificationEntry, statusBarIcon, statusBarChipIcon);
                }
                StatusBarIconView shelfIcon = notificationEntry.getIcons().getShelfIcon();
                if (shelfIcon != null) {
                    shelfIcon.setNotification(notificationEntry.getSbn(), iconContentDescription);
                    setIcon(notificationEntry, statusBarIcon2, shelfIcon);
                }
                StatusBarIconView aodIcon = notificationEntry.getIcons().getAodIcon();
                if (aodIcon != null) {
                    aodIcon.setNotification(notificationEntry.getSbn(), iconContentDescription);
                    setIcon(notificationEntry, statusBarIcon2, aodIcon);
                }
            }
            Unit unit = Unit.INSTANCE;
            if (z2) {
                Trace.traceEnd(4096L);
            }
            return unit;
        } catch (Throwable th) {
            if (z2) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final void updateSbIcon(NotificationEntry notificationEntry, StatusBarIconView statusBarIconView) {
        String str = Trace.isTagEnabled(4096L) ? "IconManager.updateSbIcon" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            StatusBarIcon statusBarIcon = (StatusBarIcon) getIconDescriptors(notificationEntry).component1();
            Notification notification = notificationEntry.getSbn().getNotification();
            statusBarIconView.setNotification(notificationEntry.getSbn(), notification != null ? this.iconBuilder.getIconContentDescription(notification) : null);
            setIcon(notificationEntry, statusBarIcon, statusBarIconView);
            if (z) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final Pair getIconDescriptors(NotificationEntry notificationEntry) throws InflationException {
        StatusBarIcon iconDescriptor = getIconDescriptor(notificationEntry, false);
        return new Pair(iconDescriptor, ((Boolean) notificationEntry.mSensitive.getValue()).booleanValue() ? getIconDescriptor(notificationEntry, true) : iconDescriptor);
    }

    public static void setIcon(StatusBarIcon statusBarIcon, StatusBarIconView statusBarIconView) throws InflationException {
        statusBarIconView.setShowsConversation(false);
        statusBarIconView.setTag(R.id.icon_is_pre_L, Boolean.FALSE);
        if (statusBarIconView.set(statusBarIcon)) {
            return;
        }
        throw new InflationException("Couldn't create icon " + statusBarIcon);
    }

    public final void createIcons(Context context, BundleEntry bundleEntry) {
        String str = Trace.isTagEnabled(4096L) ? "IconManager.createIcons" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            StatusBarIconView statusBarIconViewCreateIconView = this.iconBuilder.createIconView(bundleEntry);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
            statusBarIconViewCreateIconView.setScaleType(scaleType);
            StatusBarIconView statusBarIconViewCreateIconView2 = this.iconBuilder.createIconView(bundleEntry, context);
            statusBarIconViewCreateIconView2.setScaleType(scaleType);
            statusBarIconViewCreateIconView2.setVisibility(4);
            StatusBarIconView statusBarIconViewCreateIconView3 = this.iconBuilder.createIconView(bundleEntry);
            statusBarIconViewCreateIconView3.setScaleType(scaleType);
            statusBarIconViewCreateIconView3.setIncreasedSize(true);
            Pair iconDescriptors = getIconDescriptors(context, bundleEntry);
            StatusBarIcon statusBarIcon = (StatusBarIcon) iconDescriptors.component1();
            StatusBarIcon statusBarIcon2 = (StatusBarIcon) iconDescriptors.component2();
            try {
                setIcon(statusBarIcon, statusBarIconViewCreateIconView);
                setIcon(statusBarIcon2, statusBarIconViewCreateIconView2);
                setIcon(statusBarIcon2, statusBarIconViewCreateIconView3);
                bundleEntry.setIcons(new IconPack(true, statusBarIconViewCreateIconView, statusBarIconViewCreateIconView2, statusBarIconViewCreateIconView3, bundleEntry.getIcons()));
                if (z) {
                    Trace.traceEnd(4096L);
                }
            } catch (InflationException e) {
                bundleEntry.setIcons(new IconPack(false, null, null, null, bundleEntry.getIcons()));
                throw e;
            }
        } finally {
        }
    }
}
