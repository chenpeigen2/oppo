package com.android.mechanics.effects;

import androidx.compose.ui.unit.Dp;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spring.SpringParametersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MagneticDetach$Defaults {
    public static final MagneticDetach$Defaults INSTANCE = new MagneticDetach$Defaults();
    private static final SemanticKey AttachDetachState = new SemanticKey("AttachDetachState");
    private static final SemanticKey AttachedValue = new SemanticKey("AttachedValue");
    public static final float AttachDetachScale = 0.3f;
    public static final float DetachPosition = Dp.m4514constructorimpl(80.0f);
    public static final float AttachPosition = Dp.m4514constructorimpl(40.0f);
    public static final long Spring = SpringParametersKt.SpringParameters(800.0f, 0.95f);

    public final float getAttachDetachScale() {
        return AttachDetachScale;
    }

    public final SemanticKey getAttachDetachState() {
        return AttachDetachState;
    }

    /* renamed from: getAttachPosition-D9Ej5fM, reason: not valid java name */
    public final float m5183getAttachPositionD9Ej5fM() {
        return AttachPosition;
    }

    public final SemanticKey getAttachedValue() {
        return AttachedValue;
    }

    /* renamed from: getDetachPosition-D9Ej5fM, reason: not valid java name */
    public final float m5184getDetachPositionD9Ej5fM() {
        return DetachPosition;
    }

    /* renamed from: getSpring-Xm82nJY, reason: not valid java name */
    public final long m5185getSpringXm82nJY() {
        return Spring;
    }
}
