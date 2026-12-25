package com.android.systemui.plugins.cuebar;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes6.dex */
public final class ActionModel {
    public static final int VERSION = 1;
    private final String actionType;
    private final String attribution;
    private final String dismissalGroupId;
    private final IconModel icon;
    private final boolean isEnabledWithImeVisible;
    private final String label;
    private final Function0 onPerformAction;
    private final Function0 onPerformLongClick;
    private final long oneTapDelayMs;
    private final boolean oneTapEnabled;
    private final int taskId;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ ActionModel(com.android.systemui.plugins.cuebar.IconModel r16, java.lang.String r17, java.lang.String r18, kotlin.jvm.functions.Function0 r19, kotlin.jvm.functions.Function0 r20, int r21, java.lang.String r22, boolean r23, long r24, boolean r26, java.lang.String r27, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
        /*
            r15 = this;
            r0 = r28
            r1 = r0 & 32
            if (r1 == 0) goto L9
            r1 = -1
            r8 = r1
            goto Lb
        L9:
            r8 = r21
        Lb:
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L12
            r9 = r2
            goto L14
        L12:
            r9 = r22
        L14:
            r1 = r0 & 128(0x80, float:1.8E-43)
            r3 = 0
            if (r1 == 0) goto L1b
            r10 = r3
            goto L1d
        L1b:
            r10 = r23
        L1d:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L25
            r4 = 0
            r11 = r4
            goto L27
        L25:
            r11 = r24
        L27:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L2d
            r13 = r3
            goto L2f
        L2d:
            r13 = r26
        L2f:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L40
            r14 = r2
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r2 = r15
            goto L4d
        L40:
            r14 = r27
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
        L4d:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.plugins.cuebar.ActionModel.<init>(com.android.systemui.plugins.cuebar.IconModel, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int, java.lang.String, boolean, long, boolean, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ ActionModel copy$default(ActionModel actionModel, IconModel iconModel, String str, String str2, Function0 function0, Function0 function02, int i, String str3, boolean z, long j, boolean z2, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            iconModel = actionModel.icon;
        }
        if ((i2 & 2) != 0) {
            str = actionModel.label;
        }
        if ((i2 & 4) != 0) {
            str2 = actionModel.attribution;
        }
        if ((i2 & 8) != 0) {
            function0 = actionModel.onPerformAction;
        }
        if ((i2 & 16) != 0) {
            function02 = actionModel.onPerformLongClick;
        }
        if ((i2 & 32) != 0) {
            i = actionModel.taskId;
        }
        if ((i2 & 64) != 0) {
            str3 = actionModel.actionType;
        }
        if ((i2 & 128) != 0) {
            z = actionModel.oneTapEnabled;
        }
        if ((i2 & 256) != 0) {
            j = actionModel.oneTapDelayMs;
        }
        if ((i2 & 512) != 0) {
            z2 = actionModel.isEnabledWithImeVisible;
        }
        if ((i2 & 1024) != 0) {
            str4 = actionModel.dismissalGroupId;
        }
        long j2 = j;
        String str5 = str3;
        boolean z3 = z;
        Function0 function03 = function02;
        int i3 = i;
        String str6 = str2;
        Function0 function04 = function0;
        return actionModel.copy(iconModel, str, str6, function04, function03, i3, str5, z3, j2, z2, str4);
    }

    public final IconModel component1() {
        return this.icon;
    }

    public final boolean component10() {
        return this.isEnabledWithImeVisible;
    }

    public final String component11() {
        return this.dismissalGroupId;
    }

    public final String component2() {
        return this.label;
    }

    public final String component3() {
        return this.attribution;
    }

    public final Function0 component4() {
        return this.onPerformAction;
    }

    public final Function0 component5() {
        return this.onPerformLongClick;
    }

    public final int component6() {
        return this.taskId;
    }

    public final String component7() {
        return this.actionType;
    }

    public final boolean component8() {
        return this.oneTapEnabled;
    }

    public final long component9() {
        return this.oneTapDelayMs;
    }

    public final ActionModel copy(IconModel iconModel, String str, String str2, Function0 function0, Function0 function02, int i, String str3, boolean z, long j, boolean z2, String str4) {
        return new ActionModel(iconModel, str, str2, function0, function02, i, str3, z, j, z2, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionModel)) {
            return false;
        }
        ActionModel actionModel = (ActionModel) obj;
        return Intrinsics.areEqual(this.icon, actionModel.icon) && Intrinsics.areEqual(this.label, actionModel.label) && Intrinsics.areEqual(this.attribution, actionModel.attribution) && Intrinsics.areEqual(this.onPerformAction, actionModel.onPerformAction) && Intrinsics.areEqual(this.onPerformLongClick, actionModel.onPerformLongClick) && this.taskId == actionModel.taskId && Intrinsics.areEqual(this.actionType, actionModel.actionType) && this.oneTapEnabled == actionModel.oneTapEnabled && this.oneTapDelayMs == actionModel.oneTapDelayMs && this.isEnabledWithImeVisible == actionModel.isEnabledWithImeVisible && Intrinsics.areEqual(this.dismissalGroupId, actionModel.dismissalGroupId);
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getAttribution() {
        return this.attribution;
    }

    public final String getDismissalGroupId() {
        return this.dismissalGroupId;
    }

    public final IconModel getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Function0 getOnPerformAction() {
        return this.onPerformAction;
    }

    public final Function0 getOnPerformLongClick() {
        return this.onPerformLongClick;
    }

    public final long getOneTapDelayMs() {
        return this.oneTapDelayMs;
    }

    public final boolean getOneTapEnabled() {
        return this.oneTapEnabled;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.icon.hashCode() * 31, 31, this.label);
        String str = this.attribution;
        int iM2 = MonoSpline$$ExternalSyntheticOutline0.m(this.taskId, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.onPerformAction), 31, this.onPerformLongClick), 31);
        String str2 = this.actionType;
        int iM3 = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iM2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.oneTapEnabled), 31, this.oneTapDelayMs), 31, this.isEnabledWithImeVisible);
        String str3 = this.dismissalGroupId;
        return iM3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isEnabledWithImeVisible() {
        return this.isEnabledWithImeVisible;
    }

    public String toString() {
        IconModel iconModel = this.icon;
        String str = this.label;
        String str2 = this.attribution;
        Function0 function0 = this.onPerformAction;
        Function0 function02 = this.onPerformLongClick;
        int i = this.taskId;
        String str3 = this.actionType;
        boolean z = this.oneTapEnabled;
        long j = this.oneTapDelayMs;
        boolean z2 = this.isEnabledWithImeVisible;
        String str4 = this.dismissalGroupId;
        StringBuilder sb = new StringBuilder("ActionModel(icon=");
        sb.append(iconModel);
        sb.append(", label=");
        sb.append(str);
        sb.append(", attribution=");
        sb.append(str2);
        sb.append(", onPerformAction=");
        sb.append(function0);
        sb.append(", onPerformLongClick=");
        sb.append(function02);
        sb.append(", taskId=");
        sb.append(i);
        sb.append(", actionType=");
        DeviceSettingItem$$ExternalSyntheticOutline0.m(str3, ", oneTapEnabled=", ", oneTapDelayMs=", sb, z);
        sb.append(j);
        sb.append(", isEnabledWithImeVisible=");
        sb.append(z2);
        return Fragment$5$$ExternalSyntheticOutline0.m(", dismissalGroupId=", str4, ")", sb);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ActionModel(IconModel iconModel, String str, String str2, Function0 function0, Function0 function02, int i, String str3, boolean z, long j, boolean z2, String str4) {
        this.icon = iconModel;
        this.label = str;
        this.attribution = str2;
        this.onPerformAction = function0;
        this.onPerformLongClick = function02;
        this.taskId = i;
        this.actionType = str3;
        this.oneTapEnabled = z;
        this.oneTapDelayMs = j;
        this.isEnabledWithImeVisible = z2;
        this.dismissalGroupId = str4;
    }
}
