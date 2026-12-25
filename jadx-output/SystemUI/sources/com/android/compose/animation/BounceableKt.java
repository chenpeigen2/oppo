package com.android.compose.animation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.ui.Modifier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BounceableKt {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0090  */
    /* renamed from: access$measure-jqspCDo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.layout.MeasureResult m4846access$measurejqspCDo(androidx.compose.ui.layout.MeasureScope r13, long r14, androidx.compose.ui.layout.Measurable r16, com.android.compose.animation.Bounceable r17, com.android.compose.animation.Bounceable r18, com.android.compose.animation.Bounceable r19, androidx.compose.foundation.gestures.Orientation r20, boolean r21, long r22) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.BounceableKt.m4846access$measurejqspCDo(androidx.compose.ui.layout.MeasureScope, long, androidx.compose.ui.layout.Measurable, com.android.compose.animation.Bounceable, com.android.compose.animation.Bounceable, com.android.compose.animation.Bounceable, androidx.compose.foundation.gestures.Orientation, boolean, long):androidx.compose.ui.layout.MeasureResult");
    }

    public static final Modifier bounceable(Modifier modifier, Bounceable bounceable, Bounceable bounceable2, Bounceable bounceable3, Orientation orientation, boolean z, boolean z2, InteractionSource interactionSource) {
        return modifier.then(interactionSource != null ? new BounceOnPressElement(bounceable, interactionSource) : Modifier.Companion).then(z2 ? new WrappingBounceableElement(bounceable, bounceable2, bounceable3, orientation, z) : new BounceableElement(bounceable, bounceable2, bounceable3, orientation, z));
    }
}
