package com.google.ux.material.libmonet.dynamiccolor;

import android.annotation.NonNull;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ToneDeltaPair {
    public final DeltaConstraint constraint;
    public final double delta;
    public final TonePolarity polarity;
    public final DynamicColor roleA;
    public final DynamicColor roleB;
    public final boolean stayTogether;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DeltaConstraint {
        public static final /* synthetic */ DeltaConstraint[] $VALUES;
        public static final DeltaConstraint EXACT;
        public static final DeltaConstraint FARTHER;

        static {
            DeltaConstraint deltaConstraint = new DeltaConstraint("EXACT", 0);
            EXACT = deltaConstraint;
            DeltaConstraint deltaConstraint2 = new DeltaConstraint("NEARER", 1);
            DeltaConstraint deltaConstraint3 = new DeltaConstraint("FARTHER", 2);
            FARTHER = deltaConstraint3;
            $VALUES = new DeltaConstraint[]{deltaConstraint, deltaConstraint2, deltaConstraint3};
        }

        public static DeltaConstraint valueOf(String str) {
            return (DeltaConstraint) Enum.valueOf(DeltaConstraint.class, str);
        }

        public static DeltaConstraint[] values() {
            return (DeltaConstraint[]) $VALUES.clone();
        }
    }

    public ToneDeltaPair(DynamicColor dynamicColor, DynamicColor dynamicColor2, TonePolarity tonePolarity, boolean z) {
        this.roleA = dynamicColor;
        this.roleB = dynamicColor2;
        this.delta = 10.0d;
        this.polarity = tonePolarity;
        this.stayTogether = z;
        this.constraint = DeltaConstraint.EXACT;
    }

    @NonNull
    public DeltaConstraint getConstraint() {
        return this.constraint;
    }

    public double getDelta() {
        return this.delta;
    }

    @NonNull
    public TonePolarity getPolarity() {
        return this.polarity;
    }

    @NonNull
    public DynamicColor getRoleA() {
        return this.roleA;
    }

    @NonNull
    public DynamicColor getRoleB() {
        return this.roleB;
    }

    public boolean getStayTogether() {
        return this.stayTogether;
    }

    public ToneDeltaPair(DynamicColor dynamicColor, DynamicColor dynamicColor2, double d, TonePolarity tonePolarity, DeltaConstraint deltaConstraint) {
        this.roleA = dynamicColor;
        this.roleB = dynamicColor2;
        this.delta = d;
        this.polarity = tonePolarity;
        this.stayTogether = true;
        this.constraint = deltaConstraint;
    }
}
