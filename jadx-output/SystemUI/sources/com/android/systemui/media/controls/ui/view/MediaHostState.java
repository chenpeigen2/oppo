package com.android.systemui.media.controls.ui.view;

import com.android.systemui.util.animation.DisappearParameters;
import com.android.systemui.util.animation.MeasurementInput;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MediaHostState {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    MediaHostState copy();

    boolean getDisableScrolling();

    DisappearParameters getDisappearParameters();

    boolean getExpandedMatchesParentHeight();

    float getExpansion();

    boolean getFalsingProtectionNeeded();

    MeasurementInput getMeasurementInput();

    boolean getShowsOnlyActiveMedia();

    float getSquishFraction();

    boolean getVisible();

    void setDisableScrolling(boolean z);

    void setDisappearParameters(DisappearParameters disappearParameters);

    void setExpandedMatchesParentHeight(boolean z);

    void setExpansion(float f);

    void setFalsingProtectionNeeded(boolean z);

    void setMeasurementInput(MeasurementInput measurementInput);

    void setShowsOnlyActiveMedia(boolean z);

    void setSquishFraction(float f);
}
