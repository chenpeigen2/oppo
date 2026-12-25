package com.android.systemui.dreams.data.repository;

import android.app.DreamManager;
import android.service.dreams.DreamPlaylist;
import com.android.systemui.dreams.shared.model.DreamPlaylistModel;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamRepositoryImpl$listenForDreamChanges$1$listener$1 implements DreamManager.DreamListener {
    public /* synthetic */ ProducerScope $$this$tracedConflatedCallbackFlow;
    public /* synthetic */ Ref$BooleanRef $initialFetchDone;

    public final void onPlaylistChanged(DreamPlaylist dreamPlaylist) {
        this.$initialFetchDone.element = true;
        this.$$this$tracedConflatedCallbackFlow.mo11133trySendJP2dKIU(DreamPlaylistModel.Companion.from(dreamPlaylist));
    }
}
