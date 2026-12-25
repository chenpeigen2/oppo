package com.android.systemui.media.remedia.data.repository;

import com.android.systemui.media.remedia.data.model.MediaDataModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaRepositoryImpl$checkPlaybackPosition$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Long f$0;
    public /* synthetic */ MediaDataModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Long l = this.f$0;
        MediaDataModel mediaDataModel = (MediaDataModel) obj;
        return (l == null || l.longValue() > this.f$1.getDurationMs()) ? mediaDataModel : MediaDataModel.copy$default(mediaDataModel, 0L, l.longValue(), false, false, 134152191);
    }
}
