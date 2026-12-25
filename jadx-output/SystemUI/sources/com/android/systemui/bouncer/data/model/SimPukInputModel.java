package com.android.systemui.bouncer.data.model;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SimPukInputModel {
    private final String enteredSimPin;
    private final String enteredSimPuk;

    public SimPukInputModel(String str, String str2) {
        this.enteredSimPuk = str;
        this.enteredSimPin = str2;
    }

    public final String component1() {
        return this.enteredSimPuk;
    }

    public final String component2() {
        return this.enteredSimPin;
    }

    public final SimPukInputModel copy(String str, String str2) {
        return new SimPukInputModel(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimPukInputModel)) {
            return false;
        }
        SimPukInputModel simPukInputModel = (SimPukInputModel) obj;
        return Intrinsics.areEqual(this.enteredSimPuk, simPukInputModel.enteredSimPuk) && Intrinsics.areEqual(this.enteredSimPin, simPukInputModel.enteredSimPin);
    }

    public final String getEnteredSimPin() {
        return this.enteredSimPin;
    }

    public final String getEnteredSimPuk() {
        return this.enteredSimPuk;
    }

    public final int hashCode() {
        String str = this.enteredSimPuk;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enteredSimPin;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return CarZone$$ExternalSyntheticOutline0.m("SimPukInputModel(enteredSimPuk=", this.enteredSimPuk, ", enteredSimPin=", this.enteredSimPin, ")");
    }
}
