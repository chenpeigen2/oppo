package com.android.systemui.media.controls.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SuggestionData {
    private final Runnable onSuggestionSpaceVisible;
    private final SuggestedMediaDeviceData suggestedMediaDeviceData;

    public SuggestionData(SuggestedMediaDeviceData suggestedMediaDeviceData, Runnable runnable) {
        this.suggestedMediaDeviceData = suggestedMediaDeviceData;
        this.onSuggestionSpaceVisible = runnable;
    }

    public final SuggestedMediaDeviceData component1() {
        return this.suggestedMediaDeviceData;
    }

    public final Runnable component2() {
        return this.onSuggestionSpaceVisible;
    }

    public final SuggestionData copy(SuggestedMediaDeviceData suggestedMediaDeviceData, Runnable runnable) {
        return new SuggestionData(suggestedMediaDeviceData, runnable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuggestionData)) {
            return false;
        }
        SuggestionData suggestionData = (SuggestionData) obj;
        return Intrinsics.areEqual(this.suggestedMediaDeviceData, suggestionData.suggestedMediaDeviceData) && Intrinsics.areEqual(this.onSuggestionSpaceVisible, suggestionData.onSuggestionSpaceVisible);
    }

    public final boolean equalsWithoutConnect(SuggestionData suggestionData) {
        if (suggestionData == null || !Intrinsics.areEqual(this.onSuggestionSpaceVisible, suggestionData.onSuggestionSpaceVisible)) {
            return false;
        }
        SuggestedMediaDeviceData suggestedMediaDeviceData = this.suggestedMediaDeviceData;
        SuggestedMediaDeviceData suggestedMediaDeviceData2 = suggestionData.suggestedMediaDeviceData;
        return suggestedMediaDeviceData == null ? suggestedMediaDeviceData2 == null : suggestedMediaDeviceData.equalsWithoutConnect(suggestedMediaDeviceData2);
    }

    public final Runnable getOnSuggestionSpaceVisible() {
        return this.onSuggestionSpaceVisible;
    }

    public final SuggestedMediaDeviceData getSuggestedMediaDeviceData() {
        return this.suggestedMediaDeviceData;
    }

    public final int hashCode() {
        SuggestedMediaDeviceData suggestedMediaDeviceData = this.suggestedMediaDeviceData;
        return this.onSuggestionSpaceVisible.hashCode() + ((suggestedMediaDeviceData == null ? 0 : suggestedMediaDeviceData.hashCode()) * 31);
    }

    public String toString() {
        return "SuggestionData(suggestedMediaDeviceData=" + this.suggestedMediaDeviceData + ", onSuggestionSpaceVisible=" + this.onSuggestionSpaceVisible + ")";
    }
}
