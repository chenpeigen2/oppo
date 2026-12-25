package com.android.systemui.communal.posturing.domain.interactor;

import com.android.systemui.communal.posturing.shared.model.PosturedState;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PosturingInteractorKt {
    public static final Boolean asBoolean(PosturedState posturedState) {
        if (Intrinsics.areEqual(posturedState, PosturedState.Unknown.INSTANCE)) {
            return null;
        }
        return Boolean.valueOf(posturedState.isStationary() && posturedState.getInOrientation());
    }
}
