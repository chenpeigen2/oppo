package com.android.systemui.media.controls.domain.pipeline;

import android.R;
import android.app.BroadcastOptions;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.settingslib.Utils;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl;
import com.android.systemui.media.controls.models.player.OplusMediaActionEx;
import com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx;
import com.android.systemui.media.controls.shared.MediaControlDrawables;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaNotificationAction;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class MediaActionsKt {
    private static final String TAG = "MediaActions";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaActionsKt$getStandardAction$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MediaController $controller;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.$controller.getTransportControls().play();
                    break;
                case 1:
                    this.$controller.getTransportControls().pause();
                    break;
                case 2:
                    this.$controller.getTransportControls().skipToPrevious();
                    break;
                default:
                    this.$controller.getTransportControls().skipToNext();
                    break;
            }
        }
    }

    public static final boolean access$sendPendingIntent(PendingIntent pendingIntent) throws PendingIntent.CanceledException {
        try {
            BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
            broadcastOptionsMakeBasic.setInteractive(true);
            broadcastOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            pendingIntent.send(broadcastOptionsMakeBasic.toBundle());
            return true;
        } catch (PendingIntent.CanceledException e) {
            Log.d(TAG, "Intent canceled", e);
            return false;
        }
    }

    public static final Pair<List<MediaNotificationAction>, List<Integer>> createActionsFromNotification(Context context, StatusBarNotification statusBarNotification) {
        Icon icon;
        Notification notification = statusBarNotification.getNotification();
        ArrayList arrayList = new ArrayList();
        Notification.Action[] actionArr = notification.actions;
        int[] intArray = notification.extras.getIntArray("android.compactActions");
        List<Integer> mutableList = intArray != null ? ArraysKt___ArraysKt.toMutableList(intArray) : null;
        if (mutableList != null) {
            int size = mutableList.size();
            LegacyMediaDataManagerImpl.Companion companion = LegacyMediaDataManagerImpl.Companion;
            if (size > 3) {
                Log.e(TAG, "Too many compact actions for " + statusBarNotification.getKey() + ", limiting to first 3");
                mutableList = mutableList.subList(0, 3);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (actionArr != null) {
            int length = actionArr.length;
            int i = LegacyMediaDataManagerImpl.MAX_NOTIFICATION_ACTIONS;
            if (length > i) {
                Log.w(TAG, "Too many notification actions for " + statusBarNotification.getKey() + ", limiting to first " + i);
            }
            int i2 = 0;
            for (Notification.Action action : ArraysKt___ArraysKt.take(actionArr, i)) {
                int i3 = i2 + 1;
                if (action.getIcon() == null) {
                    if (Log.isLoggable(TAG, 4)) {
                        Log.i(TAG, "No icon for action " + i2 + " " + ((Object) action.title));
                    }
                    if (mutableList != null) {
                        mutableList.remove(Integer.valueOf(i2));
                    }
                } else {
                    if (mutableList != null && mutableList.contains(Integer.valueOf(i2))) {
                        arrayList2.add(Integer.valueOf(i2));
                    }
                    int defaultColor = Utils.getColorAttr(R.attr.textColorPrimary, context).getDefaultColor();
                    if (action.getIcon().getType() == 2) {
                        String packageName = statusBarNotification.getPackageName();
                        Icon icon2 = action.getIcon();
                        icon2.getClass();
                        icon = Icon.createWithResource(packageName, icon2.getResId());
                    } else {
                        icon = action.getIcon();
                    }
                    Drawable drawableLoadDrawableAsUser = icon.setTint(defaultColor).loadDrawableAsUser(context, statusBarNotification.getUser().getIdentifier());
                    MediaNotificationAction mediaNotificationActionCreateMediaActionForNotification = ((OplusMediaDataManagerEx) DependencyEx.sDependency.getDependency(OplusMediaDataManagerEx.class)).createMediaActionForNotification(statusBarNotification, action, drawableLoadDrawableAsUser);
                    if (mediaNotificationActionCreateMediaActionForNotification == null || !arrayList.add(mediaNotificationActionCreateMediaActionForNotification)) {
                        MediaNotificationAction mediaNotificationAction = new MediaNotificationAction(action.isAuthenticationRequired(), action.actionIntent, drawableLoadDrawableAsUser, action.title, new OplusMediaActionEx(false, null, null, null, false, null, false, null, 255));
                        OplusMediaActionEx mediaActionEx = mediaNotificationAction.getMediaActionEx();
                        PendingIntent pendingIntent = action.actionIntent;
                        mediaActionEx.setActivityAction(pendingIntent != null && pendingIntent.isActivity());
                        arrayList.add(mediaNotificationAction);
                    }
                }
                i2 = i3;
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final MediaButton createActionsFromState(Context context, String str, MediaController mediaController, int i) {
        Context context2;
        MediaController mediaController2;
        MediaAction standardAction;
        MediaAction mediaAction;
        PlaybackState playbackState = mediaController.getPlaybackState();
        if (playbackState == null) {
            return null;
        }
        if (NotificationMediaManager.CONNECTING_MEDIA_STATES.contains(Integer.valueOf(playbackState.getState()))) {
            Drawable drawable = context.getDrawable(R.drawable.spinner_ab_pressed_holo_dark);
            ((Animatable) drawable).start();
            context2 = context;
            standardAction = new MediaAction(drawable, null, context.getString(com.android.systemui.R.string.controls_media_button_connecting), context.getDrawable(com.android.systemui.R.drawable.ic_media_connecting_button_container), Integer.valueOf(R.drawable.spinner_ab_pressed_holo_dark), null, 32);
            mediaController2 = mediaController;
        } else if (NotificationMediaManager.isPlayingState(playbackState.getState())) {
            standardAction = getStandardAction(context, mediaController, playbackState.getActions(), 2L);
            context2 = context;
            mediaController2 = mediaController;
        } else {
            context2 = context;
            mediaController2 = mediaController;
            standardAction = getStandardAction(context2, mediaController2, playbackState.getActions(), 4L);
        }
        MediaAction standardAction2 = getStandardAction(context2, mediaController2, playbackState.getActions(), 16L);
        MediaAction standardAction3 = getStandardAction(context2, mediaController2, playbackState.getActions(), 32L);
        Sequence sequenceFilterNotNull = SequencesKt___SequencesKt.filterNotNull(CollectionsKt___CollectionsKt.asSequence(playbackState.getCustomActions()));
        MediaActionsKt$$ExternalSyntheticLambda0 mediaActionsKt$$ExternalSyntheticLambda0 = new MediaActionsKt$$ExternalSyntheticLambda0();
        mediaActionsKt$$ExternalSyntheticLambda0.f$0 = context2;
        mediaActionsKt$$ExternalSyntheticLambda0.f$1 = str;
        mediaActionsKt$$ExternalSyntheticLambda0.f$2 = mediaController2;
        mediaActionsKt$$ExternalSyntheticLambda0.f$3 = i;
        VarHandle.storeStoreFence();
        Iterator<Object> it = SequencesKt___SequencesKt.map(sequenceFilterNotNull, mediaActionsKt$$ExternalSyntheticLambda0).iterator();
        Bundle extras = mediaController2.getExtras();
        boolean z = extras != null && extras.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS");
        Bundle extras2 = mediaController2.getExtras();
        boolean z2 = extras2 != null && extras2.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT");
        if (standardAction2 != null) {
            mediaAction = standardAction2;
        } else if (z) {
            mediaAction = null;
        } else {
            standardAction2 = createActionsFromState$nextCustomAction(it);
            mediaAction = standardAction2;
        }
        if (standardAction3 == null) {
            standardAction3 = z2 ? null : createActionsFromState$nextCustomAction(it);
        }
        return new MediaButton(standardAction, standardAction3, mediaAction, createActionsFromState$nextCustomAction(it), createActionsFromState$nextCustomAction(it), z2, z, 128);
    }

    public static final MediaAction createActionsFromState$nextCustomAction(Iterator it) {
        if (it.hasNext()) {
            return (MediaAction) it.next();
        }
        return null;
    }

    public static final List<MediaAction> getNotificationActions(List<MediaNotificationAction> list, ActivityStarter activityStarter) {
        MediaActionsKt$getNotificationActions$1$runnable$1$1 mediaActionsKt$getNotificationActions$1$runnable$1$1;
        List<MediaNotificationAction> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (MediaNotificationAction mediaNotificationAction : list2) {
            PendingIntent actionIntent = mediaNotificationAction.getActionIntent();
            if (actionIntent != null) {
                mediaActionsKt$getNotificationActions$1$runnable$1$1 = new MediaActionsKt$getNotificationActions$1$runnable$1$1();
                mediaActionsKt$getNotificationActions$1$runnable$1$1.$actionIntent = actionIntent;
                mediaActionsKt$getNotificationActions$1$runnable$1$1.$activityStarter = activityStarter;
                mediaActionsKt$getNotificationActions$1$runnable$1$1.$action = mediaNotificationAction;
                VarHandle.storeStoreFence();
            } else {
                mediaActionsKt$getNotificationActions$1$runnable$1$1 = null;
            }
            MediaActionsKt$getNotificationActions$1$runnable$1$1 mediaActionsKt$getNotificationActions$1$runnable$1$12 = mediaActionsKt$getNotificationActions$1$runnable$1$1;
            Drawable icon = mediaNotificationAction.getIcon();
            CharSequence contentDescription = mediaNotificationAction.getContentDescription();
            OplusMediaActionEx mediaActionEx = mediaNotificationAction.getMediaActionEx();
            arrayList.add(new MediaAction(icon, mediaActionsKt$getNotificationActions$1$runnable$1$12, contentDescription, null, null, mediaActionEx.copy(mediaActionEx.enabled, mediaActionEx.icon, mediaActionEx.iconForAod, mediaActionEx.uri, mediaActionEx.isActivityAction, mediaActionEx.hasHeartFromRating, mediaActionEx.isStandardAction, mediaActionEx.intentUriKey), 16));
        }
        return arrayList;
    }

    public static final MediaAction getStandardAction(Context context, MediaController mediaController, long j, long j2) {
        if (((j2 != 4 && j2 != 2) || (512 & j) <= 0) && (j & j2) == 0) {
            return null;
        }
        if (j2 == 4) {
            Drawable drawable = context.getDrawable(com.android.systemui.R.drawable.ic_media_play_button);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.$controller = mediaController;
            VarHandle.storeStoreFence();
            return new MediaAction(drawable, anonymousClass1, context.getString(com.android.systemui.R.string.controls_media_button_play), context.getDrawable(com.android.systemui.R.drawable.ic_media_play_button_container), null, null, 48);
        }
        if (j2 == 2) {
            Drawable drawable2 = context.getDrawable(com.android.systemui.R.drawable.ic_media_pause_button);
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
            anonymousClass12.$controller = mediaController;
            VarHandle.storeStoreFence();
            return new MediaAction(drawable2, anonymousClass12, context.getString(com.android.systemui.R.string.controls_media_button_pause), context.getDrawable(com.android.systemui.R.drawable.ic_media_pause_button_container), null, null, 48);
        }
        if (j2 == 16) {
            Drawable prevIcon = MediaControlDrawables.INSTANCE.getPrevIcon(context);
            AnonymousClass1 anonymousClass13 = new AnonymousClass1(2);
            anonymousClass13.$controller = mediaController;
            VarHandle.storeStoreFence();
            return new MediaAction(prevIcon, anonymousClass13, context.getString(com.android.systemui.R.string.controls_media_button_prev), null, null, null, 48);
        }
        if (j2 != 32) {
            return null;
        }
        Drawable nextIcon = MediaControlDrawables.INSTANCE.getNextIcon(context);
        AnonymousClass1 anonymousClass14 = new AnonymousClass1(3);
        anonymousClass14.$controller = mediaController;
        VarHandle.storeStoreFence();
        return new MediaAction(nextIcon, anonymousClass14, context.getString(com.android.systemui.R.string.controls_media_button_next), null, null, null, 48);
    }
}
