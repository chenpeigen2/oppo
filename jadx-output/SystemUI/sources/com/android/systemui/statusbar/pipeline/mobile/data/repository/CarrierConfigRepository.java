package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import com.android.systemui.statusbar.pipeline.mobile.data.model.SystemUiCarrierConfig;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface CarrierConfigRepository {
    SystemUiCarrierConfig getOrCreateConfigForSubId(Integer num);

    Object startObservingCarrierConfigUpdates(Continuation continuation);
}
