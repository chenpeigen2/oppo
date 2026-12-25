package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.utils;

import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusShortcutKeventSymbol {
    private final KeyCharacterMap mBackupKeyCharacterMap;
    private final KeyCharacterMap mKeyCharacterMap;
    private final SparseArray<Drawable> mModifierDrawables;
    private final List<Integer> mModifierList;
    private final SparseArray<String> mModifierNames;
    private final SparseArray<Drawable> mSpecialCharacterDrawables;
    private final SparseArray<String> mSpecialCharacterNames;

    public OplusShortcutKeventSymbol(SparseArray<String> sparseArray, SparseArray<Drawable> sparseArray2, List<Integer> list, SparseArray<Drawable> sparseArray3, SparseArray<String> sparseArray4, KeyCharacterMap keyCharacterMap, KeyCharacterMap keyCharacterMap2) {
        this.mModifierNames = sparseArray;
        this.mModifierDrawables = sparseArray2;
        this.mModifierList = list;
        this.mSpecialCharacterDrawables = sparseArray3;
        this.mSpecialCharacterNames = sparseArray4;
        this.mKeyCharacterMap = keyCharacterMap;
        this.mBackupKeyCharacterMap = keyCharacterMap2;
    }

    public final SparseArray<String> component1() {
        return this.mModifierNames;
    }

    public final SparseArray<Drawable> component2() {
        return this.mModifierDrawables;
    }

    public final List<Integer> component3() {
        return this.mModifierList;
    }

    public final SparseArray<Drawable> component4() {
        return this.mSpecialCharacterDrawables;
    }

    public final SparseArray<String> component5() {
        return this.mSpecialCharacterNames;
    }

    public final KeyCharacterMap component6() {
        return this.mKeyCharacterMap;
    }

    public final KeyCharacterMap component7() {
        return this.mBackupKeyCharacterMap;
    }

    public final OplusShortcutKeventSymbol copy(SparseArray<String> sparseArray, SparseArray<Drawable> sparseArray2, List<Integer> list, SparseArray<Drawable> sparseArray3, SparseArray<String> sparseArray4, KeyCharacterMap keyCharacterMap, KeyCharacterMap keyCharacterMap2) {
        return new OplusShortcutKeventSymbol(sparseArray, sparseArray2, list, sparseArray3, sparseArray4, keyCharacterMap, keyCharacterMap2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusShortcutKeventSymbol)) {
            return false;
        }
        OplusShortcutKeventSymbol oplusShortcutKeventSymbol = (OplusShortcutKeventSymbol) obj;
        return Intrinsics.areEqual(this.mModifierNames, oplusShortcutKeventSymbol.mModifierNames) && Intrinsics.areEqual(this.mModifierDrawables, oplusShortcutKeventSymbol.mModifierDrawables) && Intrinsics.areEqual(this.mModifierList, oplusShortcutKeventSymbol.mModifierList) && Intrinsics.areEqual(this.mSpecialCharacterDrawables, oplusShortcutKeventSymbol.mSpecialCharacterDrawables) && Intrinsics.areEqual(this.mSpecialCharacterNames, oplusShortcutKeventSymbol.mSpecialCharacterNames) && Intrinsics.areEqual(this.mKeyCharacterMap, oplusShortcutKeventSymbol.mKeyCharacterMap) && Intrinsics.areEqual(this.mBackupKeyCharacterMap, oplusShortcutKeventSymbol.mBackupKeyCharacterMap);
    }

    public final KeyCharacterMap getMBackupKeyCharacterMap() {
        return this.mBackupKeyCharacterMap;
    }

    public final KeyCharacterMap getMKeyCharacterMap() {
        return this.mKeyCharacterMap;
    }

    public final SparseArray<Drawable> getMModifierDrawables() {
        return this.mModifierDrawables;
    }

    public final List<Integer> getMModifierList() {
        return this.mModifierList;
    }

    public final SparseArray<String> getMModifierNames() {
        return this.mModifierNames;
    }

    public final SparseArray<Drawable> getMSpecialCharacterDrawables() {
        return this.mSpecialCharacterDrawables;
    }

    public final SparseArray<String> getMSpecialCharacterNames() {
        return this.mSpecialCharacterNames;
    }

    public final int hashCode() {
        int iHashCode = (this.mSpecialCharacterNames.hashCode() + ((this.mSpecialCharacterDrawables.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.mModifierDrawables.hashCode() + (this.mModifierNames.hashCode() * 31)) * 31, 31, this.mModifierList)) * 31)) * 31;
        KeyCharacterMap keyCharacterMap = this.mKeyCharacterMap;
        int iHashCode2 = (iHashCode + (keyCharacterMap == null ? 0 : keyCharacterMap.hashCode())) * 31;
        KeyCharacterMap keyCharacterMap2 = this.mBackupKeyCharacterMap;
        return iHashCode2 + (keyCharacterMap2 != null ? keyCharacterMap2.hashCode() : 0);
    }

    public String toString() {
        return "OplusShortcutKeventSymbol(mModifierNames=" + this.mModifierNames + ", mModifierDrawables=" + this.mModifierDrawables + ", mModifierList=" + this.mModifierList + ", mSpecialCharacterDrawables=" + this.mSpecialCharacterDrawables + ", mSpecialCharacterNames=" + this.mSpecialCharacterNames + ", mKeyCharacterMap=" + this.mKeyCharacterMap + ", mBackupKeyCharacterMap=" + this.mBackupKeyCharacterMap + ")";
    }
}
