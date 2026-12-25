package com.oplus.systemui.qs.media;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.controls.models.OplusMediaDataModel;
import com.android.systemui.media.controls.models.player.OplusMediaButtonEx;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.media.OplusMediaEvent;
import com.oplus.media.OplusMediaPlayerInfo;
import com.oplus.media.OplusPlaybackCommandData;
import com.oplus.systemui.media.OplusMediaDataFilterExImpl;
import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplus.systemui.qs.utils.QsUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.function.Predicate;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQsMediaUtil {
    public static final OplusQsMediaUtil INSTANCE = new OplusQsMediaUtil();
    private static final String TAG = "OplusQsMediaUtil";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.media.OplusQsMediaUtil$getHistoryPlayList$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Predicate {
        public /* synthetic */ String $superPowerListString;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            return !StringsKt__StringsKt.contains((CharSequence) this.$superPowerListString, (CharSequence) ((OplusMediaPlayerInfo) obj).getPackageName(), false);
        }
    }

    public static final List<MediaData> getHistoryPlayList(String str) {
        OplusMediaDataModel oplusMediaDataModel = (OplusMediaDataModel) DependencyEx.sDependency.getDependency(OplusMediaDataModel.class);
        ArrayList arrayList = new ArrayList();
        List<OplusMediaPlayerInfo> historyMediaPlayerInfoList = oplusMediaDataModel.getHistoryMediaPlayerInfoList();
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : historyMediaPlayerInfoList) {
            OplusMediaPlayerInfo oplusMediaPlayerInfo = (OplusMediaPlayerInfo) obj;
            String packageName = oplusMediaPlayerInfo.getPackageName();
            String playerId = oplusMediaPlayerInfo.getPlayerId();
            MediaSession.Token token = oplusMediaPlayerInfo.getToken();
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("historyMediaPlayerInfoList: ", packageName, " ", playerId, " ");
            sbM.append(token);
            OplusNotificationLogger.logMediaPanel(TAG, sbM.toString());
            String packageName2 = oplusMediaPlayerInfo.getPackageName();
            String playerId2 = oplusMediaPlayerInfo.getPlayerId();
            MediaSession.Token token2 = oplusMediaPlayerInfo.getToken();
            if (hashSet.add(packageName2 + "_" + playerId2 + "_" + (token2 != null ? Integer.valueOf(token2.hashCode()) : ""))) {
                arrayList2.add(obj);
            }
        }
        List<OplusMediaPlayerInfo> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        OplusNotificationLogger.logMediaPanel(TAG, "historyMediaPlayerInfoList: " + mutableList.size() + " userId is " + OsBinderCacheUtils.getCurrentUserId());
        SuperPowerSaveRepositoryImpl.Companion.getClass();
        if (SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel()) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$superPowerListString = str;
            VarHandle.storeStoreFence();
            mutableList.removeIf(anonymousClass1);
        }
        for (OplusMediaPlayerInfo oplusMediaPlayerInfo2 : mutableList) {
            arrayList.add(MediaData.copy$default(OplusMediaDataFilterExImpl.MediaPlayerData.INSTANCE.getEMPTY(), OsBinderCacheUtils.getCurrentUserId(), null, null, null, null, null, null, oplusMediaPlayerInfo2.getPackageName(), null, null, null, null, oplusMediaPlayerInfo2.getPlayerId(), null, 0L, 0L, null, 0, null, 2146958334));
        }
        return arrayList;
    }

    public static final void handleResumeApp(MediaData mediaData, Context context) {
        OplusNotificationLogger.logMediaPanel(TAG, "handleResumeAppTask----> playId is " + mediaData.getNotificationKey());
        try {
            OplusMediaEvent.Builder data = new OplusMediaEvent.Builder(1).setData(new OplusPlaybackCommandData(1));
            if (!TextUtils.isEmpty(mediaData.getNotificationKey())) {
                data.setPlayerId(mediaData.getNotificationKey());
            }
            QsUtil.getAndUnFreezePackage(mediaData.getPackageName(), mediaData.getUserId(), context);
            ((OplusMediaDataModel) DependencyEx.sDependency.getDependency(OplusMediaDataModel.class)).sendEvent(data.build());
        } catch (RemoteException unused) {
            OplusNotificationLogger.logMediaPanel(TAG, "mediaControlCenter sendEvent exception");
        }
    }

    public static final MediaData selectByPackageOrToken(String str, MediaSession.Token token) {
        MediaData mediaDataByPackageName;
        MediaData mediaDataByToken;
        if (token != null && (mediaDataByToken = OplusMediaDataFilterExImpl.MediaPlayerData.INSTANCE.getMediaDataByToken(token)) != null) {
            return mediaDataByToken;
        }
        if (str == null || str.length() == 0 || (mediaDataByPackageName = OplusMediaDataFilterExImpl.MediaPlayerData.INSTANCE.getMediaDataByPackageName(str)) == null) {
            return null;
        }
        return mediaDataByPackageName;
    }

    public static final MediaData selectPlayingOnes() {
        OplusMediaDataFilterExImpl.MediaPlayerData mediaPlayerData = OplusMediaDataFilterExImpl.MediaPlayerData.INSTANCE;
        OplusMediaDataFilterExImpl.MediaPlayerData.MediaSortKey firstActiveMediaSortKey = mediaPlayerData.getFirstActiveMediaSortKey();
        if (firstActiveMediaSortKey == null || mediaPlayerData.getMediaDataKey(firstActiveMediaSortKey) == null) {
            return null;
        }
        return firstActiveMediaSortKey.getData();
    }

    public static final MediaData withRule0HeartOnly(MediaData mediaData) {
        List<MediaAction> rule0CustomActions;
        MediaButton semanticActions = mediaData.getSemanticActions();
        if (semanticActions != null && (rule0CustomActions = semanticActions.getMediaButtonEx().getRule0CustomActions()) != null) {
            MediaAction heartAction = semanticActions.getMediaButtonEx().getHeartAction();
            if (rule0CustomActions.size() != 1 || heartAction == null || rule0CustomActions.get(0) != heartAction) {
                return MediaData.copy$default(mediaData, 0, null, null, null, null, null, semanticActions.copy(semanticActions.playOrPause, semanticActions.nextOrCustom, semanticActions.prevOrCustom, semanticActions.custom0, semanticActions.custom1, semanticActions.reserveNext, semanticActions.reservePrev, OplusMediaButtonEx.copy$default(semanticActions.getMediaButtonEx(), heartAction != null ? CollectionsKt__CollectionsKt.mutableListOf(heartAction) : null, 3)), null, null, null, null, null, null, null, 0L, 0L, null, 0, null, 2147483135);
            }
        }
        return mediaData;
    }

    public static final MediaData withoutRule0CustomActions(MediaData mediaData) {
        MediaButton semanticActions = mediaData.getSemanticActions();
        return (semanticActions == null || semanticActions.getMediaButtonEx().getRule0CustomActions() == null) ? mediaData : MediaData.copy$default(mediaData, 0, null, null, null, null, null, semanticActions.copy(semanticActions.playOrPause, semanticActions.nextOrCustom, semanticActions.prevOrCustom, semanticActions.custom0, semanticActions.custom1, semanticActions.reserveNext, semanticActions.reservePrev, OplusMediaButtonEx.copy$default(semanticActions.getMediaButtonEx(), null, 3)), null, null, null, null, null, null, null, 0L, 0L, null, 0, null, 2147483135);
    }
}
