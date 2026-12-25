package com.android.systemui.statusbar.chips.ui.model;

import android.app.Notification;
import android.app.PendingIntent;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChipCardModel {
    private final Integer capsuleTitle;
    private final Integer icon;
    private final String message;
    private final Notification.Action negativeAction;
    private final String packageName;
    private final Notification.Action positiveAction;
    private final Pair<String, Function1> positivePair;
    public final int stopActionText;
    private final PendingIntent stopIntent;
    private final Integer title;

    /* JADX WARN: Multi-variable type inference failed */
    public ChipCardModel(Integer num, Integer num2, Integer num3, int i, String str, String str2, PendingIntent pendingIntent, Notification.Action action, Notification.Action action2, Pair<String, ? extends Function1> pair) {
        this.icon = num;
        this.title = num2;
        this.capsuleTitle = num3;
        this.stopActionText = i;
        this.packageName = str;
        this.message = str2;
        this.stopIntent = pendingIntent;
        this.negativeAction = action;
        this.positiveAction = action2;
        this.positivePair = pair;
    }

    public final Integer component1() {
        return this.icon;
    }

    public final Pair<String, Function1> component10() {
        return this.positivePair;
    }

    public final Integer component2() {
        return this.title;
    }

    public final Integer component3() {
        return this.capsuleTitle;
    }

    public final String component5() {
        return this.packageName;
    }

    public final String component6() {
        return this.message;
    }

    public final PendingIntent component7() {
        return this.stopIntent;
    }

    public final Notification.Action component8() {
        return this.negativeAction;
    }

    public final Notification.Action component9() {
        return this.positiveAction;
    }

    public final ChipCardModel copy(Integer num, Integer num2, Integer num3, int i, String str, String str2, PendingIntent pendingIntent, Notification.Action action, Notification.Action action2, Pair<String, ? extends Function1> pair) {
        return new ChipCardModel(num, num2, num3, i, str, str2, pendingIntent, action, action2, pair);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChipCardModel)) {
            return false;
        }
        ChipCardModel chipCardModel = (ChipCardModel) obj;
        return Intrinsics.areEqual(this.icon, chipCardModel.icon) && Intrinsics.areEqual(this.title, chipCardModel.title) && Intrinsics.areEqual(this.capsuleTitle, chipCardModel.capsuleTitle) && this.stopActionText == chipCardModel.stopActionText && Intrinsics.areEqual(this.packageName, chipCardModel.packageName) && Intrinsics.areEqual(this.message, chipCardModel.message) && Intrinsics.areEqual(this.stopIntent, chipCardModel.stopIntent) && Intrinsics.areEqual(this.negativeAction, chipCardModel.negativeAction) && Intrinsics.areEqual(this.positiveAction, chipCardModel.positiveAction) && Intrinsics.areEqual(this.positivePair, chipCardModel.positivePair);
    }

    public final Integer getCapsuleTitle() {
        return this.capsuleTitle;
    }

    public final Integer getIcon() {
        return this.icon;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Notification.Action getNegativeAction() {
        return this.negativeAction;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Notification.Action getPositiveAction() {
        return this.positiveAction;
    }

    public final Pair<String, Function1> getPositivePair() {
        return this.positivePair;
    }

    public final int getStopActionText() {
        return this.stopActionText;
    }

    public final PendingIntent getStopIntent() {
        return this.stopIntent;
    }

    public final Integer getTitle() {
        return this.title;
    }

    public final int hashCode() {
        Integer num = this.icon;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.title;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.capsuleTitle;
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.stopActionText, (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31, 31);
        String str = this.packageName;
        int iHashCode3 = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PendingIntent pendingIntent = this.stopIntent;
        int iHashCode5 = (iHashCode4 + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31;
        Notification.Action action = this.negativeAction;
        int iHashCode6 = (iHashCode5 + (action == null ? 0 : action.hashCode())) * 31;
        Notification.Action action2 = this.positiveAction;
        int iHashCode7 = (iHashCode6 + (action2 == null ? 0 : action2.hashCode())) * 31;
        Pair<String, Function1> pair = this.positivePair;
        return iHashCode7 + (pair != null ? pair.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.icon;
        Integer num2 = this.title;
        Integer num3 = this.capsuleTitle;
        String str = this.packageName;
        String str2 = this.message;
        PendingIntent pendingIntent = this.stopIntent;
        Notification.Action action = this.negativeAction;
        Notification.Action action2 = this.positiveAction;
        Pair<String, Function1> pair = this.positivePair;
        StringBuilder sb = new StringBuilder("ChipCardModel(icon=");
        sb.append(num);
        sb.append(", title=");
        sb.append(num2);
        sb.append(", capsuleTitle=");
        sb.append(num3);
        sb.append(", stopActionText=");
        sb.append(this.stopActionText);
        sb.append(", packageName=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str, ", message=", str2, ", stopIntent=");
        sb.append(pendingIntent);
        sb.append(", negativeAction=");
        sb.append(action);
        sb.append(", positiveAction=");
        sb.append(action2);
        sb.append(", positivePair=");
        sb.append(pair);
        sb.append(")");
        return sb.toString();
    }
}
