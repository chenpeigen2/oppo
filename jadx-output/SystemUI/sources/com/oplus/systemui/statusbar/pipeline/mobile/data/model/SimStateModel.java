package com.oplus.systemui.statusbar.pipeline.mobile.data.model;

import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SimStateModel {
    public static final Companion Companion = new Companion();
    private final boolean[] simForbidden;
    private final boolean[] simInserted;
    private final boolean[] simLoaded;
    private final boolean[] simStateIMSI;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final SimStateModel create(int i) {
            if (i < 2) {
                i = 2;
            }
            return new SimStateModel(new boolean[i], new boolean[i], new boolean[i], new boolean[i]);
        }

        public final SimStateModel from(SimStateModel simStateModel, int i) {
            if (i < 2) {
                i = 2;
            }
            SimStateModel simStateModelCreate = create(i);
            int iMin = Math.min(simStateModel.getSlotCount(), i);
            ArraysKt___ArraysJvmKt.copyInto(simStateModel.getSimInserted(), simStateModelCreate.getSimInserted(), 0, 0, iMin);
            ArraysKt___ArraysJvmKt.copyInto(simStateModel.getSimForbidden(), simStateModelCreate.getSimForbidden(), 0, 0, iMin);
            ArraysKt___ArraysJvmKt.copyInto(simStateModel.getSimStateIMSI(), simStateModelCreate.getSimStateIMSI(), 0, 0, iMin);
            ArraysKt___ArraysJvmKt.copyInto(simStateModel.getSimLoaded(), simStateModelCreate.getSimLoaded(), 0, 0, iMin);
            return simStateModelCreate;
        }
    }

    public SimStateModel(boolean[] zArr, boolean[] zArr2, boolean[] zArr3, boolean[] zArr4) {
        this.simInserted = zArr;
        this.simForbidden = zArr2;
        this.simStateIMSI = zArr3;
        this.simLoaded = zArr4;
    }

    public final boolean[] component1() {
        return this.simInserted;
    }

    public final boolean[] component2() {
        return this.simForbidden;
    }

    public final boolean[] component3() {
        return this.simStateIMSI;
    }

    public final boolean[] component4() {
        return this.simLoaded;
    }

    public final SimStateModel copy(boolean[] zArr, boolean[] zArr2, boolean[] zArr3, boolean[] zArr4) {
        return new SimStateModel(zArr, zArr2, zArr3, zArr4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!SimStateModel.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        SimStateModel simStateModel = (SimStateModel) obj;
        return Arrays.equals(this.simInserted, simStateModel.simInserted) && Arrays.equals(this.simForbidden, simStateModel.simForbidden) && Arrays.equals(this.simStateIMSI, simStateModel.simStateIMSI) && Arrays.equals(this.simLoaded, simStateModel.simLoaded);
    }

    public final boolean[] getSimForbidden() {
        return this.simForbidden;
    }

    public final boolean[] getSimInserted() {
        return this.simInserted;
    }

    public final boolean[] getSimLoaded() {
        return this.simLoaded;
    }

    public final boolean[] getSimStateIMSI() {
        return this.simStateIMSI;
    }

    public final int getSlotCount() {
        return this.simInserted.length;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.simLoaded) + ((Arrays.hashCode(this.simStateIMSI) + ((Arrays.hashCode(this.simForbidden) + (Arrays.hashCode(this.simInserted) * 31)) * 31)) * 31);
    }

    public final boolean isAnySimInserted() {
        boolean[] zArr = this.simInserted;
        return zArr[0] || zArr[1];
    }

    public final boolean isNoSim() {
        boolean[] zArr = this.simInserted;
        return (!zArr[0] || this.simForbidden[0]) && (!zArr[1] || this.simForbidden[1]);
    }

    public String toString() {
        String string = Arrays.toString(this.simInserted);
        String string2 = Arrays.toString(this.simForbidden);
        return FontRequest$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("SimStateModel(simInserted=", string, ", simForbidden=", string2, ", simStateIMSI="), Arrays.toString(this.simStateIMSI), ", simLoaded=", Arrays.toString(this.simLoaded), ")");
    }
}
