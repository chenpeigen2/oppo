package com.android.systemui.qs.tiles.impl.custom.data.repository;

import com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileDefaultsRepositoryImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CustomTileDefaultsRepositoryImpl$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CustomTileDefaultsRepositoryImpl.DefaultsRequest defaultsRequest = (CustomTileDefaultsRepositoryImpl.DefaultsRequest) obj2;
        return Boolean.valueOf(defaultsRequest.getForce() ? false : Intrinsics.areEqual((CustomTileDefaultsRepositoryImpl.DefaultsRequest) obj, defaultsRequest));
    }
}
