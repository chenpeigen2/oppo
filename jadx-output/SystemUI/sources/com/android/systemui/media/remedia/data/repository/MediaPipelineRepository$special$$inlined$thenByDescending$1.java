package com.android.systemui.media.remedia.data.repository;

import com.android.systemui.media.controls.data.model.MediaSortKeyModel;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaPipelineRepository$special$$inlined$thenByDescending$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_thenByDescending;

    public /* synthetic */ MediaPipelineRepository$special$$inlined$thenByDescending$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                int iCompare = ((MediaPipelineRepository$special$$inlined$compareByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                MediaSortKeyModel mediaSortKeyModel = (MediaSortKeyModel) obj2;
                Boolean boolIsPlaying = mediaSortKeyModel.isPlaying();
                Boolean bool = Boolean.TRUE;
                Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(boolIsPlaying, bool) && mediaSortKeyModel.getPlaybackLocation() == 1);
                MediaSortKeyModel mediaSortKeyModel2 = (MediaSortKeyModel) obj;
                if (Intrinsics.areEqual(mediaSortKeyModel2.isPlaying(), bool) && mediaSortKeyModel2.getPlaybackLocation() == 1) {
                    z = true;
                }
                return ComparisonsKt__ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(z));
            case 1:
                int iCompare2 = ((MediaPipelineRepository$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(((MediaSortKeyModel) obj2).getActive()), Boolean.valueOf(((MediaSortKeyModel) obj).getActive()));
            case 2:
                int iCompare3 = ((MediaPipelineRepository$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(!((MediaSortKeyModel) obj2).isResume), Boolean.valueOf(!((MediaSortKeyModel) obj).isResume));
            case 3:
                int iCompare4 = ((MediaPipelineRepository$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                return ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(((MediaSortKeyModel) obj2).getPlaybackLocation() != 2), Boolean.valueOf(((MediaSortKeyModel) obj).getPlaybackLocation() != 2));
            case 4:
                int iCompare5 = ((MediaPipelineRepository$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                return iCompare5 != 0 ? iCompare5 : ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((MediaSortKeyModel) obj2).getLastActive()), Long.valueOf(((MediaSortKeyModel) obj).getLastActive()));
            case 5:
                int iCompare6 = ((MediaPipelineRepository$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                return iCompare6 != 0 ? iCompare6 : ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((MediaSortKeyModel) obj2).getUpdateTime()), Long.valueOf(((MediaSortKeyModel) obj).getUpdateTime()));
            default:
                int iCompare7 = ((MediaPipelineRepository$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                return iCompare7 != 0 ? iCompare7 : ComparisonsKt__ComparisonsKt.compareValues(((MediaSortKeyModel) obj2).getNotificationKey(), ((MediaSortKeyModel) obj).getNotificationKey());
        }
    }
}
