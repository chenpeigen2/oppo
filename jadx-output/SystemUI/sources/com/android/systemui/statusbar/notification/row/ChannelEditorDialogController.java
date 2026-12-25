package com.android.systemui.statusbar.notification.row;

import android.app.Dialog;
import android.app.INotificationManager;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.TextView;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.R;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.notification.row.ChannelEditorDialog;
import com.android.systemui.statusbar.notification.row.NotificationInfo;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ChannelEditorDialogController {
    private Drawable appIcon;
    private String appName;
    private Boolean appNotificationsCurrentlyEnabled;
    private Integer appUid;
    private NotificationChannel channel;
    public ChannelEditorDialog dialog;
    private final ChannelEditorDialog.Builder dialogBuilder;
    private final INotificationManager noMan;
    private OnChannelEditorDialogFinishedListener onFinishListener;
    private NotificationInfo.OnSettingsClickListener onSettingsClickListener;
    private String packageName;
    public boolean prepared;
    private final ShadeDialogContextInteractor shadeDialogContextInteractor;
    private final List<NotificationChannel> channelList = new ArrayList();
    private final Map<NotificationChannel, Integer> edits = new LinkedHashMap();
    public boolean appNotificationsEnabled = true;
    private final HashMap<String, CharSequence> groupNameLookup = new HashMap<>();
    private final List<NotificationChannelGroup> channelGroupList = new ArrayList();
    public final int wmFlags = -2130444288;

    /* renamed from: $r8$lambda$T7IcAfBuNrKUc-rmgo55SSQ7BSI, reason: not valid java name */
    public static boolean m6752$r8$lambda$T7IcAfBuNrKUcrmgo55SSQ7BSI(ChannelEditorDialogController channelEditorDialogController, NotificationChannel notificationChannel) {
        String id = notificationChannel.getId();
        NotificationChannel notificationChannel2 = channelEditorDialogController.channel;
        notificationChannel2.getClass();
        return Intrinsics.areEqual(id, notificationChannel2.getId());
    }

    public ChannelEditorDialogController(ShadeDialogContextInteractor shadeDialogContextInteractor, INotificationManager iNotificationManager, ChannelEditorDialog.Builder builder) {
        this.shadeDialogContextInteractor = shadeDialogContextInteractor;
        this.noMan = iNotificationManager;
        this.dialogBuilder = builder;
    }

    @VisibleForTesting
    public static /* synthetic */ void getChannelList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getGroupNameLookup$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    @VisibleForTesting
    public final void apply() {
        for (Map.Entry<NotificationChannel, Integer> entry : this.edits.entrySet()) {
            NotificationChannel key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            if (key.getImportance() != iIntValue) {
                try {
                    key.setImportance(iIntValue);
                    INotificationManager iNotificationManager = this.noMan;
                    String str = this.packageName;
                    str.getClass();
                    Integer num = this.appUid;
                    num.getClass();
                    iNotificationManager.updateNotificationChannelForPackage(str, num.intValue(), key);
                } catch (Exception e) {
                    Log.e("ChannelDialogController", "Unable to update notification importance", e);
                }
            }
        }
        if (Boolean.valueOf(this.appNotificationsEnabled).equals(this.appNotificationsCurrentlyEnabled)) {
            return;
        }
        boolean z = this.appNotificationsEnabled;
        try {
            INotificationManager iNotificationManager2 = this.noMan;
            String str2 = this.packageName;
            str2.getClass();
            Integer num2 = this.appUid;
            num2.getClass();
            iNotificationManager2.setNotificationsEnabledForPackage(str2, num2.intValue(), z);
        } catch (Exception e2) {
            Log.e("ChannelDialogController", "Error calling NoMan", e2);
        }
    }

    public final void done() {
        this.appIcon = null;
        this.appUid = null;
        this.packageName = null;
        this.appName = null;
        this.appNotificationsCurrentlyEnabled = null;
        this.edits.clear();
        this.channelList.clear();
        this.groupNameLookup.clear();
        ChannelEditorDialog channelEditorDialog = this.dialog;
        (channelEditorDialog != null ? channelEditorDialog : null).dismiss();
    }

    public final List<NotificationChannel> getChannelList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.channelList;
    }

    public final HashMap<String, CharSequence> getGroupNameLookup$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.groupNameLookup;
    }

    public final OnChannelEditorDialogFinishedListener getOnFinishListener() {
        return this.onFinishListener;
    }

    public final CharSequence groupNameForId(String str) {
        CharSequence charSequence = this.groupNameLookup.get(str);
        return charSequence == null ? "" : charSequence;
    }

    public final boolean hasChanges() {
        return (this.edits.isEmpty() && Boolean.valueOf(this.appNotificationsEnabled).equals(this.appNotificationsCurrentlyEnabled)) ? false : true;
    }

    @VisibleForTesting
    public final void launchSettings(View view) {
        NotificationInfo.OnSettingsClickListener onSettingsClickListener = this.onSettingsClickListener;
        if (onSettingsClickListener != null) {
            NotificationChannel notificationChannel = this.channel;
            Integer num = this.appUid;
            num.getClass();
            onSettingsClickListener.onClick(notificationChannel, num.intValue());
        }
    }

    public final void prepareDialogForApp(String str, String str2, int i, NotificationChannel notificationChannel, Drawable drawable, NotificationInfo.OnSettingsClickListener onSettingsClickListener) {
        boolean zAreNotificationsEnabledForPackage;
        List listEmptyList;
        this.appName = str;
        this.packageName = str2;
        this.appUid = Integer.valueOf(i);
        this.appIcon = drawable;
        int i2 = 0;
        try {
            INotificationManager iNotificationManager = this.noMan;
            String str3 = this.packageName;
            str3.getClass();
            Integer num = this.appUid;
            num.getClass();
            zAreNotificationsEnabledForPackage = iNotificationManager.areNotificationsEnabledForPackage(str3, num.intValue());
        } catch (Exception e) {
            Log.e("ChannelDialogController", "Error calling NoMan", e);
            zAreNotificationsEnabledForPackage = false;
        }
        this.appNotificationsEnabled = zAreNotificationsEnabledForPackage;
        this.onSettingsClickListener = onSettingsClickListener;
        this.channel = notificationChannel;
        this.appNotificationsCurrentlyEnabled = Boolean.valueOf(zAreNotificationsEnabledForPackage);
        this.channelGroupList.clear();
        List<NotificationChannelGroup> list = this.channelGroupList;
        try {
            INotificationManager iNotificationManager2 = this.noMan;
            String str4 = this.packageName;
            str4.getClass();
            Integer num2 = this.appUid;
            num2.getClass();
            listEmptyList = iNotificationManager2.getRecentBlockedNotificationChannelGroupsForPackage(str4, num2.intValue()).getList();
            if (!(listEmptyList instanceof List)) {
                listEmptyList = null;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        } catch (Exception e2) {
            Log.e("ChannelDialogController", "Error fetching channel groups", e2);
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        list.addAll(listEmptyList);
        for (NotificationChannelGroup notificationChannelGroup : this.channelGroupList) {
            if (notificationChannelGroup.getId() != null) {
                this.groupNameLookup.put(notificationChannelGroup.getId(), notificationChannelGroup.getName());
            }
        }
        this.channelList.clear();
        NotificationChannel notificationChannel2 = this.channel;
        notificationChannel2.getClass();
        if (!"miscellaneous".equals(notificationChannel2.getId())) {
            List<NotificationChannel> list2 = this.channelList;
            NotificationChannel notificationChannel3 = this.channel;
            notificationChannel3.getClass();
            list2.add(0, notificationChannel3);
            List<NotificationChannel> list3 = this.channelList;
            Sequence sequenceSortedWith = SequencesKt___SequencesKt.sortedWith(SequencesKt___SequencesKt.flatMap(CollectionsKt___CollectionsKt.asSequence(this.channelGroupList), new ChannelEditorDialogController$$ExternalSyntheticLambda1(i2)), new ChannelEditorDialogController$getDisplayableChannels$$inlined$compareBy$1());
            ChannelEditorDialogController$$ExternalSyntheticLambda0 channelEditorDialogController$$ExternalSyntheticLambda0 = new ChannelEditorDialogController$$ExternalSyntheticLambda0();
            channelEditorDialogController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            CollectionsKt__MutableCollectionsKt.addAll(list3, SequencesKt___SequencesKt.distinct(SequencesKt___SequencesKt.filterNot(sequenceSortedWith, channelEditorDialogController$$ExternalSyntheticLambda0)));
        }
        this.dialogBuilder.setContext(this.shadeDialogContextInteractor.getContext());
        ChannelEditorDialog channelEditorDialogBuild = this.dialogBuilder.build();
        this.dialog = channelEditorDialogBuild;
        if (channelEditorDialogBuild == null) {
            channelEditorDialogBuild = null;
        }
        Window window = channelEditorDialogBuild.getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        ChannelEditorDialog channelEditorDialog = this.dialog;
        if (channelEditorDialog == null) {
            channelEditorDialog = null;
        }
        channelEditorDialog.setTitle(" ");
        ChannelEditorDialog channelEditorDialog2 = this.dialog;
        Dialog dialog = channelEditorDialog2 != null ? channelEditorDialog2 : null;
        dialog.setContentView(R.layout.notif_half_shelf);
        dialog.setCanceledOnTouchOutside(true);
        ChannelEditorDialogController$initDialog$1$1 channelEditorDialogController$initDialog$1$1 = new ChannelEditorDialogController$initDialog$1$1();
        channelEditorDialogController$initDialog$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        dialog.setOnDismissListener(channelEditorDialogController$initDialog$1$1);
        ChannelEditorListView channelEditorListView = (ChannelEditorListView) dialog.findViewById(R.id.half_shelf_container);
        if (channelEditorListView != null) {
            channelEditorListView.setController(this);
            channelEditorListView.setAppIcon(this.appIcon);
            channelEditorListView.setAppName(this.appName);
            channelEditorListView.setChannels(this.channelList);
        }
        ChannelEditorDialogController$initDialog$1$3 channelEditorDialogController$initDialog$1$3 = new ChannelEditorDialogController$initDialog$1$3();
        channelEditorDialogController$initDialog$1$3.$listView = channelEditorListView;
        channelEditorDialogController$initDialog$1$3.this$0 = this;
        VarHandle.storeStoreFence();
        dialog.setOnShowListener(channelEditorDialogController$initDialog$1$3);
        TextView textView = (TextView) dialog.findViewById(R.id.done_button);
        if (textView != null) {
            ChannelEditorDialogController$initDialog$1$4 channelEditorDialogController$initDialog$1$4 = new ChannelEditorDialogController$initDialog$1$4(0);
            channelEditorDialogController$initDialog$1$4.this$0 = this;
            VarHandle.storeStoreFence();
            textView.setOnClickListener(channelEditorDialogController$initDialog$1$4);
        }
        TextView textView2 = (TextView) dialog.findViewById(R.id.see_more_button);
        if (textView2 != null) {
            ChannelEditorDialogController$initDialog$1$4 channelEditorDialogController$initDialog$1$42 = new ChannelEditorDialogController$initDialog$1$4(1);
            channelEditorDialogController$initDialog$1$42.this$0 = this;
            VarHandle.storeStoreFence();
            textView2.setOnClickListener(channelEditorDialogController$initDialog$1$42);
        }
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
            window2.addFlags(this.wmFlags);
            window2.setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
            window2.setWindowAnimations(android.R.style.Animation.InputMethod);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.format = -3;
            attributes.setTitle("ChannelEditorDialogController");
            attributes.gravity = 81;
            attributes.setFitInsetsTypes(window2.getAttributes().getFitInsetsTypes() & (~WindowInsets.Type.statusBars()));
            attributes.width = -1;
            attributes.height = -2;
            window2.setAttributes(attributes);
        }
        this.prepared = true;
    }

    public final void proposeEditForChannel(NotificationChannel notificationChannel, int i) {
        int importance = notificationChannel.getImportance();
        Map<NotificationChannel, Integer> map = this.edits;
        if (importance == i) {
            map.remove(notificationChannel);
        } else {
            map.put(notificationChannel, Integer.valueOf(i));
        }
        ChannelEditorDialog channelEditorDialog = this.dialog;
        if (channelEditorDialog == null) {
            channelEditorDialog = null;
        }
        boolean zHasChanges = hasChanges();
        TextView textView = (TextView) channelEditorDialog.findViewById(R.id.done_button);
        if (textView != null) {
            textView.setText(zHasChanges ? R.string.inline_ok_button : R.string.inline_done_button);
        }
    }

    public final void setOnFinishListener(OnChannelEditorDialogFinishedListener onChannelEditorDialogFinishedListener) {
        this.onFinishListener = onChannelEditorDialogFinishedListener;
    }
}
