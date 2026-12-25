package com.android.systemui.volume.dialog.ringer.data.repository;

import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface VolumeDialogRingerFeedbackRepository {
    Object getToastCount(Continuation continuation);

    Object updateToastCount(int i, Continuation continuation);
}
