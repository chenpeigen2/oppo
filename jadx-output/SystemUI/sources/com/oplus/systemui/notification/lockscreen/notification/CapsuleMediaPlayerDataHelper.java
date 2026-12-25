package com.oplus.systemui.notification.lockscreen.notification;

import android.content.Context;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.media.MediaSeedlingControlEx;
import com.android.systemui.media.controls.ui.controller.KeyguardMediaController;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel;
import com.android.systemui.media.controls.ui.controller.MediaPlayerData;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CapsuleMediaPlayerDataHelper {
    private final Lazy keyguardMediaController;
    private final Lazy mediaSeedlingControlEx;
    private final Lazy notificationResolverEx;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.notification.CapsuleMediaPlayerDataHelper$getMediaNotificationIcon$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CapsuleMediaPlayerDataHelper.this.getMediaNotificationIcon(null, this);
        }
    }

    public CapsuleMediaPlayerDataHelper(Lazy lazy, Lazy lazy2, Lazy lazy3) {
        this.notificationResolverEx = lazy;
        this.keyguardMediaController = lazy2;
        this.mediaSeedlingControlEx = lazy3;
    }

    public final CapsuleNotificationDataController.CapsuleNotificationInnerData buildMediaSingleIfNeed(Context context, List<? extends PipelineEntry> list, CapsuleNotificationDataController.NotificationIconData notificationIconData, int i, int i2, List<CapsuleNotificationDataController.CapsuleNotificationReportData> list2) {
        if (i == 0) {
            return null;
        }
        boolean zIsEmpty = list.isEmpty();
        return new CapsuleNotificationDataController.CapsuleNotificationInnerData(notificationIconData, AppInfoUtil.getAppNameByPkgName(context, notificationIconData != null ? notificationIconData.getPackageName() : null), context.getResources().getQuantityString(R.plurals.new_notification_count, i2, Integer.valueOf(i2)), zIsEmpty ? CapsuleNotificationDataController.CardType.SINGLE : CapsuleNotificationDataController.CardType.GROUP, zIsEmpty ? null : Integer.valueOf(i2), null, null, i2, i, list2, 96);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getMediaNotificationIcon(android.content.Context r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.notification.CapsuleMediaPlayerDataHelper.getMediaNotificationIcon(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<String> getMediaPackageNames() {
        if (!isShowMediaNotification()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<Pair<MediaPlayerData.MediaSortKey, MediaControlPanel>> listPlayerEntries = MediaPlayerData.INSTANCE.playerEntries();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listPlayerEntries.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String packageName = ((MediaControlPanel) pair.component2()).getController() != null ? ((MediaPlayerData.MediaSortKey) pair.component1()).getData().getPackageName() : null;
            if (packageName != null) {
                arrayList.add(packageName);
            }
        }
        return CollectionsKt___CollectionsKt.distinct(arrayList);
    }

    public final int getMediaPlayerCount() {
        if (isShowMediaNotification()) {
            return MediaPlayerData.INSTANCE.players().size();
        }
        return 0;
    }

    public final List<String> getMediaSourceKeys() {
        String strM;
        if (!isShowMediaNotification()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<Pair<MediaPlayerData.MediaSortKey, MediaControlPanel>> listPlayerEntries = MediaPlayerData.INSTANCE.playerEntries();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listPlayerEntries.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            MediaPlayerData.MediaSortKey mediaSortKey = (MediaPlayerData.MediaSortKey) pair.component1();
            if (((MediaControlPanel) pair.component2()).getController() != null) {
                strM = PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(mediaSortKey.getData().getUserId(), mediaSortKey.getData().getPackageName(), "-");
            } else {
                strM = null;
            }
            if (strM != null) {
                arrayList.add(strM);
            }
        }
        return CollectionsKt___CollectionsKt.distinct(arrayList);
    }

    public final boolean isShowMediaNotification() {
        KeyguardMediaController keyguardMediaController = (KeyguardMediaController) this.keyguardMediaController.get();
        boolean visible = keyguardMediaController != null ? keyguardMediaController.getVisible() : false;
        MediaSeedlingControlEx mediaSeedlingControlEx = (MediaSeedlingControlEx) this.mediaSeedlingControlEx.get();
        return visible && (mediaSeedlingControlEx != null && !mediaSeedlingControlEx.isSupportMediaSeedlingOnNotification());
    }
}
