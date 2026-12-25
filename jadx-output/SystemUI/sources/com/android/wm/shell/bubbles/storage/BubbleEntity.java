package com.android.wm.shell.bubbles.storage;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleEntity {
    private final int desiredHeight;
    private final int desiredHeightResId;
    private final boolean isDismissable;
    private final String key;
    private final String locus;
    private final String packageName;
    private final String shortcutId;
    private final int taskId;
    private final String title;
    private final int userId;

    public BubbleEntity(int i, String str, String str2, String str3, int i2, int i3, String str4, int i4, String str5, boolean z) {
        this.userId = i;
        this.packageName = str;
        this.shortcutId = str2;
        this.key = str3;
        this.desiredHeight = i2;
        this.desiredHeightResId = i3;
        this.title = str4;
        this.taskId = i4;
        this.locus = str5;
        this.isDismissable = z;
    }

    public static /* synthetic */ BubbleEntity copy$default(BubbleEntity bubbleEntity, int i, String str, String str2, String str3, int i2, int i3, String str4, int i4, String str5, boolean z, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = bubbleEntity.userId;
        }
        if ((i5 & 2) != 0) {
            str = bubbleEntity.packageName;
        }
        if ((i5 & 4) != 0) {
            str2 = bubbleEntity.shortcutId;
        }
        if ((i5 & 8) != 0) {
            str3 = bubbleEntity.key;
        }
        if ((i5 & 16) != 0) {
            i2 = bubbleEntity.desiredHeight;
        }
        if ((i5 & 32) != 0) {
            i3 = bubbleEntity.desiredHeightResId;
        }
        if ((i5 & 64) != 0) {
            str4 = bubbleEntity.title;
        }
        if ((i5 & 128) != 0) {
            i4 = bubbleEntity.taskId;
        }
        if ((i5 & 256) != 0) {
            str5 = bubbleEntity.locus;
        }
        if ((i5 & 512) != 0) {
            z = bubbleEntity.isDismissable;
        }
        String str6 = str5;
        boolean z2 = z;
        String str7 = str4;
        int i6 = i4;
        int i7 = i2;
        int i8 = i3;
        return bubbleEntity.copy(i, str, str2, str3, i7, i8, str7, i6, str6, z2);
    }

    public final int component1() {
        return this.userId;
    }

    public final boolean component10() {
        return this.isDismissable;
    }

    public final String component2() {
        return this.packageName;
    }

    public final String component3() {
        return this.shortcutId;
    }

    public final String component4() {
        return this.key;
    }

    public final int component5() {
        return this.desiredHeight;
    }

    public final int component6() {
        return this.desiredHeightResId;
    }

    public final String component7() {
        return this.title;
    }

    public final int component8() {
        return this.taskId;
    }

    public final String component9() {
        return this.locus;
    }

    public final BubbleEntity copy(int i, String str, String str2, String str3, int i2, int i3, String str4, int i4, String str5, boolean z) {
        return new BubbleEntity(i, str, str2, str3, i2, i3, str4, i4, str5, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleEntity)) {
            return false;
        }
        BubbleEntity bubbleEntity = (BubbleEntity) obj;
        return this.userId == bubbleEntity.userId && Intrinsics.areEqual(this.packageName, bubbleEntity.packageName) && Intrinsics.areEqual(this.shortcutId, bubbleEntity.shortcutId) && Intrinsics.areEqual(this.key, bubbleEntity.key) && this.desiredHeight == bubbleEntity.desiredHeight && this.desiredHeightResId == bubbleEntity.desiredHeightResId && Intrinsics.areEqual(this.title, bubbleEntity.title) && this.taskId == bubbleEntity.taskId && Intrinsics.areEqual(this.locus, bubbleEntity.locus) && this.isDismissable == bubbleEntity.isDismissable;
    }

    public final int getDesiredHeight() {
        return this.desiredHeight;
    }

    public final int getDesiredHeightResId() {
        return this.desiredHeightResId;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getLocus() {
        return this.locus;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getShortcutId() {
        return this.shortcutId;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.desiredHeightResId, MonoSpline$$ExternalSyntheticOutline0.m(this.desiredHeight, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.userId) * 31, 31, this.packageName), 31, this.shortcutId), 31, this.key), 31), 31);
        String str = this.title;
        int iM2 = MonoSpline$$ExternalSyntheticOutline0.m(this.taskId, (iM + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.locus;
        return Boolean.hashCode(this.isDismissable) + ((iM2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final boolean isDismissable() {
        return this.isDismissable;
    }

    public String toString() {
        int i = this.userId;
        String str = this.packageName;
        String str2 = this.shortcutId;
        String str3 = this.key;
        int i2 = this.desiredHeight;
        int i3 = this.desiredHeightResId;
        String str4 = this.title;
        int i4 = this.taskId;
        String str5 = this.locus;
        boolean z = this.isDismissable;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "BubbleEntity(userId=", ", packageName=", str, ", shortcutId=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str2, ", key=", str3, ", desiredHeight=");
        RectList$$ExternalSyntheticOutline0.m(i2, i3, ", desiredHeightResId=", ", title=", sbM);
        ConstraintWidget$$ExternalSyntheticOutline0.m(i4, str4, ", taskId=", ", locus=", sbM);
        sbM.append(str5);
        sbM.append(", isDismissable=");
        sbM.append(z);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ BubbleEntity(int i, String str, String str2, String str3, int i2, int i3, String str4, int i4, String str5, boolean z, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, str3, i2, i3, (i5 & 64) != 0 ? null : str4, i4, (i5 & 256) != 0 ? null : str5, (i5 & 512) != 0 ? false : z);
    }
}
