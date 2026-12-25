package com.android.mechanics.effects;

import com.android.mechanics.spec.SemanticKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MagneticDetachKt {
    /* renamed from: MagneticDetach-SMvAFHk, reason: not valid java name */
    public static final MagneticDetachEffect m5187MagneticDetachSMvAFHk(SemanticKey semanticKey, SemanticKey semanticKey2, float f, float f2, float f3, float f4, long j, long j2, boolean z) {
        MagneticDetach$State magneticDetach$State = MagneticDetach$State.Attached;
        MagneticDetach$State magneticDetach$State2 = MagneticDetach$State.Attached;
        return new MagneticDetachEffect(semanticKey, semanticKey2, f, f2, f3, f4, j, j2, z);
    }

    /* renamed from: MagneticDetach-SMvAFHk$default, reason: not valid java name */
    public static /* synthetic */ MagneticDetachEffect m5188MagneticDetachSMvAFHk$default() {
        MagneticDetach$Defaults magneticDetach$Defaults = MagneticDetach$Defaults.INSTANCE;
        SemanticKey attachDetachState = magneticDetach$Defaults.getAttachDetachState();
        SemanticKey attachedValue = magneticDetach$Defaults.getAttachedValue();
        float fM5184getDetachPositionD9Ej5fM = magneticDetach$Defaults.m5184getDetachPositionD9Ej5fM();
        float fM5183getAttachPositionD9Ej5fM = magneticDetach$Defaults.m5183getAttachPositionD9Ej5fM();
        return m5187MagneticDetachSMvAFHk(attachDetachState, attachedValue, fM5184getDetachPositionD9Ej5fM, fM5183getAttachPositionD9Ej5fM, magneticDetach$Defaults.getAttachDetachScale(), magneticDetach$Defaults.getAttachDetachScale() * (fM5183getAttachPositionD9Ej5fM / fM5184getDetachPositionD9Ej5fM), magneticDetach$Defaults.m5185getSpringXm82nJY(), magneticDetach$Defaults.m5185getSpringXm82nJY(), false);
    }
}
