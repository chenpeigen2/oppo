package com.android.systemui.statusbar.quickactions.assistant.shared.model;

import android.content.ComponentName;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AssistantIconSharedModel {
    private final ComponentName assistInfo;
    public final boolean isAssistShown;
    public final boolean isStatusBarAssistantPackage;

    public AssistantIconSharedModel(ComponentName componentName, boolean z, boolean z2) {
        this.assistInfo = componentName;
        this.isStatusBarAssistantPackage = z;
        this.isAssistShown = z2;
    }

    public final ComponentName component1() {
        return this.assistInfo;
    }

    public final AssistantIconSharedModel copy(ComponentName componentName, boolean z, boolean z2) {
        return new AssistantIconSharedModel(componentName, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AssistantIconSharedModel)) {
            return false;
        }
        AssistantIconSharedModel assistantIconSharedModel = (AssistantIconSharedModel) obj;
        return Intrinsics.areEqual(this.assistInfo, assistantIconSharedModel.assistInfo) && this.isStatusBarAssistantPackage == assistantIconSharedModel.isStatusBarAssistantPackage && this.isAssistShown == assistantIconSharedModel.isAssistShown;
    }

    public final ComponentName getAssistInfo() {
        return this.assistInfo;
    }

    public final int hashCode() {
        ComponentName componentName = this.assistInfo;
        return Boolean.hashCode(this.isAssistShown) + ChangeSize$$ExternalSyntheticOutline0.m((componentName == null ? 0 : componentName.hashCode()) * 31, 31, this.isStatusBarAssistantPackage);
    }

    public String toString() {
        ComponentName componentName = this.assistInfo;
        StringBuilder sb = new StringBuilder("AssistantIconSharedModel(assistInfo=");
        sb.append(componentName);
        sb.append(", isStatusBarAssistantPackage=");
        sb.append(this.isStatusBarAssistantPackage);
        sb.append(", isAssistShown=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.isAssistShown);
    }
}
