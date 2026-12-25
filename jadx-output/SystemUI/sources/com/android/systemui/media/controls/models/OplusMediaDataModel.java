package com.android.systemui.media.controls.models;

import com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx;
import com.oplus.media.OplusMediaEvent;
import com.oplus.media.OplusMediaPlayerInfo;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface OplusMediaDataModel {
    default void addOplusMediaDataCallback(OplusMediaDataManagerEx.OplusMediaDataCallBack oplusMediaDataCallBack) {
    }

    default List<OplusMediaPlayerInfo> getCurrentPlayerInfoList() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    default List<OplusMediaPlayerInfo> getHistoryMediaPlayerInfoList() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    default void removeOplusMediaDataCallback(OplusMediaDataManagerEx.OplusMediaDataCallBack oplusMediaDataCallBack) {
    }

    default void requestFavoriteState(String str) {
    }

    default void requestMediaMetadata(String str) {
    }

    default void requestPlaybackState(String str) {
    }

    default void sendEvent(OplusMediaEvent oplusMediaEvent) {
    }

    default void setMediaControlBlackList(List<String> list) {
    }
}
