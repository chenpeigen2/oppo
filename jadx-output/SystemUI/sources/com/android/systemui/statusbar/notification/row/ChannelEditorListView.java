package com.android.systemui.statusbar.notification.row;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.transition.AutoTransition;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.android.systemui.util.Assert;
import com.google.android.material.materialswitch.MaterialSwitch;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ChannelEditorListView extends LinearLayout {
    public AppControlView appControlRow;
    private Drawable appIcon;
    private String appName;
    public LinearLayout channelListView;
    private final List<ChannelRow> channelRows;
    private List<NotificationChannel> channels;
    public ChannelEditorDialogController controller;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.ChannelEditorListView$updateRows$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Transition.TransitionListener {
        public /* synthetic */ ChannelEditorListView this$0;

        @Override // android.transition.Transition.TransitionListener
        public final void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public final void onTransitionEnd(Transition transition) {
            this.this$0.notifySubtreeAccessibilityStateChangedIfNeeded();
        }

        @Override // android.transition.Transition.TransitionListener
        public final void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public final void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public final void onTransitionStart(Transition transition) {
        }
    }

    public ChannelEditorListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.channels = new ArrayList();
        this.channelRows = new ArrayList();
    }

    public final Drawable getAppIcon() {
        return this.appIcon;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final List<NotificationChannel> getChannels() {
        return this.channels;
    }

    public final ChannelEditorDialogController getController() {
        ChannelEditorDialogController channelEditorDialogController = this.controller;
        if (channelEditorDialogController != null) {
            return channelEditorDialogController;
        }
        return null;
    }

    public final void highlightChannel(NotificationChannel notificationChannel) {
        Assert.isMainThread();
        for (ChannelRow channelRow : this.channelRows) {
            if (Intrinsics.areEqual(channelRow.getChannel(), notificationChannel)) {
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), 0, Integer.valueOf(channelRow.highlightColor));
                valueAnimatorOfObject.setDuration(200L);
                ChannelRow$playHighlight$1 channelRow$playHighlight$1 = new ChannelRow$playHighlight$1();
                channelRow$playHighlight$1.this$0 = channelRow;
                VarHandle.storeStoreFence();
                valueAnimatorOfObject.addUpdateListener(channelRow$playHighlight$1);
                valueAnimatorOfObject.setRepeatMode(2);
                valueAnimatorOfObject.setRepeatCount(5);
                valueAnimatorOfObject.start();
            }
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.appControlRow = (AppControlView) requireViewById(R.id.app_control);
        this.channelListView = (LinearLayout) requireViewById(R.id.scrollView);
    }

    public final void setAppIcon(Drawable drawable) {
        this.appIcon = drawable;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setChannels(List<NotificationChannel> list) {
        this.channels = list;
        updateRows();
    }

    public final void setController(ChannelEditorDialogController channelEditorDialogController) {
        this.controller = channelEditorDialogController;
    }

    public final void updateRows() throws Resources.NotFoundException {
        boolean z = getController().appNotificationsEnabled;
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.setDuration(200L);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        autoTransition.addListener((Transition.TransitionListener) anonymousClass1);
        TransitionManager.beginDelayedTransition(this, autoTransition);
        Iterator<ChannelRow> it = this.channelRows.iterator();
        while (true) {
            LinearLayout linearLayout = null;
            if (!it.hasNext()) {
                break;
            }
            ChannelRow next = it.next();
            LinearLayout linearLayout2 = this.channelListView;
            if (linearLayout2 != null) {
                linearLayout = linearLayout2;
            }
            linearLayout.removeView(next);
        }
        this.channelRows.clear();
        AppControlView appControlView = this.appControlRow;
        if (appControlView == null) {
            appControlView = null;
        }
        appControlView.getIconView().setImageDrawable(this.appIcon);
        String string = getContext().getResources().getString(R.string.notification_channel_dialog_title, this.appName);
        AppControlView appControlView2 = this.appControlRow;
        if (appControlView2 == null) {
            appControlView2 = null;
        }
        appControlView2.getChannelName().setText(string);
        AppControlView appControlView3 = this.appControlRow;
        if (appControlView3 == null) {
            appControlView3 = null;
        }
        appControlView3.getSwitch().setContentDescription(string);
        AppControlView appControlView4 = this.appControlRow;
        if (appControlView4 == null) {
            appControlView4 = null;
        }
        appControlView4.getSwitch().setChecked(z);
        AppControlView appControlView5 = this.appControlRow;
        if (appControlView5 == null) {
            appControlView5 = null;
        }
        MaterialSwitch materialSwitch = appControlView5.getSwitch();
        ChannelEditorListView$updateAppControlRow$1 channelEditorListView$updateAppControlRow$1 = new ChannelEditorListView$updateAppControlRow$1();
        channelEditorListView$updateAppControlRow$1.this$0 = this;
        VarHandle.storeStoreFence();
        materialSwitch.setOnCheckedChangeListener(channelEditorListView$updateAppControlRow$1);
        if (z) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            for (NotificationChannel notificationChannel : this.channels) {
                layoutInflaterFrom.getClass();
                ChannelRow channelRow = (ChannelRow) layoutInflaterFrom.inflate(R.layout.notif_half_shelf_row, (ViewGroup) null);
                channelRow.setController(getController());
                channelRow.setChannel(notificationChannel);
                this.channelRows.add(channelRow);
                LinearLayout linearLayout3 = this.channelListView;
                if (linearLayout3 == null) {
                    linearLayout3 = null;
                }
                linearLayout3.addView(channelRow);
            }
        }
    }
}
