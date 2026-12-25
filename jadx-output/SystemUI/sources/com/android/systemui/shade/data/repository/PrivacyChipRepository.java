package com.android.systemui.shade.data.repository;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface PrivacyChipRepository {
    StateFlow getPrivacyItems();

    StateFlow isLocationIndicationEnabled();

    StateFlow isMicCameraIndicationEnabled();

    Object isSafetyCenterEnabled(Continuation continuation);
}
