package com.oplusos.systemui.qs.util;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class EditTitleData {
    private String areaAfter;
    private String areaBefore;
    public int positionAfter;
    public int positionBefore;
    private String sizeAfter;
    private String sizeBefore;
    private String type;

    public EditTitleData(String str, String str2, String str3, String str4, String str5, int i, int i2) {
        this.type = str;
        this.sizeBefore = str2;
        this.sizeAfter = str3;
        this.areaBefore = str4;
        this.areaAfter = str5;
        this.positionBefore = i;
        this.positionAfter = i2;
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.sizeBefore;
    }

    public final String component3() {
        return this.sizeAfter;
    }

    public final String component4() {
        return this.areaBefore;
    }

    public final String component5() {
        return this.areaAfter;
    }

    public final EditTitleData copy(String str, String str2, String str3, String str4, String str5, int i, int i2) {
        return new EditTitleData(str, str2, str3, str4, str5, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditTitleData)) {
            return false;
        }
        EditTitleData editTitleData = (EditTitleData) obj;
        return Intrinsics.areEqual(this.type, editTitleData.type) && Intrinsics.areEqual(this.sizeBefore, editTitleData.sizeBefore) && Intrinsics.areEqual(this.sizeAfter, editTitleData.sizeAfter) && Intrinsics.areEqual(this.areaBefore, editTitleData.areaBefore) && Intrinsics.areEqual(this.areaAfter, editTitleData.areaAfter) && this.positionBefore == editTitleData.positionBefore && this.positionAfter == editTitleData.positionAfter;
    }

    public final String getAreaAfter() {
        return this.areaAfter;
    }

    public final String getAreaBefore() {
        return this.areaBefore;
    }

    public final int getPositionAfter() {
        return this.positionAfter;
    }

    public final int getPositionBefore() {
        return this.positionBefore;
    }

    public final String getSizeAfter() {
        return this.sizeAfter;
    }

    public final String getSizeBefore() {
        return this.sizeBefore;
    }

    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        return Integer.hashCode(this.positionAfter) + MonoSpline$$ExternalSyntheticOutline0.m(this.positionBefore, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.sizeBefore), 31, this.sizeAfter), 31, this.areaBefore), 31, this.areaAfter), 31);
    }

    public final void resetData() {
        this.type = "";
        this.sizeBefore = "";
        this.sizeAfter = "";
        this.areaBefore = "";
        this.areaAfter = "";
        this.positionBefore = 0;
        this.positionAfter = 0;
    }

    public final void setAreaAfter(String str) {
        this.areaAfter = str;
    }

    public final void setAreaBefore(String str) {
        this.areaBefore = str;
    }

    public final void setPositionAfter(int i) {
        this.positionAfter = i;
    }

    public final void setPositionBefore(int i) {
        this.positionBefore = i;
    }

    public final void setSizeAfter(String str) {
        this.sizeAfter = str;
    }

    public final void setSizeBefore(String str) {
        this.sizeBefore = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        String str = this.type;
        String str2 = this.sizeBefore;
        String str3 = this.sizeAfter;
        String str4 = this.areaBefore;
        String str5 = this.areaAfter;
        int i = this.positionBefore;
        int i2 = this.positionAfter;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("EditTitleData(type=", str, ", sizeBefore=", str2, ", sizeAfter=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str3, ", areaBefore=", str4, ", areaAfter=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(i, str5, ", positionBefore=", ", positionAfter=", sbM);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(i2, ")", sbM);
    }
}
