package com.android.systemui.inputmethod.shared.model;

import android.content.Intent;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.internal.inputmethod.IImeSwitcherMenu;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ImeSwitcherMenuModel {
    public static final Companion Companion = new Companion();
    public final int displayId;
    public final int entryPoint;
    public final boolean isScreenLocked;
    private final List<IImeSwitcherMenu.Item> items;
    private final String selectedImeId;
    private final Intent selectedImeSettingsIntent;
    public final int selectedSubtypeIndex;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ImeSwitcherMenuModel(List<? extends IImeSwitcherMenu.Item> list, String str, int i, Intent intent, boolean z, int i2, int i3) {
        this.items = list;
        this.selectedImeId = str;
        this.selectedSubtypeIndex = i;
        this.selectedImeSettingsIntent = intent;
        this.isScreenLocked = z;
        this.entryPoint = i2;
        this.displayId = i3;
    }

    public final List<IImeSwitcherMenu.Item> component1() {
        return this.items;
    }

    public final String component2() {
        return this.selectedImeId;
    }

    public final Intent component4() {
        return this.selectedImeSettingsIntent;
    }

    public final ImeSwitcherMenuModel copy(List<? extends IImeSwitcherMenu.Item> list, String str, int i, Intent intent, boolean z, int i2, int i3) {
        return new ImeSwitcherMenuModel(list, str, i, intent, z, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImeSwitcherMenuModel)) {
            return false;
        }
        ImeSwitcherMenuModel imeSwitcherMenuModel = (ImeSwitcherMenuModel) obj;
        return Intrinsics.areEqual(this.items, imeSwitcherMenuModel.items) && Intrinsics.areEqual(this.selectedImeId, imeSwitcherMenuModel.selectedImeId) && this.selectedSubtypeIndex == imeSwitcherMenuModel.selectedSubtypeIndex && Intrinsics.areEqual(this.selectedImeSettingsIntent, imeSwitcherMenuModel.selectedImeSettingsIntent) && this.isScreenLocked == imeSwitcherMenuModel.isScreenLocked && this.entryPoint == imeSwitcherMenuModel.entryPoint && this.displayId == imeSwitcherMenuModel.displayId;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final int getEntryPoint() {
        return this.entryPoint;
    }

    public final List<IImeSwitcherMenu.Item> getItems() {
        return this.items;
    }

    public final String getSelectedImeId() {
        return this.selectedImeId;
    }

    public final Intent getSelectedImeSettingsIntent() {
        return this.selectedImeSettingsIntent;
    }

    public final int getSelectedSubtypeIndex() {
        return this.selectedSubtypeIndex;
    }

    public final int hashCode() {
        int iHashCode = this.items.hashCode() * 31;
        String str = this.selectedImeId;
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.selectedSubtypeIndex, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        Intent intent = this.selectedImeSettingsIntent;
        return Integer.hashCode(this.displayId) + MonoSpline$$ExternalSyntheticOutline0.m(this.entryPoint, ChangeSize$$ExternalSyntheticOutline0.m((iM + (intent != null ? intent.hashCode() : 0)) * 31, 31, this.isScreenLocked), 31);
    }

    public String toString() {
        List<IImeSwitcherMenu.Item> list = this.items;
        String str = this.selectedImeId;
        Intent intent = this.selectedImeSettingsIntent;
        StringBuilder sb = new StringBuilder("ImeSwitcherMenuModel(items=");
        sb.append(list);
        sb.append(", selectedImeId=");
        sb.append(str);
        sb.append(", selectedSubtypeIndex=");
        sb.append(this.selectedSubtypeIndex);
        sb.append(", selectedImeSettingsIntent=");
        sb.append(intent);
        sb.append(", isScreenLocked=");
        PromptIconState$$ExternalSyntheticOutline0.m(this.entryPoint, ", entryPoint=", ", displayId=", sb, this.isScreenLocked);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.displayId, ")", sb);
    }
}
