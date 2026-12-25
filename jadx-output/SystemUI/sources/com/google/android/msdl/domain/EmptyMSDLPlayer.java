package com.google.android.msdl.domain;

import com.google.android.msdl.data.model.FeedbackLevel;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.logging.MSDLEvent;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class EmptyMSDLPlayer implements MSDLPlayer {
    @Override // com.google.android.msdl.domain.MSDLPlayer
    public List<MSDLEvent> getHistory() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.google.android.msdl.domain.MSDLPlayer
    public FeedbackLevel getSystemFeedbackLevel() {
        return FeedbackLevel.NO_FEEDBACK;
    }

    @Override // com.google.android.msdl.domain.MSDLPlayer
    public void playToken(MSDLToken mSDLToken, InteractionProperties interactionProperties) {
    }

    public String toString() {
        return "Empty MSDL player without a vibrator.";
    }
}
