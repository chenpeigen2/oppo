package com.android.systemui.bouncer.shared.model;

import android.content.res.ColorStateList;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class Message {
    public boolean animate;
    private final ColorStateList colorState;
    private Map<String, ? extends Object> formatterArgs;
    private final String message;
    private final Integer messageResId;

    public /* synthetic */ Message(String str, Integer num, Map map, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, null, (i & 8) != 0 ? null : map, false);
    }

    public final String component1() {
        return this.message;
    }

    public final Integer component2() {
        return this.messageResId;
    }

    public final ColorStateList component3() {
        return this.colorState;
    }

    public final Map<String, Object> component4() {
        return this.formatterArgs;
    }

    public final Message copy(String str, Integer num, ColorStateList colorStateList, Map<String, ? extends Object> map, boolean z) {
        return new Message(str, num, colorStateList, map, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Message)) {
            return false;
        }
        Message message = (Message) obj;
        return Intrinsics.areEqual(this.message, message.message) && Intrinsics.areEqual(this.messageResId, message.messageResId) && Intrinsics.areEqual(this.colorState, message.colorState) && Intrinsics.areEqual(this.formatterArgs, message.formatterArgs) && this.animate == message.animate;
    }

    public final boolean getAnimate() {
        return this.animate;
    }

    public final ColorStateList getColorState() {
        return this.colorState;
    }

    public final Map<String, Object> getFormatterArgs() {
        return this.formatterArgs;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Integer getMessageResId() {
        return this.messageResId;
    }

    public final int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.messageResId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        ColorStateList colorStateList = this.colorState;
        int iHashCode3 = (iHashCode2 + (colorStateList == null ? 0 : colorStateList.hashCode())) * 31;
        Map<String, ? extends Object> map = this.formatterArgs;
        return Boolean.hashCode(this.animate) + ((iHashCode3 + (map != null ? map.hashCode() : 0)) * 31);
    }

    public final void setAnimate(boolean z) {
        this.animate = z;
    }

    public final void setFormatterArgs(Map<String, ? extends Object> map) {
        this.formatterArgs = map;
    }

    public String toString() {
        String str = this.message;
        Integer num = this.messageResId;
        ColorStateList colorStateList = this.colorState;
        Map<String, ? extends Object> map = this.formatterArgs;
        boolean z = this.animate;
        StringBuilder sb = new StringBuilder("Message(message=");
        sb.append(str);
        sb.append(", messageResId=");
        sb.append(num);
        sb.append(", colorState=");
        sb.append(colorStateList);
        sb.append(", formatterArgs=");
        sb.append(map);
        sb.append(", animate=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z);
    }

    public Message(String str, Integer num, ColorStateList colorStateList, Map<String, ? extends Object> map, boolean z) {
        this.message = str;
        this.messageResId = num;
        this.colorState = colorStateList;
        this.formatterArgs = map;
        this.animate = z;
    }
}
