package com.android.systemui.accessibility.hearingaid;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ToolItem {
    public boolean isCustomIcon;
    private Drawable toolIcon;
    private Intent toolIntent;
    private String toolName;

    public ToolItem(String str, Drawable drawable, Intent intent, boolean z) {
        this.toolName = str;
        this.toolIcon = drawable;
        this.toolIntent = intent;
        this.isCustomIcon = z;
    }

    public final String component1() {
        return this.toolName;
    }

    public final Drawable component2() {
        return this.toolIcon;
    }

    public final Intent component3() {
        return this.toolIntent;
    }

    public final ToolItem copy(String str, Drawable drawable, Intent intent, boolean z) {
        return new ToolItem(str, drawable, intent, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToolItem)) {
            return false;
        }
        ToolItem toolItem = (ToolItem) obj;
        return Intrinsics.areEqual(this.toolName, toolItem.toolName) && Intrinsics.areEqual(this.toolIcon, toolItem.toolIcon) && Intrinsics.areEqual(this.toolIntent, toolItem.toolIntent) && this.isCustomIcon == toolItem.isCustomIcon;
    }

    public final Drawable getToolIcon() {
        return this.toolIcon;
    }

    public final Intent getToolIntent() {
        return this.toolIntent;
    }

    public final String getToolName() {
        return this.toolName;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isCustomIcon) + ((this.toolIntent.hashCode() + ((this.toolIcon.hashCode() + (this.toolName.hashCode() * 31)) * 31)) * 31);
    }

    public final void setCustomIcon(boolean z) {
        this.isCustomIcon = z;
    }

    public final void setToolIcon(Drawable drawable) {
        this.toolIcon = drawable;
    }

    public final void setToolIntent(Intent intent) {
        this.toolIntent = intent;
    }

    public final void setToolName(String str) {
        this.toolName = str;
    }

    public String toString() {
        return "ToolItem(toolName=" + this.toolName + ", toolIcon=" + this.toolIcon + ", toolIntent=" + this.toolIntent + ", isCustomIcon=" + this.isCustomIcon + ")";
    }
}
